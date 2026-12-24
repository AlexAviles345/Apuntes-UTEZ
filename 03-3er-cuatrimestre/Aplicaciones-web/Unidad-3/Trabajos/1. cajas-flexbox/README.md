# Cajas con flexbox

Tres cajas centradas en la pantalla que se acomodan en fila o en columna según el ancho.

| Pantalla ancha | Teléfono |
|---|---|
| ![Tres cajas verdes en fila dentro de un contenedor blanco](imagenes/01-ancha.webp) | ![Las mismas cajas, una debajo de otra](imagenes/02-movil.webp) |

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Centrar el contenedor en la página | `body` en [style.css](Cajas/css/style.css) | Cumple |
| Repartir las cajas en una fila | `.container` | Cumple |
| Centrar el número dentro de cada caja | `.box` | Cumple |
| Cambiar a columna en pantallas de 600 px o menos | `@media` | Cumple |

## Cómo funciona

Flexbox se usa tres veces, una dentro de otra:

| Elemento | Qué acomoda | Propiedades |
|---|---|---|
| `body` | El contenedor, en el centro de la ventana | `justify-content: center` y `align-items: center` |
| `.container` | Las tres cajas | `justify-content: space-around` |
| `.box` | El número | `justify-content: center` y `align-items: center` |

Para verlo, abre [index.html](Cajas/index.html) en el navegador y cambia el ancho de la ventana.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** Chrome, con ventanas de 1000 × 420, 420 × 640 y 420 × 400 píxeles.

### Lo que está bien

- La página se adapta con una sola regla.
- El CSS está en su propio archivo y las clases tienen nombres claros.

### Mejoras opcionales

> **En ventanas bajas se corta la parte de arriba.** [style.css](Cajas/css/style.css), línea 5.
> **Por qué pasa:** `height: 100vh` obliga al `body` a medir lo mismo que la ventana. Con 400 px de alto, las tres cajas en columna no caben, sobresalen por arriba y ahí no se puede desplazar la página.
> **Cómo mejorarlo:** `min-height: 100vh`. Así el `body` crece con su contenido.

- En columna, las cajas quedan pegadas. `gap: 16px` en `.container` las separa.
- Cada caja mide 140 px y no los 100 px que indica `width`, porque se suma el `padding`. Con `box-sizing: border-box` mediría 100.
- La página está en español, pero declara `lang="en"`.

## Conceptos para repasar

- [Diseño con flexbox y grid](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#3-diseño-con-flexbox-y-grid)
- [Diseño adaptable](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#4-diseño-adaptable)

[Volver a los trabajos](../README.md)
