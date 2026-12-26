// Ejercicio 1. Preparar la base de datos y la colección
// 1. Crea y selecciona la base de datos "videojuegos"
use videojuegos

// 2. Crear la colección "juegos"
db.createCollection("juegos")

// 3. Insertar documentos iniciales
db.juegos.insertMany([
    {
        titulo: "The Legend of Zelda: Breath of the Wild",
        desarrollador: "Nintendo",
        plataforma: ["Nintendo Switch", "Wii U"],
        genero: "Aventura",
        precio: 59.99,
        fecha_lanzamiento: ISODate("2017-03-03"),
        calificaciones: [10, 9, 10, 8],
        online: false
    },
    {
        titulo: "God of War",
        desarrollador: "Santa Monica Studio",
        plataforma: ["PlayStation 4", "PlayStation 5"],
        genero: "Acción",
        precio: 49.99,
        fecha_lanzamiento: ISODate("2018-04-20"),
        calificaciones: [10, 9, 10],
        online: false
    },
    {
        titulo: "Minecraft",
        desarrollador: "Mojang Studios",
        plataforma: ["PC", "Xbox", "PlayStation", "Nintendo Switch"],
        genero: "Sandbox",
        precio: 29.99,
        fecha_lanzamiento: ISODate("2011-11-18"),
        calificaciones: [9, 10, 9, 10, 8],
        online: true
    }
])



// Ejercicio 2. Operaciones básicas
// Consultar juegos
// 1. Encuentra todos los juegos disponibles en la colección.
db.juegos.find({ }, { titulo: 1, _id: 0 })

// 2. Encuentra juegos con calificación promedio mayor o igual a 9.5.
const juegosVirtuales = db.juegos.find({ },{ calificaciones: 1 }).toArray() // (NO SIRVE)

for(let i = 0; i < juegosVirtuales.length; i++){
   let puntajes = juegosVirtuales[i].calificaciones
   let promedio = 0;
   for(let f = 0; f < puntajes.length; f++){ // Se acumulan los valores de las calificaciones
       promedio = promedio + puntajes[f]
   }
   if( promedio > 9.5 ){ //Checa que el promedio sea mayor de 9.5
       db.juegos.find( { _id: juegosVirtuales[i]._id }  )
   }

}

db.juegos.find()

// 3. Consulta juegos que pertenezcan al género "Aventura" y muestra únicamente el título y las plataformas.
db.juegos.find({ genero: "Aventura" }, { titulo: 1, plataforma: 1, _id: 0 })




// Insertar documentos
// 1. Agrega un nuevo juego a la colección:
// o Título: "Elden Ring"
// o Desarrollador: "FromSoftware"
// o Plataforma: ["PC", "PlayStation", "Xbox"]
// o Género: "RPG"
// o Precio: 59.99
// o Fecha de lanzamiento: "2022-02-25"
// o Calificaciones: [10, 10, 9, 10]
// o Online: true

db.juegos.insertOne({
    titulo: "Elden Ring",
    desarrollador: "FromSoftware",
    plataforma: ["PC", "PlayStation", "Xbox"],
    genero: "RPG",
    precio: 59.99,
    fecha_lanzamiento: "2022-02-25",
    calificaciones: [10, 10, 9, 10],
    online: true
})



// Actualizar documentos
// 1. Incrementa el precio de los juegos multijugador en línea (online) en un 10%.
db.juegos.updateMany(
    { online: true },
    { $mul: { precio: 1.10 } }
)

// 2. Agrega la plataforma "Steam Deck" al juego "Minecraft" si aún no existe.
db.juegos.updateOne(
    { titulo: "Minecraft", plataforma: { $nin: ["Steam Deck"] } } ,
    { $push: { plataforma: "Steam Deck" } }
)

// Eliminar documentos
// 1. Elimina el juego más caro que no sea multijugador en línea.
db.juegos.deleteOne( {  } )

// Ejercicio 3. Desafíos adicionales
// 1. Encuentra todos los juegos desarrollados por "Nintendo" que no tengan la plataforma "Wii U".
db.juegos.find( { desarrollador: "Nintendo", plataforma: { $nin: ["Wii U"] } }, { titulo: 1, _id: 0 } )

// 2. Incrementa el precio de todos los juegos en un 5%.
db.juegos.updateMany( { }, { $mul: { precio: 1.05 } } )

// 3. Borra todos los juegos con calificación promedio menor a 8.5.
db.juegos.deleteMany(  )

// 4. Inserta un nuevo juego con las siguientes características:
// o Título: "Hollow Knight"
// o Desarrollador: "Team Cherry"
// o Plataforma: ["PC", "Nintendo Switch", "PlayStation", "Xbox"]
// o Género: "Metroidvania"
// o Precio: 14.99
// o Fecha de lanzamiento: "2017-02-24"
// o Calificaciones: [10, 9, 10, 10]
// o Online: false

db.juegos.insertOne({
    titulo: "Hollow Knight",
    desarrollador: "Team Cherry",
    plataforma: ["PC", "Nintendo Switch", "PlayStation", "Xbox"],
    genero: "Metroidvania",
    precio: 14.99,
    fecha_lanzamiento: "2017-02-24",
    calificaciones: [10, 9, 10, 10],
    online: false
})
