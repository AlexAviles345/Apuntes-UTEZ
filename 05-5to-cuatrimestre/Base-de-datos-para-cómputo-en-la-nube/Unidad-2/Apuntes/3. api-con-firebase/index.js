import 'dotenv/config' // Lee el .env antes que lo demás
import express from 'express'
import cors from 'cors'
import { initializeApp } from 'firebase/app'
import { child, get, getDatabase, push, ref, remove, set, update } from 'firebase/database'

// La configuración va en variables de entorno, no en el código
const firebaseConfig = {
    apiKey: process.env.FB_API_KEY,
    authDomain: process.env.FB_AUTH_DOMAIN,
    databaseURL: process.env.FB_DATABASE_URL,
    projectId: process.env.FB_PROJECT_ID,
    storageBucket: process.env.FB_STORAGE_BUCKET,
    messagingSenderId: process.env.FB_MESSAGING_SENDER_ID,
    appId: process.env.FB_APP_ID
}

const app = express()
const db = getDatabase(initializeApp(firebaseConfig))
const PORT = process.env.PORT || 3000

app.use(express.json()) // Convierte el cuerpo JSON de la petición en un objeto
app.use(cors())         // Permite que una página de otro dominio use la API

// Solo se guardan los campos esperados
const leerGato = ({ nombre, raza, edad } = {}) => ({ nombre, raza, edad: Number(edad) })
const esValido = (gato) => Boolean(gato.nombre && gato.raza) && Number.isInteger(gato.edad) && gato.edad >= 0

// Busca el gato antes de cualquier ruta con :id
app.param('id', async (req, res, next, id) => {
    try {
        req.gatoRef = child(ref(db, 'gatos'), id)
        const snapshot = await get(req.gatoRef)
        if (!snapshot.exists()) return res.status(404).json({ mensaje: 'No existe ese gato' })
        req.gato = snapshot.val()
        next()
    } catch (error) {
        next(error)
    }
})

app.get('/gatos', async (req, res, next) => {
    try {
        const snapshot = await get(ref(db, 'gatos'))
        // Firebase devuelve un objeto { id: datos }. Se convierte en una lista
        const gatos = Object.entries(snapshot.val() ?? {}).map(([id, gato]) => ({ id, ...gato }))
        res.json(gatos)
    } catch (error) {
        next(error)
    }
})

app.get('/gatos/:id', (req, res) => {
    res.json({ id: req.params.id, ...req.gato })
})

app.post('/gatos', async (req, res, next) => {
    try {
        const gato = leerGato(req.body)
        if (!esValido(gato)) return res.status(400).json({ mensaje: 'Envía nombre, raza y edad' })
        const nuevo = push(ref(db, 'gatos')) // Genera un identificador único
        await set(nuevo, gato)
        res.status(201).json({ id: nuevo.key, ...gato })
    } catch (error) {
        next(error)
    }
})

app.put('/gatos/:id', async (req, res, next) => {
    try {
        const gato = leerGato(req.body)
        if (!esValido(gato)) return res.status(400).json({ mensaje: 'Envía nombre, raza y edad' })
        await update(req.gatoRef, gato)
        res.json({ id: req.params.id, ...gato })
    } catch (error) {
        next(error)
    }
})

app.delete('/gatos/:id', async (req, res, next) => {
    try {
        await remove(req.gatoRef)
        res.status(204).end()
    } catch (error) {
        next(error)
    }
})

app.use((error, req, res, next) => {
    const estado = error.status ?? 500 // Un JSON mal escrito trae estado 400
    if (estado === 500) console.error(error.message)
    res.status(estado).json({ mensaje: estado === 500 ? 'Ocurrió un error en el servidor' : 'La petición no es válida' })
})

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`)
})
