# Taller mecánico

Registro de los carros de un taller: agregar, editar, buscar y eliminar.

![Lista de carros del taller](lista.webp)

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Altas, cambios y bajas | [CarCrud.tsx](src/app/components/templates/CarCrud.tsx#L48-L66) | Cumple al corregir dos líneas |
| Compartir los datos con Context | [CarsContext.tsx](src/app/context/CarsContext.tsx#L29-L155) | Cumple |
| Organizar con Atomic Design | [src/app/components](src/app/components) | Cumple |
| Buscar un carro | [carStore.ts](src/app/service/carStore.ts#L15-L20) | Cumple parcialmente: solo por dueño |

No se conserva el enunciado. Los requisitos se dedujeron del código. El trabajo adapta un ejemplo de recetas de bebidas a carros. Los nombres de la lista son inventados.

## Cómo funciona

```mermaid
flowchart LR
    U["CarCrud"] -- "useCars()" --> C["CarsContext"] --> S["Carservice<br/>imita una API"] --> M["carStore<br/>arreglo en memoria"]
```

Los componentes no saben de dónde salen los datos: se los piden al contexto. `Carservice` imita una API, con todo y espera de 80 milisegundos. Para usar una de verdad solo habría que cambiar ese archivo.

Los datos viven en la memoria del navegador, así que al recargar vuelven los iniciales.

![Formulario para agregar un carro](formulario.webp)

## Ejecución

```bash
npm install
npm run dev
```

**Tal como está, responde error 500**: hay que corregir las dos líneas que se explican primero. Las capturas son de una copia con ese cambio.

### Configuración modificada

Se quitaron los iconos y el README de la plantilla de Next.js.

## Revisión del trabajo

**Resultado:** No arranca por dos líneas. Con ellas corregidas, funciona todo lo principal.
**Comprobado con:** `npm run build` y Chrome en una copia corregida: agregar, editar, eliminar con confirmación, buscar, cerrar con Escape y datos incorrectos.

### Lo que está bien

- Las capas están separadas: interfaz, estado, servicio y datos.
- `useCars` avisa si se usa fuera de su `Provider`, en lugar de fallar más adelante con un mensaje confuso.
- Eliminar pide confirmación y dice de quién es el carro.
- El botón se desactiva mientras guarda, para no registrar dos veces.
- La ventana indica `role="dialog"`, se cierra con Escape y detiene el desplazamiento del fondo.

### Errores y cómo corregirlos

> **El nombre del archivo no coincide.** [service/car.ts](src/app/service/car.ts#L16), línea 16.
> **Por qué está mal:** importa `./Carstore` y el archivo es `carStore.ts`. Windows no distingue mayúsculas, pero Next.js sí las revisa, igual que un servidor Linux.
> **Cómo mejorarlo:** `from "./carStore"`.

> **Un reemplazo automático cambió de más.** [types/api.ts](src/app/types/api.ts#L24), línea 24.
> **Por qué está mal:** `Error` tiene una propiedad `name`, no `owner`. Al cambiar `name` por `owner` en todo el proyecto, también se tocó esta línea y dejó de compilar.
> **Cómo mejorarlo:** `this.name = "ApiError"`. Para cambiar el nombre de un campo conviene *Rename Symbol* (F2 en VS Code), que solo modifica sus usos reales.

> **Encabezado equivocado.** [CarList.tsx](src/app/components/organisms/CarList.tsx#L27), línea 27.
> **Por qué está mal:** la primera columna muestra al dueño, pero dice "Modelo", y hay otra "Modelo" al lado.
> **Cómo mejorarlo:** cambiarlo por "Dueño".

> **La búsqueda confunde.** [carStore.ts](src/app/service/carStore.ts#L15-L20), líneas 15 a 20, y [CarList.tsx](src/app/components/organisms/CarList.tsx#L10-L20), líneas 10 a 20.
> **Por qué está mal:** al buscar "civic" no encuentra nada, y el mensaje dice "No hay Carros todavía", como si se hubieran borrado. Además, después de agregar uno se ven todos, pero el buscador conserva el texto anterior.
> **Cómo mejorarlo:** buscar en todos los campos y usar otro mensaje cuando hay un filtro:
>
> ```ts
> return Cars.filter((c) =>
>   [c.owner, c.model, c.brand].some((campo) => campo.toLowerCase().includes(term)),
> );
> ```

> **El año acepta letras.** [service/car.ts](src/app/service/car.ts#L113-L120), líneas 113 a 120, y [CarForm.tsx](src/app/components/organisms/CarForm.tsx#L87-L95), líneas 87 a 95.
> **Por qué está mal:** solo se revisa que no esté vacío. Se puede guardar "abc".
> **Cómo mejorarlo:** `type="number"` con `min` y `max` en el formulario, y la misma regla en el servicio: `if (!/^(19|20)\d{2}$/.test(input.year)) throw new ApiError(400, "El año no es válido");`

> **El rojo está en el botón de editar.** [RowActions.tsx](src/app/components/molecules/RowActions.tsx#L12-L17), líneas 12 a 17.
> **Por qué está mal:** el rojo avisa peligro. Aquí marca "Editar", y "Eliminar" queda gris.
> **Cómo mejorarlo:** mover `variant="danger"` al segundo botón.

> **Restos del ejemplo anterior.** [CarForm.tsx](src/app/components/organisms/CarForm.tsx#L63), líneas 63, 93 y 104, y [types/api.ts](src/app/types/api.ts#L3-L11), líneas 3 a 11.
> **Por qué está mal:** el formulario sugiere "Margarita", "Copa de carro" y "Cómo preparar el carro…". En el código, la lista de carros se llama `drinks`.
> **Cómo mejorarlo:** "Ana Torres", "2020" y "Falla o servicio que necesita", y renombrar `drinks` a `cars`.

### Mejoras opcionales

- Quitar el `console.log` de [carStore.ts](src/app/service/carStore.ts#L16) y la importación de `Select` que no se usa en [CarForm.tsx](src/app/components/organisms/CarForm.tsx#L7).
- Escribir las variables con minúscula (`cars`, `car`). La mayúscula inicial se reserva para tipos y componentes.
- Guardar en `localStorage` o conectar una API para no perder los datos al recargar.

## Conceptos para repasar

- [Context y Provider](../../Guia%20de%20estudio%20-%20Teoria.md#9-context-y-provider)
- [Atomic Design](../../Guia%20de%20estudio%20-%20Teoria.md#10-atomic-design)

[Volver a los trabajos](../README.md)
