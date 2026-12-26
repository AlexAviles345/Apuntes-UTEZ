# Formulario con JSONPlaceholder

Formulario que pide una contraseña y muestra los datos de un usuario de prueba.

## Objetivo

| Requisito | Estado |
|---|---|
| Leer la contraseña con `useRef` | Cumple |
| Validarla al enviar | Cumple |
| Pedir los datos a una API | Cumple |
| Cambiar el formulario por los datos | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    A["Formulario"] --> B{"¿Contraseña<br>correcta?"}
    B -->|No| C["Aviso"]
    B -->|Sí| D["Pedir usuarios"]
    D --> E["Mostrar el primero"]
```

La contraseña de prueba es `contraseña`. `e.preventDefault()` evita que el formulario recargue la página. Según `logeado`, el operador ternario muestra el formulario o los datos.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Muestra los datos, pero cambia de pantalla antes de tenerlos.
**Comprobado con:** ejecución en Chrome, con la API disponible y bloqueada.

### Lo que está bien

- Evita la recarga con `preventDefault`.
- Usa `useRef` para leer el campo sin volver a dibujar en cada letra.
- El campo es de tipo `password`.

### Errores y cómo corregirlos

> **Cambia de pantalla antes de recibir los datos.** [App.jsx](src/App.jsx#L26), línea 26.
> **Por qué está mal:** `setLogeado(true)` está fuera de `.then`, así que se ejecuta de inmediato. Primero aparecen los campos vacíos. Si la API falla, se quedan vacíos y no hay aviso.
> **Cómo mejorarlo:** cambiar de pantalla dentro de `.then` y agregar `.catch`.
>
> ```jsx
> axios
>   .get("https://jsonplaceholder.typicode.com/users")
>   .then((response) => {
>     setDatos(response.data[0])
>     setLogeado(true)
>   })
>   .catch(() => alert("No se pudieron cargar los datos"))
> ```
>
> Probado: con la API bloqueada conserva el formulario y avisa.

> **La contraseña está en el código.** [App.jsx](src/App.jsx#L10), línea 10.
> **Por qué está mal:** cualquiera puede leerla en el archivo que recibe el navegador. Sirve para practicar, no como protección.
> **Cómo mejorarlo:** comprobarla en un servidor, como en [superhéroes con JWT](../../../Unidad-1/Trabajos/5.%20superheroes-con-jwt/README.md).

### Mejoras opcionales

- Pedir solo un usuario con `/users/1`, en lugar de los diez.
- Quitar `useEffect`, que se importa y no se usa.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [`useRef`](../../Guia%20de%20estudio%20-%20Teoria.md)
- Promesas con `.then` y `.catch`
- Dibujado condicional

[Volver a los trabajos](../README.md)
