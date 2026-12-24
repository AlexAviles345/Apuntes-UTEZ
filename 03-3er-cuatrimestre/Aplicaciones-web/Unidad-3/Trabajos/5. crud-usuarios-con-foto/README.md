# CRUD de usuarios con foto

Aplicación con Java, JSP y MySQL para crear, consultar, actualizar y eliminar usuarios. Cada usuario tiene una foto de perfil que se sube desde el formulario.

![Lista de dos usuarios con enlaces para editar y eliminar](imagenes/01-lista.webp)

## Objetivo

El objetivo se deduce del código.

| Operación | Ruta | Servlet | Estado |
|---|---|---|---|
| Consultar | `GET /usuario-lista` | [UsuarioListaServlet](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioListaServlet.java) | Cumple |
| Crear, con foto | `POST /usuario-agregar` | [UsuarioAgregarServlet](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioAgregarServlet.java) | Cumple parcialmente |
| Abrir el formulario de edición | `GET /usuario-data-actualizar?idUsuario=1` | [UsuarioDataActualizarServlet](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioDataActualizarServlet.java) | Cumple |
| Actualizar | `POST /usuario-actualizar` | [UsuarioActualizarServlet](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioActualizarServlet.java) | Cumple parcialmente |
| Eliminar | `GET /usuario-eliminar?idUsuario=1` | [UsuarioEliminarServlet](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioEliminarServlet.java) | Cumple |

## Estructura

| Capa | Archivos | Tarea |
|---|---|---|
| Vista | [UsuarioLista.jsp](Mi_Integradora/src/main/webapp/views/UsuarioLista.jsp), [UsuarioAgregar.jsp](Mi_Integradora/src/main/webapp/views/UsuarioAgregar.jsp), [UsuarioActualizar.jsp](Mi_Integradora/src/main/webapp/views/UsuarioActualizar.jsp) | Mostrar datos y formularios |
| Controlador | Los cinco servlets | Leer la petición y decidir qué sigue |
| Modelo | [UsuarioBean.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/models/UsuarioBean.java) | Representar a un usuario |
| Datos | [UsuarioDAO.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/dao/UsuarioDAO.java), [MySQLConnection.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/utils/MySQLConnection.java) | Ejecutar el SQL |

```mermaid
erDiagram
    usuario {
        int idUsuario PK
        varchar nombre
        varchar correo
        varchar contrasena
        varchar foto "ruta del archivo"
    }
```

## Cómo se guarda una foto

```mermaid
sequenceDiagram
    participant N as Navegador
    participant S as UsuarioAgregarServlet
    participant C as Carpeta de la aplicación
    participant M as MySQL
    N->>S: POST con datos y archivo
    S->>C: guarda el archivo con la fecha en el nombre
    S->>M: INSERT con la ruta del archivo
    S-->>N: 302 hacia /usuario-lista
```

- El formulario necesita `enctype="multipart/form-data"`. Sin eso, el navegador envía solo el nombre del archivo.
- El servlet necesita `@MultipartConfig` para leer las partes con `getPart("foto")`.
- En la base de datos se guarda la **ruta**. La imagen queda en el disco.
- Después de guardar se **redirige** a la lista. Así, recargar la página no repite el registro.

![Formulario de edición con los datos y la foto del usuario](imagenes/02-editar.webp)

## Configuración y ejecución

Necesitas Java 11 o posterior, MySQL 8 y **Tomcat 10.1**.

1. Ejecuta [BD prueba de integradora.sql](BD%20prueba%20de%20integradora.sql).
2. En `Mi_Integradora/src/main/resources`, copia [db_connection.properties.example](Mi_Integradora/src/main/resources/db_connection.properties.example) como `db_connection.properties` y escribe tus datos.
3. Genera el WAR con `./mvnw package`, o `mvnw.cmd package` en Windows.
4. Copia `target/Mi_Integradora-1.0-SNAPSHOT.war` a la carpeta `webapps` de Tomcat como `usuarios.war`.
5. Abre `http://localhost:8080/usuarios/usuario-lista`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cuatro operaciones funcionan en el caso normal. Editar borra la foto y la subida de archivos permite ejecutar código en el servidor.
**Comprobado con:** ejecución en Tomcat 10.1 y MySQL 8.0. Las correcciones marcadas con ✔ también se probaron.

| Prueba | Resultado |
|---|---|
| Alta con foto y acentos | Correcta |
| Editar sin elegir otra foto | **Se pierde la foto** |
| Subir un archivo `.jsp` como foto | **Se guarda y el servidor lo ejecuta** |
| Dos fotos con el mismo nombre en el mismo segundo | **La segunda falla** y la página queda en blanco |
| Contraseña de 60 caracteres | Página en blanco, la columna admite 50 |
| Campos vacíos | Se guarda un usuario sin datos |
| `idUsuario=abc` | Error 500 |
| `idUsuario=999`, que no existe | Muestra el formulario vacío |

### Lo que está bien

