use sample_mflix

// 1. Cantidad de peliculas con mas de un genero
db.movies.aggregate([
    { $match: { genres: { $exists: true } } },
    { $project: { generos: { $size: "$genres" } } }, // $project tambien crea campos
    { $match: { generos: { $gt: 1 } } },
    { $count: "cantidad" }
])

// Lo mismo en una sola etapa
db.movies.aggregate([
    { $match: { genres: { $exists: true }, $expr: { $gt: [{ $size: "$genres" }, 1] } } },
    { $count: "cantidad" }
])

// 2. Nombre de las peliculas que no tienen poster
db.movies.aggregate([
    { $match: { poster: { $exists: false } } },
    { $project: { title: 1, _id: 0 } }
])

// 3. Comentarios que recibieron las peliculas estrenadas entre 1926 y 1931
// SELECT SUM(num_mflix_comments) FROM movies WHERE year BETWEEN 1926 AND 1931
db.movies.aggregate([
    { $match: { year: { $gte: 1926, $lte: 1931 } } },
    { $group: { _id: null, comentarios: { $sum: "$num_mflix_comments" } } }, // null: un solo grupo
    { $project: { _id: 0 } }
])

// 4. Ciudades de California que tienen cines, sin repetir
db.theaters.aggregate([
    { $match: { "location.address.state": "CA" } },
    { $group: { _id: "$location.address.city", cines: { $sum: 1 } } },
    { $sort: { cines: -1 } }
])

// 5. Promedio de la valoracion del publico por clasificacion
// SELECT rated, AVG(rating) FROM movies GROUP BY rated
db.movies.aggregate([
    { $match: { "tomatoes.viewer.rating": { $exists: true }, rated: { $nin: ["", null] } } },
    { $group: { _id: { $toUpper: "$rated" }, promedio: { $avg: "$tomatoes.viewer.rating" } } },
    { $sort: { promedio: -1 } }
])

// 6. Segunda y tercera pelicula con mayor valoracion en IMDb
db.movies.aggregate([
    { $match: { "imdb.rating": { $type: "number" } } }, // hay valoraciones guardadas como ""
    { $sort: { "imdb.rating": -1 } },
    { $skip: 1 },
    { $limit: 2 },
    { $project: { title: 1, "imdb.rating": 1, _id: 0 } }
])
