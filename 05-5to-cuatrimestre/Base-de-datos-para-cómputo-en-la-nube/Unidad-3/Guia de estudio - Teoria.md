# Unidad 3 — Publicar una aplicación en la nube

Qué servicios de Amazon Web Services (AWS) se usan para publicar una base de datos, una API y una página, y cómo se conectan de forma segura.

## Tabla de Contenidos

1. [Tipos de nube](#1-tipos-de-nube)
2. [Modelos de servicio](#2-modelos-de-servicio)
3. [Servicios que se usan en la unidad](#3-servicios-que-se-usan-en-la-unidad)
4. [EC2: servidores virtuales](#4-ec2-servidores-virtuales)
5. [Grupos de seguridad](#5-grupos-de-seguridad)
6. [RDS: bases de datos administradas](#6-rds-bases-de-datos-administradas)
7. [Publicar la página: S3 y Amplify](#7-publicar-la-página-s3-y-amplify)
8. [Publicar la API: Elastic Beanstalk](#8-publicar-la-api-elastic-beanstalk)
9. [API Gateway y HTTPS](#9-api-gateway-y-https)
10. [Arquitectura completa](#10-arquitectura-completa)
11. [Costos](#11-costos)
12. [Seguridad](#12-seguridad)
13. [Errores frecuentes](#13-errores-frecuentes)
14. [Preguntas de repaso](#14-preguntas-de-repaso)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Tipos de nube

| Tipo | De quién es la infraestructura | Cuándo conviene |
|---|---|---|
| **Pública** | De un proveedor, como AWS, Azure o Google Cloud. La comparten muchos clientes | Casi cualquier proyecto nuevo |
| **Privada** | De uso exclusivo de una organización | Datos muy delicados o reglas estrictas |
| **Híbrida** | Combina una pública con una privada o con un centro de datos propio | Una empresa que se mueve a la nube poco a poco |

---

## 2. Modelos de servicio

Indican qué parte administras tú y cuál el proveedor.

| Modelo | Tú te encargas de | El proveedor se encarga de | Ejemplo |
|---|---|---|---|
| **IaaS**, infraestructura | Sistema operativo, programas, aplicación y datos | Equipos, red y virtualización | EC2 |
| **PaaS**, plataforma | Aplicación y datos | También el sistema y su actualización | Elastic Beanstalk, RDS |
| **SaaS**, programa listo | Tus datos y tu cuenta | Todo lo demás | Gmail, Canva |

Entre más administra el proveedor, menos trabajo hay, pero también menos control.

**Responsabilidad compartida.** AWS protege el edificio, los equipos y la red. Tú proteges lo que configuras: contraseñas, permisos, puertos abiertos y datos. La mayoría de los problemas viene de esta segunda parte.

---

## 3. Servicios que se usan en la unidad

| Servicio | Para qué sirve |
|---|---|
| **EC2** | Servidores virtuales |
| **RDS** | Bases de datos relacionales administradas |
| **S3** | Guardar archivos. También publica páginas estáticas |
| **Amplify** | Publicar páginas hechas con React, Vue o similares |
| **Elastic Beanstalk** | Publicar una API sin configurar el servidor a mano |
| **API Gateway** | Puerta de entrada a la API, con HTTPS |

---

## 4. EC2: servidores virtuales

Una **instancia** es un servidor virtual. Al crearla se elige:

| Opción | Qué es |
|---|---|
| **AMI** | La imagen con el sistema operativo |
| **Tipo de instancia** | Cuánta memoria y procesador tiene, por ejemplo `t3.micro` |
| **Par de claves** | Los archivos para entrar por SSH, en lugar de una contraseña |
| **Grupo de seguridad** | Qué conexiones acepta |
| **Almacenamiento** | El tamaño del disco |
| **Datos de usuario** | Un guion que se ejecuta una vez, al crearla |

**Conectarse**

```bash
ssh -i mi-clave.pem ec2-user@DIRECCION_DEL_SERVIDOR
```

`ec2-user` es el usuario de Amazon Linux. En Ubuntu es `ubuntu`.

**La dirección cambia.** La IP pública de una instancia es distinta cada vez que se detiene y se inicia. Una **IP elástica** es una dirección fija que se le asigna.

> **Amazon Linux 2 dejó de tener soporte el 30 de junio de 2026.** Ya no recibe correcciones de seguridad. Para algo nuevo se usa **Amazon Linux 2023**. Cambian algunos comandos: usa `dnf` y no existe `amazon-linux-extras`.

---

## 5. Grupos de seguridad

Un **grupo de seguridad** es un firewall. Todo lo que no se permite queda bloqueado. Cada regla de entrada dice el puerto y desde dónde se acepta.

| Puerto | Servicio | Desde dónde permitirlo |
|---|---|---|
| 22 | SSH | Solo tu IP |
| 80 y 443 | HTTP y HTTPS | Cualquier lugar, `0.0.0.0/0` |
| 3306 | MySQL | Solo el grupo de seguridad de la API |
| 3389 | Escritorio remoto de Windows | Solo tu IP |

**Un grupo puede ser el origen de otro.** Así se conecta la API con la base sin escribir direcciones, que además cambian:

```mermaid
flowchart LR
    U(["Usuarios"]) -->|"80 y 443"| A["Grupo de la API"]
    A -->|"3306"| B["Grupo de la base"]
    U -. "bloqueado" .-> B
```

---

## 6. RDS: bases de datos administradas

RDS instala, actualiza y respalda la base. Tú creas las tablas y los usuarios.

| | MySQL en EC2 | MySQL en RDS |
|---|---|---|
| Instalar y actualizar | Tú | AWS |
| Respaldos | Tú los programas | Automáticos, si se activan |
| Entrar al servidor | Sí | No |
| Costo | Menor | Mayor |

**Endpoint.** Es la dirección de la base. Va en el campo *Host* y en las variables de la API.

**Acceso público o privado**

| | Público | Privado |
|---|---|---|
| Quién puede llegar | Cualquiera que permita el grupo de seguridad | Solo lo que está en la misma red de AWS |
| Cómo te conectas desde tu equipo | Directo | A través de un túnel SSH |
| Para qué | Pruebas cortas | Cualquier proyecto real |

**Túnel SSH.** Se entra por un servidor EC2 que sí ve la base:

```bash
ssh -i mi-clave.pem -L 3307:ENDPOINT_DE_LA_BASE:3306 ec2-user@DIRECCION_DEL_SERVIDOR
```

Mientras esa terminal esté abierta, la base responde en `127.0.0.1:3307` de tu equipo. DataGrip hace lo mismo con la opción *Use SSH tunnel*.

> **Elige una versión con soporte.** El soporte normal de MySQL 8.0 en RDS terminó el 31 de julio de 2026 y desde agosto tiene un cargo adicional. La opción actual es 8.4 o posterior.

---

## 7. Publicar la página: S3 y Amplify

Una página hecha con React se convierte en archivos estáticos con `npm run build`. Con Vite quedan en la carpeta `dist`. No se sube el código fuente.

| | S3 | Amplify |
|---|---|---|
| Qué es | Almacenamiento con opción de sitio web | Servicio para publicar páginas |
| HTTPS | No directamente. Se agrega con CloudFront | Incluido |
| Cómo se sube | Archivos sueltos | Un `.zip` o desde un repositorio |
| Conviene para | Archivos y sitios sencillos | Aplicaciones de React |

**Permitir la lectura en S3.** AWS recomienda una política del bucket en lugar de permisos por archivo (ACL):

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Principal": "*",
      "Action": "s3:GetObject",
      "Resource": "arn:aws:s3:::NOMBRE_DEL_BUCKET/*"
    }
  ]
}
```

Con esto, cualquiera puede leer todo el bucket. No debe tener nada más que la página.

**Rutas de React.** Si la aplicación usa rutas como `/animales`, el servidor busca un archivo con ese nombre y responde 404. Se corrige devolviendo `index.html`:

- En S3, poner `index.html` también como documento de error.
- En Amplify, agregar una regla de reescritura hacia `/index.html`.

---

## 8. Publicar la API: Elastic Beanstalk

Recibe el código, crea los servidores y lo pone en marcha.

| | Node.js | Spring Boot |
|---|---|---|
| Qué se sube | `.zip` del proyecto, sin `node_modules` ni `.env` | El `.jar` de `target` |
| Cómo inicia | `npm start` | `java -jar` |
| Puerto | El de la variable `PORT` | 5000 |

**El puerto no se escribe fijo.** La API debe leerlo de una variable:

```javascript
const PORT = process.env.PORT || 3000
```

```properties
server.port=${PORT:5000}
```

**Las contraseñas van en las propiedades del entorno**, dentro de Elastic Beanstalk. No van en el código ni en el `.zip`.

---

## 9. API Gateway y HTTPS

La dirección que da Elastic Beanstalk usa **HTTP**. Una página publicada en Amplify usa **HTTPS**, y el navegador bloquea las peticiones de una página segura a una API que no lo es. A eso se le llama *contenido mixto*.

**API Gateway** da una dirección con HTTPS y pasa cada petición a la API:

```mermaid
flowchart LR
    P["Página<br/>https"] -->|"https"| G["API Gateway"]
    G -->|"http"| B["Elastic Beanstalk"]
    P -. "bloqueado por<br/>el navegador" .-> B
```

| Parte | Qué es | Ejemplo |
|---|---|---|
| **Ruta** | Método y dirección que recibe | `GET /api/especies` |
| **Integración** | A dónde la envía | `http://…/api/especies` |
| **Etapa** | Versión publicada | `$default` |

Una ruta con parámetro se escribe entre llaves en los dos lados: `/api/especies/{id}`.

**Todas las rutas a la vez.** En lugar de crear una por una:

| | Valor |
|---|---|
| Ruta | `ANY /{proxy+}` |
| Integración | `http://DIRECCION_DE_LA_API/{proxy}` |

**API Gateway no protege la API por sí solo.** La dirección de Elastic Beanstalk sigue abierta. La API debe seguir revisando quién hace cada petición.

---

## 10. Arquitectura completa

```mermaid
flowchart LR
    U(["Usuario"]) --> F["Amplify o S3<br/>página"]
    U -->|"peticiones"| G["API Gateway"]
    G --> E["Elastic Beanstalk<br/>API"]
    E -->|"3306"| R[("RDS<br/>MySQL")]
    D(["Tu equipo"]) -->|"SSH"| C["EC2"]
    C -->|"túnel"| R
```

**Orden para publicar**

1. La base en RDS y sus tablas.
2. La API en Elastic Beanstalk, con las variables de la base.
3. La regla que permite a la API entrar a la base.
4. Las rutas en API Gateway.
5. La página, compilada con la dirección de API Gateway.

Se empieza por la base porque cada parte necesita la dirección de la anterior.

---

## 11. Costos

| Recurso | Cuándo se cobra |
|---|---|
| Instancia de EC2 | Mientras está encendida |
| Disco | Aunque la instancia esté detenida |
| Dirección IPv4 pública | Por hora, se use o no. Incluye las elásticas |
| RDS | Por hora encendida, más el disco |
| S3 | Por espacio y peticiones |

- Las cuentas nuevas tienen beneficios gratuitos con límites. Revísalos antes de crear algo.
- Crea una **alerta de presupuesto** el primer día.
- Al terminar una práctica, **elimina** los recursos. Detenerlos no quita todos los cobros. RDS, además, vuelve a encender una base detenida después de 7 días.

---

## 12. Seguridad

- **Nunca compartas la clave privada** (`.pem`). Quien la tenga puede entrar al servidor. No se entrega en una tarea ni se sube a un repositorio.
- No uses `root` para conectar la aplicación. Crea un usuario con permisos solo sobre su base.
- No dejes la base con acceso público ni el puerto 3306 abierto a todos.
- Guarda las contraseñas en variables de entorno.
- Antes de compartir una captura revisa que no muestre contraseñas, direcciones, claves ni el número de cuenta.
- Si una credencial se expuso, cámbiala. Borrar la imagen o el archivo no basta.

---

## 13. Errores frecuentes

| Síntoma | Causa probable | Qué revisar |
|---|---|---|
| La conexión se queda esperando | El grupo de seguridad bloquea el puerto | Reglas de entrada |
| `Connection refused` | Llega al servidor, pero nada escucha en ese puerto | Si el servicio está encendido |
| `Permission denied (publickey)` | Clave o usuario equivocado | Archivo `.pem` y `ec2-user` |
| El sitio deja de abrir al reiniciar la instancia | Cambió la IP | Asignar una IP elástica |
| Elastic Beanstalk muestra 502 | La API no inició o usa otro puerto | Registros y variable `PORT` |
| La página carga, pero no muestra datos | CORS, contenido mixto o dirección incorrecta | Consola del navegador |
| 404 al recargar una ruta de React | El servidor busca un archivo | Reescritura a `index.html` |
| 403 en S3 | El archivo no es público | Bloqueo de acceso y política |

---

## 14. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre IaaS y PaaS?</summary>

En IaaS administras el sistema operativo y los programas, como en EC2. En PaaS solo te ocupas de la aplicación y sus datos, como en Elastic Beanstalk.

</details>

<details>
<summary>¿Por qué se usa el grupo de seguridad de la API como origen y no su IP?</summary>

Porque la IP puede cambiar y puede haber varios servidores. El grupo incluye a todos los que pertenecen a él.

</details>

<details>
<summary>¿Cómo te conectas a una base de RDS que no tiene acceso público?</summary>

Con un túnel SSH a través de una instancia de EC2 que esté en la misma red y que la base permita.

</details>

<details>
<summary>Una página en Amplify no puede llamar a una API en Elastic Beanstalk. ¿Por qué?</summary>

Porque la página usa HTTPS y la API, HTTP. El navegador bloquea ese contenido mixto. API Gateway da una dirección HTTPS.

</details>

<details>
<summary>¿Por qué no se incluye node_modules en el .zip?</summary>

Porque Elastic Beanstalk instala las dependencias con `package.json`. Además, algunas dependen del sistema operativo y las de Windows podrían no funcionar en Linux.

</details>

<details>
<summary>¿Detener una instancia evita todos los cobros?</summary>

No. Se siguen cobrando el disco y la IP elástica. Hay que eliminarlos si ya no se usan.

</details>

---

## 15. Para profundizar

- [Guía de EC2](https://docs.aws.amazon.com/es_es/AWSEC2/latest/UserGuide/concepts.html)
- [Guía de RDS](https://docs.aws.amazon.com/es_es/AmazonRDS/latest/UserGuide/Welcome.html)
- [Sitios estáticos en S3](https://docs.aws.amazon.com/es_es/AmazonS3/latest/userguide/WebsiteHosting.html)
- [Elastic Beanstalk](https://docs.aws.amazon.com/es_es/elasticbeanstalk/latest/dg/Welcome.html)
- [API Gateway](https://docs.aws.amazon.com/es_es/apigateway/latest/developerguide/http-api.html)

[Trabajos de la unidad](Trabajos/README.md) · [Apuntes](Apuntes/README.md) · [Examen](Examenes/1.%20despliegue-completo/README.md) · [Volver a la materia](../README.md)
