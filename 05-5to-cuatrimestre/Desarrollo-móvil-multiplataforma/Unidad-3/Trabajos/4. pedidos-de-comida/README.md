# Pedidos de comida

App de entregas a domicilio con dos perfiles: el cliente ve restaurantes y el repartidor ve sus pedidos.

![Restaurantes del cliente, pedidos del repartidor y detalle de un pedido](imagenes/pedidos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar restaurantes al cliente | Cumple |
| Mostrar los pedidos y su detalle al repartidor | Cumple |
| Elegir un restaurante y pedir | No cumple |

## Cómo funciona

| Rol | Pestañas |
|---|---|
| Cliente | Inicio, mis pedidos y perfil |
| Repartidor | Inicio, con el detalle de cada pedido, y perfil |

El repartidor abre el detalle con `navigate('Detalles pedido', { order })`. Los datos están escritos en cada pantalla.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Cliente | `customer` | `customer123` |
| Repartidor | `delivery` | `delivery123` |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La parte del repartidor funciona; la del cliente solo muestra información.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con cada rol.

### Lo que está bien

- Cada rol tiene su propio navegador.
- Usa los mismos colores en toda la app.

### Errores y cómo corregirlos

> **Los botones del cliente no hacen nada.** [CustomerHomeScreen.js](screens/customer/CustomerHomeScreen.js#L44-L46), líneas 44 a 46.
> **Por qué está mal:** «Ver Detalles» no tiene `onPress` ni existe la pantalla del restaurante.
> **Cómo mejorarlo:** crear la pantalla, agregarla a una pila y navegar con el restaurante, como ya se hace en los pedidos del repartidor.

> **«Editar perfil» cierra la sesión.** [CustomerProfileScreen.js](screens/customer/CustomerProfileScreen.js#L32), línea 32.
> **Por qué está mal:** el botón llama a `logout`. Quedó así al copiar el de cerrar sesión.
> **Cómo mejorarlo:** quitar esa función hasta tener la pantalla de edición.

> **Hay un error en el nombre de una pestaña.** [CustomerNavigator.js](navigation/CustomerNavigator.js#L32), línea 32.
> **Por qué está mal:** dice «Mis edidos».
> **Cómo mejorarlo:** escribir `name="Mis pedidos"`.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Cambiar el icono de `app.json` por uno propio. El actual es el logo de una empresa.
- Cambiar el icono de la pestaña Perfil del repartidor, que es una casa.
- Agregar un `id` a cada dato para usarlo como clave.
- Los márgenes escritos como `"20px"` se ignoran en un teléfono. Se explica en [estilos en React Native](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native).
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)
- Parámetros de una ruta

[Volver a los trabajos](../README.md)
