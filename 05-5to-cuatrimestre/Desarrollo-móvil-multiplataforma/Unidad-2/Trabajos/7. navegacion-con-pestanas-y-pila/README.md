# Navegación con pestañas y pila

Combina dos formas de moverse en una app: pestañas en la parte inferior y pantallas que se abren una sobre otra.

![Pantalla de inicio y pantalla de detalles con los datos recibidos](imagenes/navegacion.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Tener pestañas con iconos | Cumple |
| Abrir una pantalla de detalles y regresar | Cumple |
| Enviar datos de una pantalla a otra | Cumple |

## Cómo funciona

```mermaid
flowchart TD
    T[Pestañas] --> H[HomeTab]
    T --> P[Profile]
    H --> S[Pila]
    S --> S1[Home]
    S1 -->|user| S2[Details]
```

[BottomTabNavigator.js](navigation/BottomTabNavigator.js) define las pestañas. La primera contiene la pila de [StackNavigator.js](navigation/StackNavigator.js), así que la barra inferior sigue visible en los detalles.

Los datos se envían con `navigate('Details', { user })` y se reciben en `route.params`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web: abrir detalles, regresar y cambiar de pestaña.

### Lo que está bien

- Separa la navegación de las pantallas.
- Oculta el encabezado de la pestaña para que no aparezca dos veces.
- Pasa el objeto como parámetro y no lo guarda en una variable global.

### Mejoras opcionales

- Traducir los textos y nombres de las pantallas.
- Enviar solo el identificador cuando los datos vengan de una API. Así la pantalla de detalles carga la versión más reciente.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Navegación](../../Guia%20de%20estudio%20-%20Teoria.md#11-navegación)
- Parámetros de una ruta
- Navegadores anidados

[Volver a los trabajos](../README.md)
