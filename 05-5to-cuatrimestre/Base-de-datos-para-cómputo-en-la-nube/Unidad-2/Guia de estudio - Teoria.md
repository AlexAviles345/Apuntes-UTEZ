# Unidad 2 — Agregación, índices y archivos

Cómo resumir y unir colecciones, hacer más rápidas las búsquedas y guardar archivos. También se presenta Firebase, otra base de datos en la nube.

## Tabla de Contenidos

1. [Qué es la agregación](#1-qué-es-la-agregación)
2. [Etapas principales](#2-etapas-principales)
3. [Agrupar con $group](#3-agrupar-con-group)
4. [Separar arreglos con $unwind](#4-separar-arreglos-con-unwind)
5. [Unir colecciones con $lookup](#5-unir-colecciones-con-lookup)
6. [Índices](#6-índices)
7. [Respaldar y restaurar](#7-respaldar-y-restaurar)
8. [Guardar archivos: Binary y GridFS](#8-guardar-archivos-binary-y-gridfs)
9. [Firebase Realtime Database](#9-firebase-realtime-database)
10. [Errores frecuentes](#10-errores-frecuentes)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Qué es la agregación

`find` devuelve documentos. **`aggregate`** los transforma: agrupa, calcula, separa arreglos y une colecciones. Es lo que en SQL se hace con `GROUP BY`, funciones de agregación y `JOIN`.

Funciona como una línea de producción. Cada paso es una **etapa** (*stage*) y recibe lo que dejó la anterior. Al conjunto se le llama ***pipeline***.

```mermaid
flowchart LR
    A[("5 libros")] --> B["$match<br/>precio de 150 o más"]
    B -->|"4 libros"| C["$group<br/>por autor"]
    C -->|"2 grupos"| D["$sort<br/>por promedio"]
    D --> E["Resultado"]
```

Todos los ejemplos usan estos datos:

```javascript
use biblioteca

db.autores.drop()
db.libros.drop()

db.autores.insertMany([
    { _id: 1, nombre: "Juan Rulfo", pais: "México" },
    { _id: 2, nombre: "Julio Cortázar", pais: "Argentina" },
    { _id: 3, nombre: "Carlos Fuentes", pais: "México" }
])

db.libros.insertMany([
    { _id: 1, titulo: "Pedro Páramo", autor_id: 1, anio: 1955, precio: 180, copias: 4, generos: ["Novela", "Realismo mágico"] },
    { _id: 2, titulo: "Rayuela", autor_id: 2, anio: 1963, precio: 320, copias: 2, generos: ["Novela"] },
    { _id: 3, titulo: "El llano en llamas", autor_id: 1, anio: 1953, precio: 160, copias: 3, generos: ["Cuento"] },
    { _id: 4, titulo: "Aura", autor_id: 3, anio: 1962, precio: 120, copias: 6, generos: ["Novela", "Fantasía"] },
    { _id: 5, titulo: "Bestiario", autor_id: 2, anio: 1951, precio: 210, copias: 1, generos: ["Cuento", "Fantasía"] }
])
```

---

## 2. Etapas principales

| Etapa | Qué hace | En SQL |
|---|---|---|
| `$match` | Deja pasar solo los que cumplen el filtro | `WHERE` o `HAVING` |
| `$project` | Elige, renombra o calcula campos | `SELECT` |
| `$set` | Agrega un campo y conserva los demás | |
| `$group` | Agrupa y calcula | `GROUP BY` |
| `$sort` | Ordena | `ORDER BY` |
| `$limit` y `$skip` | Toma o salta cierta cantidad | `LIMIT` y `OFFSET` |
| `$count` | Cuenta los documentos que llegan | `COUNT(*)` |
| `$unwind` | Crea un documento por cada elemento de un arreglo | |
| `$lookup` | Une con otra colección | `LEFT JOIN` |

**El orden importa.** `$match` va lo antes posible, para que las demás etapas trabajen con menos documentos.

Los dos libros con más valor en inventario:

```javascript
db.libros.aggregate([
    { $project: { _id: 0, titulo: 1, valor: { $multiply: ["$precio", "$copias"] } } },
    { $sort: { valor: -1 } },
    { $limit: 2 }
])
```

```text
[ { titulo: 'Aura', valor: 720 }, { titulo: 'Pedro Páramo', valor: 720 } ]
```

El signo `$` antes de un nombre significa «el valor de ese campo». `"$precio"` es el precio; `"precio"` es solo un texto.

---

## 3. Agrupar con $group

`_id` indica por qué se agrupa. Los demás campos son cálculos sobre cada grupo.

```javascript
db.libros.aggregate([
    { $match: { precio: { $gte: 150 } } },
    { $group: { _id: "$autor_id", libros: { $sum: 1 }, promedio: { $avg: "$precio" } } },
    { $sort: { promedio: -1 } }
])
```

```text
[ { _id: 2, libros: 2, promedio: 265 }, { _id: 1, libros: 2, promedio: 170 } ]
```

| Acumulador | Qué obtiene |
|---|---|
| `{ $sum: 1 }` | Cuántos documentos hay |
| `{ $sum: "$copias" }` | La suma de un campo |
| `$avg` | El promedio |
| `$min` y `$max` | El menor y el mayor |
| `$first` y `$last` | El primero y el último, según el orden de llegada |
| `$push` | Un arreglo con todos los valores |

Con `_id: null` todo queda en un solo grupo. Sirve para totales:

```javascript
db.libros.aggregate([
    { $group: { _id: null, copias: { $sum: "$copias" }, masCaro: { $max: "$precio" } } }
])
```

```text
[ { _id: null, copias: 16, masCaro: 320 } ]
```

Después de `$group` solo existen los campos que se crearon ahí. El título o el precio original ya no están.

---

## 4. Separar arreglos con $unwind

`$unwind` copia el documento una vez por cada elemento del arreglo.

| Antes | Después de `{ $unwind: "$generos" }` |
|---|---|
| `{ titulo: "Aura", generos: ["Novela", "Fantasía"] }` | `{ titulo: "Aura", generos: "Novela" }` |
| | `{ titulo: "Aura", generos: "Fantasía" }` |

Así se puede agrupar por algo que está dentro del arreglo:

```javascript
db.libros.aggregate([
    { $unwind: "$generos" },
    { $group: { _id: "$generos", libros: { $sum: 1 } } },
    { $sort: { libros: -1, _id: 1 } }
])
```

```text
[
  { _id: 'Novela', libros: 3 },
  { _id: 'Cuento', libros: 2 },
  { _id: 'Fantasía', libros: 2 },
  { _id: 'Realismo mágico', libros: 1 }
]
```

> Un documento con el arreglo vacío, o sin el campo, **desaparece**. Para conservarlo se usa `{ $unwind: { path: "$generos", preserveNullAndEmptyArrays: true } }`.

---

## 5. Unir colecciones con $lookup

```javascript
db.libros.aggregate([
    { $match: { _id: 4 } },
    {
        $lookup: {
            from: "autores",       // colección con la que se une
            localField: "autor_id", // campo de libros
            foreignField: "_id",    // campo de autores
            as: "autor"             // arreglo donde queda lo encontrado
        }
    }
])
```

```text
[
  {
    _id: 4, titulo: 'Aura', autor_id: 3, anio: 1962, precio: 120, copias: 6,
    generos: [ 'Novela', 'Fantasía' ],
    autor: [ { _id: 3, nombre: 'Carlos Fuentes', pais: 'México' } ]
  }
]
```

- El resultado siempre es un **arreglo**, aunque haya una sola coincidencia. Se convierte en objeto con `{ $unwind: "$autor" }`.
- Si no hay coincidencias, el arreglo queda vacío y el documento se conserva, como en `LEFT JOIN`. Si después se usa `$unwind`, se pierde.

Copias por país del autor:

```javascript
db.libros.aggregate([
    { $lookup: { from: "autores", localField: "autor_id", foreignField: "_id", as: "autor" } },
    { $unwind: "$autor" },
    { $group: { _id: "$autor.pais", copias: { $sum: "$copias" } } },
    { $sort: { _id: 1 } }
])
```

```text
[ { _id: 'Argentina', copias: 3 }, { _id: 'México', copias: 13 } ]
```

**¿Anidar o relacionar?**

| Conviene anidar | Conviene usar referencias y `$lookup` |
|---|---|
| Los datos se leen juntos | Los datos se consultan por separado |
| Son pocos y casi no cambian | Crecen sin límite o cambian seguido |
| Pertenecen a un solo documento | Se comparten entre muchos |

---

## 6. Índices

Un **índice** es una lista ordenada de un campo que apunta a sus documentos, como el índice de un libro. Sin él, MongoDB revisa toda la colección.

```javascript
db.libros.createIndex({ titulo: 1 })               // simple
db.libros.createIndex({ autor_id: 1, anio: -1 })   // compuesto
db.libros.createIndex({ isbn: 1 }, { unique: true, sparse: true }) // sin repetidos

db.libros.getIndexes()          // ver
db.libros.dropIndex("titulo_1") // borrar uno por su nombre
db.libros.dropIndexes()         // borrar todos, menos el de _id
```

`1` es orden ascendente y `-1`, descendente. El índice de `_id` existe siempre y no se puede borrar.

**Comprobar si se usa.** `explain` muestra cuántos documentos revisó la consulta:

```javascript
db.libros.find({ titulo: "Aura" }).explain("executionStats").executionStats.totalDocsExamined
```

| Consulta | Índice disponible | Documentos revisados |
|---|---|---|
| `{ titulo: "Aura" }` | `titulo` | 1 |
| `{ precio: 120 }` | Ninguno | 5, todos |
| `{ anio: 1962 }` | `autor_id, anio` | 5, todos |

La última no usa el índice compuesto porque **empieza por otro campo**. Un índice `{ autor_id, anio }` sirve para buscar por autor, o por autor y año. No sirve para buscar solo por año.

**Cuándo crear uno**

- En los campos que más se usan para filtrar, ordenar o unir.
- No en todos: ocupan espacio y cada inserción debe actualizarlos.

---

## 7. Respaldar y restaurar

Las [herramientas de línea de comandos](https://www.mongodb.com/try/download/database-tools) se descargan aparte del servidor.

| Comando | Qué hace | Formato |
|---|---|---|
| `mongodump` | Respalda una base completa | BSON |
| `mongorestore` | La restaura | BSON |
| `mongoexport` | Exporta una colección | JSON o CSV |
| `mongoimport` | Importa una colección | JSON o CSV |

```bash
# Respaldo en una carpeta y restauración
mongodump --uri="mongodb://127.0.0.1:27017/biblioteca" --out=respaldo
mongorestore --uri="mongodb://127.0.0.1:27017" respaldo

# Lo mismo en un solo archivo
mongodump --uri="mongodb://127.0.0.1:27017/biblioteca" --archive=biblioteca.archive
mongorestore --uri="mongodb://127.0.0.1:27017" --drop --archive=biblioteca.archive
```

- `--drop` borra cada colección antes de restaurarla. Sin él, los documentos que ya existen se quedan como estaban.
- JSON pierde tipos si no se cuida. Para respaldos se prefiere BSON.
- **Un respaldo que no se ha restaurado no está comprobado.** Pruébalo en otra base.

La instalación de cada programa está en el [manual de MongoDB](Trabajos/1.%20manual-de-mongodb/README.md).

---

## 8. Guardar archivos: Binary y GridFS

Un documento de MongoDB no puede pasar de **16 MB**. De eso depende cómo se guarda un archivo.

| | Binary | GridFS |
|---|---|---|
| Dónde queda | En un campo del documento | Partido en trozos de 255 KB |
| Colecciones | Una | Dos: `files` con los datos y `chunks` con los trozos |
| Tamaño máximo | Menos de 16 MB | Mucho mayor |
| Lectura | Completo, en memoria | Por partes |
| Conviene para | Miniaturas, firmas, archivos chicos | Videos, audios, documentos grandes |

```mermaid
flowchart LR
    A["Archivo"] --> B{"¿Pasa de 16 MB?"}
    B -->|No| C["Binary<br/>dentro del documento"]
    B -->|Sí| D["GridFS"]
    D --> E["bucket.files<br/>nombre y tamaño"]
    D --> F["bucket.chunks<br/>trozos"]
```

Junto al contenido se guardan el nombre, el tipo (`image/png`) y el tamaño. Sin ellos no se puede devolver el archivo como era.

En proyectos reales, lo más común es guardar el archivo en un servicio de almacenamiento, como S3, y en la base solo su dirección. Los servicios de almacenamiento son más baratos para eso.

Hay una API completa con las dos formas en [Archivos en MongoDB](Apuntes/2.%20archivos-en-mongodb/README.md).

---

## 9. Firebase Realtime Database

**Firebase** es una plataforma de Google con servicios listos para aplicaciones. *Realtime Database* es una de sus bases de datos: todo se guarda como **un solo árbol JSON** y los clientes conectados reciben los cambios al momento.

```text
gatos
├── -OKx1...  → { nombre: "Michi", raza: "Criollo", edad: 3 }
└── -OKx2...  → { nombre: "Luna", raza: "Siamés", edad: 1 }
```

| Función | Qué hace |
|---|---|
| `ref(db, "gatos")` | Apunta a una parte del árbol |
| `get(ref)` | Lee una vez |
| `push(ref)` | Crea un identificador único |
| `set(ref, datos)` | Escribe y **reemplaza** lo que había |
| `update(ref, datos)` | Cambia solo los campos indicados |
| `remove(ref)` | Borra |
| `onValue(ref, función)` | Avisa cada vez que algo cambia |

| | MongoDB | Realtime Database |
|---|---|---|
| Estructura | Colecciones de documentos | Un árbol JSON |
| Consultas | Muy completas | Sencillas: ordenar y filtrar por un campo |
| Punto fuerte | Buscar y resumir | Sincronizar en tiempo real |

**Seguridad.** La configuración de Firebase identifica al proyecto, y en una página web cualquiera puede verla. Lo que protege los datos son las **reglas** de la base. Las de prueba permiten leer y escribir a todos y deben cambiarse antes de publicar:

```json
{
  "rules": {
    "gatos": {
      ".read": "auth != null",
      ".write": "auth != null"
    }
  }
}
```

Con estas reglas la persona debe iniciar sesión. Hay un ejemplo de API en [API con Firebase](Apuntes/3.%20api-con-firebase/README.md).

---

## 10. Errores frecuentes

| Error | Qué ocurre | Solución |
|---|---|---|
| Repetir una clave: `{ $ne: "", $ne: null }` | JavaScript solo conserva la última | `{ $nin: ["", null] }` |
| Mezclar `1` y `0` en `$project` | `Invalid $project` | Quitar los `0`. Solo `_id: 0` se puede combinar |
| Olvidar `$` en `$group: { _id: "autor" }` | Todo queda en un grupo llamado «autor» | `"$autor"` |
| Ordenar después de ocultar el campo | El orden no se aplica | Poner `$sort` antes de `$project` |
| Usar `$limit: 1` para «el mayor» | Esconde los empates | Agrupar por el valor antes |
| No unir mayúsculas y minúsculas | «Approved» y «APPROVED» son dos grupos | `{ $toUpper: "$rated" }` |
| Ordenar un campo que mezcla textos y números | Los textos salen antes que cualquier número en orden descendente | Filtrar con `{ $type: "number" }` |

---

## 11. Preguntas de repaso

<details>
<summary>¿Por qué conviene poner $match al inicio?</summary>

Porque reduce los documentos que procesan las demás etapas. Además, en la primera posición puede usar un índice.

</details>

<details>
<summary>¿Qué diferencia hay entre { $sum: 1 } y { $sum: "$copias" }?</summary>

El primero cuenta documentos: suma 1 por cada uno. El segundo suma los valores del campo `copias`.

</details>

<details>
<summary>¿Qué pasa con un documento cuyo arreglo está vacío al usar $unwind?</summary>

No aparece en el resultado, salvo que se use `preserveNullAndEmptyArrays: true`.

</details>

<details>
<summary>¿Por qué el resultado de $lookup es un arreglo?</summary>

Porque puede haber cero, una o muchas coincidencias.

</details>

<details>
<summary>Existe el índice { autor_id: 1, anio: -1 }. ¿Ayuda a buscar solo por año?</summary>

No. Un índice compuesto se usa desde su primer campo.

</details>

<details>
<summary>¿Cómo guardarías un video de 200 MB en MongoDB?</summary>

Con GridFS, porque un documento no puede pasar de 16 MB. También se puede guardar en un servicio de almacenamiento y registrar solo su dirección.

</details>

<details>
<summary>¿Qué diferencia hay entre set y update en Firebase?</summary>

`set` reemplaza todo lo que había en esa ruta. `update` cambia solo los campos que recibe.

</details>

---

## 12. Para profundizar

- [Etapas de agregación](https://www.mongodb.com/docs/manual/reference/operator/aggregation-pipeline/)
- [Índices](https://www.mongodb.com/docs/manual/indexes/)
- [GridFS](https://www.mongodb.com/docs/manual/core/gridfs/)
- [Herramientas de línea de comandos](https://www.mongodb.com/docs/database-tools/)
- [Firebase Realtime Database](https://firebase.google.com/docs/database/web/start)

[Trabajos de la unidad](Trabajos/README.md) · [Apuntes](Apuntes/README.md) · [Volver a la materia](../README.md)
