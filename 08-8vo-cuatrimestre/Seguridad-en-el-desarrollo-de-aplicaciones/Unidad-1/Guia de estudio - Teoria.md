# Principios de desarrollo seguro

Cómo pensar en la seguridad desde el inicio de un proyecto: qué se protege, cómo escribir código que resista errores y abusos, y qué hacer en cada etapa del desarrollo.

## Tabla de Contenidos

1. [Sistema de información y sistema informático](#1-sistema-de-información-y-sistema-informático)
2. [Qué necesita saber un plan de seguridad](#2-qué-necesita-saber-un-plan-de-seguridad)
3. [Propiedades que se protegen](#3-propiedades-que-se-protegen)
4. [Superficie de ataque](#4-superficie-de-ataque)
5. [Buenas prácticas al programar](#5-buenas-prácticas-al-programar)
6. [Responder errores sin dar pistas](#6-responder-errores-sin-dar-pistas)
7. [Tablas que se pueden auditar](#7-tablas-que-se-pueden-auditar)
8. [Guía de desarrollo](#8-guía-de-desarrollo)
9. [Desarrollo seguro por etapas](#9-desarrollo-seguro-por-etapas)
10. [Modelos y normas](#10-modelos-y-normas)
11. [Requisitos de seguridad](#11-requisitos-de-seguridad)
12. [Modelado de amenazas](#12-modelado-de-amenazas)
13. [Pruebas de seguridad](#13-pruebas-de-seguridad)
14. [Glosario](#14-glosario)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Sistema de información y sistema informático

| | Sistema de información | Sistema informático |
|---|---|---|
| Qué es | Todo lo que una organización usa para manejar su información | La parte que funciona con computadoras |
| Qué incluye | Personas, procesos, documentos, equipos y programas | Equipos, red, programas y datos digitales |
| Ejemplo | El préstamo de libros: quién autoriza, la credencial, el formato y el programa | El programa y la base de datos del préstamo |

El segundo está dentro del primero. Por eso no basta con proteger el programa: una contraseña pegada en el monitor también es un problema de seguridad.

---

## 2. Qué necesita saber un plan de seguridad

Antes de elegir una herramienta hay que responder tres preguntas:

| Pregunta | Ejemplo en una tienda en línea |
|---|---|
| **¿Qué se protege?** | Cuentas, pedidos, pagos, el servidor |
| **¿De qué?** | Robo de cuentas, cambios de precio, fallas, borrado accidental |
| **¿Con qué medidas?** | Permisos, cifrado, respaldos, registro de actividad |

Cuatro palabras que se confunden:

| Término | Significado | Ejemplo |
|---|---|---|
| **Activo** | Lo que tiene valor | La tabla de clientes |
| **Vulnerabilidad** | Una debilidad propia | Una consulta que une texto del usuario |
| **Amenaza** | Lo que puede aprovecharla | Alguien que prueba inyección SQL |
| **Riesgo** | Qué tan probable y qué tan grave sería | Perder los datos de todos los clientes |

### Seguridad activa y pasiva

- **Activa:** evita que ocurra el daño. Contraseñas, permisos, cifrado, validación.
- **Pasiva:** reduce el daño cuando ya ocurrió. Respaldos, equipos de reserva, plan de recuperación.

Se necesitan las dos, porque ninguna medida activa es perfecta.

### De dónde viene el daño

| Origen | Ejemplo |
|---|---|
| **Accidental** | Una falla eléctrica, un `DELETE` sin `WHERE`, un disco dañado |
| **Intencional** | Robo de datos, sabotaje, *ransomware* |

---

## 3. Propiedades que se protegen

| Propiedad | Qué garantiza | Cómo se consigue |
|---|---|---|
| **Confidencialidad** | Solo lo ve quien tiene permiso | Permisos, cifrado |
| **Integridad** | No cambia sin autorización | Validación, transacciones, firmas |
| **Disponibilidad** | Se puede usar cuando hace falta | Respaldos, límites de uso, monitoreo |
| **Trazabilidad** | Se sabe quién hizo qué y cuándo | Registro de actividad |
| **No repudio** | Nadie puede negar lo que hizo | Firma digital y registros que no se pueden alterar |

Las tres primeras se explican con más detalle en [Seguridad informática](../../../07-7mo-cuatrimestre/Seguridad-informatica/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#3-confidencialidad-integridad-y-disponibilidad).

La trazabilidad y el no repudio se parecen, pero no son lo mismo. Un registro que dice "el usuario `ana` borró el pedido" da trazabilidad. Si tres personas comparten la cuenta `ana`, no hay no repudio.

---

## 4. Superficie de ataque

Es la suma de todos los puntos por los que alguien puede intentar entrar: formularios, direcciones de la API, puertos abiertos, archivos que se suben, cuentas y bibliotecas de terceros.

**Entre menos haya, menos hay que vigilar.** Formas de reducirla:

- Quitar funciones, rutas y cuentas de prueba que nadie usa.
- Cerrar puertos. La base de datos no necesita ser visible desde internet.
- Pedir solo los datos necesarios. Lo que no se guarda no se puede robar.
- Desactivar el modo de depuración en producción.
- Eliminar bibliotecas que ya no se usan y actualizar las demás.

---

## 5. Buenas prácticas al programar

Los ejemplos usan Python y SQLite, pero la idea es la misma en cualquier lenguaje.

### Validar todo lo que entra

Un dato que viene de fuera puede traer cualquier cosa, aunque el formulario tenga validación: es fácil enviar la petición sin pasar por la página. **El servidor siempre valida otra vez.**

Es mejor una **lista de lo permitido** que una de lo prohibido, porque nadie puede imaginar todo lo que se debe prohibir.

```python
ESTADOS = {'pendiente', 'pagado', 'enviado'}

def leer_estado(valor):
    if valor not in ESTADOS:
        raise ValueError('Estado no permitido')
    return valor
```

Se revisa tipo, longitud, rango, formato y también la relación entre datos, por ejemplo que la fecha final no sea anterior a la inicial.

### Consultas con parámetros

```python
correo = "' OR '1'='1"

# Mal: el texto del usuario se vuelve parte de la consulta. Devuelve a todos.
db.execute(f"SELECT * FROM usuario WHERE correo = '{correo}'")

# Bien: el dato viaja aparte. No devuelve a nadie.
db.execute('SELECT * FROM usuario WHERE correo = ?', (correo,))
```

Un nombre de tabla o de columna no se puede enviar como parámetro. En ese caso se elige de una lista propia:

```python
COLUMNAS = {'fecha': 'creado_en', 'total': 'total'}
orden = COLUMNAS.get(orden_pedido, 'creado_en')
```

### Comentarios que no cuenten de más

Un comentario explica **por qué** se hizo algo. No debe contener contraseñas, direcciones internas ni frases como "falta validar esto". En una página web, cualquiera puede leer los comentarios de HTML y JavaScript.

El código viejo tampoco se guarda comentado: para eso está Git.

### Mensajes de error

| | Al usuario | Al registro interno |
|---|---|---|
| Qué se muestra | Qué pasó y qué puede hacer | El detalle completo para corregirlo |
| Ejemplo | "No pudimos guardar tu pedido. Intenta más tarde. Código 7f3a." | La traza, la hora y el mismo código `7f3a` |

Al iniciar sesión se responde siempre igual: "Correo o contraseña incorrectos". Decir "ese correo no existe" permite averiguar quién tiene cuenta.

### Lo que va en la dirección

La dirección queda guardada en el historial del navegador, en los registros del servidor y en los de los intermediarios. No debe llevar contraseñas, *tokens* ni datos personales.

Tampoco hay que confiar en un número que viene en ella. Si `/pedidos/1` es mío, puedo escribir `/pedidos/2`. La consulta debe comprobar también al dueño:

```python
def ver_pedido(pedido_id, usuario_id):
    return db.execute(
        'SELECT id, total FROM pedido WHERE id = ? AND usuario_id = ?',
        (pedido_id, usuario_id),
    ).fetchone()
```

A esta falla se le conoce como **IDOR** (referencia directa e insegura a un objeto) y pertenece al primer lugar del Top 10 de OWASP: pérdida de control de acceso.

### Valores fijos en el código

Claves, contraseñas y direcciones de servidores van en variables de entorno. En el repositorio solo se sube un `.env.example` con nombres y explicaciones. Hay ejemplos en [Seguridad informática](../../../07-7mo-cuatrimestre/Seguridad-informatica/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#4-valores-fijos-en-el-código).

> Si una clave ya se subió, borrarla en otro commit no sirve: sigue en el historial. Hay que **cambiarla** en el servicio que la usa.

### Contraseñas

Una contraseña **no se cifra: se guarda su *hash***. Cifrar se puede deshacer con la llave; un *hash* no. MD5 y SHA-256 solos no sirven, porque son tan rápidos que permiten probar millones de contraseñas por segundo. Se usan funciones lentas a propósito:

| Función | Valores mínimos recomendados |
|---|---|
| **Argon2id** | 19 MiB de memoria, 2 pasadas, 1 hilo. Es la primera opción |
| **scrypt** | N = 2¹⁷, r = 8, p = 1 |
| **bcrypt** | Factor 10 o más, solo si no hay otra. Límite de 72 bytes |
| **PBKDF2** | 600 000 iteraciones con HMAC-SHA-256 |

scrypt ya viene con Python:

```python
import hashlib
import hmac
import os

OPCIONES = {'n': 2**17, 'r': 8, 'p': 1, 'maxmem': 256 * 1024 * 1024}

def crear_hash(contrasena):
    sal = os.urandom(16)
    return sal, hashlib.scrypt(contrasena.encode(), salt=sal, **OPCIONES)

def es_correcta(contrasena, sal, resumen):
    nuevo = hashlib.scrypt(contrasena.encode(), salt=sal, **OPCIONES)
    return hmac.compare_digest(nuevo, resumen)
```

En un proyecto real conviene usar lo que ya trae el *framework*: Django y Spring Security lo hacen por ti.

### Menor privilegio

Cada persona y cada programa recibe solo los permisos que necesita. La aplicación no se conecta a la base como `root`:

```sql
CREATE USER 'tienda_app'@'localhost' IDENTIFIED BY 'escribe-aqui-tu-contrasena';
GRANT SELECT, INSERT, UPDATE ON tienda.* TO 'tienda_app'@'localhost';
```

Así, aunque alguien logre una inyección, no podrá borrar tablas.

### Nada de `print` en producción

Los mensajes de prueba se olvidan y terminan mostrando contraseñas en la consola del servidor. Para eso existe el [registro de eventos](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md), que tiene niveles y se puede apagar sin tocar el código.

---

## 6. Responder errores sin dar pistas

El código de estado le dice al programa que llama qué pasó, sin contar detalles internos. Los básicos están en la guía de [Aplicaciones web para I4.0](../../../05-5to-cuatrimestre/Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#3-http). Estos son los que más se confunden:

| Código | Cuándo se usa |
|---|---|
| **400** | La petición está mal: falta un dato o tiene otro formato |
| **401** | No se sabe quién eres: falta iniciar sesión o el *token* venció |
| **403** | Se sabe quién eres, pero no tienes permiso |
| **404** | No existe. También sirve para no revelar que algo ajeno existe |
| **405** | La dirección existe, pero no acepta ese método |
| **409** | Choca con lo que ya hay, como un correo repetido |
| **412** | El dato cambió desde que lo leíste |
| **413** | Lo que enviaste pesa demasiado |
| **415** | Se envió en un formato que no se acepta |
| **429** | Demasiadas peticiones |
| **500** | Falló el servidor. No es culpa de quien llama |
| **501** | El servidor no conoce ese método para ninguna dirección |
| **503** | No disponible por ahora |

Responder **500 ante un dato incorrecto es un error**: le dice al cliente que vuelva a intentar, cuando el problema es suyo, y llena el registro de alarmas falsas.

### De un error de la base a una respuesta

En Java, `SQLException` trae tres datos útiles:

| Método | Qué devuelve |
|---|---|
| `getSQLState()` | Código estándar de cinco caracteres. Los dos primeros son la familia |
| `getErrorCode()` | Número propio de cada motor |
| `getNextException()` | Otro error encadenado, si lo hay |

Resultados obtenidos con MySQL 8:

| Situación | `SQLState` | Código | Respuesta |
|---|---|---|---|
| Valor único repetido | `23000` | 1062 | 409 |
| Falta un dato obligatorio | `23000` | 1048 | 400 |
| La llave foránea no existe | `23000` | 1452 | 400 o 409 |
| No cumple un `CHECK` | `HY000` | 3819 | 400 |
| La tabla no existe | `42S02` | 1146 | 500 |
| No hay conexión con el servidor | `08S01` | 0 | 503 |

```java
try (PreparedStatement consulta = conexion.prepareStatement(sql)) {
    consulta.setString(1, correo);
    consulta.executeUpdate();
} catch (SQLException e) {
    registro.error("No se pudo guardar el cliente. SQLState={}", e.getSQLState(), e);
    if (e.getErrorCode() == 1062) {
        throw new CorreoRepetido();      // El controlador responde 409
    }
    throw new ErrorInterno();            // El controlador responde 500, sin el mensaje original
}
```

El mensaje original nunca se envía al cliente: contiene nombres de tablas, columnas y hasta los valores.

---

## 7. Tablas que se pueden auditar

Una tabla es **auditable** cuando se puede saber quién la cambió y cuándo. Hay dos formas, y se pueden combinar.

**Columnas de control.** Guardan solo el último cambio:

| Columna | Qué guarda |
|---|---|
| `creado_en`, `creado_por` | Alta |
| `modificado_en`, `modificado_por` | Último cambio |
| `eliminado_en` | Baja lógica: la fila se oculta, pero no se borra |

**Registro aparte.** Guarda todos los cambios. Con dos tablas sirve para cualquier otra:

```mermaid
erDiagram
    AUDITORIA ||--|{ AUDITORIA_DETALLE : contiene
    AUDITORIA {
        bigint id PK
        timestamp fecha
        varchar tabla
        varchar fila
        enum operacion
        varchar usuario
    }
    AUDITORIA_DETALLE {
        bigint auditoria_id PK, FK
        varchar columna PK
        text valor_anterior
        text valor_nuevo
    }
```

| | Columnas de control | Registro aparte |
|---|---|---|
| Responde | ¿Quién lo cambió por última vez? | ¿Qué valor tenía el martes? |
| Espacio | Poco | Crece siempre |
| Trabajo | Casi nada | Disparadores o código en la aplicación |

Tres cuidados:

1. La cuenta de la aplicación solo debe poder **insertar** en el registro, no editarlo ni borrarlo.
2. La base ve al usuario de MySQL, que es el mismo para todos. La aplicación tiene que indicar quién es la persona.
3. No se guardan contraseñas ni datos de tarjetas en los valores anteriores.

El archivo [auditoria.sql](Trabajos/2.%20codigos-http-sql-y-auditoria/auditoria.sql) crea este registro y lo prueba.

---

## 8. Guía de desarrollo

Es el documento donde un equipo escribe cómo trabaja. Evita que cada quien programe a su manera y ayuda a quien se integra después.

| Quién participa | Qué aporta |
|---|---|
| Dueño del producto | Qué necesita el negocio y qué reglas debe cumplir |
| Desarrolladores | Las reglas técnicas, porque son quienes las usarán |
| Facilitador | Que se cumpla y se actualice |
| Seguridad o procesos | Normas y revisiones obligatorias |

Contenido mínimo:

- **Tecnologías** y versiones permitidas.
- **Repositorio:** nombres de ramas, formato de los commits, quién revisa y cuándo se une un cambio.
- **API:** nombres de rutas, códigos de estado y formato de los errores.
- **Calidad:** qué se prueba, cobertura mínima y análisis automático.
- **Seguridad:** dónde se guardan las claves, cómo se valida y cómo se reporta una falla.
- **Publicación:** pasos para subir una versión y para regresar a la anterior.

Una guía sirve si se cumple. Las reglas que una herramienta puede revisar sola, como el formato o el análisis de código, deben ir en la herramienta.

---

## 9. Desarrollo seguro por etapas

El **S-SDLC** (*Secure Software Development Life Cycle*) agrega una tarea de seguridad a cada etapa del desarrollo, en lugar de dejar todo para el final.

```mermaid
flowchart LR
    A["Análisis<br>requisitos de seguridad"] --> D["Diseño<br>modelado de amenazas"] --> C["Desarrollo<br>código seguro y SAST"] --> P["Pruebas<br>DAST"] --> E["Despliegue<br>prueba de penetración"] --> O["Operación<br>registro y parches"]
    O -.-> A
```

**¿Por qué desde el inicio?** Cambiar una decisión de diseño cuesta un rato en el pizarrón. Cambiarla con el sistema publicado obliga a tocar código, datos y usuarios.

| Etapa | Qué se hace | Qué queda escrito |
|---|---|---|
| **Análisis** | Se decide qué se protege y qué ley aplica | Requisitos de seguridad |
| **Diseño** | Se buscan amenazas y se definen sesiones, errores, permisos y auditoría | Modelo de amenazas |
| **Desarrollo** | Se programa con las prácticas de la [sección 5](#5-buenas-prácticas-al-programar) | Revisión de código, resultado de SAST |
| **Pruebas** | Se ataca la aplicación en un entorno de pruebas | Resultado de DAST |
| **Despliegue** | Se revisa la configuración y se hace una prueba de penetración | Informe y correcciones |
| **Operación** | Se vigila, se actualiza y se responde a incidentes | Registros y versiones |

En el diseño también se separan funciones: quien pide un pago no debe ser la misma persona que lo aprueba.

---

## 10. Modelos y normas

| Nombre | De quién es | Para qué sirve |
|---|---|---|
| **Microsoft SDL** | Microsoft | Lista de prácticas para cada etapa |
| **SAMM** | OWASP | Mide qué tan madura es la seguridad de un equipo y qué sigue |
| **BSIMM** | Black Duck | Describe lo que ya hacen empresas reales, para compararse |
| **SSDF** (SP 800-218) | NIST | Prácticas que se pueden agregar a cualquier forma de trabajo |
| **ASVS** | OWASP | Lista de comprobaciones para una aplicación web, en tres niveles |

SAMM dice hacia dónde ir; BSIMM, dónde están los demás; ASVS, qué revisar en la aplicación. Para un proyecto escolar, **ASVS nivel 1** es el punto de partida más útil.

---

## 11. Requisitos de seguridad

Un requisito de seguridad se escribe como cualquier otro: claro y comprobable. "El sistema será seguro" no se puede probar.

Ejemplo para una **tienda de libros usados**:

| Propiedad | Requisito | Cómo se comprueba |
|---|---|---|
| Confidencialidad | Cada comprador ve solo sus pedidos | Pedir el pedido de otra cuenta y recibir 404 |
| Confidencialidad | Las contraseñas se guardan con Argon2id | Revisar la tabla de usuarios |
| Integridad | El precio se toma de la base y no de la petición | Enviar un precio de 1 peso y ver que se ignora |
| Disponibilidad | Se aceptan como máximo 5 intentos de acceso por minuto | Hacer 6 y recibir 429 |
| Trazabilidad | Cada cambio de precio guarda quién, cuándo y el valor anterior | Cambiarlo y consultar el registro |
| No repudio | Cada persona tiene su propia cuenta | Revisar que no existan cuentas compartidas |

---

## 12. Modelado de amenazas

Es sentarse a pensar qué puede salir mal **antes** de programar.

```mermaid
flowchart LR
    A["1. Listar<br>activos"] --> B["2. Dibujar la<br>arquitectura"] --> C["3. Dividirla en<br>partes y flujos"] --> D["4. Buscar<br>amenazas"] --> E["5. Documentar"] --> F["6. Dar<br>prioridad"]
```

**1 a 3. Activos, arquitectura y partes.** Se dibuja por dónde pasan los datos. Las líneas entre zonas con distinta confianza son las más importantes, porque ahí se valida:

```mermaid
flowchart LR
    subgraph internet["Internet: no es de confianza"]
        U["Comprador"]
    end
    subgraph propio["Servidor propio"]
        W["API de la tienda"] --> B[("Base de datos")]
    end
    subgraph externo["Proveedor"]
        P["Servicio de pago"]
    end
    U -- "correo, contraseña, pedido" --> W
    W -- "monto" --> P
    P -- "resultado del pago" --> W
```

**4. Buscar amenazas con STRIDE.** Es una lista de seis tipos que ayuda a no olvidar ninguno:

| Letra | Amenaza | Propiedad que rompe | Ejemplo en la tienda |
|---|---|---|---|
| **S** | Suplantar a alguien (*Spoofing*) | Autenticidad | Entrar con una contraseña robada |
| **T** | Alterar datos (*Tampering*) | Integridad | Cambiar el precio en la petición |
| **R** | Negar lo hecho (*Repudiation*) | No repudio | "Yo no cancelé ese pedido" |
| **I** | Revelar información (*Information disclosure*) | Confidencialidad | Ver pedidos de otra cuenta |
| **D** | Negar el servicio (*Denial of service*) | Disponibilidad | Miles de búsquedas por segundo |
| **E** | Obtener más permisos (*Elevation of privilege*) | Autorización | Un comprador que edita libros ajenos |

**5 y 6. Documentar y dar prioridad.** El riesgo se calcula como probabilidad × impacto, cada uno de 1 a 3:

| Parte | Amenaza | P | I | Riesgo | Medida |
|---|---|---|---|---|---|
| API de pedidos | Ver pedidos ajenos (I) | 3 | 3 | **9** | Filtrar por dueño en cada consulta |
| Aviso de pago | Enviar un "pagado" falso (S, T) | 2 | 3 | **6** | Comprobar la firma del proveedor |
| Acceso | Probar contraseñas (S) | 3 | 2 | **6** | Límite de intentos y segundo factor |
| Búsqueda | Saturar el servidor (D) | 2 | 2 | **4** | Paginación y límite por minuto |

Con cada amenaza se puede **reducirla**, **eliminarla** quitando la función, **transferirla** a un proveedor o **aceptarla** por escrito. Dejarla sin decidir no es una opción.

El modelo se revisa cada vez que cambia la arquitectura.

---

## 13. Pruebas de seguridad

| Prueba | Qué revisa | Cuándo | Herramienta |
|---|---|---|---|
| **SAST** | El código, sin ejecutarlo | En cada cambio | [SonarQube](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-análisis-de-código-con-sonarqube) |
| **SCA** | Las bibliotecas de terceros | En cada cambio y cada semana | Dependency-Check, `npm audit` |
| **DAST** | La aplicación en ejecución, desde fuera | Antes de publicar | ZAP |
| **Prueba de penetración** | Todo, con una persona que piensa como atacante | Antes de publicar y cada cierto tiempo | Varias |

SAST encuentra una consulta mal armada, pero no sabe que un comprador puede ver pedidos ajenos. DAST ve la falla desde fuera, pero no dice en qué línea está. **Se complementan.**

> DAST y las pruebas de penetración solo se hacen en sistemas propios o con **permiso por escrito**. Sin él puede ser un delito.

Las fallas más comunes y el uso de ZAP están en [Evaluación y mejora](../../../04-4to-cuatrimestre/Evaluacion-y-mejora/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-pruebas-de-seguridad-y-owasp).

---

## 14. Glosario

| Término | Significado |
|---|---|
| **Activo** | Algo con valor que se debe proteger |
| **IDOR** | Acceder a datos ajenos cambiando un identificador |
| **Lista de lo permitido** | Aceptar solo valores conocidos |
| **Menor privilegio** | Dar solo los permisos necesarios |
| **S-SDLC** | Ciclo de desarrollo con seguridad en cada etapa |
| **SAST** | Análisis del código sin ejecutarlo |
| **DAST** | Prueba de la aplicación en ejecución |
| **SCA** | Revisión de bibliotecas de terceros |
| **STRIDE** | Lista de seis tipos de amenaza |
| **Superficie de ataque** | Todos los puntos por los que se puede intentar entrar |

---

## 15. Preguntas de repaso

<details>
<summary>1. ¿Un respaldo es seguridad activa o pasiva?</summary>

Pasiva. No evita la pérdida, pero permite recuperarse.
</details>

<details>
<summary>2. El formulario ya valida la edad. ¿Por qué repetirlo en el servidor?</summary>

Porque se puede enviar una petición sin usar el formulario, por ejemplo con Postman.
</details>

<details>
<summary>3. ¿Qué diferencia hay entre 401 y 403?</summary>

401: no se sabe quién eres. 403: se sabe, pero no tienes permiso.
</details>

<details>
<summary>4. ¿Por qué SHA-256 no sirve para guardar contraseñas?</summary>

Porque es muy rápido. Quien robe la tabla puede probar millones de contraseñas por segundo. Argon2id es lento a propósito.
</details>

<details>
<summary>5. Alguien cambia /pedidos/15 por /pedidos/16 y ve el pedido de otra persona. ¿Qué falló?</summary>

El control de acceso. La consulta debe filtrar por el dueño, además del identificador.
</details>

<details>
<summary>6. ¿Qué problema tiene que todos usen la cuenta "admin"?</summary>

Se pierde el no repudio: el registro dice "admin", pero no se sabe qué persona fue.
</details>

<details>
<summary>7. ¿En qué etapa se hace el modelado de amenazas y por qué?</summary>

En el diseño, porque ahí es barato cambiar una decisión.
</details>

<details>
<summary>8. Un proyecto pasó SAST sin alertas. ¿Es seguro?</summary>

No necesariamente. SAST no entiende las reglas del negocio ni la configuración del servidor. Faltan DAST, revisión de bibliotecas y pruebas de permisos.
</details>

<details>
<summary>9. ¿Por qué no se envía al cliente el mensaje de SQLException?</summary>

Contiene nombres de tablas, columnas y valores que ayudan a preparar un ataque. Se guarda en el registro interno.
</details>

---

## 16. Para profundizar

- [OWASP Top 10](https://owasp.org/Top10/)
- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)
- [OWASP SAMM](https://owaspsamm.org/)
- [Hojas de referencia de OWASP](https://cheatsheetseries.owasp.org/)
- [SSDF del NIST](https://csrc.nist.gov/pubs/sp/800/218/final)

---

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
