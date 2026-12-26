import { pool } from '../helpers/mysql-config.js'

// Ejecuta la función y envía cualquier error al manejador de index.js
const conErrores = (funcion) => (req, res, next) => funcion(req, res).catch(next)

const noExiste = (res) => res.status(404).json({ mensaje: 'No existe ese taco' })

// Revisa los datos antes de guardarlos
const leerTaco = ({ nombre, precio, descripcion = null } = {}) => {
    const valido = typeof nombre === 'string' && nombre.trim() !== '' && nombre.length <= 30
        && typeof precio === 'number' && precio > 0 && precio < 10000
        && (descripcion === null || (typeof descripcion === 'string' && descripcion.length <= 30))
    return valido ? { nombre: nombre.trim(), precio, descripcion } : null
}

const datosInvalidos = (res) => res.status(400).json({ mensaje: 'Envía nombre y precio. El texto lleva hasta 30 letras' })

// Los signos ? evitan la inyección de SQL: el valor nunca se mezcla con la consulta

export const getTacos = conErrores(async (req, res) => {
    const [tacos] = await pool.query('SELECT * FROM tacos')
    res.json(tacos)
})

export const getTaco = conErrores(async (req, res) => {
    const [tacos] = await pool.query('SELECT * FROM tacos WHERE id = ?', [req.params.id])
    if (tacos.length === 0) return noExiste(res)
    res.json(tacos[0])
})

export const saveTaco = conErrores(async (req, res) => {
    const taco = leerTaco(req.body)
    if (!taco) return datosInvalidos(res)
    const [resultado] = await pool.query(
        'INSERT INTO tacos (nombre, precio, descripcion) VALUES (?, ?, ?)',
        [taco.nombre, taco.precio, taco.descripcion]
    )
    res.status(201).json({ id: resultado.insertId, ...taco })
})

export const updateTaco = conErrores(async (req, res) => {
    const taco = leerTaco(req.body)
    if (!taco) return datosInvalidos(res)
    const [resultado] = await pool.query(
        'UPDATE tacos SET nombre = ?, precio = ?, descripcion = ? WHERE id = ?',
        [taco.nombre, taco.precio, taco.descripcion, req.params.id]
    )
    if (resultado.affectedRows === 0) return noExiste(res)
    res.json({ id: Number(req.params.id), ...taco })
})

export const deleteTaco = conErrores(async (req, res) => {
    const [resultado] = await pool.query('DELETE FROM tacos WHERE id = ?', [req.params.id])
    if (resultado.affectedRows === 0) return noExiste(res)
    res.status(204).end()
})
