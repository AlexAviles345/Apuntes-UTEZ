# Usuario aleatorio

Muestra una persona ficticia y permite cargar otra.

## Objetivo

| Requisito | Estado |
|---|---|
| Pedir un usuario al abrir la página | Cumple |
| Mostrar nombre, correo y foto | Cumple |
| Indicar que está cargando | Cumple parcialmente |
| Botón para pedir otro | Cumple |

## Cómo funciona

Usa [Random User](https://randomuser.me/), una API que inventa personas. El estado `cargando` se enciende antes de pedir los datos y se apaga al recibirlos.

```mermaid
flowchart LR
    A["Abrir página<br>o presionar botón"] --> B["cargando = true"]
    B --> C{"¿Respondió?"}
    C -->|Sí| D["Mostrar usuario<br>cargando = false"]
    C -->|No| E["Mostrar aviso"]
```

En `user?.name?.first`, el signo `?.` evita un error mientras `user` todavía es `null`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Si la API falla, se queda en «Cargando…».
**Comprobado con:** ejecución en Chrome, con la API disponible y bloqueada.

### Lo que está bien

- Reutiliza la misma función al abrir la página y en el botón.
- Avisa cuando ocurre un error.

### Errores y cómo corregirlos

> **«Cargando…» no desaparece si hay un error.** [App.jsx](src/App.jsx#L17), líneas 17 a 19.
> **Por qué está mal:** `setCargando(false)` solo está en el camino de éxito.
> **Cómo mejorarlo:** usar `finally`, que se ejecuta siempre. Además, la función ya es `async`, así que conviene usar `await`.
>
> ```jsx
> async function cargarUsuario() {
>   setCargando(true)
>   try {
>     const response = await axios.get('https://randomuser.me/api/')
>     setUsuario(response.data.results[0])
>   } catch {
>     alert('Error al cargar usuario')
>   } finally {
>     setCargando(false)
>   }
> }
> ```
>
> Probado con la API bloqueada: muestra el aviso y quita el mensaje.

### Mejoras opcionales

- Desactivar el botón mientras carga, para no enviar varias peticiones.
- Describir la foto en `alt` con el nombre de la persona, no con «Imagen».

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [`async`, `await`, `try` y `finally`](../../Guia%20de%20estudio%20-%20Teoria.md)
- Encadenamiento opcional `?.`
- Estados de una petición: cargando, éxito y error

[Volver a los trabajos](../README.md)
