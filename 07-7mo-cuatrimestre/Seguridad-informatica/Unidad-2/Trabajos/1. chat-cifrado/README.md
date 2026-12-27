# Chat cifrado

Chat de consola con un servidor y varios clientes. Se hizo en cuatro versiones: primero sin protección y luego con distintos tipos de cifrado. Es un trabajo en equipo.

## Objetivo

Crear un chat con sockets e hilos, y después proteger sus mensajes con cifrado simétrico, cifrado asimétrico y verificación de integridad.

| Requisito | Versión | Estado |
|---|---|---|
| Varios clientes envían y reciben mensajes | Todas | Cumple parcialmente: los envíos muy seguidos se mezclan |
| Cifrado simétrico | [v0.2-aes](v0.2-aes/servidor_chat.py) | Cumple parcialmente: no detecta cambios |
| Cifrado asimétrico | [v0.2-rsa](v0.2-rsa/servidor_chat.py) | Cumple parcialmente: no comprueba la clave del servidor |
| Verificar la integridad con SHA-256 | [v0.3-rsa-y-sha256](v0.3-rsa-y-sha256/servidor_chat.py) | Cumple |

## Cómo funciona

El servidor crea un hilo por cliente. Cuando recibe un mensaje, le agrega la hora y lo reenvía a los demás.

```mermaid
flowchart LR
    A["Cliente: Ana"] -->|mensaje| S["Servidor<br/>localhost:5555"]
    S -->|"hora + mensaje"| L["Cliente: Luis"]
    S -->|"hora + mensaje"| E["Cliente: Eva"]
```

### Las versiones

| Versión | Qué cambia | Qué viaja por la red |
|---|---|---|
| **v0.1-sin-cifrar** | El chat básico | Texto que cualquiera en la red puede leer |
| **v0.2-aes** | AES-256 en modo CTR, con una clave compartida | IV (16 bytes) + mensaje cifrado |
| **v0.2-rsa** | RSA con relleno OAEP. Cada parte tiene su par de claves | Bloques cifrados de 256 bytes |
| **v0.3-rsa-y-sha256** | RSA más un hash SHA-256 cifrado con AES | Hash cifrado (48 bytes) + bloques RSA |

El equipo probó AES y RSA como alternativas, y siguió con RSA para la versión 0.3.

### Conexión en la versión 0.3

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor
    S->>C: Clave pública del servidor
    C->>S: Clave pública del cliente
    S->>C: NICK (cifrado)
    C->>S: Nombre de usuario (cifrado)
    S->>C: Bienvenida (cifrada)
    loop Cada mensaje
        C->>S: Hash cifrado con AES + mensaje cifrado con RSA
        S->>S: Descifra, calcula el hash y compara
        S->>C: Lo reenvía cifrado a cada cliente
    end
```

## Planificación y control de cambios

Antes de programar se escribió una propuesta con tres fases: definir requisitos, hacer un prototipo y documentar. Cada versión se registró en un documento de control de cambios con cinco pasos: solicitar, evaluar, implementar, verificar y aprobar.

| Versión | Cambio | Estado |
|---|---|---|
| 0.1.0 | Chat con sockets | Aprobada |
| 0.2.0 con AES | Cifrado simétrico | Descartada |
| 0.2.0 con RSA | Cifrado asimétrico | Aprobada |
| 0.3.0 | Integridad con SHA-256 | Aprobada |

Ese documento guardaba el MD5 de cada archivo para reconocer su versión. Tenía dos tablas con fechas distintas para las mismas versiones. Un repositorio de Git resuelve las dos cosas: identifica cada cambio y guarda una sola fecha.

## Ejecución

Necesitas Python 3.10 o posterior.

```bash
pip install cryptography python-dotenv
```

Las versiones `v0.2-aes` y `v0.3-rsa-y-sha256` necesitan una clave. Copia `.env.example` como `.env` en esta misma carpeta y sigue sus instrucciones.

Abre una terminal para el servidor y otra por cada cliente:

```bash
cd v0.3-rsa-y-sha256
python servidor_chat.py
python cliente_chat.py
```

Lo que ve Ana cuando entra Luis, escribe y sale:

```text
[SISTEMA] Ana se ha unido al chat!

