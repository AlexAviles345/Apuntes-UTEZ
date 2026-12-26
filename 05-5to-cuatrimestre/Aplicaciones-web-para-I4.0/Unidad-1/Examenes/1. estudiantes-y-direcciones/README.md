# Examen: estudiantes y direcciones

API protegida con JWT para registrar estudiantes y sus direcciones.

## Objetivo

| Requisito | Estado |
|---|---|
| Iniciar sesión y obtener un token | Cumple parcialmente |
| Rechazar las peticiones sin token | Cumple |
| Consultar todos los estudiantes y uno por `id` | Cumple |
| Agregar y actualizar estudiantes | Cumple parcialmente |
| Agregar y consultar direcciones | Cumple parcialmente |

## Cómo funciona

```mermaid
erDiagram
    ADDRESS ||--o{ STUDENT : "es de"
    STUDENT {
        bigint id PK
        varchar name
        int age
        bigint address_id FK
    }
    ADDRESS {
        bigint id PK
        varchar street
        int cp
        varchar city
    }
```

| Petición | Qué hace |
|---|---|
| `POST /auth/login?username=&password=` | Entrega el token |
| `GET /api/student/getAll` | Lista los estudiantes con su dirección |
| `GET /api/student/getById/{id}` | Consulta uno |
| `POST /api/student/save` | Agrega uno |
| `PUT /api/student/update/{id}` | Actualiza uno |
| `GET /api/address/getAll` | Lista las direcciones |
| `POST /api/address/save` | Agrega una |

La seguridad funciona igual que en [superhéroes con JWT](../../Trabajos/5.%20superheroes-con-jwt/README.md).

## Ejecución

Necesita Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8.

1. Crea la base en MySQL. Las tablas se crean solas al iniciar:

   ```sql
   CREATE DATABASE escuela CHARACTER SET utf8mb4;
   ```
2. Copia `.env.example` con el nombre `.env` y escribe tus datos. El archivo explica cómo generar `JWT_SECRET`.
3. En esta carpeta, inicia la API:

   ```bash
   mvn spring-boot:run
   ```

4. Con la API iniciada, ejecuta [datos.sql](datos.sql). Crea el usuario `admin` con contraseña `admin`.
5. Pide un token y úsalo:

   ```bash
   curl -X POST "http://localhost:8080/auth/login?username=admin&password=admin"
   curl -H "Authorization: Bearer TU_TOKEN" http://localhost:8080/api/student/getAll
   ```

Primero agrega una dirección y después un estudiante:

```json
{ "name": "Ana", "age": 20, "addressEntity": { "id": 1 } }
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las siete rutas funcionan con token. Acepta datos imposibles y cambia los códigos postales que empiezan con 0.
**Comprobado con:** ejecución con Java 21 y MySQL 8.0.36, con datos correctos, incompletos e inexistentes.

### Lo que está bien

- Comprueba que el estudiante exista antes de actualizarlo.
- Usa `POST` para iniciar sesión.
- Relaciona las tablas con `@ManyToOne`.

### Errores y cómo corregirlos

> **Pierde el cero inicial del código postal.** [AddressEntity.java](src/main/java/com/escuela/api/entity/AddressEntity.java#L17), línea 17.
> **Por qué está mal:** `cp` es un número, así que `01000` se guarda como `1000`. Un código postal no se usa para calcular: es texto.
> **Cómo mejorarlo:** cambiarlo a `String`, también en el constructor, *getter* y *setter*. Hibernate no cambia el tipo de una columna que ya existe:
>
> ```sql
> ALTER TABLE address MODIFY cp VARCHAR(5);
> ```

> **Acepta estudiantes vacíos y edades negativas.** [StudentController.java](src/main/java/com/escuela/api/controllers/StudentController.java#L45), líneas 45 a 48.
> **Por qué está mal:** guarda cualquier dato sin revisarlo.
> **Cómo mejorarlo:** agregar `spring-boot-starter-validation`, usar `@NotBlank` en el nombre y `@Min(0)` en la edad, y poner `@Valid` antes de `@RequestBody`.

> **Los errores 404 llegan como 403.** [SecurityConfig.java](src/main/java/com/escuela/api/security/SecurityConfig.java#L32), línea 32.
> **Por qué está mal:** el código responde 404, pero Spring redirige a `/error`, que pide sesión.
> **Cómo mejorarlo:** agregar `"/error"` a las rutas permitidas. Probado: el estudiante inexistente ya responde 404.

> **La contraseña va en la dirección.** [TokenController.java](src/main/java/com/escuela/api/controllers/TokenController.java#L23), líneas 23 a 27.
> **Por qué está mal:** aunque es `POST`, usa parámetros y quedan en los registros del servidor.
> **Cómo mejorarlo:** recibirla en el cuerpo con `@RequestBody`.

### Mejoras opcionales

- Con una dirección inexistente falla con error 500. Conviene buscarla antes de guardar y responder 404.
- Quitar el mensaje de prueba de la consola ([StudentController.java](src/main/java/com/escuela/api/controllers/StudentController.java#L28), línea 28).
- Usar solo `/api/student` y `/api/student/{id}`. El método HTTP ya indica la acción.

### Configuración modificada

- La clave para firmar y los datos de MySQL se leen de variables de entorno.
- Se cambió el nombre del paquete, que venía de un proyecto de ejemplo.
- Se agregó `datos.sql` con el usuario de prueba.

## Conceptos para repasar

- [Seguridad con JWT](../../Guia%20de%20estudio%20-%20Teoria.md)
- Elegir el tipo de dato
- Validación con `@Valid`

[Volver a los trabajos de la unidad](../../Trabajos/README.md)
