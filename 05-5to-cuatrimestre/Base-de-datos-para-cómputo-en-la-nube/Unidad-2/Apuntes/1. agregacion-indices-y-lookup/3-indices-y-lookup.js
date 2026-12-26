// INDICES: se crean sobre los campos que mas se usan para buscar
use pokedex

db.pokemon.getIndexes() // siempre existe el de _id

// Indice simple: 1 es orden ascendente, -1 descendente
db.pokemon.createIndex({ "name.english": 1 })

// Indice compuesto: sirve para buscar por nombre, o por nombre y especie
db.pokemon.createIndex({ "name.english": 1, species: 1 })

// Cuantos documentos revisa una consulta
db.pokemon.find({ "name.english": "Pikachu" }).explain("executionStats").executionStats.totalDocsExamined

// Borrar un indice por su nombre
db.pokemon.dropIndex("name.english_1")

// Borrar todos, menos el de _id
db.pokemon.getIndexes().forEach(indice => {
    if (indice.name !== "_id_") db.pokemon.dropIndex(indice.name)
})
// Lo mismo en una linea
db.pokemon.dropIndexes()


// $lookup: une dos colecciones, como JOIN
// SELECT * FROM customers c LEFT JOIN accounts a ON c.accounts = a.account_id
use sample_analytics

db.customers.aggregate([
    { $unwind: "$accounts" }, // cada cliente tiene un arreglo de cuentas
    {
        $lookup: {
            from: "accounts",           // coleccion que se une
            localField: "accounts",     // campo de la coleccion actual
            foreignField: "account_id", // campo de la otra coleccion
            as: "cuenta"                // arreglo nuevo con lo que se encontro
        }
    },
    { $limit: 2 }
])

// Limite de credito total de cada cliente
db.customers.aggregate([
    { $unwind: "$accounts" },
    {
        $lookup: {
            from: "accounts",
            localField: "accounts",
            foreignField: "account_id",
            as: "cuenta"
        }
    },
    { $unwind: "$cuenta" },
    { $group: { _id: "$_id", nombre: { $first: "$name" }, limite: { $sum: "$cuenta.limit" } } },
    { $sort: { limite: -1 } },
    { $limit: 5 }
])
