# Paquetería con Spring Security y JWT

API para una paquetería: los clientes hacen pedidos, los empleados cambian su estado y los administradores manejan a los usuarios. Para usarla hay que iniciar sesión.

## Objetivo

Objetivo inferido del código y de la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Iniciar sesión y recibir un token | [AuthService.java](api/src/main/java/utez/edu/mx/paqueteria/auth/AuthService.java#L28), líneas 28 a 50 | Cumple parcialmente |
| Validar el token en cada petición | [JWTRequestFilter.java](api/src/main/java/utez/edu/mx/paqueteria/utils/security/JWTRequestFilter.java#L27), líneas 27 a 59 | Cumple |
| Permitir cada ruta según el rol | [PacketController.java](api/src/main/java/utez/edu/mx/paqueteria/modules/packet/PacketController.java#L17) y los demás controladores | Cumple parcialmente |
| Administrar usuarios y artículos | [UserService.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserService.java) y [ArticleService.java](api/src/main/java/utez/edu/mx/paqueteria/modules/article/ArticleService.java) | Cumple parcialmente |
| Hacer pedidos y descontar existencias | [PacketService.java](api/src/main/java/utez/edu/mx/paqueteria/modules/packet/PacketService.java#L103), líneas 103 a 127 | Cumple parcialmente |
| Cambiar el estado de un paquete | [PacketRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/packet/PacketRepository.java#L27), líneas 27 a 33 | No cumple |

## Cómo funciona

```mermaid
erDiagram
    ROL ||--o{ USER : define
    USER ||--o{ PACKET : pide
    PACKET }o--o{ ARTICLE : contiene
    USER {
        bigint id PK
        varchar username
        varchar email
        varchar password
        int id_rol FK
    }
    PACKET {
        bigint id PK
        varchar ordered_on
        int status
        bit delivered
        bigint id_user FK
    }
    ARTICLE {
        bigint id PK
        varchar name
        bigint on_stock
        varchar registered_on
    }
```

### Inicio de sesión

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as /auth
    participant F as Filtro JWT
    participant R as /api/packet
    C->>A: usuario y contraseña
    A-->>C: token firmado, válido por 10 horas
    C->>F: petición con "Authorization: Bearer token"
    F->>F: comprueba firma, usuario y vencimiento
    F->>R: petición con usuario y rol
    R-->>C: respuesta
```

El servidor no guarda la sesión. Cada petición lleva el token, y el filtro lo revisa antes de que llegue al controlador.

### Permisos

| Operación | Administrador | Empleado | Cliente |
|---|---|---|---|
| Consultar, actualizar y eliminar usuarios | Sí | | |
| Consultar usuarios por rol | Sí | Sí | |
| Consultar artículos | Sí | Sí | Sí |
| Registrar y actualizar artículos | Sí | Sí | |
| Consultar todos los paquetes | | Sí | |
| Consultar un paquete o los de un usuario | Sí | | Sí |
| Hacer o cambiar un pedido | | | Sí |
| Cambiar el estado de un paquete | | Sí | |

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Ejecuta las dos primeras instrucciones de [datos.sql](datos.sql) para crear la base.

2. En [UserRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserRepository.java#L46), borra las líneas 46 a 48. Sin este cambio el proyecto no compila; la revisión explica por qué.

3. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección del servidor sin el nombre de la base, como `jdbc:mysql://localhost:3306` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |
   | `JWT_SECRET` | Clave para firmar los tokens. Se genera con `openssl rand -base64 32` |

4. Inicia la aplicación. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

5. Ejecuta el resto de [datos.sql](datos.sql).

6. Importa la [colección de Postman](paqueteria.postman_collection.json). Inicia sesión con uno de los usuarios de prueba y copia el token en la variable `token` de la colección.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El inicio de sesión y los permisos por rol funcionan después de corregir un error de compilación, pero hay fallas de seguridad y el estado de un paquete no puede cambiarse.
**Comprobado con:** la API en ejecución con MySQL, sin las líneas repetidas. Se probaron los tres roles, peticiones sin token, pedidos sin existencias y cambios de estado.

### Lo que está bien

- Separa la seguridad en clases con una sola tarea: crear el token, leerlo y configurar las rutas.
- Usa DTO para no devolver la contraseña de los usuarios.
- Al actualizar un usuario conserva su contraseña.
- Trabaja sin sesiones, como corresponde a una API REST.

### Errores y cómo corregirlos

> **El proyecto no compila.** [UserRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserRepository.java#L46), líneas 46 a 48.
> **Por qué está mal:** `findByUsername` aparece dos veces con los mismos parámetros. Java no permite dos métodos iguales.
> **Cómo mejorarlo:** borrar la segunda declaración.

> **Un cliente puede crear administradores.** [UserController.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserController.java#L39), línea 39.
> **Por qué está mal:** el permiso incluye a `ROLE_CUSTOMER`, y el rol del usuario nuevo se toma de la petición. En la prueba, un cliente creó una cuenta de administrador.
> **Cómo mejorarlo:** `@Secured("ROLE_ADMIN")`. Si los clientes deben registrarse solos, usar otra ruta que siempre asigne el rol de cliente.

> **Las contraseñas se guardan como texto.** [UserService.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserService.java#L130), línea 130, y [UserRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/user/UserRepository.java#L33), líneas 33 a 40.
> **Por qué está mal:** quien vea la base de datos conoce todas las contraseñas. Además, MySQL las compara sin distinguir mayúsculas: "abc" y "ABC" funcionan igual. `BCryptPasswordEncoder` está configurado, pero no se usa.
> **Cómo mejorarlo:** cifrar al guardar y comparar con `matches`:
>
> ```java
> // Al registrar
> user.setPassword(passwordEncoder.encode(user.getPassword()));
>
> // Al iniciar sesión
> User found = userRepository.findByUsername(authLoginDTO.getUser());
> if (found == null || !passwordEncoder.matches(authLoginDTO.getPassword(), found.getPassword())) {
>     return customResponseEntity.get404Response();
> }
> ```

> **Un cliente puede ver los paquetes de otro.** [PacketController.java](api/src/main/java/utez/edu/mx/paqueteria/modules/packet/PacketController.java#L24), líneas 24 a 42.
> **Por qué está mal:** el permiso revisa el rol, pero no a quién pertenece el paquete. Basta cambiar el id en la ruta. También se puede hacer un pedido a nombre de otra persona, porque el usuario viene en los datos.
> **Cómo mejorarlo:** tomar el usuario del token, no de la petición:
>
> ```java
> String username = SecurityContextHolder.getContext().getAuthentication().getName();
> packet.setUser(userRepository.findByUsername(username));
> ```

> **Cambiar el estado de un paquete siempre falla.** [PacketRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/packet/PacketRepository.java#L29), línea 29.
> **Por qué está mal:** una consulta con `@Modifying` cambia datos, así que no puede devolver un `Packet`. Solo admite `void` o la cantidad de filas modificadas.
> **Cómo mejorarlo:** `void changeStatus(...)`.

> **Las existencias pueden quedar en negativo.** [ArticleRepository.java](api/src/main/java/utez/edu/mx/paqueteria/modules/article/ArticleRepository.java#L24), líneas 24 y 29.
> **Por qué está mal:** el pedido se acepta aunque el artículo esté agotado, y se puede "aumentar" con una cantidad negativa.
> **Cómo mejorarlo:** poner la condición en la consulta y revisar cuántas filas cambiaron. Si es 0, no había existencias y el pedido se rechaza.
>
> ```java
> @Modifying
> @Query(value = "UPDATE article SET on_stock = on_stock - 1 WHERE id = :idArticle AND on_stock > 0", nativeQuery = true)
> int decrementStockById(@Param("idArticle") long idArticle);
> ```

> **Actualizar un artículo falla.** [ArticleService.java](api/src/main/java/utez/edu/mx/paqueteria/modules/article/ArticleService.java#L103), líneas 103 y 104.
> **Por qué está mal:** la fecha de registro no viene en la petición y la columna no acepta nulos.
> **Cómo mejorarlo:** conservarla antes de guardar: `article.setRegisteredOn(found.getRegisteredOn());`.

> **Todos los errores responden 403 sin explicación.** [SecurityConfig.java](api/src/main/java/utez/edu/mx/paqueteria/utils/security/SecurityConfig.java#L27), líneas 27 a 31.
> **Por qué está mal:** cuando algo falla, Spring envía la petición a `/error`, que también exige iniciar sesión. Un dato mal escrito, un token ausente y una falla del servidor se ven iguales.
> **Cómo mejorarlo:** permitir `/error` y responder 401 cuando falta el token:
>
> ```java
> .requestMatchers("/auth/**", "/error").permitAll()
> // ...
> http.exceptionHandling(e -> e.authenticationEntryPoint(
>         new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
> ```

> **Dos peticiones pueden mezclar sus respuestas.** [CustomResponseEntity.java](api/src/main/java/utez/edu/mx/paqueteria/utils/CustomResponseEntity.java#L12), línea 12.
> **Por qué está mal:** `body` es un atributo de un objeto que comparten todas las peticiones. Al llamar a esta clase desde ocho hilos a la vez, más de la mitad de las respuestas salieron con datos de otra. Un usuario podría recibir el token de otro.
> **Cómo mejorarlo:** declarar `Map<String, Object> body` dentro de cada método.

### Mejoras opcionales

- En la línea 41 de `UserService.java`, el DTO recibe el nombre de usuario en el lugar del apellido.
- Registrar responde HTTP 200 con el código 201 en el cuerpo. La clave del mensaje dice `mesagge` en lugar de `message`.
- Atender el token vencido o alterado en el filtro, con un `try/catch` que responda 401.
- Repetir `findAll()` para revisar si la lista está vacía hace dos consultas iguales. Basta guardarla en una variable.

Se probó una versión con estas correcciones, salvo la de las respuestas compartidas. Los resultados fueron los esperados.

### Configuración modificada

- Los datos de conexión y la clave de los tokens se leen del archivo `.env`.
- Los usuarios de prueba usan nombres y correos inventados.
- Se quitaron los tokens guardados en la colección de Postman.

## Conceptos para repasar

- [Autenticación con JWT](../../Guia%20de%20estudio%20-%20Teoria.md#12-autenticación-con-jwt)
- [Contraseñas](../../Guia%20de%20estudio%20-%20Teoria.md#13-contraseñas)
- [Permisos](../../Guia%20de%20estudio%20-%20Teoria.md#14-permisos)
- [DTO](../../Guia%20de%20estudio%20-%20Teoria.md#10-dto)

[Volver a los trabajos](../README.md)
