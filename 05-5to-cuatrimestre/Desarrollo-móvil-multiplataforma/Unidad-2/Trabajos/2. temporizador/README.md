# Temporizador

Contador de segundos con botones para iniciar y detener. Hay dos versiones: una básica y otra con imagen y colores.

![Temporizador con estilo detenido en dos segundos](imagenes/temporizador.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Contar los segundos | Cumple |
| Detener y continuar la cuenta | Cumple |
| Evitar que se inicie dos veces | Cumple |
| Dar estilo a la segunda versión | Cumple |

## Cómo funciona

[Timer.jsx](con-estilo/src/components/Timer.jsx) usa un hook para cada cosa:

| Dato | Hook | Por qué |
|---|---|---|
| Segundos y si está activo | `useState` | Cambian lo que se ve en pantalla |
| Identificador del intervalo | `useRef` | Se necesita para detenerlo, pero no se muestra |

`setInterval` suma uno cada segundo y `clearInterval` lo detiene.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Cada versión se ejecuta por separado, por ejemplo:

```bash
cd con-estilo
npm install
npm run dev
```

Después abre `http://localhost:5173`. La otra versión está en `basico`.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación y ejecución en Chrome de las dos versiones. La versión con las correcciones también se ejecutó.

### Lo que está bien

- Guarda el intervalo en `useRef`, que es lo adecuado para un dato que no se muestra.
- Desactiva cada botón cuando no corresponde.
- Suma a partir del valor anterior, sin perder segundos.

### Errores y cómo corregirlos

> **Usa `class` en lugar de `className`.** [Timer.jsx](con-estilo/src/components/Timer.jsx#L28), línea 28.
> **Por qué está mal:** en JSX el atributo se llama `className`. React muestra una advertencia en la consola, aunque el estilo se aplica.
> **Cómo mejorarlo:** escribir `<p className="contador">`.

> **El intervalo sigue activo si el componente se quita.** [Timer.jsx](con-estilo/src/components/Timer.jsx#L12-L17), líneas 12 a 17.
> **Por qué está mal:** nada lo detiene al salir de la pantalla. Aquí no se nota porque solo hay una, pero con varias seguiría contando sin verse.
> **Cómo mejorarlo:** detenerlo en la función de limpieza de `useEffect`:
>
> ```jsx
> useEffect(() => {
>   return () => clearInterval(intervalRef.current);
> }, []);
> ```

> **La imagen del reloj lleva a otra página.** [App.jsx](con-estilo/src/App.jsx#L14-L16), líneas 14 a 16.
> **Por qué está mal:** quedó el enlace a la página de Vite y el texto alternativo «Vite logo».
> **Cómo mejorarlo:** quitar el enlace y usar `alt="Reloj"`.

### Mejoras opcionales

- Agregar un botón para volver a cero.
- Mostrar minutos y segundos.
- Calcular el tiempo con `Date.now()`. `setInterval` se atrasa un poco cuando la pestaña está en segundo plano.

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.
- Las imágenes se convirtieron a WebP.

## Conceptos para repasar

- `useRef` y `useState`
- `setInterval` y `clearInterval`
- [React en la web](../../Guia%20de%20estudio%20-%20Teoria.md#1-react-en-la-web)

[Volver a los trabajos](../README.md)
