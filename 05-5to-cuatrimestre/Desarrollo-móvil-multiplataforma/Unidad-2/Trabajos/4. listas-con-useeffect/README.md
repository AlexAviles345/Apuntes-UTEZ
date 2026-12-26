# Listas con useEffect

Dos listas que tardan dos segundos en aparecer, para simular la respuesta de un servidor.

![Tabla de productos ya cargada](imagenes/productos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar un aviso mientras cargan los datos | Cumple |
| Mostrar una lista de usuarios | Cumple |
| Mostrar una tabla de productos | Cumple |

## Cómo funciona

| Versión | Componente | Muestra |
|---|---|---|
| `usuarios` | [UserList.jsx](usuarios/src/components/UserList.jsx) | Una lista |
| `productos` | [ProductList.jsx](productos/src/components/ProductList.jsx) | Una tabla |

```mermaid
flowchart LR
    A[Aparece el componente] --> B[Cargando...]
    B -->|2 segundos| C[Guarda los datos en el estado]
    C --> D[Muestra la lista]
```

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Cada versión se ejecuta por separado, por ejemplo:

```bash
cd productos
npm install
npm run dev
```

Después abre `http://localhost:5173`. La otra lista está en `usuarios`.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación y ejecución en Chrome. Se revisó la pantalla antes y después de los dos segundos.

### Lo que está bien

- El arreglo vacío de `useEffect` hace que la carga ocurra una sola vez.
- Usa un estado aparte para saber si está cargando.
- Cada fila tiene una `key` única.

### Mejoras opcionales

- Cancelar la espera al salir: `const id = setTimeout(...)` y `return () => clearTimeout(id)`.
- Guardar el precio como número y dar formato al mostrarlo. Con texto no se puede sumar ni ordenar.
- Cambiar los datos fijos por una API real. Se hace en la [Unidad 3](../../../Unidad-3/Trabajos/3.%20consumo-de-una-api/README.md).

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.

## Conceptos para repasar

- [Datos que llegan después](../../Guia%20de%20estudio%20-%20Teoria.md#2-datos-que-llegan-después)
- `map` y `key`

[Volver a los trabajos](../README.md)
