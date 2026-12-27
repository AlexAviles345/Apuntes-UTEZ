# Tienda de productos

Un catálogo que se ordena por precio o calificación, con una página de detalle para cada producto.

![Lista de productos con el selector de orden](lista.webp)

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Consultar los productos de una API | [app/page.tsx](app/page.tsx#L24-L43) | Cumple |
| Ordenar por precio y por calificación | [app/page.tsx](app/page.tsx#L45-L64) | Cumple |
| Ver el detalle de un producto | [app/producto/[id]/page.tsx](app/producto/%5Bid%5D/page.tsx#L24-L80) | Cumple parcialmente |

No se conserva el enunciado. Los requisitos se dedujeron del código. Los datos vienen de [Fake Store API](https://fakestoreapi.com/), una API pública de prueba.

## Cómo funciona

```mermaid
flowchart LR
    L["Lista<br/>en el navegador"] -- "20 productos" --> API["Fake Store API"]
    L -- "clic en Ver detalle" --> D["Detalle<br/>en el servidor"]
    D -- "un producto" --> API
```

La lista es un componente de cliente porque el selector necesita `useState`. El detalle no responde a clics, así que se arma en el servidor.

![Detalle de un producto](detalle.webp)

## Ejecución

```bash
npm install
npm run dev
```

Se abre en `http://localhost:3000`. Necesita internet.

### Configuración modificada

- Se quitó `app/modal.tsx`: un ejemplo de ventana que no se usaba y pedía `@headlessui/react`, que no está instalado. Con ese archivo, `npm run build` fallaba.
- Se quitaron los iconos y el README de la plantilla de Next.js.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Lista, ordena y muestra el detalle. Falla con un producto que no existe y no avisa cuando la API no responde.
**Comprobado con:** `npm run build` y Chrome: los cuatro órdenes, el detalle, un producto inexistente, la API bloqueada y el modo oscuro.

### Lo que está bien

- Ordena una **copia** (`[...productos]`). `sort` cambia el arreglo original, y con el estado de React eso da errores difíciles de encontrar.
- `useMemo` evita volver a ordenar si no cambió nada.
- `params` se espera con `await`, como pide Next.js 16.

### Errores y cómo corregirlos

> **Un producto que no existe rompe la página.** [app/producto/[id]/page.tsx](app/producto/%5Bid%5D/page.tsx#L16-L31), líneas 16 a 31.
> **Por qué está mal:** la API responde 200 con el contenido vacío. En `/producto/999`, el código intenta leer `rating` de algo que no existe y sale un error 500.
> **Cómo mejorarlo:** revisar antes de mostrar:
>
> ```tsx
> import { notFound } from "next/navigation";
>
> const producto = await obtenerProducto(id);
> if (!producto) notFound();
> ```

> **Si la API falla, nadie se entera.** [app/page.tsx](app/page.tsx#L32-L43), líneas 32 a 43.
> **Por qué está mal:** el error solo se escribe en la consola. La persona ve el título y el selector, sin productos ni explicación. Mientras carga pasa lo mismo.
> **Cómo mejorarlo:** guardar en qué momento está y mostrarlo:
>
> ```tsx
> const [estado, setEstado] = useState<"cargando" | "listo" | "error">("cargando");
>
> if (estado === "cargando") return <p>Cargando productos…</p>;
> if (estado === "error") return <p role="alert">No se pudieron cargar. Intenta de nuevo.</p>;
> ```

> **Botón dentro de un enlace.** [app/page.tsx](app/page.tsx#L123-L127), líneas 123 a 127.
> **Por qué está mal:** HTML no permite un `<button>` dentro de un `<a>`. Con el teclado se pasa dos veces por el mismo lugar.
> **Cómo mejorarlo:** dar el estilo al enlace: `<Link href={...} className="mt-4 block rounded bg-blue-600 py-2 text-center text-white">Ver detalle</Link>`.

> **En modo oscuro no se leen los nombres.** [app/globals.css](app/globals.css#L15-L20), líneas 15 a 20, y [app/page.tsx](app/page.tsx#L99), línea 99.
> **Por qué está mal:** la plantilla pone la letra casi blanca, pero la tarjeta tiene `bg-white` fijo. Queda blanco sobre blanco.
> **Cómo mejorarlo:** agregar `text-gray-900` a la tarjeta, o borrar el bloque de modo oscuro.
>
> ![Tarjetas con el nombre invisible en modo oscuro](modo-oscuro.webp)

> **El detalle no tiene regreso.** [app/producto/[id]/page.tsx](app/producto/%5Bid%5D/page.tsx#L33-L36), líneas 33 a 36.
> **Por qué está mal:** solo se puede volver con el botón del navegador, y al hacerlo se pierde el orden elegido.
> **Cómo mejorarlo:** agregar `<Link href="/">← Volver</Link>` y guardar el orden en la dirección: `/?orden=precio-asc`.

> **Precios sin formato.** [app/page.tsx](app/page.tsx#L112), línea 112.
> **Por qué está mal:** aparece `$22.3` y `$695`.
> **Cómo mejorarlo:** `new Intl.NumberFormat("es-MX", { style: "currency", currency: "USD" }).format(producto.price)`.

> **Página en inglés y sin nombre.** [app/layout.tsx](app/layout.tsx#L15-L27), líneas 15 a 27.
> **Por qué está mal:** la pestaña dice "Create Next App" y `lang="en"` hace que un lector de pantalla pronuncie el español en inglés.
> **Cómo mejorarlo:** poner un título propio y `lang="es"`.

### Mejoras opcionales

- Pasar el tipo `Product`, repetido en las dos páginas, a un solo archivo.
- Pedir los productos en el servidor y dejar en el navegador solo el selector. Llegarían ya escritos en la página.
- Usar `next/image` en lugar de `<img>` para descargar imágenes del tamaño necesario.

## Conceptos para repasar

- [Componentes de servidor y de cliente](../../Guia%20de%20estudio%20-%20Teoria.md#3-componentes-de-servidor-y-de-cliente)
- [Una lista y su detalle](../../Guia%20de%20estudio%20-%20Teoria.md#5-una-lista-y-su-detalle)

[Volver a los trabajos](../README.md)
