// 1.- Importar el pool de conexiones
const pool = require("../../utils/db.connection")

// 2.- Crear las queries de base de datos
const QUERIES = [
    'SELECT * FROM category', // 0
    'SELECT * FROM category WHERE id = ?', // 1
    'INSERT INTO category SET ?', // 2
    'UPDATE category SET ? WHERE id = ?', // 3
    'DELETE FROM category WHERE id = ?' // 4
];

// 3.- Crear los metodos de la base de datos (DAO)
const findAll = async () => {
    let result = await pool.query(QUERIES[0]);
    let list = result[0];

    return list; // [{},{},{}] / []
}

/*
[
    [{},{},{}], //Registros de la BD
    {
        name: "category",
        columns:{
            id: "int"
        }
    } // Definicion de las tablas
]
*/

const findById = async id => {
    let result = await pool.query(QUERIES[1], [id]);
    let found = result[0]; // [{}]

    return found[0]; // {} / undefinied
}

const save = async category =>{
    try{
        await pool.query(QUERIES[2], [category]);
        return true;
    } catch(exception){
        console.log(exception);
        return false;
    }
}

const update = async category => {
    try{
        await pool.query(QUERIES[3], [category, category.id]);
        return true;
    } catch(exception){
        console.log(exception);
        return false;
    }
}

const remove = async id => {
    try{
        await pool.query(QUERIES[4], [id]);
        return true;
    } catch(exception){
        console.log(exception);
        return false;
    }
}

// 4.- Crear el objeto de exportacion de los metodos
const CategoryRepo = {
    findAll,
    findById,
    save,
    update,
    remove
}

// 5.- Exportar los metodos
module.exports = CategoryRepo;