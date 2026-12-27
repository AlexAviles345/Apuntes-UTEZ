# Seguimiento de una traza

Un servicio calcula cuánto debe esperar una persona después de varios intentos fallidos. Con tres intentos se cae. Hay que encontrar la causa en el registro y corregirla.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Repetir el error | [Repetir el ejercicio](#repetir-el-ejercicio) | Cumple |
| Encontrar el archivo y la línea | [La traza](#la-traza) | Cumple |
| Corregir la regla: con 3 intentos o más se bloquea y la espera es positiva | [security_event_service.py](backend/services/security_event_service.py#L12-L22), líneas 12 a 22 | Cumple |
| Comprobar antes y después | [Resultados](#resultados) | Cumple |

El proyecto base se entregó hecho, con el error incluido. El trabajo consistió en encontrarlo y corregirlo.

## Cómo funciona

```mermaid
flowchart LR
    U["Petición"] --> V["lab_views.py"] --> S["security_event_service.py"]
    S -- "funciona" --> O["200"]
    S -- "falla" --> L["error.log<br>con la traza"] --> E["500"]
```

La dirección recibe tres datos: `username`, `ip` y `attempts`. El servicio limpia los datos y calcula el bloqueo.

### La traza

Lo importante de `error.log`:

```text
  File "backend/lab_views.py", line 17, in security_event_lab
    result = process_security_event(payload)
  File "backend/services/security_event_service.py", line 32, in process_security_event
    policy = build_lockout_policy(event)
  File "backend/services/security_event_service.py", line 14, in build_lockout_policy
    retry_after_seconds = 60 // (attempts - 3)
                                 └ 3
ZeroDivisionError: division by zero
```

La causa está en la línea 14: con `attempts = 3`, la resta da cero.

### La corrección

```python
# Antes
retry_after_seconds = 60 // (attempts - 3)

# Después
retry_after_seconds = 0
if attempts >= 3:
    retry_after_seconds = 60 * (attempts - 2)
```

### Resultados

| Intentos | Antes | Después |
|---|---|---|
| 2 | Espera de **-60** segundos | 0, sin bloqueo |
| 3 | Error 500 | 60, bloqueada |
| 4 | 60 | 120 |
| 5 | 30 | 180 |

El error no era solo la división. Antes, **a más intentos, menos espera**. Un `try` que ocultara el error habría dejado esa regla mal.

## Ejecución

```bash
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
python manage.py runserver
```

Prueba <http://localhost:8000/lab/security-event/?username=ana&ip=10.0.0.3&attempts=3>.

### Repetir el ejercicio

Para practicar desde cero, cambia las líneas 14 a 16 del servicio por la versión de "Antes", abre la dirección anterior y busca la causa en `logs/error.log`.

### Configuración modificada

- `SECRET_KEY` se cambió por un texto de ejemplo.
- Se quitaron la base de datos y los registros, porque incluían rutas de una computadora.
- Se agregaron `requirements.txt` y `.gitignore`.

## Revisión del trabajo

**Resultado:** Cumple. Encuentra la línea exacta y corrige la regla completa.
**Comprobado con:** Python 3.12, Django 6.0.1 y Loguru 0.8. Se probaron las dos versiones con 2, 3 y 4 intentos, un número negativo, texto, un valor vacío, un número enorme y un nombre con salto de línea.

### Lo que está bien

- Corrige la regla y no solo la división entre cero.
- La espera crece con cada intento, como se esperaba de un bloqueo.
- Muestra pruebas de antes y después.

### Errores y cómo corregirlos

El primero es de la corrección; los demás ya estaban en el proyecto base.

> **La espera no tiene límite.** [security_event_service.py](backend/services/security_event_service.py#L16), línea 16.
> **Por qué está mal:** con un número muy grande de intentos, la espera no termina nunca.
> **Cómo mejorarlo:** `min(60 * (attempts - 2), 3600)`, para esperar una hora como máximo.

> **Un dato incorrecto responde 500.** [security_event_service.py](backend/services/security_event_service.py#L8), línea 8.
> **Por qué está mal:** `attempts=abc` provoca un `ValueError` que se registra como falla del servidor. También se acepta `-5`.
> **Cómo mejorarlo:** revisar el dato en la vista y responder 400:
>
> ```python
> try:
>     attempts = int(request.GET.get("attempts", "0"))
> except ValueError:
>     attempts = -1
> if not 0 <= attempts <= 100:
>     return JsonResponse(
>         {"status": "error", "detail": "attempts debe ser un entero de 0 a 100"},
>         status=400,
>     )
> ```

> **Se pueden inventar líneas en el registro.** [security_event_service.py](backend/services/security_event_service.py#L27-L32), líneas 27 a 32.
> **Por qué está mal:** un `username` con `%0A` agrega un renglón falso. Se comprobó.
> **Cómo mejorarlo:** reemplazar los saltos de línea antes de guardar, como en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#8-inyección-en-el-registro).

> **Se pierden los mensajes de tres niveles.** [settings.py](backend/settings.py#L130-L153), líneas 130 a 153.
> **Por qué está mal:** solo hay archivos para `DEBUG` y `ERROR`, con un filtro que descarta los demás. "Lab event processed" es `INFO` y nunca se guarda. Tampoco un `CRITICAL`.
> **Cómo mejorarlo:** quitar los `filter` y usar un archivo general y uno de errores.

> **Quien llama decide su IP y sus intentos.** [lab_views.py](backend/lab_views.py#L10-L14), líneas 10 a 14.
> **Por qué está mal:** alguien puede culpar a otra dirección o decir siempre que va en su primer intento. Es válido para practicar, pero no en un sistema real.
> **Cómo mejorarlo:** contar los intentos en el servidor y leer la IP de la conexión, con `request.META['REMOTE_ADDR']`.

`LOGGING_CONFIG = None` provoca el mismo problema que en el [trabajo anterior](../2.%20registro-con-loguru/README.md#errores-y-cómo-corregirlos).

## Conceptos para repasar

- [Leer una traza de error](../../Guia%20de%20estudio%20-%20Teoria.md#9-leer-una-traza-de-error)
- [Responder errores sin dar pistas](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-responder-errores-sin-dar-pistas)

[Volver a los trabajos](../README.md)
