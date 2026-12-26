# Pantalla de carga

Configuración del icono de una app y de la pantalla que aparece mientras abre.

## Objetivo

| Requisito | Estado |
|---|---|
| Cambiar el icono | Cumple |
| Cambiar la imagen y el color de la pantalla de carga | Cumple |

## Cómo funciona

No lleva código propio: todo está en [app.json](app.json#L10-L13), líneas 10 a 13.

| Clave | Para qué sirve |
|---|---|
| `icon` | Imagen del icono |
| `splash.image` | Imagen de la pantalla de carga |
| `splash.resizeMode` | `contain` muestra la imagen completa, sin recortarla |
| `splash.backgroundColor` | Color de fondo |

La imagen es esta:

<img src="assets/gato.png" alt="Gato usado en el icono y en la pantalla de carga" width="180">

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior y un teléfono o emulador, porque el proyecto no incluye la versión web:

```bash
npm install
npx expo start
```

En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md). Si la imagen no cambia, ejecuta `npx expo start -c` para borrar la caché.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** lectura de la configuración y compilación para Android. No se abrió en un teléfono.

### Lo que está bien

- La imagen es PNG, el formato que pide Expo para el icono y la pantalla de carga.
- El color de fondo combina con la imagen.

### Mejoras opcionales

- Cambiar `name` y `slug`, que quedaron de otro proyecto.
- Reemplazar el texto de ejemplo de `App.js`.
- Usar un icono cuadrado de 1024 × 1024 píxeles.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Pantalla de carga e icono](../../Guia%20de%20estudio%20-%20Teoria.md#13-pantalla-de-carga-e-icono)

[Volver a los trabajos](../README.md)
