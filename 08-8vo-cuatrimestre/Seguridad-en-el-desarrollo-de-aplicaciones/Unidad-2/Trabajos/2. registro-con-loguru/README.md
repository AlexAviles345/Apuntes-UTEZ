# Registro con Loguru

Proyecto de Django que escribe un mensaje de cada nivel y guarda cada uno en su propio archivo.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Configurar Loguru en Django | [settings.py](backend/settings.py#L122-L174), líneas 122 a 174 | Cumple |
| Separar los mensajes por nivel | [settings.py](backend/settings.py#L122-L174) | Cumple |
| Rotar, conservar y comprimir los archivos | [settings.py](backend/settings.py#L129-L131), líneas 129 a 131 | Cumple |
| Enviar a Loguru los mensajes de Django | [interceptor.py](backend/interceptor.py) | No cumple |
| Probar los cinco niveles | [urls.py](backend/urls.py) | Cumple |

No se conserva el enunciado. Los requisitos se dedujeron del código.

## Cómo funciona

```mermaid
flowchart LR
    V["/test/"] --> G["Loguru"]
    G --> D["debug.log"]
    G --> I["info.log"]
    G --> W["warning.log"]
    G --> E["error.log<br>ERROR y CRITICAL"]
    J["Django: 404 y 500"] -.->|"no llega"| G
```

La carpeta `logs/` se crea sola al iniciar. Así queda cada archivo después de abrir `/test/`:

```text
 2026-12-26 16:16:51 | WARNING  | backend.urls: test_logger: 25 - This is a warning message
```

## Ejecución

```bash
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
python manage.py runserver
```

Abre <http://localhost:8000/test/> y revisa la carpeta `logs`.

### Configuración modificada

- `SECRET_KEY` se cambió por un texto de ejemplo.
- Se quitaron la base vacía y los registros generados.
- Se agregaron `requirements.txt` y `.gitignore`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los mensajes propios se guardan bien, pero los de Django nunca llegan a los archivos.
**Comprobado con:** Python 3.12, Django 6.0.1 y Loguru 0.8. Se abrió `/test/` y una dirección inexistente, con el código original y con cada corrección.

### Lo que está bien

- Todos los archivos tienen rotación, retención y compresión.
- El formato incluye módulo, función y línea.
- La idea del intermediario es correcta: es la forma recomendada de unir `logging` con Loguru.

### Errores y cómo corregirlos

> **Django ignora la configuración del intermediario.** [settings.py](backend/settings.py#L120), línea 120.
> **Por qué está mal:** `LOGGING_CONFIG = None` le pide a Django que no aplique `LOGGING`. Se comprobó: un 404 aparece en la consola, pero en ningún archivo.
> **Cómo mejorarlo:** borrar esa línea. Con eso el 404 ya se guarda en `warning.log`.

> **El intermediario anota la línea equivocada.** [interceptor.py](backend/interceptor.py#L11), línea 11.
> **Por qué está mal:** la profundidad fija en 2 ya no coincide con las versiones actuales de Python. Después de la corrección anterior se lee `logging: callHandlers: 1762`, que es el interior de Python.
> **Cómo mejorarlo:** contar desde la función actual, como en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#6-loguru-con-django). El mensaje cambia a `django.utils.log: log_message: 249`.

> **Puede guardar contraseñas.** [settings.py](backend/settings.py#L142), línea 142.
> **Por qué está mal:** `diagnose: True` escribe el valor de cada variable junto a la traza. Se probó con una contraseña inventada y apareció completa en el archivo.
> **Cómo mejorarlo:** `'diagnose': DEBUG`, para que solo funcione mientras se programa.

> **Los registros duran dos días.** [settings.py](backend/settings.py#L130), línea 130 y las equivalentes.
> **Por qué está mal:** un ataque del viernes ya no tiene evidencia el lunes.
> **Cómo mejorarlo:** al menos 90 días para los errores y los eventos de seguridad.

> **Separar por nivel rompe la historia.** [settings.py](backend/settings.py#L127), línea 127 y las equivalentes.
> **Por qué está mal:** para saber qué pasó antes de un error hay que abrir cuatro archivos y comparar horas.
> **Cómo mejorarlo:** un archivo con todo, `app.log`, y otro solo con errores, `error.log`. Basta con quitar los `filter`: `level` ya incluye los niveles superiores.

### Mejoras opcionales

- Cambiar `LOGURU_LOGGINS` por `LOGURU_LOGGING`.
- Quitar los espacios dentro de `{time: ...}` y `{name}: {function}: {line}`, y agregar la zona horaria con `ZZ`.
- Quitar `/test/` antes de publicar: cualquiera podría llenar el registro.

## Conceptos para repasar

- [Niveles](../../Guia%20de%20estudio%20-%20Teoria.md#2-niveles)
- [Loguru con Django](../../Guia%20de%20estudio%20-%20Teoria.md#6-loguru-con-django)
- [Rotar, conservar y comprimir](../../Guia%20de%20estudio%20-%20Teoria.md#7-rotar-conservar-y-comprimir)

[Volver a los trabajos](../README.md)
