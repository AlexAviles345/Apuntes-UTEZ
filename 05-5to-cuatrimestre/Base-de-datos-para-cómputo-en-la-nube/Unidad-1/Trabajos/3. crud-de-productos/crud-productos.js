// Ejercicio 1: Inserción de datos
// Crea documentos en la colección productos que representen artículos de una tienda en línea.
//1. Inserta un único documento:
use tienda;
db.productos.insertOne({
    nombre: "Laptop",
    marca: "Dell",
    precio: 1500,
    stock: 25,
    categoria: "Electronica",
    fechaIngreso: new Date()
});

// 2. Inserta múltiples documentos:
db.productos.insertMany([
{
    nombre: "Smartphone",
    marca: "Samsung",
    precio: 800,
    stock: 50,
    categoria: "Electronica",
    fechaIngreso: new Date()
},
{
    nombre: "Cafetera",
    marca: "Nespresso",
    precio: 120,
    stock: 30,
    categoria: "Hogar",
    fechaIngreso: new Date()
},
{
    nombre: "Libro",
    autor: "Gabriel Garcia Marquez",
    precio: 20,
    stock: 100,
    categoria: "Libros",
    fechaIngreso: new Date()
}
]);

db.productos.find()





// Ejercicio 2: Búsqueda de datos (find)
//Realiza consultas para recuperar información específica de la colección productos.
//1. Encuentra todos los documentos.
db.productos.find()

//2. Encuentra productos de la categoría "Electronica".
db.productos.find( { categoria: "Electronica" }, { nombre: 1, _id: 0 } )

// 3. Encuentra productos cuyo precio sea mayor a 100.
db.productos.find(
    { precio: { $gt: 100 } },
    { nombre: 1, _id: 0 }
)

// 4. Usando $expr, escribe una consulta que devuelva los productos cuyo precio es mayor a 500.
db.productos.find(
    { $expr: { $gt: [ "$precio", 500 ] } },
    { nombre: 1, _id: 0 }
)

// 5. Muestra solo el nombre y precio de los productos.
db.productos.find( { }, { _id: 0, nombre: 1, precio: 1} )

// 6. Ordena los productos por precio de forma descendente.
db.productos.find( { }, { _id: 0, nombre: 1, precio: 1 } ).sort( { precio: -1 } )




// Ejercicio 3: Actualización de datos (update)
// Realiza cambios en los documentos existentes.
// 1. Actualiza el precio de la laptop a 1400.
db.productos.updateMany(
    { nombre: "Laptop" },
    { $set: { precio: 1400 } }
)

// 2. Incrementa el stock de los smartphones en 10 unidades.
db.productos.updateMany(
    { nombre: "Smartphone" },
    { $inc: { stock: 10 } }
)

// 3. Multiplica el precio de las cafeteras por 1.1 (aumento del 10%).
db.productos.updateMany(
    { nombre: "Cafetera" },
    { $mul: { precio: 1.1 } }
)

// 4. Renombra el atributo "autor" a "escritor" en los libros.
db.productos.updateMany( { }, { $rename: { autor: "escritor" } } )

//5. Actualiza todos los productos para agregar un atributo "actualizado" con la fecha actual.
db.productos.updateMany(
    {  },
    { $currentDate:{ actualizado: true }}
) // Pone la fecha sel servidor

// 6. Agrega un nuevo atributo tags (arreglo) a los productos de la categoría "Electronica".
db.productos.updateMany(
    { categoria: "Electronica" },
    { $set: { tags: [] } }
)

// 7. Elimina el último elemento del atributo "tags" de los productos de la categoría "Electronica”.
db.productos.updateMany(
    { categoria: "Electronica" },
    { $pop: { tags: -1 } }
)



db.productos.find()
// Ejercicio 4: Eliminación de datos (delete)
// Elimina documentos de la colección productos.
// 1. Elimina un producto por su nombre.
db.productos.deleteOne( { nombre: "Libro" } )

// 2. Elimina todos los productos de la categoría "Electronica".
db.productos.deleteMany( { categoria: "Electronica" } )

// 3. Vacía toda la colección productos.
db.productos.deleteMany( { } )




// Ejercicio 5: Repaso de temas
// 1. Inserta 5 nuevos productos con datos variados.
db.productos.insertMany([
  {
    nombre: "Escritorio",
    marca: "FlexiSpot",
    precio: 300,
    stock: 15,
    categoria: "Muebles",
    fechaIngreso: new Date()
  },
  {
    nombre: "Libro de Programación",
    marca: "Trillas",
    precio: 45,
    stock: 10,
    categoria: "Libros",
    fechaIngreso: new Date()
  },
  {
    nombre: "Mouse Gamer",
    marca: "Logitech",
    precio: 70,
    stock: 0,
    categoria: "Electronica",
    fechaIngreso: new Date()
  },
  {
    nombre: "Balón de Baloncesto",
    marca: "Spalding",
    precio: 50,
    stock: 10,
    categoria: "Deportes",
    fechaIngreso: new Date()
  },
  {
    nombre: "Auriculares Bluetooth",
    marca: "Bose",
    precio: 220,
    stock: 35,
    categoria: "Electronica",
    fechaIngreso: new Date()
  }
]);


//2. Agrega un campo de "fechaIngreso" a todos los productos si no existe.
db.productos.updateMany(
  { fechaIngreso: { $exists: false } },
  { $set: { fechaIngreso: new Date() } }
);

//3. Elimina productos cuyo stock sea igual a 0.
db.productos.deleteMany({
    stock: 0
})

//4. Agrega múltiples valores al campo "tags" de un producto usando $each.
db.productos.updateOne(
    { nombre: "Mouse Gamer" },
    { $push: {
        tags: { $each: ["Computadora", "Samsumg", "RGB"] }
     } }
)
