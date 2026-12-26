# Base de datos para cómputo en la nube

La materia enseña a trabajar con bases de datos no relacionales y a publicar una aplicación completa en la nube. Empieza con MongoDB, sigue con agregación y archivos, y termina con los servicios de AWS.

**Cuatrimestre:** 5to
**Tecnologías:** MongoDB, Firebase, Amazon Web Services, Node.js, Express, Spring Boot y React

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Bases NoSQL y consultas en MongoDB | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) · [Apunte](Unidad-1/Apuntes/1.%20consultas-de-clase/README.md) · [Exámenes](Unidad-1/Examenes/README.md) |
| 2 | Agregación, índices, archivos y Firebase | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) · [Apuntes](Unidad-2/Apuntes/README.md) |
| 3 | Publicar una aplicación en AWS | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) · [Apuntes](Unidad-3/Apuntes/README.md) · [Examen](Unidad-3/Examenes/1.%20despliegue-completo/README.md) |
| 1 a 3 | Proyecto integrador | [Registro de animales](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Investigación: bases NoSQL](Unidad-1/Trabajos/1.%20investigacion-nosql/README.md) | Tipos de bases no relacionales y sus gestores | Cumple parcialmente |
| 1 | [Consultas con MQL](Unidad-1/Trabajos/2.%20consultas-mql/README.md) | `find` sobre propiedades de Airbnb | Cumple parcialmente |
| 1 | [CRUD de productos](Unidad-1/Trabajos/3.%20crud-de-productos/README.md) | Insertar, consultar, cambiar y borrar | Cumple parcialmente |
| 1 | [CRUD de videojuegos](Unidad-1/Trabajos/4.%20crud-de-videojuegos/README.md) | Promedios y arreglos | Incompleto |
| 1 | [Repaso: lugares turísticos](Unidad-1/Trabajos/5.%20repaso-lugares-turisticos/README.md) | Todo lo de la unidad | Cumple parcialmente |
| 1 | [Pokédex](Unidad-1/Examenes/1.%20pokedex/README.md) | Examen: consultas, cursores y cambios | Cumple parcialmente |
| 1 | [Ítems de Minecraft](Unidad-1/Examenes/2.%20items-de-minecraft/README.md) | Examen de recuperación | Cumple parcialmente |
| 2 | [Manual de MongoDB](Unidad-2/Trabajos/1.%20manual-de-mongodb/README.md) | Instalar el servidor y mover bases | Cumple parcialmente |
| 2 | [Agregación: películas](Unidad-2/Trabajos/2.%20agregacion-peliculas/README.md) | Agrupar, promediar y ordenar | Cumple parcialmente |
| 2 | [Agregación: Airbnb](Unidad-2/Trabajos/3.%20agregacion-airbnb/README.md) | Fechas, arreglos y coordenadas | Cumple parcialmente |
| 2 | [Marcas y piezas](Unidad-2/Trabajos/4.%20lookup-marcas-y-piezas/README.md) | Unir colecciones con `$lookup` | Cumple |
| 3 | [EC2 y RDS](Unidad-3/Trabajos/1.%20ec2-y-rds/README.md) | Servidor virtual, IP fija y base administrada | Cumple parcialmente |
| 3 | [MySQL en EC2](Unidad-3/Trabajos/2.%20ec2-con-mysql/README.md) | Instalar una base en un servidor propio | Cumple parcialmente |
| 3 | [Despliegue completo](Unidad-3/Examenes/1.%20despliegue-completo/README.md) | Examen: publicar base, API y página | Sin calificar |
| 1 a 3 | [Registro de animales](Proyecto-integrador/README.md) | API con sesión, MongoDB y React | Cumple parcialmente |

## Cómo ejecutar los trabajos

| Tipo | Qué necesitas | Cómo se inicia |
|---|---|---|
| Consultas `.js` | [MongoDB](https://www.mongodb.com/try/download/community) y [mongosh](https://www.mongodb.com/try/download/shell) | Copiar cada consulta en `mongosh` |
| API con Express | [Node.js](https://nodejs.org/) 20 o posterior | `npm install` y `npm start` |
| Proyecto integrador | Java 17, [Maven](https://maven.apache.org/download.cgi), Node.js y MongoDB | Los pasos están en su README |

Las consultas también se pueden ejecutar en MongoDB Compass o DataGrip. En `mongosh`, cuando una línea empieza con un punto, como `.sort(...)`, escribe antes `.editor`, pega la consulta completa y presiona `Ctrl + D`.

### Datos de ejemplo

Varios trabajos usan las bases de ejemplo de MongoDB: `sample_mflix`, `sample_airbnb`, `sample_training` y `sample_analytics`. Hay dos formas de tenerlas:

- **En Atlas:** en el menú de tu clúster, elige **Load Sample Dataset**.
- **En tu equipo:** descarga el [archivo de ejemplo](https://atlas-education.s3.amazonaws.com/sampledata.archive), de unos 400 MB, y restáuralo con las [herramientas de MongoDB](https://www.mongodb.com/try/download/database-tools):

  ```bash
  mongorestore --archive=sampledata.archive
  ```

La instalación se explica en el [manual de MongoDB](Unidad-2/Trabajos/1.%20manual-de-mongodb/README.md).
