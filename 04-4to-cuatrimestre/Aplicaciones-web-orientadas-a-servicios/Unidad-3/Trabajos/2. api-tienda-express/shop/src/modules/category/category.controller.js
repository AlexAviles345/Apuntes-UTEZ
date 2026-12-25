// 1.- Hacer las importaciones
const router = require("express").Router();
const CategoryService = require("./category.service");

// 2.- Crear las rutas del controlador
router.get('', async (request, response) => {
    response = await CategoryService.findAll(response); 
});

router.get('/:id', async (request, response) => {
    let {id} = request.params; // let id = request.params.id   es como hacer esto
    response = await CategoryService.findById(response, id); 
});

router.post('', async (request, response) => {
    let {name} = request.body; // Extraer los datos 
    let category = {name}; // Creamos el objeto con los datos extraidos

    response = await CategoryService.save(response, category);
});

router.put('', async (request, response) => {
    let {id, name} = request.body; // Extraer los datos 
    let category = {id, name}; // Creamos el objeto con los datos extraidos

    response = await CategoryService.update(response, category);
});

router.delete('/:id', async (request, response) => {
    let {id} = request.params; // let id = request.params.id   es como hacer esto
    response = await CategoryService.remove(response, id); 
});

// 3.- Exportar las rutas
module.exports = router;