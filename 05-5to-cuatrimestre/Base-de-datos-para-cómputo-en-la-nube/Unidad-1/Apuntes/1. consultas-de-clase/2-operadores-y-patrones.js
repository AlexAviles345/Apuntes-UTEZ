use sample_mflix

show collections  // Muestra las colecciones
// Peliculas que se estrenaron en 1990
db.movies.find({
    year: 1990
})  // Muestra los datos de la coleccion de movies; find = select en sql

// $gt >, $lt <, $gte >=, $lte <=, $ne !=, $eq ==
// $in: cualquiera de la lista, $nin: ninguno de la lista
// Peliculas que se estrenaron despues de 1990
db.movies.find({
    year: { $gt: 1990 }
})

// $and AND, $or OR, $not NOT
// Peliculas que se estrenaron en 1990 cuya duracion es mayor a 100 minutos
db.movies.find({
    $and: [
        { year: { $eq: 1990 } },
        { runtime: { $gt: 100 } }
    ]
}) //.count() lo que hace es contar el numero de registros

// Solo usar esta sintaxis cuando son atributos de valor simple
db.movies.find({
    year: { $eq: 1990 },
    runtime: { $gt: 100 }
})

// Peliculas que se estrenaron en 1990 o en 2000 ($in no es un rango)
db.movies.find({
    year: { $in: [1990, 2000] }
}).count()

// Peliculas que se estrenaron entre 1990 y 2000
db.movies.find({
    $and: [
        { year: { $gte: 1990 } },
        { year: { $lte: 2000 } }
    ]
})

// Peliculas que no se estrenaron en 1990
db.movies.find({
    year: { $ne: 1990 }
})

db.movies.find({
    year: { $not: { $eq: 1990 } }
})

/* En SQL: LIKE patron
    %      '%no'  Todos los nombres que terminen con no
    _      '____'   Todos los nombres de 4 letras

    $regex   Expresiones regulares
    identificadores   [a-zA-Z][a-zA-Z0-9]*
    *       0, 1 o muchos
    +       al menos 1
    {9}     cantidad exacta

    Casos que serian validados
    a, aa, a1, ksfkljsdfkjsdlkf

    ^       Inicio   ^L
    $       fin      o$
 */

 db.movies.find();
 // Peliculas cuya descripcion contiene la palabra robot
 db.movies.find({
    fullplot: { $regex: "robot"}
 })

 // Nombres de peliculas que empiezan con X
 db.movies.find({
    title: { $regex: "^[Xx]" }
 }, {title: 1, _id: 0}) // El segundo argumento es el seleccion de atributos

db.movies.find()
// Cuales son las peliculas con una valoracion de 8.0
// atributo: { $operador: valor }
// Notacion punto, imdb.rating
 db.movies.find({
    "imdb.rating": { $eq: 8.0 }
 })

 // Peliculas en español
 use sample_mflix
 // Busca Spanish  como elemento de languages, puede tomar mas de uno
 db.movies.find( {
    languages: "Spanish"
 } )

 // Un solo idioma, Spanish
 db.movies.find( {
    languages: ["Spanish"]
 } )

 // Que contengan los idiomas
 db.movies.find( {
    languages: {
        $all: ["Spanish", "French"]
    }
 } )


// Cambiando a otra base de datos
use sample_training
db.companies.find()
// Compañias con oficina en Seattle
// elementMatch, filtra los objetos en un arreglo de objetos
// $elemMatch, atributo: [{ },{ }]
db.companies.find({
    offices: { $elemMatch: { city: "Seattle" } }
})
