# Registro de eventos y análisis de código

Dos formas de encontrar problemas: leer lo que la aplicación anotó mientras funcionaba y revisar su código con una herramienta. Se usan Loguru, Django, Docker y SonarQube.

## Tabla de Contenidos

1. [Para qué sirve un registro](#1-para-qué-sirve-un-registro)
2. [Niveles](#2-niveles)
3. [Qué anotar](#3-qué-anotar)
4. [Qué no anotar](#4-qué-no-anotar)
5. [Registro en Python](#5-registro-en-python)
6. [Loguru con Django](#6-loguru-con-django)
7. [Rotar, conservar y comprimir](#7-rotar-conservar-y-comprimir)
8. [Inyección en el registro](#8-inyección-en-el-registro)
9. [Leer una traza de error](#9-leer-una-traza-de-error)
10. [Investigar un registro](#10-investigar-un-registro)
11. [Análisis de código con SonarQube](#11-análisis-de-código-con-sonarqube)
12. [Instalar SonarQube con Docker](#12-instalar-sonarqube-con-docker)
13. [Analizar un proyecto](#13-analizar-un-proyecto)
14. [Leer y exportar los resultados](#14-leer-y-exportar-los-resultados)
15. [Problemas frecuentes](#15-problemas-frecuentes)
16. [Glosario](#16-glosario)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Para qué sirve un registro

Un **registro** (*log*) es la lista ordenada de lo que hizo la aplicación. Es como la caja negra de un avión: nadie la mira a diario, pero cuando algo falla es lo primero que se busca.

| Uso | Pregunta que responde |
|---|---|
| **Corregir** | ¿En qué línea falló y con qué datos? |
| **Seguridad** | ¿Quién intentó entrar y desde dónde? |
| **Auditoría** | ¿Quién cambió este precio? |
| **Operación** | ¿Desde cuándo está lento? |

Un registro que nadie revisa tampoco sirve. OWASP incluye la **falta de registro y de alertas** entre los diez riesgos principales: muchos ataques se descubren tarde porque nadie se enteró.

---

## 2. Niveles

Cada mensaje tiene un nivel. Al configurar un nivel se guardan ese y los superiores.

| Nivel | Número en Loguru | Cuándo se usa | Ejemplo |
|---|---|---|---|
| `DEBUG` | 10 | Detalle para programar | "Se recibieron 3 productos" |
| `INFO` | 20 | Algo normal e importante | "Pedido 1042 creado" |
| `WARNING` | 30 | Algo raro, pero sigue funcionando | "Tercer intento fallido" |
| `ERROR` | 40 | Una operación falló | "No se pudo guardar el pedido" |
| `CRITICAL` | 50 | El sistema no puede seguir | "Sin conexión con la base" |

En producción se usa `INFO`; en tu computadora, `DEBUG`.

> Un dato incorrecto del usuario es `INFO` o `WARNING`, no `ERROR`. Si todo es error, los errores de verdad se pierden entre los demás.

---

## 3. Qué anotar

Cada línea debe responder cuatro preguntas:

| Pregunta | Datos |
|---|---|
| **Cuándo** | Fecha, hora y zona horaria |
| **Dónde** | Aplicación, módulo y línea |
| **Quién** | Usuario y dirección IP |
| **Qué** | Acción, resultado y gravedad |

Ayuda mucho agregar un **identificador de petición**: un número que se repite en todas las líneas de una misma petición y permite seguirla.

Eventos que siempre conviene guardar:

- Inicios de sesión, correctos y fallidos, y cierres de sesión.
- Accesos denegados (401 y 403).
- Datos rechazados por la validación.
- Cambios de contraseña, permisos o configuración.
- Errores inesperados, con su traza.
- Acciones delicadas: pagos, bajas, exportar datos.

---

## 4. Qué no anotar

| Dato | Qué hacer |
|---|---|
| Contraseñas, *tokens*, cookies de sesión, claves de API | Nunca |
| Números de tarjeta y cuentas de banco | Nunca. Si hace falta, los últimos 4 dígitos |
| CURP, domicilio, datos de salud | Usar el identificador interno de la persona |
| Cadenas de conexión | Solo el nombre del servidor |

El registro suele tener menos protección que la base: lo leen más personas, se copia y se envía por correo. **Se trata como un archivo confidencial.**

Cuidado con guardar la petición completa: en `/login` incluye la contraseña.

---

## 5. Registro en Python

Python trae el módulo `logging`:

```python
import logging

logging.basicConfig(
    filename='app.log',
    level=logging.INFO,
    format='%(asctime)s | %(levelname)-8s | %(name)s:%(lineno)d - %(message)s',
)
registro = logging.getLogger(__name__)

registro.info('Pedido creado id=%s', 1042)
```

**Loguru** es una biblioteca que hace lo mismo con menos configuración. Se instala con `pip install loguru`.

```python
from loguru import logger

logger.remove()      # Quita la salida por defecto, que es la consola
logger.add('logs/app.log', level='INFO', rotation='10 MB', retention='90 days',
           compression='zip', diagnose=False)

logger.info('Pedido creado id={} usuario_id={}', 1042, 7)

try:
    1 / 0
except ZeroDivisionError:
    logger.exception('No se pudo calcular el descuento')
```

`logger.exception` se usa dentro de un `except`: guarda el mensaje **y la traza completa**.

Cada destino que se agrega con `add` se llama ***sink*** y puede ser un archivo, la consola o una función. Cada uno tiene su propio nivel.

| | `logging` | Loguru |
|---|---|---|
| Instalación | Ya viene con Python | `pip install loguru` |
| Configuración | Varias piezas: *logger*, *handler* y *formatter* | Un solo `add` |
| Rotación | Con otra clase | Con un parámetro |
| Lo usan las bibliotecas | Sí, casi todas | No. Hay que redirigirlas |

---

## 6. Loguru con Django

Django escribe con `logging`. Para que sus mensajes lleguen a Loguru hace falta un intermediario:

```mermaid
flowchart LR
    D["Django<br>404, errores 500"] --> L["logging"] --> I["InterceptorHandler"] --> G["Loguru"]
    V["Tus vistas"] --> G
    G --> A["app.log"]
    G --> E["error.log"]
```

**1. El intermediario**, en `backend/interceptor.py`:

```python
import inspect
import logging

from loguru import logger


class InterceptorHandler(logging.Handler):
    def emit(self, record):
        try:
            nivel = logger.level(record.levelname).name
        except ValueError:
            nivel = record.levelno

        # Busca la línea que escribió el mensaje, no la de este archivo
        marco, profundidad = inspect.currentframe(), 0
        while marco and (profundidad == 0 or marco.f_code.co_filename == logging.__file__):
            marco = marco.f_back
            profundidad += 1

        logger.opt(depth=profundidad, exception=record.exc_info).log(nivel, record.getMessage())
```

**2. La configuración**, al final de `settings.py`:

```python
LOGS = BASE_DIR / 'logs'
FORMATO = '{time:YYYY-MM-DD HH:mm:ss.SSS ZZ} | {level: <8} | {name}:{function}:{line} - {message}'

logger.configure(handlers=[
    {'sink': LOGS / 'app.log', 'level': 'DEBUG' if DEBUG else 'INFO', 'format': FORMATO,
     'rotation': '10 MB', 'retention': '90 days', 'compression': 'zip', 'diagnose': DEBUG},
    {'sink': LOGS / 'error.log', 'level': 'ERROR', 'format': FORMATO,
     'rotation': '10 MB', 'retention': '180 days', 'compression': 'zip', 'diagnose': DEBUG},
])

LOGGING = {
    'version': 1,
    'disable_existing_loggers': False,
    'handlers': {'loguru': {'class': 'backend.interceptor.InterceptorHandler'}},
    'root': {'handlers': ['loguru'], 'level': 'INFO'},
}
```

Tres errores que no muestran ningún aviso:

| Error | Qué pasa |
|---|---|
| Escribir `LOGGING_CONFIG = None` | Django **ignora** `LOGGING`. El intermediario nunca se conecta |
| Un archivo por nivel y olvidar uno | Los mensajes de ese nivel se pierden |
| Dejar `diagnose=True` en producción | Se escriben los **valores de las variables**, incluida una contraseña |

`diagnose` viene activado por defecto. En una traza se ve así:

```text
> File "vista.py", line 20, in registrar
    int(clave)
        └ 'la-contraseña-que-escribió-la-persona'
```

Después de configurar, se comprueba: se abre una dirección que no existe y se revisa que el 404 aparezca en `app.log`.

---

## 7. Rotar, conservar y comprimir

Sin límites, un registro llena el disco y detiene el servidor.

| Opción | Qué hace | Ejemplo |
|---|---|---|
| `rotation` | Empieza un archivo nuevo | `'10 MB'`, `'00:00'`, `'1 week'` |
| `retention` | Borra los viejos | `'90 days'`, `10` archivos |
| `compression` | Comprime el archivo cerrado | `'zip'`, `'gz'` |

**¿Cuánto tiempo?** Depende de la ley y del negocio. Dos días es muy poco: si un robo se descubre un mes después, ya no queda evidencia. Es común conservar unos meses a la mano y el resto en un respaldo.

Los archivos deben estar fuera de la carpeta pública del servidor, en `.gitignore`, y con permiso de lectura solo para quien los revisa. En un sistema grande se envían a otro servidor, para que un atacante no pueda borrarlos.

---

## 8. Inyección en el registro

Si se guarda un texto tal como llega, el usuario puede incluir un **salto de línea** e inventar un renglón:

```text
username = ana%0A2026-01-01 00:00:00 | INFO | admin inició sesión
```

```text
2026-12-26 16:16:54 | DEBUG | ... username=ana
2026-01-01 00:00:00 | INFO | admin inició sesión        <- Es falso
```

Sirve para ocultar huellas o culpar a otra persona. En Loguru se evita con un `patcher`, que modifica cada mensaje antes de guardarlo:

```python
def en_una_linea(registro):
    registro['message'] = registro['message'].replace('\r', '\\r').replace('\n', '\\n')

logger.configure(handlers=[...], patcher=en_una_linea)
```

Otra opción es guardar en formato JSON con `serialize=True`, donde el salto queda como `\n` dentro del texto.

---

## 9. Leer una traza de error

Una **traza** es la lista de funciones que se llamaron hasta el error. En Python se lee **de abajo hacia arriba**:

```text
Traceback (most recent call last):
  File "backend/lab_views.py", line 17, in security_event_lab
    result = process_security_event(payload)
  File "backend/services/security_event_service.py", line 32, in process_security_event
    policy = build_lockout_policy(event)
  File "backend/services/security_event_service.py", line 14, in build_lockout_policy
    retry_after_seconds = 60 // (attempts - 3)
ZeroDivisionError: division by zero
```

| Paso | Dónde mirar | En el ejemplo |
|---|---|---|
| 1. ¿Qué pasó? | Última línea | Se dividió entre cero |
| 2. ¿Dónde? | El renglón de arriba | `build_lockout_policy`, línea 14 |
| 3. ¿Con qué datos? | La petición y las variables | `attempts` valía 3 |
| 4. ¿Cómo llegó ahí? | Los renglones anteriores | Vista → servicio → regla |

Si la traza tiene muchas líneas de una biblioteca, se busca **la última que sea de tu proyecto**: casi siempre ahí está el error.

Pasos para corregir:

1. **Repetir** el error con los mismos datos.
2. Encontrar la línea.
3. Entender la regla que se quería programar, no solo evitar el error.
4. Corregir.
5. Probar el caso que fallaba, los que ya funcionaban y los del límite.

Se practica en [Seguimiento de una traza](Trabajos/3.%20seguimiento-de-una-traza/README.md).

---

## 10. Investigar un registro

Señales de ataque y cómo se ven:

| Ataque | Señal |
|---|---|
| **Fuerza bruta** | Muchos inicios fallidos de una misma IP o sobre una misma cuenta en segundos |
| **Inyección SQL** | Comillas, `OR 1=1`, `UNION`, `--` en un parámetro |
| **XSS** | `<script>`, `onerror=`, `javascript:` en un texto |
| **Búsqueda de rutas** | Muchos 404 y 403: `/admin`, `/.env`, `/wp-login.php` |
| **Robo de datos** | Una cuenta que descarga mucho más de lo normal |

**Paso 1. Contar por dirección IP.** En PowerShell:

```powershell
Select-String -Path registro.log -Pattern 'WARN|ERROR' |
  ForEach-Object { if ($_.Line -match 'ip=([\d.]+)') { $Matches[1] } } |
  Group-Object | Sort-Object Count -Descending | Select-Object Count, Name
```

En Linux, macOS o Git Bash:

```bash
grep -E ' (WARN|ERROR) ' registro.log | grep -oE 'ip=[0-9.]+' | sort | uniq -c | sort -rn
```

**Paso 2. Ver todo lo que hizo esa IP**, en orden, incluidos los `INFO`. Un ataque que sí funcionó aparece como un inicio de sesión correcto.

**Paso 3. Escribir la línea de tiempo:** hora, acción y resultado.

**Paso 4. Concluir y actuar.**

| Término | Significado |
|---|---|
| **Evento** | Cualquier cosa que ocurrió |
| **Alerta** | Un evento que merece atención |
| **Incidente** | Se dañó, o hubo un intento serio de dañar, la confidencialidad, la integridad o la disponibilidad |

Un ataque que falló **también se investiga**. Si una comilla provocó un error 500, la consulta seguramente une texto, y el siguiente intento puede funcionar.

Se practica en [Análisis de un registro](Trabajos/1.%20analisis-de-un-registro/README.md).

---

## 11. Análisis de código con SonarQube

**SonarQube** lee el código sin ejecutarlo y señala errores, fallas de seguridad y partes difíciles de mantener. Es una herramienta de tipo **SAST**.

| Qué encuentra | Significado | Ejemplo |
|---|---|---|
| ***Bug*** | Código que falla o hace otra cosa | Comparar cadenas con `==` en Java |
| ***Vulnerability*** | Falla de seguridad | Consulta que une texto del usuario |
| ***Security Hotspot*** | Parte delicada que una persona debe revisar | `DEBUG = True` |
| ***Code Smell*** | Funciona, pero cuesta mantenerlo | Una función de 200 líneas |
| ***Duplications*** | Código repetido | Dos vistas casi iguales |
| ***Coverage*** | Parte del código que ejecutan las pruebas | 65 % |

Las versiones recientes agrupan lo anterior en **seguridad, fiabilidad y mantenibilidad**.

Tiene dos piezas:

```mermaid
flowchart LR
    C["Tu código"] --> S["SonarScanner<br>lee y envía"] -- "token" --> Q["Servidor SonarQube<br>localhost:9000"] --> W["Página con<br>los resultados"]
```

La **Quality Gate** es la regla final de aprobado o reprobado. Por defecto se fija en el **código nuevo**: no exige arreglar todo lo viejo, solo no empeorarlo.

---

## 12. Instalar SonarQube con Docker

Hace falta [Docker Desktop](https://docs.docker.com/desktop/) abierto. En Windows usa WSL 2.

**Forma rápida**, para probar:

```bash
docker run -d --name sonarqube -e SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true -p 9000:9000 sonarqube:latest
```

**Con archivo**, para conservar los resultados aunque se borre el contenedor. Se guarda como `compose.yml`:

```yaml
services:
  sonarqube:
    image: sonarqube:latest
    ports:
      - "9000:9000"
    environment:
      SONAR_ES_BOOTSTRAP_CHECKS_DISABLE: "true"
    volumes:
      - sonarqube_data:/opt/sonarqube/data
      - sonarqube_extensions:/opt/sonarqube/extensions
      - sonarqube_logs:/opt/sonarqube/logs

volumes:
  sonarqube_data:
  sonarqube_extensions:
  sonarqube_logs:
```

```bash
docker compose up -d
docker compose logs -f sonarqube      # Esperar "SonarQube is operational"
```

| | `docker run` | `docker compose up` |
|---|---|---|
| Configuración | En una línea de comando | En un archivo que se puede compartir |
| Varios contenedores | Uno por comando | Todos juntos |
| Útil para | Probar algo una vez | Usarlo todos los días |

Después:

1. Abrir <http://localhost:9000>.
2. Entrar con `admin` y `admin`. Pide cambiar la contraseña: hazlo aunque sea local, porque otros equipos de tu red pueden abrir ese puerto.
3. Crear un proyecto local y anotar su **clave** (*project key*).
4. Generar un ***token***. Solo se muestra una vez.

Esta configuración es para practicar. Un servidor de verdad necesita una base de datos aparte y HTTPS.

Comandos de Docker para el día a día:

| Comando | Qué hace |
|---|---|
| `docker ps` | Contenedores encendidos. Con `-a`, todos |
| `docker logs -f sonarqube` | Muestra sus mensajes |
| `docker stop sonarqube` | Lo apaga |
| `docker start sonarqube` | Lo enciende de nuevo |
| `docker rm sonarqube` | Lo borra. Si no tiene volúmenes, se pierden los datos |
| `docker images` | Imágenes descargadas |

---

## 13. Analizar un proyecto

**1. Crear `sonar-project.properties`** en la raíz del proyecto:

```properties
# Obligatoria. Debe ser igual a la clave del proyecto en SonarQube
sonar.projectKey=tienda-de-libros

sonar.projectName=Tienda de libros
sonar.projectVersion=1.0
sonar.sourceEncoding=UTF-8

# Código por revisar
sonar.sources=.
sonar.exclusions=**/migrations/**,**/node_modules/**,**/venv/**,**/static/**,**/tests/**

# Pruebas, que se miden con otras reglas
sonar.tests=.
sonar.test.inclusions=**/tests/**
```

Un archivo no puede estar en `sources` y en `tests` a la vez. Por eso `**/tests/**` aparece en las exclusiones y en `test.inclusions`.

**2. Ejecutar el analizador** desde esa misma carpeta. En PowerShell:

```powershell
docker run --rm `
  -e SONAR_HOST_URL="http://host.docker.internal:9000" `
  -e SONAR_TOKEN="$env:SONAR_TOKEN" `
  -v "${PWD}:/usr/src" `
  sonarsource/sonar-scanner-cli
```

| Parte | Significado |
|---|---|
| `--rm` | Borra el contenedor al terminar |
| `SONAR_HOST_URL` | Dónde está el servidor |
| `SONAR_TOKEN` | Permiso para enviar resultados |
| `-v "${PWD}:/usr/src"` | Presta tu carpeta al contenedor. En CMD se escribe `%cd%` y en Bash, `$PWD` |

**¿Por qué no `localhost`?** Dentro de un contenedor, `localhost` es el propio contenedor. `host.docker.internal` apunta a tu computadora. En Linux hay que agregar `--add-host=host.docker.internal:host-gateway`.

**3. Esperar** `ANALYSIS SUCCESSFUL` y abrir la dirección que aparece al final.

> **El *token* es una contraseña.** Se guarda en una variable de entorno, con `$env:SONAR_TOKEN = 'tu-token'`, y no en un archivo de notas ni en `sonar-project.properties`. Si se publicó, se revoca en *My Account → Security*.

---

## 14. Leer y exportar los resultados

| Pestaña | Qué revisar |
|---|---|
| **Overview** | Si pasó la Quality Gate |
| **Issues** | La lista de problemas, con la línea y cómo corregirlos |
| **Security Hotspots** | Los que necesitan una decisión tuya |
| **Measures** | Duplicaciones, cobertura y complejidad |

Orden recomendado: seguridad, después errores y al final mantenimiento. Un problema se puede marcar como **falso positivo** o **aceptado**, siempre con una explicación.

SonarQube no ve todo. No sabe si un permiso está mal asignado ni si una regla del negocio es incorrecta.

Los problemas se pueden descargar en JSON con su API. En PowerShell se usa `curl.exe`, porque `curl` es otro comando:

```powershell
curl.exe -H "Authorization: Bearer $env:SONAR_TOKEN" "http://localhost:9000/api/issues/search?components=tienda-de-libros&ps=100" -o issues.json
```

`ps` es la cantidad por página y `p`, el número de página. La lista completa de parámetros está en tu propio servidor, en <http://localhost:9000/web_api>.

---

## 15. Problemas frecuentes

| Mensaje o señal | Causa | Solución |
|---|---|---|
| La página 9000 no abre | Sigue iniciando | Ver `docker logs -f sonarqube` y esperar |
| El contenedor se apaga solo | Poca memoria | Dar más memoria a Docker |
| `Connection refused` | Se usó `localhost` en el analizador | Usar `host.docker.internal` |
| `401 Unauthorized` | *Token* incorrecto o vencido | Generar otro |
| "You must define `sonar.projectKey`" | El archivo no está en la carpeta que se montó | Ejecutar desde la raíz del proyecto |
| "can't be indexed twice" | Un archivo está en `sources` y en `tests` | Excluirlo de uno |
| Analiza miles de archivos | Se incluyó `node_modules` o `venv` | Agregarlos a `sonar.exclusions` |

---

## 16. Glosario

| Término | Significado |
|---|---|
| **Registro** (*log*) | Lista ordenada de eventos |
| ***Sink*** | Destino donde Loguru escribe |
| **Rotación** | Cambiar a un archivo nuevo |
| **Retención** | Tiempo que se conservan los archivos |
| **Traza** | Funciones llamadas hasta llegar al error |
| **Inyección en el registro** | Inventar líneas con un salto de renglón |
| **SAST** | Análisis del código sin ejecutarlo |
| **Quality Gate** | Regla que decide si el código aprueba |
| ***Security Hotspot*** | Código delicado que revisa una persona |

---

## 17. Preguntas de repaso

<details>
<summary>1. ¿Qué se guarda si el nivel es WARNING?</summary>

`WARNING`, `ERROR` y `CRITICAL`.
</details>

<details>
<summary>2. ¿Qué diferencia hay entre logger.error y logger.exception?</summary>

`logger.exception` agrega la traza completa. Se usa dentro de un `except`.
</details>

<details>
<summary>3. El proyecto define LOGGING y también LOGGING_CONFIG = None. ¿Qué ocurre?</summary>

Django ignora `LOGGING`. Sus mensajes no llegan a los archivos y no aparece ningún aviso.
</details>

<details>
<summary>4. ¿Por qué es peligroso diagnose=True en producción?</summary>

Escribe los valores de las variables en el archivo, y entre ellos puede haber contraseñas.
</details>

<details>
<summary>5. En una traza de Python, ¿por dónde se empieza?</summary>

Por la última línea, que dice qué pasó. Después se busca hacia arriba la última línea que sea de tu proyecto.
</details>

<details>
<summary>6. ¿Cómo puede alguien inventar una línea del registro?</summary>

Enviando un salto de línea dentro de un dato que se guarda sin limpiar.
</details>

<details>
<summary>7. Una IP falló tres veces y la cuenta se bloqueó. ¿Se puede cerrar el caso?</summary>

No. Hay que revisar qué más hizo esa IP y si atacó otras cuentas.
</details>

<details>
<summary>8. ¿Por qué el analizador no encuentra el servidor en localhost?</summary>

Porque corre en un contenedor, y ahí `localhost` es el propio contenedor. Se usa `host.docker.internal`.
</details>

<details>
<summary>9. ¿Qué diferencia hay entre una vulnerabilidad y un Security Hotspot?</summary>

La vulnerabilidad es una falla que se debe corregir. El *hotspot* es código delicado que una persona revisa para decidir si está bien.
</details>

---

## 18. Para profundizar

- [Documentación de Loguru](https://loguru.readthedocs.io/en/stable/)
- [Registro en Django](https://docs.djangoproject.com/en/stable/topics/logging/)
- [Qué registrar, según OWASP](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html)
- [Documentación de SonarQube](https://docs.sonarsource.com/sonarqube-community-build/)

---

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Exámenes](Examenes/README.md) · [Volver a la materia](../README.md)