¡Bienvenido al chat, Ana!
Escribe tus mensajes y presiona Enter para enviarlos.
Escribe 'SALIR' para desconectarte.

[SISTEMA] Luis se ha unido al chat!
[13:14:22] Luis: Que tal, ñandú
[SISTEMA] Luis ha salido del chat
```

### Configuración modificada

Las claves estaban escritas en el código. Se cambió lo siguiente:

- **Clave AES:** ahora se lee de `CHAT_CLAVE_AES`, explicada en [.env.example](.env.example). El programa se detiene si falta o si no mide 64 caracteres.
- **Claves privadas RSA:** ahora se crean al iniciar. También pasaron de 1024 a 2048 bits, porque 1024 ya no se considera seguro.

El resto del código se conserva.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Python 3.12, las cuatro versiones con un servidor y dos clientes, y pruebas para provocar cada error.

### Lo que está bien

- Avanza por versiones y cada una agrega una sola cosa.
- Usa un IV nuevo en cada mensaje de AES.
- Usa RSA con OAEP, que es el relleno recomendado, y divide bien los mensajes largos en bloques.
- El servidor cifra por separado para cada cliente con su clave pública.
- La versión 0.3 descarta los mensajes alterados sin cerrar la conexión.

### Errores y cómo corregirlos

> **Los mensajes seguidos se mezclan o se pierden.** [v0.3, servidor_chat.py](v0.3-rsa-y-sha256/servidor_chat.py#L209), línea 209. Pasa en las cuatro versiones.
> **Por qué está mal:** TCP no separa mensajes y el código supone que cada `recv` trae uno completo. Al enviar 20 seguidos, la versión 0.3 perdió 2 y la de AES solo entregó 7 y desconectó a un cliente. Un mensaje de 5000 letras no llegó en la 0.3.
> **Cómo mejorarlo:** enviar antes el largo de cada mensaje. Con las funciones `enviar` y `recibir` de la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#tcp-no-separa-los-mensajes) llegaron los 20, y también uno de 300 000 bytes.

> **Un cliente que no responde bloquea la entrada de los demás.** [v0.1, servidor_chat.py](v0.1-sin-cifrar/servidor_chat.py#L63-L68), líneas 63 a 68. Pasa en las cuatro versiones.
> **Por qué está mal:** el nombre se pide en el mismo ciclo que acepta conexiones. Si alguien se conecta y no envía nada, nadie más puede entrar.
> **Cómo mejorarlo:** crear el hilo justo después de `accept()` y pedir el nombre dentro de él, con un límite: `client.settimeout(10)`. Al terminar, `client.settimeout(None)`.

> **El servidor confunde los nombres.** [v0.1, servidor_chat.py](v0.1-sin-cifrar/servidor_chat.py#L27), línea 27, y [v0.3, servidor_chat.py](v0.3-rsa-y-sha256/servidor_chat.py#L251-L268), líneas 251 a 268.
> **Por qué está mal:** los clientes y sus nombres están en listas separadas que se desacomodan. En las versiones 0.1 y AES, si hay dos «Ana» y sale la segunda, se borra el nombre de la primera; luego sale Eva y se anuncia que salió Ana. En las versiones con RSA, el cliente se guarda antes de dar su nombre: si se va en ese momento, el siguiente en entrar aparece como desconectado.
> **Cómo mejorarlo:** usar un solo diccionario y agregar al cliente cuando ya se tienen todos sus datos: `self.clients[client] = {"nickname": nickname, "public_key": client_pub}`. También rechazar nombres repetidos.

> **AES-CTR no detecta cambios.** [v0.2-aes, servidor_chat.py](v0.2-aes/servidor_chat.py#L35), línea 35.
> **Por qué está mal:** se puede modificar un mensaje sin conocer la clave. En la prueba, «paga 100» se convirtió en «paga 900» cambiando un byte cifrado, y se descifró sin error.
> **Cómo mejorarlo:** usar AES-GCM, que lanza `InvalidTag` si algo cambió:
>
> ```python
> nonce = os.urandom(12)
> paquete = nonce + AESGCM(clave).encrypt(nonce, mensaje, None)
> ```

> **El cliente acepta cualquier clave pública.** [v0.3, cliente_chat.py](v0.3-rsa-y-sha256/cliente_chat.py#L224-L225), líneas 224 y 225. También pasa en v0.2-rsa.
> **Por qué está mal:** un atacante puede ponerse en medio y enviar su propia clave. En la versión con RSA, un servidor falso leyó el nombre y los mensajes sin que el cliente lo notara.
> **Cómo mejorarlo:** que el cliente ya tenga la huella SHA-256 de la clave del servidor y la compare, o usar TLS con un certificado. Para eso el servidor debe conservar su clave en lugar de crear una cada vez.

> **Cualquiera puede escribir como otra persona.** [v0.3, cliente_chat.py](v0.3-rsa-y-sha256/cliente_chat.py#L202), línea 202. Pasa en las cuatro versiones.
> **Por qué está mal:** el nombre viaja dentro del texto y el servidor lo reenvía sin revisarlo. Ana puede enviar «Luis: …».
> **Cómo mejorarlo:** enviar solo el mensaje y que el servidor agregue el nombre que guardó para esa conexión.

> **El envío general se salta clientes.** [v0.1, servidor_chat.py](v0.1-sin-cifrar/servidor_chat.py#L14-L19), líneas 14 a 19. Pasa en las cuatro versiones.
> **Por qué está mal:** si falla un envío, quita al cliente de la lista que está recorriendo, y el siguiente se queda sin el mensaje. Además, varios hilos usan esas listas sin protección.
> **Cómo mejorarlo:** recorrer una copia con `for client in list(self.clients):` y usar un `threading.Lock` al modificarla.

> **El cliente se queda en un ciclo si el servidor cierra.** [v0.1, cliente_chat.py](v0.1-sin-cifrar/cliente_chat.py#L16-L22), líneas 16 a 22.
> **Por qué está mal:** `recv` devuelve vacío cuando la conexión termina, y el código lo imprime una y otra vez. En medio segundo imprimió más de 200 000 líneas vacías.
> **Cómo mejorarlo:** salir del ciclo si no llegaron datos: `if not datos: break`. Las versiones con RSA ya lo hacen.

### Mejoras opcionales

- **Usar cifrado híbrido.** RSA es lento y convierte un «Hola» en 256 bytes. Conviene usarlo solo para entregar una clave AES distinta a cada cliente, y cifrar con AES-GCM.
- **Un HMAC en lugar del hash cifrado.** Es la herramienta hecha para comprobar la integridad con una clave compartida. Con AES-GCM ya no haría falta.
- **Aclarar qué puede leer el servidor.** Descifra todos los mensajes, así que no es un cifrado de extremo a extremo.
- Escribir `except Exception` o el error concreto en vez de `except:`, que oculta cualquier falla.

## Conceptos para repasar

- [Sockets y flujo de bytes](../../Guia%20de%20estudio%20-%20Teoria.md#2-sockets)
- [Hilos y datos compartidos](../../Guia%20de%20estudio%20-%20Teoria.md#3-hilos)
- [Cifrado híbrido](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#8-cuál-usar)
- [HMAC y firma digital](../../Guia%20de%20estudio%20-%20Teoria.md#7-saber-quién-envió-un-mensaje)

[Volver a los trabajos](../README.md)
