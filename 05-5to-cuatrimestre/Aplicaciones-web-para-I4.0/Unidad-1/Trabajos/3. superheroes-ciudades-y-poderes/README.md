# Superhéroes, ciudades y poderes

API con tres tablas relacionadas: cada superhéroe tiene una ciudad y un poder.

## Objetivo

| Requisito | Estado |
|---|---|
| Relacionar superhéroes con ciudades y poderes | Cumple |
| Consultar, agregar y borrar ciudades | Cumple parcialmente |
| Consultar y agregar poderes | Cumple parcialmente |
| CRUD de superhéroes | Cumple parcialmente |

## Cómo funciona

```mermaid
erDiagram
    CITY_ENTITY ||--o{ SUPERHEROES : "vive en"
    SUPER_POWER ||--o{ SUPERHEROES : tiene
    SUPERHEROES {
        bigint id PK
        varchar name
        varchar real_name
        int super_power_id FK
        int city_id FK
    }
    CITY_ENTITY {
        int id PK
        varchar name
        varchar country
    }
    SUPER_POWER {
        int id PK
        varchar name
        varchar description
    }
```

La relación se declara en [SuperheroEntity.java](src/main/java/com/superheros/api/entity/SuperheroEntity.java#L32) con `@ManyToOne`: muchos superhéroes pueden tener la misma ciudad.

| Petición | Qué hace |
|---|---|
| `GET /api/superheroes/crud` | Lista los superhéroes con su ciudad y su poder |
| `GET /api/superheroes/{id}` | Consulta uno |
| `POST /api/superheroes/crud` | Agrega uno |
| `PUT /api/superheroes/{id}` | Actualiza uno |
| `DELETE /api/superheroes/crud/{id}` | Elimina uno |
| `GET`, `POST /api/city` | Lista y agrega ciudades |
| `GET`, `DELETE /api/city/{id}` | Consulta y elimina una ciudad |
| `GET /api/superpower/` | Lista los poderes |
| `POST /api/superpower/path` | Agrega un poder |

Para agregar un superhéroe basta con el `id` de su ciudad y su poder:

```json
{
  "name": "Batman",
  "realName": "Bruce Wayne",
  "city": { "id": 1 },
  "superPower": { "id": 1 }
}
```

## Ejecución

Necesita Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8.

1. Crea la base en MySQL. Las tablas se crean solas al iniciar:

   ```sql
   CREATE DATABASE superheroes_db CHARACTER SET utf8mb4;
   ```
2. Copia `.env.example` con el nombre `.env` y escribe tus datos.
3. En esta carpeta, inicia la API:

   ```bash
   mvn spring-boot:run
   ```

Abre `http://localhost:8080/swagger-ui.html`. Agrega primero una ciudad y un poder.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las relaciones funcionan. Los casos con datos que no existen terminan en error 500.
**Comprobado con:** ejecución con Java 21 y MySQL 8.0.36. Se probaron todas las rutas.

### Lo que está bien

- Evita repetir el nombre de la ciudad en cada superhéroe.
- `CityService` responde 404 cuando no encuentra el registro.
- Los servicios reciben sus dependencias de Spring.

### Errores y cómo corregirlos

> **Actualizar un superhéroe inexistente da error 500.** [SuperheroController.java](src/main/java/com/superheros/api/controllers/SuperheroController.java#L101), líneas 101 a 105.
> **Por qué está mal:** no comprueba que exista, a diferencia de consultar y eliminar. Además, si falta un campo en el JSON, se guarda vacío.
> **Cómo mejorarlo:** ```java
> if (superheroService.findById(id).isEmpty()) {
>     throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro ese registro");
> }
> ```

> **Una ciudad inexistente también da error 500.** [SuperheroController.java](src/main/java/com/superheros/api/controllers/SuperheroController.java#L96), líneas 96 a 99.
> **Por qué está mal:** se intenta guardar la relación sin revisar. Cuando la ciudad sí existe, la respuesta muestra su nombre como `null`.
> **Cómo mejorarlo:** buscarla antes. `getById` ya responde 404 y devuelve sus datos completos.
>
> ```java
> if (superhero.getCity() != null) {
>     superhero.setCity(cityService.getById(superhero.getCity().getId()));
> }
> ```
>
> Se hace lo mismo con el poder.

> **No se puede eliminar una ciudad en uso.** [CityService.java](src/main/java/com/superheros/api/services/CityService.java#L33), líneas 33 a 39.
> **Por qué está mal:** MySQL lo impide, lo cual es correcto, pero la API responde 500.
> **Cómo mejorarlo:** avisar con un 409, que significa conflicto.
>
> ```java
> // SuperheroRepository
> boolean existsByCityId(Integer cityId);
>
> // CityService
> if (superheroRepository.existsByCityId(id)) {
>     throw new ResponseStatusException(HttpStatus.CONFLICT, "La ciudad tiene superheroes");
> }
> ```

> **Las rutas de poderes no siguen el mismo formato.** [SuperPowerController.java](src/main/java/com/superheros/api/controllers/SuperPowerController.java#L12), líneas 12 y 23.
> **Por qué está mal:** `/path` es un nombre de ejemplo que se quedó. Y `/api/superpower`, sin la diagonal final, responde 404.
> **Cómo mejorarlo:** usar `@RequestMapping("/api/superpower")` y `@PostMapping` sin ruta. En superhéroes, quitar `/crud`.

### Mejoras opcionales

- `@Table(name = "")` en `CityEntity` no define un nombre. La tabla se llama `city_entity`; conviene escribir `city`.
- Quitar el código comentado de `SuperheroController`.
- `getSuperheroById` consulta la base dos veces. Puede devolver el resultado de la primera.

### Configuración modificada

- Los datos de MySQL se leen de variables de entorno.
- Se cambió el nombre del paquete, que venía de un proyecto de ejemplo.

## Conceptos para repasar

- [Relaciones con JPA](../../Guia%20de%20estudio%20-%20Teoria.md)
- Códigos 404, 409 y 500
- Llaves foráneas

[Volver a los trabajos](../README.md)
