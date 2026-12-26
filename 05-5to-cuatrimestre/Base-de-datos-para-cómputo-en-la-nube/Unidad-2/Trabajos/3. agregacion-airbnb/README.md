# Agregación: Airbnb

Nueve preguntas sobre propiedades en renta: reseñas, camas, países y coordenadas.

## Objetivo

| Requisito | Estado |
|---|---|
| 1. Propiedades cuya última reseña es de 2019 | No cumple |
| 2. Reseñas que contienen la palabra *good* | Cumple parcialmente |
| 3. Primera reseña de la propiedad 10059244 | No cumple |
| 4. Mínimo de noches igual al máximo | Cumple |
| 5. Tipos de cama | Cumple |
| 6. Propiedades por tipo | Cumple |
| 7. Propiedades por país | Cumple |
| 8. Nombre y coordenadas para un mapa | Cumple parcialmente |
| 9. Países con propiedades donde no se fuma | Cumple |

## Cómo funciona

La colección es `sample_airbnb.listingsAndReviews`. Cada propiedad guarda sus reseñas en un arreglo, por eso varias consultas empiezan con `$unwind`.

| Pregunta | Resultado correcto |
|---|---|
| 1 | 2,263 propiedades |
| 2 | 19,053 reseñas, sin distinguir mayúsculas |
| 3 | Ninguna: esa propiedad no tiene reseñas |
| 4 | 31 propiedades |
| 5 | `Airbed`, `Couch`, `Futon`, `Pull-out Sofa` y `Real Bed` |
| 6 | 36 tipos. El más común es *Apartment*, con 3,626 |
| 7 | 9 países. El que más tiene es Estados Unidos, con 1,222 |
| 9 | Los 9 países |

## Ejecución

1. Carga las [bases de ejemplo](../../../README.md#datos-de-ejemplo).
2. Copia cada consulta de [agregacion-airbnb.js](agregacion-airbnb.js) en `mongosh`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las agrupaciones son correctas. El año de la pregunta 1 está recorrido y la 3 usa otra propiedad.
**Comprobado con:** ejecución en MongoDB 8.0.17, con las consultas corregidas al lado.

### Lo que está bien

- Usa `$unwind` para trabajar con cada reseña por separado.
- Cambia los nombres de los campos para que el resultado se entienda.
- Compara dos campos del mismo documento con `$expr`.

### Errores y cómo corregirlos

> **El año empieza el 31 de enero.** [agregacion-airbnb.js](agregacion-airbnb.js), líneas 9 y 10.
> **Por qué está mal:** deja fuera casi todo enero de 2019. Cuenta 1,535 en lugar de 2,263.
> **Cómo mejorarlo:** del 1 de enero de 2019 al 1 de enero de 2020, sin incluir el último:
>
> ```javascript
> { $match: { last_review: { $gte: ISODate("2019-01-01"), $lt: ISODate("2020-01-01") } } }
> ```

> **Consulta otra propiedad.** [agregacion-airbnb.js](agregacion-airbnb.js), línea 28.
> **Por qué está mal:** el enunciado pide `10059244` y el filtro busca `1003530`. La propiedad pedida existe, pero no tiene reseñas, así que la respuesta correcta es un resultado vacío.
> **Cómo mejorarlo:** usar el identificador pedido y anotar que no hay reseñas. Si la consulta no devuelve nada, primero se revisa el dato:
>
> ```javascript
> db.listingsAndReviews.find({ _id: "10059244" }, { name: 1, number_of_reviews: 1 })
> ```

> **Agrupa las coordenadas por nombre.** [agregacion-airbnb.js](agregacion-airbnb.js), líneas 75 a 93.
> **Por qué está mal:** hay 9 nombres repetidos entre 26 propiedades. Al agrupar por nombre se juntan y se pierden 17. Los campos `x_coordinate` y `y_coordinate` tampoco dicen cuál es la longitud.
> **Cómo mejorarlo:** leer cada posición del arreglo, sin separar ni agrupar. En GeoJSON primero va la longitud:
>
> ```javascript
> db.listingsAndReviews.aggregate([
>     { $project: {
>         name: 1,
>         longitud: { $arrayElemAt: ["$address.location.coordinates", 0] },
>         latitud: { $arrayElemAt: ["$address.location.coordinates", 1] }
>     } }
> ])
> ```

> **Ordena por un campo que ya ocultó.** [agregacion-airbnb.js](agregacion-airbnb.js), líneas 71 y 72.
> **Por qué está mal:** `$project` quita `_id` y después `$sort` intenta usarlo. No marca error, pero no ordena.
> **Cómo mejorarlo:** poner `$sort` antes de `$project`.

### Mejoras opcionales

- En la pregunta 2, agregar `$options: "i"`. Sin él faltan las que empiezan con «Good»: encuentra 16,665.
- En la 6 filtra por `bed_type`, que no tiene relación con la pregunta. No cambia el resultado porque todas lo tienen.
- En la 9, «no tiene *Smoking allowed*» no asegura que esté prohibido fumar. Convendría aclararlo.

## Conceptos para repasar

- [Separar arreglos con $unwind](../../Guia%20de%20estudio%20-%20Teoria.md#4-separar-arreglos-con-unwind)
- [Etapas principales](../../Guia%20de%20estudio%20-%20Teoria.md#2-etapas-principales)

[Volver a los trabajos](../README.md)
