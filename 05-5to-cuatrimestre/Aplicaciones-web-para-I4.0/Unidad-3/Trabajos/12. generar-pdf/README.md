# Generar un PDF

Botón que descarga un PDF con una tabla de publicaciones.

## Objetivo

| Requisito | Estado |
|---|---|
| Pedir los datos a una API | Cumple |
| Crear un PDF con título y tabla | Cumple parcialmente |
| Descargarlo | Cumple |

## Cómo funciona

El PDF se arma en el navegador, sin servidor:

1. axios descarga las publicaciones.
2. [jsPDF](https://github.com/parallax/jsPDF) crea el documento y escribe el título.
3. [jspdf-autotable](https://github.com/simonbengtsson/jsPDF-AutoTable) dibuja la tabla a partir de encabezados y filas.
4. `doc.save` lo descarga como `post.pdf`.

Las posiciones se miden en milímetros desde la esquina superior izquierda.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El archivo se genera, pero solo incluye una de las 100 publicaciones.
**Comprobado con:** descarga del PDF en Chrome y revisión de su contenido.

### Lo que está bien

- Usa `async` y `await` con claridad.
- Separa encabezados y filas antes de dibujar la tabla.

### Errores y cómo corregirlos

> **La tabla tiene una sola fila.** [App.jsx](src/App.jsx#L19), líneas 19 a 22.
> **Por qué está mal:** hay un comentario que dice «Ciclo», pero solo se agrega `post[0]`.
> **Cómo mejorarlo:** convertir cada publicación en una fila con `map`.
>
> ```jsx
> const rows = response.data.map((item) => [item.id, item.title])
> ```
>
> Con el cambio, el PDF tiene las 100 y ocupa 3 páginas. La biblioteca hace los saltos y repite el encabezado.

> **El título toca la tabla.** [App.jsx](src/App.jsx#L26), línea 26.
> **Por qué está mal:** el texto está en 18 mm y la tabla empieza en 20.
> **Cómo mejorarlo:** usar `startY: 25`.

### Mejoras opcionales

- Avisar si la API falla: ahora el botón no hace nada.
- Desactivar el botón mientras se genera.
- Quitar `useState`, que no se usa.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Generar documentos en el navegador](../../Guia%20de%20estudio%20-%20Teoria.md)
- Arreglos con `map`

[Volver a los trabajos](../README.md)
