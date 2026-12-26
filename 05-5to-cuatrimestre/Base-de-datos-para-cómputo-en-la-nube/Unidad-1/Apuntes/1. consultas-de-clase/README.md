# Consultas de clase

Consultas vistas en clase, con comentarios. Usan las bases de ejemplo de MongoDB y una propia llamada `agencia`.

| Archivo | Qué contiene | Base |
|---|---|---|
| [1-bases-y-colecciones.js](1-bases-y-colecciones.js) | Cambiar de base, crear una colección, insertar y consultar | `sample_mflix`, `agencia` |
| [2-operadores-y-patrones.js](2-operadores-y-patrones.js) | Comparar, combinar condiciones, buscar texto y arreglos | `sample_mflix`, `sample_training` |
| [3-actualizar-y-borrar.js](3-actualizar-y-borrar.js) | `$expr`, `$exists` y todos los operadores para cambiar documentos | `sample_training`, `sample_mflix`, `agencia` |
| [4-cursores.js](4-cursores.js) | `distinct`, conversión de texto a número y cursores | `sample_airbnb` |

## Ejecución

1. Carga las [bases de ejemplo](../../../README.md#datos-de-ejemplo).
2. Copia las consultas en `mongosh`, en orden.

Todas se ejecutaron en MongoDB 8.0.17. Algunos resultados para comparar:

| Consulta | Resultado |
|---|---|
| Películas de 1990 | 225 |
| De 1990 y con más de 100 minutos | 120 |
| De 1990 **o** 2000, con `$in` | 806 |
| De 1990 **a** 2000, con `$gte` y `$lte` | 4,139 |
| Con idioma español | 1,600 |
| Solo en español | 518 |
| En español y francés | 228 |
| Viajes que terminan donde empezaron | 316 |

## Qué observar

- `$in` no es un rango. Busca los valores exactos de la lista.
- `languages: "Spanish"` encuentra el valor dentro del arreglo. `languages: ["Spanish"]` exige que sea el único.
- `{ poster: null }` también encuentra los documentos que tienen el campo con valor `null`. `{ poster: { $exists: false } }` solo los que no lo tienen.
- `$set` con `""` deja el campo vacío. `$unset` lo elimina.
- En `$pop`, `1` quita el último y `-1` el primero.

[Teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](../../Trabajos/README.md) · [Volver a la materia](../../../README.md)
