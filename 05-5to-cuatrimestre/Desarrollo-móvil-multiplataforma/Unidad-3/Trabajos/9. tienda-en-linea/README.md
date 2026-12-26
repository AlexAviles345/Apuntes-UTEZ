# Tienda en línea

Tienda con catálogo, carrito y pedidos. El cliente compra y el repartidor ve los pedidos. Los productos vienen de [Fake Store API](https://fakestoreapi.com/).

![Catálogo, detalle de un producto y carrito](imagenes/tienda.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar los productos desde una API | Cumple |
| Agregar y quitar productos del carrito | Cumple parcialmente |
| Convertir el carrito en un pedido | Cumple |
| Mostrar los pedidos al repartidor | Cumple |
| Cambiar el estado de un pedido | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    P[Productos] --> D[Detalle]
    D -->|Agregar| C[Carrito]
    C -->|Comprar| O[Pedidos]
    O --> R[Repartidor]
```

[ComprasContext.js](context/ComprasContext.js) guarda el carrito y las compras. Como envuelve toda la app, los pedidos siguen ahí al cambiar de cuenta. Se pierden al cerrar la app.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
cp .env.example .env
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Cliente | `user` | `user123` |
| Repartidor | `admin` | `admin123` |

Son cuentas de práctica, escritas en el código. En el navegador, los botones del carrito no responden. Se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Se puede comprar y ver el pedido, con varios detalles por corregir.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con la API real. Para probar el carrito se simularon los avisos del teléfono, que no existen en el navegador. La versión corregida se probó igual.

### Lo que está bien

- El carrito y los pedidos están en un contexto y todas las pantallas los comparten.
- No permite agregar dos veces el mismo producto.
- Pide confirmación antes de comprar o quitar.

### Errores y cómo corregirlos

> **Descarga todos los comentarios.** [ClienteDetallesProductoScreen.js](screens/cliente/ClienteDetallesProductoScreen.js#L23), línea 23.
> **Por qué está mal:** cada producto muestra los mismos 500 comentarios, sin relación con él.
> **Cómo mejorarlo:** pedir solo los suyos:
>
> ```js
> const resp = await axios.get('https://jsonplaceholder.typicode.com/comments', {
>   params: { postId: producto.id },
> });
> ```
>
> Probado: llegan 5.

> **«Eliminar de carrito» no hace nada en el detalle.** [ClienteDetallesProductoScreen.js](screens/cliente/ClienteDetallesProductoScreen.js#L93-L97), líneas 93 a 97.
> **Por qué está mal:** le falta `onPress`. En la pantalla del carrito sí funciona.
> **Cómo mejorarlo:** agregar `onPress={() => setCarrito((carrito) => carrito.filter((p) => p.id !== producto.id))}`.

> **Se puede comprar un carrito vacío.** [ClienteCarritoScreen.js](screens/cliente/ClienteCarritoScreen.js#L16-L33), líneas 16 a 33.
> **Por qué está mal:** crea un pedido sin productos. Tampoco muestra cuánto se va a pagar.
> **Cómo mejorarlo:** revisar antes de comprar y sumar el total:
>
> ```js
> const total = carrito.reduce((suma, producto) => suma + producto.price, 0);
>
> if (carrito.length === 0) {
>   Alert.alert("Carrito", "Agrega al menos un producto");
>   return;
> }
> ```

> **El estado del pedido no se guarda.** [RepartidorDetallesPedidoScreen.js](screens/repartidor/RepartidorDetallesPedidoScreen.js#L37-L41), líneas 37 a 41.
> **Por qué está mal:** la opción elegida solo existe en esa pantalla. Al salir vuelve a «En camino».
> **Cómo mejorarlo:** guardar cada pedido como `{ id, productos, estado }` y cambiar el estado en el contexto.

> **Usa una función que no existe.** [LoginScreen.js](screens/LoginScreen.js#L28), línea 28 y [ClienteDetallesProductoScreen.js](screens/cliente/ClienteDetallesProductoScreen.js#L28), línea 28.
> **Por qué está mal:** `setLoading` no está definido en esas pantallas y marca un error en cada una.
> **Cómo mejorarlo:** crear el estado `loading` o borrar el bloque `finally`.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Usar avisos que también funcionen en el navegador.
- Quitar el ancho de 350 puntos de las tarjetas, que se cortan en pantallas angostas.
- Guardar el carrito con AsyncStorage.
- Quitar el paquete `install`, que no se usa.
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- El archivo `.env` se cambió por [.env.example](.env.example).
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Consumir una API con Axios](../../Guia%20de%20estudio%20-%20Teoria.md#6-consumir-una-api-con-axios)
- [Compartir datos con un contexto](../../Guia%20de%20estudio%20-%20Teoria.md#3-compartir-datos-con-un-contexto)
- `reduce`, `filter` y `find`

[Volver a los trabajos](../README.md)
