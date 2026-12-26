# Unidad 2 — React y sus hooks

Cómo construir páginas interactivas con componentes, y cómo guardar datos, reaccionar a cambios y compartir información entre ellos.

## Tabla de Contenidos

1. [Qué es React](#1-qué-es-react)
2. [Crear un proyecto con Vite](#2-crear-un-proyecto-con-vite)
3. [JSX](#3-jsx)
4. [El DOM virtual](#4-el-dom-virtual)
5. [Componentes y props](#5-componentes-y-props)
6. [Condiciones y listas](#6-condiciones-y-listas)
7. [Reglas de los hooks](#7-reglas-de-los-hooks)
8. [useState](#8-usestate)
9. [useRef](#9-useref)
10. [useEffect](#10-useeffect)
11. [useContext](#11-usecontext)
12. [useReducer](#12-usereducer)
13. [Hooks de rendimiento](#13-hooks-de-rendimiento)
14. [Formularios y validación](#14-formularios-y-validación)
15. [Errores frecuentes](#15-errores-frecuentes)
16. [Preguntas de repaso](#16-preguntas-de-repaso)
17. [Para profundizar](#17-para-profundizar)

---

## 1. Qué es React

**React** es una biblioteca de JavaScript para construir interfaces. La creó Facebook, hoy Meta, y es de código abierto.

Su enfoque es **declarativo**: describes cómo debe verse la página según los datos y React se encarga de actualizarla. Sin React, tendrías que buscar cada elemento y cambiarlo a mano.

| Ventaja | Qué significa |
|---|---|
| Modular | La página se divide en componentes pequeños que se pueden reutilizar |
| Rápida | Solo cambia las partes de la página que lo necesitan |
| Escalable | Funciona bien con muchos datos que cambian |
| Flexible | También sirve para aplicaciones móviles, con React Native |

---

## 2. Crear un proyecto con Vite

**Vite** prepara el proyecto, inicia un servidor de desarrollo y genera los archivos finales.

```bash
npm create vite@latest mi-proyecto -- --template react
cd mi-proyecto
npm install
npm run dev
```

| Archivo | Para qué sirve |
|---|---|
| `index.html` | Página con un `<div id="root">` vacío |
| `src/main.jsx` | Coloca la aplicación dentro de ese `<div>` |
| `src/App.jsx` | Componente principal |
| `package.json` | Dependencias y comandos |

Con `npm run build` se crea la carpeta `dist`, que es la que se publica.

---

## 3. JSX

**JSX** permite escribir etiquetas parecidas a HTML dentro de JavaScript. El navegador no lo entiende, así que Vite lo convierte antes en llamadas a funciones.

```jsx
const titulo = <h1>Hola</h1>
```

Un elemento JSX es una **expresión**. Se puede guardar en una variable o en un objeto, pasar a una función o devolver:

```jsx
const equipo = {
  portero: <li>Ana</li>,
  delantero: <li>Luis</li>
}
```

### Reglas

| Regla | Ejemplo |
|---|---|
| Todo va dentro de un solo elemento exterior | `<div>...</div>` o un fragmento `<>...</>` |
| Las etiquetas siempre se cierran | `<br />`, `<img src="foto.png" />` |
| JavaScript va entre llaves | `<p>Total: {precio * 2}</p>` |
| Los atributos usan otro nombre si la palabra está reservada | `className` en vez de `class`, `htmlFor` en vez de `for` |
| El texto de un atributo va entre comillas | `<a href="/inicio">` |
| Si ocupa varias líneas, se encierra en paréntesis | Ver abajo |

```jsx
const tarjeta = (
  <article className="tarjeta">
    <h2>{nombre}</h2>
    <p>{descripcion}</p>
  </article>
)
```

Esto falla, porque tiene dos elementos exteriores:

```jsx
const mal = (
  <h2>Título</h2>
  <p>Texto</p>
)
```

---

## 4. El DOM virtual

El **DOM** es la representación de la página en el navegador. Cambiarlo es lento en comparación con trabajar solo con objetos de JavaScript.

React guarda en memoria una descripción de la página, el **DOM virtual**. Cuando algo cambia:

```mermaid
flowchart LR
    A["Cambia un dato"] --> B["Nueva descripción<br>de la página"]
    B --> C["Compararla con<br>la anterior"]
    C --> D["Cambiar solo<br>lo distinto"]
```

Si la nueva descripción es igual a la anterior, React no toca la página.

---

## 5. Componentes y props

Un **componente** es una función que devuelve JSX. Su nombre empieza con mayúscula, para distinguirlo de una etiqueta normal.

Las **props** son los datos que recibe:

```jsx
function Tarjeta({ nombre, puntos = 0, children }) {
  return (
    <article>
      <h2>{nombre}</h2>
      <p>Puntos: {puntos}</p>
      {children}
    </article>
  )
}

<Tarjeta nombre="María" puntos={79} />
<Tarjeta nombre="Juan">
  <button>Actualizar</button>
</Tarjeta>
```

- `puntos = 0` es un valor por omisión.
- `children` es lo que se escribe entre las etiquetas del componente.
- Las props son de **solo lectura**. Para avisar de un cambio, el componente llama a una función que recibió como prop.

---

## 6. Condiciones y listas

| Forma | Cuándo usarla |
|---|---|
| `{abierto ? <A /> : <B />}` | Elegir entre dos opciones |
| `{abierto && <A />}` | Mostrar algo o nada |
| `if (!datos) return <p>Cargando…</p>` | Salir antes |

Cuidado con `{lista.length && <Lista />}`: si la lista está vacía, muestra un `0`. Usa `lista.length > 0`.

Las listas se dibujan con `map`. Cada elemento necesita una `key` única y estable:

```jsx
<ul>
  {alumnos.map((alumno) => (
    <li key={alumno.id}>{alumno.nombre}</li>
  ))}
</ul>
```

La `key` permite saber qué elemento es cuál si la lista cambia. Usar la posición solo es seguro si nunca se borra, inserta ni ordena.

---

## 7. Reglas de los hooks

Los **hooks** son funciones que conectan un componente con las capacidades de React. Todos empiezan con `use`.

1. Se llaman siempre en el nivel superior del componente. Nunca dentro de `if`, ciclos o funciones internas.
2. Solo se llaman desde componentes o desde otros hooks.

React los identifica por su orden. Si uno se salta por una condición, los siguientes reciben datos que no les tocan.

---

## 8. useState

Guarda un dato que, al cambiar, vuelve a dibujar el componente.

```jsx
const [total, setTotal] = useState(0)
```

`total` es el valor, `setTotal` lo cambia y `0` es el valor inicial.

### El cambio no es inmediato

```jsx
const sumar = () => {
  setTotal(total + 1)
  console.log(total) // todavía muestra el valor anterior
}
```

Si el nuevo valor depende del anterior, pasa una función:

```jsx
setTotal((actual) => actual + 1)
```

Esa función debe ser **pura**: calcular el resultado sin cambiar nada más. En desarrollo, `StrictMode` la ejecuta dos veces para descubrir errores.

### Objetos y arreglos

No se modifican: se crea una copia. React compara si es otro objeto, no su contenido.

| Acción | Correcto |
|---|---|
| Agregar | `setLista([...lista, nuevo])` |
| Quitar | `setLista(lista.filter((x) => x.id !== id))` |
| Cambiar uno | `setLista(lista.map((x) => x.id === id ? { ...x, hecho: true } : x))` |
| Cambiar un campo | `setPersona({ ...persona, edad: 20 })` |

---

## 9. useRef

Guarda un valor que se conserva entre dibujados. Cambiarlo **no** vuelve a dibujar.

```jsx
const campo = useRef(null)

<input ref={campo} />
<button onClick={() => campo.current.focus()}>Escribir</button>
```

| | `useState` | `useRef` |
|---|---|---|
| Vuelve a dibujar | Sí | No |
| Se lee con | `total` | `campo.current` |
| Sirve para | Datos que se muestran | Elementos de la página, temporizadores |

---

## 10. useEffect

Ejecuta código después de dibujar. Sirve para conectarse con algo externo a React: una API, un temporizador o un evento de la ventana.

```jsx
useEffect(() => {
  const intervalo = setInterval(() => setSegundos((s) => s + 1), 1000)
  return () => clearInterval(intervalo)
}, [])
```

La función que devuelve es la **limpieza**. Se ejecuta antes de repetir el efecto y al quitar el componente. Sin ella, el temporizador seguiría funcionando.

| Dependencias | Cuándo se ejecuta |
|---|---|
| Sin arreglo | Después de cada dibujado |
| `[]` | Una vez, al aparecer |
| `[id]` | Al aparecer y cuando cambia `id` |

Todo dato del componente que use el efecto debe estar en el arreglo. Si falta, el efecto trabaja con un valor viejo.

En desarrollo, `StrictMode` ejecuta cada efecto dos veces al inicio. Es normal ver dos peticiones.

No uses un efecto para calcular algo a partir de otros datos. Calcúlalo directamente:

```jsx
const visibles = usuarios.filter((u) => u.nombre.includes(busqueda))
```

---

## 11. useContext

Comparte un dato con muchos componentes sin pasarlo por props en cada nivel. Es útil para la sesión, el idioma o el tema.

```jsx
const TemaContext = createContext('claro')

function App() {
  return (
    <TemaContext.Provider value="oscuro">
      <Pagina />
    </TemaContext.Provider>
  )
}

function Boton() {
  const tema = useContext(TemaContext)
  return <button className={tema}>Guardar</button>
}
```

`'claro'` se usa si no hay un `Provider` arriba. En React 19 también se puede escribir `<TemaContext value="oscuro">`.

---

## 12. useReducer

Reúne en una función todos los cambios de un estado. Conviene cuando varios datos cambian juntos.

```jsx
const inicial = { usuario: '', enviando: false, error: null }

function reductor(estado, accion) {
  switch (accion.type) {
    case 'escribir':
      return { ...estado, usuario: accion.valor, error: null }
    case 'enviar':
      return estado.usuario.trim()
        ? { ...estado, enviando: true }
        : { ...estado, error: 'Escribe tu usuario' }
    default:
      throw new Error(`Acción desconocida: ${accion.type}`)
  }
}

const [estado, dispatch] = useReducer(reductor, inicial)
dispatch({ type: 'escribir', valor: 'ana' })
```

```mermaid
flowchart LR
    A["Componente"] -->|"dispatch(acción)"| B["Reductor"]
    B -->|"estado nuevo"| A
```

---

## 13. Hooks de rendimiento

| Hook | Qué hace |
|---|---|
| `useMemo` | Guarda un resultado y lo recalcula solo si cambian sus dependencias |
| `useCallback` | Guarda una función para que sea la misma en cada dibujado |
| `useTransition` | Marca un cambio como poco urgente, para que la página siga respondiendo |
| `useLayoutEffect` | Como `useEffect`, pero antes de que el navegador pinte. Sirve para medir |

```jsx
const ordenados = useMemo(() => [...productos].sort((a, b) => a.precio - b.precio), [productos])
```

`useCallback` solo ayuda si la función llega a un componente creado con `memo`, que evita dibujarse cuando sus props no cambian.

Estos hooks también tienen un costo. Úsalos cuando notes un problema, no en todo.

---

## 14. Formularios y validación

Hay dos formas de leer un campo:

| | Controlado | No controlado |
|---|---|---|
| Dónde está el valor | En el estado | En la página |
| Cómo se lee | `value` y `onChange` | `ref` |
| Conviene para | Validar o limpiar mientras se escribe | Formularios muy simples |

```jsx
function Registro() {
  const [correo, setCorreo] = useState('')
  const [intentado, setIntentado] = useState(false)
  const error = !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(correo) && 'Escribe un correo válido'

  const enviar = (e) => {
    e.preventDefault()
    setIntentado(true)
    if (error) return
    // enviar los datos
  }

  return (
    <form onSubmit={enviar} noValidate>
      <label htmlFor="correo">Correo</label>
      <input id="correo" type="email" value={correo} onChange={(e) => setCorreo(e.target.value)} />
      {intentado && error && <p>{error}</p>}
      <button>Enviar</button>
    </form>
  )
}
```

- `preventDefault` evita que la página se recargue.
- El error **se calcula** a partir del valor. No necesita su propio estado.
- `intentado` evita mostrar errores antes de tiempo.
- La validación en la página ayuda a quien escribe, pero se puede saltar. El servidor también debe validar.

---

## 15. Errores frecuentes

| Error | Qué ocurre | Solución |
|---|---|---|
| `lista.push(x)` y `setLista(lista)` | La página no cambia | `setLista([...lista, x])` |
| `onClick={guardar()}` | Se ejecuta al dibujar | `onClick={guardar}` |
| Leer el estado justo después de cambiarlo | Muestra el valor anterior | Usar el valor nuevo desde una variable |
| Olvidar una dependencia de `useEffect` | Usa datos viejos | Agregarla al arreglo |
| Cambiar el estado en un efecto sin arreglo | Se repite sin fin | Agregar las dependencias |
| No limpiar un intervalo | Se acumulan varios | Devolver `clearInterval` |
| Usar la posición como `key` en una lista que cambia | Se mezclan los datos | Usar un identificador |
| Empezar un formulario como válido | Se puede enviar vacío | Calcular los errores y revisarlos al enviar |

---

## 16. Preguntas de repaso

<details>
<summary>¿Por qué un componente debe empezar con mayúscula?</summary>

Porque React trata las minúsculas como etiquetas de HTML. `<tarjeta />` buscaría una etiqueta que no existe.

</details>

<details>
<summary>¿Qué diferencia hay entre props y estado?</summary>

Las props llegan desde el componente padre y son de solo lectura. El estado pertenece al componente y él mismo lo cambia.

</details>

<details>
<summary>Si llamas tres veces a <code>setTotal(total + 1)</code>, ¿cuánto suma?</summary>

Uno. `total` tiene el mismo valor en las tres llamadas. Con `setTotal((t) => t + 1)` suma tres.

</details>

<details>
<summary>¿Cuándo usarías useRef en lugar de useState?</summary>

Cuando el valor no se muestra en la página, como el identificador de un temporizador, o para acceder a un elemento.

</details>

<details>
<summary>¿Para qué sirve la función que devuelve un efecto?</summary>

Para deshacer lo que hizo: detener un temporizador, quitar un evento o cancelar una petición.

</details>

<details>
<summary>¿Qué pasa si un componente tiene dos elementos exteriores?</summary>

El código no compila. Se corrige con un `<div>` o un fragmento `<>...</>`.

</details>

---

## 17. Para profundizar

- [Aprende React](https://es.react.dev/learn), la guía oficial.
- [Lista de hooks](https://es.react.dev/reference/react/hooks).
- [Quizás no necesites un efecto](https://es.react.dev/learn/you-might-not-need-an-effect).
- [Guía de Vite](https://es.vite.dev/guide/).
- [Trabajos de la unidad](Trabajos/README.md) y [ejemplos de clase](Apuntes/1.%20hooks-basicos/README.md).

[Volver a la materia](../README.md)
