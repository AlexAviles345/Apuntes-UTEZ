# Agregación: películas

Cinco preguntas sobre una colección de películas, resueltas con `aggregate`. Las preguntas 1 a 5 se hicieron en clase y están en los [apuntes](../../Apuntes/1.%20agregacion-indices-y-lookup/README.md).

## Objetivo

| Requisito | Estado |
|---|---|
| 6. Películas con más de 5 escritores | Cumple |
| 7. Promedio de valoración por clasificación | Cumple parcialmente |
| 8. Películas con *cartoon* en su descripción | Cumple parcialmente |
| 9. Clasificación con mejor valoración | No cumple |
| 10. Segunda y tercera película mejor valoradas en IMDb | No cumple |

## Cómo funciona

La colección es `sample_mflix.movies`, con 21,349 películas.

| Pregunta | Etapas | Resultado correcto |
|---|---|---|
| 6 | `$match`, `$project` | 825 películas |
| 7 | `$match`, `$group`, `$project` | 16 clasificaciones |
| 8 | `$match`, `$project` | 35 películas |
| 9 | `$match`, `$group`, `$sort`, `$limit` | `OPEN`, con 4.2. Solo tiene una película |
| 10 | `$match`, `$sort`, `$skip`, `$limit` | *Planet Earth* con 9.5 y, con 9.4, un empate entre *The Civil War* y *A Brave Heart: The Lizzie Velasquez Story* |

## Ejecución

1. Carga las [bases de ejemplo](../../../README.md#datos-de-ejemplo).
2. Copia cada consulta de [agregacion-peliculas.js](agregacion-peliculas.js) en `mongosh`. La pregunta 9 marca error.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El planteamiento de cada consulta es correcto. Una no se ejecuta y otra devuelve películas sin valoración.
**Comprobado con:** ejecución en MongoDB 8.0.17, con las consultas corregidas al lado.

### Lo que está bien

- Filtra antes de agrupar.
- Escribe primero la consulta en SQL para pensar la agrupación.
- Revisa que `writers` exista antes de medirlo con `$size`, que falla si no es un arreglo.

### Errores y cómo corregirlos

> **Repite la misma clave en el filtro.** [agregacion-peliculas.js](agregacion-peliculas.js), líneas 6, 14, 27 y 36.
> **Por qué está mal:** en `{ $ne: "", $ne: null }` hay dos claves iguales y JavaScript conserva solo la última. Los textos vacíos no se filtran. En la pregunta 10 hay 61 películas con valoración `""`, y al ordenar de mayor a menor los textos quedan antes que los números. Devuelve dos películas sin valoración.
> **Cómo mejorarlo:** pedir que sea un número:
>
> ```javascript
> db.movies.aggregate([
>     { $match: { "imdb.rating": { $type: "number" } } },
>     { $sort: { "imdb.rating": -1 } },
>     { $skip: 1 },
>     { $limit: 2 },
>     { $project: { _id: 0, title: 1, "imdb.rating": 1 } }
> ])
> ```
>
> Para textos se usa `{ $nin: ["", null] }`.

> **Mezcla incluir y excluir campos.** [agregacion-peliculas.js](agregacion-peliculas.js), línea 30.
> **Por qué está mal:** `{ clasificacion: "$_id", promedio: 0 }` marca `Cannot do exclusion on field promedio in inclusion projection`. Solo `_id: 0` se puede combinar.
> **Cómo mejorarlo:** quitar `promedio: 0`. Lo que no se menciona no aparece.

> **Cuenta dos veces la misma clasificación.** [agregacion-peliculas.js](agregacion-peliculas.js), línea 15.
> **Por qué está mal:** en la pregunta 7 agrupa por `$rated` tal como está. «Approved» y «APPROVED» quedan separadas.
> **Cómo mejorarlo:** `{ $toUpper: "$rated" }`, como en la pregunta 9.

### Mejoras opcionales

- Agregar `$options: "i"` en la pregunta 8. Sin él faltaba una película con «Cartoon».
- Escribir las etapas dentro de un arreglo: `aggregate([ ... ])`. Es la forma que aceptan todos los lenguajes.
- Mostrar cuántas películas tiene cada grupo. Un promedio de una sola película dice poco.

## Conceptos para repasar

- [Agrupar con $group](../../Guia%20de%20estudio%20-%20Teoria.md#3-agrupar-con-group)
- [Errores frecuentes](../../Guia%20de%20estudio%20-%20Teoria.md#10-errores-frecuentes)

[Volver a los trabajos](../README.md)
