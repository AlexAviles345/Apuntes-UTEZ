# Práctica de examen: API de platillos

Una API para registrar platillos con su tipo, ingredientes, tiempo de preparación, calorías, origen e imagen.

## Objetivo

Construir una API completa con Django REST Framework en poco tiempo, como preparación para el examen.

| Requisito | Dónde | Estado |
|---|---|---|
| Modelo guardado en MySQL | [platillo/models.py](platillo/models.py) | Cumple |
| Convertir a JSON | [platillo/serializers.py](platillo/serializers.py) | Cumple |
| Listar, ver, crear, editar y borrar | [platillo/views.py](platillo/views.py), [platillo/urls.py](platillo/urls.py) | Cumple |
| Subir una imagen y consultarla | [settings.py](examen_platillos/settings.py) y [urls.py](examen_platillos/urls.py) | Cumple |

No se conserva el enunciado. Los requisitos se dedujeron del código.

## Cómo funciona

Con cuatro archivos pequeños basta, porque `ModelViewSet` ya trae las cinco operaciones y el enrutador crea las direcciones.

```mermaid
flowchart LR
    P["Postman"] --> R["DefaultRouter"] --> V["PlatilloViewSet"] <--> S["PlatilloSerializer"] <--> M["Platillo"] <--> B[("MySQL")]
```

| Método y dirección | Resultado |
|---|---|
| `GET /api/platillo/` | Lista |
| `POST /api/platillo/` | Crea. Con imagen se envía como `form-data` |
| `GET /api/platillo/1/` | Uno |
| `PUT` o `PATCH /api/platillo/1/` | Edita todo o una parte |
| `DELETE /api/platillo/1/` | Borra |

## Ejecución

Crea la base `examen_platillos` en MySQL y después:

```bash
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
copy .env.example .env
python manage.py migrate
python manage.py runserver
```

Escribe tus datos en `.env` antes de `migrate`. Abre <http://localhost:8000/api/platillo/>: Django REST Framework muestra una página para probar.

### Configuración modificada

La clave secreta y los datos de MySQL se pasaron a `.env`. Se cambió una dirección de red local por `localhost`, se quitaron las imágenes subidas y se agregó `requirements.txt`.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** Python 3.12, Django 6.0.1 y MySQL 8.0. Se hicieron las cinco operaciones, se subió una imagen y se probaron datos faltantes y un identificador inexistente.

### Lo que está bien

- Es corto y completo. Cada archivo hace una sola cosa.
- La imagen es opcional, así que se puede registrar un platillo sin ella.
- Los campos faltantes se explican uno por uno con un error 400.

### Errores y cómo corregirlos

> **Acepta peticiones dirigidas a cualquier dominio.** [settings.py](examen_platillos/settings.py#L29), línea 29.
> **Por qué está mal:** con `ALLOWED_HOSTS = ['*']` se puede falsificar el encabezado `Host`. La API usa ese valor para armar la dirección de las imágenes: al enviar un dominio inventado, apareció en la respuesta.
> **Cómo mejorarlo:** `['localhost', '127.0.0.1']`, más el dominio real al publicar.

> **El origen permitido es el propio servidor.** [settings.py](examen_platillos/settings.py#L128), línea 128.
> **Por qué está mal:** CORS sirve para autorizar **otro** origen. Una página en el puerto 5173 quedaría bloqueada.
> **Cómo mejorarlo:** escribir la dirección de la página que usará la API, por ejemplo `http://localhost:5173`.

> **Se guardan tiempos y calorías negativos.** [platillo/models.py](platillo/models.py#L8-L9), líneas 8 y 9.
> **Por qué está mal:** un platillo con `-1` minutos se crea con estado 201.
> **Cómo mejorarlo:** `PositiveIntegerField`.

### Mejoras opcionales

- Pedir sesión para crear, editar y borrar. Ahora cualquiera puede hacerlo.
- Usar `TextField` para los ingredientes. En 400 caracteres no cabe una receta larga.
- Llamar `imagen` al campo `image`, como el resto.

## Conceptos para repasar

- [Django REST Framework](../../Guia%20de%20estudio%20-%20Teoria.md#5-django-rest-framework)
- [CORS](../../Guia%20de%20estudio%20-%20Teoria.md#6-cors)

[Volver a los trabajos](../README.md)
