# Consultas con MQL

Ocho consultas sobre una colección de propiedades de Airbnb. MQL es el lenguaje de consultas de MongoDB.

## Objetivo

| Requisito | Estado |
|---|---|
| 1. Propiedades con wifi y aire acondicionado | No cumple |
| 2. Propiedades que permiten una estadía entre 50 y 80 noches | Cumple parcialmente |
| 3. Propiedades con la palabra *calm* en la descripción del vecindario | No cumple |
| 4. Propiedad con más reseñas | Cumple |
| 5. Cuántos tipos de propiedad existen | Cumple |
| 6. Qué tipos de habitación existen | Cumple |
| 7. Propiedades sin precio mensual | Cumple |
| 8. Propiedades en Brasil | Cumple |

## Cómo funciona

La colección es `sample_airbnb.listingsAndReviews`, una de las bases de ejemplo de MongoDB. Tiene 5,555 documentos.

| Consulta | Operador | Resultado |
|---|---|---|
| 4 | `sort` y `limit` | *#Private Studio - Waikiki Dream*, con 533 reseñas |
| 5 | `distinct` | 36 tipos |
| 6 | `distinct` | `Entire home/apt`, `Private room` y `Shared room` |
| 7 | `$exists: false` | 4,899 propiedades |
| 8 | Notación de punto | 606 propiedades |

## Ejecución

1. Carga las [bases de ejemplo](../../../README.md#datos-de-ejemplo).
2. Copia cada consulta de [consultas-mql.js](consultas-mql.js) en `mongosh`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Cinco consultas son correctas. Las otras tres devuelven datos, pero no los que se pidieron.
**Comprobado con:** ejecución en MongoDB 8.0.17, con las consultas corregidas al lado.

| Consulta | Entregada | Correcta |
|---|---|---|
| 1 | 1,781 | 3,315 |
| 2 | 1 | 3,963 |
| 3 | 163 | 97 |

### Lo que está bien

- Usa `$all` cuando el arreglo debe tener varios valores.
- Cuenta los tipos con `distinct(...).length`, sin recorrer la colección a mano.
- Busca con `$exists` los documentos que no tienen un campo.

### Errores y cómo corregirlos

> **Busca internet en lugar de aire acondicionado.** [consultas-mql.js](consultas-mql.js), línea 6.
> **Por qué está mal:** el filtro dice `["Internet", "Wifi"]`. El enunciado pide aire acondicionado.
> **Cómo mejorarlo:**
>
> ```javascript
> db.listingsAndReviews.find({ amenities: { $all: ["Wifi", "Air conditioning"] } })
> ```

> **El rango de noches revisa otra cosa.** [consultas-mql.js](consultas-mql.js), líneas 12 y 13.
> **Por qué está mal:** pide que el mínimo **y** el máximo estén entre 50 y 80. Una propiedad que acepta de 2 a 365 noches permite quedarse 60, pero no aparece. Solo sale una.
> **Cómo mejorarlo:** el mínimo debe ser 50 o menos y el máximo, 80 o más. Los dos campos son texto, así que primero se convierten:
>
> ```javascript
> db.listingsAndReviews.find({
>     $expr: {
>         $and: [
>             { $lte: [{ $toInt: "$minimum_nights" }, 50] },
>             { $gte: [{ $toInt: "$maximum_nights" }, 80] }
>         ]
>     }
> })
> ```

> **Busca en la descripción de la propiedad.** [consultas-mql.js](consultas-mql.js), línea 19.
> **Por qué está mal:** la descripción del vecindario está en `neighborhood_overview`, no en `description`.
> **Cómo mejorarlo:** cambiar el campo. Con `$options: "i"` también encuentra «Calm» y suben de 97 a 107:
>
> ```javascript
> db.listingsAndReviews.find({ neighborhood_overview: { $regex: "calm", $options: "i" } })
> ```

### Mejoras opcionales

- Mostrar solo el nombre con una proyección. Cada documento es muy largo.
- `calm` también encuentra *calming*. Para la palabra exacta se usa `\\bcalm\\b`, que da 57 resultados.
- `limit(1)` esconde los empates. Aquí no los hay, pero conviene comprobarlo con un [cursor](../../Guia%20de%20estudio%20-%20Teoria.md#9-cursores).

## Conceptos para repasar

- [Buscar en arreglos y objetos](../../Guia%20de%20estudio%20-%20Teoria.md#7-buscar-en-arreglos-y-objetos)
- [Comparar dos campos con $expr](../../Guia%20de%20estudio%20-%20Teoria.md#8-comparar-dos-campos-con-expr)

[Volver a los trabajos](../README.md)
