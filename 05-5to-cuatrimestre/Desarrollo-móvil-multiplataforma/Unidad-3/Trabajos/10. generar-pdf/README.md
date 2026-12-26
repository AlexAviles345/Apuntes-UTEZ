# Generar PDF

Dos formas de crear un PDF: una página web con React y una app con Expo.

![Página que descarga el PDF y muestra una vista previa](imagenes/pdf.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Crear un PDF desde una página web | Cumple |
| Crear y compartir un PDF desde un teléfono | Cumple |

## Cómo funciona

| Versión | Librería | Cómo se define el contenido |
|---|---|---|
| `web` | `@react-pdf/renderer` | Con componentes propios: `Document`, `Page` y `Text` |
| `movil` | `expo-print` y `expo-sharing` | Con HTML dentro de un texto |

En la web, [App.jsx](web/src/App.jsx) muestra el documento de [PdfDocument.jsx](web/src/PdfDocument.jsx) y un enlace para descargarlo. En el teléfono, [App.js](movil/App.js) crea el archivo y abre el menú para compartirlo.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Versión web:

```bash
cd web
npm install
npm run dev
```

Abre `http://localhost:5173`. Versión móvil:

```bash
cd movil
npm uninstall react-native-pdf react-native-html-to-pdf
npm install
npx expo start
```

En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** la versión web se ejecutó en Chrome y el PDF descargado se abrió y se leyó. La versión móvil se compiló para Android, pero no se probó en un teléfono.

### Lo que está bien

- Cada versión usa la herramienta adecuada para su plataforma.
- El botón de descarga del teléfono se activa solo cuando el PDF ya existe.
- Atiende los errores al crear el archivo.

### Errores y cómo corregirlos

> **La versión móvil ya no se instala directamente.** [package.json](movil/package.json#L18-L19), líneas 18 a 19.
> **Por qué está mal:** incluye dos librerías que no se usan. Una de ellas pide hoy una versión de React Native más nueva y `npm install` termina con el error `ERESOLVE`.
> **Cómo mejorarlo:** quitarlas con `npm uninstall`, como en los pasos de arriba. Probado: las demás dependencias se instalan sin conflictos.

### Mejoras opcionales

- No usar la versión móvil en el navegador. Ahí `printToFileAsync` abre la impresión de la página actual y no usa el HTML.
- Cambiar «Descargar PDF» por «Compartir PDF», que es lo que hace.
- Crear el contenido con datos reales, por ejemplo una lista de compras.
- Quitar `file-saver` de la versión web, que no se usa.

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Generar un PDF](../../Guia%20de%20estudio%20-%20Teoria.md#11-generar-un-pdf)

[Volver a los trabajos](../README.md)
