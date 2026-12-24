# Aplicaciones web

La materia va de una página estática a una aplicación completa con Java: HTML, CSS y JavaScript en el navegador, servlets y JSP en el servidor, y MySQL para guardar los datos.

**Cuatrimestre:** 3ro
**Tecnologías:** HTML, CSS, JavaScript, Java 17, Servlets, JSP, Apache Tomcat, Maven y MySQL

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Cómo funciona la web, herramientas y cifrado | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | HTML, CSS, JavaScript y usabilidad | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajo](Unidad-2/Trabajos/1.%20investigacion-web/README.md) |
| 3 | Aplicaciones con servlets, JSP y MySQL | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) · [Apunte](Unidad-3/Apuntes/1.%20validacion-de-formulario/README.md) |
| 4 | Hosting, dominios y publicación | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajo](Unidad-4/Trabajos/1.%20hosting-y-protocolos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Entorno de Java web](Unidad-1/Trabajos/1.%20entorno-java-web/README.md) | Instalar JDK, Tomcat e IntelliJ | Cumple parcialmente |
| 1 | [Cifrado y encriptación](Unidad-1/Trabajos/2.%20cifrado-y-encriptacion/README.md) | Cifrado simétrico, asimétrico y hash | Cumple parcialmente |
| 2 | [Investigación web](Unidad-2/Trabajos/1.%20investigacion-web/README.md) | Diez temas de desarrollo web | Cumple parcialmente |
| 3 | [Cajas con flexbox](Unidad-3/Trabajos/1.%20cajas-flexbox/README.md) | Centrar y adaptar a teléfono | Cumple |
| 3 | [Página de presentación](Unidad-3/Trabajos/2.%20presentacion/README.md) | Estructura HTML, listas e imágenes | Cumple parcialmente |
| 3 | [JavaScript y el DOM](Unidad-3/Trabajos/3.%20javascript-dom/README.md) | Cambiar la página con un clic | Cumple |
| 3 | [Lista de usuarios con JSP](Unidad-3/Trabajos/4.%20lista-usuarios-jsp/README.md) | Servlet, DAO y MySQL | No cumple |
| 3 | [CRUD de usuarios con foto](Unidad-3/Trabajos/5.%20crud-usuarios-con-foto/README.md) | Alta, lista, edición, borrado y archivos | Cumple parcialmente |
| 3 | [Singleton y pool de conexiones](Unidad-3/Trabajos/6.%20singleton-y-pool/README.md) | Patrones para administrar objetos | Cumple parcialmente |
| 3 | [Validación de un formulario](Unidad-3/Apuntes/1.%20validacion-de-formulario/README.md) | Revisar datos con JavaScript | Cumple parcialmente |
| 4 | [Hosting y protocolos](Unidad-4/Trabajos/1.%20hosting-y-protocolos/README.md) | Tipos de hosting, FTP, SFTP y SSH | Cumple parcialmente |

## Cómo ejecutar los proyectos

**Páginas sin servidor** (cajas, presentación, JavaScript y formulario): abre `index.html` en el navegador.

**Proyectos con Java:**

| Programa | Versión |
|---|---|
| JDK | 17 |
| Apache Tomcat | **10.1**. Con la 9 o la 8.5 los servlets responden 404 |
| MySQL | 8.0 |

Maven no hace falta: cada proyecto incluye `mvnw`. Los pasos y la base de datos están en el README de cada uno.

Los datos de conexión van en `db_connection.properties`, que no se sube. Cada proyecto trae un archivo `.example` con lo que debe contener.
