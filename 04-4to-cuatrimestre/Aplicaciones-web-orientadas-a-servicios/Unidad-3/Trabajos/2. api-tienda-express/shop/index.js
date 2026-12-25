// 1.- Importar las dependencias
const express = require("express");
const morgan = require("morgan");
const { route } = require("./src/modules/category/category.controller");
require("dotenv").config() // Carga las variables de entorno dentro del .env
const routes = [
    require("./src/modules/category/category.controller"),
    require("./src/modules/brand/brand.controller"),
    require("./src/modules/product/product.controller")
]; // Importaciones de las rutas de la API


// 2.- Crear la API
const API = express(); // API creada hasta aqui


// 3.- Configurar la API
API.set("port", process.env.API_PORT); // Se asigna el puerto del .env

API.use(morgan("dev")); // Utilizar morgan con un perfil de desarrollo
API.use(express.urlencoded({extended: false})); // Express: que no sobrecargue las rutas
API.use(express.json()); // Pasar la configuracion de express como JSON para la API

// Configuracion del CORS
API.use((request, response, next) => {
    response.header("Access-Control-Allow-Origin", "*");
    response.header("Access-Control-Allow-Headers", "Content-Type, Accept, Authorization");
    response.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
    response.header("Allow", "GET, POST, PUT, DELETE, OPTIONS");
    next();
});


// 4.- Crear las rutas/endpoints de la API
API.use(`${process.env.API_BASE}/category`, routes[0]);
API.use(`${process.env.API_BASE}/brand`, routes[1]);
API.use(`${process.env.API_BASE}/product`, routes[2]); 

// 5.- Deployar la API
API.listen(API.get("port"), () => {
    //console.log(`API corriendo en el puerto ${API.get("port")}`);
    console.log("API corriendo en el puerto " + API.get("port"));
});

