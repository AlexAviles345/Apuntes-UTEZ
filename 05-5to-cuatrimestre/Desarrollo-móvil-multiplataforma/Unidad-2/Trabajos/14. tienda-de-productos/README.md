# Tienda de productos

App con pestañas que lista botanas y abre el detalle de cada una.

![Lista de productos con tres botanas](imagenes/productos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar una lista de productos | Cumple parcialmente |
| Abrir el detalle de un producto | No cumple |
| Tener las pestañas Configuración y Carrito | Cumple parcialmente |

## Cómo funciona

[BottomTabNavigator.js](navigation/BottomTabNavigator.js) define tres pestañas. La primera contiene una pila con la lista y el detalle.

[HomeScreen.js](screens/HomeScreen.js) guarda los productos en un arreglo y envía el elegido con `navigate('ProductDetails', { product })`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La lista aparece en el navegador, pero al tocar un producto la app falla.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web. La versión corregida se probó igual y muestra el detalle con su imagen.

### Lo que está bien

- Usa `FlatList` con una clave por producto.
- Envía el producto completo a la pantalla de detalle.
- Reutiliza el diseño del trabajo [primeras pantallas](../6.%20primeras-pantallas/README.md).

### Errores y cómo corregirlos

> **Abrir un producto detiene la app.** [DetailsProductScreen.js](screens/DetailsProductScreen.js#L18), línea 18.
> **Por qué está mal:** usa `images`, una variable que no existe. Aparece «images is not defined» y la pantalla queda en blanco.
> **Cómo mejorarlo:** guardar la imagen con `require` en cada producto. No basta con escribir la ruta como texto, porque la app incluye las imágenes al compilarse.
>
> ```js
> { id: 1, nombre: "Sabritas", imagen: require("../assets/sabritas.webp") }
> ```
>
> En el detalle:
>
> ```jsx
> <Image source={product.imagen} style={{ width: 200, height: 200 }} />
> ```

> **La lista falla en un teléfono.** [HomeScreen.js](screens/HomeScreen.js#L34), línea 34.
> **Por qué está mal:** el nombre está suelto dentro de un `View`. El navegador lo acepta; React Native responde «Text strings must be rendered within a <Text> component».
> **Cómo mejorarlo:** escribir `<Text>{product.nombre}</Text>`.

> **Los tamaños en `px` se ignoran en un teléfono.** [DetailsProductScreen.js](screens/DetailsProductScreen.js#L62-L65), líneas 62 a 65.
> **Por qué está mal:** en React Native los tamaños son números. Un texto como `'20px'` solo funciona en el navegador; en un teléfono se ignora y el elemento queda sin ese espacio.
> **Cómo mejorarlo:** usar números, por ejemplo `padding: 20`.

> **El carrito y la configuración están vacíos.** [CarritoScreen.js](screens/CarritoScreen.js#L15), línea 15.
> **Por qué está mal:** solo muestran un título. «Agregar al carrito» abre un aviso, pero no guarda nada.
> **Cómo mejorarlo:** guardar los productos en un contexto, como en la [tienda en línea](../../../Unidad-3/Trabajos/9.%20tienda-en-linea/README.md) de la Unidad 3.

### Mejoras opcionales

- Corregir la descripción de Fritos, que empieza con «iene» en lugar de «Tiene».
- Quitar los estilos y las importaciones que no se usan.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.

## Conceptos para repasar

- [Componentes básicos](../../Guia%20de%20estudio%20-%20Teoria.md#7-componentes-básicos)
- `require` para imágenes locales
- Parámetros de una ruta

[Volver a los trabajos](../README.md)
