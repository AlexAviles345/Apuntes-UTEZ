# Examen: departamentos y empleados

API con las operaciones de un CRUD para empleados que pertenecen a un departamento.

## Objetivo

Objetivo inferido del código y de la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Relacionar empleado y departamento | [Employee.java](api/src/main/java/com/example/demo/modules/employee/Employee.java#L33), líneas 33 a 35 | Cumple |
| Consultar todos y uno | [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L25), líneas 25 a 37 | Cumple |
| Registrar con fecha y estado activo | [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L39), líneas 39 a 53 | Cumple parcialmente |
| Actualizar | [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L55), líneas 55 a 70 | Cumple parcialmente |
| Eliminar | [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L72), líneas 72 a 89 | Cumple |

## Cómo funciona

```mermaid
erDiagram
    DEPARTMENT ||--o{ EMPLOYEE : tiene
    DEPARTMENT {
        bigint id PK
        varchar name
    }
    EMPLOYEE {
        bigint id PK
        varchar name
        varchar surname
        varchar lastname
        bit status
        varchar date
        bigint id_department FK
    }
```

Todas las rutas empiezan con `/examen/employee`:

| Método y ruta | Datos que recibe |
|---|---|
| `GET /examen/employee` | |
| `GET /examen/employee/{id}` | |
| `POST /examen/employee` | `{"name": "Ana", "surname": "López", "lastname": "Ruiz", "department": {"id": 1}}` |
| `PUT /examen/employee` | Los mismos datos y el `id` |
| `DELETE /examen/employee` | `{"id": 1}` |

`CustomResponseEntity` reúne las cuatro respuestas posibles, para que todas tengan la misma forma: `data`, `message`, `status` y `code`.

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Crea la base de datos:

   ```sql
   CREATE DATABASE departamentos;
   ```

2. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/departamentos` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |

3. Inicia la aplicación. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Agrega un departamento en MySQL, porque la API no tiene una ruta para hacerlo:

   ```sql
   INSERT INTO departamentos.department(name) VALUES ('Contabilidad');
   ```

5. Importa la [colección de Postman](examen.postman_collection.json).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cinco operaciones responden, pero actualizar desactiva al empleado y los códigos de crear y actualizar están intercambiados.
**Comprobado con:** la API en ejecución con MySQL. Se probaron las cinco rutas, datos incompletos y registros inexistentes.

### Lo que está bien

- Reúne las respuestas en una sola clase, sin repetir código en cada método.
- Responde 404 cuando el empleado no existe, en las tres operaciones que lo buscan.
- `updatable = false` evita que la fecha de registro cambie.

### Errores y cómo corregirlos

> **Actualizar desactiva al empleado.** [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L62), línea 62.
> **Por qué está mal:** guarda el objeto tal como llega. Si la petición no incluye `status`, su valor es `false` y el empleado queda inactivo.
> **Cómo mejorarlo:** conservar el estado que ya tenía, antes de guardar:
>
> ```java
> employee.setStatus(found.isStatus());
> employeeRepository.save(employee);
> ```

> **Los códigos 200 y 201 están intercambiados.** [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L46), líneas 46 y 63.
> **Por qué está mal:** 201 significa que se creó un recurso. Aquí registrar responde 200 y actualizar responde 201. Además, `get201Response` ignora el mensaje que recibe y siempre dice "Registro exitoso".
> **Cómo mejorarlo:** usar `get201Response("Registro exitoso")` al guardar y `get200Response("Actualización exitosa", null)` al actualizar. En [CustomResponseEntity.java](api/src/main/java/com/example/demo/utils/CustomResponseEntity.java#L43), línea 43, poner `body.put("message", message)`.

> **La fecha se guarda como texto.** [Employee.java](api/src/main/java/com/example/demo/modules/employee/Employee.java#L30), líneas 30 y 31, y [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L44), línea 44.
> **Por qué está mal:** se guarda algo como `Thu Dec 24 15:00:26 CST 2026`. No se puede ordenar ni filtrar por fecha en la base de datos.
> **Cómo mejorarlo:** usar el tipo `LocalDateTime` y `LocalDateTime.now()`.

> **Los datos no válidos responden 500.** [EmployeeService.java](api/src/main/java/com/example/demo/modules/employee/EmployeeService.java#L41), líneas 41 a 52.
> **Por qué está mal:** si falta el apellido o el departamento no existe, el `catch` no alcanza a responder 400: la transacción ya está marcada para deshacerse.
> **Cómo mejorarlo:** quitar el `try/catch` y atender el error con `@RestControllerAdvice`, como se explica en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores).

> **Dos peticiones pueden mezclar sus respuestas.** [CustomResponseEntity.java](api/src/main/java/com/example/demo/utils/CustomResponseEntity.java#L15), línea 15.
> **Por qué está mal:** Spring crea un solo objeto de esta clase para todas las peticiones, y `body` es un atributo compartido. Una puede reemplazar los datos de otra antes de que se envíen.
> **Cómo mejorarlo:** declarar `Map<String, Object> body` dentro de cada método.

### Mejoras opcionales

- Usar `DELETE /examen/employee/{id}`. Algunos clientes y servidores ignoran el cuerpo de una petición `DELETE`.
- En `findAll`, la condición `list != null` siempre se cumple: el repositorio devuelve una lista vacía, no `null`.
- Los atributos de [Department.java](api/src/main/java/com/example/demo/modules/department/Department.java#L16) son públicos. Con atributos privados y métodos `get` y `set` se controla su acceso.

### Configuración modificada

- Los datos de conexión se leen del archivo `.env`.

## Conceptos para repasar

- [Servicios y transacciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-servicios-y-transacciones)
- [Respuestas y errores](../../Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores)

[Volver a la materia](../../../README.md)
