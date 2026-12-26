# Publicaciones con detalles

Lista de publicaciones que muestra su contenido al hacer clic.

## Objetivo

| Requisito | Estado |
|---|---|
| Cargar las publicaciones de una API | No cumple en la versión entregada |
| Mostrar los detalles al hacer clic | Cumple con la dirección corregida |
| Ocultarlos con otro clic | Cumple con la dirección corregida |
| Avisar si la API falla | Cumple |

## Cómo funciona

Se guarda el `id` de la publicación abierta en `mostrarId`. El valor 0 significa que ninguna está abierta. Al hacer clic se compara ese `id` y se abre o se cierra.

![Segunda publicación abierta con su contenido](imagenes/publicaciones.webp)

La imagen es de la página con la dirección corregida.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La lógica es correcta, pero la dirección quedó mal y la lista sale vacía.
**Comprobado con:** ejecución en Chrome. La versión entregada recibe un error 404. Con la dirección corregida carga 100 publicaciones.

### Lo que está bien

- Guarda un solo `id`, así nunca hay dos publicaciones abiertas.
- Tiene `.catch` y avisa del error.

### Errores y cómo corregirlos

> **La dirección de la API está incompleta.** [App.jsx](src/App.jsx#L11), línea 11.
> **Por qué está mal:** dice `/pos` y debe ser `/posts`. Es la dirección que se usó para probar el mensaje de error y no se regresó.
> **Cómo mejorarlo:** ```jsx
> .get("https://jsonplaceholder.typicode.com/posts")
> ```

> **No se puede usar con el teclado.** [App.jsx](src/App.jsx#L41), línea 41.
> **Por qué está mal:** un `<li>` con `onClick` no recibe el foco. Quien navega con teclado no puede abrir los detalles.
> **Cómo mejorarlo:** poner un botón dentro del `<li>`.
>
> ```jsx
> <li>
>   <button onClick={() => mostrarDetalles(item)} aria-expanded={mostrarId === item.id}>
>     {item.title}
>   </button>
> </li>
> ```

> **Usa la posición como `key`.** [App.jsx](src/App.jsx#L40), línea 40.
> **Por qué está mal:** si la lista cambia de orden, React puede mezclar los elementos. Además, hay un `<div>` directamente dentro de `<ul>`.
> **Cómo mejorarlo:** usar `key={item.id}` en el `<li>` y poner los detalles dentro de él.

### Mejoras opcionales

- Usar `null` en vez de 0 para indicar que ninguna está abierta.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Códigos de respuesta y manejo de errores](../../Guia%20de%20estudio%20-%20Teoria.md)
- Listas y `key` en React
- Accesibilidad con teclado

[Volver a los trabajos](../README.md)
