# Hooks básicos

Cinco ejemplos de clase, uno por carpeta.

| Ejemplo | Qué muestra |
|---|---|
| [render-condicional](render-condicional/src/App.jsx) | Elegir qué dibujar con el operador ternario |
| [useState](useState/src/App.jsx) | Guardar un dato, actualizarlo y pasar props |
| [useRef](useRef/src/App.jsx) | Acceder a un campo de la página |
| [useEffect](useEffect/src/App.jsx) | Pedir datos a una API |
| [useContext](useContext/src/App.jsx) | Compartir un dato sin pasarlo por props |

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Entra a la carpeta de un ejemplo:

```bash
cd useState
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Dibujado condicional

```jsx
{logged ? elementTrue : elementFalse}
```

`logged` empieza en `false`, así que aparece el segundo texto. Para verlo cambiar, pon `useState(true)`.

## useState

![Contador en 6 y dos tarjetas con nombre y puntos](imagenes/use-state.webp)

El botón **+5** llama cinco veces a la misma función. Funciona porque cada llamada recibe el valor más reciente:

```jsx
setCount((actual) => actual + 1)   // cinco veces: suma 5
setCount(count + 1)                // cinco veces: suma 1
```

En la segunda forma, `count` vale lo mismo en las cinco llamadas. El valor cambia hasta el siguiente dibujado.

`UserCard` recibe datos por **props**. Lo que se escribe entre sus etiquetas llega en `children`.

## useRef

`inputRef.current` es el campo de la página. El botón lo vacía con `inputRef.current.value = ""` y se puede enfocar con `inputRef.current.focus()`. Cambiar un `ref` no vuelve a dibujar el componente.

## useEffect

El efecto pide datos y depende de `count`:

```jsx
useEffect(() => { /* petición */ }, [count])
```

| Dependencias | Cuándo se ejecuta |
|---|---|
| Sin arreglo | Después de cada dibujado |
| `[]` | Solo al aparecer el componente |
| `[count]` | Al aparecer y cada vez que cambia `count` |

El correo que muestra siempre es el mismo, porque toma el primer comentario de la lista.

## useContext

`AppContext` guarda el nombre. `Login` lo cambia y `User` lo muestra, aunque ninguno se lo pasa al otro:

```mermaid
flowchart TD
    A["App<br>AppContext"] --> B["Login<br>cambia el nombre"]
    A --> C["User<br>muestra el nombre"]
```

[Teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../../../README.md)
