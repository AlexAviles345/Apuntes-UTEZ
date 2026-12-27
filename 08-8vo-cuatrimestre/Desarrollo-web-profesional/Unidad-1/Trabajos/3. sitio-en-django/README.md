# Sitio en Django con páginas de error y formularios

Un sitio pequeño que reúne las prácticas de la unidad: páginas 404 y 500 propias, una página con carga continua y dos formularios con validación.

## Objetivo

Crear el primer proyecto en Django y comprobar los datos de un formulario tanto en el navegador como en el servidor.

| Requisito | Dónde | Estado |
|---|---|---|
| Plantilla base que heredan las demás páginas | [templates/base.html](templates/base.html) | Cumple |
| Páginas de error 404 y 500 | [templates/404.html](templates/404.html), [templates/500.html](templates/500.html) | Cumple |
| Página que carga más contenido al bajar | [static/js/onePage.js](static/js/onePage.js) | Cumple |
| Formulario de contacto que se guarda y responde sin recargar | [core/views.py](core/views.py#L20-L51) | Cumple |
| Formulario de registro con expresiones regulares | [registro/forms.py](registro/forms.py) | Cumple parcialmente: rechaza nombres válidos |

## Cómo funciona

```mermaid
flowchart LR
    N["Navegador"] -->|"dirección"| U["urls.py"] -->|"elige la función"| V["views.py"]
    V -->|"revisa"| F["forms.py"]
    V -->|"guarda"| M[("SQLite")]
    V -->|"rellena"| T["templates/"] --> N
    U -->|"no coincide ninguna"| E["404.html"] --> N
```

| Dirección | Qué muestra |
|---|---|
| `/` | Inicio |
| `/onepage/` | Tarjetas que aparecen al bajar |
| `/formulario/` | Contacto: guarda en la base y responde en JSON |
| `/registro/` | Registro: valida seis campos |
| Cualquier otra | Página 404 |

![Tarjetas de la página de turismo](imagenes/pagina-turismo.webp)

![Página de error 404](imagenes/pagina-404.webp)

## Ejecución

Necesitas Python 3.12 o posterior.

```bash
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
python manage.py migrate
python manage.py runserver
```

Abre <http://localhost:8000/>. En Linux o macOS, el entorno se activa con `source venv/bin/activate`.

### Configuración modificada

- `SECRET_KEY` se cambió por un texto de ejemplo.
- Las fotografías eran de internet. Se sustituyeron por ilustraciones propias en SVG.
- Los correos y la matrícula de ejemplo son inventados.
- Se quitó la base de datos con registros de prueba y se agregó `requirements.txt`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Python 3.12 y Django 6.0.1; se abrieron todas las páginas en Chrome y se enviaron datos válidos e inválidos a los dos formularios.

### Lo que está bien

- Las páginas de error explican qué pasó y ofrecen una salida.
- `DEBUG` está en `False`. Con `True`, Django enseña detalles internos en vez de la página 404.
- El servidor repite las validaciones. El formulario de registro lleva `novalidate`, así que se puede ver cómo actúan.
- La carga continua tiene un límite. Se detiene en 104 tarjetas.

### Errores y cómo corregirlos

> **Rechaza nombres con ñ y acepta guiones.** [registro/forms.py](registro/forms.py#L46), línea 46.
> **Por qué está mal:** la expresión `[a-z-A-ZÁÉÍÓÚáéíóú ]` no incluye `ñ` ni `ü`, y el guion que quedó en medio se toma como un carácter permitido. «Íñigo Núñez Peña» falla y «Ana-----Lopez» pasa. Además, Chrome considera inválido ese guion dentro de `pattern` e ignora la regla completa.
> **Cómo mejorarlo:** `^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]{3,}$`, y escribir la misma en la línea 9.

![Un nombre con ñ se marca como incorrecto](imagenes/validacion.webp)

> **La contraseña se imprime en la consola.** [registro/views.py](registro/views.py#L20), línea 20.
> **Por qué está mal:** la consola suele guardarse en archivos de registro. Cualquiera con acceso a ellos leería las contraseñas.
> **Cómo mejorarlo:** no imprimirla nunca. Para guardarla, usar `make_password()`, que la convierte en un *hash*.

> **El nombre pide 10 caracteres y la expresión pide 3.** [registro/forms.py](registro/forms.py#L7), línea 7.
> **Por qué está mal:** las dos reglas se contradicen. «Ana Lu» cumple la expresión, pero se rechaza por corta.
> **Cómo mejorarlo:** dejar `min_length=3`.

> **Las expresiones no usan cadenas crudas.** [registro/forms.py](registro/forms.py#L15-L81), líneas 15 a 81.
> **Por qué está mal:** en `'^\d{10}$'` Python intenta interpretar `\d` como un carácter especial. Hoy solo avisa con `SyntaxWarning`; en una versión futura será un error.
> **Cómo mejorarlo:** anteponer una `r`: `r'^\d{10}$'`.

> **La opción activa del menú nunca se resalta.** [core/templates/core/onepage.html](core/templates/core/onepage.html#L20-L24), líneas 20 a 24.
> **Por qué está mal:** compara `url_actual`, una variable que nadie define.
> **Cómo mejorarlo:** usar `request.resolver_match.url_name`, que Django ya entrega a las plantillas.

> **Los mensajes propios de Django salen en inglés.** [ErrorPages/settings.py](ErrorPages/settings.py#L107), línea 107.
> **Por qué está mal:** el formulario mezcla «El correo debe ser válido» con «Ensure this value has at least 10 characters».
> **Cómo mejorarlo:** `LANGUAGE_CODE = 'es-mx'`.

> **Las etiquetas no están unidas a sus campos.** [registro/templates/registro/registro.html](registro/templates/registro/registro.html)
> **Por qué está mal:** `<label>` no lleva `for`. Un lector de pantalla no anuncia qué dato se pide.
> **Cómo mejorarlo:** `<label for="{{ field.id_for_label }}">`.

### Mejoras opcionales

- Quitar `novalidate` al terminar de probar. Mientras esté, el navegador no revisa nada antes de enviar.
- Mostrar los errores como lista y no como texto JSON. El formulario de contacto enseña `{"nombre":["This field is required."]}`.
- Rechazar edades negativas con `PositiveIntegerField`. Ahora se puede guardar `-5`.
- Evitar tarjetas repetidas. Se eligen al azar y a veces salen dos iguales seguidas.
- Para publicar el sitio, servir los archivos estáticos con el servidor web o WhiteNoise. La ruta de [urls.py](ErrorPages/urls.py#L13) solo es adecuada en desarrollo.

## Conceptos para repasar

- [Django paso a paso](../../Guia%20de%20estudio%20-%20Teoria.md#8-django-paso-a-paso)
- [Páginas de error](../../Guia%20de%20estudio%20-%20Teoria.md#6-páginas-de-error)
- [Validación y expresiones regulares](../../Guia%20de%20estudio%20-%20Teoria.md#12-validación-y-expresiones-regulares)

La [API de libros](../../../Unidad-2/Trabajos/2.%20api-de-libros/README.md) de la unidad 2 continúa este proyecto.

[Volver a los trabajos](../README.md)
