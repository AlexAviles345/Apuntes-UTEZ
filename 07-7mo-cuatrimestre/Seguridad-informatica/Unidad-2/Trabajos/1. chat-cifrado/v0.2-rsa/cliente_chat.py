import socket
import threading
import os

from cryptography.hazmat.primitives.asymmetric import padding, rsa
from cryptography.hazmat.primitives import serialization, hashes

class ChatClient:
    def __init__(self, host='localhost', port=5555):
        self.host = host
        self.port = port
        self.nickname = ""
        self.client = None

        # Crear el par de claves del cliente
        self.private_key = rsa.generate_private_key(public_exponent=65537, key_size=2048)

        # server_public_key quedará definida al conectar
        self.server_public_key = None

    def encrypt_with_server(self, message: bytes):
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

    def decrypt_with_private(self, message_encrypted: bytes):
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

    def receive_messages(self):
        while True:
            try:
                data = self.client.recv(4096)
                if not data:
                    print("\n[ERROR] Conexión cerrada por el servidor")
                    self.client.close()
                    break
                message = self.decrypt_with_private(data).decode('utf-8')
                if message == 'NICK':
                    # solicitaron nickname: enviar cifrado con clave pública del servidor
                    self.client.send(self.encrypt_with_server(self.nickname.encode('utf-8')))
                else:
                    print(message)
            except Exception:
                print("\n[ERROR] Error al recibir mensaje del servidor")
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
                    self.client.send(self.encrypt_with_server(full_message.encode('utf-8')))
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
            client_pub_bytes = self.private_key.public_key().public_bytes(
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
