# Página de presentación

Página personal con encabezado, imagen, datos, habilidades y pasatiempos. Los datos de contacto son ficticios.

![Página de presentación con encabezado azul, imagen de perfil, listas y pie de página](imagenes/01-pagina.webp)

## Objetivo

Crear una página que hable de uno mismo e incluya estos elementos:

| Requisito | Estado |
|---|---|
| Introducción | Cumple |
| Imagen | Cumple |
| Nombre, edad, lugar de origen y carrera | Cumple |
| Habilidades y pasatiempos | Cumple |
| Un dato interesante | Cumple |
| Estilos y fondo con CSS | Cumple parcialmente |

## Cómo funciona

| Archivo | Contenido |
|---|---|
| [index.html](Presentacion/index.html) | `header`, `section`, `main` y `footer`. Una lista con viñetas y otra numerada |
| [styles.css](Presentacion/css/styles.css) | Colores, borde redondeado del encabezado y pie de página |

Abre [index.html](Presentacion/index.html) en el navegador.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Tiene todo el contenido pedido. La imagen de fondo no aparece.
**Comprobado con:** Chrome, con el código original y con la corrección propuesta.

### Lo que está bien

- Usa etiquetas que indican el papel de cada parte, en lugar de solo `div`.
- La imagen tiene texto alternativo.
- Agrega `background-color` además de la imagen. Gracias a eso, la página no queda en blanco cuando el fondo falla.

### Errores y cómo corregirlos

> **El fondo no carga.** [styles.css](Presentacion/css/styles.css), línea 4.
> **Por qué está mal:** tiene dos errores. La ruta parte del archivo CSS, así que `img/` se busca dentro de `css/`. Además, la extensión tiene una letra de más: `.aviff`. El navegador busca `css/img/fondo.aviff`, que no existe.
> **Cómo mejorarlo:**
>
> ```css
> background-image: url(../img/fondo.avif);
> background-size: cover;
> ```
>
> `cover` evita que la imagen se repita como mosaico.

### Mejoras opcionales

- La clase `.contenido` alinea el texto a la izquierda, pero ningún elemento la usa. Por eso las viñetas quedan lejos de su texto. Se resuelve con `<main class="contenido">`.
- El título de la pestaña es «Document». Conviene que diga de qué trata la página.
- La página salta de `<h1>` a `<h3>`. Los subtítulos deberían ser `<h2>`.
- Los datos separados con `<br>` se leen mejor como una lista.

## Conceptos para repasar

- [HTML y rutas](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#1-html)
- [CSS](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#2-css)

[Volver a los trabajos](../README.md)
