# Aplicaciones web orientadas a servicios

La materia enseña a construir una API y a consumirla desde una página web. Empieza con los servicios web y HTTP, sigue con Spring Boot y termina con Node.js.

**Cuatrimestre:** 4to
**Tecnologías:** Java 17, Spring Boot, MySQL, Node.js, Express, JavaScript y Bootstrap

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Servicios web, HTTP y Bootstrap | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | API con Spring Boot | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) · [Apunte](Unidad-2/Apuntes/1.%20categorias-y-productos/README.md) · [Examen](Unidad-2/Examenes/1.%20departamentos-y-empleados/README.md) |
| 3 | API con Node.js y Express | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 1 a 3 | Proyecto integrador | [Seguimiento de proyectos](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Estándares de los servicios web](Unidad-1/Trabajos/1.%20estandares-de-servicios-web/README.md) | SOAP, WSDL, UDDI y REST | Cumple parcialmente |
| 1 | [Bootstrap: ejercicio en clase](Unidad-1/Trabajos/2.%20bootstrap-en-clase/README.md) | Cuadrícula, formulario y tabla | Cumple parcialmente |
| 1 | [Bootstrap: tarjeta de Pokémon](Unidad-1/Trabajos/3.%20bootstrap-pokemon/README.md) | Componentes y diseño adaptable | Cumple parcialmente |
| 1 | [Comparación de SOAP y REST](Unidad-1/Trabajos/4.%20soap-y-rest/README.md) | Elegir entre dos tipos de servicio | Cumple parcialmente |
| 1 | [JSON, CORS y HTTP](Unidad-1/Trabajos/5.%20json-cors-y-http/README.md) | Bases para consumir una API | Cumple parcialmente |
| 1 | [Git, GitHub y GitHub Pages](Unidad-1/Trabajos/6.%20git-y-github-pages/README.md) | Ramas, conflictos y publicación | Cumple parcialmente |
| 2 | [Introducción a Spring Boot](Unidad-2/Trabajos/1.%20introduccion-a-spring-boot/README.md) | JPA, ORM y anotaciones | Cumple parcialmente |
| 2 | [API de marcas y autos](Unidad-2/Trabajos/2.%20api-marcas-y-autos/README.md) | CRUD con una relación | Cumple parcialmente |
| 2 | [API y cliente web de empleados](Unidad-2/Trabajos/3.%20crud-de-empleados/README.md) | Tipos de relación y consumo desde una página | Cumple parcialmente |
| 2 | [Paquetería con Spring Security y JWT](Unidad-2/Trabajos/4.%20paqueteria-con-jwt/README.md) | Inicio de sesión, roles y permisos | Cumple parcialmente |
| 2 | [Categorías y productos](Unidad-2/Apuntes/1.%20categorias-y-productos/README.md) | Apunte: CRUD con cambio de estado | Cumple parcialmente |
| 2 | [Departamentos y empleados](Unidad-2/Examenes/1.%20departamentos-y-empleados/README.md) | Examen: CRUD con respuestas uniformes | Cumple parcialmente |
| 3 | [Introducción a Node.js](Unidad-3/Trabajos/1.%20introduccion-a-nodejs/README.md) | Node.js, npm, Express y herramientas | Cumple parcialmente |
| 3 | [API de una tienda con Express](Unidad-3/Trabajos/2.%20api-tienda-express/README.md) | CRUD de categorías, marcas y productos | Cumple parcialmente |
| 1 a 3 | [Seguimiento de proyectos](Proyecto-integrador/README.md) | API con roles y cliente web | Cumple parcialmente |

## Cómo ejecutar los programas

| Tipo | Qué necesitas | Cómo se inicia |
|---|---|---|
| Páginas | Un navegador e internet para cargar Bootstrap | Abrir `index.html` |
| API con Spring Boot | Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL | `mvn spring-boot:run` en la carpeta `api` |
| API con Express | [Node.js](https://nodejs.org/) 18 o posterior y MySQL | `npm install` y `npm run dev` |

Antes de iniciar una API hay que crear su base de datos y copiar `.env.example` con el nombre `.env`. El README de cada trabajo indica los datos que lleva.
