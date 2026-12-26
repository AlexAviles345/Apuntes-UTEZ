// Ejercicio 1: Insertar sitios turísticos
// 1. Crea una base de datos llamada turismo.
use turismo

// 2. Carga los datos de los 20 lugares turísticos en el archivo lugares.json
db.lugares.insertMany([
    {
        "nombre": "Taj Mahal",
        "pais": "India",
        "ubicacion": { "ciudad": "Agra", "coordenadas": { "lat": 27.1751, "lng": 78.0421 } },
        "descripcion": "Una de las maravillas del mundo, conocido por su impresionante arquitectura.",
        "categorias": ["Patrimonio Mundial", "Histórico", "Cultural"],
        "valoraciones": [5, 4, 5, 5, 4],
        "actividades": ["Fotografía", "Tours guiados"],
        "informacion": { "horario": "06:00 - 19:00", "costo": { "moneda": "INR", "precio": 1100 } }
    },
    {
        "nombre": "Gran Muralla China",
        "pais": "China",
        "ubicacion": { "ciudad": "Pekín", "coordenadas": { "lat": 40.4319, "lng": 116.5704 } },
        "descripcion": "Una obra maestra de la ingeniería, que abarca miles de kilómetros.",
        "categorias": ["Patrimonio Mundial", "Histórico"],
        "valoraciones": [5, 5, 4, 5, 5],
        "actividades": ["Senderismo", "Fotografía"],
        "informacion": { "horario": "07:00 - 17:00", "costo": { "moneda": "CNY", "precio": 60 } }
    },
    {
        "nombre": "Machu Picchu",
        "pais": "Perú",
        "ubicacion": { "ciudad": "Cusco", "coordenadas": { "lat": -13.1631, "lng": -72.5450 } },
        "descripcion": "Ciudadela inca en las montañas de los Andes.",
        "categorias": ["Patrimonio Mundial", "Cultural", "Aventura"],
        "valoraciones": [5, 4, 5, 4, 5],
        "actividades": ["Caminatas", "Tours guiados"],
        "informacion": { "horario": "06:00 - 16:00", "costo": { "moneda": "PEN", "precio": 200 } }
    },
    {
        "nombre": "Torre Eiffel",
        "pais": "Francia",
        "ubicacion": { "ciudad": "París", "coordenadas": { "lat": 48.8584, "lng": 2.2945 } },
        "descripcion": "Icono de París y una obra maestra de la ingeniería.",
        "categorias": ["Cultural", "Arquitectónico"],
        "valoraciones": [5, 4, 4, 5, 5],
        "actividades": ["Fotografía", "Observación de vistas"],
        "informacion": { "horario": "09:30 - 23:45", "costo": { "moneda": "EUR", "precio": 25 } }
    },
    {
        "nombre": "Coliseo Romano",
        "pais": "Italia",
        "ubicacion": { "ciudad": "Roma", "coordenadas": { "lat": 41.8902, "lng": 12.4922 } },
        "descripcion": "Anfiteatro histórico en el corazón de Roma.",
        "categorias": ["Histórico", "Cultural"],
        "valoraciones": [5, 5, 5, 4, 4],
        "actividades": ["Tours guiados", "Fotografía"],
        "informacion": { "horario": "08:30 - 19:00", "costo": { "moneda": "EUR", "precio": 16 } }
    },
    {
        "nombre": "Pirámides de Giza",
        "pais": "Egipto",
        "ubicacion": { "ciudad": "El Cairo", "coordenadas": { "lat": 29.9792, "lng": 31.1342 } },
        "descripcion": "La única maravilla del mundo antiguo que aún existe.",
        "categorias": ["Histórico", "Cultural", "Aventura"],
        "valoraciones": [5, 4, 4, 5, 5],
        "actividades": ["Caminatas", "Paseos en camello"],
        "informacion": { "horario": "08:00 - 17:00", "costo": { "moneda": "EGP", "precio": 200 } }
    },
    {
        "nombre": "Cristo Redentor",
        "pais": "Brasil",
        "ubicacion": { "ciudad": "Río de Janeiro", "coordenadas": { "lat": -22.9519, "lng": -43.2105 } },
        "descripcion": "Estatua icónica en la cima del cerro del Corcovado.",
        "categorias": ["Cultural", "Religioso"],
        "valoraciones": [5, 4, 5, 5, 4],
        "actividades": ["Fotografía", "Tours guiados"],
        "informacion": { "horario": "08:00 - 19:00", "costo": { "moneda": "BRL", "precio": 40 } }
    },
    {
        "nombre": "Estatua de la Libertad",
        "pais": "Estados Unidos",
        "ubicacion": { "ciudad": "Nueva York", "coordenadas": { "lat": 40.6892, "lng": -74.0445 } },
        "descripcion": "Símbolo de libertad y democracia.",
        "categorias": ["Cultural", "Histórico"],
        "valoraciones": [4, 4, 5, 5, 4],
        "actividades": ["Tours en barco", "Fotografía"],
        "informacion": { "horario": "08:30 - 16:00", "costo": { "moneda": "USD", "precio": 25 } }
    },
    {
        "nombre": "Cataratas del Niágara",
        "pais": "Canadá",
        "ubicacion": { "ciudad": "Ontario", "coordenadas": { "lat": 43.0962, "lng": -79.0377 } },
        "descripcion": "Impresionantes cascadas en la frontera entre Canadá y EE. UU.",
        "categorias": ["Natural", "Aventura"],
        "valoraciones": [5, 5, 4, 4, 5],
        "actividades": ["Paseos en bote", "Fotografía"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "CAD", "precio": 0 } }
    },
    {
        "nombre": "Monte Fuji",
        "pais": "Japón",
        "ubicacion": { "ciudad": "Shizuoka", "coordenadas": { "lat": 35.3606, "lng": 138.7274 } },
        "descripcion": "El pico más alto de Japón, famoso por su simetría.",
        "categorias": ["Natural", "Aventura", "Cultural"],
        "valoraciones": [5, 4, 5, 4, 4],
        "actividades": ["Senderismo", "Fotografía"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "JPY", "precio": 0 } }
    },
    {
        "nombre": "Gran Cañón",
        "pais": "Estados Unidos",
        "ubicacion": { "ciudad": "Arizona", "coordenadas": { "lat": 36.0544, "lng": -112.1401 } },
        "descripcion": "Un impresionante desfiladero esculpido por el río Colorado.",
        "categorias": ["Natural", "Aventura"],
        "valoraciones": [5, 5, 4, 5, 4],
        "actividades": ["Senderismo", "Rafting", "Observación"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "USD", "precio": 35 } }
    },
    {
        "nombre": "Fiordos Noruegos",
        "pais": "Noruega",
        "ubicacion": { "ciudad": "Varios", "coordenadas": { "lat": 60.3913, "lng": 5.3221 } },
        "descripcion": "Impresionantes entradas de mar entre montañas escarpadas.",
        "categorias": ["Natural", "Paisaje"],
        "valoraciones": [5, 4, 5, 5, 5],
        "actividades": ["Cruceros", "Kayak", "Senderismo"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "NOK", "precio": 0 } }
    },
    {
        "nombre": "Acrópolis de Atenas",
        "pais": "Grecia",
        "ubicacion": { "ciudad": "Atenas", "coordenadas": { "lat": 37.9715, "lng": 23.7263 } },
        "descripcion": "Antigua ciudadela con templos emblemáticos como el Partenón.",
        "categorias": ["Histórico", "Cultural"],
        "valoraciones": [5, 4, 4, 5, 4],
        "actividades": ["Tours guiados", "Fotografía"],
        "informacion": { "horario": "08:00 - 20:00", "costo": { "moneda": "EUR", "precio": 20 } }
    },
    {
        "nombre": "Bora Bora",
        "pais": "Polinesia Francesa",
        "ubicacion": { "ciudad": "Bora Bora", "coordenadas": { "lat": -16.5500, "lng": -151.7422 } },
        "descripcion": "Isla paradisíaca con aguas cristalinas y bungalows sobre el agua.",
        "categorias": ["Playa", "Relax", "Lujo"],
        "valoraciones": [5, 5, 5, 5, 5],
        "actividades": ["Snorkel", "Buceo", "Relax"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "XPF", "precio": 0 } }
    },
    {
        "nombre": "Selva Amazónica",
        "pais": "Brasil, Perú, etc.",
        "ubicacion": { "ciudad": "Varios", "coordenadas": { "lat": -3.4653, "lng": -62.2159 } },
        "descripcion": "El bosque tropical más grande del mundo, con una biodiversidad increíble.",
        "categorias": ["Natural", "Aventura", "Ecoturismo"],
        "valoraciones": [4, 5, 4, 4, 5],
        "actividades": ["Excursiones en la selva", "Observación de fauna"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "Varios", "precio": 0 } }
    },
    {
        "nombre": "Angkor Wat",
        "pais": "Camboya",
        "ubicacion": { "ciudad": "Siem Reap", "coordenadas": { "lat": 13.4125, "lng": 103.8670 } },
        "descripcion": "Impresionante complejo de templos en Camboya.",
        "categorias": ["Histórico", "Cultural", "Arquitectura"],
        "valoraciones": [5, 4, 5, 5, 4],
        "actividades": ["Exploración de templos", "Fotografía"],
        "informacion": { "horario": "05:00 - 18:00", "costo": { "moneda": "USD", "precio": 37 } }
    },
    {
        "nombre": "Islas Galápagos",
        "pais": "Ecuador",
        "ubicacion": { "ciudad": "Archipiélago", "coordenadas": { "lat": -0.7292, "lng": -90.3183 } },
        "descripcion": "Archipiélago volcánico con fauna única en el mundo.",
        "categorias": ["Natural", "Fauna", "Investigación"],
        "valoraciones": [5, 5, 4, 5, 5],
        "actividades": ["Buceo", "Snorkel", "Observación de fauna"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "USD", "precio": 100 } }
    },
    {
        "nombre": "Petra",
        "pais": "Jordania",
        "ubicacion": { "ciudad": "Ma'an", "coordenadas": { "lat": 30.3285, "lng": 35.4444 } },
        "descripcion": "Ciudad antigua excavada en los acantilados de arenisca.",
        "categorias": ["Histórico", "Arqueológico"],
        "valoraciones": [5, 4, 5, 4, 5],
        "actividades": ["Senderismo", "Paseos a caballo", "Fotografía"],
        "informacion": { "horario": "06:00 - 18:00", "costo": { "moneda": "JOD", "precio": 50 } }
    },
    {
        "nombre": "Santuario de Fushimi Inari-taisha",
        "pais": "Japón",
        "ubicacion": { "ciudad": "Kioto", "coordenadas": { "lat": 34.9667, "lng": 135.7725 } },
        "descripcion": "Famoso por sus miles de puertas torii rojas.",
        "categorias": ["Cultural", "Religioso", "Fotografía"],
        "valoraciones": [4, 5, 4, 4, 5],
        "actividades": ["Senderismo", "Fotografía"],
        "informacion": { "horario": "24 horas", "costo": { "moneda": "JPY", "precio": 0 } }
    },
    {
        "nombre": "Cuevas de Waitomo",
        "pais": "Nueva Zelanda",
        "ubicacion": { "ciudad": "Waitomo", "coordenadas": { "lat": -38.2583, "lng": 175.1000 } },
        "descripcion": "Cuevas con bioluminiscencia de gusanos de luz.",
        "categorias": ["Natural", "Aventura"],
        "valoraciones": [5, 4, 4, 5, 4],
        "actividades": ["Paseos en bote", "Espeleología"],
        "informacion": { "horario": "09:00 - 17:00", "costo": { "moneda": "NZD", "precio": 55 } }
    }
])


