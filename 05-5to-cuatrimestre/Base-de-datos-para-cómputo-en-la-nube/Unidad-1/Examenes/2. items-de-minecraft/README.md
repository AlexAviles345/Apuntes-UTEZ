# Examen de recuperación: ítems de Minecraft

Examen de recuperación de la unidad. Se consultan y modifican objetos de un videojuego, y se responden tres preguntas de teoría.

## Objetivo

| Requisito | Estado |
|---|---|
| 1. Crear la base y cargar los datos | Cumple |
| 2a a 2d. Filtrar por tipo, daño y encantamiento | Cumple |
| 2e. Cuántos ítems tienen `brilla` en `true` | No cumple |
| 2f. Cuáles son irrompibles | Cumple |
| 2g y 2h. Buscar palabras en el nombre | Cumple |
| 3 a 5. Cambiar daño, durabilidad y brillo | Cumple |
| 6 y 7. Eliminar ítems | Cumple |
| 8. Agregar «Afinidad acuática» a los cascos | Cumple |
| 9 a 11. Preguntas de teoría | Cumple |

## Cómo funciona

| Instrucción | Operador |
|---|---|
| Subir el daño en 2 | `$inc` |
| Multiplicar la durabilidad por 1.1 | `$mul` |
| Cambiar un campo de un objeto | `$set` con `"propiedades.brilla"` |
| Encontrar arreglos vacíos | `$size: 0` |
| Agregar un encantamiento | `$push` |

## Ejecución

[items.json](items.json) tiene 10 ítems de ejemplo con los mismos campos. No es el archivo original del examen, por lo que las cantidades cambian.

```bash
mongoimport --db minecraft --collection items --jsonArray --file items.json
```

Después, copia las consultas de [examen.js](examen.js) en `mongosh`. Omite la línea 5, que indica dónde se cargaban los datos.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Solo una consulta no responde lo que se pide.
**Comprobado con:** ejecución completa en MongoDB 8.0.17 con los datos de ejemplo.

### Lo que está bien

- Busca palabras sin distinguir mayúsculas con `$options: "i"`.
- Da dos formas de resolver la misma pregunta: `hacha|espada` y `$or`.
- Para los cascos considera las dos maneras en que podrían estar registrados.

### Errores y cómo corregirlos

> **Cuenta los irrompibles, no los que brillan.** [examen.js](examen.js), línea 17.
> **Por qué está mal:** repite el filtro del inciso *f*, `"propiedades.rompible": false`.
> **Cómo mejorarlo:**
>
> ```javascript
> db.items.countDocuments({ "propiedades.brilla": true })
> ```

### Mejoras opcionales

- `{ encantamientos: { $size: 0 } }` no encuentra los ítems que no tienen el campo. Se agrega `{ encantamientos: { $exists: false } }` con `$or`.
- En la pregunta 7, «Espada de Madera» puede haberse eliminado en la 6 si no tenía encantamientos. Es normal que responda `deletedCount: 0`.
- Al ejecutar las dos versiones de la pregunta 8 se podría agregar dos veces el encantamiento. `$addToSet` lo evita.

## Preguntas de teoría

<details>
<summary>¿Cuáles son las categorías de las bases de datos no relacionales?</summary>

Clave-valor, documentos, columnas y grafos.

</details>

<details>
<summary>¿En qué consiste el escalamiento horizontal?</summary>

En agregar más servidores y repartir el trabajo entre ellos. El vertical mejora un solo servidor.

</details>

<details>
<summary>¿Qué es la integridad referencial?</summary>

La regla de que cada llave foránea apunte a un registro que existe. Es propia de las bases relacionales.

</details>

## Conceptos para repasar

- [Agregar, cambiar y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#10-agregar-cambiar-y-borrar)
- [Buscar texto con $regex](../../Guia%20de%20estudio%20-%20Teoria.md#buscar-texto-con-regex)

[Volver a los exámenes](../README.md)
