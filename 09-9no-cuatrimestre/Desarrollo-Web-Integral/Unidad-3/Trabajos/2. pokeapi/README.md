# PokeAPI

Los primeros 20 Pokémon, ordenados por número o nombre, con una página para cada uno.

![Lista de Pokémon](lista.webp)

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Consultar una API desde el servidor | [src/app/lib/pokemon.ts](src/app/lib/pokemon.ts#L5-L26) | Cumple |
| Ordenar la lista | [src/app/components/PokemonGrid.tsx](src/app/components/PokemonGrid.tsx#L12-L24) | Cumple |
| Ver el detalle y regresar | [src/app/pokemon/[id]/page.tsx](src/app/pokemon/%5Bid%5D/page.tsx#L11-L71) | Cumple |

No se conserva el enunciado. Los requisitos se dedujeron del código. Los datos vienen de [PokéAPI](https://pokeapi.co/), una API pública.

## Cómo funciona

```mermaid
flowchart TD
    P["page.tsx<br/>servidor"] --> LIB["lib/pokemon.ts<br/>consulta la API"]
    P --> G["PokemonGrid<br/>navegador: guarda el orden"]
    G --> S["SortControls"]
    G --> C["PokemonCard"]
```

Comparado con la [tienda de productos](../1.%20tienda-de-productos/README.md), cada parte tiene su archivo: la consulta en `lib`, los tipos en `types` y cada pieza visual en `components`. La lista llega ya armada desde el servidor y solo el orden se resuelve en el navegador.

![Detalle de un Pokémon](detalle.webp)

## Ejecución

```bash
npm install
npm run dev
```

Se abre en `http://localhost:3000`. Necesita internet.

### Configuración modificada

Se quitaron los iconos y el README de la plantilla de Next.js.

## Revisión del trabajo

**Resultado:** Cumple. Todo funciona; falta manejar un Pokémon que no existe.
**Comprobado con:** `npm run build` y Chrome: 20 tarjetas, los cuatro órdenes, el detalle de Charizard (1.7 m, 90.5 kg, 240 de experiencia), el regreso y un número inexistente.

### Lo que está bien

- La consulta se hace en el servidor: la lista aparece desde el primer momento.
- `res.ok` se revisa antes de leer la respuesta. `fetch` no lanza error con un 404.
- La API da el peso en hectogramos y la altura en decímetros; se dividen entre 10 para mostrar kg y m.
- `next.config.ts` permite imágenes solo del sitio que se usa.

### Errores y cómo corregirlos

> **Un Pokémon inexistente responde 500.** [src/app/lib/pokemon.ts](src/app/lib/pokemon.ts#L28-L33), líneas 28 a 33.
> **Por qué está mal:** `/pokemon/99999` no es una falla del servidor: esa página no existe. Le corresponde un 404.
> **Cómo mejorarlo:** separar los dos casos, con `notFound` de `next/navigation`:
>
> ```ts
> if (res.status === 404) notFound();
> if (!res.ok) throw new Error("Error al obtener el pokemon");
> ```

> **Tipos apagados con `any`.** [src/app/lib/pokemon.ts](src/app/lib/pokemon.ts#L16), líneas 16 y 42.
> **Por qué está mal:** TypeScript deja de revisar esa parte. Si se escribe `p.nmae`, no avisa.
> **Cómo mejorarlo:** describir solo lo que se usa: `data.results.map((p: { name: string; url: string }) => …)`.

> **`params` con el tipo anterior.** [src/app/pokemon/[id]/page.tsx](src/app/pokemon/%5Bid%5D/page.tsx#L5-L9), líneas 5 a 9.
> **Por qué está mal:** desde Next.js 15 es una promesa. El `await` ya está, pero el tipo dice otra cosa y permitiría leer `params.id` sin esperar.
> **Cómo mejorarlo:** `params: Promise<{ id: string }>`.

> **Imágenes más grandes de lo necesario.** [src/app/components/PokemonCard.tsx](src/app/components/PokemonCard.tsx#L16-L21), líneas 16 a 21.
> **Por qué está mal:** con `fill` y sin `sizes`, el navegador supone que la imagen ocupa toda la pantalla. Pide una de 1920 píxeles para un espacio de 257.
> **Cómo mejorarlo:** `sizes="(min-width: 1280px) 25vw, (min-width: 640px) 50vw, 100vw"`.

> **Página en inglés y sin nombre.** [src/app/layout.tsx](src/app/layout.tsx#L15-L27), líneas 15 a 27.
> **Por qué está mal:** la pestaña dice "Create Next App" y el idioma declarado no es el de los textos.
> **Cómo mejorarlo:** un título propio y `lang="es"`. En el detalle, `generateMetadata` puede poner el nombre del Pokémon.

### Mejoras opcionales

- Agregar búsqueda y paginación: la API tiene más de mil Pokémon y solo se piden 20.
- Agregar `loading.tsx` y `error.tsx` para los momentos de espera y de falla.

## Conceptos para repasar

- [Archivos con nombre especial](../../Guia%20de%20estudio%20-%20Teoria.md#4-archivos-con-nombre-especial)
- [Cuándo se arma la página](../../Guia%20de%20estudio%20-%20Teoria.md#6-cuándo-se-arma-la-página)

[Volver a los trabajos](../README.md)
