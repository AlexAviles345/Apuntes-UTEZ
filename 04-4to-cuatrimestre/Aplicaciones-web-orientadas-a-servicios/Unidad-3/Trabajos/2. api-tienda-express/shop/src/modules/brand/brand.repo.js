// 1.- Importar el pool de conexiones
const pool = require("../../utils/db.connection");

// 2.- Crear las queries de base de datos
const QUERIES = [
    'SELECT * FROM brand', // 0
    'SELECT * FROM brand WHERE id = ?', // 1
    'INSERT INTO brand SET ?', // 2
    'UPDATE brand SET ? WHERE id = ?', // 3
    'DELETE FROM brand WHERE id = ?' // 4
];

// 3.- Crear los metodos de la base de datos (DAO)
const findAll = async () => {
    let result = await pool.query(QUERIES[0]);
    let list = result[0];

    return list;
}

const findById = async (id) => {
    let result = await pool.query(QUERIES[1], [id]);
    let found = result[0]; // [{}]

    return found[0]; // {} / undefinied
}

const save = async (brand) => {
    try {
        await pool.query(QUERIES[2], [brand]);
        return true;
    } catch (exception) {
        console.log(exception);
        return false;
    }
}

const update = async (brand) => {
    try {
        await pool.query(QUERIES[3], [brand, brand.id]);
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

// 4.- Crear el objeto de exportacion de los metodos
const BrandRepo = {
    findAll,
    findById,
    save,
    update,
    remove
}

// 5.- Exportar los metodos
module.exports = BrandRepo;