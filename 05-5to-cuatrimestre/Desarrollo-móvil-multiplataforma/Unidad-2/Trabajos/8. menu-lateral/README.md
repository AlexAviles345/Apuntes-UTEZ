# Menú lateral

App con un menú que se desliza desde la izquierda y da acceso a tres pantallas.

![Menú lateral abierto con tres opciones](imagenes/menu.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar un menú lateral con tres pantallas | Cumple |
| Poner un icono a cada opción | Cumple |
| Personalizar los colores | Cumple |

## Cómo funciona

Todo está en [DrawerNavigator.js](navigation/DrawerNavigator.js). `screenOptions` da el estilo general del menú y del encabezado. `options` define el icono de cada pantalla.

El menú usa las librerías de gestos y animaciones. Por eso [babel.config.js](babel.config.js) incluye el complemento de `react-native-reanimated`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web: abrir el menú y visitar las tres pantallas.

### Lo que está bien

- Define los estilos comunes una sola vez.
- Los iconos toman el color y el tamaño que les da el menú, así cambian solos al seleccionarse.

### Mejoras opcionales

- Quitar el paquete `install` de `package.json`. No se usa; suele agregarse al escribir por error `npm install install`.
- Traducir el nombre de las opciones con `options={{ title: "Inicio" }}`.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Navegación](../../Guia%20de%20estudio%20-%20Teoria.md#11-navegación)
- `screenOptions` y `options`

[Volver a los trabajos](../README.md)
