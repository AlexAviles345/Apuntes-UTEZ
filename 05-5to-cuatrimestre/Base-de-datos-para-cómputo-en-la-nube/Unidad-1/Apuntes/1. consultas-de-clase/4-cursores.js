use sample_airbnb
db.listingsAndReviews.find({ })

// Nombre de propiedades que cuentan con Wifi y Aire acondicionado
db.listingsAndReviews.find(
    { amenities: { $all: ["Wifi", "Air conditioning"] } }, // Deben estar todos, aunque haya mas
    { name: 1, _id: 0}
)

// Propiedades cuya estadia minima y maxima esta entre 50 y 80 noches
// Las noches estan guardadas como texto: hay que convertirlas con $toInt
db.listingsAndReviews.find({
    $expr: { // Para comparar con una expresion
        $and: [
            { $gte: [ { $toInt: "$minimum_nights"}, 50 ] },
            { $lte: [ { $toInt: "$maximum_nights"}, 80 ] }
        ]
    }
}, { name: 1, _id: 0 }
)

// Propiedades que cuenten con la palabra calm en la descripcion de su vecindario
db.listingsAndReviews.find(
    { "neighborhood_overview": { $regex: "calm" } }, // $options: "i"
    { name: 1, _id: 0 }
)

// Propiedad con la mayor cantidad de reviews
db.listingsAndReviews.find({}, { name: 1, _id: 0 }).sort({ number_of_reviews: -1 }).limit(1)

// Cuántos tipos distintos de propiedades existen?
db.listingsAndReviews.distinct("property_type").length


// Qué tipos de habitaciones existen?
db.listingsAndReviews.distinct("room_type") // DISTINCT quita los valores repetidos


// Propiedades sin precio mensual
db.listingsAndReviews.find(
    { monthly_price: { $exists: false } },
    { name: 1, _id: 0 }
)

// Propiedades ubicadas en Brazil
db.listingsAndReviews.find(
    { "address.country": "Brazil" },
    { name: 1, _id: 0 }
)


// CURSOR
// Sirve para almacenar el resultado de una consulta e iterarlo
// Aqui se pasa al cursor el resultado 
// Se convierte a Array para poder leer los valores
// y obtener el valor maximo de reviews (533)
// Ese valor se encuentra en la posición 0 del cursor
// porque está ordenado descendentemente
const cursor = db.listingsAndReviews.find({},
    {number_of_reviews: 1, _id: 0}
).sort({ number_of_reviews: -1 }).toArray()

print(cursor[0].number_of_reviews)
// Con ese valor se buscan todas las que lo tienen, por si hay empate
db.listingsAndReviews.find(
    { number_of_reviews: cursor[0].number_of_reviews },
    { name: 1, number_of_reviews: 1, _id: 0 }
)
