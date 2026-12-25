# Cafetería con MVC

Aplicación de una cafetería organizada por capas. Muestra el catálogo, el detalle de cada producto y un contador del carrito. El carrito quedó sin terminar.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Mostrar los productos | [ProductAdapter.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/adapter/ProductAdapter.kt#L35-L62), líneas 35 a 62 | Cumple parcialmente: las fotos no cargan |
| Ver el detalle de un producto | [ProductDetailActivity.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/view/ProductDetailActivity.kt#L16-L37), líneas 16 a 37 | Cumple parcialmente: la foto no carga |
| Agregar al carrito y contar | [MainActivity.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/view/MainActivity.kt#L43-L63), líneas 43 a 63 | Cumple parcialmente: agrega sin preguntar |
| Ver y cambiar el carrito | [CartActivity.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/view/CartActivity.kt#L10-L21), líneas 10 a 21 | No cumple: la pantalla está vacía |
| Separar en modelo, vista y controlador | Carpetas `model`, `view` y `controller` | Cumple parcialmente: los controladores no se usan |

## Cómo funciona

```mermaid
flowchart LR
    V[MainActivity] --> A[ProductAdapter]
    A -->|toque| C[Suma al contador]
    A -->|toque| D[ProductDetailActivity]
    V -.->|sin conectar| K[CartActivity]
    V -.->|sin conectar| P[ProductController]
    V -.->|sin conectar| O[OrderController]
```

| Carpeta | Contenido |
|---|---|
| `model` | `Product`, `CartItem` y `Order`: solo guardan datos |
| `view` | Las tres pantallas |
| `controller` | Obtener productos y crear un pedido |
| `adapter` | Llena la lista de productos y la del carrito |

Si el producto ya está en el carrito, aumenta su cantidad en lugar de repetirlo.

## Ejecución

1. Crea un proyecto en la [consola de Firebase](https://console.firebase.google.com/) con el paquete `utez.edu.mx.coffeecloud` y copia `google-services.json` en `proyecto/app/`. El archivo [google-services.example.json](proyecto/app/google-services.example.json) muestra su forma.
2. Abre la carpeta `proyecto` en Android Studio y presiona **Run** en un dispositivo con Android 7.0 o superior.

La aplicación todavía no usa Firebase. Para probarla sin crear el proyecto, quita la línea `id("com.google.gms.google-services")` de [app/build.gradle.kts](proyecto/app/build.gradle.kts#L4).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Es un proyecto incompleto.

**Comprobado con:** lectura del código, de los diseños y del manifiesto combinado que generó Android Studio al compilarlo en su momento. No se volvió a compilar ni a ejecutar.

### Lo que está bien

- La separación en carpetas es clara y fácil de seguir.
- Los modelos son `data class`, sin lógica de pantalla.
- `CartAdapter` ya está preparado para cambiar cantidades y no baja de 1.
- El contador suma cantidades, no solo productos distintos.

### Errores y cómo corregirlos

> **Las fotos no cargan.** [AndroidManifest.xml](proyecto/app/src/main/AndroidManifest.xml#L2-L5), líneas 2 a 5.
>
> **Por qué está mal:** las imágenes están en internet y falta el permiso para conectarse. Ninguna biblioteca del proyecto lo agrega. En la lista queda la imagen provisional, y en el detalle, un espacio en blanco.
>
> **Cómo mejorarlo:** agregar antes de `<application>`:
>
> ```xml
> <uses-permission android:name="android.permission.INTERNET" />
> ```
>
> También conviene guardar las fotos en el proyecto: si esas páginas las borran, la aplicación se queda sin imágenes.

> **El carrito no existe todavía.** [activity_cart.xml](proyecto/app/src/main/res/layout/activity_cart.xml#L2-L10), líneas 2 a 10.
>
> **Por qué está mal:** la pantalla está vacía y el botón del carrito no tiene acción. `CartAdapter` y el diseño `item_cart` están hechos, pero nadie los usa.
>
> **Cómo mejorarlo:** en este orden:
>
> 1. Guardar el carrito en un lugar compartido, como un `object Carrito` o un `ViewModel` con repositorio.
> 2. Poner un `RecyclerView` y el total en `activity_cart.xml`.
> 3. Asignar `CartAdapter` en `CartActivity`.
> 4. Abrir la pantalla desde el botón:
>
> ```kotlin
> findViewById<FloatingActionButton>(R.id.fab_cart).setOnClickListener {
>     startActivity(Intent(this, CartActivity::class.java))
> }
> ```

> **Ver un producto lo agrega al carrito.** [ProductAdapter.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/adapter/ProductAdapter.kt#L47-L61), líneas 47 a 61.
>
> **Por qué está mal:** el mismo toque hace las dos cosas. Quien solo quiere leer la descripción termina con el producto en el carrito.
>
> **Cómo mejorarlo:** dejar que el toque abra el detalle y poner ahí un botón **Agregar al carrito**.

> **La vista no usa los controladores.** [MainActivity.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/view/MainActivity.kt#L25-L33), líneas 25 a 33.
>
> **Por qué está mal:** la lista de productos está escrita en la pantalla, y `ProductController` tiene otra distinta. Con MVC, la vista pide los datos al controlador. Así, cambiar de una lista fija a Firebase no toca la pantalla.
>
> **Cómo mejorarlo:** mover los tres productos a `ProductController` y usar `val productList = ProductController().getProducts()`.

> **Todos los pedidos tendrían el mismo número.** [OrderController.kt](proyecto/app/src/main/java/utez/edu/mx/coffeecloud/controller/OrderController.kt#L7-L10), líneas 7 a 10.
>
> **Por qué está mal:** el identificador siempre es `order123`. Además recibe productos sin cantidad, así que dos cafés se cobrarían como uno.
>
> **Cómo mejorarlo:** recibir el carrito y generar el identificador:
>
> ```kotlin
> fun createOrder(items: List<CartItem>, userId: String): Order {
>     val total = items.sumOf { it.product.price * it.quantity }
>     return Order(UUID.randomUUID().toString(), items, total, userId, "Pending")
> }
> ```
>
> `Order` tendría que guardar `items: List<CartItem>`.

> **El título no aparece en la barra.** [activity_main.xml](proyecto/app/src/main/res/layout/activity_main.xml#L16-L24), líneas 16 a 24.
>
> **Por qué está mal:** usa `android:title` y `android:titleTextColor`. `MaterialToolbar` lee los que empiezan con `app:`.
>
> **Cómo mejorarlo:** `app:title="CoffeeCloud"` y `app:titleTextColor="@color/white"`.

> **El modo oscuro cambia la aplicación.** [themes.xml](proyecto/app/src/main/res/values-night/themes.xml#L3-L10), líneas 3 a 10.
>
> **Por qué está mal:** el tema de noche conserva la plantilla original: agrega una segunda barra arriba y cambia el café por morado.
>
> **Cómo mejorarlo:** usar el mismo tema base que de día, `NoActionBar`, con tonos cafés para la noche.

### Mejoras opcionales

- Mostrar el precio con dos decimales: ahora sale `$30.0`.
- Conservar el carrito al girar el teléfono, porque ahora vuelve a cero.
- Quitar la dependencia de Material repetida y la línea `annotationProcessor` de [app/build.gradle.kts](proyecto/app/build.gradle.kts#L52-L54), que solo sirve para código Java.
- Dar acción a **Buscar** y **Configuración**, que están en la barra pero no hacen nada.

### Configuración modificada

- `google-services.json` no se incluye. En su lugar está `google-services.example.json`.
- La imagen provisional se convirtió de PNG a WebP.

## Conceptos para repasar

- [Imágenes desde internet](../../Guia%20de%20estudio%20-%20Teoria.md#15-imágenes-desde-internet)
- [Organizar el código](../../Guia%20de%20estudio%20-%20Teoria.md#16-organizar-el-código)

[Volver a los trabajos](../README.md)
