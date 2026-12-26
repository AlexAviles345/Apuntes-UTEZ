# Escape room

Juego corto de preguntas. Si la respuesta es correcta, se abre la pantalla de victoria.

![Pregunta con tres opciones y el botón para enviar](imagenes/pregunta.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Navegar entre cuatro pantallas | Cumple |
| Revisar la respuesta | Cumple |
| Mostrar una pantalla de victoria | Cumple |

## Cómo funciona

[App.js](App.js) define una pila con las pantallas Home, Profile, Quiz y Victory. [QuizScreen.js](screens/QuizScreen.js) guarda la opción elegida y la compara al enviarla.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con una respuesta incorrecta y con la correcta.

### Lo que está bien

- Cada pantalla está en su propio archivo.
- Solo se llega a la victoria con la respuesta correcta.

### Mejoras opcionales

- Mostrar qué opción está seleccionada. Hoy todos los botones se ven iguales.
- Usar `navigation.replace("Victory")` para no regresar a la pregunta con la flecha.
- Guardar las preguntas en un arreglo para agregar más.
- Decir «biblioteca» en la pregunta: React es una biblioteca y Angular, un framework.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Eventos táctiles](../../Guia%20de%20estudio%20-%20Teoria.md#2-eventos-táctiles)
- [Navegación](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-navegación)

[Volver a los trabajos](../README.md)
