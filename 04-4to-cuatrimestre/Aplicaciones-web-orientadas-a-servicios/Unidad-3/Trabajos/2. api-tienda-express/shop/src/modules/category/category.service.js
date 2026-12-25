// 1.- Importar el repositorio 
const categoryRepo = require("./category.repo");
const customResponse = require("../../utils/custom.response");
const { response } = require("express");

// 2.- Crear los metodos del servicio
const findAll = async response => {
    let list = await categoryRepo.findAll();
    return customResponse.getOk(response, 200, list);
}

const findById = async (response, id) => {
    let found = await categoryRepo.findById(id);

    if(!found) {
        return customResponse.get404(response);
    } else {
        return customResponse.getOk(response, 200, found);
    }

    /**
     * return !found ? customResponse.get404(response) : customResponse.getOk(response, 200, found);
     */
}

const save = async (response, category) => {
    let ok = await categoryRepo.save(category);

    return ok ? 
    customResponse.getOk(response, 201, undefined) :
    customResponse.get400(response);
}

const update = async (response, category) => {
    let found = await categoryRepo.findById(category.id);

    if(!found) {
        return customResponse.get404(response);
    } else {
        let ok = await categoryRepo.update(category);

        return ok ? 
        customResponse.getOk(response, 200, undefined) :
        customResponse.get400(response);
    }
}

const remove = async (response, id) => {
    let found = await categoryRepo.findById(id);

    if(!found) {
        return customResponse.get404(response);
    } else {
        let ok = await categoryRepo.remove(id);

        return ok ? 
        customResponse.getOk(response, 200, undefined) :
        customResponse.get400(response);
    }
}

// 3.- Crear el objeto de importacion de los metodos
const CategoryService = {
    findAll,
    findById,
    save,
    update,
    remove
}

// 4._ Exportar los metodos 
module.exports = CategoryService;