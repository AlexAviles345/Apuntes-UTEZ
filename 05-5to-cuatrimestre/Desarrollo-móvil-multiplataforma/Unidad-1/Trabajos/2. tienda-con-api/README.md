# Tienda con API

Página de una tienda que muestra productos pedidos por internet a [Fake Store API](https://fakestoreapi.com/), un servicio gratuito con datos de prueba.

![Tienda con los productos que entrega la API](imagenes/productos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar los productos de una API | Cumple |
| Tener inicio, reseñas y contacto | Cumple parcialmente |
| Navegar entre las páginas | Cumple parcialmente |
| Verse bien en un teléfono | No cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant P as pokemones.html
    participant A as Fake Store API
    P->>A: GET /products
    A-->>P: Lista de 20 productos en JSON
    P->>P: Crea una tarjeta por producto
```

[pokemones.js](src/js/pokemones.js) pide los productos con `fetch`, arma el HTML de cada tarjeta con `forEach` y lo coloca en `productosSeccion`. Las reseñas y el contacto son datos inventados, escritos en el HTML. El diseño usa [Bootstrap](https://getbootstrap.com/), incluido en la carpeta.

## Ejecución

Abre `index.html` en el navegador. Necesita internet para cargar los productos.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los productos se muestran, pero parte del menú no funciona y en un teléfono se oculta el título.
**Comprobado con:** ejecución en Chrome en tamaño de computadora y de teléfono, y con la API bloqueada.

### Lo que está bien

- Usa `fetch` con `async` y `await`.
- Separa el JavaScript del HTML.
- Cada imagen de producto tiene su texto alternativo.

### Errores y cómo corregirlos

> **El segundo botón «Contacto» no hace nada.** [index.html](index.html#L38-L41), líneas 38 a 41.
> **Por qué está mal:** abre una ventana llamada `contactoModal`, que no existe en ninguna de las cuatro páginas. Quedó de otro proyecto.
> **Cómo mejorarlo:** quitar ese botón: el enlace anterior ya lleva a `contacto.html`.

> **«Inicio» no regresa al inicio.** [pokemones.html](pokemones.html#L27), línea 27.
> **Por qué está mal:** apunta a `#headerInicio`, que es la misma página. Pasa también en `reviews.html` y `contacto.html`.
> **Cómo mejorarlo:** usar `href="./index.html"`, como en la página principal.

> **El aviso de error se borra solo.** [pokemones.js](src/js/pokemones.js#L9-L31), líneas 9 a 31.
> **Por qué está mal:** si la API falla, `catch` escribe «No se encontraron los productos». Después el código sigue y la línea 31 pone un texto vacío encima. Con la API bloqueada la página queda en blanco.
> **Cómo mejorarlo:** envolver todo en un solo `try`. Así, si algo falla, no se llega a la parte que dibuja.
>
> ```js
> const cargarProductos = async () => {
>     const seccion = document.getElementById("productosSeccion");
>     seccion.textContent = "Cargando productos...";
>
>     try {
>         const response = await fetch(URL);
>         if (!response.ok) throw new Error(`Error ${response.status}`);
>         const productos = await response.json();
>         seccion.innerHTML = productos.map(crearTarjeta).join('');
>     } catch (error) {
>         seccion.textContent = "No se pudieron cargar los productos";
>     }
> };
> ```
>
> `crearTarjeta` recibe un producto y devuelve su HTML. Probado con la API bloqueada: el aviso se queda.

> **En un teléfono el menú tapa el título.** [pokemones.html](pokemones.html#L48), línea 48.
> **Por qué está mal:** el menú es fijo y mide 86 px, pero el contenido empieza al 10 % del ancho. En una pantalla de 390 px son 39 px.
> **Cómo mejorarlo:** usar una separación fija mayor que el menú, por ejemplo `margin-top: 110px`.

> **Quedaron textos de otros proyectos.** [contacto.html](contacto.html#L51), línea 51.
> **Por qué está mal:** la página de contacto se titula «Reviews». Además, las cuatro pestañas dicen «Portafolio de Alexandro», el logo se describe como «Loguito de Cheems» y el pie enlaza a PokéAPI.
> **Cómo mejorarlo:** revisar `<title>`, `alt`, encabezados y enlaces al reutilizar una página. Son lo que leen los buscadores y los lectores de pantalla.

> **Falta cerrar una etiqueta.** [contacto.html](contacto.html#L57-L62), líneas 57 a 62.
> **Por qué está mal:** se abren dos `<div>` y solo se cierra uno. El navegador lo corrige, pero puede mover los elementos siguientes.
> **Cómo mejorarlo:** agregar `</div>` antes de `</section>`. El [validador del W3C](https://validator.w3.org/) encuentra estos descuidos.

### Mejoras opcionales

- Renombrar `pokemones.html` y `pokemones.js` a `productos`.
- Dar una función a «Ver detalles», que hoy no abre nada.
- Borrar `reviews.js`, que está vacío, y el `console.log` de `pokemones.js`.
- Mostrar una copia de los productos si la API no responde.

### Configuración modificada

- Las imágenes se convirtieron a WebP. La portada pasó de 2.8 MB a 110 KB.
- Se quitaron dos imágenes que no se usaban.
- Los nombres, el correo y el teléfono son inventados.

## Conceptos para repasar

- [Pedir datos con fetch](../../Guia%20de%20estudio%20-%20Teoria.md#6-pedir-datos-con-fetch)
- `forEach` y `map`
- `alt`, `title` y accesibilidad

[Volver a los trabajos](../README.md)
