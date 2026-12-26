use sample_training
db.trips.find()
// Viajes que iniciaron y terminaron en la misma estacion
// Comparar los valores de dos atributos se utiliza $expr
// Solo en este caso se pone $ para los nombres de las columnas
db.trips.find({
    $expr: {
        $eq: ["$start station id", "$end station id"]
    }
}) // .count() para contar cuantos registros da esa consulta

// Nombre de la estación con viajes que inician y terminan en ella
db.trips.find({
    $expr: {
        $eq: ["$start station id", "$end station id"]
    }
}, { "start station name": 1, _id: 0 }).sort( { "start station name": 1 } )  // 1 es ascendente, -1 es descendente
// sort es como el ORDER BY en SQL


use sample_mflix
db.movies.find().count()
// Peliculas de genero romantico
db.movies.find( {
    genres: "Romance"
} )
// Nombre de peliculas sin poster
db.movies.find( {
    poster: null
} ) // Tambien devuelve las que tienen el campo con valor null

db.movies.find( {
    poster: { $exists: false }
})

// Peliculas escritas por Vicente Blasco
db.movies.find( {
    writers: { $regex: "Vicente Blasco" }
}, { title: 1, _id: 0 } )

// Peliculas filmadas en Estados Unidos
db.movies.find( {
    countries: "USA"
} ) //.count()

// Peliculas con rating entre 9.0 y 9.6
db.movies.find( {
    $and: [
        { "imdb.rating": { $gte: 9.0 }},
        { "imdb.rating": { $lte: 9.6 }}
    ]
} ).count()

// $in no sirve para rangos: solo busca 9.0 o 9.6
db.movies.find( {
    "imdb.rating": { $in: [9.0, 9.6] }
} ).count()


use agencia
db.autos.find()
// insertOne, insertMany
// updateOne, updateMany
// deleteOne, deleteMany

db.autos.insertMany([
   {modelo: "Acura NSX", marca: "Honda", color: "Rojo"},
   {modelo: "Dodge Viper", marca: "Mercedes", color: "Gris"},
   {modelo: "Supra", marca: "Toyota", color: "Azul"},
   {modelo: "RAV4", marca: "Toyota", color: "Amarillo"},
   {modelo: "Porsche 993", marca: "Porsche", color: "Naranja"}
])


//1. Filtro
// El identificador se copia del resultado de find(): cambia en cada base
db.autos.deleteOne({
    _id: ObjectId("000000000000000000000000")
})

db.autos.deleteOne({ //Borra solo al primero que encuentre, si se quiere borrar todos tiene que ser deleteMany
    marca: "Porsche"
})

// updateOne, updateMany
// 1. Filtro, 2. Operadores de actualización
db.autos.updateMany(
    { color: "Rojo" },
    { $set: { marca: "Ford" } }
)

db.autos.find()

// $set crea el atributo si el documento no lo tiene
//$set, $unset, $currentDate, $inc, $mul, $rename
db.autos.updateMany({}, { $set: { year: 2005 } })
db.autos.updateOne({ modelo: "Supra" }, { $set: { motor: "V8" } })
db.autos.updateOne({ modelo: "CX5" }, { $set: { motor: "" } }) // Pone un valor vacio

db.autos.updateMany({ }, { $unset: {color: "" } }) // Quita el atributo del objeto

// Renombrar el atributo en todos los objetos
db.autos.updateMany({ }, { $rename: { modelo: "model" } })
db.autos.updateMany({ }, { $rename: { marca: "brand" } })

//$inc, $mul sirven para modificar valores numericos
// Incrementar el año de todos los autos en 2
db.autos.updateMany( {}, { $inc: { year: 2 } }) // Aumenta 2
db.autos.updateMany( {}, { $mul: { year: 1 } }) // Multiplica por el valor indicado

// Añadir un atributo de fecha
db.autos.updateOne(
    { model: "CX5"},
    { $set: { date: ISODate("2025-01-16") } }
)

// Añadir un atributo de fecha (con la fecha del servidor)
db.autos.updateOne(
    { model: "CX5"},
    { $currentDate: { date: true } }
)

// Incrementar el sueldo de todos los trabajadores en 15 %
db.createCollection("empleados")
db.empleados.insertMany([
    { nombre: "Freddy", sueldo: 1000 },
    { nombre: "Salem", sueldo: 500 }
])

db.empleados.updateMany({}, { $mul: { sueldo: 1.15 } })

db.empleados.find()

// PARA MODIFICAR ARREGLOS
//$push, $pop, $pull
db.empleados.updateOne({ nombre: "Freddy" }, { $set: { faltas: [] } }) // Agrega el atributo de arreglos []
db.empleados.updateOne(
    { nombre: "Freddy" },
    { $push: { faltas: ISODate("2025-01-01") } }
) // Agrega un elemento al final del arreglo

db.empleados.updateOne(
    { nombre: "Freddy" },
    { $pop: { faltas: 1 } } // -1 quita el primero y 1 quita el ultimo
)

db.empleados.updateOne(
    { nombre: "Freddy" },
    { $pull: { faltas: { $eq: ISODate("2025-01-09") } } } //Quita por condicion y no por posicion
)

// $push + $each
db.empleados.updateOne(
    { nombre: "Freddy" },
    {
        $push: {
            faltas: {
                $each: [ ISODate("2025-01-09") ], // inserta varios valores
                $sort: 1 // Ordena el arreglo: 1 ascendente, -1 descendente
            }
        }
    }
)

db.empleados.updateOne(
    { nombre: "Freddy" },
    {
        $push: {
            faltas: {
                $each: [ ISODate("2025-01-11") ],
                $position: 0 // Indice donde se inserta: 0 es el inicio
            }
        }
    }
)
