# API de libros con Django y React

Un catálogo de libros con registro, inicio de sesión y fotografías. El servidor está hecho en Django y la página en React.

## Objetivo

Pasar de una API escrita a mano a una con Django REST Framework, protegerla con JWT y usarla desde otra aplicación.

| Requisito | Dónde | Estado |
|---|---|---|
| API escrita a mano, con vistas y `JsonResponse` | [libro](backend/libro/views.py), [mascota_api](backend/mascota_api/views.py) | Cumple parcialmente: queda abierta a cualquiera |
| Formularios que envían y listan sin recargar | [core](backend/core/templates/core/formulario.html), [error_reports](backend/error_reports/templates/error_reports/reporte_error.html) | Cumple parcialmente: una lista no carga y la otra es vulnerable |
| API con Django REST Framework | [libro_rest](backend/libro_rest/views.py) | Cumple |
| Imagen en una carpeta y en la base | [libro_rest/serializers.py](backend/libro_rest/serializers.py) | Cumple parcialmente: no se puede cambiar la de la base |
| Usuario propio que entra con su correo | [usuarios/models.py](backend/usuarios/models.py) | Cumple |
| Inicio de sesión con JWT y renovación | [settings.py](backend/ErrorPages/settings.py#L145-L164), [api.js](frontend/src/services/api.js) | Cumple parcialmente: la lista de tokens revocados no funciona |
| Claves fuera del código | [.env.example](backend/.env.example) | Cumple |
| Página en React con tabla, búsqueda y avisos | [LibrosApp.jsx](frontend/src/LibrosApp.jsx) | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant R as React
    participant D as Django
    participant B as MySQL
    R->>D: POST /api/login/ con correo y contraseña
    D->>B: compara el hash
    D-->>R: token de acceso (15 min) y de renovación (1 día)
    R->>D: GET /api/libro-rest/ con "Bearer" y el token
    D-->>R: libros
    Note over R,D: Al vencer el token
    D-->>R: 401
    R->>D: POST /api/token/refresh/
    D-->>R: token nuevo
    R->>D: repite la petición
```

| Dirección | Qué hace | ¿Pide token? |
|---|---|---|
| `POST /api/registro/` | Crea la cuenta | No |
| `POST /api/login/` | Devuelve los dos tokens | No |
| `POST /api/token/refresh/` | Renueva el de acceso | No |
| `/api/libro-rest/` | Listar, crear, editar y borrar libros | **Sí** |
| `/libros/…` y `/mascotas/…` | Las API escritas a mano | No |
| `/formulario/` y `/reportes-error/` | Formularios de contacto y de reportes | No |

![Formulario y tabla de libros](imagenes/lista-de-libros.webp)

## Ejecución

Necesitas Python 3.12 o posterior, MySQL 8 y Node.js 20.19 o posterior.

**1. Base de datos**

```sql
CREATE DATABASE libros CHARACTER SET utf8mb4;
```

**2. Servidor**

```bash
cd backend
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
copy .env.example .env
python manage.py migrate
python manage.py runserver
```

Antes de `migrate`, escribe en `.env` tu clave y los datos de MySQL.

**3. Página**, en otra terminal:

```bash
cd frontend
npm install
npm run dev
```

Abre <http://localhost:5173>, crea una cuenta e inicia sesión.

### Configuración modificada

- Se quitaron `.env`, la base de prueba y las imágenes subidas.
- Se borró una dirección de red local de los orígenes permitidos.
- Se retiraron el formulario de registro y la página de turismo. Están en el [sitio de la unidad 1](../../../Unidad-1/Trabajos/3.%20sitio-en-django/README.md).
- Se agregó `requirements.txt` y se cambiaron las imágenes por ilustraciones propias.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Python 3.12, Django 6.0.1, MySQL 8.0, Node.js 24 y Chrome. Se registró una cuenta, se crearon y borraron libros con imagen, y se probó con tokens vencidos e inválidos.

### Lo que está bien

- El usuario propio se creó **antes** de la primera migración. Cambiarlo después es muy difícil.
- La contraseña se guarda como *hash* y nunca regresa en la respuesta.
- Enviar `is_staff: true` en el registro no convierte a nadie en administrador. El serializador solo acepta cuatro campos.
- Al vencer el token, la página pide otro y repite la petición sin que la persona lo note.
- Un archivo de texto con extensión `.jpg` se rechaza.

### Errores y cómo corregirlos

> **Cualquiera puede borrar libros y mascotas sin iniciar sesión.** [libro/views.py](backend/libro/views.py#L49-L54), líneas 49 a 54, y [mascota_api/views.py](backend/mascota_api/views.py#L45-L50), líneas 45 a 50.
> **Por qué está mal:** la regla de «iniciar sesión» solo protege las vistas de Django REST Framework. Estas son funciones normales y además llevan `@csrf_exempt`, que quita la otra defensa. Se comprobó: un `DELETE` sin token responde 204.
> **Cómo mejorarlo:** retirarlas, porque `libro_rest` ya hace lo mismo, o decorarlas con `@api_view(['DELETE'])` para que apliquen los permisos.

> **Un reporte puede ejecutar código en la página de los demás.** [reporte_error.html](backend/error_reports/templates/error_reports/reporte_error.html#L98), línea 98.
> **Por qué está mal:** inserta los datos con `innerHTML`. Al enviar un título con `<img src=x onerror=alert(1)>`, la ventana apareció a quien abrió la lista. Es un **XSS almacenado**.
> **Cómo mejorarlo:** crear el elemento con `document.createElement('li')` y llenarlo con `textContent`.

> **La lista de contactos nunca carga.** [formulario.html](backend/core/templates/core/formulario.html#L73), línea 73.
> **Por qué está mal:** usa `await` fuera de una función `async`. Chrome informa `SyntaxError` y no ejecuta ese bloque. Además, `{{ contacto.nombre }}` está fuera del `for`, así que imprime un elemento vacío.
> **Cómo mejorarlo:** envolverlo en `(async () => { … })()` y recorrer la lista que llega.

> **Los datos personales se pueden consultar sin sesión.** [urls.py](backend/ErrorPages/urls.py#L24-L27), líneas 24 y 27.
> **Por qué está mal:** `/core/get/contactos/` entrega nombres y correos a quien lo pida.
> **Cómo mejorarlo:** exigir una cuenta de personal con `@staff_member_required`.

> **La lista de tokens revocados está activada, pero no funciona.** [settings.py](backend/ErrorPages/settings.py#L158), línea 158.
> **Por qué está mal:** `BLACKLIST_AFTER_ROTATION` necesita la aplicación `rest_framework_simplejwt.token_blacklist`. Sin ella, un token de renovación usado sigue sirviendo.
> **Cómo mejorarlo:** agregarla a `INSTALLED_APPS` y ejecutar `migrate`. Al hacerlo hay que corregir también [api.js](frontend/src/services/api.js#L45), línea 45, para guardar el nuevo `refresh`. Si no, la segunda renovación da 401 y cierra la sesión.

> **La foto de la base no cambia al editar.** [libro_rest/serializers.py](backend/libro_rest/serializers.py#L16-L29), línea 16.
> **Por qué está mal:** `foto_para_binario` solo se procesa en `create`. Al editar, el servidor responde 200, pero conserva la foto anterior.
> **Cómo mejorarlo:** escribir también el método `update` con la misma lógica.

> **Se aceptan contraseñas como `1234`.** [usuarios/serializers.py](backend/usuarios/serializers.py#L7-L16)
> **Por qué está mal:** los validadores de `AUTH_PASSWORD_VALIDATORS` no se aplican solos en una API.
> **Cómo mejorarlo:** agregar `validate_password` al campo: `extra_kwargs = {'password': {'write_only': True, 'validators': [validate_password]}}`.

> **Un dato faltante provoca un error 500.** [libro/views.py](backend/libro/views.py#L20), línea 20.
> **Por qué está mal:** `int(None)` falla si no llegan las páginas. También falla cualquier método distinto de `POST`, porque la vista no devuelve nada.
> **Cómo mejorarlo:** validar con un formulario y terminar con un `JsonResponse` de estado 405.

> **Quedaron textos del ejemplo anterior.** [LibrosApp.jsx](frontend/src/LibrosApp.jsx#L175), líneas 175, 237 y 279.
> **Por qué está mal:** la página de libros se titula «Gestión de Mascotas», una columna dice «Tittulo» y el autor sugiere «Ej. cliente».
> **Cómo mejorarlo:** corregir los tres textos.

### Mejoras opcionales

- Guardar la dirección del servidor en una variable de Vite. Está escrita en cuatro lugares de tres archivos.
- Usar `PositiveIntegerField` para las páginas y `unique=True` en el ISBN. Ahora se aceptan `-5` páginas y dos libros con el mismo ISBN.
- Borrar el archivo de la imagen al eliminar el libro. Se queda en `media/`.
- Elegir una sola forma de guardar imágenes. La carpeta es mejor: en la base, cada consulta de la lista transporta todas las fotos.
- Guardar el token de renovación en una cookie `HttpOnly`. En `localStorage`, un XSS puede leerlo.
- Quitar la espera artificial de medio segundo de [LibrosApp.jsx](frontend/src/LibrosApp.jsx#L64).

## Conceptos para repasar

- [Django REST Framework](../../Guia%20de%20estudio%20-%20Teoria.md#5-django-rest-framework)
- [Iniciar sesión con JWT](../../Guia%20de%20estudio%20-%20Teoria.md#8-iniciar-sesión-con-jwt)
- [Claves fuera del código](../../Guia%20de%20estudio%20-%20Teoria.md#9-claves-fuera-del-código)

[Volver a los trabajos](../README.md)
