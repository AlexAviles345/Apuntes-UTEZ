# Administración de bases no relacionales con MongoDB

Cómo respaldar, restaurar, automatizar, mover, proteger y vigilar una base MongoDB. Incluye qué cambia en otras bases no relacionales, como Cassandra y Redis.

## Tabla de Contenidos

1. [Relacional y no relacional](#1-relacional-y-no-relacional)
2. [Pasar de MySQL a MongoDB](#2-pasar-de-mysql-a-mongodb)
3. [Copia completa](#3-copia-completa)
4. [Conjunto de réplicas y oplog](#4-conjunto-de-réplicas-y-oplog)
5. [Copia incremental y diferencial](#5-copia-incremental-y-diferencial)
6. [Restaurar](#6-restaurar)
7. [Copias en otras bases NoSQL](#7-copias-en-otras-bases-nosql)
8. [Automatizar](#8-automatizar)
9. [Exportar e importar](#9-exportar-e-importar)
10. [Seguridad: usuarios y roles](#10-seguridad-usuarios-y-roles)
11. [Monitoreo](#11-monitoreo)
12. [Glosario](#12-glosario)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Relacional y no relacional

| | Relacional | No relacional |
|---|---|---|
| Guarda | Filas en tablas | Documentos, pares clave-valor, columnas anchas o grafos |
| Estructura | Fija, se define antes | Flexible, cada documento puede ser distinto |
| Relaciones | Llaves foráneas y `JOIN` | Datos anidados o referencias |
| Crece | Sobre todo con un servidor más potente | Repartiendo datos entre varios servidores |
| Consultas | SQL | Cada gestor tiene la suya |
| Ejemplos | MySQL, PostgreSQL, SQL Server | MongoDB, Redis, Cassandra, Neo4j |

**ACID** describe transacciones que se completan por entero o no se hacen: atomicidad, consistencia, aislamiento y durabilidad. **BASE** describe sistemas que priorizan responder siempre y se ponen de acuerdo poco después: básicamente disponible, estado flexible y consistencia eventual.

No son bandos opuestos. MongoDB también tiene transacciones ACID entre varios documentos.

Los tipos de bases NoSQL y las consultas de MongoDB se explican en [Base de datos para cómputo en la nube](../../../05-5to-cuatrimestre/Base-de-datos-para-cómputo-en-la-nube/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md).

---

## 2. Pasar de MySQL a MongoDB

| MySQL | MongoDB |
|---|---|
| Base de datos | Base de datos |
| Tabla | Colección |
| Fila | Documento |
| Columna | Campo |
| Llave primaria | `_id` |
| `NULL` | `null`, o simplemente no poner el campo |

Hay dos caminos:

```mermaid
flowchart LR
    M[("MySQL")] -->|"INTO OUTFILE"| C["CSV"] -->|"mongoimport --type=csv"| G[("MongoDB")]
    M -->|"programa en Node.js"| J["JSON"] -->|"mongoimport --jsonArray"| G
```

| Problema | Con CSV | Con JSON |
|---|---|---|
| El archivo no tiene encabezado | `--headerline` toma la **primera fila de datos** como nombres | No pasa |
| Las fechas llegan como texto | Se corrige con `--columnsHaveTypes` | Se corrige escribiendo `{"$date": "…"}` |
| `NULL` | Llega como el texto `\N` | Llega como `null` |

Importar un CSV sin encabezado y con los tipos correctos:

```text
# campos.txt
id_libro.int32()
titulo.string()
fecha_publicacion.date(2006-01-02)
num_paginas.int32()
```

```bash
mongoimport --db biblioteca --collection libros --type=csv --columnsHaveTypes --fieldFile campos.txt --ignoreBlanks --file libros.csv
```

- La fecha `2006-01-02` no es un ejemplo: es el patrón fijo que usa la herramienta para decir «año-mes-día».
- `--ignoreBlanks` no crea el campo si viene vacío. Al exportar, cambia los nulos por vacío con `IFNULL(num_paginas, '')`.

Migrar no es solo copiar tablas. En MongoDB suele convenir guardar juntos los datos que se leen juntos. Por ejemplo, los préstamos dentro de cada miembro.

---

## 3. Copia completa

`mongodump` guarda cada colección en un archivo `.bson`, el formato binario de MongoDB, y otro con sus índices.

```bash
mongodump --db biblioteca --out respaldos
mongodump --out respaldos/full --oplog
```

| Opción | Para qué sirve |
|---|---|
| `--db`, `--collection` | Solo esa base o esa colección |
| `--out` | Carpeta de destino |
| `--gzip` | Comprime los archivos |
| `--archive=copia.gz` | Todo en un solo archivo |
| `--oplog` | Agrega los cambios que ocurren mientras se hace la copia. Así todo queda en el mismo momento |
| `--username`, `--authenticationDatabase admin` | Cuenta con la que entra. Si no escribes `--password`, la pide |

`--oplog` **solo funciona con todo el servidor**. Junto con `--db` responde: `--oplog mode only supported on full dumps`.

Para bases grandes se usan copias físicas: una instantánea (*snapshot*) del disco. En MongoDB Atlas se programan desde la página.

---

## 4. Conjunto de réplicas y oplog

Un **conjunto de réplicas** son varios servidores con los mismos datos. Uno es el **primario** y recibe las escrituras; los demás las copian.

```mermaid
flowchart LR
    A["Aplicación"] --> P["Primario"]
    P -->|"oplog"| S1["Secundario"]
    P -->|"oplog"| S2["Secundario"]
```

El **oplog** es la lista de cambios que usan para copiarse. Es una colección llamada `local.oplog.rs`, equivalente al registro binario de MySQL. **Solo existe si el servidor inició como réplica.**

Para practicar basta un conjunto de un solo miembro:

```bash
mongod --replSet rs0 --dbpath C:\data\db
```

```js
rs.initiate({ _id: "rs0", members: [{ _id: 0, host: "localhost:27017" }] })
rs.status()          // stateStr debe decir PRIMARY
```

Cada cambio se guarda con estos datos:

| Campo | Significado |
|---|---|
| `op` | `i` insertar, `u` actualizar, `d` borrar, `c` comando, `n` aviso interno |
| `ns` | Base y colección, por ejemplo `biblioteca.autores` |
| `wall` | Fecha y hora |
| `o`, `o2` | El cambio y el documento afectado |

```js
use local
db.oplog.rs.find({ ns: "biblioteca.autores" }).sort({ $natural: -1 }).limit(5)
```

El oplog tiene tamaño fijo: al llenarse, los cambios viejos se borran. Con `rs.printReplicationInfo()` ves cuántas horas guarda. Las copias incrementales deben hacerse antes de que se borren.

> **Una réplica no es un respaldo.** Si borras una colección, se borra en todos los miembros en segundos.

---

## 5. Copia incremental y diferencial

`mongodump` no tiene una opción para copias incrementales. Se consiguen guardando una parte del oplog:

```bash
mongodump --db local --collection oplog.rs --queryFile consulta.json --out incremental-1
```

```json
{
  "wall": { "$gte": { "$date": "2026-03-10T07:11:39.546Z" } },
  "op": { "$in": ["i", "u", "d"] },
  "ns": { "$regex": "^biblioteca\\." }
}
```

- `--queryFile` evita escribir la consulta con comillas escapadas en la terminal.
- Con `$regex` entran todas las colecciones de la base. Si escribes una sola, los cambios de las otras **no quedan** en la copia.

| Copia | Fecha en `wall` |
|---|---|
| Incremental | La de la última copia |
| Diferencial | La de la última copia completa |

Conviene que el rango se encime un poco con la copia anterior. Al restaurar, repetir un cambio que ya estaba aplicado da el mismo resultado.

En producción, este método es delicado. Lo recomendado es usar las copias de MongoDB Atlas u Ops Manager, que permiten volver a un momento exacto.

---

## 6. Restaurar

```bash
mongorestore --drop respaldos/full
mongorestore --oplogReplay incremental-1
mongorestore --oplogReplay incremental-2
```

| Opción | Para qué sirve |
|---|---|
| `--drop` | Borra cada colección antes de restaurarla. Sin ella, los documentos repetidos marcan error |
| `--oplogReplay` | Vuelve a aplicar los cambios guardados |
| `--nsInclude "biblioteca.*"` | Restaura solo esa base |

Resultado de una prueba con 2 autores en la completa y 2 cambios después (uno nuevo y uno modificado):

| Qué se restauró | Resultado |
|---|---|
| Solo la incremental | `NamespaceNotFound`: la colección no existe |
| Solo la completa | 2 autores, sin los cambios |
| La completa y después la incremental | 3 autores y el cambio aplicado |

---

## 7. Copias en otras bases NoSQL

| Base | Cómo se respalda | Detalle importante |
|---|---|---|
| **Cassandra** | `nodetool snapshot` en **cada nodo** | Con `incremental_backups: true` guarda también lo nuevo. Se restaura con `nodetool refresh` |
| **Redis** | Archivo RDB, archivo AOF o los dos | RDB es una foto cada cierto tiempo. AOF guarda cada escritura y pierde menos datos |
| **DynamoDB** | Copias a pedido y recuperación a un punto en el tiempo | Permite volver a cualquier segundo de los últimos 35 días |

En Redis, `save 300 10` significa: guarda una foto si hubo al menos 10 cambios en 300 segundos.

---

## 8. Automatizar

MongoDB no tiene eventos como MySQL. Las tareas se programan desde el sistema operativo.

```bat
@echo off
setlocal
for /f %%i in ('powershell -NoProfile -Command "Get-Date -Format yyyy-MM-dd_HH-mm-ss"') do set "FECHA=%%i"

mongodump --config="%~dp0mongo.yaml" --db empleados --gzip --out "%~dp0respaldos\%FECHA%"

if errorlevel 1 (
  echo El respaldo fallo
  exit /b 1
)
echo Respaldo creado
```

`mongo.yaml` guarda la conexión y no se sube a Git:

```yaml
uri: mongodb://respaldos:una_clave_larga@localhost:27017/?authSource=admin
```

Consultar y guardar el resultado:

```bat
mongosh "mongodb://localhost:27017/escuela" --quiet --eval "EJSON.stringify(db.alumnos.find({promedio: {$lte: 7}}).toArray(), null, 2)" > promedios_bajos.json
```

| Parte | Por qué está |
|---|---|
| `--quiet` | No imprime el mensaje de bienvenida |
| `--eval` | Ejecuta el código y termina |
| `EJSON.stringify(…toArray())` | Escribe JSON válido y **todos** los resultados. Sin esto, `mongosh` muestra solo los primeros 20 |

---

## 9. Exportar e importar

```bash
mongoexport --db escuela --collection alumnos --jsonArray --out alumnos.json
mongoexport --db escuela --collection alumnos --type=csv --fields nombre,carrera,promedio --out alumnos.csv
mongoimport --db escuela --collection alumnos --jsonArray --drop --file alumnos.json
```

| Situación | Resultado |
|---|---|
| Importar dos veces sin `--drop` | `E11000 duplicate key error`: el `_id` ya existe |
| Importar con `--drop` | Reemplaza la colección |
| `--mode=upsert` | Actualiza los que existen y agrega los nuevos |
| Un arreglo sin `--jsonArray` | `cannot decode array into a primitive.D` |
| CSV sin `--fields` | Error: la lista de campos es obligatoria |

Escribe los guiones en la terminal. Al copiar desde Word, `--` puede convertirse en `-–`, y el comando responde `unknown option "–fields"`.

| | `mongodump` | `mongoexport` |
|---|---|---|
| Formato | BSON, con todos los tipos | JSON o CSV |
| Guarda índices | Sí | No |
| Para qué | Respaldar | Llevar datos a otro programa |

En **MongoDB Compass** se hace con los botones **Add data** y **Export data**.

---

## 10. Seguridad: usuarios y roles

Al instalar MongoDB no pide contraseña. Protegerlo tiene tres pasos.

**1. Crear un administrador:**

```js
use admin
db.createUser({ user: "administrador", pwd: passwordPrompt(), roles: ["root"] })
```

`passwordPrompt()` pide la contraseña sin mostrarla ni guardarla en el historial.

**2. Exigir la contraseña** en `mongod.cfg` y reiniciar el servicio:

```yaml
net:
  port: 27017
  bindIp: 127.0.0.1
security:
  authorization: enabled
```

**3. Limitar desde dónde se conectan.** `bindIp: 127.0.0.1` acepta solo el mismo equipo. `0.0.0.0` acepta cualquiera: nunca lo uses sin contraseña ni cortafuegos.

Un servidor con `authorization` **y** conjunto de réplicas necesita además `keyFile`, una clave que comparten los miembros.

| Rol | Permite |
|---|---|
| `read` | Consultar una base |
| `readWrite` | Consultar y modificar |
| `dbAdmin` | Índices y estadísticas, sin acceso general a los datos |
| `userAdmin` | Crear usuarios de esa base |
| `dbOwner` | Los tres anteriores juntos |
| `backup`, `restore` | Respaldar y restaurar |
| `clusterMonitor` | Leer métricas |
| `root` | Todo |

```js
use escuela
db.createUser({ user: "ana", pwd: passwordPrompt(), roles: [{ role: "read", db: "escuela" }] })
db.getUser("ana")
db.changeUserPassword("ana", passwordPrompt())
db.grantRolesToUser("ana", [{ role: "readWrite", db: "escuela" }])
db.revokeRolesFromUser("ana", [{ role: "read", db: "escuela" }])
db.dropUser("ana")
```

> **`updateUser` reemplaza la lista de roles.** Si solo quieres agregar uno, usa `grantRolesToUser`.

Un usuario se crea **en una base**, y esa es la que se escribe en `--authenticationDatabase`. Es el motivo más común de `Authentication failed`.

---

## 11. Monitoreo

Funciona igual que en [MySQL](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#13-monitoreo-con-prometheus-y-grafana); cambia el exportador.

```bash
mongodb_exporter --mongodb.uri="mongodb://exporter:una_clave_larga@localhost:27017/admin" --collect-all
```

El usuario necesita solo `clusterMonitor`. El exportador publica en el puerto 9216.

| Qué vigilar | Métrica |
|---|---|
| Documentos de una colección | `mongodb_collstats_storageStats_count` |
| Lecturas | `mongodb_collstats_latencyStats_reads_ops` |
| Tiempo acumulado de lectura | `mongodb_collstats_latencyStats_reads_latency` |

Las dos últimas son **acumuladas**: solo suben. El tiempo promedio por lectura se obtiene dividiéndolas:

```text
rate(mongodb_collstats_latencyStats_reads_latency[5m]) / rate(mongodb_collstats_latencyStats_reads_ops[5m])
```

El resultado está en microsegundos. En Grafana, elige siempre la unidad del panel: `115976601600` no dice nada, `108 GiB` sí.

Sin instalar nada, `mongostat` y `mongotop` muestran la actividad en la terminal.

---

## 12. Glosario

| Término | Significado |
|---|---|
| **BSON** | JSON en binario, con más tipos de datos |
| **Oplog** | Lista de cambios de un conjunto de réplicas |
| **Primario** | Servidor que recibe las escrituras |
| **Snapshot** | Foto del disco en un momento |
| **Namespace** | Base y colección, escritas como `base.coleccion` |
| **Upsert** | Actualizar si existe y crear si no |
| **Exportador** | Programa que publica métricas para Prometheus |

---

## 13. Preguntas de repaso

<details>
<summary>¿Por qué no aparece la colección <code>oplog.rs</code> en un MongoDB recién instalado?</summary>

Porque solo existe cuando el servidor inició como conjunto de réplicas.
</details>

<details>
<summary>Un conjunto tiene tres servidores. ¿Todavía hacen falta copias de seguridad?</summary>

Sí. Un borrado se copia a los tres. La réplica protege contra la falla de un equipo, no contra un error humano.
</details>

<details>
<summary>Importaste un CSV hecho con <code>INTO OUTFILE</code> usando <code>--headerline</code>. ¿Qué pasó con el primer registro?</summary>

Se convirtió en los nombres de los campos. Hay que indicar los campos con <code>--fields</code> o <code>--fieldFile</code>.
</details>

<details>
<summary>La consulta de la incremental dice <code>"ns": "tienda.productos"</code>. También cambiaste <code>tienda.ventas</code>. ¿Se guardó?</summary>

No. Solo entra la colección indicada. Para toda la base se usa <code>{ "$regex": "^tienda\\." }</code>.
</details>

<details>
<summary>Le diste a un usuario el rol <code>readWrite</code> con <code>updateUser</code> y perdió su acceso a otra base. ¿Por qué?</summary>

Porque <code>updateUser</code> reemplaza todos los roles. Para agregar uno se usa <code>grantRolesToUser</code>.
</details>

<details>
<summary>¿Cuándo usarías <code>mongoexport</code> en lugar de <code>mongodump</code>?</summary>

Para abrir los datos en otro programa. Para respaldar, <code>mongodump</code>, porque conserva los tipos y los índices.
</details>

---

## 14. Para profundizar

- [Copias de seguridad en MongoDB](https://www.mongodb.com/es/docs/manual/core/backups/).
- [mongodump](https://www.mongodb.com/docs/database-tools/mongodump/) y [mongorestore](https://www.mongodb.com/docs/database-tools/mongorestore/), en inglés.
- [El oplog](https://www.mongodb.com/es/docs/manual/core/replica-set-oplog/).
- [Lista de comprobación de seguridad](https://www.mongodb.com/es/docs/manual/administration/security-checklist/).
- [Persistencia en Redis](https://redis.io/docs/latest/operate/oss_and_stack/management/persistence/), en inglés.
- [Copias en Cassandra](https://cassandra.apache.org/doc/stable/cassandra/managing/operating/backups.html), en inglés.

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
