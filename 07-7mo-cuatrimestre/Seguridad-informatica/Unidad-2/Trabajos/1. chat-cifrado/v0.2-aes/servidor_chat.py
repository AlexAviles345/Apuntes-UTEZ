import socket
import threading
import datetime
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


class ChatServer:
    def __init__(self, host='localhost', port=5555):
        # Variables del encriptado simetrico
        self.key = leer_clave_aes()

        # Variables del sistema
        self.host = host
        self.port = port
        self.clients = []
        self.nicknames = []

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
    

    def broadcast(self, message, sender_client=None):
        """Envía un mensaje a todos los clientes conectados"""
        for client in self.clients:
            if client != sender_client:  # No enviar el mensaje de vuelta al remitente
                try:
                    client.send(self.encrypt_message(message))
                except:
                    self.remove_client(client)
    
    def remove_client(self, client):
        """Remueve un cliente desconectado"""
        if client in self.clients:
            index = self.clients.index(client)
            self.clients.remove(client)
            nickname = self.nicknames[index]
            self.nicknames.remove(nickname)
            
            # Notificar a otros usuarios que alguien se desconectó
            disconnect_msg = f"\n[SISTEMA] {nickname} ha salido del chat\n".encode('utf-8')
            self.broadcast(disconnect_msg)
            print(f"[SERVIDOR] {nickname} se desconectó")
            client.close()
    
    def handle_client(self, client):
        """Maneja los mensajes de un cliente específico"""
        while True:
            try:
                message = self.decrypt_message(client.recv(1024))
                if message:
                    # Agregar timestamp al mensaje
                    timestamp = datetime.datetime.now().strftime("%H:%M:%S")
                    formatted_message = f"[{timestamp}] ".encode('utf-8') + message
                    self.broadcast(formatted_message, client)
                else:
                    self.remove_client(client)
                    break
            except:
                self.remove_client(client)
                break
    
    def start_server(self):
        """Inicia el servidor"""
        server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
        server.bind((self.host, self.port))
        server.listen()
        
        print(f"[SERVIDOR] Servidor iniciado en {self.host}:{self.port}")
        print("[SERVIDOR] Esperando conexiones...")
        
        while True:
            try:
                client, address = server.accept()
                print(f"[SERVIDOR] Conectado con {str(address)}")
                
                # Solicitar nickname
                client.send(self.encrypt_message("NICK".encode('utf-8')))
                nickname = self.decrypt_message(client.recv(1024)).decode('utf-8')
                
                # Agregar cliente a las listas
                self.nicknames.append(nickname)
                self.clients.append(client)
                
                print(f"[SERVIDOR] Nickname del cliente: {nickname}")
                
                # Notificar a todos que alguien se conectó
                join_message = f"\n[SISTEMA] {nickname} se ha unido al chat!\n".encode('utf-8')
                self.broadcast(join_message)
                
                # Enviar mensaje de bienvenida al nuevo usuario
                welcome_msg = f"\n¡Bienvenido al chat, {nickname}!\nEscribe tus mensajes y presiona Enter para enviarlos.\nEscribe 'SALIR' para desconectarte.\n".encode('utf-8')
                client.send(self.encrypt_message(welcome_msg))
                
                # Iniciar hilo para manejar este cliente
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
