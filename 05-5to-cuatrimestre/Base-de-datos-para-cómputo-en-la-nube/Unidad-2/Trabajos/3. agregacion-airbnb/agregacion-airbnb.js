use sample_airbnb
db.listingsAndReviews.find()

//1. ¿Cuántas propiedades cuentan con una última review en 2019?
db.listingsAndReviews.aggregate(
    { $match: {
        last_review: { $exists: true, $ne: "" },
        $and: [
            { last_review: { $gte: new Date("2019-01-31T00:00:00.000Z") } },
            { last_review: { $lt: new Date("2020-01-31T00:00:00.000Z") } }
            ]
        }
    },
    { $count: "properties_last_review_2019" }
)


//2. ¿Cuántos reviews contienen la palabra "good" en el texto del comentario?
db.listingsAndReviews.aggregate(
    { $unwind: "$reviews" },
    { $match: { "reviews.comments": { $regex: "good" } } },
    { $count: "good_in_comments" }
)


//3. Fecha y nombre de la primer review de la propiedad con _id: 10059244
db.listingsAndReviews.aggregate(
    { $match: { _id: "1003530" } }, // Filtra el id de la propiedad
    { $unwind: "$reviews" }, // Descompone el arreglo de objetos
    { $sort: { "reviews.date": 1 } }, // Ordena en base a la fecha
    { $limit: 1 }, // Muestra solo el primer resultado
    { $project: { fecha: "$reviews.date", nombre: "$reviews.reviewer_name", _id: 0} }
    // Solo projecta la fecha y nombre en nuevas columnas renombradas llamadas fcha y nombre
)


//4. Nombre de propiedades cuyo número mínimo de noches sea igual al número máximo de noches.
db.listingsAndReviews.aggregate(
    { $match: { $expr: { $eq: [ "$maximum_nights", "$minimum_nights" ] } } },
    { $project: { name: 1, _id: 0 } }
)


//5. ¿Cuáles son los distintos tipos de camas con los que cuentan las propiedades?
db.listingsAndReviews.aggregate(
    { $match: { bed_type: { $exists: true } } },
    { $group: { _id: "$bed_type" } }
)


//6. ¿Cuántas propiedades existen por tipo de propiedad?
db.listingsAndReviews.aggregate(
    { $match: { bed_type: { $exists: true } } },
    { $group: { _id: "$property_type", cantidad: { $sum: 1 } } }
)


//7. ¿Cuántas propiedades existen por país?
db.listingsAndReviews.aggregate(
    { $group: { _id: "$address.country", propiedades_cantidad: { $sum: 1 } } },
    { $project: { _id: 0, pais: "$_id", propiedades_cantidad: 1 } }
)


//8. Imagina que tienes un API Rest que recibe como entrada un listado de nombres de propiedad
// y las coordenadas donde se ubican. Como respuesta, el API te devuelve un mapa con un marcador
// colocado en las ubicaciones proporcionadas.
// ¿Qué consulta deberías preparar para alimentar tu API?

db.listingsAndReviews.aggregate(
    { $project: { name: 1, "address.location.coordinates": 1, _id: 0  } },
    { $sort: {_id: 1 } },
)

db.listingsAndReviews.aggregate([
    { $sort: { _id: 1 } },
    { $unwind: "$address.location.coordinates" }, // Descomponer el arreglo con unwind
    {
        $group: { // Se vuelven a agrupar por nombre
            _id: "$name",
            x_coordinate: { $first: "$address.location.coordinates" }, // Cada valor se asigna a un nuevo campo
            y_coordinate: { $last: "$address.location.coordinates" }
        }
    },
    {
        $project: {
            _id: 0,
            name: "$_id",
            x_coordinate: 1,
            y_coordinate: 1
        }
    }
])


//9. ¿En qué paises existen propiedades donde no se admite fumar?
db.listingsAndReviews.aggregate(
    { $match: { amenities: { $nin: [ "Smoking allowed" ] } } },
    { $group: { _id: "$address.country" }  }
)
