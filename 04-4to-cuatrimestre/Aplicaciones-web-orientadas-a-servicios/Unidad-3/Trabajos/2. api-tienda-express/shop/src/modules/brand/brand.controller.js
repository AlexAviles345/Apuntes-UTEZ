// 1.- Hacer las importaciones
const router = require("express").Router();
const { request, response } = require("express");
const BrandService = require("./brand.service");

// 2.- Crear las rutas del controlador
router.get('', async (request, response) =>{
    reponse = await BrandService.findAll(response);
});

router.get('/:id', async (request, response) =>{
    let {id} = request.params; //let id = request.params.id   es como hacer esto

    response = await BrandService.findById(response, id);
});

router.post('', async (request, response) => {
    let {name} = request.body; // Extraer los datos 
    let brand = {name}; // Creamos el objeto con los datos extraidos

    response = await BrandService.save(response, brand);
});

router.put('', async (request, response) => {
    let {id, name} = request.body; // Extraer los datos 
    let brand = {id, name}; // Creamos el objeto con los datos extraidos

    response = await BrandService.update(response, brand);
});

router.delete('/:id', async (request, response) => {
    let {id} = request.params; // let id = request.params.id   es como hacer esto

    response = BrandService.remove(response, id);
});

// 3.- Exportar las rutas
module.exports = router;