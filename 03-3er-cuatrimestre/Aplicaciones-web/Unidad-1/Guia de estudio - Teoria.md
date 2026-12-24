# Unidad 1 — Aplicaciones web con Java

Qué pasa entre el navegador y el servidor, qué programas hacen falta para crear una aplicación web con Java y cómo se protegen los datos que viajan entre ambos.

## Tabla de Contenidos

1. [Cómo funciona una aplicación web](#1-cómo-funciona-una-aplicación-web)
2. [El protocolo HTTP](#2-el-protocolo-http)
3. [Páginas estáticas y dinámicas](#3-páginas-estáticas-y-dinámicas)
4. [Servlets y JSP](#4-servlets-y-jsp)
5. [Herramientas del entorno](#5-herramientas-del-entorno)
6. [Estructura de un proyecto](#6-estructura-de-un-proyecto)
7. [Versiones de Tomcat y de Servlet](#7-versiones-de-tomcat-y-de-servlet)
8. [Cifrado, hash y codificación](#8-cifrado-hash-y-codificación)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Cómo funciona una aplicación web

Una aplicación web se reparte entre dos programas que se comunican por la red:

| Parte | Dónde se ejecuta | De qué se encarga | Tecnologías |
|---|---|---|---|
| **Cliente** o *front end* | En el navegador de cada persona | Mostrar la página y responder a los clics | HTML, CSS y JavaScript |
| **Servidor** o *back end* | En un equipo que siempre está disponible | Aplicar las reglas del sistema y consultar los datos | Java, PHP, Python, Node.js |

```mermaid
sequenceDiagram
    participant N as Navegador
    participant T as Servidor web (Tomcat)
    participant B as Base de datos
    N->>T: Petición: quiero /usuario-lista
    T->>B: Consulta los usuarios
    B-->>T: Filas encontradas
    T-->>N: Respuesta: página HTML
```

El navegador nunca habla directamente con la base de datos. Todo pasa por el servidor, que decide qué puede ver cada persona.

## 2. El protocolo HTTP

HTTP es el conjunto de reglas de esa conversación. El cliente envía una **petición** y el servidor devuelve una **respuesta**.

| Parte de la petición | Ejemplo |
|---|---|
| Método | `GET` |
| Ruta y parámetros | `/usuario-data-actualizar?idUsuario=1` |
| Encabezados | `Accept: text/html` |
| Cuerpo | Los datos de un formulario, en un `POST` |

| Método | Para qué se usa | Ejemplo |
|---|---|---|
| `GET` | Pedir información. No debe cambiar nada en el servidor | Abrir una lista |
| `POST` | Enviar datos para crear o modificar algo | Enviar un formulario |
| `PUT` | Reemplazar un recurso completo | Actualizar en una API |
| `DELETE` | Borrar un recurso | Eliminar en una API |

Un formulario HTML solo puede usar `GET` y `POST`.

El primer dígito del código de la respuesta dice qué pasó:

| Código | Significado | Caso frecuente |
|---|---|---|
| `2xx` | Todo bien | `200 OK` |
| `3xx` | El recurso está en otra dirección | `302 Found`, al redirigir después de guardar |
| `4xx` | La petición tiene un problema | `404 Not Found`, la ruta no existe |
| `5xx` | Falló el servidor | `500 Internal Server Error`, una excepción sin atender |

HTTP **no guarda memoria**: cada petición es independiente de la anterior. Para reconocer a la misma persona se usan cookies y sesiones.

**HTTPS** es HTTP dentro de una conexión cifrada con TLS. Sin él, cualquiera que esté en la misma red puede leer lo que se envía, incluidas las contraseñas.

## 3. Páginas estáticas y dinámicas

| | Estática | Dinámica |
|---|---|---|
| Contenido | El mismo archivo para todos | Se arma en cada petición |
| Quién la genera | Ya está escrita | Un programa del servidor |
| Ejemplo | La página de presentación de una empresa | La lista de usuarios de un sistema |
| Qué necesita | Cualquier servidor web | Un servidor que ejecute el lenguaje, como Tomcat para Java |

## 4. Servlets y JSP

Son las dos piezas de Java para generar páginas dinámicas.

**Un servlet es una clase de Java que atiende peticiones.** La anotación `@WebServlet` indica la ruta:

```java
@WebServlet(name = "saludoServlet", value = "/saludo")
public class SaludoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h1>Hola</h1>");
    }
}
```

| Método | Cuándo se ejecuta |
|---|---|
| `init()` | Una sola vez, al crear el servlet |
| `doGet()`, `doPost()` | En cada petición de ese tipo |
| `destroy()` | Una sola vez, al detener la aplicación |

Tomcat crea **un solo objeto** por servlet y lo usa para todas las personas al mismo tiempo. Por eso los datos de una petición no se guardan en atributos de la clase: se mezclarían entre usuarios.

**Una JSP es una página HTML con partes de Java.** La primera vez que se pide, Tomcat la convierte en un servlet.

| Sintaxis | Nombre | Qué hace |
|---|---|---|
| `<%@ page ... %>` | Directiva | Configura la página |
| `<% ... %>` | Scriptlet | Ejecuta código Java |
| `<%= ... %>` | Expresión | Escribe un valor en la página |
| `${...}` | Lenguaje de expresiones (EL) | Escribe un valor con una sintaxis más corta |
| `<%-- ... --%>` | Comentario | No llega al navegador |

Regla práctica: el servlet decide y la JSP muestra. La [Unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) explica cómo se reparten el trabajo.

## 5. Herramientas del entorno

| Herramienta | Qué es |
|---|---|
| **JDK** | El kit de desarrollo de Java. Incluye el compilador `javac` y la máquina virtual que ejecuta los programas |
| **Apache Tomcat** | Servidor que ejecuta servlets y JSP. Escucha en el puerto 8080 |
| **Maven** | Descarga las bibliotecas, compila y empaqueta el proyecto a partir de `pom.xml` |
| **IntelliJ IDEA** | Editor que une todo lo anterior. La edición Ultimate se conecta con Tomcat |

**Variables de entorno.** Son valores que el sistema operativo comparte con todos los programas.

| Variable | Valor | Para qué |
|---|---|---|
| `JAVA_HOME` | La carpeta del JDK, por ejemplo `C:\Program Files\Java\jdk-17` | Tomcat y Maven la usan para encontrar Java |
| `Path` | Se le agrega `%JAVA_HOME%\bin` | Permite escribir `java` y `javac` en cualquier terminal |

Los cambios solo los ven las terminales que se abran después. Se comprueban con:

```bash
java -version
javac -version
```

El paso a paso está en [Entorno de Java web](Trabajos/1.%20entorno-java-web/README.md).

## 6. Estructura de un proyecto

```text
demo/
├── pom.xml                     # Dependencias y configuración de Maven
├── mvnw, mvnw.cmd              # Ejecutan Maven sin instalarlo
└── src/main/
    ├── java/                   # Clases de Java: servlets, modelos, acceso a datos
    ├── resources/              # Archivos de configuración
    └── webapp/                 # Lo que se publica
        ├── index.jsp           # Página de inicio
        └── WEB-INF/web.xml     # Configuración de la aplicación
```

- `WEB-INF` es privada: el navegador no puede pedir nada de esa carpeta. Es un buen lugar para las JSP que solo debe abrir un servlet.
- Maven genera la carpeta `target/`. No se sube al repositorio, porque se puede volver a crear.
- El resultado es un archivo **WAR** (*Web Application Archive*). Tomcat lo despliega al copiarlo en su carpeta `webapps`.
- El nombre del WAR se vuelve parte de la dirección. `demo.war` queda en `http://localhost:8080/demo/`. Esa primera parte se llama **contexto**.

## 7. Versiones de Tomcat y de Servlet

En 2020, Java EE pasó a llamarse Jakarta EE y los paquetes cambiaron de `javax.servlet` a `jakarta.servlet`. Para Java son clases distintas, así que el código de una versión no funciona en la otra.

| Tomcat | Servlet | Paquete | Java mínimo |
|---|---|---|---|
| 8.5 | 3.1 | `javax.servlet` | 7 |
| 9.0 | 4.0 | `javax.servlet` | 8 |
| 10.0 | 5.0 | `jakarta.servlet` | 8 |
| 10.1 | 6.0 | `jakarta.servlet` | 11 |
| 11.0 | 6.1 | `jakarta.servlet` | 17 |

**Cómo se nota el error.** Con `jakarta.servlet` en Tomcat 8.5, `index.jsp` abre bien, pero todos los servlets responden 404. El proyecto compila sin avisos, porque Maven sí tiene la biblioteca. Tomcat simplemente no reconoce la anotación.

## 8. Cifrado, hash y codificación

Tres operaciones que transforman datos y se confunden con facilidad:

| Operación | ¿Se puede revertir? | ¿Usa clave? | Para qué sirve | Ejemplos |
|---|---|---|---|---|
| **Cifrado** | Sí, con la clave | Sí | Que solo lo lea quien debe | AES, RSA |
| **Hash** | No | No | Comprobar que algo no cambió y guardar contraseñas | SHA-256, bcrypt, Argon2 |
| **Codificación** | Sí, por cualquiera | No | Cambiar el formato para transportarlo | Base64, URL |

«Cifrar» y «encriptar» significan lo mismo. Base64 **no protege nada**: cualquiera lo revierte.

| | Cifrado simétrico | Cifrado asimétrico |
|---|---|---|
| Claves | Una sola, compartida | Un par: pública y privada |
| Velocidad | Rápido | Lento |
| Problema principal | Cómo entregar la clave sin que la intercepten | Solo sirve para datos pequeños |
| Ejemplos | AES, ChaCha20 | RSA, curvas elípticas |

HTTPS combina los dos: usa el asimétrico para acordar una clave y el simétrico para el resto de la conversación.

Las contraseñas se guardan con hash y no con cifrado, porque nadie necesita recuperarlas: basta con comparar. El desarrollo completo y dos programas de ejemplo están en [Cifrado y encriptación](Trabajos/2.%20cifrado-y-encriptacion/README.md).

## 9. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre el cliente y el servidor?</summary>

El cliente es el navegador: muestra la página y ejecuta JavaScript. El servidor recibe las peticiones, aplica las reglas y consulta la base de datos.
</details>

<details>
<summary>2. ¿Por qué un botón de eliminar no debería usar GET?</summary>

Porque `GET` es para pedir información. Un buscador, una extensión o la carga anticipada del navegador pueden abrir ese enlace y borrar datos sin que nadie lo decida.
</details>

<details>
<summary>3. ¿Qué diferencia hay entre un servlet y una JSP?</summary>

Un servlet es una clase de Java que atiende peticiones. Una JSP es una página HTML con partes de Java, y Tomcat la convierte en servlet. Se usan juntos: el servlet prepara los datos y la JSP los muestra.
</details>

<details>
<summary>4. Tu página de inicio abre, pero todos los servlets dan 404. ¿Qué revisas?</summary>

Tres cosas: que la versión de Tomcat corresponda al paquete (`javax` hasta la 9, `jakarta` desde la 10), que la ruta coincida con la de `@WebServlet` y que la dirección incluya el contexto de la aplicación.
</details>

<details>
<summary>5. ¿Para qué sirve JAVA_HOME si ya tengo Java en el Path?</summary>

`Path` permite ejecutar `java` desde la terminal. `JAVA_HOME` indica la carpeta completa del JDK, que Tomcat y Maven necesitan para encontrar el compilador y las bibliotecas.
</details>

<details>
<summary>6. ¿Por qué no se debe guardar el usuario actual en un atributo del servlet?</summary>

Porque hay un solo objeto del servlet para todas las personas. Si dos entran al mismo tiempo, una podría ver los datos de la otra. Se guarda en la sesión.
</details>

<details>
<summary>7. ¿Base64 sirve para proteger una contraseña?</summary>

No. Es una codificación y cualquiera la revierte sin clave. Una contraseña se guarda con un hash lento, como bcrypt, Argon2 o PBKDF2.
</details>

<details>
<summary>8. ¿Qué contiene un archivo WAR?</summary>

La aplicación lista para desplegarse: las páginas, las clases compiladas, las bibliotecas y la configuración.
</details>

## 10. Para profundizar

- [Generalidades del protocolo HTTP, en MDN](https://developer.mozilla.org/es/docs/Web/HTTP/Overview)
- [Versiones de Apache Tomcat](https://tomcat.apache.org/whichversion.html)
- [Estructura estándar de un proyecto Maven](https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html)
- [Almacenamiento de contraseñas, en OWASP](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html)

[Volver a la materia](../README.md)
