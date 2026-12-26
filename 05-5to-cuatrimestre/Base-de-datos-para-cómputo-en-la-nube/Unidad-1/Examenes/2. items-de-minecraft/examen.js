//1. Crea una base de datos llamada minecraft, crea una colección llamada items
//y carga los documentos que encontrarás en el archivo items.json.
use minecraft
db.createCollection("items")
db.items.insertMany([])
//2. Crea las consultas necesarias para satisfacer los siguientes enunciados:
//a) Nombre de los ítems cuyo tipo sea "herramienta".
db.items.find({ tipo: "herramienta" }, { nombre: 1, _id: 0 })
//b) ¿Cuántos ítems tienen daño mayor a 5?.
db.items.find({ daño: { $gt: 5 } }).count()
//c) Nombre de los ítems que tienen el encantamiento "Filo".
db.items.find({ "encantamientos.nombre": "Filo" }, { nombre: 1, _id: 0 })
//d) Nombre de los ítems que tienen un nivel de encantamiento mayor o
//igual a 3.
db.items.find({ "encantamientos.nivel": { $gte: 3 } }, { nombre: 1, _id: 0 })
//e) ¿Cuántos ítems tienen una propiedad brilla en true?.
db.items.find({ "propiedades.rompible": false }, { nombre: 1, _id: 0 }).count()
//f) ¿Cuáles son los ítems que son irrompibles?.
db.items.find({ "propiedades.rompible": false }, { nombre: 1, _id: 0 })
//g) ¿Cuántos ítems contienen la palabra "Diamante" (sin importar
//mayúsculas o minúsculas) en su nombre?.
db.items.find({ nombre: { $regex: "Diamante", $options: "i" } }).count()
//h) Encuentra los ítems que tengan la palabra "hacha" o "espada" en su
//nombre.
db.items.find({ nombre: {$regex: "hacha|espada", $options: "i"} }, { nombre: 1, _id: 0 })
db.items.find({ $or: [ {nombre: {$regex: "hacha", $options: "i"} }, {nombre: {$regex: "espada", $options: "i"} } ] }, { nombre: 1, _id: 0 })
//3. Incrementa en 2 el daño de todos los ítems cuyo daño sea menor a 5.
db.items.updateMany(
  { daño: { $lt: 5 } },
  { $inc: { daño: 2 } }
)
//4. Multiplica la durabilidad de todos los ítems de tipo "herramienta" por 1.1.
db.items.updateMany(
  { tipo: "herramienta" },
  { $mul: { durabilidad: 1.1 } }
)
//5. Cambia la propiedad brilla a false en todos los ítems que la tengan en true.
db.items.updateMany(
  { "propiedades.brilla": true },
  { $set: { "propiedades.brilla": false } }
)
//6. Elimina todos los ítems que no tengan encantamientos.
db.items.deleteMany({ encantamientos: { $size: 0 } })
db.items.deleteMany({ encantamientos: [] })
//7. Elimina un ítem específico llamado "Espada de Madera".
db.items.deleteOne({ nombre: "Espada de Madera" })
//8. Agrega un nuevo encantamiento "Afinidad acuática" con nivel 1 a los ítems
//que sean de tipo "casco".
db.items.updateMany(
  { tipo: "armadura", nombre: { $regex: "casco", $options: "i" } },
  { $push: { encantamientos: { nombre: "Afinidad acuática", nivel: 1 } } }
)
db.items.updateMany(
  { tipo: "casco" },
  { $push: { encantamientos: { nombre: "Afinidad acuática", nivel: 1 } } }
)
//9. ¿Cuáles son las categorías de las bases de datos no relacionales?
//Clave-valor, documentos, columna amplia, grafos
//10. ¿En qué consiste el escalamiento horizontal?
//Agregar más servidores a la infraestructura en lugar de mejorar el hardware de un solo servidor (escalamiento vertical). Se utiliza para distribuir la carga y mejorar la disponibilidad del sistema.
//11. ¿Qué es la integridad referencial?
//La integridad referencial es una propiedad en bases de datos relacionales que garantiza que las relaciones entre tablas sean consistentes. Se logra a través de claves foráneas, asegurando que cada valor de una clave foránea en una tabla tenga un valor correspondiente en la tabla referenciada.
