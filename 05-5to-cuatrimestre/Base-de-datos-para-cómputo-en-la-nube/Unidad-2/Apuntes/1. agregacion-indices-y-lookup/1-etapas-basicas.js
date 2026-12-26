// Aggregation framework: agrupar, calcular y unir colecciones
// Se usa aggregate en lugar de find. Cada paso se llama etapa (stage):
//   $match   -> filtros              $project -> elegir o crear campos
//   $group   -> GROUP BY             $lookup  -> JOIN
//   $unwind  -> separa un arreglo    $sort, $skip, $limit, $count
// El conjunto de etapas se llama pipeline
use sample_mflix

// Cantidad de peliculas que duran entre 60 y 80 minutos
db.movies.aggregate([
    { $match: { runtime: { $gt: 60, $lt: 80 } } }, // entran todas, salen solo las que cumplen
    { $count: "cantidad" }                         // sale un solo documento
])

// Nombres de esas peliculas, en orden descendente
db.movies.aggregate([
    { $match: { runtime: { $gt: 60, $lt: 80 } } },
    { $project: { title: 1, _id: 0 } },
    { $sort: { title: -1 } }
])

// Distintas clasificaciones de las peliculas
db.movies.distinct("rated")

db.movies.aggregate([
    { $match: { rated: { $nin: ["", null] } } },
    { $group: { _id: { $toUpper: "$rated" } } }, // $toUpper junta "Approved" con "APPROVED"
    { $sort: { _id: 1 } },
    { $project: { clasificacion: "$_id", _id: 0 } } // cambia el nombre del _id que crea $group
])

// Cuantas peliculas existen por cada clasificacion
db.movies.aggregate([
    { $match: { rated: { $nin: ["", null] } } },
    { $group: { _id: { $toUpper: "$rated" }, cantidad: { $sum: 1 } } }, // suma 1 por cada documento
    { $sort: { _id: 1 } },
    { $project: { clasificacion: "$_id", cantidad: 1, _id: 0 } }
])

// Peliculas que han ganado al menos 3 premios
db.movies.aggregate([
    { $match: { "awards.wins": { $gte: 3 } } },
    { $project: { title: 1, _id: 0 } }
])

// Peliculas donde ha actuado Jim Carrey
db.movies.aggregate([
    { $match: { cast: "Jim Carrey" } },
    { $project: { title: 1, _id: 0 } }
])

// $unwind separa un arreglo: crea un documento por cada elemento
//   { nombre: "Alan", pasatiempos: ["Leer", "Correr"] }
// se convierte en
//   { nombre: "Alan", pasatiempos: "Leer" }
//   { nombre: "Alan", pasatiempos: "Correr" }

// Distintos idiomas de las peliculas
db.movies.aggregate([
    { $unwind: "$languages" },
    { $group: { _id: "$languages" } },
    { $sort: { _id: 1 } }
])
