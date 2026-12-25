# Unidad 3 — API con Node.js y Express

Explica cómo construir en JavaScript el mismo tipo de API que en la unidad anterior, y en qué se diferencian las dos formas de trabajar.

## Tabla de Contenidos

1. [Node.js](#1-nodejs)
2. [npm](#2-npm)
3. [Express](#3-express)
4. [Estructura del proyecto](#4-estructura-del-proyecto)
5. [Middleware](#5-middleware)
6. [Promesas y async/await](#6-promesas-y-asyncawait)
7. [Conexión con MySQL](#7-conexión-con-mysql)
8. [Manejo de errores](#8-manejo-de-errores)
9. [Variables de entorno](#9-variables-de-entorno)
10. [Spring Boot y Express](#10-spring-boot-y-express)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Node.js

Es un entorno que ejecuta JavaScript fuera del navegador. Combina dos partes: **V8**, el motor de Chrome que ejecuta el código, y **libuv**, que atiende la red, los archivos y los temporizadores.

El código se ejecuta en un solo hilo, pero no espera a que terminen las operaciones lentas. Las inicia, continúa con otra cosa y vuelve cuando hay resultado. Este mecanismo es el **ciclo de eventos**.

```js
console.log('1. Pide los productos');
pool.query('SELECT * FROM product').then(() => console.log('3. Llegaron'));
console.log('2. Atiende otra petición');
```

| Le conviene | No le conviene |
|---|---|
| Muchas peticiones que esperan a la base de datos o a la red | Cálculos largos, porque bloquean el único hilo |

## 2. npm

Es el administrador de paquetes de Node.js. Estos comandos crean el proyecto de la unidad:

```bash
node -v
npm -v
npm init -y
npm install express morgan mysql2 dotenv
npm install --save-dev nodemon
```

| Archivo | Contenido | ¿Se sube a Git? |
|---|---|---|
| `package.json` | Nombre, comandos y dependencias | Sí |
| `package-lock.json` | Versión exacta de cada paquete instalado | Sí |
| `node_modules/` | Los paquetes descargados | No |

Con `package-lock.json`, `npm install` instala las mismas versiones en cualquier computadora.

En `package.json`, `^4.21.1` acepta versiones más nuevas de la 4, pero no la 5, que puede tener cambios incompatibles.

Los comandos propios van en `scripts`:

```json
{
  "scripts": {
    "start": "node index.js",
    "dev": "nodemon index.js"
  }
}
```

`npm run dev` usa Nodemon, que reinicia el servidor al guardar un archivo. Se instala como dependencia de desarrollo porque en producción no se necesita.

## 3. Express

Es un *framework* pequeño para atender peticiones HTTP:

```js
const express = require('express');
const app = express();

app.use(express.json());

app.get('/productos/:id', (request, response) => {
    response.status(200).json({ id: request.params.id });
});

app.listen(3000, () => console.log('API en el puerto 3000'));
```

| Dato | De dónde se toma | Ejemplo |
|---|---|---|
| `request.params` | De la ruta | `/productos/5` |
| `request.query` | De los parámetros | `/productos?marca=3` |
| `request.body` | Del cuerpo; necesita `express.json()` | `{"name": "Leche"}` |

Los datos de `params` y `query` siempre son texto.

Un **router** agrupa las rutas de un recurso:

```js
// product.controller.js
const router = require('express').Router();
router.get('', listar);
router.post('', guardar);
module.exports = router;

// index.js
app.use('/shop/api/v1/product', require('./product.controller'));
```

## 4. Estructura del proyecto

```text
shop/
├── index.js               configuración y rutas
├── package.json
├── .env                   datos privados, no se sube
└── src/
    ├── modules/
    │   └── product/
    │       ├── product.controller.js   rutas
    │       ├── product.service.js      reglas y respuestas
    │       └── product.repo.js         consultas SQL
    └── utils/
        ├── custom.response.js
        └── db.connection.js
```

Express no obliga a usar esta organización. Separar las capas permite cambiar una consulta sin tocar las rutas.

Cada archivo decide qué comparte con `module.exports`, y los demás lo piden con `require`.

## 5. Middleware

Es una función que se ejecuta entre la petición y la respuesta. Recibe `request`, `response` y `next`.

```mermaid
flowchart LR
    P["Petición"] --> M["morgan<br>la registra"]
    M --> J["express.json<br>lee el cuerpo"]
    J --> C["CORS<br>agrega encabezados"]
    C --> R["Ruta"]
    R --> S["Respuesta"]
    R -.->|error| E["Manejador<br>de errores"]
    E -.-> S
```

```js
app.use((request, response, next) => {
    response.header('Access-Control-Allow-Origin', '*');
    next();
});
```

- `next()` pasa al siguiente. Sin esa llamada, la petición se queda esperando.
- El orden importa: se ejecutan como están escritos.

| Middleware | Qué hace |
|---|---|
| `morgan('dev')` | Muestra en la consola método, ruta, código y tiempo |
| `express.json()` | Convierte el cuerpo JSON en un objeto |
| `express.urlencoded()` | Lee los datos de un formulario HTML |
| `cors()` | Agrega los encabezados de CORS; es un paquete aparte |

## 6. Promesas y async/await

Una **promesa** representa un resultado que todavía no llega. `await` espera ese resultado; solo puede usarse dentro de una función `async`.

```js
const findById = async (id) => {
    const [filas] = await pool.query('SELECT * FROM product WHERE id = ?', [id]);
    return filas[0]; // undefined si no existe
};
```

Una función `async` siempre devuelve una promesa, aunque dentro tenga `return false`. De ahí viene un error frecuente:

```js
let ok = productRepo.update(product); // falta await
if (ok) { /* siempre entra: una promesa cuenta como verdadera */ }
```

| Error | Consecuencia |
|---|---|
| Olvidar `await` | Se usa la promesa en lugar del resultado |
| No atrapar el error de una promesa | Node.js termina el proceso |
| Asignar una variable sin declararla | Se crea una global compartida por todas las peticiones |

El último se evita con `"use strict";` al inicio del archivo, que convierte la asignación en un error.

## 7. Conexión con MySQL

Un **grupo de conexiones** (*pool*) mantiene varias abiertas y las presta. Abrir una nueva por cada petición sería más lento.

```js
const mysql = require('mysql2/promise');

const pool = mysql.createPool({
    host: process.env.DB_HOST,
    port: process.env.DB_PORT,
    database: process.env.DB_NAME,
    user: process.env.DB_USER,
    password: process.env.DB_PASSWORD
});

pool.getConnection()
    .then(connection => connection.release())
    .catch(error => console.log(`Error en la conexión: ${error.message}`));

module.exports = pool;
```

`release` devuelve la conexión al grupo. Si no se hace, el grupo se agota y las peticiones se quedan esperando. `pool.query` la pide y la devuelve por su cuenta.

Las consultas llevan `?` en lugar de los datos:

```js
await pool.query('INSERT INTO product SET ?', [product]);
await pool.query('UPDATE product SET ? WHERE id = ?', [product, product.id]);
```

- `SET ?` con un objeto se convierte en `name = '…', id_brand = 2`.
- Un `UPDATE` o `DELETE` sin `WHERE` afecta a toda la tabla.

## 8. Manejo de errores

En Express 4, un error dentro de una función `async` no llega al manejador de errores. Hay que enviarlo con `next`:

```js
const atrapar = (funcion) => (request, response, next) =>
    funcion(request, response, next).catch(next);

router.get('/:id', atrapar(async (request, response) => {
    await productService.findById(response, request.params.id);
}));
```

El manejador va al final, después de las rutas. Express lo reconoce porque recibe cuatro parámetros:

```js
app.use((error, request, response, next) => {
    console.error(error);
    response.status(500).json({ msg: 'Error interno', code: 500 });
});
```

Express 5 envía estos errores automáticamente.

Cada petición se responde **una sola vez**. Responder de nuevo lanza `ERR_HTTP_HEADERS_SENT`; suele pasar por olvidar un `return` después de responder.

## 9. Variables de entorno

`dotenv` lee el archivo `.env` y guarda sus valores en `process.env`:

```text
API_PORT=3000
DB_HOST=localhost
```

```js
require('dotenv').config();
const puerto = process.env.API_PORT ?? 3000;
```

- Debe cargarse antes de usar las variables.
- `.env` va en `.gitignore`. Se comparte un `.env.example` con los nombres y una explicación, sin los valores reales.
- Todos los valores son texto.

## 10. Spring Boot y Express

| | Spring Boot | Express |
|---|---|---|
| Lenguaje | Java, con tipos | JavaScript, sin tipos |
| Configuración | Automática, con anotaciones | Se escribe en `index.js` |
| Unir las capas | `@Autowired` | `require` |
| Base de datos | JPA genera las consultas y las tablas | Se escribe SQL |
| Peticiones a la vez | Un hilo por petición | Un hilo con ciclo de eventos |
| Errores de escritura | Los detecta el compilador | Aparecen al ejecutar |
| Seguridad | Spring Security | Se agregan paquetes |
| Conviene para | Sistemas grandes con muchas reglas | Servicios pequeños y prototipos |

La organización en controlador, servicio y repositorio es la misma. También las reglas de HTTP: qué método usar y qué código responder.

## 11. Preguntas de repaso

<details><summary>¿Cómo atiende Node.js muchas peticiones con un solo hilo?</summary>

No espera a las operaciones lentas. Las inicia, atiende otras peticiones y continúa cuando el resultado está listo.

</details>

<details><summary>¿Por qué se sube package-lock.json, pero no node_modules?</summary>

`package-lock.json` guarda las versiones exactas. Con él, `npm install` reconstruye la misma carpeta `node_modules` en otra computadora.

</details>

<details><summary>¿Qué ocurre si un middleware no llama a next() ni responde?</summary>

La petición se queda esperando hasta que el cliente se cansa.

</details>

<details><summary>¿Por qué la condición siempre se cumple si falta await en let ok = repo.update(x)?</summary>

Porque `ok` es una promesa, no `true` o `false`. Un objeto siempre cuenta como verdadero.

</details>

<details><summary>¿Qué evita el signo ? en una consulta?</summary>

La inyección de SQL. El dato se envía escapado, así que no puede cambiar la instrucción.

</details>

<details><summary>¿Qué hace UPDATE product SET name = 'Pan'?</summary>

Cambia el nombre de todos los productos, porque no tiene `WHERE`.

</details>

## 12. Para profundizar

- [Introducción a Node.js](https://nodejs.org/en/learn/getting-started/introduction-to-nodejs), en la documentación oficial.
- [Manejo de errores en Express](https://expressjs.com/en/guide/error-handling.html).
- [Uso de promesas](https://developer.mozilla.org/es/docs/Web/JavaScript/Guide/Using_promises), en MDN.
- [Documentación de MySQL2](https://sidorares.github.io/node-mysql2/docs).

Repaso: [Unidad 2 — API con Spring Boot](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
