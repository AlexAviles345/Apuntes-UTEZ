// 1.- Importacion del servicio
const router = require("express").Router();
const { response } = require("express");
const productService = require("./product.service");

//2.- Crear las rutas del controlador
router.get('', async (request, response) => {
    response = await productService.findAll(response);
});

router.get('/:id', async (request, response) => {
    let { id } = request.params;
    response = await productService.findById(response, id);
});

router.post('', async (request, response) =>{
    let {name, description, id_category, id_brand} = request.body;
    let product = {name, description, id_category, id_brand};

    response = await productService.save(response, product);
});

router.put('', async (request, response) => {
    let {id, name, description, id_category, id_brand} = request.body;
    let product = {id, name, description, id_category, id_brand};

    response = await productService.update(response, product);
});

router.delete('/:id', async (request, response) => {
    let { id } = request.params;
    response = await productService.remove(response, id);
});

// 3.- Exportar las rutas
module.exports = router;