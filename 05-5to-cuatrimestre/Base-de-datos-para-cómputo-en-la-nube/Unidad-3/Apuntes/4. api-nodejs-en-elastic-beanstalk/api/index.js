import express from 'express'
import cors from 'cors'
import { router as tacos } from './routes/tacos.js'

const app = express()
const PORT = process.env.PORT || 3000 // En la nube el servicio asigna PORT. En local se usa 3000

app.use(cors())         // Permite que una página de otro dominio use la API
app.use(express.json()) // Convierte el cuerpo JSON en un objeto. Sin esto req.body no existe

app.get('/', (req, res) => {
    res.json({ mensaje: 'API de tacos' }) // Elastic Beanstalk revisa esta ruta para saber si la API está bien
})
app.use('/tacos', tacos)

// Recibe los errores de todas las rutas. El detalle se queda en el registro, no en la respuesta
app.use((error, req, res, next) => {
    const estado = error.status ?? 500 // Un JSON mal escrito trae estado 400
    if (estado === 500) console.error(error)
    res.status(estado).json({ mensaje: estado === 500 ? 'Ocurrió un error en el servidor' : 'La petición no es válida' })
})

app.listen(PORT, () => {
    console.log(`Servidor iniciado en el puerto ${PORT}`)
})
