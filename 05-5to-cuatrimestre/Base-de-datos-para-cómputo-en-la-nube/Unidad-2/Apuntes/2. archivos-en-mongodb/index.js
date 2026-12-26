const path = require('path');
const express = require('express');
const fileUpload = require('express-fileupload');
const { MongoClient, Binary, GridFSBucket, ObjectId } = require('mongodb');
require('dotenv').config(); // Lee el .env y crea las variables de entorno

const app = express();
const port = process.env.PORT || 3000;
const client = new MongoClient(process.env.MONGODB_URI);
const db = client.db(process.env.DB_NAME);

// Un documento de MongoDB no puede pasar de 16 MB. Se deja 1 MB para los demás campos
const LIMITE_BINARIO = 15 * 1024 * 1024;
const LIMITE_GRIDFS = 100 * 1024 * 1024;

app.use(express.static(path.join(__dirname, 'public')));

// Revisa que venga un archivo en el campo "archivo" y que no pase del límite
const recibirArchivo = (limite) => [
    fileUpload({
        limits: { fileSize: limite },
        abortOnLimit: true,
        responseOnLimit: 'El archivo es demasiado grande',
        defParamCharset: 'utf8' // Conserva los acentos del nombre
    }),
    (req, res, next) => {
        if (!req.files?.archivo) return res.status(400).json({ mensaje: 'Falta el archivo' });
        next();
    }
];

// Un identificador mal escrito haría fallar a new ObjectId()
const validarId = (req, res, next) => {
    if (!ObjectId.isValid(req.params.id)) return res.status(400).json({ mensaje: 'Identificador no válido' });
    next();
};

const enviarComoDescarga = (res, nombre, tipo) => {
    res.attachment(nombre);
    res.type(tipo || 'application/octet-stream');
};

/* Binary: el archivo completo va dentro del documento */

app.post('/binario', recibirArchivo(LIMITE_BINARIO), async (req, res, next) => {
    try {
        const { name, mimetype, size, data } = req.files.archivo;
        const resultado = await db.collection('archivos').insertOne({
            nombre: name,
            tipo: mimetype,
            tamano: size,
            contenido: new Binary(data)
        });
        res.status(201).json({ id: resultado.insertedId });
    } catch (error) {
        next(error);
    }
});

app.get('/binario/:id', validarId, async (req, res, next) => {
    try {
        const archivo = await db.collection('archivos').findOne({ _id: new ObjectId(req.params.id) });
        if (!archivo) return res.status(404).json({ mensaje: 'No existe ese archivo' });
        enviarComoDescarga(res, archivo.nombre, archivo.tipo);
        res.send(archivo.contenido.buffer);
    } catch (error) {
        next(error);
    }
});

/* GridFS: el archivo se parte en trozos y se guarda en dos colecciones */

const bucket = new GridFSBucket(db, { bucketName: 'adjuntos' });

app.post('/gridfs', recibirArchivo(LIMITE_GRIDFS), (req, res, next) => {
    const { name, mimetype, data } = req.files.archivo;
    const subida = bucket.openUploadStream(name, { metadata: { tipo: mimetype } });
    subida.on('error', next);
    subida.on('finish', () => res.status(201).json({ id: subida.id }));
    subida.end(data);
});

app.get('/gridfs/:id', validarId, async (req, res, next) => {
    try {
        const id = new ObjectId(req.params.id);
        const archivo = await bucket.find({ _id: id }).next();
        if (!archivo) return res.status(404).json({ mensaje: 'No existe ese archivo' });
        enviarComoDescarga(res, archivo.filename, archivo.metadata?.tipo);
        bucket.openDownloadStream(id).on('error', next).pipe(res);
    } catch (error) {
        next(error);
    }
});

app.use((error, req, res, next) => {
    console.error(error);
    if (res.headersSent) return next(error);
    res.status(500).json({ mensaje: 'Ocurrió un error en el servidor' });
});

// La conexión se abre una vez y se usa en todas las peticiones
client.connect()
    .then(() => app.listen(port, () => console.log(`Servidor en http://localhost:${port}`)))
    .catch((error) => {
        console.error('No se pudo conectar a MongoDB:', error.message);
        process.exit(1);
    });
