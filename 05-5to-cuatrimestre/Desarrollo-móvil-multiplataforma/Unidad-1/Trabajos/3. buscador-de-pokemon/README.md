# Buscador de Pokémon

Página que busca un Pokémon por su nombre en [PokéAPI](https://pokeapi.co/) y muestra su imagen, altura y peso.

![Tarjeta con el resultado de buscar pikachu](imagenes/busqueda.webp)

La imagen es de la versión corregida, que conserva el resultado en pantalla.

## Objetivo

| Requisito | Estado |
|---|---|
| Buscar un Pokémon por nombre | No cumple con el botón |
| Mostrar sus datos | Cumple parcialmente |
| Avisar si no existe | No cumple |

## Cómo funciona

[pokemones.js](src/js/pokemones.js) lee lo escrito, lo pasa a minúsculas y pide `https://pokeapi.co/api/v2/pokemon/nombre`. Con la respuesta crea una tarjeta.

## Ejecución

Abre `index.html` y entra a **Pokemones**. Necesita internet.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La consulta es correcta, pero al usar el botón el resultado desaparece.
**Comprobado con:** ejecución en Chrome buscando un nombre correcto, uno que no existe y el campo vacío. La versión corregida se probó con los mismos casos.

### Lo que está bien

- Pasa el nombre a minúsculas, que es como lo espera la API.
- Reutiliza el menú y los estilos en las dos páginas.

### Errores y cómo corregirlos

> **El resultado desaparece al buscar.** [pokemones.html](pokemones.html#L60-L64), líneas 60 a 64.
> **Por qué está mal:** el botón es de tipo `submit`, así que envía el formulario y la página se recarga antes de mostrar la tarjeta.
> **Cómo mejorarlo:** escuchar el envío del formulario y cancelar la recarga. También funciona con la tecla Enter.
>
> ```html
> <form class="d-flex" role="search" onsubmit="cargarBusqueda(event)">
> ```

> **No avisa si el Pokémon no existe.** [pokemones.js](src/js/pokemones.js#L8-L15), líneas 8 a 15.
> **Por qué está mal:** `fetch` solo falla cuando no hay conexión. Si la API responde 404, `catch` no se ejecuta y el código falla al leer `pokemon.sprites`. En pantalla se queda el resultado anterior. Con el campo vacío pasa lo mismo.
> **Cómo mejorarlo:** revisar `response.ok` y terminar la función si algo salió mal:
>
> ```js
> const cargarBusqueda = async (evento) => {
>     evento.preventDefault();
>     const nombre = document.getElementById("inputBuscar").value.trim().toLowerCase();
>     const busquedas = document.getElementById("tablaBusquedas");
>
>     if (!nombre) {
>         busquedas.textContent = "Escribe el nombre de un pokemon";
>         return;
>     }
>
>     try {
>         const response = await fetch(`${URL}${encodeURIComponent(nombre)}`);
>         if (!response.ok) {
>             busquedas.textContent = "No se encontró el pokemon";
>             return;
>         }
>         mostrarPokemon(busquedas, await response.json());
>     } catch (error) {
>         busquedas.textContent = "No hay conexión. Intenta de nuevo.";
>     }
> };
> ```
>
> `mostrarPokemon` crea la tarjeta. Probado: muestra el aviso correcto en cada caso.

> **La altura y el peso no tienen unidad.** [pokemones.js](src/js/pokemones.js#L18), línea 18.
> **Por qué está mal:** la API los entrega en decímetros y hectogramos. Pikachu aparece con altura 4 y peso 60, que parecen metros y kilos.
> **Cómo mejorarlo:** dividir entre 10: `${pokemon.height / 10} m` y `${pokemon.weight / 10} kg`. Resultado: 0.4 m y 6 kg.

> **Varios enlaces del menú no llevan a nada.** [index.html](index.html#L32-L42), líneas 32 a 42.
> **Por qué está mal:** «Proyectos», «Galería» y «Contacto» apuntan a partes de otro proyecto. En `pokemones.html`, «Inicio» tampoco regresa a la portada.
> **Cómo mejorarlo:** dejar solo «Inicio» (`./index.html`) y «Pokemones» (`./pokemones.html`).

### Mejoras opcionales

- Cambiar el título «Portafolio de Alexandro» y el texto alternativo «Loguito de Cheems».
- Dar una función a «Ver detalles» o quitarlo.
- No llamar `URL` a la constante: ese nombre ya lo usa el navegador.

### Configuración modificada

- Las imágenes se convirtieron a WebP.

## Conceptos para repasar

- [Pedir datos con fetch](../../Guia%20de%20estudio%20-%20Teoria.md#6-pedir-datos-con-fetch)
- Eventos de un formulario y `preventDefault`
- Códigos de respuesta HTTP

[Volver a los trabajos](../README.md)
