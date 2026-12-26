# API de Node.js en Elastic Beanstalk

API de una taquería con Express y MySQL. Primero se ejecuta en tu equipo y después se publica en AWS.

## La API

| Método y ruta | Qué hace | Respuestas |
|---|---|---|
| `GET /` | Indica que la API está encendida | 200 |
| `GET /tacos` | Lista los tacos | 200 |
| `GET /tacos/:id` | Muestra uno | 200, 404 |
| `POST /tacos` | Agrega uno | 201, 400 |
| `PUT /tacos/:id` | Lo cambia | 200, 400, 404 |
| `DELETE /tacos/:id` | Lo elimina | 204, 404 |

```text
api/
├── index.js                       inicia la API y une las partes
├── routes/tacos.js                qué función atiende cada ruta
├── controllers/tacos.controller.js   consulta la base y responde
├── helpers/mysql-config.js        conexión con MySQL
├── taqueria.sql                   base, tabla y datos de ejemplo
└── .env.example                   variables que necesita
```

El cuerpo de `POST` y `PUT` es JSON. `descripcion` es opcional:

```json
{ "nombre": "Bistec", "precio": 19.5, "descripcion": "Asado" }
```

## En tu equipo

Necesitas [Node.js](https://nodejs.org/) 20 o posterior y MySQL.

1. Ejecuta [taqueria.sql](api/taqueria.sql).
2. En la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.
3. Inicia la API:

   ```bash
   npm install
   npm run dev
   ```

`dev` usa `node --watch`, que reinicia la API al guardar un cambio.

**Comprobado con:** Node.js 24 y MySQL 8.0.36, en un equipo local. Se probaron todas las rutas con datos correctos, datos incompletos e identificadores que no existen.

## En AWS

### 1. Base de datos

Crea una instancia de MySQL en RDS y ejecuta `taqueria.sql` ahí. Los pasos están en [EC2 y RDS](../../Trabajos/1.%20ec2-y-rds/README.md).

### 2. Preparar el código

Comprime el **contenido** de `api`, sin `node_modules` ni `.env`. `package.json` debe quedar en el primer nivel del `.zip`.

### 3. Crear la aplicación

1. En **Elastic Beanstalk**, presiona **Crear aplicación** y escribe un nombre.
2. Elige la plataforma Node.js:

   <img src="imagenes/plataforma-nodejs.webp" alt="Plataforma administrada Node.js en Elastic Beanstalk" width="520">

3. Sube el `.zip` y escribe una etiqueta de versión:

   <img src="imagenes/cargar-el-codigo.webp" alt="Opción para cargar el código con la etiqueta de versión 1.0" width="560">

4. En **Valores preestablecidos**, elige **Instancia única**. Es la opción de la capa gratuita.
5. En **Acceso al servicio**, elige los roles. En un laboratorio de AWS Academy son `LabRole` y `LabInstanceProfile`.
6. En **Propiedades del entorno**, agrega `DBHOST`, `DBUSER`, `DBPASS`, `DBNAME` y `DBPORT`. No agregues `PORT`.
7. Revisa el resumen y envíalo. Tarda varios minutos.

### 4. Permitir el paso a la base

1. En los **Eventos** del entorno aparece el grupo de seguridad que se creó. Copia su nombre.
2. En el grupo de seguridad de la base, agrega una regla: puerto 3306 y, como origen, ese grupo.
3. Abre el dominio del entorno y agrega `/tacos`.

## Qué observar

- La API lee el puerto de `PORT`. Si se escribe fijo, Elastic Beanstalk responde 502.
- Los errores de la base se guardan en el registro del servidor. La respuesta solo dice que hubo un error, porque el mensaje original muestra la consulta y los nombres de las tablas.
- `express.json()` va antes de las rutas. Sin él, `POST` y `PUT` fallan porque `req.body` no existe.
- `precio` es `DECIMAL`. `DOUBLE` puede guardar 19.9 como 19.899999.
- La API no pide iniciar sesión. Cualquiera con la dirección puede borrar un taco: es solo una práctica.

[Teoría: Elastic Beanstalk](../../Guia%20de%20estudio%20-%20Teoria.md#8-publicar-la-api-elastic-beanstalk) · [Volver a los apuntes](../README.md)
