# Códigos QR

App que crea un código QR a partir de un texto y lee códigos con la cámara.

![Código QR creado a partir de una dirección](imagenes/qr.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Crear un código QR | Cumple |
| Leer un código con la cámara | Cumple |
| Leer varios códigos seguidos | No cumple |

## Cómo funciona

| Pantalla | Archivo | Librería |
|---|---|---|
| Generador | [QRGenerator.js](QRGenerator.js) | `react-native-qrcode-svg` |
| Lector | [Scanner.js](Scanner.js) | `expo-camera` |

El generador vuelve a dibujar el código con cada letra. El lector pide permiso para usar la cámara y, al encontrar un código, la apaga y muestra el resultado. También lee códigos de barras.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Crea códigos y lee uno, pero no permite leer el siguiente.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web. El lector se probó con una cámara simulada que entrega el contenido de un código. La versión corregida se probó igual.

### Lo que está bien

- Pide permiso y ofrece un botón para darlo.
- Evita que el mismo código se lea muchas veces seguidas.
- Permite cambiar entre la cámara trasera y la frontal.

### Errores y cómo corregirlos

> **Solo lee un código.** [Scanner.js](Scanner.js#L33), línea 33.
> **Por qué está mal:** al cerrar el aviso la cámara vuelve a encenderse, pero `scanned` sigue en `true` y ya no responde.
> **Cómo mejorarlo:** reiniciar los dos estados:
>
> ```js
> onPress: () => {
>   setScanned(false);
>   setIsCameraActive(true);
> }
> ```
>
> Probado: lee un segundo código.

### Mejoras opcionales

- Traducir los textos del permiso y del botón de la cámara.
- Quitar `react-navigation`, una versión antigua que no se usa.
- Preguntar antes de abrir un enlace leído. Un QR puede llevar a una página falsa.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Códigos QR](../../Guia%20de%20estudio%20-%20Teoria.md#10-códigos-qr)
- Permisos del teléfono

[Volver a los trabajos](../README.md)
