# Tabla y PDF

Tabla que se puede ordenar y descargar como PDF.

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar los datos en una tabla | Cumple |
| Ordenar por columna | Cumple |
| Descargar todo en PDF | Cumple |

## Cómo funciona

Amplía el [trabajo anterior](../12.%20generar-pdf/README.md). La tabla usa [react-data-table-component](https://react-data-table-component.netlify.app/): cada columna define su nombre, de dónde toma el dato y si se puede ordenar.

![Tabla con las primeras publicaciones y el botón para generar el PDF](imagenes/tabla.webp)

El PDF incluye las 100 publicaciones, con número, usuario, título y contenido. Ocupa 10 páginas.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple. Muestra, ordena y exporta los datos.
**Comprobado con:** ejecución en Chrome y revisión del PDF descargado.

### Lo que está bien

- Incluye todas las filas en el PDF, con `map`.
- Carga la tabla al abrir la página, con `useEffect`.

### Mejoras opcionales

- Descarga las publicaciones otra vez al crear el PDF ([App.jsx](src/App.jsx#L14), línea 14). Puede usar las que ya están en `posts`.
- Mostrar las 100 filas hace una página de más de 5000 px. Con `pagination` en `DataTable` se ven 10 a la vez.
- Los títulos se cortan. `wrap: true` en la columna permite usar varias líneas.
- El título del PDF toca la tabla. Se corrige con `startY: 25`.
- Avisar si la API falla.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Tablas de datos](../../Guia%20de%20estudio%20-%20Teoria.md)
- Reutilizar el estado en lugar de repetir una petición

[Volver a los trabajos](../README.md)
