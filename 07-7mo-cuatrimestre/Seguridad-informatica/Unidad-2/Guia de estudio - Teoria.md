# Comunicación segura, hash y plan de ciberseguridad

Cómo se comunican dos programas por la red, cómo se comprueba que un mensaje no cambió, cómo se guardan los secretos y cómo organiza su seguridad una empresa.

## Tabla de Contenidos

1. [Python en esta unidad](#1-python-en-esta-unidad)
2. [Sockets](#2-sockets)
3. [Hilos](#3-hilos)
4. [Valores fijos en el código](#4-valores-fijos-en-el-código)
5. [Funciones hash](#5-funciones-hash)
6. [Guardar contraseñas](#6-guardar-contraseñas)
7. [Saber quién envió un mensaje](#7-saber-quién-envió-un-mensaje)
8. [Cadena de bloques](#8-cadena-de-bloques)
9. [Iniciar sesión con otra cuenta](#9-iniciar-sesión-con-otra-cuenta)
10. [Plan maestro de ciberseguridad](#10-plan-maestro-de-ciberseguridad)
11. [Glosario](#11-glosario)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Python en esta unidad

Python es un lenguaje de alto nivel, interpretado y de código abierto. Funciona en Windows, macOS y Linux. Se usa en desarrollo web, análisis de datos, inteligencia artificial y automatización.

Para estos temas tiene una ventaja: ya incluye casi todo.

| Módulo | Para qué | ¿Se instala? |
|---|---|---|
| `socket` | Comunicar programas por la red | No |
| `threading` | Hacer varias cosas a la vez | No |
| `hashlib` | Calcular hash | No |
| `hmac` | Comprobar quién creó un mensaje | No |
| `secrets` | Crear claves al azar | No |
| `cryptography` | Cifrar con AES, RSA y curva elíptica | `pip install cryptography` |

Para crear claves usa `secrets` u `os.urandom`. **`random` no sirve para seguridad**: sus valores se pueden predecir.

---

## 2. Sockets

Un *socket* es un extremo de una conexión de red. Se identifica con una dirección y un puerto, como `localhost:5555`.

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor
    S->>S: bind y listen: ocupa el puerto y espera
    C->>S: connect
    S->>S: accept: crea un socket para ese cliente
    C->>S: sendall(datos)
    S->>C: sendall(respuesta)
    C->>S: close
```

| | TCP | UDP |
|---|---|---|
| Conexión | Sí | No |
| Llega completo y en orden | Sí | No se garantiza |
| Ejemplos | Páginas web, chat, correo | Videollamadas, juegos, DNS |

### TCP no separa los mensajes

Es el error más común. TCP entrega un **flujo de bytes**, no mensajes. Dos envíos pueden llegar juntos y uno largo puede llegar en partes:

```text
Se envía:   "Hola"  "¿Cómo estás?"
Se recibe:  "Hola¿Cómo e"  "stás?"
```

La solución es avisar antes cuánto mide cada mensaje:

```python
import socket
import struct
import threading

def enviar(conexion, datos: bytes):
    conexion.sendall(struct.pack("!I", len(datos)) + datos)  # 4 bytes con el largo

def recibir_exacto(conexion, cantidad: int) -> bytes:
    partes = b""
    while len(partes) < cantidad:
        parte = conexion.recv(cantidad - len(partes))
        if not parte:
            raise ConnectionError("La otra parte cerró la conexión")
        partes += parte
    return partes

def recibir(conexion, maximo=1_000_000) -> bytes:
    largo = struct.unpack("!I", recibir_exacto(conexion, 4))[0]
    if largo > maximo:
        raise ValueError("Mensaje demasiado grande")
    return recibir_exacto(conexion, largo)

servidor = socket.create_server(("localhost", 0))  # 0: el sistema elige un puerto libre

def atender():
    conexion, _ = servidor.accept()
    with conexion:
        for _ in range(2):
            print("Servidor recibió:", recibir(conexion).decode("utf-8"))

hilo = threading.Thread(target=atender)
hilo.start()
with socket.create_connection(servidor.getsockname()) as cliente:
    enviar(cliente, "Hola".encode("utf-8"))
    enviar(cliente, "¿Cómo estás?".encode("utf-8"))
hilo.join()
servidor.close()
```

- `sendall` envía todo. `send` puede enviar solo una parte.
- Si `recv` devuelve `b""`, la otra parte cerró la conexión. Si no lo revisas, el ciclo se repite sin fin.

---

## 3. Hilos

Un **hilo** (*thread*) es una línea de ejecución dentro de un programa. Con varios, un servidor atiende a un cliente mientras espera a otro.

```python
import threading
import time

def descargar(nombre):
    time.sleep(1)          # simula la espera de la red
    print("Listo:", nombre)

inicio = time.time()
hilos = [threading.Thread(target=descargar, args=(f"archivo {i}",)) for i in range(3)]
for hilo in hilos:
    hilo.start()           # empieza sin esperar
for hilo in hilos:
    hilo.join()            # espera a que termine
print(f"Total: {time.time() - inicio:.0f} s")   # 1 s, no 3
```

### Concurrencia no es paralelismo

- **Concurrencia:** avanzar en varias tareas, alternando entre ellas.
- **Paralelismo:** ejecutarlas en el mismo instante, en varios núcleos.

En CPython, la versión más usada de Python, existe el **GIL**: un bloqueo que deja ejecutar código Python a un solo hilo a la vez. Mientras un hilo espera la red o el disco, suelta el GIL y otro avanza.

| | Hilos (`threading`) | Procesos (`multiprocessing`) |
|---|---|---|
| Memoria | Compartida | Separada |
| Costo de crearlos | Bajo | Mayor |
| Conviene para | Esperar: red, archivos, bases de datos | Calcular: imágenes, simulaciones |
| Riesgo | Que dos cambien el mismo dato | Pasar datos entre ellos cuesta más |

Desde Python 3.13 hay una versión opcional sin GIL. La que se instala por defecto lo conserva.

### Proteger los datos compartidos

Si dos hilos modifican la misma lista, el resultado puede quedar mal. Un `Lock` deja pasar a uno a la vez:

```python
import threading

clientes = []
candado = threading.Lock()

def agregar(cliente):
    with candado:
        clientes.append(cliente)

def enviar_a_todos(mensaje):
    with candado:
        copia = list(clientes)   # se recorre una copia
    for cliente in copia:
        print(cliente, "<-", mensaje)

agregar("Ana")
agregar("Luis")
enviar_a_todos("Hola")
```

Tampoco quites elementos de una lista mientras la recorres: `for` se salta el siguiente.

---

## 4. Valores fijos en el código

*Hardcodear* es escribir dentro del código un valor que debería venir de fuera: una contraseña, una dirección o una ruta.

| Problema | Ejemplo |
|---|---|
| **Seguridad** | Quien ve el código ve la contraseña. En Git queda en el historial aunque la borres después |
| **Mantenimiento** | Para cambiar un valor hay que buscarlo en todos los archivos |
| **Rigidez** | El programa no funciona en otro equipo sin editarlo |

No todo valor fijo está mal. Un título o el número de días de la semana pueden quedarse en el código.

### Variables de entorno

```python
import os

host = os.getenv("DB_HOST", "localhost")   # no es secreto: puede tener un valor por defecto
clave = os.getenv("DB_PASSWORD")           # es secreto: sin valor por defecto

if not clave:
    raise SystemExit("Falta DB_PASSWORD. Revisa el archivo .env.example")

print("Conectando a", host)
```

**Los secretos no llevan valor por defecto.** Si falta la contraseña, es mejor que el programa se detenga a que funcione con una que todos conocen.

### Archivos `.env`

| Archivo | Contiene | ¿Se sube a Git? |
|---|---|---|
| `.env` | Los valores reales | No. Va en `.gitignore` |
| `.env.example` | Los nombres y una explicación | Sí |

La biblioteca `python-dotenv` lee el `.env` al iniciar. En un sistema en producción conviene un gestor de secretos, como los de AWS, Azure o Google Cloud.

**Si subiste una clave por error, cámbiala.** Borrarla del archivo no basta.

---

## 5. Funciones hash

Una función hash convierte cualquier dato en un resultado de tamaño fijo. Es como una huella digital.

```python
import hashlib

for texto in ("Hola Mundo", "hola Mundo"):
    print(texto, hashlib.sha256(texto.encode("utf-8")).hexdigest())
```

```text
Hola Mundo c3a4a2e49d91f2177113a9adfcb9ef9af9679dc4557a0a3a4602e1bd39a6f481
hola Mundo 00256edc2cabb60f547b376373e936ac4a5ba78a0ca00960eea3703ac2a707c5
```

Cambió una letra y el resultado es otro por completo.

| Propiedad | Significado |
|---|---|
| **Determinista** | El mismo dato da siempre el mismo hash |
| **De un solo sentido** | No hay forma práctica de volver al dato |
| **Efecto avalancha** | Un cambio mínimo altera todo el resultado |
| **Resistente a colisiones** | Es inviable encontrar dos datos con el mismo hash |

Las colisiones siempre existen: hay infinitos datos y un número limitado de resultados. Lo importante es que **nadie pueda encontrarlas**.

`hexdigest()` devuelve texto hexadecimal. `digest()` devuelve los bytes: la mitad de largo.

### Las familias

| Algoritmo | Año | Bits | Situación |
|---|---|---|---|
| **MD5** | 1992 | 128 | Roto. Se crean colisiones en segundos |
| **SHA-0** | 1993 | 160 | Retirado al poco tiempo |
| **SHA-1** | 1995 | 160 | Roto. En 2017 se publicó la primera colisión práctica |
| **SHA-2** | 2001 | 224, 256, 384, 512 | Seguro. SHA-256 es el más usado |
| **SHA-3** | 2015 | 224, 256, 384, 512 | Seguro. Su diseño interno es distinto: construcción de esponja |

SHA-3 no salió porque SHA-2 fallara. Es un respaldo por si algún día se le encuentra una debilidad.

### ¿Se puede usar MD5?

Solo para detectar daños **accidentales**, como una descarga incompleta, o para encontrar archivos repetidos. No sirve si alguien podría modificar el archivo a propósito. Si empiezas algo nuevo, usa SHA-256.

### Comprobar un archivo

```python
import hashlib
from pathlib import Path

archivo = Path("ejemplo.txt")
archivo.write_text("contenido", encoding="utf-8")

with archivo.open("rb") as f:
    print(hashlib.file_digest(f, "sha256").hexdigest())   # Python 3.11 o posterior

archivo.unlink()
```

Compara el resultado con el que publica el sitio de descarga. Si un atacante controla ese sitio, puede cambiar los dos. Por eso los proyectos importantes también **firman** sus archivos.

---

## 6. Guardar contraseñas

Una contraseña nunca se guarda en texto plano. **Tampoco basta con SHA-256**: es tan rápido que un atacante puede probar miles de millones de contraseñas por segundo.

Se usan funciones **lentas a propósito** y con **sal**, un valor al azar distinto para cada persona. Así, dos personas con la misma contraseña tienen hash distintos.

| Función | Nota |
|---|---|
| **Argon2id** | La primera opción en sistemas nuevos |
| **scrypt** | Usa mucha memoria. Viene en `hashlib` |
| **bcrypt** | Muy usada. Solo toma en cuenta los primeros 72 bytes |

```python
import hashlib
import hmac
import os

def crear(contrasena: str) -> tuple[bytes, bytes]:
    sal = os.urandom(16)
    return sal, hashlib.scrypt(contrasena.encode("utf-8"), salt=sal, n=2**14, r=8, p=5)

def comprobar(contrasena: str, sal: bytes, guardado: bytes) -> bool:
    nuevo = hashlib.scrypt(contrasena.encode("utf-8"), salt=sal, n=2**14, r=8, p=5)
    return hmac.compare_digest(nuevo, guardado)

sal, guardado = crear("una frase larga y facil de recordar")
print(comprobar("una frase larga y facil de recordar", sal, guardado))   # True
print(comprobar("otra cosa", sal, guardado))                             # False
```

En la base se guardan la sal y el resultado. La sal no es secreta.

---

## 7. Saber quién envió un mensaje

Un hash detecta cambios, pero **no dice quién lo calculó**. Si alguien modifica el mensaje, también puede calcular el hash nuevo.

| Técnica | Detecta cambios | Comprueba el origen | Qué necesita |
|---|---|---|---|
| Hash solo | Sí, si el hash llega por un medio confiable | No | Nada |
| **HMAC** | Sí | Sí, entre quienes tienen la clave | Una clave compartida |
| **Firma digital** | Sí | Sí, ante cualquiera | Un par de claves |

```python
import hashlib
import hmac
import secrets

clave = secrets.token_bytes(32)
mensaje = b"Transferir 100"
codigo = hmac.new(clave, mensaje, hashlib.sha256).digest()

def valido(recibido, codigo_recibido):
    esperado = hmac.new(clave, recibido, hashlib.sha256).digest()
    return hmac.compare_digest(esperado, codigo_recibido)

print(valido(b"Transferir 100", codigo))   # True
print(valido(b"Transferir 900", codigo))   # False
```

`compare_digest` tarda lo mismo sin importar cuántos bytes coincidan. Con `==`, un atacante podría medir el tiempo para ir adivinando.

AES-GCM ya incluye esta comprobación. Por eso se recomienda en la [Unidad 1](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#el-modo-también-importa).

---

## 8. Cadena de bloques

Una cadena de bloques (*blockchain*) es una lista en la que cada bloque guarda el hash del anterior.

```mermaid
flowchart LR
    G["Bloque 0<br/>génesis<br/>hash: 00a1"] --> B1["Bloque 1<br/>anterior: 00a1<br/>hash: 00f7"]
    B1 --> B2["Bloque 2<br/>anterior: 00f7<br/>hash: 003c"]
```

Si alguien cambia el bloque 1, su hash cambia y ya no coincide con el que guardó el bloque 2.

### Prueba de trabajo

Para agregar un bloque hay que encontrar un número, el *nonce*, que haga que el hash empiece con cierta cantidad de ceros. No hay atajos: se prueba uno por uno.

```python
import hashlib

def minar(datos: str, dificultad: int):
    nonce = 0
    while True:
        resultado = hashlib.sha256(f"{datos}{nonce}".encode("utf-8")).hexdigest()
        if resultado.startswith("0" * dificultad):
            return nonce, resultado
        nonce += 1

for dificultad in (1, 2, 3, 4):
    print(dificultad, *minar("Ana paga 5 a Luis", dificultad))
```

Cada cero más multiplica por 16 los intentos necesarios. Encontrarlo cuesta. Comprobarlo toma un solo cálculo.

### Qué la hace confiable

El hash por sí solo **no impide** que alguien cambie un bloque y vuelva a calcular los siguientes. La protección viene de juntar varias piezas:

- **Hash enlazados**, que muestran el cambio.
- **Prueba de trabajo**, que hace caro rehacer la cadena.
- **Muchas copias**: hay que convencer a la mayoría de la red.
- **Firmas digitales**: solo el dueño puede gastar su saldo.

Con una sola copia en un solo equipo, una base de datos con respaldos suele ser mejor opción.

---

## 9. Iniciar sesión con otra cuenta

«Continuar con Google» permite entrar a una aplicación sin darle la contraseña de Google.

- **OAuth 2.0** da **permiso** para usar algo: leer el calendario, por ejemplo.
- **OpenID Connect** se agrega encima y dice **quién es** la persona.

```mermaid
sequenceDiagram
    participant U as Persona
    participant A as Tu aplicación
    participant G as Google
    U->>A: Iniciar sesión
    A->>U: Redirige a Google con un valor state al azar
    U->>G: Escribe su contraseña en Google y acepta
    G->>U: Regresa a tu aplicación con un código
    U->>A: Código y state
    A->>A: Comprueba que el state sea el mismo
    A->>G: Código y secreto del cliente
    G->>A: Tokens e identidad
    A->>U: Sesión iniciada
```

| Concepto | Qué es |
|---|---|
| `client_id` | Identifica tu aplicación. No es secreto |
| `client_secret` | Demuestra que es tu aplicación. Solo vive en el servidor |
| `redirect_uri` | A dónde regresa Google. Debe estar registrada |
| `state` | Valor al azar que evita que otro sitio inicie el proceso por ti |
| `scope` | Los permisos que se piden. Pide solo los necesarios |

---

## 10. Plan maestro de ciberseguridad

Es la hoja de ruta con la que una organización protege lo que tiene de valor. Necesita el apoyo de la dirección y participa toda la empresa, no solo el área de sistemas. Suele dirigirlo quien ocupa el puesto de **CISO**, responsable de la seguridad de la información.

```mermaid
flowchart LR
    A["1. Evaluar"] --> B["2. Planificar"] --> C["3. Implementar"] --> D["4. Monitorear"] --> E["5. Mejorar"]
    E --> A
```

| Etapa | Qué se hace | Qué se obtiene |
|---|---|---|
| **1. Evaluar** | Listar activos, vulnerabilidades y amenazas | Inventario y mapa de riesgos |
| **2. Planificar** | Definir objetivos, elegir un marco y escribir políticas | Plan con prioridades y responsables |
| **3. Implementar** | Instalar controles y capacitar al personal | Medidas funcionando |
| **4. Monitorear** | Detectar actividad extraña, instalar parches, buscar fallas | Alertas y reportes |
| **5. Mejorar** | Medir, auditar y aprender de los incidentes | Plan actualizado |

### Priorizar los riesgos

`Riesgo = probabilidad × impacto`, cada uno del 1 al 5:

| Riesgo | Probabilidad | Impacto | Resultado | Qué hacer |
|---|---|---|---|---|
| Phishing al personal | 5 | 4 | 20 | Capacitar y activar MFA |
| Pérdida de datos sin respaldo | 3 | 5 | 15 | Respaldos separados y probados |
| Falla del aire acondicionado del servidor | 2 | 3 | 6 | Revisión periódica |

Los números son un ejemplo. Un riesgo se puede **reducir**, **evitar**, **transferir** (con un seguro) o **aceptar**.

### Marcos de referencia

**ISO/IEC 27001** dice cómo gestionar la seguridad de la información. Una empresa se puede certificar.

**NIST Cybersecurity Framework** es una guía voluntaria. La versión 2.0, de 2024, tiene **seis** funciones. La anterior tenía cinco:

| Función | Pregunta que responde |
|---|---|
| **Gobernar** (nueva) | ¿Quién decide y con qué reglas? |
| **Identificar** | ¿Qué tenemos y qué riesgos hay? |
| **Proteger** | ¿Cómo lo evitamos? |
| **Detectar** | ¿Cómo nos enteramos? |
| **Responder** | ¿Qué hacemos cuando pasa? |
| **Recuperar** | ¿Cómo volvemos a operar? |

### Responder a un incidente

1. **Detectar** qué ocurre y anotarlo.
2. **Contener:** aislar el equipo para que no se extienda.
3. **Erradicar** la causa: cerrar la entrada y quitar el programa dañino.
4. **Recuperar** desde un respaldo sano.
5. **Aprender:** qué falló y qué se cambia.

Si se afectaron datos personales, quizá haya que [avisar a las personas](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#10-protección-de-datos-personales-en-méxico).

---

## 11. Glosario

| Término | Significado |
|---|---|
| **Socket** | Extremo de una conexión de red |
| **Hilo** | Línea de ejecución dentro de un programa |
| **GIL** | Bloqueo que deja ejecutar código Python a un hilo a la vez |
| **Colisión** | Dos datos distintos con el mismo hash |
| **Sal** | Valor al azar que se agrega a una contraseña antes de su hash |
| ***Token*** | Dato que demuestra un permiso o una sesión |
| **Activo crítico** | Lo que la organización no puede permitirse perder |
| **Postura de seguridad** | Qué tan protegida está una organización en este momento |

---

## 12. Preguntas de repaso

<details>
<summary>Un cliente envía dos mensajes seguidos y el servidor recibe uno solo. ¿Por qué?</summary>

TCP entrega un flujo de bytes, no mensajes. Hay que enviar antes el largo de cada uno, o separarlos con un delimitador.
</details>

<details>
<summary>¿Los hilos aceleran un cálculo pesado en Python?</summary>

Con la versión normal, no: el GIL deja trabajar a uno a la vez. Para cálculos convienen varios procesos.
</details>

<details>
<summary>¿Por qué no se guarda una contraseña con SHA-256?</summary>

Porque es muy rápido y permite probar miles de millones por segundo. Se usa Argon2id, scrypt o bcrypt, que son lentos y llevan sal.
</details>

<details>
<summary>Recibes un archivo y su hash en el mismo correo. ¿Prueba que nadie lo cambió?</summary>

No. Quien pudo cambiar el archivo también pudo cambiar el hash. Hace falta un HMAC o una firma.
</details>

<details>
<summary>¿Qué hace <code>os.getenv("CLAVE", "1234")</code> y por qué es mala idea?</summary>

Usa <code>1234</code> si falta la variable. El programa parece funcionar, pero con una clave que cualquiera puede leer en el código.
</details>

<details>
<summary>En una cadena de bloques guardada en una sola computadora, ¿se puede alterar un dato sin que se note?</summary>

Sí. Se cambia el dato y se vuelven a minar los bloques siguientes. Lo que lo impide es que haya muchas copias independientes.
</details>

<details>
<summary>¿Para qué sirve <code>state</code> en el inicio de sesión con Google?</summary>

Para comprobar que la respuesta corresponde a una solicitud que hizo esta misma persona desde esta aplicación.
</details>

<details>
<summary>¿Qué función agregó la versión 2.0 del marco de NIST?</summary>

Gobernar: quién decide, con qué reglas y con qué responsabilidades.
</details>

---

## 13. Para profundizar

- [Sockets en Python](https://docs.python.org/es/3/howto/sockets.html), guía oficial.
- [threading](https://docs.python.org/es/3/library/threading.html) y [hashlib](https://docs.python.org/es/3/library/hashlib.html) en la documentación de Python.
- [Guía de OWASP para guardar contraseñas](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html), en inglés.
- [NIST Cybersecurity Framework](https://www.nist.gov/cyberframework), en inglés.
- [Iniciar sesión con Google mediante OpenID Connect](https://developers.google.com/identity/openid-connect/openid-connect?hl=es-419).

[Trabajos de la unidad](Trabajos/README.md) · [Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
