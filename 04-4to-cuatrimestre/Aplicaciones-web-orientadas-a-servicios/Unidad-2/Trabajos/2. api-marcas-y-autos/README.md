# API de marcas y autos

API con las operaciones básicas para administrar autos. Cada auto pertenece a una marca.

## Objetivo

Objetivo inferido del código y de la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Relacionar autos y marcas | [Car.java](api/src/main/java/utez/edu/mx/crudApi/car/Car.java#L34), líneas 34 a 36 | Cumple |
| Consultar todos los autos y uno por su id | [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L22), líneas 22 a 44 | Cumple |
| Registrar un auto con su fecha | [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L46) y [Car.java](api/src/main/java/utez/edu/mx/crudApi/car/Car.java#L105) | Cumple |
| Actualizar un auto | [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L65), líneas 65 a 87 | No cumple |
| Eliminar un auto | [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L89), líneas 89 a 117 | Cumple |

## Cómo funciona

```mermaid
erDiagram
    BRAND ||--o{ CAR : tiene
    BRAND {
        int id PK
        varchar name
    }
    CAR {
        bigint id PK
        varchar plates
        varchar model
        varchar color
        date created_at
        int id_brand FK
    }
```

| Método y ruta | Qué hace | Respuesta correcta |
|---|---|---|
| `GET /crud/car` | Lista los autos | 200 |
| `GET /crud/car/{id}` | Busca un auto | 200, o 404 si no existe |
| `POST /crud/car` | Registra un auto | 201 |
| `PUT /crud/car/{id}` | Actualiza un auto | 200 |
| `DELETE /crud/car/{id}` | Elimina un auto | 200, o 404 si no existe |

Para registrar un auto se envía el id de una marca que ya exista:

```json
{
  "model": "Civic Type R",
  "color": "gris",
  "plates": "123-ABC",
  "brand": { "id": 1 }
}
```

La fecha no se envía: el método con `@PrePersist` la asigna justo antes de guardar.

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Crea la base de datos:

   ```sql
   CREATE DATABASE crudapi;
   ```

2. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/crudapi` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |

3. Inicia la aplicación. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Agrega las marcas en MySQL, porque la API no tiene una ruta para hacerlo:

   ```sql
   INSERT INTO crudapi.brand(name) VALUES ('Honda'), ('Toyota'), ('Nissan');
   ```

5. Importa la [colección de Postman](autos.postman_collection.json). La API responde en `http://localhost:8080`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Consultar, registrar y eliminar funcionan. Actualizar falla si no se envía también la fecha.
**Comprobado con:** la API en ejecución con MySQL. Se probaron las cinco rutas con datos correctos, incompletos e inexistentes.

### Lo que está bien

- Separa controlador, servicio y repositorio.
- Revisa que el registro exista antes de actualizarlo o borrarlo.
- Devuelve 201 al crear y 404 cuando no encuentra el auto.
- `@JsonIgnore` en la lista de autos de la marca evita un ciclo al convertir a JSON.

### Errores y cómo corregirlos

> **Actualizar un auto responde 500.** [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L70), líneas 70 a 77.
> **Por qué está mal:** la petición de actualización no incluye la fecha y `@PrePersist` solo la asigna al crear. El campo queda vacío y la columna no acepta nulos.
> **Cómo mejorarlo:** indicar que la fecha nunca se modifica. Al usar `LocalDate` también se corrige el error siguiente.
>
> ```java
> @Column(name = "created_at", nullable = false, updatable = false)
> @JsonFormat(pattern = "dd-MM-yyyy")
> private LocalDate createdAt;
>
> @PrePersist
> public void setDate() {
>     this.createdAt = LocalDate.now();
> }
> ```

> **La fecha puede cambiar un día.** [Car.java](api/src/main/java/utez/edu/mx/crudApi/car/Car.java#L29), líneas 29 a 32.
> **Por qué está mal:** `Date` guarda un instante, no un día del calendario. El JSON se lee en hora UTC y la base usa la hora local. En la prueba se envió `12-09-2024` y se guardó `11-09-2024`.
> **Cómo mejorarlo:** usar `LocalDate`, que solo tiene día, mes y año.

> **Los datos no válidos también responden 500.** [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L50), líneas 50 a 56.
> **Por qué está mal:** ocurre si falta el color o la marca no existe. El `catch` prepara una respuesta 400, pero el error ya marcó la transacción para deshacerse. Al terminar el método, Spring lanza otro error y esa respuesta se pierde.
> **Cómo mejorarlo:** quitar el `try/catch` del servicio y atender el error en una clase aparte. Con este cambio la respuesta fue 400:
>
> ```java
> @RestControllerAdvice
> public class ErroresController {
>     @ExceptionHandler(DataIntegrityViolationException.class)
>     public ResponseEntity<?> datosNoValidos(DataIntegrityViolationException e) {
>         return ResponseEntity.badRequest()
>                 .body(Map.of("message", "Revisa los datos enviados", "status", 400));
>     }
> }
> ```

> **Actualizar un auto que no existe responde 400.** [CarService.java](api/src/main/java/utez/edu/mx/crudApi/car/CarService.java#L83), líneas 83 a 85.
> **Por qué está mal:** el cuerpo dice `NOT_FOUND`, pero el código HTTP es 400. Las demás rutas responden 404 en el mismo caso.
> **Cómo mejorarlo:** `return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);` y usar `HttpStatus.NOT_FOUND.value()` en el cuerpo.

> **La lista no muestra el id de cada auto.** [Car.java](api/src/main/java/utez/edu/mx/crudApi/car/Car.java#L17), línea 17.
> **Por qué está mal:** las rutas para actualizar y eliminar piden el id, pero quien usa la API no puede conocerlo.
> **Cómo mejorarlo:** quitar `@JsonIgnore` del id.

### Mejoras opcionales

- Agregar rutas para las marcas. Hoy solo pueden crearse con SQL.
- Al mensaje de la lista vacía le falta una palabra: "Todavía **no** hay registros", en la línea 27.
- Quitar las importaciones que no se usan, como `org.apache.coyote.Response`.

### Configuración modificada

- Los datos de conexión se leen del archivo `.env`.

## Conceptos para repasar

- [Entidades](../../Guia%20de%20estudio%20-%20Teoria.md#4-entidades)
- [Servicios y transacciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-servicios-y-transacciones)
- [Respuestas y errores](../../Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores)

[Volver a los trabajos](../README.md)