- Las capas están bien separadas y todo el SQL está en una sola clase.
- Todas las consultas usan parámetros `?`, así que no hay inyección SQL.
- Toma solo el nombre del archivo con `Paths.get(...).getFileName()`. Eso evita que un nombre como `../../archivo` escriba en otra carpeta.

### Errores y cómo corregirlos

> **Al editar se pierde la foto.** ✔ [UsuarioActualizar.jsp](Mi_Integradora/src/main/webapp/views/UsuarioActualizar.jsp), línea 12.
> **Por qué está mal:** el campo oculto dice `values=` y el atributo correcto es `value=`. El navegador lo ignora y envía un texto vacío, que reemplaza la ruta guardada.
> **Cómo mejorarlo:**
>
> ```jsp
> <input type="hidden" name="rutaFotoExistente" value="${usuario.foto}">
> ```
>
> ![Formulario de edición sin la imagen del usuario](imagenes/03-foto-perdida.webp)

> **Cualquiera puede ejecutar código en el servidor.** ✔ [UsuarioAgregarServlet.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioAgregarServlet.java), líneas 53 a 69, y el mismo bloque en `UsuarioActualizarServlet`.
> **Por qué está mal:** acepta cualquier tipo de archivo y lo guarda dentro de la aplicación publicada. Si alguien sube una JSP y abre su dirección, Tomcat la ejecuta con acceso a los archivos y a la base de datos. Es el error más grave del proyecto.
> **Cómo mejorarlo:** aceptar solo imágenes, limitar el tamaño y que el servidor elija el nombre y la extensión.
>
> ```java
> Map<String, String> permitidos = Map.of(
>         "image/png", ".png", "image/jpeg", ".jpg", "image/webp", ".webp");
> String extension = permitidos.get(filepart.getContentType());
> if (extension == null) {
>     resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "La foto debe ser PNG, JPG o WebP");
>     return;
> }
> String nombreArchivo = UUID.randomUUID() + extension;
> ```
>
> El tamaño se limita con `@MultipartConfig(maxFileSize = 2 * 1024 * 1024)`. `UUID` también resuelve los nombres repetidos.

> **Las contraseñas se guardan y se muestran tal cual.** [UsuarioDAO.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/dao/UsuarioDAO.java) y [UsuarioLista.jsp](Mi_Integradora/src/main/webapp/views/UsuarioLista.jsp), línea 33.
> **Por qué está mal:** cualquiera que abra la lista o la base de datos ve las contraseñas. Muchas personas usan la misma en otros sitios.
> **Cómo mejorarlo:** guardar un [hash con sal](../../../Unidad-1/Trabajos/2.%20cifrado-y-encriptacion/README.md#guardar-una-contraseña), quitar la columna de la lista y ampliar el campo a `VARCHAR(255)`.

> **La lista ejecuta el HTML que escriben los usuarios.** ✔ `UsuarioLista.jsp`, líneas 31 a 34.
> **Por qué está mal:** `<%= usuario.getNombre() %>` escribe el texto sin escaparlo. Un nombre con una etiqueta `<script>` se ejecuta en el navegador de quien abre la lista. Es un ataque **XSS**.
> **Cómo mejorarlo:** `<c:out value="${usuario.nombre}"/>`, de la [biblioteca JSTL](../../Guia%20de%20estudio%20-%20Teoria.md#6-seguridad-básica).

> **Eliminar funciona con un enlace.** [UsuarioEliminarServlet.java](Mi_Integradora/src/main/java/com/utez/edu/mi_integradora/controllers/UsuarioEliminarServlet.java), línea 23.
> **Por qué está mal:** `GET` no debe cambiar datos. Basta con que alguien abra esa dirección para borrar al usuario, y no se pide confirmación.
> **Cómo mejorarlo:** usar un formulario con `method="post"`, atenderlo con `doPost` y confirmar antes.

> **Si algo falla, la página queda en blanco.** Los servlets de alta y edición, en su `catch`.
> **Por qué está mal:** el error solo se escribe en la consola. El usuario no sabe si se guardó.
> **Cómo mejorarlo:** validar antes de guardar y volver al formulario con un mensaje.

### Mejoras opcionales

- Las fotos se guardan en la carpeta de la aplicación y se borran al volver a desplegarla. Conviene una carpeta externa.
- El alta usa la carpeta `imgPefil` y la edición `ImgPerfil`. Debe ser una sola constante.
- Al eliminar un usuario o cambiar su foto, el archivo anterior queda en el disco.
- La lista muestra la ruta de la foto como texto. Con `<img>` se vería la imagen.
- `correo` debería ser `UNIQUE` en la base de datos.

## Conceptos para repasar

- [Modelo, vista y controlador](../../Guia%20de%20estudio%20-%20Teoria.md#1-modelo-vista-y-controlador)
- [Redirigir o reenviar](../../Guia%20de%20estudio%20-%20Teoria.md#4-redirigir-o-reenviar)
- [Subir archivos](../../Guia%20de%20estudio%20-%20Teoria.md#7-subir-archivos)

[Volver a los trabajos](../README.md)
