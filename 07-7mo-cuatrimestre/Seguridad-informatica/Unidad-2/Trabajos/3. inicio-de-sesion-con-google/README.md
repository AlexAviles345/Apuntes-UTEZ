# Inicio de sesión con Google

Aplicación web pequeña en Flask que permite entrar con una cuenta de Google y muestra el nombre, el correo y la foto.

## Objetivo

Aplicar el flujo de OAuth 2.0 y OpenID Connect con la biblioteca Authlib. El objetivo se deduce del código.

| Requisito | Ruta | Estado |
|---|---|---|
| Enviar a la persona a Google | `/login` | Cumple |
| Recibir el código y obtener sus datos | `/authorize` | Cumple parcialmente: muestra datos sin limpiar |
| Mostrar la información | `/`, `/userinfo` | Cumple parcialmente: muestra datos sin limpiar |
| Cerrar la sesión | `/logout` | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant U as Navegador
    participant F as Flask
    participant G as Google
    U->>F: GET /login
    F->>U: Redirige a Google con state y nonce
    U->>G: Inicia sesión y acepta
    G->>U: Redirige a /authorize con un código
    U->>F: GET /authorize
    F->>G: Cambia el código por un token
    F->>G: Pide los datos de la persona
    F->>U: Guarda la sesión y vuelve al inicio
```

La aplicación nunca ve la contraseña de Google.

## Ejecución

Necesitas Python 3.10 o posterior y credenciales de Google.

```bash
pip install flask authlib requests python-dotenv
```

1. Crea un ID de cliente OAuth de tipo «Aplicación web» en la [consola de Google Cloud](https://console.cloud.google.com/).
2. Agrega `http://localhost:5000/authorize` como URI de redirección.
3. Copia [.env.example](.env.example) como `.env` y escribe los tres valores.
4. Ejecuta `python auth.py` y abre `http://localhost:5000`.

### Configuración modificada

El código tenía la clave de Flask como un texto de ejemplo y los datos de Google vacíos, aunque sus instrucciones hablaban de variables de entorno que no leía. Ahora los tres valores vienen de `.env`, y el paso 8 de las instrucciones lo explica. El resto se conserva.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Python 3.12, Flask 3.1 y Authlib 1.6. Se probaron todas las rutas, la redirección a Google y el rechazo de un `state` falso. La respuesta de Google se simuló: **no se probó con una cuenta real**.

### Lo que está bien

- Usa una biblioteca conocida en vez de programar el protocolo.
- Authlib agrega `state` y `nonce`, y rechaza una respuesta que no corresponde.
- Obtiene las direcciones de Google desde su documento de configuración, no las escribe a mano.
- Pide solo los permisos básicos: `openid email profile`.

### Errores y cómo corregirlos

> **La página de error ejecuta código de la dirección.** [auth.py](auth.py#L79), línea 79.
> **Por qué está mal:** el texto del error incluye lo que venía en la URL, sin limpiar. Con `/authorize?error=x&error_description=<script>…</script>`, el navegador ejecuta ese código. Es una falla XSS: basta con que alguien abra un enlace preparado.
> **Cómo mejorarlo:** mostrar un mensaje fijo y guardar el detalle en el registro:
>
> ```python
> except Exception:
>     app.logger.exception("Falló el inicio de sesión")
>     return "No se pudo iniciar sesión. Inténtalo de nuevo.", 400
> ```

> **Muestra los datos de la persona sin limpiar.** [auth.py](auth.py#L42-L44), líneas 42 a 44.
> **Por qué está mal:** si el nombre trae etiquetas HTML, se ejecutan. En la prueba, un nombre con `<script>` llegó intacto a la página.
> **Cómo mejorarlo:** usar una plantilla con `render_template`, que limpia los valores, o `escape()` de `markupsafe`.

> **Guarda el token en una cookie que se puede leer.** [auth.py](auth.py#L75), línea 75.
> **Por qué está mal:** la sesión de Flask está **firmada, no cifrada**. En la prueba, el token se leyó de la cookie sin conocer la clave. Además, no se usa en ninguna otra parte.
> **Cómo mejorarlo:** quitar la línea. Si hiciera falta, guardarlo en el servidor, por ejemplo con Flask-Session.

> **Arranca en modo de depuración.** [auth.py](auth.py#L123), línea 123.
> **Por qué está mal:** con `debug=True`, un error muestra el código y una consola interactiva. Solo es aceptable en tu equipo.
> **Cómo mejorarlo:** usar `app.run(port=5000)` y activar la depuración desde la terminal con `flask --app auth run --debug`.

> **Pide activar una API que ya no existe.** [auth.py](auth.py#L106), línea 106.
> **Por qué está mal:** Google+ cerró en 2019.
> **Cómo mejorarlo:** quitar el paso. Para obtener el nombre, el correo y la foto no hace falta activar ninguna API.

### Mejoras opcionales

- Usar los datos que ya vienen en `token["userinfo"]`, sin hacer otra petición a Google.
- Cerrar la sesión con un formulario `POST`. Con `GET`, otra página puede cerrarla sin que la persona lo pida.
- En producción: HTTPS y `SESSION_COOKIE_SECURE=True`.

## Conceptos para repasar

- [OAuth 2.0 y OpenID Connect](../../Guia%20de%20estudio%20-%20Teoria.md#9-iniciar-sesión-con-otra-cuenta)
- [Variables de entorno](../../Guia%20de%20estudio%20-%20Teoria.md#variables-de-entorno)
- XSS y cómo escapar HTML
- Diferencia entre firmar y cifrar

[Volver a los trabajos](../README.md)
