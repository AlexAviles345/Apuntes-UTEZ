use sample_mflix
db.movies.find()

// 6. Nombre de las peliculas con más de 5 escritores (writers)
db.movies.aggregate(
    { $match: { writers: { $exists: true, $ne: [], $ne: null} } },
    { $match: { $expr: { $gt: [ { $size: "$writers" }, 5 ] } } },
    { $project: { title: 1 } }
)

// 7. Promedio del rating de peliculas (tomatoes, viewer, rating) por clasificacion (rated)
// SELECT rated. AVG(tomatoes.viewer.rating) as promedio  FROM movies GROUP BY rated
db.movies.aggregate(
    { $match: { rated: { $ne: "", $ne: null, $exists: true } } },
    { $group: { _id: "$rated", promedio: { $avg: "$tomatoes.viewer.rating" } } },
    { $project: { clasificacion: "$_id", _id: 0, promedio: 1 } }
)

// 8. Nombre de peliculas con la palabra cartoon en su descripcion (fullplot)
db.movies.aggregate(
    { $match: { fullplot: { $regex: "cartoon" } } },
    { $project: { title: 1, _id: 0 } }
)

// 9. Nombre de la clasificacion de peliculas (rated) con mayor rating
db.movies.aggregate(
    { $match: { rated: { $ne: "", $ne: null, $exists: true } } },
    { $group: { _id: { $toUpper: "$rated" }, promedio: { $avg: "$tomatoes.viewer.rating" } } },
    { $sort: { promedio: -1 } },
    { $project: { clasificacion: "$_id", _id: 0, promedio: 0 } },
    { $limit: 1 }
)

// 10. Nombre de la segunda y tercera peliculas con mayor rating de imdb (imdb, rating)
db.movies.aggregate(
    { $match: { "imdb.rating": { $ne: "", $ne: null, $exists: true } } },
    { $sort: { "imdb.rating": -1 } },
    { $skip: 1 },
    { $limit: 2 },
    { $project: { _id: 0, title: 1 } }
)


