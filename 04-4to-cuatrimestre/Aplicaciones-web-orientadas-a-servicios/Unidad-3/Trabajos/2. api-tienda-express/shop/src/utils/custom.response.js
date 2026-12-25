// private Map<String, Object> body;
let body = {};

const getOk = (response, code, data) => {
    // body = new HasMap<>();
    // body.put("msg", "");
    body = {
        msg: 'Operacion exitosa',
        stt: code === 200 ? 'OK' : 'CREATED',
        code
    }

    if(data) {
        body.data = data;
    }

    return response.status(code).json(body);
}

const get400 = response => {
    body = {
        msg: 'Error al realizar la operacion',
        stt: 'BAD_REQUEST',
        code: 400
    }

    return response.status(body.code).json(body);
}

const get404 = response => {
    body = {
        msg: 'El recurso no se encontró',
        stt: 'NOT_FOUND',
        code: 404
    }

    return response.status(body.code).json(body);
}

const CustomResponse = {
    getOk,
    get400,
    get404
}

module.exports = CustomResponse;