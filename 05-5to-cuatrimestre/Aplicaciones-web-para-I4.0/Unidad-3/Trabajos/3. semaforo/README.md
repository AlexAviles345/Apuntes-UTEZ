# Semáforo

Semáforo que cambia de luz cada 5 segundos.

## Objetivo

| Requisito | Estado |
|---|---|
| Tres luces y solo una encendida | Cumple |
| Cambiar cada 5 segundos | Cumple |
| Orden verde, amarillo, rojo, amarillo y verde | Cumple |
| Hacer un componente para cada luz | Cumple |

## Cómo funciona

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Verde
    Verde --> Amarillo: 5 s
    Amarillo --> Rojo: 5 s
    Rojo --> Amarillo2: 5 s
    Amarillo2 --> Verde: 5 s
    Amarillo2: Amarillo
```

![Semáforo con la luz amarilla encendida](imagenes/semaforo.webp)

Después del amarillo puede seguir el rojo o el verde. Para saber cuál, un `useRef` recuerda la última luz antes del amarillo. El componente `Semaforo` recibe el texto y el color por props.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple. El ciclo es correcto, aunque depende de que `StrictMode` esté apagado.
**Comprobado con:** 30 segundos de ejecución en Chrome, con y sin `StrictMode`.

### Lo que está bien

- Limpia el intervalo con `clearInterval` al desmontar el componente.
- Reutiliza un mismo componente para las tres luces.

### Errores y cómo corregirlos

> **Con `StrictMode` nunca llega al rojo.** [App.jsx](src/App.jsx#L18), líneas 18 a 27.
> **Por qué está mal:** la función que actualiza el estado también cambia `lastLigh.current`. En desarrollo, `StrictMode` ejecuta esa función dos veces para detectar justo este problema: el `ref` cambia dos veces y el semáforo solo alterna verde y amarillo. En [main.jsx](src/main.jsx) se quitó `StrictMode`, así que el error quedó oculto.
> **Cómo mejorarlo:** guardar solo la posición dentro de la secuencia.
>
> ```jsx
> const SECUENCIA = ['green', 'yellow', 'red', 'yellow']
>
> const [paso, setPaso] = useState(0)
> const currentLigh = SECUENCIA[paso]
>
> useEffect(() => {
>   const intervalo = setInterval(() => {
>     setPaso((paso) => (paso + 1) % SECUENCIA.length)
>   }, 5000)
>   return () => clearInterval(intervalo)
> }, [])
> ```
>
> Probado con `StrictMode`: hace el ciclo completo.

### Mejoras opcionales

- En [Semaforo.css](src/Semaforo.css), `border: 1` no es válido porque le falta la unidad. Los bordes se ven porque los botones de la plantilla ya tienen uno. Lo correcto es `border: 1px solid black`.
- Un semáforo real pasa del rojo al verde sin amarillo. Basta con quitar el último elemento de la secuencia.
- Dar a cada luz su propio tiempo.
- Usar `<div>` en vez de `<button>`: las luces no se pueden presionar.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- `useRef` para guardar datos que no se muestran
- Funciones puras: mismo resultado y sin efectos externos
- `StrictMode`

[Volver a los trabajos](../README.md)
