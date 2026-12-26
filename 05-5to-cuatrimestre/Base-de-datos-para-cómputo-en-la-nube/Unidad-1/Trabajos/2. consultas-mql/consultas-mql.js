use sample_airbnb
db.listingsAndReviews.find({ })

// Nombre de propiedades que cuentan con Wifi y Aire acondicionado
db.listingsAndReviews.find({
    amenities: { $all: ["Internet", "Wifi"] }
})

// Propiedades que permiten una estadia entre 50 y 80 noches
db.listingsAndReviews.find({
    $and: [
        { minimum_nights: { $regex: "^([5-7][0-9]|80)$" } },
        { maximum_nights: { $regex: "^([5-7][0-9]|80)$"  } }
    ]
})

// Propiedades que cuenten con la palabra calm en la descripcion de su vecindario
db.listingsAndReviews.find({
    description: { $regex: "calm" }
})

// Propiedad con la mayor cantidad de reviews
db.listingsAndReviews.find({}).sort({ number_of_reviews: -1 }).limit(1)

// Cuántos tipos distintos de propiedades existen?
db.listingsAndReviews.distinct("property_type").length


// Qué tipos de habitaciones existen?
db.listingsAndReviews.distinct("room_type")
// db.NAME_DATABASE.distinct("Nombre de columna que se no se va a repetir")


// Propiedades sin precio mensual
db.listingsAndReviews.find({
    monthly_price: { $exists: false }
})

// Propiedades ubicadas en Brazil
db.listingsAndReviews.find({
    "address.country": "Brazil"
})
