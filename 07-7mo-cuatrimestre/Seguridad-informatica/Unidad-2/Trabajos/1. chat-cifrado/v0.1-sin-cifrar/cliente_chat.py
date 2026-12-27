import socket
import threading
import os

class ChatClient:
    def __init__(self, host='localhost', port=5555):
        self.host = host
        self.port = port
        self.nickname = ""
        self.client = None
        
    def receive_messages(self):
        """Recibe mensajes del servidor"""
        while True:
            try:
                message = self.client.recv(1024).decode('utf-8')
                
                if message == 'NICK':
                    # El servidor está pidiendo el nickname
                    self.client.send(self.nickname.encode('utf-8'))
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
                    self.client.send(full_message.encode('utf-8'))
                    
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
