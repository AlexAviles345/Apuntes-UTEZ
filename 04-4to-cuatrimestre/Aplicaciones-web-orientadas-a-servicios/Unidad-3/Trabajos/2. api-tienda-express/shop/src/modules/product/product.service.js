// 1.- Importar el repositorio
const productRepo = require("./product.repo");
const customResponse = require("../../utils/custom.response");
const { response } = require("express");

// 2.- Crear los metodos del servicio
const findAll = async (response) => {
    let list = await productRepo.findAll();

    return customResponse.getOk(response, 200, list);
}

const findById = async (response, id) => {
    let found = await productRepo.findById(id);

    if(!found){
        return customResponse.get404(response);
    }
    else{
        return customResponse.getOk(response, 200, found);
    }
}

const save = async (response, product) => {
    let ok = await productRepo.save(product);

    return ok ? 
    customResponse.getOk(response, 200, undefined) :
    customResponse.get400(response);
}

const update = async (response, product) => {
    let found = await productRepo.findById(product.id);

    if(!found){
        return customResponse.get404(response);
    } 
    else {
        let ok = productRepo.update(product);

        return ok ? 
        customResponse.getOk(response, 200, undefined) :
        customResponse.get400(response);
    }
}

const remove = async (response, id) => {
    let found = await productRepo.findById(id);

    if(!found){
        return customResponse.get404(response);
    } 
    else {
        let ok = productRepo.remove(id);

        return ok ?
        customResponse.getOk(response, 200, undefined) : 
        customResponse.get400(response);
    }
}


// 3.- Crear el objeto de importacion de los metodos
const ProductService = {
    findAll,
    findById,
    save,
    update,
    remove
}

// 4.- Importar los metodos
module.exports = ProductService;