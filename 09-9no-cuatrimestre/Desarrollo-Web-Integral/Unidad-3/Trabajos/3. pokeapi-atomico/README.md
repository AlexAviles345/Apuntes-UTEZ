# PokeAPI con Atomic Design

La misma aplicación del [trabajo anterior](../2.%20pokeapi/README.md), dividida en piezas pequeñas que se juntan para formar otras más grandes.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Separar la interfaz en átomos, moléculas, organismos y plantillas | [src/app/components](src/app/components) | Cumple |
| Usar esas piezas en las páginas | [src/app/page.tsx](src/app/page.tsx), [src/app/pokemon/[id]/page.tsx](src/app/pokemon/%5Bid%5D/page.tsx) | No cumple |
| Conservar el funcionamiento anterior | Toda la aplicación | No cumple: no arranca |

No se conserva el enunciado. Los requisitos se dedujeron del código y de los nombres de las carpetas.

## Cómo funciona

| Nivel | Piezas |
|---|---|
| **Átomos** | `BackLink`, `PokemonImage`, `PokemonNumber`, `PokemonTypeBadge`, `SortSelect` |
| **Moléculas** | `PokemonCard`, `PokemonStats`, `SortControls` |
| **Organismos** | `PokemonGrid`, `PokemonDetail` |
| **Plantillas** | `HomeTemplate`, `PokemonDetailTemplate` |

```mermaid
flowchart LR
    I["PokemonImage<br/>PokemonNumber"] --> C["PokemonCard"] --> G["PokemonGrid"] --> H["HomeTemplate"] --> P["page.tsx"]
```

Así se ve el detalle con las correcciones de abajo:

![Detalle armado con átomos y moléculas](detalle-corregido.webp)

## Ejecución

```bash
npm install
npm run dev
```

**Tal como está, no abre**: hay que corregir las importaciones que se explican abajo. El código se conserva como se entregó.

### Configuración modificada

Se quitaron los iconos y el README de la plantilla de Next.js.

## Revisión del trabajo

**Resultado:** No arranca. La división en piezas es buena, pero hay importaciones que no coinciden y las plantillas nunca se usan.
**Comprobado con:** `npm run build` (4 errores) y `npx tsc --noEmit` (9 errores). En una copia se hicieron las correcciones: compila y se comporta igual que la versión anterior.

### Lo que está bien

- Los átomos no saben nada de la aplicación: `BackLink` recibe la dirección y el texto.
- `PokemonImage` tiene una altura por defecto y permite cambiarla. Sirve en la tarjeta y en el detalle.
- `SortSelect` guarda las opciones en un arreglo: agregar una es agregar una línea.

### Errores y cómo corregirlos

> **Importaciones con llaves que no corresponden.** [PokemonGrid.tsx](src/app/components/organisms/PokemonGrid.tsx#L4-L5), líneas 4 y 5.
> **Por qué está mal:** `PokemonCard` y `SortControls` se exportan con `export default`, que se importa **sin** llaves. Las llaves buscan una exportación con ese nombre y no existe.
> **Cómo mejorarlo:**
>
> ```tsx
> import PokemonCard from "../molecules/PokemonCard";
> import SortControls from "../molecules/SortControls";
> import type { SortOption } from "../atoms/SortSelect";
> ```

> **Archivo que no existe.** [SortControls.tsx](src/app/components/molecules/SortControls.tsx#L1-L2), líneas 1 y 2.
> **Por qué está mal:** pide `@/app/types/sort`, pero ese tipo vive en `SortSelect.tsx`.
> **Cómo mejorarlo:** `import SortSelect, { type SortOption } from "../atoms/SortSelect";`

> **Tipo con otro nombre.** [PokemonStats.tsx](src/app/components/molecules/PokemonStats.tsx#L1-L5), líneas 1 a 5.
> **Por qué está mal:** no hay ningún tipo `Pokemon`; se llama `PokemonDetail`.
> **Cómo mejorarlo:** `import type { PokemonDetail } from "@/app/types/pokemon";` y usarlo en `Props`.

> **`Props` sin declarar.** [PokemonDetail.tsx](src/app/components/organisms/PokemonDetail.tsx#L6-L8), líneas 6 a 8; [PokemonDetailTemplate.tsx](src/app/components/templates/PokemonDetailTemplate.tsx#L4-L6), líneas 4 a 6, y [HomeTemplate.tsx](src/app/components/templates/HomeTemplate.tsx#L1-L5), líneas 1 a 5.
> **Por qué está mal:** se usa un tipo que no está en el archivo ni se importa. En `HomeTemplate` falta importar `PokemonListItem`.
> **Cómo mejorarlo:** en los dos de detalle se le cambia el nombre al importar, porque el componente también se llama `PokemonDetail`:
>
> ```tsx
> import type { PokemonDetail as Pokemon } from "../../types/pokemon";
>
> interface Props {
>   pokemon: Pokemon;
> }
> ```

> **Las plantillas no se usan.** [src/app/page.tsx](src/app/page.tsx#L7-L13), líneas 7 a 13, y [src/app/pokemon/[id]/page.tsx](src/app/pokemon/%5Bid%5D/page.tsx#L15-L70), líneas 15 a 70.
> **Por qué está mal:** las páginas siguen igual que en la versión sin dividir. El detalle repite a mano lo que ya hacen `BackLink`, `PokemonImage` y `PokemonStats`. Por eso los errores de esos archivos pasaron sin notarse.
> **Cómo mejorarlo:** la página pide los datos y la plantilla los acomoda:
>
> ```tsx
> export default async function HomePage() {
>   return <HomeTemplate pokemons={await getPokemons()} />;
> }
> ```

> **Nombre invisible en modo oscuro.** [PokemonCard.tsx](src/app/components/molecules/PokemonCard.tsx#L23), línea 23.
> **Por qué está mal:** al separar la tarjeta se perdió `text-gray-900`, y la letra clara del modo oscuro queda sobre fondo blanco.
> **Cómo mejorarlo:** devolver esa clase al `h2`. También falta en los datos de `PokemonStats` y en el título de `PokemonDetail`.

También siguen los detalles del trabajo anterior: `any`, `sizes`, el 404 y el título de la pestaña.

### Mejoras opcionales

- Ejecutar `npx tsc --noEmit` después de mover archivos. Encuentra todos estos errores en segundos, incluso en los que nadie usa todavía.
- Elegir una sola forma de exportar. Con exportaciones con nombre, el editor corrige las importaciones al renombrar.

## Conceptos para repasar

- [Atomic Design](../../Guia%20de%20estudio%20-%20Teoria.md#10-atomic-design)
- [Cómo decidir el nivel](../../Guia%20de%20estudio%20-%20Teoria.md#11-cómo-decidir-el-nivel)

[Volver a los trabajos](../README.md)
