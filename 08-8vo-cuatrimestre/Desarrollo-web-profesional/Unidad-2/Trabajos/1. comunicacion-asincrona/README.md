# Comunicación asíncrona con JavaScript

Compara cinco formas de pedir datos a un servidor sin recargar la página: `XMLHttpRequest`, `fetch` con `.then()`, `fetch` con `async/await`, jQuery y Axios.

## Objetivo

Conocer cada método, ver cómo hace las cuatro operaciones de una API y decidir cuándo conviene.

| Requisito | Dónde | Estado |
|---|---|---|
| Explicar los cinco métodos | [Teoría, sección 3](../../Guia%20de%20estudio%20-%20Teoria.md#3-pedir-datos-sin-recargar) | Cumple |
| Un ejemplo de `GET`, `POST`, `PUT` y `DELETE` por método | [metodos/](metodos/fetch-async.js) | Cumple parcialmente: algunos ejemplos entregados no funcionaban |
| Tabla comparativa | [Comparación](#comparación) | Cumple |

## Comparación

| Método | A favor | En contra | Cuándo usarlo |
|---|---|---|---|
| [XMLHttpRequest](metodos/xhr.js) | Informa el avance al subir archivos | Mucho código y eventos | Mantener código antiguo o mostrar avance |
| [fetch con `.then()`](metodos/fetch-then.js) | Ya viene en el navegador | No falla con errores 4xx ni 5xx | Una petición corta |
| [fetch con `async/await`](metodos/fetch-async.js) | Se lee de arriba abajo | Igual que el anterior | Proyectos nuevos |
| [jQuery](metodos/jquery.js) | Rechaza errores del servidor | Agrega una biblioteca completa | Proyectos que ya usan jQuery |
| [Axios](metodos/axios.js) | Convierte a JSON, rechaza errores y tiene interceptores | Es otra dependencia | Aplicaciones con sesión o muchas peticiones |

## Cómo funciona

La página usa el método que elijas. Los cinco archivos tienen las mismas funciones, por eso se pueden intercambiar.

```mermaid
sequenceDiagram
    participant P as index.html
    participant M as metodos/*.js
    participant S as servidor.js
    P->>M: crear("Repasar")
    M->>S: POST /api/tareas
    S-->>M: 201 y la tarea creada
    M->>P: promesa resuelta
    P->>P: actualiza solo la lista
```

![Lista de tareas con el selector de método](imagenes/tareas.webp)

## Ejecución

Necesitas Node.js 18 o posterior e internet para cargar jQuery y Axios.

```bash
node servidor.js
```

Abre <http://localhost:3000>. Prueba a enviar el título vacío: los cinco métodos muestran el error 400 del servidor.

### Configuración modificada

La entrega era un documento con capturas de código tomado de varios artículos. Los ejemplos se **escribieron de nuevo** con un servidor propio para poder ejecutarlos.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Node.js 24 y Chrome. Con cada método se creó, editó, borró y envió una tarea vacía.

### Lo que está bien

- Cubre las cuatro operaciones con los cinco métodos.
- La comparación señala lo más importante de `fetch`: no rechaza la promesa con un error 404 o 500.
- La versión con `async/await` revisaba `response.ok` en las cuatro operaciones.

### Errores y cómo corregirlos

Corresponden al documento entregado. Los archivos de esta carpeta ya no los tienen.

> **El `POST` con `XMLHttpRequest` enviaba una variable que no existe.**
> **Por qué está mal:** los datos se guardaban en `json`, pero se enviaba `params`. El programa se detiene con `ReferenceError` antes de hacer la petición.
> **Cómo mejorarlo:** `xhr.send(JSON.stringify(json))`.

> **El `DELETE` declaraba `const xhr` dos veces.**
> **Por qué está mal:** es un `SyntaxError`. No se ejecuta nada del archivo.
> **Cómo mejorarlo:** borrar la línea repetida.

> **El `PUT` con `fetch` tenía mal escrito el nombre de la respuesta.**
> **Por qué está mal:** recibía `respuesta` y usaba `resporespuestanse`. La actualización sí ocurre, pero el programa informa un error.
> **Cómo mejorarlo:** usar el mismo nombre en los dos lados.

> **Los ejemplos con `.then()` no revisaban errores del servidor.**
> **Por qué está mal:** una respuesta 404 se trataba como correcta. Además, el `GET` mostraba el objeto de la respuesta y no sus datos.
> **Cómo mejorarlo:** comprobar `respuesta.ok` y leer `respuesta.json()`, como en [fetch-then.js](metodos/fetch-then.js).

> **Se dijo que `XMLHttpRequest` está obsoleto.**
> **Por qué está mal:** solo se desaconseja su modo síncrono. Los navegadores lo mantienen y todavía sirve para mostrar el avance de una subida.
> **Cómo mejorarlo:** describirlo como una opción antigua con usos concretos.

### Mejoras opcionales

- Dar un límite de tiempo a las peticiones. [fetch-async.js](metodos/fetch-async.js) usa `AbortSignal.timeout(5000)`.
- Probar cada ejemplo antes de entregarlo. Los tres primeros errores aparecen al ejecutarlo una vez.

## Conceptos para repasar

- [Pedir datos sin recargar](../../Guia%20de%20estudio%20-%20Teoria.md#3-pedir-datos-sin-recargar)
- [Modificar la página](../../Guia%20de%20estudio%20-%20Teoria.md#2-modificar-la-página-el-dom)

[Volver a los trabajos](../README.md)
