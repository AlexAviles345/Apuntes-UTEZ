# Barra con Tailwind

Barra de notificaciones con un contador, hecha con clases de Tailwind CSS.

## Objetivo

| Requisito | Estado |
|---|---|
| Instalar Tailwind en un proyecto de Vite | Cumple |
| Barra con título e icono | Cumple parcialmente |
| Contador de notificaciones sobre el icono | Cumple |

## Cómo funciona

En Tailwind no se escribe CSS aparte: cada clase aplica una regla. Por ejemplo, `flex justify-between` separa el título y la campana, y `absolute -top-1 -right-1` coloca el contador en la esquina.

El contador es la cantidad de textos del arreglo y solo aparece si hay alguno. Se configura con el complemento de Vite en [vite.config.js](vite.config.js) y con `@import "tailwindcss"` en [index.css](src/index.css).

![Barra entregada, con un título grande y sin ocupar todo el ancho](imagenes/entregada.webp)

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Tailwind funciona, pero los estilos de la plantilla de Vite cambian el diseño.
**Comprobado con:** ejecución en Chrome y medidas del título y la barra.

### Lo que está bien

- Usa `relative` y `absolute` para colocar el contador.
- Oculta el contador si no hay notificaciones.

### Errores y cómo corregirlos

> **El CSS de la plantilla le gana a Tailwind.** [index.css](src/index.css#L33), líneas 1 a 68.
> **Por qué está mal:** Tailwind 4 pone sus clases en capas, y las reglas que están fuera de una capa tienen prioridad. El `h1` de la plantilla mide 51 px, aunque la clase `text-xl` pide 20. La barra tampoco llena la pantalla: mide 607 px de 760.
> **Cómo mejorarlo:** dejar solo la importación en `index.css` y quitar `App.css`.
>
> ```css
> @import "tailwindcss";
> ```
>
> ![Barra corregida, con el título pequeño y todo el ancho](imagenes/corregida.webp)

> **El título casi no se distingue.** [NotificationBar.jsx](src/NotificationBar.jsx#L14), línea 14.
> **Por qué está mal:** es verde claro sobre azul claro. El contraste es muy bajo.
> **Cómo mejorarlo:** usar, por ejemplo, `bg-blue-700 text-white`.

### Mejoras opcionales

- Mostrar la lista al presionar la campana. Ahora los textos no se ven.
- Corregir «Restom» y «Recordatio».

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Tailwind CSS](../../Guia%20de%20estudio%20-%20Teoria.md)
- Prioridad de las reglas en CSS

[Volver a los trabajos](../README.md)
