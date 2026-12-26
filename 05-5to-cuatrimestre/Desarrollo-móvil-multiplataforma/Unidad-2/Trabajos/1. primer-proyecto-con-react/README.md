# Primer proyecto con React

Proyecto creado con Vite para conocer los componentes, las propiedades y el estado.

![Página con el saludo y los dos contadores](imagenes/contadores.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Crear un proyecto con Vite | Cumple |
| Hacer un componente que reciba una propiedad | Cumple |
| Hacer un contador que empiece en 50 y sume de 10 en 10 | Cumple |

## Cómo funciona

[App.jsx](src/App.jsx) usa dos componentes propios:

| Componente | Propiedad | Qué hace |
|---|---|---|
| [Greeting.jsx](src/Greeting.jsx) | `name` | Muestra un saludo con el nombre recibido |
| [ContadorPersonalizado.jsx](src/ContadorPersonalizado.jsx) | `inicio` | Suma 10 en cada clic, desde el valor recibido |

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación y ejecución en Chrome. Dos clics en el contador lo llevan de 50 a 70.

### Lo que está bien

- Cada componente está en su propio archivo.
- El contador usa `setCount((count) => count + 10)`, que siempre parte del valor más reciente.
- El valor inicial llega como propiedad, así que el componente se puede reutilizar.

### Mejoras opcionales

- Quitar los logos y textos de la plantilla de Vite.
- Recibir también cuánto sumar: `<ContadorPersonalizado inicio={50} paso={10} />`.
- Cambiar «count is» por un texto en español.

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.

## Conceptos para repasar

- [React en la web](../../Guia%20de%20estudio%20-%20Teoria.md#1-react-en-la-web)
- Componentes y propiedades
- `useState`

[Volver a los trabajos](../README.md)
