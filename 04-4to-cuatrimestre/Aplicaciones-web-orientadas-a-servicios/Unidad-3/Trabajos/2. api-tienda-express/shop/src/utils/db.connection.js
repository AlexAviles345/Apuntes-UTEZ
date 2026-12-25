// 1.- Hacer las importaciones
const mysql = require("mysql2/promise");
require("dotenv").config();


// 2.- Crear el pool de conexiones
const pool = mysql.createPool({
    host: process.env.DB_HOST,
    port: process.env.DB_PORT,
    database: process.env.DB_NAME,
    user: process.env.DB_USER,
    password: process.env.DB_PASSWORD,
});


// 3.- Testear la conexion
pool.getConnection((error, connection) => {
    if(error) {
        console.log(`Error en la conexion de BD: ${error}`);
    }

    if(connection){
        connection.release();
        return;
    }
});

// 4.- Exportar el pool de conexiones
module.exports = pool;