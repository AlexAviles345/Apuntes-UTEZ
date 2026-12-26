# CRUD de productos

Práctica de las cuatro operaciones básicas con los productos de una tienda en línea.

## Objetivo

| Requisito | Estado |
|---|---|
| 1. Insertar uno y varios documentos | Cumple |
| 2. Consultar con filtros, proyección y orden | Cumple |
| 3. Actualizar precios, existencias y campos | Cumple parcialmente |
| 4. Eliminar uno, varios y todos | Cumple |
| 5. Repaso: insertar, completar, eliminar y etiquetar | Cumple parcialmente |

## Cómo funciona

| Operación | Método | Operador que practica |
|---|---|---|
| Agregar | `insertOne`, `insertMany` | |
| Consultar | `find` | `$gt`, `$expr` |
| Cambiar un valor | `updateMany` | `$set`, `$inc`, `$mul` |
| Cambiar la estructura | `updateMany` | `$rename`, `$currentDate` |
| Cambiar un arreglo | `updateMany`, `updateOne` | `$pop`, `$push`, `$each` |
| Borrar | `deleteOne`, `deleteMany` | |

## Ejecución

Copia los ejercicios de [crud-productos.js](crud-productos.js) en `mongosh`, en orden. Crea la base `tienda`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las consultas y los cambios de precio son correctos. Dos pasos con arreglos no tienen efecto.
**Comprobado con:** ejecución completa en MongoDB 8.0.17.

### Lo que está bien

- `$mul` y `$inc` cambian el valor sin leerlo antes.
- `$currentDate` usa la hora del servidor, que es más confiable que la del equipo.
- Agrega `fechaIngreso` solo a los productos que no la tienen, con `$exists: false`.

### Errores y cómo corregirlos

> **Quita el primer elemento, no el último.** [crud-productos.js](crud-productos.js), línea 115.
> **Por qué está mal:** en `$pop`, `-1` es el inicio del arreglo y `1` es el final. No se nota porque `tags` está vacío en ese momento.
> **Cómo mejorarlo:** agregar etiquetas antes y usar `1`:
>
> ```javascript
> db.productos.updateMany({ categoria: "Electronica" }, { $pop: { tags: 1 } })
> ```

> **Etiqueta un producto que ya se borró.** [crud-productos.js](crud-productos.js), líneas 188 a 198.
> **Por qué está mal:** «Mouse Gamer» se insertó con 0 existencias. El paso 3 elimina los productos con `stock: 0` y el paso 4 intenta agregarle etiquetas. MongoDB no marca error: responde `matchedCount: 0`.
> **Cómo mejorarlo:** etiquetar otro producto, por ejemplo «Auriculares Bluetooth». También conviene revisar siempre `matchedCount` y `modifiedCount`.

> **Una marca está mal escrita.** [crud-productos.js](crud-productos.js), línea 196.
> **Por qué está mal:** dice `Samsumg`. Una búsqueda por `Samsung` no lo encontraría.
> **Cómo mejorarlo:** corregirla. Además, las etiquetas no coinciden con la marca del producto, que es Logitech.

### Mejoras opcionales

- Usar `updateOne` cuando el enunciado habla de un solo producto.
- Guardar el precio como `Decimal128`. Al multiplicar 120 por 1.1 pueden aparecer decimales de más.
- En los libros se usa `autor` y en los demás `marca`. Es válido, pero las consultas deben considerar que el campo puede faltar.

## Conceptos para repasar

- [Agregar, cambiar y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#10-agregar-cambiar-y-borrar)
- [Operadores para arreglos](../../Guia%20de%20estudio%20-%20Teoria.md#operadores-para-arreglos)

[Volver a los trabajos](../README.md)
