# Investigación de hooks

Qué son los *hooks* de React, para qué sirve cada uno y cinco ejemplos que se pueden ejecutar.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar qué son y por qué se crearon | Cumple |
| Listar y clasificar los hooks | Cumple parcialmente |
| Explicar los hooks personalizados | Cumple |
| Describir cinco hooks con su ejemplo | Cumple parcialmente |
| Comparar hooks parecidos | Cumple parcialmente |

## Qué son

Un hook es una función de JavaScript que da acceso al estado y a otras funciones de React desde un componente. Llegaron en React 16.8, en febrero de 2019. Antes, un componente con estado tenía que ser una clase, y su lógica quedaba repartida en varios métodos.

Tienen dos reglas:

1. Se llaman en el nivel superior del componente, nunca dentro de una condición, un ciclo u otra función.
2. Solo se llaman desde componentes de función o desde otros hooks.

No funcionan en clases porque React los identifica por el orden en que se llaman cada vez que ejecuta la función. Una clase guarda su estado en `this.state`.

### Lista

| Uso | Hooks |
|---|---|
| Básicos | `useState`, `useEffect`, `useContext` |
| Estado complejo | `useReducer`, `useActionState`, `useOptimistic` |
| Referencias | `useRef`, `useImperativeHandle` |
| Efectos | `useLayoutEffect`, `useInsertionEffect`, `useEffectEvent` |
| Rendimiento | `useMemo`, `useCallback`, `useTransition`, `useDeferredValue` |
| Otros | `useId`, `useDebugValue`, `useSyncExternalStore` |

### Hooks personalizados

Son funciones propias que usan otros hooks. Sirven para compartir lógica entre componentes. Su nombre empieza con `use`:

```jsx
function useContador(inicial = 0) {
  const [valor, setValor] = useState(inicial)
  const sumar = () => setValor((v) => v + 1)
  const reiniciar = () => setValor(inicial)
  return { valor, sumar, reiniciar }
}

const { valor, sumar, reiniciar } = useContador(5)
```

## Los cinco ejemplos

| Hook | Para qué sirve | Ejemplo |
|---|---|---|
| `useReducer` | Reunir en una función todos los cambios de un estado | [Contador con acciones](useReducer/src/App.jsx) |
| `useMemo` | Guardar el resultado de un cálculo costoso | [Suma que no se recalcula al cambiar el texto](useMemo/src/App.jsx) |
| `useCallback` | Guardar una función para que no cambie en cada dibujado | [Contador](useCallback/src/App.jsx) |
| `useLayoutEffect` | Medir o ajustar la página antes de que se vea | [Botón que muestra la hora](useLayoutEffect/src/App.jsx) |
| `useTransition` | Marcar un cambio como menos urgente | [Pestañas](useTransition/src/App.jsx) |

![Ejemplo de useTransition con la pestaña Perfil abierta](imagenes/pestanas.webp)

### Comparaciones

| Pareja | Diferencia |
|---|---|
| `useEffect` y `useLayoutEffect` | Los dos se ejecutan después de actualizar el DOM. `useLayoutEffect` lo hace antes de que el navegador pinte y `useEffect`, normalmente, después |
| `useMemo` y `useCallback` | El primero guarda un resultado y el segundo una función |
| `useState` y `useReducer` | El primero es mejor para datos simples. El segundo, cuando varios datos cambian juntos |

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Entra a la carpeta de un ejemplo:

```bash
cd useReducer
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La explicación es buena y los cinco ejemplos funcionan. Dos no muestran la ventaja de su hook y hay dos datos incorrectos, ya corregidos en este resumen.
**Comprobado con:** ejecución de los cinco ejemplos y comparación con la [documentación de React](https://es.react.dev/reference/react/hooks).

### Lo que está bien

- Explica el problema que resolvieron los hooks, no solo su definición.
- El ejemplo de `useMemo` permite ver en la consola cuándo se recalcula.
- El *reducer* avisa si recibe una acción desconocida.

### Errores y cómo corregirlos

> **Confunde cuándo se ejecuta `useLayoutEffect`.** Comparación original.
> **Por qué está mal:** decía que ocurre antes de actualizar el DOM. En la descripción del mismo hook se explicaba bien.
> **Cómo mejorarlo:** ocurre después de actualizar el DOM y antes de que el usuario lo vea. Por eso permite medir elementos.

> **La cantidad de hooks no coincide.** Lista original.
> **Por qué está mal:** el texto decía 15 y la tabla tenía 16. Faltaba `useOptimistic`, de React 19.
> **Cómo mejorarlo:** en React 19.3 son 18. `useEffectEvent` llegó después de la investigación, en la versión 19.2.

> **`useCallback` no aporta nada en su ejemplo.** [App.jsx](useCallback/src/App.jsx#L7), línea 7.
> **Por qué está mal:** la función se pasa a un `<button>` normal, que se dibuja siempre. El hook solo ayuda si quien recibe la función evita dibujos con `memo`.
> **Cómo mejorarlo:** ```jsx
> const Boton = memo(function Boton({ alPresionar }) {
>   return <button onClick={alPresionar}>Sumar</button>
> })
>
> const sumar = useCallback(() => setTotal((t) => t + 1), [])
> <Boton alPresionar={sumar} />
> ```
>
> Al cambiar dos veces otro estado, este botón se dibujó 1 vez. Sin `useCallback` se dibujó 3.

> **`useLayoutEffect` no es necesario en su ejemplo.** [App.jsx](useLayoutEffect/src/App.jsx#L11), líneas 11 a 19.
> **Por qué está mal:** agrega el clic a mano con `addEventListener`. En React basta con `onClick={printDate}`.
> **Cómo mejorarlo:** usarlo para medir, que es su propósito:
>
> ```jsx
> const caja = useRef(null)
> const [alto, setAlto] = useState(0)
>
> useLayoutEffect(() => {
>   setAlto(caja.current.getBoundingClientRect().height)
> }, [])
> ```

### Mejoras opcionales

- En `useTransition`, usar un contenido pesado, como una lista de miles de elementos. Con textos cortos no se nota la diferencia.
- En `useMemo`, usar un cálculo costoso. Una suma tarda menos que guardar el resultado.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Todos los hooks de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md)
- [Ejemplos básicos](../../Apuntes/1.%20hooks-basicos/README.md)
- `memo` y cuándo conviene

[Volver a los trabajos](../README.md)
