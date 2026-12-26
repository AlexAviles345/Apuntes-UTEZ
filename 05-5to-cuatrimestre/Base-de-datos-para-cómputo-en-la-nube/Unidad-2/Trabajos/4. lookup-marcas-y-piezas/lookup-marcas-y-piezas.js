use consultora
show collections
db.marcas.find()
db.piezas.find()

// Usa de $lookup para combinar las colecciones piezas y marcas.
db.piezas.aggregate(
    {
        $lookup: {
            from: "marcas",
            localField: "marca_id",
            foreignField: "_id",
            as: "join"
        }
    }
)

// Obten el precio total de los productos de cada marca.
db.piezas.aggregate(
    {
        $lookup: {
            from: "marcas",
            localField: "marca_id",
            foreignField: "_id",
            as: "join"
        }
    },
    { $unwind: "$join" },
    { $group: { _id: "$join.nombre",  cantidad: { $sum: "$precio" } } }
)

// Obten el precio total promedio de los productos de cada categoría.
db.piezas.aggregate(
    { $group: { _id: "$categoria", promedio: { $avg: "$precio" } } }
)

// ¿Cuántos modelos maneja cada marca?
db.marcas.aggregate(
    { $unwind: "$modelos" },
    { $group: { _id: "$nombre", num_modelos: { $sum: 1 } } }
)

// Obten el nombre de productos disponibles para venta en Amazon.
db.piezas.aggregate(
    { $match: { disponibilidad: { $all: ["Amazon"] } } },
    { $project: { _id: 0, nombre: 1 }}
)