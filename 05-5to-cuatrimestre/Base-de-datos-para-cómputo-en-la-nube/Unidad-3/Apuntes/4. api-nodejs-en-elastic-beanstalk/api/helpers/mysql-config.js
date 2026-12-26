import 'dotenv/config' // Lee el .env y crea las variables de entorno
import mysql from 'mysql2/promise'

// Un pool reutiliza conexiones en lugar de abrir una por petición
export const pool = mysql.createPool({
    connectionLimit: 10,
    host: process.env.DBHOST,
    user: process.env.DBUSER,
    password: process.env.DBPASS,
    database: process.env.DBNAME,
    port: process.env.DBPORT,
    decimalNumbers: true
})
