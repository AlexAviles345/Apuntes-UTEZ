# Marcas y piezas

Se restaura una base con marcas de autos y piezas, y se unen las dos colecciones con `$lookup`.

## Objetivo

| Requisito | Estado |
|---|---|
| Combinar piezas y marcas | Cumple |
| Precio total de los productos de cada marca | Cumple |
| Precio promedio de cada categoría | Cumple |
| Cuántos modelos maneja cada marca | Cumple |
| Productos disponibles en Amazon | Cumple |

## Cómo funciona

```mermaid
erDiagram
    marcas ||--o{ piezas : "marca_id"
    marcas {
        int _id
        string nombre
        array modelos
    }
    piezas {
        int _id
        string nombre
        string categoria
        number precio
        int marca_id
        array disponibilidad
    }
```

`$lookup` deja la marca en un arreglo llamado `join`. Después, `$unwind` lo convierte en un objeto para poder agrupar por `$join.nombre`.

Con los datos de ejemplo:

| Consulta | Resultado |
|---|---|
| Total por marca | Nissan 1,500, Mazda 1,200 y Toyota 240 |
| Promedio por categoría | Suspensión 1,200, Frenos 750 y Motor 180 |
| Modelos por marca | Toyota 3, Nissan 2 y Mazda 1 |
| Disponibles en Amazon | Filtro de aceite, Balatas delanteras, Disco de freno y Aceite 5W30 |

## Ejecución

1. Copia [datos.js](datos.js) en `mongosh`. Crea la base `consultora` con datos de ejemplo. No son los del respaldo original, por lo que las cantidades cambian.
2. Copia las consultas de [lookup-marcas-y-piezas.js](lookup-marcas-y-piezas.js).

## Revisión del trabajo

**Resultado:** Cumple. Las cinco consultas responden lo que se pide.
**Comprobado con:** ejecución en MongoDB 8.0.17 con los datos de ejemplo.

### Lo que está bien

- Usa `$unwind` después de `$lookup`, que es lo que permite agrupar por la marca.
- Resuelve el promedio por categoría sin unir colecciones, porque no hace falta.

### Mejoras opcionales

- Una pieza con una marca que no existe desaparece del total. En los datos de ejemplo pasa con «Aceite 5W30». Con `preserveNullAndEmptyArrays: true` se vería en un grupo sin nombre.
- Una marca sin modelos tampoco aparece en el conteo. Con `$size` se muestra con 0:

  ```javascript
  db.marcas.aggregate([
      { $project: { _id: 0, nombre: 1, num_modelos: { $size: "$modelos" } } }
  ])
  ```

- `cantidad` guarda una suma de precios. `total` sería más claro.
- `$all` con un solo valor equivale a `{ disponibilidad: "Amazon" }`.

## Conceptos para repasar

- [Unir colecciones con $lookup](../../Guia%20de%20estudio%20-%20Teoria.md#5-unir-colecciones-con-lookup)

[Volver a los trabajos](../README.md)
