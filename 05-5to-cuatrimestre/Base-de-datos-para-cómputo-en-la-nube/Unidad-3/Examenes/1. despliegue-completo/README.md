# Examen: despliegue completo

Examen práctico de la unidad. Se recibe una aplicación terminada y hay que publicarla completa en AWS: base de datos, API y página.

## Objetivo

Hay cuatro versiones. Todas llevan RDS, Elastic Beanstalk y API Gateway. Cambian la página y la forma de entrar a la base:

| Versión | Aplicación | Página en | Acceso a la base |
|---|---|---|---|
| 1 | Inventario | S3 | Público |
| 2 | Blog personal | Amplify | Privado, por SSH |
| 3 | Reservaciones | S3 | No se indica |
| 4 | Gestor de tareas | Amplify | Por SSH |

El código y los datos de cada aplicación los entrega el examen, por lo que no se incluyen aquí.

## Cómo se resuelve

```mermaid
flowchart LR
    A["1. RDS"] --> B["2. Elastic Beanstalk"] --> C["3. Regla entre grupos"] --> D["4. API Gateway"] --> E["5. Página"]
```

### 1. Base de datos

1. Crea la instancia de MySQL en RDS. Elige el acceso público o privado que pida la versión.
2. Permite el puerto 3306:
   - Público: solo desde tu IP.
   - Privado: desde el grupo de seguridad de un servidor de EC2, y conéctate con un [túnel SSH](../../Guia%20de%20estudio%20-%20Teoria.md#6-rds-bases-de-datos-administradas).
3. Ejecuta el guion que crea la base y sus tablas.

### 2. API

1. Revisa que lea el puerto y los datos de la base desde variables de entorno.
2. Comprime el proyecto sin `node_modules` ni `.env`.
3. Crea la aplicación en Elastic Beanstalk y agrega las variables.
4. En el grupo de seguridad de la base, permite el 3306 desde el grupo que creó Elastic Beanstalk.
5. Prueba cada ruta en el navegador o en Postman.

Los pasos con imágenes están en [API de Node.js en Elastic Beanstalk](../../Apuntes/4.%20api-nodejs-en-elastic-beanstalk/README.md).

### 3. API Gateway

1. Crea una API HTTP.
2. Agrega cada ruta y su integración, o una sola con `ANY /{proxy+}`.
3. Prueba las mismas rutas con la dirección HTTPS.

Los pasos están en [API Gateway](../../Apuntes/6.%20api-gateway/README.md).

### 4. Página

1. Escribe la dirección de **API Gateway** en `config.js` o en `.env`, según la versión.
2. Si usa React, ejecuta `npm run build` **después** de cambiar la dirección. Vite la guarda dentro de los archivos al compilar.
3. Publícala en S3 o en Amplify. Los pasos están en [Sitio en S3 y Amplify](../../Apuntes/3.%20sitio-en-s3-y-amplify/README.md).

## Lista para comprobar

- [ ] La base acepta conexiones de la API y no de cualquier dirección.
- [ ] La API responde en Elastic Beanstalk.
- [ ] Las mismas rutas responden en API Gateway.
- [ ] La página muestra datos, y la consola del navegador no tiene errores de CORS.
- [ ] Se puede agregar, cambiar y borrar un registro desde la página.
- [ ] Al recargar una ruta interna no aparece 404.

## Revisión del trabajo

**Resultado:** Sin calificar. No se conserva la solución entregada, así que no hay una calificación que revisar. Esta guía explica cómo se resuelve.
**Comprobado con:** los pasos de los apuntes de la unidad. No se publicó de nuevo en AWS.

### Qué cuidar

> **Usar la dirección de Elastic Beanstalk en la página.**
> **Por qué está mal:** en Amplify la página es HTTPS y el navegador bloquea la API en HTTP. En S3 podría funcionar, pero el examen pide API Gateway.
> **Cómo mejorarlo:** usar siempre la dirección de API Gateway.

> **Dejar la base abierta a todos.**
> **Por qué está mal:** «permitir conexiones entrantes» no significa permitirlas desde `0.0.0.0/0`.
> **Cómo mejorarlo:** tu IP y el grupo de seguridad de la API.

## Conceptos para repasar

- [Arquitectura completa](../../Guia%20de%20estudio%20-%20Teoria.md#10-arquitectura-completa)
- [Errores frecuentes](../../Guia%20de%20estudio%20-%20Teoria.md#13-errores-frecuentes)

[Teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../../../README.md)
