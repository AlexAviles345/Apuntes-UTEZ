# Contador de segundos

Botón que inicia una cuenta de un segundo en un segundo.

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar el contador y un botón para iniciarlo | Cumple |
| Aumentar 1 cada segundo | Cumple |
| Seguir correcto si se presiona el botón otra vez | No cumple |

## Cómo funciona

El botón llama a `setInterval`, que ejecuta una función cada 1000 milisegundos. Esa función actualiza el estado a partir de su valor anterior:

```jsx
setInterval(() => {
  setCount((count) => count + 1)
}, 1000)
```

La forma `(count) => count + 1` es necesaria. Con `setCount(count + 1)` el intervalo recordaría siempre el primer valor, 0, y la cuenta se quedaría en 1.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Cuenta bien con un clic y se acelera con más.
**Comprobado con:** ejecución en Chrome. Con tres clics marcó 6 a los dos segundos.

### Lo que está bien

- Actualiza el estado con una función, así siempre parte del valor más reciente.

### Errores y cómo corregirlos

> **Cada clic crea otro intervalo.** [App.jsx](src/App.jsx#L9), líneas 9 a 13.
> **Por qué está mal:** los intervalos se suman: con tres clics avanza de 3 en 3. Tampoco se detienen nunca, ni al quitar el componente de la pantalla.
> **Cómo mejorarlo:** guarda si el contador está activo y deja que `useEffect` cree y limpie el intervalo.
>
> ```jsx
> const [activo, setActivo] = useState(false)
>
> useEffect(() => {
>   if (!activo) return
>   const intervalo = setInterval(() => setCount((count) => count + 1), 1000)
>   return () => clearInterval(intervalo)
> }, [activo])
>
> <button onClick={() => setActivo(!activo)}>{activo ? 'Pausar' : 'Iniciar'}</button>
> ```
>
> Con esta versión avanza de 1 en 1 y se puede pausar.

### Mejoras opcionales

- Agregar un botón para volver a 0.
- Para medir tiempo exacto, guardar la hora de inicio y restarla de la actual: `setInterval` puede atrasarse.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [`useEffect` y su función de limpieza](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- `setInterval` y `clearInterval`
- Actualizar el estado con una función

[Volver a los trabajos](../README.md)
