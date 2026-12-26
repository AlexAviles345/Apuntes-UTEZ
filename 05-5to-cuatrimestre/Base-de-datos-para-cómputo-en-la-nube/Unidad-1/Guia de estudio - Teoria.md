# Unidad 1 — Bases de datos no relacionales y MongoDB

No todos los datos caben bien en una tabla. Esta guía explica qué son las bases de datos no relacionales, cuándo conviene usarlas y cómo consultar, agregar, cambiar y borrar datos en MongoDB.

## Tabla de Contenidos

1. [Bases de datos en la nube](#1-bases-de-datos-en-la-nube)
2. [Por qué aparecieron las bases NoSQL](#2-por-qué-aparecieron-las-bases-nosql)
3. [Los cuatro tipos de bases NoSQL](#3-los-cuatro-tipos-de-bases-nosql)
4. [Bases de datos orientadas a objetos](#4-bases-de-datos-orientadas-a-objetos)
5. [De tablas a documentos](#5-de-tablas-a-documentos)
6. [Consultar con find](#6-consultar-con-find)
7. [Buscar en arreglos y objetos](#7-buscar-en-arreglos-y-objetos)
8. [Comparar dos campos con $expr](#8-comparar-dos-campos-con-expr)
9. [Cursores](#9-cursores)
10. [Agregar, cambiar y borrar](#10-agregar-cambiar-y-borrar)
11. [Errores frecuentes](#11-errores-frecuentes)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Bases de datos en la nube

**La nube** son computadoras de un proveedor que se usan por internet. En lugar de comprar un servidor, se renta el tiempo o el espacio que se necesita.

Una **base de datos en la nube** guarda y administra la información de una aplicación en esas computadoras. Hay dos formas de tenerla:

| Forma | Quién la mantiene | Ejemplo |
|---|---|---|
| Instalada en un servidor rentado | Tú: instalas, actualizas y respaldas | MySQL en una máquina de EC2 |
| Como servicio administrado | El proveedor hace casi todo eso | MongoDB Atlas, Amazon RDS |

**Cómo se protege**

- Con usuarios que solo tengan los permisos que necesitan.
- Limitando desde qué direcciones se puede conectar alguien.
- Cifrando los datos guardados y la conexión.
- Haciendo respaldos y comprobando que se puedan restaurar.

---

## 2. Por qué aparecieron las bases NoSQL

Una base relacional reparte la información en tablas y cuida que las relaciones sean válidas. A esa regla se le llama **integridad referencial**: cada llave foránea debe apuntar a un registro que exista. Cuando hay muchísimos datos, unir tablas y revisar esas reglas toma tiempo.

Para atender más carga hay dos caminos:

| Escalamiento | En qué consiste | Ventaja | Límite |
|---|---|---|---|
| **Vertical** | Mejorar un solo equipo: más memoria, procesador o disco | No cambia la aplicación | Es caro y tiene un tope físico |
| **Horizontal** | Repartir los datos y el trabajo entre varios equipos | Crece agregando equipos | Coordinar los equipos es más complejo |

```mermaid
flowchart LR
    subgraph V["Vertical"]
        a["Servidor"] --> b["Servidor más potente"]
    end
    subgraph H["Horizontal"]
        c["Servidor 1"] --- d["Servidor 2"] --- e["Servidor 3"]
    end
```

Las bases **NoSQL** (*not only SQL*, «no solo SQL») guardan los datos con una forma distinta a la tabla y casi todas se diseñaron para el escalamiento horizontal. El nombre no significa que SQL esté mal, ni que siempre sean más rápidas.

| | Relacional | No relacional |
|---|---|---|
| Estructura | Tablas con columnas fijas | Flexible: cada registro puede tener campos distintos |
| Relaciones | Llaves foráneas y `JOIN` | Datos anidados o referencias que revisa la aplicación |
| Consultas | SQL | Depende de cada gestor |
| Conviene cuando | Los datos son muy regulares y las relaciones importan mucho, como en un banco | La forma de los datos varía o hay que repartirlos entre servidores |

---

## 3. Los cuatro tipos de bases NoSQL

| Tipo | Cómo guarda los datos | Para qué sirve | Gestores |
|---|---|---|---|
| **Clave-valor** | Una clave única apunta a un valor | Sesiones, carritos, caché | Redis, DynamoDB |
| **Documentos** | Registros parecidos a JSON | Catálogos, perfiles, aplicaciones web y móviles | MongoDB, CouchDB, RavenDB |
| **Columnas** | Filas agrupadas en familias de columnas, repartidas en muchos equipos | Grandes volúmenes de escritura, como registros de actividad | Cassandra, HBase |
| **Grafos** | Nodos unidos por relaciones | Redes sociales, recomendaciones, rutas | Neo4j |

> Algunos gestores entran en dos tipos. DynamoDB, por ejemplo, funciona con clave-valor y también con documentos.

**CouchDB y Couchbase no son lo mismo.** CouchDB es un proyecto de Apache que se consulta por HTTP. Couchbase es otro producto, con su propio lenguaje de consultas parecido a SQL.

---

## 4. Bases de datos orientadas a objetos

Guardan los objetos tal como existen en un lenguaje como Java o C++, con su clase, sus atributos y sus relaciones. Así no hace falta traducir entre objetos y tablas.

- Cada objeto recibe un identificador único, el **OID**.
- Una relación se guarda como el OID del otro objeto.
- La estructura **sí es fija**: la define la clase.

| Relación | Cómo se guarda | Ejemplo |
|---|---|---|
| 1 a 1 | Un OID | La sucursal guarda el OID de su gerente |
| 1 a muchos | Una lista de OID en un lado | La sucursal guarda los OID de sus empleados |
| Muchos a muchos | Una lista de OID en los dos lados | El cliente guarda las sucursales que visitó y cada sucursal, sus visitantes |

```text
Sucursal  OID 1  { calle: "Oaxaca", gerente: OID 2, empleados: [OID 3, OID 4] }
Gerente   OID 2  { nombre: "Pedro" }
Empleado  OID 3  { nombre: "Martha" }
Empleado  OID 4  { nombre: "Luis" }
```

Ejemplos: ObjectDB, ObjectStore y db4o. Este último ya no se mantiene. Son anteriores al término NoSQL. Se consideran no relacionales porque no usan tablas, aunque no forman parte de los cuatro tipos anteriores.

---

## 5. De tablas a documentos

**MongoDB** guarda documentos. Se escriben como JSON y por dentro usan **BSON**, un formato binario que agrega tipos como fecha, entero o `ObjectId`.

| En SQL | En MongoDB |
|---|---|
| Base de datos | Base de datos |
| Tabla | Colección |
| Fila | Documento |
| Columna | Campo |
| Llave primaria | `_id` |
| `JOIN` | Datos anidados o `$lookup` |

- El campo `_id` es obligatorio y no se repite. Si no lo escribes, MongoDB crea un `ObjectId`.
- Dos documentos de la misma colección pueden tener campos distintos.
- La base y la colección se crean solas al insertar el primer documento.

Todos los ejemplos de esta guía usan esta colección. Se puede copiar y pegar en `mongosh`:

```javascript
use biblioteca

db.libros.insertMany([
    { _id: 1, titulo: "Pedro Páramo", autor: "Juan Rulfo", anio: 1955, precio: 180, copias: 4,
      generos: ["Novela", "Realismo mágico"], editorial: { nombre: "FCE", pais: "México" }, notas: [5, 5, 4] },
    { _id: 2, titulo: "Rayuela", autor: "Julio Cortázar", anio: 1963, precio: 320, copias: 2,
      generos: ["Novela"], editorial: { nombre: "Alfaguara", pais: "España" }, notas: [4, 3, 5] },
    { _id: 3, titulo: "El Aleph", autor: "Jorge Luis Borges", anio: 1949, precio: 250, copias: 0,
      generos: ["Cuento", "Fantasía"], editorial: { nombre: "Alianza", pais: "España" }, notas: [5, 4] },
    { _id: 4, titulo: "Aura", autor: "Carlos Fuentes", anio: 1962, precio: 120, copias: 6,
      generos: ["Novela", "Fantasía"], editorial: { nombre: "Era", pais: "México" } }
])
```

`Aura` no tiene el campo `notas`. En una tabla sería una columna vacía; aquí simplemente no existe.

---

## 6. Consultar con find

`find` recibe dos objetos: el **filtro** y la **proyección**, que indica qué campos mostrar.

```javascript
db.libros.find(
    { anio: { $gt: 1960 } },   // filtro, como WHERE
    { titulo: 1, _id: 0 }      // proyección, como SELECT titulo
)
```

```text
[ { titulo: 'Rayuela' }, { titulo: 'Aura' } ]
```

En la proyección, `1` muestra el campo y `0` lo oculta. No se mezclan, excepto para ocultar `_id`.

### Operadores de comparación

| Operador | Significado | Ejemplo |
|---|---|---|
| `$eq` | Igual | `{ anio: 1955 }` es la forma corta |
| `$ne` | Distinto | `{ anio: { $ne: 1955 } }` |
| `$gt`, `$gte` | Mayor, mayor o igual | `{ precio: { $gte: 200 } }` |
| `$lt`, `$lte` | Menor, menor o igual | `{ precio: { $lt: 200 } }` |
| `$in` | Es **alguno** de la lista | `{ anio: { $in: [1949, 1955] } }` |
| `$nin` | No es ninguno de la lista | `{ anio: { $nin: [1949, 1955] } }` |

**`$in` no es un rango.** `{ $in: [1950, 1960] }` busca los años 1950 y 1960, no lo que hay entre ellos. Un rango se escribe con dos condiciones:

```javascript
db.libros.find({ anio: { $gte: 1950, $lte: 1962 } }, { titulo: 1, _id: 0 })
```

```text
[ { titulo: 'Pedro Páramo' }, { titulo: 'Aura' } ]
```

### Operadores lógicos

| Operador | Se cumple cuando |
|---|---|
| `$and` | Todas las condiciones se cumplen |
| `$or` | Al menos una se cumple |
| `$not` | La condición no se cumple |

Separar condiciones con una coma ya equivale a `$and`. Solo hace falta escribirlo cuando el mismo campo u operador se repite.

```javascript
db.libros.find({ $or: [{ precio: { $lt: 150 } }, { copias: 0 }] }, { titulo: 1, _id: 0 })
```

```text
[ { titulo: 'El Aleph' }, { titulo: 'Aura' } ]
```

### Buscar texto con $regex

| Símbolo | Significado | Ejemplo |
|---|---|---|
| `^` | Empieza con | `^P` |
| `$` | Termina con | `a$` |
| `[Pp]` | Una de esas letras | `^[Pp]` |
| `*` | Cero o más veces | `a*` |
| `+` | Una o más veces | `a+` |
| `{4}` | Exactamente 4 veces | `^.{4}$` |

```javascript
db.libros.find({ titulo: { $regex: "ra", $options: "i" } }, { titulo: 1, _id: 0 })
```

```text
[ { titulo: 'Pedro Páramo' }, { titulo: 'Rayuela' }, { titulo: 'Aura' } ]
```

La opción `i` ignora mayúsculas y minúsculas. Los acentos sí cuentan: `paramo` no encuentra `Páramo`.

### Campos que existen o no

```javascript
db.libros.find({ notas: { $exists: false } }, { titulo: 1, _id: 0 })   // [ { titulo: 'Aura' } ]
```

`{ notas: null }` también encuentra a Aura, pero mezcla dos casos: el campo no existe, o existe y vale `null`.

### Ordenar, limitar y contar

| Método | Qué hace |
|---|---|
| `.sort({ precio: -1 })` | Ordena. `1` ascendente, `-1` descendente |
| `.limit(2)` | Muestra solo los primeros 2 |
| `.skip(1)` | Salta el primero |
| `countDocuments({ … })` | Cuenta los que cumplen el filtro |
| `distinct("autor")` | Lista los valores sin repetir |

El segundo libro más caro:

```javascript
db.libros.find({}, { titulo: 1, precio: 1, _id: 0 }).sort({ precio: -1 }).skip(1).limit(1)
```

```text
[ { titulo: 'El Aleph', precio: 250 } ]
```

---

## 7. Buscar en arreglos y objetos

**Objetos: notación de punto.** El nombre va entre comillas.

```javascript
db.libros.find({ "editorial.pais": "México" }, { titulo: 1, _id: 0 })
```

```text
[ { titulo: 'Pedro Páramo' }, { titulo: 'Aura' } ]
```

**Arreglos: tres búsquedas distintas**

| Se busca | Consulta | Resultado |
|---|---|---|
| Que contenga el valor | `{ generos: "Novela" }` | Pedro Páramo, Rayuela, Aura |
| Que sea exactamente ese arreglo, en ese orden | `{ generos: ["Novela"] }` | Rayuela |
| Que contenga todos, y puede tener más | `{ generos: { $all: ["Fantasía", "Novela"] } }` | Aura |

**Arreglos de objetos: `$elemMatch`.** Exige que **un mismo elemento** cumpla todas las condiciones:

```javascript
db.companies.find({ offices: { $elemMatch: { city: "Menlo Park", zip_code: "94025" } } })
```

Sin `$elemMatch`, una oficina podría cumplir la ciudad y otra el código postal, y la empresa aparecería de todos modos.

---

## 8. Comparar dos campos con $expr

Un filtro normal compara un campo con un valor fijo. Para comparar dos campos del documento, o usar un cálculo, se necesita `$expr`. Adentro los campos llevan `$`:

```javascript
db.libros.find(
    { $expr: { $gte: [{ $avg: "$notas" }, 4.5] } },
    { titulo: 1, promedio: { $avg: "$notas" }, _id: 0 }
)
```

```text
[
  { titulo: 'Pedro Páramo', promedio: 4.666666666666667 },
  { titulo: 'El Aleph', promedio: 4.5 }
]
```

| Escritura | Cuándo se usa |
|---|---|
| `"precio"` | Nombre del campo, en un filtro normal |
| `"$precio"` | Valor del campo, dentro de `$expr` o de una agregación |

---

## 9. Cursores

`find` no devuelve los datos de golpe. Devuelve un **cursor**, que los va leyendo por partes. Se puede recorrer con `forEach` o convertir en un arreglo con `toArray()`.

Sirve para responder en dos pasos. Por ejemplo, todos los libros que tienen el mayor número de copias, aunque haya empate:

```javascript
const masCopias = db.libros.find({}, { copias: 1 }).sort({ copias: -1 }).limit(1).toArray()[0]

db.libros.find({ copias: masCopias.copias }, { titulo: 1, copias: 1, _id: 0 })
```

```text
[ { titulo: 'Aura', copias: 6 } ]
```

- Usar solo `.sort().limit(1)` devuelve un documento aunque haya tres empatados.
- `limit(1)` antes de `toArray()` evita traer toda la colección a memoria.
- Un nombre declarado con `const` no se puede declarar otra vez en la misma sesión de `mongosh`. Usa otro nombre.

---

## 10. Agregar, cambiar y borrar

| Acción | Uno | Varios |
|---|---|---|
| Agregar | `insertOne({ … })` | `insertMany([ … ])` |
| Cambiar | `updateOne(filtro, cambio)` | `updateMany(filtro, cambio)` |
| Borrar | `deleteOne(filtro)` | `deleteMany(filtro)` |

Las versiones que terminan en `One` afectan solo al **primer** documento que cumple el filtro. Un filtro vacío, `{}`, significa todos.

### Operadores para cambiar

| Operador | Qué hace | Ejemplo |
|---|---|---|
| `$set` | Pone un valor; si el campo no existe, lo crea | `{ $set: { precio: 200 } }` |
| `$unset` | Quita el campo | `{ $unset: { copias: "" } }` |
| `$inc` | Suma. Con un número negativo, resta | `{ $inc: { copias: -1 } }` |
| `$mul` | Multiplica | `{ $mul: { precio: 1.1 } }` |
| `$rename` | Cambia el nombre del campo | `{ $rename: { anio: "publicado" } }` |
| `$currentDate` | Pone la fecha del servidor | `{ $currentDate: { revisado: true } }` |

Aumentar 10 % es multiplicar por `1.1`, y 5 % por `1.05`.

### Operadores para arreglos

| Operador | Qué hace |
|---|---|
| `$push` | Agrega un elemento al final |
| `$push` con `$each` | Agrega varios. Acepta `$sort` y `$position` |
| `$addToSet` | Agrega solo si no estaba |
| `$pop` | Quita el **último** con `1` y el **primero** con `-1` |
| `$pull` | Quita los que cumplan una condición |

```javascript
db.libros.updateOne({ titulo: "Aura" }, { $push: { notas: { $each: [4, 5] } } })
db.libros.updateOne({ titulo: "Aura" }, { $addToSet: { generos: "Novela" } })   // no cambia nada
```

> **Antes de borrar o cambiar muchos documentos**, ejecuta `find` con el mismo filtro. Si muestra lo que esperabas, usa ese filtro en `deleteMany` o `updateMany`.

---

## 11. Errores frecuentes

| Error | Qué pasa | Cómo se corrige |
|---|---|---|
| Usar `$in` como rango | Solo busca esos dos valores | `$gte` y `$lte` |
| Repetir una clave en el mismo objeto: `{ $ne: "", $ne: null }` | JavaScript se queda con la última y se pierde la primera | `{ $nin: ["", null] }` |
| Escribir mal el nombre de un campo | No marca error: devuelve cero resultados o crea un campo nuevo | Revisar un documento con `findOne()` |
| Guardar una fecha como texto | No se puede comparar con otras fechas | `ISODate("2022-02-25")` |
| `updateMany({}, …)` cuando se quería un subconjunto | Cambia toda la colección | Escribir el filtro |
| Dejar `$pop: { tags: -1 }` para quitar el último | Quita el primero | `$pop: { tags: 1 }` |

---

## 12. Preguntas de repaso

<details>
<summary>1. ¿Cuál es la diferencia entre escalar vertical y horizontalmente?</summary>

En el vertical se mejora un solo equipo. En el horizontal se agregan equipos y se reparten los datos entre ellos.
</details>

<details>
<summary>2. ¿Cuáles son los cuatro tipos de bases NoSQL?</summary>

Clave-valor, documentos, columnas y grafos.
</details>

<details>
<summary>3. ¿Qué es la integridad referencial?</summary>

La garantía de que una llave foránea siempre apunta a un registro que existe. MongoDB no la revisa: le toca a la aplicación.
</details>

<details>
<summary>4. ¿A qué equivale una colección en SQL?</summary>

A una tabla. Un documento equivale a una fila.
</details>

<details>
<summary>5. ¿Qué diferencia hay entre { generos: "Novela" } y { generos: ["Novela"] }?</summary>

La primera encuentra los arreglos que contienen ese valor. La segunda, solo los que son exactamente ese arreglo.
</details>

<details>
<summary>6. ¿Cuándo se necesita $expr?</summary>

Cuando se comparan dos campos del mismo documento o el resultado de un cálculo, como un promedio.
</details>

<details>
<summary>7. ¿Por qué .sort().limit(1) puede dar una respuesta incompleta?</summary>

Porque si varios documentos empatan en el máximo, solo muestra uno.
</details>

<details>
<summary>8. ¿Qué pasa si se ejecuta deleteMany({})?</summary>

Borra todos los documentos de la colección. La colección y sus índices se quedan.
</details>

---

## 13. Para profundizar

- [Operadores de consulta](https://www.mongodb.com/docs/manual/reference/operator/query/)
- [Operadores de actualización](https://www.mongodb.com/docs/manual/reference/operator/update/)
- [Tipos de BSON](https://www.mongodb.com/docs/manual/reference/bson-types/)
- [Qué es NoSQL, según AWS](https://aws.amazon.com/es/nosql/)

**Práctica:** [trabajos](Trabajos/README.md), [consultas de clase](Apuntes/1.%20consultas-de-clase/README.md) y [exámenes](Examenes/README.md) de la unidad.
