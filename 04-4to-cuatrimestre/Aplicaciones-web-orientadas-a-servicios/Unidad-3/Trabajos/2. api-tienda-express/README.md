# API de una tienda con Express

API en Node.js para administrar las categorías, marcas y productos de una tienda.

## Objetivo

Objetivo inferido del código, los pasos anotados y la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Configurar Express, el registro de peticiones y CORS | [index.js](shop/index.js#L14), líneas 14 a 31 | Cumple |
| Conectar con MySQL mediante un grupo de conexiones | [db.connection.js](shop/src/utils/db.connection.js#L7), líneas 7 a 13 | Cumple parcialmente |
| CRUD de categorías | [category](shop/src/modules/category) | Cumple |
| CRUD de marcas | [brand](shop/src/modules/brand) | Cumple parcialmente |
| CRUD de productos | [product](shop/src/modules/product) | No cumple |

## Cómo funciona

```mermaid
flowchart LR
    C["Cliente"] -->|petición| I["index.js<br>middleware"]
    I --> K["controller"]
    K --> S["service"]
    S --> R["repo"]
    R --> B[("MySQL")]
    S -.->|respuesta JSON| C
```

Cada módulo tiene las mismas tres capas que un proyecto con Spring Boot. Aquí se conectan con `require`, sin anotaciones.

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : agrupa
    BRAND ||--o{ PRODUCT : fabrica
    CATEGORY {
        bigint id PK
        varchar name
    }
    BRAND {
        bigint id PK
        varchar name
    }
    PRODUCT {
        bigint id PK
        varchar name
        text description
        bigint id_category FK
        bigint id_brand FK
    }
```

Las rutas empiezan con el valor de `API_BASE`. `recurso` puede ser `category`, `brand` o `product`:

| Método y ruta | Qué hace | Datos que recibe |
|---|---|---|
| `GET /shop/api/v1/recurso` | Consulta todos | |
| `GET /shop/api/v1/recurso/{id}` | Consulta uno | |
| `POST /shop/api/v1/recurso` | Registra | `{"name": "Lácteos"}` |
| `PUT /shop/api/v1/recurso` | Actualiza | `{"id": 1, "name": "Lácteos"}` |
| `DELETE /shop/api/v1/recurso/{id}` | Elimina | |

Un producto recibe además `description`, `id_category` e `id_brand`.

Los signos `?` de las consultas se reemplazan con los datos ya escapados. Así se evita la inyección de SQL:

```js
await pool.query('SELECT * FROM product WHERE id = ?', [id]);
```

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior y MySQL.

1. Ejecuta [shop.sql](shop.sql) en MySQL. Crea la base `shop` y sus tres tablas.

2. Entra a la carpeta `shop`, copia [.env.example](shop/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `API_BASE` | Inicio de las rutas, como `/shop/api/v1` |
   | `API_PORT` | Puerto de la API, como `3000` |
   | `DB_HOST` y `DB_PORT` | Servidor y puerto de MySQL |
   | `DB_NAME` | Nombre de la base: `shop` |
   | `DB_USER` y `DB_PASSWORD` | Usuario de MySQL y su contraseña |

3. Instala las dependencias e inicia el servidor:

   ```bash
   npm install
   npm run dev
   ```

4. Importa la [colección de Postman](tienda.postman_collection.json).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las categorías funcionan por completo. Actualizar productos falla, y actualizar una marca inexistente detiene el servidor.
**Comprobado con:** la API en Node.js 24 con MySQL. Se probaron los tres módulos con datos correctos, inexistentes y no válidos, y con la base de datos apagada.

### Lo que está bien

- Organiza el código por módulo y por capa, así que es fácil encontrar cada parte.
- Usa consultas con parámetros.
- Reúne las respuestas en un archivo y lee la configuración del entorno.

### Errores y cómo corregirlos

> **La actualización de productos no indica cuál.** [product.repo.js](shop/src/modules/product/product.repo.js#L9), línea 9.
> **Por qué está mal:** sin `WHERE`, la instrucción intenta cambiar **todas** las filas, incluido su id. Con dos o más productos MySQL la rechaza por repetir la clave. Con uno solo parece funcionar.
> **Cómo mejorarlo:** `'UPDATE product SET ? WHERE id = ?'`, igual que en marcas y categorías.

> **Responde "Operación exitosa" aunque falle.** [product.service.js](shop/src/modules/product/product.service.js#L39), líneas 39 y 54.
> **Por qué está mal:** falta `await`. `productRepo.update` devuelve una promesa, y una promesa siempre cuenta como verdadera en la condición.
> **Cómo mejorarlo:**
>
> ```js
> let ok = await productRepo.update(product);
> ```

> **Actualizar una marca que no existe detiene el servidor.** [brand.service.js](shop/src/modules/brand/brand.service.js#L35), línea 35, y [brand.controller.js](shop/src/modules/brand/brand.controller.js#L8), línea 8.
> **Por qué está mal:** dice `reponse` en lugar de `response`. La línea 8 crea por accidente una variable global con ese nombre, que conserva la respuesta de la última consulta de marcas. Al responderla por segunda vez, Node.js lanza `ERR_HTTP_HEADERS_SENT`. Si nadie ha consultado las marcas, la variable no existe y lanza `ReferenceError`. En los dos casos el proceso termina.
> **Cómo mejorarlo:** corregir las dos palabras. Con `"use strict";` al inicio del archivo, asignar una variable no declarada produce un error la primera vez que se usa.

> **Un error en la base de datos detiene el servidor.** [db.connection.js](shop/src/utils/db.connection.js#L17), líneas 17 a 26, y los tres controladores.
> **Por qué está mal:** `mysql2/promise` trabaja con promesas, así que la función que recibe `getConnection` nunca se ejecuta: la conexión no se libera, y si MySQL está apagado el programa termina al iniciar. Express 4 tampoco atrapa los errores de una función `async`.
> **Cómo mejorarlo:** usar la promesa y enviar los errores al manejador de Express:
>
> ```js
> // db.connection.js
> pool.getConnection()
>     .then(connection => connection.release())
>     .catch(error => console.log(`Error en la conexión: ${error.message}`));
>
> // En cada ruta
> router.get('', async (request, response, next) => {
>     try {
>         await brandService.findAll(response);
>     } catch (error) {
>         next(error);
>     }
> });
>
> // index.js, después de las rutas
> API.use((error, request, response, next) => {
>     console.error(error);
>     response.status(500).json({ msg: 'Error interno', stt: 'ERROR', code: 500 });
> });
> ```

> **Registrar un producto responde 200.** [product.service.js](shop/src/modules/product/product.service.js#L28), línea 28.
> **Por qué está mal:** al crear un recurso se responde 201, como ya hacen las marcas.
> **Cómo mejorarlo:** `customResponse.getOk(response, 201, undefined)`.

### Mejoras opcionales

- Validar que `name` no llegue vacío antes de guardar.
- Declarar `body` dentro de cada función de [custom.response.js](shop/src/utils/custom.response.js#L2). Aquí no provoca errores, porque la respuesta se envía de inmediato, pero no necesita ser compartida.
- Quitar las importaciones que no se usan: `route` en `index.js` y `request` y `response` en los módulos.
- Responder con código 204 a las peticiones `OPTIONS`, o usar el paquete `cors`.

Se probó una versión con estas correcciones. Los resultados fueron los esperados y el servidor siguió activo cuando la base de datos falló.

### Configuración modificada

- `.env.example` sustituye al archivo con los datos de conexión.
- La ruta base es `/shop/api/v1`. La original terminaba en `vi`.

## Conceptos para repasar

- [Express](../../Guia%20de%20estudio%20-%20Teoria.md#3-express)
- [Promesas y async/await](../../Guia%20de%20estudio%20-%20Teoria.md#6-promesas-y-asyncawait)
- [Manejo de errores](../../Guia%20de%20estudio%20-%20Teoria.md#8-manejo-de-errores)
- [Conexión con MySQL](../../Guia%20de%20estudio%20-%20Teoria.md#7-conexión-con-mysql)

[Volver a los trabajos](../README.md)
