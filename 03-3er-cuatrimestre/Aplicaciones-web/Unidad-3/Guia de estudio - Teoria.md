# Unidad 3 — Aplicaciones web con Java

Una aplicación web recibe peticiones, trabaja con datos y devuelve páginas. Esta guía explica cómo repartir ese trabajo en capas, cómo hablar con MySQL y qué cuidar para que nadie abuse de la aplicación.

## Tabla de Contenidos

1. [Modelo, vista y controlador](#1-modelo-vista-y-controlador)
2. [Consultar MySQL con JDBC](#2-consultar-mysql-con-jdbc)
3. [JavaBean y DAO](#3-javabean-y-dao)
4. [Redirigir o reenviar](#4-redirigir-o-reenviar)
5. [Dónde guardar datos: petición, sesión y aplicación](#5-dónde-guardar-datos-petición-sesión-y-aplicación)
6. [Seguridad básica](#6-seguridad-básica)
7. [Subir archivos](#7-subir-archivos)
8. [Singleton y pool de conexiones](#8-singleton-y-pool-de-conexiones)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

Los ejemplos usan una tabla `libro` con `id` y `titulo`. Se probaron en Tomcat 10.1 con MySQL 8.0.

---

## 1. Modelo, vista y controlador

MVC separa una aplicación en tres partes con tareas distintas.

| Parte | Tarea | En Java web |
|---|---|---|
| **Modelo** | Los datos y sus reglas | Clases Java y acceso a la base de datos |
| **Vista** | Mostrar los datos | JSP |
| **Controlador** | Recibir la petición y decidir qué sigue | Servlet |

```mermaid
sequenceDiagram
    participant N as Navegador
    participant C as Controlador (servlet)
    participant M as Modelo (DAO)
    participant V as Vista (JSP)
    N->>C: GET /libros
    C->>M: buscar("")
    M-->>C: lista de libros
    C->>V: forward con la lista
    V-->>N: página HTML
```

El servlet no escribe HTML y la JSP no hace consultas. Así, cambiar el diseño no toca el SQL, y cambiar la base de datos no toca las páginas.

```java
@WebServlet("/libros")
public class LibroServlet extends HttpServlet {
    private final LibroDAO dao = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String texto = req.getParameter("buscar");
        try {
            req.setAttribute("libros", dao.buscar(texto == null ? "" : texto));
        } catch (SQLException e) {
            throw new ServletException("No se pudo leer la lista", e);
        }
        req.getRequestDispatcher("/WEB-INF/vistas/libros.jsp").forward(req, resp);
    }
}
```

```jsp
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<ul>
    <c:forEach items="${libros}" var="libro">
        <li><c:out value="${libro.titulo}"/></li>
    </c:forEach>
</ul>
```

- `setAttribute("libros", ...)` deja la lista en la petición. La JSP la lee con `${libros}`.
- Las JSP dentro de `WEB-INF` no se pueden abrir desde el navegador. Solo se llega a ellas por el servlet, que ya cargó los datos.
- Un servlet tiene **un solo objeto** que atiende a todos los usuarios. Por eso no se guardan datos de una petición en sus atributos.
- `<c:forEach>` y `<c:out>` vienen de JSTL, que se agrega como dependencia. En Tomcat 10 son `jakarta.servlet.jsp.jstl-api` y `jakarta.servlet.jsp.jstl`.

---

## 2. Consultar MySQL con JDBC

JDBC es la forma estándar de usar una base de datos desde Java. Cada base necesita su **conector**, que para MySQL es `mysql-connector-j`.

| Objeto | Para qué sirve |
|---|---|
| `Connection` | La conexión abierta con la base |
| `PreparedStatement` | Una consulta con parámetros `?` |
| `ResultSet` | Las filas que devolvió un `SELECT` |

```java
public class Conexion {
    public static Connection abrir() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Falta el conector de MySQL", e);
        }
        return DriverManager.getConnection(
                System.getenv("DB_URL"),
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD"));
    }
}
```

La dirección tiene esta forma: `jdbc:mysql://localhost:3306/biblioteca`. Usuario y contraseña se leen de variables de entorno o de un archivo que no se sube al repositorio.

| Método | Cuándo se usa | Qué devuelve |
|---|---|---|
| `executeQuery()` | `SELECT` | Un `ResultSet` |
| `executeUpdate()` | `INSERT`, `UPDATE`, `DELETE` | Cuántas filas cambió |

**Recorrer un resultado.** `rs.next()` avanza a la siguiente fila y devuelve `false` cuando ya no hay. Las columnas se leen por nombre: `rs.getString("titulo")`. Si el nombre no coincide con el de la consulta, lanza `Column 'x' not found`.

**Cerrar siempre.** Con `try (...)` Java cierra la conexión, la consulta y el resultado aunque ocurra un error. Las conexiones sin cerrar se acumulan hasta que MySQL rechaza las nuevas.

---

## 3. JavaBean y DAO

Un **JavaBean** es una clase que solo guarda datos. Tiene constructor vacío, atributos privados y métodos `get` y `set`.

```java
public class Libro {
    private int id;
    private String titulo;

    public Libro() { }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
}
```

En la JSP, `${libro.titulo}` llama a `getTitulo()`. Si el método se llama distinto, falla.

Un **DAO** (*Data Access Object*) reúne el SQL de una tabla. El resto de la aplicación llama a `buscar` o `agregar` sin conocer las consultas.

```java
public class LibroDAO {

    public List<Libro> buscar(String texto) throws SQLException {
        String sql = "SELECT id, titulo FROM libro WHERE titulo LIKE ? ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libros.add(libro);
                }
            }
        }
        return libros;
    }
}
```

- El primer `?` es el número 1, no el 0.
- El DAO deja salir la `SQLException`. Si la atrapa y devuelve una lista vacía, la página dice «no hay libros» cuando en realidad falló la base.

---

## 4. Redirigir o reenviar

Un servlet puede pasar el control de dos maneras.

| | `forward` (reenviar) | `sendRedirect` (redirigir) |
|---|---|---|
| Quién hace el cambio | El servidor, por dentro | El navegador, con otra petición |
| Dirección en el navegador | No cambia | Cambia |
| Datos de `setAttribute` | Se conservan | Se pierden |
| Se usa para | Mostrar una vista | Terminar una acción que cambió datos |

**Redirigir después de guardar.** Si un `POST` responde con una página, al recargarla el navegador repite el envío y se guarda dos veces. Con una redirección, recargar solo repite la consulta. Se conoce como patrón *Post/Redirect/Get*.

```java
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String titulo = req.getParameter("titulo");
    if (titulo == null || titulo.isBlank()) {
        req.setAttribute("error", "Escribe un título");
        doGet(req, resp);
        return;
    }
    Libro libro = new Libro();
    libro.setTitulo(titulo.trim());
    try {
        dao.agregar(libro);
    } catch (SQLException e) {
        throw new ServletException("No se pudo guardar el libro", e);
    }
    resp.sendRedirect(req.getContextPath() + "/libros");
}
```

- `return` después de redirigir o reenviar es necesario si queda código. El método no se detiene solo.
- `req.getContextPath()` agrega el nombre con el que se publicó la aplicación. Escribirlo a mano falla cuando el nombre cambia.

---

## 5. Dónde guardar datos: petición, sesión y aplicación

| Ámbito | Objeto | Cuánto dura | Ejemplo |
|---|---|---|---|
| Petición | `HttpServletRequest` | Hasta enviar la respuesta | La lista que muestra una página |
| Sesión | `HttpSession` | Mientras el usuario la use | Quién inició sesión, un carrito |
| Aplicación | `ServletContext` | Hasta detener la aplicación | Un catálogo igual para todos |

HTTP no recuerda quién hizo la petición anterior. La sesión lo resuelve: el servidor guarda los datos y entrega al navegador una *cookie* `JSESSIONID` con un identificador.

```java
// Al iniciar sesión, después de comprobar la contraseña
HttpSession sesion = req.getSession();
req.changeSessionId();
sesion.setAttribute("usuario", "Ana");
sesion.setMaxInactiveInterval(30 * 60);   // segundos

// En cada página privada
HttpSession sesion = req.getSession(false);
if (sesion == null || sesion.getAttribute("usuario") == null) {
    resp.sendRedirect(req.getContextPath() + "/login.jsp");
    return;
}

// Al salir
sesion.invalidate();
```

- `getSession(false)` devuelve `null` si no hay sesión. `getSession()` crea una nueva.
- `changeSessionId()` cambia el identificador al entrar. Así no sirve uno que alguien haya conocido antes.
- La revisión debe estar en **todas** las páginas privadas. Un filtro (`@WebFilter`) permite escribirla una sola vez.

---

## 6. Seguridad básica

Todo lo que llega del navegador puede venir modificado: campos, direcciones, archivos y *cookies*. La validación con JavaScript ayuda al usuario, pero se puede saltar. **La que protege es la del servidor.**

### Inyección SQL

Ocurre al unir texto del usuario con la consulta.

```java
// Mal: si texto vale  ' OR '1'='1  devuelve todas las filas
String sql = "SELECT * FROM libro WHERE titulo = '" + texto + "'";

// Bien: el valor viaja aparte y nunca se interpreta como SQL
PreparedStatement ps = con.prepareStatement("SELECT * FROM libro WHERE titulo = ?");
ps.setString(1, texto);
```

### XSS

Ocurre al mostrar texto del usuario sin escaparlo. Si alguien registra un título con una etiqueta `<script>`, ese código se ejecuta en el navegador de los demás.

| Código | Resultado con `<b>hola</b>` |
|---|---|
| `<%= titulo %>` | **hola**: interpreta la etiqueta |
| `${titulo}` | **hola**: también la interpreta |
| `<c:out value="${titulo}"/>` | `<b>hola</b>`: la muestra como texto |

Dentro de un atributo también hace falta: `value="<c:out value="${titulo}"/>"`.

### Contraseñas

Nunca se guardan ni se muestran tal cual. Se guarda un **hash lento con sal**, como PBKDF2, bcrypt o Argon2. Al entrar se calcula de nuevo y se compara. Hay un ejemplo en [Cifrado y encriptación](../Unidad-1/Trabajos/2.%20cifrado-y-encriptacion/README.md#guardar-una-contraseña).

### GET y POST

| | GET | POST |
|---|---|---|
| Uso | Consultar | Crear, cambiar o borrar |
| Datos | En la dirección, quedan en el historial | En el cuerpo de la petición |
| Repetir | No cambia nada | Puede repetir la acción |

Un enlace que borra con `GET` puede activarse por accidente, porque algunos programas abren los enlaces por adelantado. Además, `POST` no cifra nada: para eso hace falta HTTPS.

### Permisos

Ocultar un botón no protege la acción. El servlet debe comprobar que el usuario puede hacerla, y que el registro le corresponde. Si no, basta con cambiar `?id=5` por `?id=6`.

---

## 7. Subir archivos

```html
<form method="post" action="subir" enctype="multipart/form-data">
    <input type="file" name="foto" accept="image/*" required>
    <button>Subir</button>
</form>
```

```java
@WebServlet("/subir")
@MultipartConfig(maxFileSize = 2 * 1024 * 1024)
public class SubirServlet extends HttpServlet { ... }
```

`req.getPart("foto")` entrega el archivo. `accept` solo filtra la ventana para elegir y se puede saltar.

| Riesgo | Protección |
|---|---|
| Suben una JSP y el servidor la ejecuta | Aceptar solo una lista de tipos y elegir la extensión en el servidor |
| Suben un archivo enorme | `maxFileSize` |
| El nombre trae `../` y escribe en otra carpeta | No usar el nombre original. `UUID.randomUUID()` da uno único |
| La carpeta se borra al volver a publicar | Guardar **fuera** de la aplicación y entregar los archivos con un servlet |

En la base de datos se guarda el nombre o la ruta, no la imagen.

---

## 8. Singleton y pool de conexiones

**Singleton** es un patrón de diseño que permite un solo objeto de una clase. Usa un constructor privado y un método estático que entrega siempre el mismo.

Un **pool** mantiene varias conexiones abiertas y las presta. Evita pagar el costo de conectarse en cada petición. Al llamar a `close()`, la conexión regresa al pool.

Una aplicación tiene un solo pool, pero nunca una sola conexión compartida: dos usuarios mezclarían sus transacciones. Hay ejemplos y una medición en [Singleton y pool](Trabajos/6.%20singleton-y-pool/README.md).

---

## 9. Preguntas de repaso

<details>
<summary>1. ¿Qué parte de MVC debe hacer la consulta a la base de datos?</summary>

El modelo, por medio del DAO. El controlador lo llama y pasa el resultado a la vista.

</details>

<details>
<summary>2. Un usuario guarda un registro, recarga la página y aparece dos veces. ¿Qué falta?</summary>

Redirigir después del `POST` con `sendRedirect`. Así, recargar repite la consulta y no el guardado.

</details>

<details>
<summary>3. La JSP muestra la lista vacía, pero la tabla tiene datos. ¿Qué revisas primero?</summary>

- La consola, por si el DAO atrapó un error y devolvió una lista vacía.
- Que los nombres en `rs.getString("...")` coincidan con las columnas.
- Que se haya entrado por el servlet y no directo a la JSP.
- Que el nombre de `setAttribute` sea el mismo que lee la JSP.

</details>

<details>
<summary>4. ¿Por qué <code>PreparedStatement</code> evita la inyección SQL?</summary>

La consulta y los valores van por separado. MySQL ya sabe qué hace la consulta antes de recibir el valor, así que lo trata como texto.

</details>

<details>
<summary>5. ¿Por qué no se guarda el nombre del usuario en un atributo del servlet?</summary>

Hay un solo objeto del servlet para todos. El dato de una persona aparecería en la petición de otra. Va en la petición o en la sesión.

</details>

<details>
<summary>6. ¿Basta <code>accept="image/*"</code> para impedir que suban otro tipo de archivo?</summary>

No. Solo filtra la ventana del navegador. El servidor debe revisar el tipo y decidir la extensión.

</details>

<details>
<summary>7. ¿Qué diferencia hay entre <code>getSession()</code> y <code>getSession(false)</code>?</summary>

El primero crea una sesión si no existe. El segundo devuelve `null`, y por eso sirve para comprobar si alguien ya entró.

</details>

---

## 10. Para profundizar

- [Tutorial de JDBC, de Oracle](https://docs.oracle.com/javase/tutorial/jdbc/basics/index.html)
- [Prevención de inyección SQL, de OWASP](https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html)
- [Prevención de XSS, de OWASP](https://cheatsheetseries.owasp.org/cheatsheets/Cross_Site_Scripting_Prevention_Cheat_Sheet.html)
- [Subida de archivos, de OWASP](https://cheatsheetseries.owasp.org/cheatsheets/File_Upload_Cheat_Sheet.html)
- [Especificación de Jakarta Servlet](https://jakarta.ee/specifications/servlet/)

[Volver a la materia](../README.md)
