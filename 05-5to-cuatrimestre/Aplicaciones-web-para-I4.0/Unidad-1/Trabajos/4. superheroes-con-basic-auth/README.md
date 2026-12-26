# Superhéroes con Basic Auth

API que pide usuario y contraseña en cada petición.

## Objetivo

| Requisito | Estado |
|---|---|
| Proteger todas las rutas | Cumple |
| Entrar con Basic Auth | Cumple |
| Guardar la contraseña con BCrypt | Cumple parcialmente |
| CRUD de superhéroes | Cumple parcialmente |

## Cómo funciona

El navegador o el programa envía las credenciales en una cabecera, codificadas en Base64:

```http
Authorization: Basic YWRtaW46YWRtaW4=
```

Base64 **no cifra**: cualquiera puede convertirlo de nuevo en `admin:admin`. Por eso Basic Auth solo es seguro con HTTPS.

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Spring Security
    participant A as Controlador
    C->>S: GET /api/superheroes
    S-->>C: 401, falta autenticación
    C->>S: GET con usuario y contraseña
    S->>A: Credenciales correctas
    A-->>C: 200 y los datos
```

La configuración está en [WebSecurityConfig.java](src/main/java/com/superheros/api/security/WebSecurityConfig.java). El usuario de prueba es `admin` con contraseña `admin`, y solo existe en memoria.

## Ejecución

Necesita Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8.

1. Crea la base en MySQL. Las tablas se crean solas al iniciar:

   ```sql
   CREATE DATABASE superheroes_basic CHARACTER SET utf8mb4;
   ```
2. Copia `.env.example` con el nombre `.env` y escribe tus datos.
3. En esta carpeta, inicia la API:

   ```bash
   mvn spring-boot:run
   ```

4. Prueba con y sin credenciales:

   ```bash
   curl -i http://localhost:8080/api/superheroes
   curl -i -u admin:admin http://localhost:8080/api/superheroes
   ```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La protección funciona. Falta manejar los registros que no existen.
**Comprobado con:** ejecución con Java 21 y MySQL 8.0.36. Responde 401 sin credenciales o con una contraseña incorrecta.

### Lo que está bien

- Protege cualquier ruta por omisión, con `anyRequest().authenticated()`.
- Compara la contraseña con BCrypt.
- Usa rutas uniformes: la acción depende del método HTTP.

### Errores y cómo corregirlos

> **Un superhéroe inexistente da error 500.** [SuperheroService.java](src/main/java/com/superheros/api/services/SuperheroService.java#L25), líneas 25 a 28 y 38 a 43.
> **Por qué está mal:** `RuntimeException` significa que algo falló en el servidor. Ocurre al consultar, actualizar y eliminar.
> **Cómo mejorarlo:** ```java
> .orElseThrow(() -> new ResponseStatusException(
>         HttpStatus.NOT_FOUND, "No existe el superheroe " + id));
> ```

> **El usuario y la contraseña están en el código.** [WebSecurityConfig.java](src/main/java/com/superheros/api/security/WebSecurityConfig.java#L38), líneas 38 y 39.
> **Por qué está mal:** son de prueba, pero en un sistema real quedarían a la vista de quien lea el proyecto. BCrypt no ayuda si el texto original está al lado.
> **Cómo mejorarlo:** leerlos de variables de entorno o de la base de datos, como en el [siguiente trabajo](../5.%20superheroes-con-jwt/README.md).

### Mejoras opcionales

- El comentario de `csrf` dice que quita ataques. En realidad **desactiva** esa protección. Aquí es aceptable porque la usan programas; en una página que guarda la sesión en *cookies* debe quedar activa.
- `@Data` ya crea los *getters* y *setters*. Los escritos a mano sobran.
- `power` es un número sin explicación. Podría indicar su escala.

### Configuración modificada

- Los datos de MySQL se leen de variables de entorno.
- Se cambió el nombre del paquete, que venía de un proyecto de ejemplo.
- Se quitó una etiqueta `<version>` mal colocada en `pom.xml`. Impedía iniciar con `mvn spring-boot:run`.

## Conceptos para repasar

- [Autenticación con Basic Auth](../../Guia%20de%20estudio%20-%20Teoria.md)
- Diferencia entre codificar, cifrar y aplicar un *hash*
- CSRF

[Volver a los trabajos](../README.md)
