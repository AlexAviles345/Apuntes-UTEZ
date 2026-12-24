# Lista de usuarios con JSP y MySQL

Primera aplicación que une las tres capas: un servlet recibe la petición, un DAO consulta MySQL y una JSP muestra la tabla.

## Objetivo

El objetivo se deduce del código: mostrar los usuarios guardados en la base de datos.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Conectar con MySQL | [MySQLConnection.java](PruebaEjemplo/src/main/java/com/utez/edu/pruebaejemplo/utils/MySQLConnection.java) | Cumple |
| Consultar los usuarios | [UsuarioDAO.java](PruebaEjemplo/src/main/java/com/utez/edu/pruebaejemplo/dao/UsuarioDAO.java) | No cumple |
| Mostrar la tabla | [UsuariosLista.jsp](PruebaEjemplo/src/main/webapp/views/UsuariosLista.jsp) | Cumple, pero no recibe datos |
| Agregar, editar y eliminar | Solo están los enlaces | Pendiente |

## Cómo funciona

```mermaid
sequenceDiagram
    participant N as Navegador
    participant S as UsuarioServlet
    participant D as UsuarioDAO
    participant M as MySQL
    participant V as UsuariosLista.jsp
    N->>S: GET /usuario-lista
    S->>D: selectAllUsers()
    D->>M: SELECT * FROM Usuario
    M-->>D: filas
    D-->>S: lista de UsuarioBean
    S->>V: forward con el atributo listUser
    V-->>N: tabla HTML
```

| Archivo | Papel |
|---|---|
| [UsuarioServlet.java](PruebaEjemplo/src/main/java/com/utez/edu/pruebaejemplo/controllers/UsuarioServlet.java) | Controlador |
| [UsuarioBean.java](PruebaEjemplo/src/main/java/com/utez/edu/pruebaejemplo/models/UsuarioBean.java) | Modelo: un usuario |
| [BD Pruebas.sql](BD%20Pruebas.sql) | Crea la base `Prueba1`, la tabla y un usuario |

## Configuración y ejecución

Necesitas Java 11 o posterior, MySQL 8 y **Tomcat 10.1**.

1. Ejecuta [BD Pruebas.sql](BD%20Pruebas.sql).
2. En `PruebaEjemplo/src/main/resources`, copia [db_connection.properties.example](PruebaEjemplo/src/main/resources/db_connection.properties.example) como `db_connection.properties` y escribe tus datos.
3. Genera el WAR con `./mvnw package`, o `mvnw.cmd package` en Windows.
4. Copia `target/PruebaEjemplo-1.0-SNAPSHOT.war` a la carpeta `webapps` de Tomcat como `prueba.war`.
5. Abre `http://localhost:8080/prueba/usuario-lista`.

## Revisión del trabajo

**Resultado:** No cumple. La organización es correcta, pero la tabla siempre aparece vacía.
**Comprobado con:** ejecución en Tomcat 10.1 y MySQL 8.0, con un usuario en la tabla.

| Código original | Con la corrección |
|---|---|
| ![Tabla con encabezados y sin filas](imagenes/01-lista-vacia.webp) | ![La misma tabla con el usuario Ana](imagenes/02-lista-corregida.webp) |

### Lo que está bien

- Cada clase tiene una sola tarea. Se puede cambiar la consulta sin tocar la página.
- Cierra la conexión con `try` con recursos.
- Los datos de conexión están en un archivo de configuración, fuera del código.

### Errores y cómo corregirlos

> **La lista siempre está vacía.** [UsuarioDAO.java](PruebaEjemplo/src/main/java/com/utez/edu/pruebaejemplo/dao/UsuarioDAO.java), línea 28.
> **Por qué está mal:** pide la columna `idUser`, pero en la tabla se llama `idusuario`. MySQL responde `Column 'idUser' not found`. El `catch` escribe el error en la consola y devuelve la lista vacía, así que la página parece correcta.
> **Cómo mejorarlo:** usar el nombre real y pedir solo las columnas necesarias.
>
> ```java
> private static final String SELECT_ALL_USERS = "SELECT idusuario, nombre, edad FROM usuario";
> // ...
> int idUser = rs.getInt("idusuario");
> ```

> **El enlace «Lista» de la página de inicio da 404.** [index.jsp](PruebaEjemplo/src/main/webapp/index.jsp), línea 11.
> **Por qué está mal:** `/usuario-lista` comienza con diagonal, así que apunta a la raíz del servidor y se salta el nombre de la aplicación.
> **Cómo mejorarlo:** `href="usuario-lista"`, o `href="${pageContext.request.contextPath}/usuario-lista"`, que funciona desde cualquier carpeta.

> **Los errores no llegan al usuario.** `UsuarioDAO.java`, en el `catch`.
> **Por qué está mal:** «no hay usuarios» y «falló la base de datos» se ven igual. Es la razón por la que el primer error pasó desapercibido.
> **Cómo mejorarlo:** lanzar la excepción desde el DAO y responder con una página de error en el servlet.

> **La consulta falla en Linux.** `UsuarioDAO.java`, línea 14.
> **Por qué está mal:** la tabla se llama `usuario` y la consulta dice `Usuario`. En Linux, MySQL distingue mayúsculas en los nombres de tabla.
> **Cómo mejorarlo:** escribirlo igual que en el script.

### Mejoras opcionales

- «Agregar», «Editar» y «Eliminar» llevan a páginas que no existen. Es mejor ocultarlos hasta que funcionen. El [siguiente trabajo](../5.%20crud-usuarios-con-foto/README.md) los completa.
- La línea 11 de la JSP lee un usuario de la sesión que nunca se guarda ni se usa.
- `HelloServlet` viene de la plantilla y se puede borrar.

## Conceptos para repasar

- [Modelo, vista y controlador](../../Guia%20de%20estudio%20-%20Teoria.md#1-modelo-vista-y-controlador)
- [Consultar MySQL con JDBC](../../Guia%20de%20estudio%20-%20Teoria.md#2-consultar-mysql-con-jdbc)
- [Versiones de Tomcat y de Servlet](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#7-versiones-de-tomcat-y-de-servlet)

[Volver a los trabajos](../README.md)
