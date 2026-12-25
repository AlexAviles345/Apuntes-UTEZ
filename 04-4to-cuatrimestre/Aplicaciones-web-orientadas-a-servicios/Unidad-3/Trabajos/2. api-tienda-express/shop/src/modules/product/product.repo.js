// 1.- Importar el pool de conexiones
const pool = require("../../utils/db.connection");

// 2.- Crear las queries de base de datos
const QUERIES = [
    'SELECT * FROM product', // 0
    'SELECT * FROM product WHERE id = ?', // 1
    'INSERT INTO product SET ?', // 2  name = ?, description = ?,  id_category = ?, id_brand = ?
    'UPDATE product SET ? ', // 3
    'DELETE FROM product WHERE id = ?'
];

// 3.- Crear los metodos de la base base de datos
const findAll = async () => {
    let result = await pool.query(QUERIES[0]);
    let list = result[0];

    return list;
}

const findById = async(id) => {
    let result = await pool.query(QUERIES[1], [id]);
    let found = result[0];

    return found[0];
}

const save = async (product) => {
    try {
        await pool.query(QUERIES[2], [product]);
        return true;

    } catch (exception) {
        console.log(exception);
        return false;
    }
}

const update = async (product) => {
    try {
        await pool.query(QUERIES[3], [product, product.id]);
        return true;

    } catch (exception) {
        console.log(exception);
        return false;
    }
}

const remove = async (id) => {
    try {
        await pool.query(QUERIES[4], [id]);
        return true;

    } catch (exception) {
        console.log(exception);
        return false;
    }
}

// 4.- Crear el objeto de exportacion de metodos
const ProductRepo = {
    findAll,
    findById,
    save,
    update,
    remove
}


// 5.- Exportar los metodos
module.exports = ProductRepo;
