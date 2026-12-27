import socket
import threading
import os
import re
import hashlib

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


class ChatClient:
    def __init__(self, host='localhost', port=5555):
        self.host = host
        self.port = port
        self.nickname = ""
        self.client = None

        # Crear el par de claves del cliente (RSA)
        self.private_key_RSA = rsa.generate_private_key(public_exponent=65537, key_size=2048)

        # server_public_key quedará definida al conectar (RSA)
        self.server_public_key = None

        # Variables del encriptado simetrico
        self.key_AES = leer_clave_aes()
    
    # Construir el paquete a mandar, poniendo el hash y el contenido del mensaje
    def build_message_with_hash(self, message: bytes) -> bytes:
        """
        Construye mensaje seguro con verificación de integridad.
        Formato: [hash_cifrado_AES_48_bytes][mensaje_cifrado_RSA_variable]
        """
        # 1. Calcular hash del mensaje original (32 bytes)
        message_hash = self.to_hash_SHA256(message)
        
        # 2. Cifrar hash con AES (resultado: 16 IV + 32 cifrado = 48 bytes)
        encrypted_hash = self.encrypt_with_AES(message_hash)
        
        # 3. Cifrar mensaje con RSA
        encrypted_message = self.encrypt_with_RSA(message)
        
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
    def encrypt_with_RSA(self, message: bytes) -> bytes:
        """Cifra mensaje con RSA-OAEP usando la clave pública del servidor."""
        # RSA chunking (OAEP SHA-256)
        pubkey = self.server_public_key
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
        """Descifra mensaje con RSA-OAEP usando la clave privada del cliente."""
        key_size_bytes = (self.private_key_RSA.key_size + 7) // 8
        if len(message_encrypted) % key_size_bytes != 0:
            raise ValueError("Datos cifrados con RSA de tamaño incorrecto")
        decrypted = []
        for i in range(0, len(message_encrypted), key_size_bytes):
            block = message_encrypted[i:i + key_size_bytes]
            dec = self.private_key_RSA.decrypt(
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

    def receive_messages(self):
        while True:
            try:
                data = self.client.recv(4096)
                if not data:
                    print("\n[ERROR] Conexión cerrada por el servidor")
                    self.client.close()
                    break
                
                # Verificar y desencriptar mensaje con validación de integridad
                try:
                    message_bytes = self.verify_and_decrypt_message(data)
                    message = message_bytes.decode('utf-8')
                except ValueError as e:
                    print(f"\n[SEGURIDAD] {e}")
                    continue
                
                if message == 'NICK':
                    # solicitaron nickname: enviar cifrado con clave pública del servidor
                    self.client.send(self.build_message_with_hash(self.nickname.encode('utf-8')))
                else:
                    print(message)
            except Exception as e:
                print(f"\n[ERROR] Error al recibir mensaje del servidor: {e}")
                self.client.close()
                break

    def send_messages(self):
        while True:
            try:
                message = input("")
                if message.upper() == 'SALIR':
                    print("\nDesconectándose del chat...")
                    self.client.close()
                    os._exit(0)
                if message.strip():
                    full_message = f"{self.nickname}: {message}"
                    self.client.send(self.build_message_with_hash(full_message.encode('utf-8')))
            except KeyboardInterrupt:
                print("\nDesconectándose del chat...")
                self.client.close()
                os._exit(0)
            except Exception:
                print("\n[ERROR] No se pudo enviar el mensaje")
                break

    def connect_to_server(self):
        try:
            self.client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
            self.client.connect((self.host, self.port))
            os.system('cls' if os.name == 'nt' else 'clear')
            print("=" * 50)
            print("          CHAT CMD CONECTADO ")
            print("=" * 50)
            print(f"Conectado al servidor: {self.host}:{self.port}")
            print("-" * 50)

            # 1) recibir clave pública del servidor (sin cifrar)
            server_pub_bytes = self.client.recv(4096)
            self.server_public_key = serialization.load_pem_public_key(server_pub_bytes)

            # 2) enviar clave pública del cliente (sin cifrar)
            client_pub_bytes = self.private_key_RSA.public_key().public_bytes(
                encoding=serialization.Encoding.PEM,
                format=serialization.PublicFormat.SubjectPublicKeyInfo
            )
            self.client.send(client_pub_bytes)

            receive_thread = threading.Thread(target=self.receive_messages)
            receive_thread.daemon = True
            receive_thread.start()
            self.send_messages()

        except ConnectionRefusedError:
            print(f"[ERROR] No se pudo conectar al servidor {self.host}:{self.port}")
            print("Asegúrate de que el servidor esté ejecutándose.")
        except Exception as e:
            print(f"[ERROR] Error de conexión: {e}")

    def start_client(self):
        os.system('cls' if os.name == 'nt' else 'clear')
        print("=" * 50)
        print("          BIENVENIDO AL CHAT CMD ")
        print("=" * 50)
        while True:
            self.nickname = input("Ingresa tu nombre de usuario: ").strip()
            if self.nickname:
                break
            print("El nombre no puede estar vacío. Inténtalo de nuevo.")
        print(f"\nConectando como '{self.nickname}' a {self.host}:{self.port}...")
        print("=" * 50)
        self.connect_to_server()

if __name__ == "__main__":
    client = ChatClient()
    client.start_client()
