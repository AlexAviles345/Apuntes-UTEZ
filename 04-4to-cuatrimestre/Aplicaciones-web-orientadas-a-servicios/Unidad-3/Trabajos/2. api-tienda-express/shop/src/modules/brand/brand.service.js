// 1.- Importar el repositorio
const brandRepo = require("./brand.repo");
const customResponse = require("../../utils/custom.response");
const { response } = require("express");

// 2.- Crear los metodos del servicio
const findAll = async (response) => {
    let list = await brandRepo.findAll();
    return customResponse.getOk(response, 200, list);
}

const findById = async (response, id) => {
    let found = await brandRepo.findById(id);

    if(!found){
        return customResponse.get404(response);
    }
    else{
        return customResponse.getOk(response, 200, found);
    }
}

const save = async (response, brand) => {
    let ok = await brandRepo.save(brand);

    return ok ?
    customResponse.getOk(response, 201, undefined) : 
    customResponse.get400(response);
}

const update = async (response, brand) => {
    let found = await brandRepo.findById(brand.id);

    if(!found){
        return customResponse.get404(reponse);
    }
    else{
        let ok = await brandRepo.update(brand);

        return ok ?
        customResponse.getOk(response, 200, undefined) : 
        customResponse.get400(response);
    }

}

const remove = async (response, id) => {
    let found = await brandRepo.findById(id);

    if(!found){
        return customResponse.get404(response);
    }
    else{
        let ok = await brandRepo.remove(id);

        return ok ?
        customResponse.getOk(response, 200, undefined) : 
        customResponse.get400(response);
    }

}

// 3.- Crear el objeto de importacion de los metodos
const BrandService = {
    findAll,
    findById,
    save,
    update,
    remove
}

// 4.- Exportar los metodos
module.exports = BrandService;