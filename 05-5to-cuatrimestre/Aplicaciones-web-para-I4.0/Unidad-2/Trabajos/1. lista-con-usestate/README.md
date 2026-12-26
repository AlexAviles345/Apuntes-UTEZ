# Lista con useState

Lista a la que se agregan textos con un botón.

## Objetivo

| Requisito | Estado |
|---|---|
| Guardar la lista en el estado | Cumple |
| Agregar lo escrito en el campo | Cumple |
| No agregar textos vacíos | Cumple parcialmente |

## Cómo funciona

Usa dos estados: `text` guarda lo que se escribe e `item` guarda la lista. Al presionar el botón se crea un arreglo nuevo con todo lo anterior y el texto:

```jsx
setItem([...item, text])
```

React detecta el cambio porque es otro arreglo. Con `item.push(text)` no volvería a dibujar.

![Lista con tres elementos agregados](imagenes/lista.webp)

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Agrega los textos, pero no limpia el campo y acepta espacios.
**Comprobado con:** ejecución en Chrome. Dos clics agregaron el mismo texto dos veces, y tres espacios crearon un elemento en blanco.

### Lo que está bien

- Crea un arreglo nuevo en lugar de modificar el anterior.
- Separa la lista en su propio componente.

### Errores y cómo corregirlos

> **El campo no se limpia y acepta espacios.** [ItemListComponent.jsx](src/components/ItemListComponent.jsx#L11), líneas 11 a 15.
> **Por qué está mal:** la condición solo compara con el texto vacío. Tampoco se puede limpiar, porque el campo no está unido al estado.
> **Cómo mejorarlo:** unir el campo con `value`, quitar los espacios y vaciar el texto al terminar.
>
> ```jsx
> const handleUpdateList = () => {
>   const nuevo = text.trim()
>   if (nuevo === "") return
>   setItem([...item, nuevo])
>   setText("")
> }
>
> <input type="text" value={text} onChange={guardarText} />
> ```

### Mejoras opcionales

- Usar un identificador como `key` en vez de la posición. Será necesario al borrar u ordenar.
- Llamar `items` a la lista. Ahora `item` es la lista y también cada elemento.
- Usar un `<form>` para agregar con Enter.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [`useState`](../../Guia%20de%20estudio%20-%20Teoria.md)
- Campos controlados
- Copiar arreglos con `...`

[Volver a los trabajos](../README.md)
