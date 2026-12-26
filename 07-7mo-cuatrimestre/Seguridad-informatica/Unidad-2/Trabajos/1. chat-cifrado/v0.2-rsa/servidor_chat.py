import socket
import threading
import datetime

from cryptography.hazmat.primitives.asymmetric import padding, rsa
from cryptography.hazmat.primitives import serialization, hashes

class ChatServer:
    def __init__(self, host='localhost', port=5555):
        self.host = host
        self.port = port
        self.clients = []
        self.nicknames = []
        # lista paralela de claves públicas de cada cliente
        self.client_public_keys = []

        # Crear el par de claves del servidor
        self.private_key = rsa.generate_private_key(public_exponent=65537, key_size=2048)
        # preparar bytes de la clave pública del servidor para enviar
        self.server_public_key_bytes = self.private_key.public_key().public_bytes(
            encoding=serialization.Encoding.PEM,
            format=serialization.PublicFormat.SubjectPublicKeyInfo
        )

    def encrypt_with_public(self, message: bytes, pubkey):
        # RSA chunking (OAEP SHA-256). Cada bloque cifrado tendrá tamaño = key_size_bytes.
        key_size_bytes = (pubkey.key_size + 7) // 8
        # máximo por bloque para OAEP(SHA256)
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

    def decrypt_with_private(self, message_encrypted: bytes):
        # Desencriptar concatenación de bloques RSA (cada bloque = key_size_bytes)
        key_size_bytes = (self.private_key.key_size + 7) // 8
        if len(message_encrypted) % key_size_bytes != 0:
            raise ValueError("Datos cifrados con RSA de tamaño incorrecto")
        decrypted = []
        for i in range(0, len(message_encrypted), key_size_bytes):
            block = message_encrypted[i:i + key_size_bytes]
            dec = self.private_key.decrypt(
                block,
                padding.OAEP(mgf=padding.MGF1(algorithm=hashes.SHA256()),
                             algorithm=hashes.SHA256(), label=None)
            )
            decrypted.append(dec)
        return b"".join(decrypted)

    def broadcast(self, message, sender_client=None):
        for idx, client in enumerate(self.clients):
            if client != sender_client:
                try:
                    client_pub = self.client_public_keys[idx]
                    encrypted = self.encrypt_with_public(message, client_pub)
                    client.send(encrypted)
                except Exception:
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
                message = self.decrypt_with_private(data)
                timestamp = datetime.datetime.now().strftime("%H:%M:%S")
                formatted_message = f"[{timestamp}] ".encode('utf-8') + message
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

                # 3) solicitar nickname cifrado with la clave pública del cliente
                client.send(self.encrypt_with_public("NICK".encode('utf-8'), client_pub))
                # esperar nick (cifrado con clave pública del servidor)
                nick_encrypted = client.recv(4096)
                nickname = self.decrypt_with_private(nick_encrypted).decode('utf-8')

                self.nicknames.append(nickname)
                print(f"[SERVIDOR] Nickname del cliente: {nickname}")

                join_message = f"\n[SISTEMA] {nickname} se ha unido al chat!\n".encode('utf-8')
                self.broadcast(join_message)

                welcome_msg = f"\n¡Bienvenido al chat, {nickname}!\nEscribe tus mensajes y presiona Enter para enviarlos.\nEscribe 'SALIR' para desconectarte.\n".encode('utf-8')
                client.send(self.encrypt_with_public(welcome_msg, client_pub))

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
