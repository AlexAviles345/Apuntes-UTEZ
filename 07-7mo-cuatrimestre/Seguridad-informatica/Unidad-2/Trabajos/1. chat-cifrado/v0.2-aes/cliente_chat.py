import socket
import threading
import os
import re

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
        # Variables del encriptado simetrico
        self.key = leer_clave_aes()

        # Variables del sistema
        self.host = host
        self.port = port
        self.nickname = ""
        self.client = None
    
    def encrypt_message(self, message):
        initialization_vector = os.urandom(16)  # nuevo IV único por mensaje

        # Se inicia el algoritmo de cifrado del servidor
        algorithm = algorithms.AES(self.key) # Cifrado simetrico con AES
        mode = modes.CTR(initialization_vector)

        cipher = Cipher(algorithm, mode)
        encryptor = cipher.encryptor()
        
        #Retornar el mensaje cifrado
        ciphertext = encryptor.update(message) + encryptor.finalize()
        return initialization_vector + ciphertext  # enviar IV concatenado al inicio
    
    def decrypt_message(self, message_encrypted):
        initialization_vector = message_encrypted[:16] # los primeros 16 bytes son el IV
        ciphertext = message_encrypted[16:]

        # Se inicia el algoritmo de cifrado del servidor
        algorithm = algorithms.AES(self.key)
        mode = modes.CTR(initialization_vector)

        cipher = Cipher(algorithm, mode)

        decryptor = cipher.decryptor()

        # Desencriptar el mensaje
        return decryptor.update(ciphertext) + decryptor.finalize()
        
    def receive_messages(self):
        """Recibe mensajes del servidor"""
        while True:
            try:
                message = self.decrypt_message(self.client.recv(1024)).decode('utf-8')
                
                if message == 'NICK':
                    # El servidor está pidiendo el nickname
                    self.client.send(self.encrypt_message(self.nickname.encode('utf-8')))

                else:
                    print(message)
                    
            except:
                print("\n[ERROR] Error al recibir mensaje del servidor")
                print("Conexión perdida. Presiona Enter para salir...")
                self.client.close()
                break
    
    def send_messages(self):
        """Envía mensajes al servidor"""
        while True:
            try:
                message = input("")
                
                if message.upper() == 'SALIR':
                    print("\nDesconectándose del chat...")
                    self.client.close()
                    os._exit(0)
                
                if message.strip():  # Solo enviar si no está vacío
                    full_message = f"{self.nickname}: {message}"
                    self.client.send(self.encrypt_message(full_message.encode('utf-8') ))
                    
            except KeyboardInterrupt:
                print("\nDesconectándose del chat...")
                self.client.close()
                os._exit(0)
            except:
                print("\n[ERROR] No se pudo enviar el mensaje")
                break
    
    def connect_to_server(self):
        """Conecta al servidor de chat"""
        try:
            self.client = socket.socket(socket.AF_INET, socket.SOCK_STREAM) # IPv4, TCP
            self.client.connect((self.host, self.port))
            
            # Configurar y mostrar información de conexión
            os.system('cls' if os.name == 'nt' else 'clear')  # Limpiar pantalla
            print("=" * 50)
            print("          CHAT CMD CONECTADO ")
            print("=" * 50)
            print(f"Conectado al servidor: {self.host}:{self.port}")
            print("-" * 50)
            
            # Iniciar hilo para recibir mensajes
            receive_thread = threading.Thread(target=self.receive_messages) # Abre un nuevo proceso en paralelo para escuchar mensajes
            receive_thread.daemon = True # Para cuando termine el programa, la escucha se cierre
            receive_thread.start()
            
            # Iniciar envío de mensajes
            self.send_messages()
            
        except ConnectionRefusedError:
            print(f"[ERROR] No se pudo conectar al servidor {self.host}:{self.port}")
            print("Asegúrate de que el servidor esté ejecutándose.")
        except Exception as e:
            print(f"[ERROR] Error de conexión: {e}")
    
    def start_client(self):
        """Inicia el cliente"""
        os.system('cls' if os.name == 'nt' else 'clear')
        print("=" * 50)
        print("          BIENVENIDO AL CHAT CMD ")
        print("=" * 50)
        
        # Solicitar nickname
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
