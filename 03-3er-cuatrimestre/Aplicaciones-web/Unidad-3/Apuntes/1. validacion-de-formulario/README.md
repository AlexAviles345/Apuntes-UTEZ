# Validación de un formulario

Formulario de inicio de sesión que revisa los datos con JavaScript antes de enviarlos.

## Objetivo

El comentario de [validacion.js](form/js/validacion.js) indica la regla: la contraseña debe tener una mayúscula, una minúscula, un número y ocho caracteres.

| Requisito | Estado |
|---|---|
| Impedir el envío si faltan datos | Cumple parcialmente |
| Contraseña de ocho caracteres o más | Cumple |
| Una mayúscula, una minúscula y un número | Pendiente |

## Cómo funciona

```mermaid
flowchart LR
    A[Clic en Iniciar] --> B["preventDefault() detiene el envío"]
    B --> C{¿Datos válidos?}
    C -->|Sí| D["formulario.submit()"]
    C -->|No| E[Mensaje de aviso]
```

- `required` revisa los campos vacíos antes que JavaScript.
- `formulario.submit()` envía el formulario sin disparar de nuevo el evento `submit`. Por eso no se repite la validación sin fin.
- La acción del formulario es `servlet`, una ruta de ejemplo que no existe en este apunte.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Detiene el envío y revisa la longitud. Faltan las demás reglas de la contraseña.
**Comprobado con:** Chrome, con el código original y con la corrección.

| Usuario | Contraseña | Original | Corregido |
|---|---|---|---|
| `ana` | `corta` | Rechaza | Rechaza |
| `ana` | `aaaaaaaa` | **Acepta** | Rechaza |
| `ana` | `ABCDEFG1` | **Acepta** | Rechaza |
| Tres espacios | `Abcdefg1` | **Acepta** | Rechaza |
| `ana` | `Abcdefg1` | Acepta | Acepta |

### Errores y cómo corregirlos

> **Acepta contraseñas que no cumplen la regla y usuarios con solo espacios.** [validacion.js](form/js/validacion.js), línea 10.
> **Por qué está mal:** la condición solo compara la longitud. Además, un texto con espacios es distinto de `""`.
> **Cómo mejorarlo:**
>
> ```js
> const SEGURA = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/;
> if (usuario.trim() !== "" && SEGURA.test(password)) {
>     formulario.submit();
> }
> ```

> **El mensaje no ayuda a corregir.** Misma función, en el `else`.
> **Por qué está mal:** «Revisa los datos proporcionados» no dice cuál dato falla ni qué regla no cumple.
> **Cómo mejorarlo:** escribir el motivo junto al campo, por ejemplo «La contraseña necesita un número».

### Mejoras opcionales

- Los campos solo tienen `placeholder`, que desaparece al escribir. Agrega un `<label>` a cada uno.
- Estas reglas son útiles al **crear** la cuenta. Al iniciar sesión basta con comprobar que los campos no estén vacíos.
- El servidor debe repetir la validación, porque la del navegador se puede saltar.

## Conceptos para repasar

- [Validar un formulario](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#7-validar-un-formulario)
- [Heurísticas de usabilidad](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-heurísticas-de-usabilidad)

[Volver a la materia](../../../README.md)
