// Datos de ejemplo para probar las consultas de lookup-marcas-y-piezas.js
use consultora

db.marcas.deleteMany({})
db.piezas.deleteMany({})

db.marcas.insertMany([
    { _id: 1, nombre: "Toyota", modelos: ["Corolla", "Hilux", "Yaris"] },
    { _id: 2, nombre: "Nissan", modelos: ["Versa", "Sentra"] },
    { _id: 3, nombre: "Mazda", modelos: ["CX5"] },
    { _id: 4, nombre: "Honda", modelos: [] }
])

db.piezas.insertMany([
    { _id: 101, nombre: "Filtro de aceite", categoria: "Motor", precio: 150, marca_id: 1, disponibilidad: ["Amazon", "Tienda"] },
    { _id: 102, nombre: "Bujía", categoria: "Motor", precio: 90, marca_id: 1, disponibilidad: ["Tienda"] },
    { _id: 103, nombre: "Balatas delanteras", categoria: "Frenos", precio: 600, marca_id: 2, disponibilidad: ["Amazon"] },
    { _id: 104, nombre: "Disco de freno", categoria: "Frenos", precio: 900, marca_id: 2, disponibilidad: ["Amazon", "Mercado Libre"] },
    { _id: 105, nombre: "Amortiguador", categoria: "Suspensión", precio: 1200, marca_id: 3, disponibilidad: ["Tienda"] },
    { _id: 106, nombre: "Aceite 5W30", categoria: "Motor", precio: 300, marca_id: 99, disponibilidad: ["Amazon"] }
])