db.lugares.find({})
// Ejercicio 2: Uso de operadores complejos
// 1. Encuentra sitios turísticos con valoraciones promedio superiores a 4.5.
db.lugares.find({
    $expr: { $gt: [ { $avg: "$valoraciones" } , 4.5 ] }
 }, { _id: 0, nombre: 1, promedio: { $avg: "$valoraciones" } })



// 2. Encuentra sitios que ofrezcan la actividad "Fotografía".
db.lugares.find(
    { actividades: "Fotografía" },
    { _id: 0, nombre: 1 }
)

// 3. Encuentra sitios ubicados en una ciudad que comience con "P".
db.lugares.find(
    { nombre: { $regex: "^[Pp]" } },
    { _id: 0, nombre: 1 }
)

// 4. Encuentra sitios con al menos las categorías "Histórico" y "Cultural".
db.lugares.find(
    { categorias: { $all: ["Histórico", "Cultural"] } },
    { _id: 0, nombre: 1 }
)


// 5. Utiliza un cursor para obtener la cantidad máxima de valoraciones de un sitio.
const cursor = db.lugares.find( { nombre: "Torre Eiffel" }, { valoraciones: 1, _id: 0 } ).toArray()
print(cursor[0].valoraciones.length)

// 6. ¿Qué lugares turísticos describen su costo de admisión en dolares?
db.lugares.find(
    { "informacion.costo.moneda": "USD" },
    { _id: 0, nombre: 1 }
 )

