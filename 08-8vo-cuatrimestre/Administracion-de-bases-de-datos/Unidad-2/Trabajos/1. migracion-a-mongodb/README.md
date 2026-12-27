# Migración de MySQL a MongoDB

Pasa la base `biblioteca` de MySQL a MongoDB de dos formas: con archivos CSV y con un programa en Node.js.

## Objetivo

Recrear en MongoDB las colecciones de autores, libros, miembros, préstamos y alertas, con datos equivalentes.

| Requisito | Dónde | Estado |
|---|---|---|
| Exportar las tablas | [exportar-desde-mysql.sql](con-csv/exportar-desde-mysql.sql), [export-mysql-to-json.js](con-node/export-mysql-to-json.js) | Cumple |
| Importarlas en MongoDB | [con-csv](con-csv/importar-en-mongodb.txt), [con-node](con-node/importar-en-mongodb.txt) | Cumple parcialmente |
| Conservar los datos equivalentes | Colecciones | Cumple parcialmente: se pierden tipos y registros |

## Cómo funciona

```mermaid
flowchart LR
    M[("MySQL")] -->|"SHOW TABLES y<br/>SELECT * por tabla"| N["export-mysql-to-json.js"]
    N --> J["mongo_export/*.json"] -->|"mongoimport"| G[("MongoDB")]
    M -->|"INTO OUTFILE"| C["*.csv"] -->|"mongoimport"| G
```

El programa funciona con cualquier base: pide la lista de tablas y crea un archivo por cada una.

## Ejecución

Necesitas la [base biblioteca](../../../Unidad-1/Trabajos/1.%20base-de-datos-biblioteca/biblioteca.sql), MongoDB, sus [herramientas de línea de comandos](https://www.mongodb.com/try/download/database-tools) y Node.js 20.6 o posterior.

```bash
cd con-node
npm install
copy .env.example .env
node --env-file=.env export-mysql-to-json.js
mongoimport --db biblioteca --collection autores --file mongo_export/autores.json --jsonArray
```

Repite el último comando con cada archivo. En macOS y Linux usa `cp` en lugar de `copy`.

### Configuración modificada

Los datos de conexión estaban escritos en el código. Ahora se leen de variables de entorno, explicadas en [.env.example](con-node/.env.example). También se quitaron las rutas del equipo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36, MongoDB 8.0 y Node.js 24. Se ejecutaron las dos formas.

### Lo que está bien

- El programa sirve para cualquier base, sin escribir los nombres de las tablas.
- Cierra la conexión en `finally`, aunque haya un error.
- Comparó dos métodos y eligió el que conserva mejor los datos.

### Errores y cómo corregirlos

> **Con CSV se pierde el primer registro de cada tabla.** [importar-en-mongodb.txt](con-csv/importar-en-mongodb.txt), líneas 1 a 9.
> **Por qué está mal:** `INTO OUTFILE` no escribe encabezado y `--headerline` toma la primera línea como nombres. Los campos quedaron llamados `'Gabriel García Márquez'` y `Colombia`. En `libros` no se importa nada: `fields cannot be identical: '1' and '1'`.
> **Cómo mejorarlo:** indicar los campos con `--fieldFile`, como se explica en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#2-pasar-de-mysql-a-mongodb). Con eso entraron los 10 libros.

> **Cuatro de los cinco comandos fallan.** [importar-en-mongodb.txt](con-node/importar-en-mongodb.txt), líneas 2 a 8.
> **Por qué está mal:** el programa escribe un arreglo en cada archivo y solo el último comando tiene `--jsonArray`. Los demás responden `cannot decode array into a primitive.D`.
> **Cómo mejorarlo:** agregar `--jsonArray` a todos.

> **Las fechas se guardan como texto y con otra hora.** [export-mysql-to-json.js](con-node/export-mysql-to-json.js#L33-L38), líneas 33 a 38.
> **Por qué está mal:** `toISOString()` da un texto. MongoDB no podrá compararlo como fecha. Además, `1927-03-06` se convirtió en `1927-03-06T07:00:00.000Z`, por la zona horaria.
> **Cómo mejorarlo:** usar el formato que `mongoimport` reconoce como fecha y leer las fechas en UTC:
>
> ```js
> const connection = await mysql.createConnection({ /* … */ timezone: 'Z' });
> // …
> row[key] = { $date: row[key].toISOString() };
> ```

> **Las tablas vacías desaparecen.** [export-mysql-to-json.js](con-node/export-mysql-to-json.js#L27-L30), líneas 27 a 30.
> **Por qué está mal:** no se crea su archivo y tampoco la colección. Quien use la base nueva no sabrá que existía.
> **Cómo mejorarlo:** escribir un arreglo vacío, o crear la colección con `db.createCollection('alertas')`.

### Mejoras opcionales

- Terminar con `process.exitCode = 1` si hay un error. Hoy el programa lo muestra, pero termina como si todo estuviera bien.
- Comparar el número de filas y de documentos al final.
- Guardar los préstamos dentro de cada miembro, en lugar de copiar las tablas tal cual.

## Conceptos para repasar

- [Pasar de MySQL a MongoDB](../../Guia%20de%20estudio%20-%20Teoria.md#2-pasar-de-mysql-a-mongodb)
- [Exportar e importar](../../Guia%20de%20estudio%20-%20Teoria.md#9-exportar-e-importar)

[Volver a los trabajos](../README.md)
