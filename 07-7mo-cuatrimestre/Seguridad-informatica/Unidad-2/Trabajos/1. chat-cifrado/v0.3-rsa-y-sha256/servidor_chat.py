import socket
import threading
import datetime
import hashlib
import os
import re

from cryptography.hazmat.primitives.asymmetric import padding, rsa
from cryptography.hazmat.primitives import serialization, hashes
from cryptography.hazmat.primitives.ciphers import Cipher, algorithms, modes
from dotenv import load_dotenv

def leer_clave_aes():
    """Lee la clave AES de la variable CHAT_CLAVE_AES. Está explicada en .env.example."""
    load_dotenv()
    clave = os.getenv("CHAT_CLAVE_AES", "")
    if not re.fullmatch(r"[0-9a-fA-F]{64}", clave):
        raise SystemExit("[ERROR] Falta CHAT_CLAVE_AES: 64 caracteres hexadecimales. Revisa .env.example.")
    return bytes.fromhex(clave)


class ChatServer:
    def __init__(self, host='localhost', port=5555):
        self.host = host
        self.port = port
        self.clients = []
        self.nicknames = []
        # lista paralela de claves públicas de cada cliente
        self.client_public_keys = []

        # Crear el par de claves del servidor (RSA)
        self.private_key = rsa.generate_private_key(public_exponent=65537, key_size=2048)
        # preparar bytes de la clave pública del servidor para enviar
        self.server_public_key_bytes = self.private_key.public_key().public_bytes(
            encoding=serialization.Encoding.PEM,
            format=serialization.PublicFormat.SubjectPublicKeyInfo
        )
        
        # Clave AES para cifrar hashes (debe ser la misma que en el cliente)
        self.key_AES = leer_clave_aes()

    # Construir el paquete a mandar, poniendo el hash y el contenido del mensaje
    def build_message_with_hash(self, message: bytes, client_public_key) -> bytes:
        """
        Construye mensaje seguro con verificación de integridad.
        Formato: [hash_cifrado_AES_48_bytes][mensaje_cifrado_RSA_variable]
        
        Args:
            message: El mensaje en bytes a enviar
            client_public_key: La clave pública RSA del cliente destinatario
        
        Returns:
            bytes: Hash cifrado (48 bytes) + mensaje cifrado con RSA del cliente
        """
        # 1. Calcular hash del mensaje original (32 bytes)
        message_hash = self.to_hash_SHA256(message)
        
        # 2. Cifrar hash con AES (resultado: 16 IV + 32 cifrado = 48 bytes)
        encrypted_hash = self.encrypt_with_AES(message_hash)
        
        # 3. Cifrar mensaje con RSA usando la clave pública del cliente destinatario
        encrypted_message = self.encrypt_with_RSA(message, client_public_key)
        
        # 4. Concatenar: hash cifrado (48 bytes fijos) + mensaje cifrado (variable)
        return encrypted_hash + encrypted_message

    # Obtener el hash en base al algoritmo de hashing SHA-256
    def to_hash_SHA256(self, message: bytes) -> bytes:
        """Calcula hash SHA-256 del mensaje. Retorna 32 bytes."""
        return hashlib.sha256(message).digest()

    # Encripta con el algoritmo simétrico AES (usado para encriptar el hash)
    def encrypt_with_AES(self, message: bytes) -> bytes:
        """
        Cifra con AES-256 en modo CTR.
        Retorna: IV (16 bytes) + mensaje cifrado
        """
        initialization_vector = os.urandom(16)  # nuevo IV único por mensaje

        # Se inicia el algoritmo de cifrado
        algorithm = algorithms.AES(self.key_AES)  # Cifrado simétrico con AES
        mode = modes.CTR(initialization_vector)

        cipher = Cipher(algorithm, mode)
        encryptor = cipher.encryptor()
        
        # Retornar el mensaje cifrado con IV al inicio
        ciphertext = encryptor.update(message) + encryptor.finalize()
        return initialization_vector + ciphertext  # IV (16) + cifrado (len(message))

    # Encripta con el algoritmo asimétrico RSA (usado para encriptar los mensajes)
    def encrypt_with_RSA(self, message: bytes, client_public_key) -> bytes:
        """Cifra mensaje con RSA-OAEP usando la clave pública del cliente."""
        # RSA chunking (OAEP SHA-256)
        pubkey = client_public_key
        key_size_bytes = (pubkey.key_size + 7) // 8
        max_plain = key_size_bytes - 2 * hashes.SHA256().digest_size - 2
        encrypted = []
        for i in range(0, len(message), max_plain):
            chunk = message[i:i + max_plain]
            enc = pubkey.encrypt(
                chunk,
                padding.OAEP(mgf=padding.MGF1(algorithm=hashes.SHA256()),
                             algorithm=hashes.SHA256(), label=None)
            )
            encrypted.append(enc)
        return b"".join(encrypted)  

    # Desencripta el algoritmo simétrico AES
    def decrypt_with_AES(self, encrypted_data: bytes) -> bytes:
        """
        Descifra con AES-256 en modo CTR.
        Espera: IV (16 bytes) + mensaje cifrado
        """
        if len(encrypted_data) < 16:
            raise ValueError("Datos AES incompletos: se requiere IV de 16 bytes")
        
        # Extraer IV y ciphertext
        initialization_vector = encrypted_data[:16]
        ciphertext = encrypted_data[16:]
        
        # Descifrar
        algorithm = algorithms.AES(self.key_AES)
        mode = modes.CTR(initialization_vector)
        cipher = Cipher(algorithm, mode)
        decryptor = cipher.decryptor()
        
        return decryptor.update(ciphertext) + decryptor.finalize()

    # Desencripta el algoritmo asimétrico RSA
    def decrypt_with_RSA(self, message_encrypted: bytes) -> bytes:
        """Descifra mensaje con RSA-OAEP usando la clave privada del servidor."""
        key_size_bytes = (self.private_key.key_size + 7) // 8  # ✅ CORRECCIÓN: private_key
        if len(message_encrypted) % key_size_bytes != 0:
            raise ValueError("Datos cifrados con RSA de tamaño incorrecto")
        decrypted = []
        for i in range(0, len(message_encrypted), key_size_bytes):
            block = message_encrypted[i:i + key_size_bytes]
            dec = self.private_key.decrypt(  # ✅ CORRECCIÓN: private_key
                block,
                padding.OAEP(mgf=padding.MGF1(algorithm=hashes.SHA256()),
                             algorithm=hashes.SHA256(), label=None)
            )
            decrypted.append(dec)
        return b"".join(decrypted)
    
    # Verifica integridad y desencripta el mensaje completo
    def verify_and_decrypt_message(self, data: bytes) -> bytes:
        """
        Descompone, desencripta y verifica integridad del mensaje.
        Formato esperado: [hash_cifrado_AES_48_bytes][mensaje_cifrado_RSA_variable]
        
        Retorna el mensaje original si es válido.
        Lanza ValueError si el hash no coincide (mensaje corrupto/manipulado).
        """
        if len(data) < 48:
            raise ValueError("Datos incompletos: se esperaba al menos 48 bytes para hash cifrado")
        
        # 1. Separar hash cifrado (48 bytes fijos) y mensaje cifrado (resto)
        encrypted_hash = data[:48]
        encrypted_message = data[48:]
        
        # 2. Desencriptar hash con AES
        received_hash = self.decrypt_with_AES(encrypted_hash)
        
        # 3. Desencriptar mensaje con RSA
        original_message = self.decrypt_with_RSA(encrypted_message)
        
        # 4. Calcular hash del mensaje desencriptado
        computed_hash = self.to_hash_SHA256(original_message)
        
        # 5. Verificar integridad
        if received_hash != computed_hash:
            raise ValueError("¡ALERTA! Hash no coincide - mensaje corrupto o manipulado")
        
        return original_message


    def broadcast(self, message, sender_client=None):
        """Envía mensaje a todos los clientes (excepto el remitente) con verificación de integridad."""
        for idx, client in enumerate(self.clients):
            if client != sender_client:
                try:
                    client_pub = self.client_public_keys[idx]
                    
                    # Usar build_message_with_hash para construir el paquete completo
                    full_packet = self.build_message_with_hash(message, client_pub)
                    
                    client.send(full_packet)
                except Exception as e:
                    print(f"[ERROR] Error al enviar a cliente: {e}")
                    self.remove_client(client)

    def remove_client(self, client):
        if client in self.clients:
            index = self.clients.index(client)
            self.clients.pop(index)
            self.client_public_keys.pop(index)
            nickname = self.nicknames.pop(index)
            disconnect_msg = f"\n[SISTEMA] {nickname} ha salido del chat\n".encode('utf-8')
            self.broadcast(disconnect_msg)
            print(f"[SERVIDOR] {nickname} se desconectó")
            client.close()

    def handle_client(self, client):

        while True:
            try:
                data = client.recv(4096)
                if not data:
                    self.remove_client(client)
                    break
                
                # Verificar y desencriptar mensaje con validación de integridad
                message = ""
                try:
                    message_bytes = self.verify_and_decrypt_message(data)
                    message = message_bytes.decode('utf-8')
                except ValueError as e:
                    print(f"\n[SEGURIDAD] {e}")
                    print(f"\n[SEGURIDAD] cliente: {client}")
                    continue

                timestamp = datetime.datetime.now().strftime("%H:%M:%S")
                formatted_message = f"[{timestamp}] {message}".encode('utf-8')
                self.broadcast(formatted_message, client)
            except Exception:
                self.remove_client(client)
                break

    def start_server(self):
        server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
        server.bind((self.host, self.port))
        server.listen()
        print(f"[SERVIDOR] Servidor iniciado en {self.host}:{self.port}")
        print("[SERVIDOR] Esperando conexiones...")

        while True:
            try:
                client, address = server.accept()
                print(f"[SERVIDOR] Conectado con {str(address)}")

                # 1) enviar clave pública del servidor (sin cifrar)
                client.send(self.server_public_key_bytes)

                # 2) recibir clave pública del cliente
                client_pub_bytes = client.recv(4096)
                client_pub = serialization.load_pem_public_key(client_pub_bytes)

                # guardar cliente y su clave pública
                self.clients.append(client)
                self.client_public_keys.append(client_pub)

                # 3) solicitar nickname cifrado con la clave pública del cliente
                nick_request = "NICK".encode('utf-8')
                client.send(self.build_message_with_hash(nick_request, client_pub))

                # esperar nick (cifrado con clave pública del servidor)
                nick_encrypted = client.recv(4096)
                # Verificar y desencriptar mensaje con validación de integridad
                nickname = ""
                try:
                    nick_bytes = self.verify_and_decrypt_message(nick_encrypted)
                    nickname = nick_bytes.decode('utf-8')
                except ValueError as e:
                    print(f"\n[SEGURIDAD] {e}")
                    print(f"\n[SEGURIDAD] cliente: {client}")
                    continue

                self.nicknames.append(nickname)
                print(f"[SERVIDOR] Nickname del cliente: {nickname}")

                join_message = f"\n[SISTEMA] {nickname} se ha unido al chat!\n".encode('utf-8')
                self.broadcast(join_message)

                # Enviar mensaje de bienvenida usando build_message_with_hash
                welcome_msg = f"\n¡Bienvenido al chat, {nickname}!\nEscribe tus mensajes y presiona Enter para enviarlos.\nEscribe 'SALIR' para desconectarte.\n".encode('utf-8')
                client.send(self.build_message_with_hash(welcome_msg, client_pub))

                thread = threading.Thread(target=self.handle_client, args=(client,))
                thread.start()
            except KeyboardInterrupt:
                print("\n[SERVIDOR] Cerrando servidor...")
                break
            except Exception as e:
                print(f"[SERVIDOR] Error: {e}")

if __name__ == "__main__":
    server = ChatServer()
    server.start_server()