// 7. ¿Qué lugares turísticos se encuentran entre latitud 30 y 35?
db.lugares.find( {
    $and: [
        { "ubicacion.coordenadas.lat": { $gte: 30 }},
        { "ubicacion.coordenadas.lat": { $lte: 35 }}
     ]
}, { _id: 0, nombre: 1 } )

// 8. ¿Cuál es el promedio de las valoraciones de cada lugar turístico?
db.lugares.find( {  }, { nombre: 1,  promedio: { $avg: "$valoraciones" }, _id: 0 } )

// 9. Encuentra sitios turísticos con la palabra mundo en su descripcion.
db.lugares.find( { descripcion: { $regex: "[Mm][Uu][Nn][Dd][Oo]" } } )



db.lugares.find({})
// Ejercicio 3: Modificación de documentos
// 1. Incrementa el precio de entrada de todos los sitios turísticos en un 10%.
db.lugares.updateMany( { }, { $mul: { "informacion.costo.precio": 1.10 } } )

// 2. Agrega la categoría "Familiar" a todos los sitios que no la tengan.
db.lugares.updateMany( { categorias: { $ne: "Familiar" } }, { $push: { categorias: "Familiar" } } )

// 3. Elimina la última valoración de los sitios turísticos con más de 5 valoraciones.
const cursor = db.lugares.find( { }, { valoraciones: 1, _id: 0 } ).toArray()
print(cursor[0].valoraciones.length)
cursor.forEach( (item) => {
    if( item.valoraciones.length >= 5 ){
        db.lugares.deleteOne( { _id: item._id } )
    }
} )

db.lugares.find({})
// Ejercicio 4: Eliminación de documentos
// 1. Elimina los sitios turísticos cuyo precio de entrada sea superior a 100.
db.lugares.deleteMany({ "informacion.costo.precio": { $gt: 100 } })

// 2. Elimina todos los sitios turísticos sin una descripción.
db.lugares.deleteMany( {
    $or: [
        { descripcion: "" },
        { descripcion: { $exists: false } }
     ]
} )

// Desafíos adicionales
// 1. Agrega un nuevo atributo "reseñas" que contenga un arreglo de objetos, cada
// uno con los campos "autor", "comentario" y "fecha".
db.lugares.updateMany( { },
    { $set:
        { reseñas: [{autor: "", comentario: "", fecha: "" }] }
    }
)

// 2. Crea una consulta que devuelva los sitios con reseñas hechas después de una
// fecha específica. Esta consulta no funcionara a menos que introduzcas datos
// para la prueba.
