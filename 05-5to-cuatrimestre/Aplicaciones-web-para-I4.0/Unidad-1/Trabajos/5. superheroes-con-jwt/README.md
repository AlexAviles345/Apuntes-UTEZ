# Superhéroes con JWT

API que entrega un token al iniciar sesión y lo pide en las demás rutas.

## Objetivo

| Requisito | Estado |
|---|---|
| Guardar los usuarios en la base | Cumple |
| Entregar un token al iniciar sesión | Cumple parcialmente |
| Pedir el token en las demás rutas | Cumple |
| Hacer que el token caduque | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as API
    participant B as MySQL
    C->>A: Usuario y contraseña
    A->>B: Buscar usuario
    A->>A: Comparar con BCrypt
    A-->>C: Token firmado
    C->>A: GET /api/superheroes<br>Authorization: Bearer token
    A->>A: Revisar firma y caducidad
    A-->>C: 200 y los datos
```

| Archivo | Qué hace |
|---|---|
| [TokenController.java](src/main/java/com/superheros/api/controllers/TokenController.java) | Recibe los datos y entrega el token |
| [JwtTokenProvider.java](src/main/java/com/superheros/api/security/JwtTokenProvider.java) | Crea y valida los tokens, que duran un día |
| [JwtAuthenticationFilter.java](src/main/java/com/superheros/api/security/JwtAuthenticationFilter.java) | Revisa el token de cada petición |
| [SecurityConfig.java](src/main/java/com/superheros/api/security/SecurityConfig.java) | Indica qué rutas son públicas |
| [JwtSecretKeyGenerator.java](src/main/java/com/superheros/api/security/JwtSecretKeyGenerator.java) | Genera una clave para firmar |

La API no guarda sesiones. El token incluye el usuario y su firma demuestra que no fue modificado.

## Ejecución

Necesita Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8.

1. Crea la base en MySQL. Las tablas se crean solas al iniciar:

   ```sql
   CREATE DATABASE superheroes_jwt CHARACTER SET utf8mb4;
   ```
2. Copia `.env.example` con el nombre `.env` y escribe tus datos. El archivo explica cómo generar `JWT_SECRET`.
3. En esta carpeta, inicia la API:

   ```bash
   mvn spring-boot:run
   ```

4. Con la API iniciada, ejecuta [datos.sql](datos.sql). Crea el usuario `admin` con contraseña `admin`.
5. Pide un token y úsalo:

   ```bash
   curl "http://localhost:8080/auth/login?username=admin&password=admin"
   curl -H "Authorization: Bearer TU_TOKEN" http://localhost:8080/api/superheroes
   ```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El token protege la API. El inicio de sesión expone la contraseña y los errores se confunden.
**Comprobado con:** ejecución con Java 21 y MySQL 8.0.36, con token correcto, alterado y ausente.

### Lo que está bien

- Guarda las contraseñas con BCrypt en la base.
- Los tokens caducan.
- Configura la API sin sesiones, con `STATELESS`.

### Errores y cómo corregirlos

> **La contraseña viaja en la dirección.** [TokenController.java](src/main/java/com/superheros/api/controllers/TokenController.java#L23), líneas 23 a 27.
> **Por qué está mal:** es un `GET` con parámetros. Las direcciones se guardan en el historial y en los registros del servidor, aun con HTTPS.
> **Cómo mejorarlo:** usar `POST` y enviar los datos en el cuerpo.
>
> ```java
> record Acceso(String username, String password) {}
>
> @PostMapping("/login")
> public String login(@RequestBody Acceso acceso) {
>     authenticationManager.authenticate(
>             new UsernamePasswordAuthenticationToken(acceso.username(), acceso.password()));
>     return jwtTokenProvider.generateToken(acceso.username());
> }
> ```

> **Todos los errores se convierten en 403.** [SecurityConfig.java](src/main/java/com/superheros/api/security/SecurityConfig.java#L31), línea 31.
> **Por qué está mal:** cuando algo falla, Spring redirige a `/error`, que también pide sesión. Un superhéroe inexistente o un JSON mal escrito responden 403, y parece un problema de permisos.
> **Cómo mejorarlo:** permitir esa ruta. Con las otras tres, Swagger también abre sin token.
>
> ```java
> .requestMatchers("/auth/login", "/error", "/api-docs/**",
>         "/swagger-ui/**", "/swagger-ui.html").permitAll()
> ```

> **Un superhéroe inexistente da error 500.** [SuperheroService.java](src/main/java/com/superheros/api/services/SuperheroService.java#L25), líneas 25 a 28.
> **Por qué está mal:** se ve al corregir el punto anterior.
> **Cómo mejorarlo:** lanzar `ResponseStatusException` con 404, como en [Basic Auth](../4.%20superheroes-con-basic-auth/README.md).

### Mejoras opcionales

- Agregar una ruta para registrar usuarios. Ahora se insertan en la base a mano.
- Responder 401 si el token falta o no es válido: 403 significa que no hay permiso.
- Un token robado sirve hasta que caduca. Conviene una duración menor, como 15 minutos, y un token para renovarlo.
- `user` es una palabra especial en otras bases de datos. `users` evita problemas.

### Configuración modificada

- La clave para firmar y los datos de MySQL se leen de variables de entorno.
- Se cambió el nombre del paquete, que venía de un proyecto de ejemplo.
- Se agregó `datos.sql` con el usuario de prueba.

## Conceptos para repasar

- [Partes y uso de un JWT](../../Guia%20de%20estudio%20-%20Teoria.md)
- 401 y 403
- Filtros de Spring Security

[Volver a los trabajos](../README.md)
