# Color de fondo por ancho

Una caja que cambia de color según el ancho de la ventana. Sirve para entender las reglas `@media`, la base del diseño adaptable.

## Objetivo

| Requisito | Estado |
|---|---|
| Azul en pantallas de hasta 600 px | Cumple |
| Verde entre 601 y 1023 px | Cumple |
| Rojo desde 1024 px | Cumple |

## Cómo funciona

[index.html](index.html) solo tiene la caja. Los colores están en [estilos.css](estilos.css):

| Ancho | Regla | Color |
|---|---|---|
| Hasta 600 px | `max-width: 600px` | Azul |
| De 601 a 1023 px | `min-width: 601px` y `max-width: 1023px` | Verde |
| Desde 1024 px | `min-width: 1024px` | Rojo |

## Ejecución

Abre `index.html` en el navegador y cambia el ancho de la ventana.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** ejecución en Chrome con anchos de 500, 600, 601, 800, 1023 y 1024 px.

### Lo que está bien

- Los tres rangos no se repiten ni dejan huecos entre anchos enteros.
- El CSS está en su propio archivo.

### Errores y cómo corregirlos

> **Aparece una barra de desplazamiento horizontal.** [estilos.css](estilos.css#L2), línea 2.
> **Por qué está mal:** `width: 100%` no incluye los 20 px de relleno de cada lado. En todos los anchos probados la caja sobresale 32 px.
> **Cómo mejorarlo:** agregar `box-sizing: border-box`, que cuenta el relleno dentro del ancho. Probado: ya no sobresale.
>
> ```css
> .responsive-box {
>     width: 100%;
>     padding: 20px;
>     box-sizing: border-box;
> }
> ```

### Mejoras opcionales

- Escribir primero el estilo del teléfono y usar solo `min-width` para los anchos mayores. Se necesitan menos reglas.
- Cambiar el título «Document» y `lang="en"` por un título propio y `lang="es"`.

## Conceptos para repasar

- [Diseño adaptable](../../Guia%20de%20estudio%20-%20Teoria.md#4-diseño-adaptable)
- Modelo de caja y `box-sizing`
- Diferencia entre `min-width` y `max-width`

[Volver a los trabajos](../README.md)
