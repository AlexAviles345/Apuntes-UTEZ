# Aplicaciones web para I4.0

La materia enseña a construir aplicaciones web para empresas: una API en Java que guarda y protege los datos, y una página en React que los muestra.

**Cuatrimestre:** 5to
**Tecnologías:** Java, Spring Boot, Spring Security, MySQL, JavaScript, React, Vite y Tailwind CSS

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | APIs seguras con Spring Boot | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Spring Boot paso a paso](Unidad-1/Guia%20de%20estudio%20-%20Spring%20Boot%20paso%20a%20paso.md) · [Spring Boot en la práctica](Unidad-1/Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md) · [Trabajos](Unidad-1/Trabajos/README.md) · [Examen](Unidad-1/Examenes/1.%20estudiantes-y-direcciones/README.md) |
| 2 | React y sus hooks | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) · [Apuntes](Unidad-2/Apuntes/1.%20hooks-basicos/README.md) · [Examen](Unidad-2/Examenes/1.%20registro-con-validacion/README.md) |
| 3 | Aplicaciones completas con React | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Mapa mental: HTTP y HTTPS](Unidad-1/Trabajos/1.%20mapa-mental-http-y-https/README.md) | Protocolos de la web | Cumple parcialmente |
| 1 | [Adventure API](Unidad-1/Trabajos/2.%20adventure-api/README.md) | CRUD con Spring Boot y MySQL | Cumple parcialmente |
| 1 | [Superhéroes, ciudades y poderes](Unidad-1/Trabajos/3.%20superheroes-ciudades-y-poderes/README.md) | Relaciones entre tablas con JPA | Cumple parcialmente |
| 1 | [Superhéroes con Basic Auth](Unidad-1/Trabajos/4.%20superheroes-con-basic-auth/README.md) | Usuario y contraseña en cada petición | Cumple parcialmente |
| 1 | [Superhéroes con JWT](Unidad-1/Trabajos/5.%20superheroes-con-jwt/README.md) | Inicio de sesión con token | Cumple parcialmente |
| 1 | [Estudiantes y direcciones](Unidad-1/Examenes/1.%20estudiantes-y-direcciones/README.md) | Examen: API completa y protegida | Cumple parcialmente |
| 2 | [Lista con useState](Unidad-2/Trabajos/1.%20lista-con-usestate/README.md) | Estado y listas | Cumple parcialmente |
| 2 | [Investigación de hooks](Unidad-2/Trabajos/2.%20investigacion-de-hooks/README.md) | Los hooks de React, con cinco ejemplos | Cumple parcialmente |
| 2 | [Formulario con JSONPlaceholder](Unidad-2/Trabajos/3.%20formulario-con-jsonplaceholder/README.md) | `useRef` y peticiones | Cumple parcialmente |
| 2 | [Registro con validación](Unidad-2/Examenes/1.%20registro-con-validacion/README.md) | Examen: validar un formulario y usar props | Cumple parcialmente |
| 3 | [Contador de segundos](Unidad-3/Trabajos/1.%20contador-de-segundos/README.md) | `setInterval` y estado | Cumple parcialmente |
| 3 | [Buscador de usuarios](Unidad-3/Trabajos/2.%20buscador-de-usuarios/README.md) | Filtrar datos de una API | Cumple parcialmente |
| 3 | [Semáforo](Unidad-3/Trabajos/3.%20semaforo/README.md) | Efectos con tiempo y `useRef` | Cumple |
| 3 | [Usuario aleatorio](Unidad-3/Trabajos/4.%20usuario-aleatorio/README.md) | Carga y errores de una petición | Cumple parcialmente |
| 3 | [Publicaciones con detalles](Unidad-3/Trabajos/5.%20publicaciones-con-detalles/README.md) | Mostrar y ocultar contenido | Cumple parcialmente |
| 3 | [Rutas con React Router](Unidad-3/Trabajos/6.%20rutas-con-react-router/README.md) | Páginas, menú y parámetros | Cumple parcialmente |
| 3 | [Redirección condicional](Unidad-3/Trabajos/7.%20redireccion-condicional/README.md) | Cambiar de página al iniciar sesión | Cumple parcialmente |
| 3 | [Rutas dinámicas](Unidad-3/Trabajos/8.%20rutas-dinamicas/README.md) | Cargar datos según la dirección | Cumple parcialmente |
| 3 | [Barra con Tailwind](Unidad-3/Trabajos/9.%20barra-con-tailwind/README.md) | Estilos con clases | Cumple parcialmente |
| 3 | [Formulario con Yup](Unidad-3/Trabajos/10.%20formulario-con-yup/README.md) | Validar con un esquema | Cumple parcialmente |
| 3 | [Casilla condicional](Unidad-3/Trabajos/11.%20casilla-condicional/README.md) | Campos que dependen de otro | Cumple parcialmente |
| 3 | [Generar un PDF](Unidad-3/Trabajos/12.%20generar-pdf/README.md) | jsPDF y tablas | Cumple parcialmente |
| 3 | [Tabla y PDF](Unidad-3/Trabajos/13.%20tabla-y-pdf/README.md) | Tabla ordenable y exportación | Cumple |

## Cómo ejecutar los trabajos

| Tipo | Qué necesitas | Cómo se inicia |
|---|---|---|
| APIs de la unidad 1 | Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8 | Crear `.env` a partir de `.env.example` y ejecutar `mvn spring-boot:run` |
| Páginas de las unidades 2 y 3 | [Node.js](https://nodejs.org/) 20 o posterior | `npm install` y `npm run dev` |

Las APIs usan el puerto 8080, así que se inicia una a la vez. Los pasos exactos están en el README de cada trabajo.

Las páginas piden datos de prueba a [JSONPlaceholder](https://jsonplaceholder.typicode.com/) y [Random User](https://randomuser.me/), por lo que necesitan internet. Las personas y los correos que aparecen son ficticios.
