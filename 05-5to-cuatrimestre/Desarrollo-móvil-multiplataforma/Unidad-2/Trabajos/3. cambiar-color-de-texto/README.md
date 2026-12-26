# Cambiar el color de un texto

Un título y dos botones que cambian su color. Muestra cómo el estado decide lo que se ve.

![Título en azul con los botones rojo y azul](imagenes/color.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Cambiar el texto a rojo y a azul | Cumple |
| Desactivar el botón del color actual | Cumple |

## Cómo funciona

[cambiarColor.jsx](src/components/cambiarColor.jsx) guarda el color en el estado y lo pasa al estilo del título: `style={{ color }}`. Al cambiar el estado, React vuelve a dibujar el componente.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación y ejecución en Chrome. Se revisó el color del título y el estado de los botones después de cada clic.

### Lo que está bien

- El color depende solo del estado, sin modificar el documento a mano.
- Los botones muestran cuál opción está disponible.

### Mejoras opcionales

- Quitar el estado `red`. Se puede saber con `color === "red"` y así no hay dos datos que mantener iguales.
- Permitir empezar con azul. Al inicio ese botón está desactivado.
- Nombrar el archivo `CambiarColor.jsx`, igual que el componente.
- Quitar lo que no se usa: `useRef`, `count` y los logos importados.

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.

## Conceptos para repasar

- Estado y estilos en línea
- Atributo `disabled`
- [React en la web](../../Guia%20de%20estudio%20-%20Teoria.md#1-react-en-la-web)

[Volver a los trabajos](../README.md)
