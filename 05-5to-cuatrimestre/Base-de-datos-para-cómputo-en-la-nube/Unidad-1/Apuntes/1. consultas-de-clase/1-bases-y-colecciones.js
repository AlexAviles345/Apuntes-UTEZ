use sample_mflix

show dbs
// cuando se seleciona una base de datos
// la variable db hace referencia a ella
db.users.find()

// muestra las colecciones de una base de datos
show collections

use agencia
db.createCollection("autos")
db.autos.insertOne(
{modelo:"CX5", marca:"Mazda", color: "Rojo"}
)

db.autos.find()


// Los documentos de una coleccion pueden tener campos distintos

use sample_mflix

show collections // muestra las colecciones que tiene
db.movies.find() // muestra los datos solo de la coleccion de movies (find es SELECT en SQL)

// si quieres filtrar solo las que se crearon en 1990 se pone asi, ese es un filtro
//(consulta del tipo que se estrenaron en 1990)
db.movies.find(
{
year:1990
}
)


// >($gt)    <($lt)    >=($gte)    <=($lte)    !=($ne)    ==($eq)
// Un rango (BETWEEN en SQL) se escribe con $gte y $lte juntos

//peliculas que se estrenaron despues de 1990
db.movies.find({
year:{$gt:1990}
})
