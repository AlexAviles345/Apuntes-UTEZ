# Agregación, índices y $lookup

Consultas de clase con comentarios. Usan las bases de ejemplo de MongoDB.

| Archivo | Qué contiene | Base |
|---|---|---|
| [1-etapas-basicas.js](1-etapas-basicas.js) | `$match`, `$project`, `$group`, `$sort`, `$count` y `$unwind` | `sample_mflix` |
| [2-ejercicios-de-agregacion.js](2-ejercicios-de-agregacion.js) | Seis ejercicios resueltos | `sample_mflix` |
| [3-indices-y-lookup.js](3-indices-y-lookup.js) | Crear, comprobar y borrar índices. Unir clientes con sus cuentas | `pokedex`, `sample_analytics` |

## Ejecución

1. Carga las [bases de ejemplo](../../../README.md#datos-de-ejemplo). La base `pokedex` se carga como indica el [examen de la Unidad 1](../../../Unidad-1/Examenes/1.%20pokedex/README.md#ejecución).
2. Copia las consultas en `mongosh`.

Todas se ejecutaron en MongoDB 8.0.17. Algunos resultados para comparar:

| Consulta | Resultado |
|---|---|
| Películas de entre 60 y 80 minutos, sin los extremos | 911 |
| Con los extremos | 1,241 |
| Películas con al menos 3 premios | 7,967 |
| Películas con Jim Carrey | 27 |
| Idiomas distintos | 231 |
| Películas con más de un género | 15,345 |
| Comentarios de las películas de 1926 a 1931 | 21 |
| Ciudades de California con cines | 115 ciudades y 169 cines |

## Qué observar

- Al buscar a Pikachu sin índice se revisan los 898 documentos. Con el índice, solo 1.
- En `sample_analytics` hay clientes con el mismo nombre. Por eso el límite de crédito se agrupa por `_id` y no por `name`: agrupar por nombre sumaría a dos personas.
- `rated` tiene «Approved» y «APPROVED». Sin `$toUpper` cuentan como dos clasificaciones.
- `imdb.rating` está guardado como texto vacío en 61 películas. Hay que filtrarlas antes de ordenar.

[Volver a los apuntes](../README.md)
