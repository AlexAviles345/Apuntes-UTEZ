# Entorno de Java web

Manual para preparar una computadora con Windows y ejecutar la primera aplicación web con Java: un Hola Mundo con una JSP y un servlet.

![Página Hello World con un enlace al servlet](imagenes/03-hola-mundo.webp)

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Crear la cuenta de estudiante de JetBrains | [Paso 1](#1-cuenta-de-jetbrains) | Cumple |
| Instalar el JDK y sus variables de entorno | [Pasos 2 y 3](#2-jdk) | Cumple |
| Instalar Tomcat | [Paso 4](#4-tomcat) | Cumple parcialmente |
| Instalar IntelliJ IDEA Ultimate | [Paso 5](#5-intellij-idea-ultimate) | Cumple |
| Crear y ejecutar el Hola Mundo | [Paso 6](#6-primer-proyecto) y carpeta [demo](demo/) | Cumple parcialmente |

## Instalación

### 1. Cuenta de JetBrains

La edición Ultimate es de pago, pero hay una licencia gratuita para estudiantes.

1. Crea una cuenta en [jetbrains.com](https://www.jetbrains.com/) con tu correo escolar y confírmala desde el mensaje que te llega.
2. Solicita la licencia en [Licencias para estudiantes](https://www.jetbrains.com/community/education/#students). Usa el mismo correo.
3. Abre el segundo mensaje y acepta la licencia.

### 2. JDK

1. Descarga el JDK 17 o posterior desde [Oracle](https://www.oracle.com/java/technologies/downloads/) o [Adoptium](https://adoptium.net/).
2. Ejecuta el instalador y deja la carpeta predeterminada. Anótala, se usa en el siguiente paso.

### 3. Variables de entorno

1. Busca «variables de entorno» en el menú de Windows y abre **Editar las variables de entorno del sistema**.
2. Presiona **Variables de entorno**. En *Variables del sistema*, elige **Nueva**:

   | Campo | Valor |
   |---|---|
   | Nombre | `JAVA_HOME` |
   | Valor | `C:\Program Files\Java\jdk-17` |

3. Selecciona `Path`, presiona **Editar** y agrega `%JAVA_HOME%\bin`. Súbela al principio de la lista, para que tenga prioridad sobre otras versiones de Java.
4. Abre una terminal nueva y comprueba:

   ```bash
   java -version
   javac -version
   ```

### 4. Tomcat

1. Entra a [tomcat.apache.org](https://tomcat.apache.org/) y descarga **Tomcat 10.1**, en la opción *Windows Service Installer*.
2. Deja los componentes y los puertos predeterminados. Tomcat usa el 8080.
3. Cuando pida la ruta de Java, indica la carpeta del JDK.
4. Al terminar, abre con el explorador la carpeta donde se instaló. Windows pide permiso la primera vez. Sin ese permiso, IntelliJ no puede leerla.

El manual usó Tomcat 8.5. La [revisión](#errores-y-cómo-corregirlos) explica por qué conviene la 10.1.

### 5. IntelliJ IDEA Ultimate

1. Descárgalo de [jetbrains.com/idea](https://www.jetbrains.com/idea/download/) y ejecuta el instalador.
2. En *Create Associations*, marca `.java`, `.gradle` y `.pom`.
3. Ábrelo, elige **Activate IntelliJ IDEA** e inicia sesión con tu cuenta.

### 6. Primer proyecto

1. Elige **New Project** y después **Jakarta EE**.
2. Configura el proyecto. En **Application server**, presiona **New…**, elige **Tomcat Server** y selecciona su carpeta.

   ![Ventana New Project con la plantilla Web application, Maven y Tomcat 8.5.100](imagenes/01-nuevo-proyecto.webp)

   | Campo | Valor |
   |---|---|
   | Template | Web application |
   | Language | Java |
   | Build system | Maven |
   | Group | `mx.edu.utez` |

3. En la siguiente ventana comprueba que **Servlet** esté marcado. La versión de Jakarta EE debe corresponder con la de Tomcat.

   ![Lista de dependencias con Servlet 5.0.0 marcado y la versión Jakarta EE 9.1](imagenes/02-dependencias.webp)

4. Si no existe una configuración para ejecutar, abre **Edit Configurations**, agrega **Tomcat Server > Local**, presiona **Fix** y elige el artefacto que termina en `war`.
5. Presiona **Run**. El navegador abre la página de inicio.

## Cómo funciona el Hola Mundo

| Archivo | Qué hace |
|---|---|
| [index.jsp](demo/src/main/webapp/index.jsp) | Página de inicio. Escribe el título con `<%= "Hello World!" %>` y enlaza al servlet |
| [HelloServlet.java](demo/src/main/java/mx/edu/utez/demo/HelloServlet.java) | Atiende `/hello-servlet` y escribe el HTML desde Java |
| [pom.xml](demo/pom.xml) | Indica Java 11, Servlet 5.0 y que el resultado es un WAR |

## Ejecución sin IntelliJ

```bash
cd demo
./mvnw package
```

En Windows usa `mvnw.cmd package`. Copia `target/demo-1.0-SNAPSHOT.war` a la carpeta `webapps` de Tomcat con el nombre `demo.war` y abre `http://localhost:8080/demo/`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El entorno queda instalado y la página de inicio abre. El servlet no funciona con la versión de Tomcat del manual.
**Comprobado con:** compilación con Java 17 y ejecución del mismo WAR en las dos versiones de Tomcat.

| Página | Tomcat 8.5.100 | Tomcat 10.1 |
|---|---|---|
| `/demo/` | 200 | 200 |
| `/demo/hello-servlet` | **404** | 200 |

### Lo que está bien

- Explica cada ventana en orden, incluso el permiso de la carpeta de Tomcat, que es fácil de pasar por alto.
- Usa `JAVA_HOME` dentro de `Path`. Para cambiar de versión de Java basta con modificar una variable.

### Errores y cómo corregirlos

> **El servlet responde 404.** [pom.xml](demo/pom.xml) usa Servlet 5.0 y el manual instala Tomcat 8.5.
> **Por qué está mal:** Servlet 5.0 usa el paquete `jakarta.servlet`. Tomcat 8.5 solo reconoce `javax.servlet`, así que ignora la anotación `@WebServlet`. La página de inicio sí abre, y por eso el problema no se nota hasta hacer clic en el enlace.
> **Cómo mejorarlo:** instalar Tomcat 10.1. Si es obligatorio usar la 8.5, elegir **Java EE 8** en lugar de Jakarta EE al crear el proyecto.

> **El manual termina en la página de inicio.**
> **Por qué está mal:** esa página no usa el servlet, así que no demuestra que el entorno completo funcione.
> **Cómo mejorarlo:** agregar un último paso: hacer clic en «Hello Servlet» y comprobar que responde.

### Mejoras opcionales

- Comprobar `java -version` antes de instalar Tomcat, para detectar pronto un error en las variables.
- Indicar qué hacer si el puerto 8080 está ocupado: se cambia en la configuración de ejecución de IntelliJ o en `conf/server.xml`.

## Conceptos para repasar

- [Herramientas del entorno](../../Guia%20de%20estudio%20-%20Teoria.md#5-herramientas-del-entorno)
- [Versiones de Tomcat y de Servlet](../../Guia%20de%20estudio%20-%20Teoria.md#7-versiones-de-tomcat-y-de-servlet)

[Volver a los trabajos](../README.md)
