# Bootstrap: ejercicio en clase

Dos páginas con Bootstrap: un inicio de sesión centrado y una vista con barra de navegación y tabla.

## Objetivo

Objetivo inferido de las páginas.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Centrar una tarjeta en la pantalla | [index.html](pagina/index.html#L11), línea 11 | Cumple |
| Construir un formulario con la cuadrícula | [index.html](pagina/index.html#L17), líneas 17 a 32 | Cumple parcialmente |
| Enlazar una segunda página con barra y tabla | [home.html](pagina/src/view/home.html#L14) | Cumple |

## Cómo funciona

![Tarjeta de inicio de sesión con dos campos, un botón y un enlace](imagenes/01-inicio-de-sesion.webp)

**Centrado.** El contenedor ocupa toda la pantalla y usa flexbox: `justify-content-center` centra en horizontal y `align-items-center` en vertical.

**Ancho adaptable.** La tarjeta tiene tres clases de columna. Bootstrap divide el ancho en 12 partes:

| Clase | Pantalla | Ancho de la tarjeta |
|---|---|---|
| `col-12` | Menos de 768 px | Todo |
| `col-md-6` | Desde 768 px | La mitad |
| `col-lg-3` | Desde 992 px | Una cuarta parte |

El enlace del formulario lleva a la segunda página:

![Barra de navegación y tabla con tres filas](imagenes/02-vista-principal.webp)

## Ejecución

Abre [index.html](pagina/index.html) en el navegador. Bootstrap 5.3.3 se carga desde internet.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El diseño se adapta bien; al formulario le faltan detalles de accesibilidad.
**Comprobado con:** las dos páginas en 1100 y 390 px de ancho. No aparece desplazamiento horizontal.

### Lo que está bien

- Resuelve el diseño con clases, sin escribir CSS propio.
- Se adapta al teléfono.

### Errores y cómo corregirlos

> **Las etiquetas no están unidas a sus campos.** [index.html](pagina/index.html#L20), líneas 20 y 24.
> **Por qué está mal:** `for=""` está vacío. Al hacer clic en el texto no se activa el campo, y un lector de pantalla no puede decir qué se debe escribir.
> **Cómo mejorarlo:** usar el mismo valor en `for` y en `id`. Con `name`, además, el dato se envía.
>
> ```html
> <label for="usuario"><small>Usuario o correo electrónico</small></label>
> <input type="text" class="form-control" id="usuario" name="usuario" autocomplete="username" required>
> ```

> **El idioma de la página no es el correcto.** [index.html](pagina/index.html#L2), línea 2.
> **Por qué está mal:** `lang="en"` indica inglés. Los lectores de pantalla pronuncian mal el texto y el navegador ofrece traducirlo.
> **Cómo mejorarlo:** `<html lang="es">`.

### Mejoras opcionales

- "¿Olvidaste tu contraseña?" lleva a la vista principal. Debería abrir una página para recuperarla.
- La tabla usa los datos de ejemplo de Bootstrap. Con encabezados y datos propios se entiende mejor su propósito.

## Conceptos para repasar

- [Bootstrap](../../Guia%20de%20estudio%20-%20Teoria.md#11-bootstrap)

[Volver a los trabajos](../README.md)
