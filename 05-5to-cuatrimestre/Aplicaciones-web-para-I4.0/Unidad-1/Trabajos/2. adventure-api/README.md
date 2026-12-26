# Adventure API

API para registrar viajes, con búsquedas por país y por estado.

## Objetivo

| Requisito | Estado |
|---|---|
| Consultar todos los viajes | Cumple |
| Buscar por país | Cumple |
| Buscar por estado | Cumple |
| Agregar un viaje | Cumple parcialmente |
| Actualizar un viaje | Cumple parcialmente |
| Eliminar un viaje | Cumple |

## Cómo funciona

| Petición | Qué hace |
|---|---|
| `GET /traveladventures` | Devuelve todos |
| `GET /traveladventures/bycountry/{country}` | Busca por país. El dato va en la ruta |
| `GET /traveladventures/bystate?state=` | Busca por estado. El dato va como parámetro |
| `POST /traveladventures` | Agrega uno |
| `PUT /traveladventures/{id}` | Actualiza uno |
| `DELETE /traveladventures/{id}` | Elimina uno y responde 204 |

```mermaid
flowchart LR
    A["Controller<br>recibe la petición"] --> B["Service<br>aplica las reglas"]
    B --> C["Repository<br>consulta la base"]
    C --> D[("MySQL")]
```

`findByCountry` y `findByState` no tienen consulta escrita. Spring Data la crea a partir del nombre del método.

![Búsqueda del estado Lisboa en Swagger, con un resultado](imagenes/swagger.webp)

## Ejecución

Necesita Java 21, [Maven](https://maven.apache.org/download.cgi) y MySQL 8.

1. Ejecuta [aventuras.sql](aventuras.sql) en MySQL. Crea la base `travel_adventure` con 349 viajes de ejemplo.
2. Copia `.env.example` con el nombre `.env` y escribe tus datos.
3. En esta carpeta, inicia la API:

   ```bash
   mvn spring-boot:run
   ```

Abre `http://localhost:8080/swagger-ui.html` para probar cada ruta desde el navegador.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Todas las rutas pedidas funcionan. Falta validar los datos que recibe.
**Comprobado con:** ejecución con Java 21 y MySQL 8.0.36, con datos correctos, incompletos e inexistentes.

### Lo que está bien

- Separa controlador, servicio y repositorio.
- Responde 404 si el viaje no existe y 204 al eliminar.
- Documenta la API con Swagger.

### Errores y cómo corregirlos

> **Agregar puede sobrescribir un viaje.** [TravelAdventureController.java](src/main/java/com/example/Adventure_API/controllers/TravelAdventureController.java#L38), líneas 38 a 41.
> **Por qué está mal:** si el JSON incluye un `id` que ya existe, `save` lo actualiza en lugar de crear otro. Se pierde el viaje anterior.
> **Cómo mejorarlo:** ignorar el identificador que envía el cliente.
>
> ```java
> @PostMapping("")
> public Adventure addTravelAdventure(@Valid @RequestBody Adventure adventure) {
>     adventure.setId(null);
>     return travelAdventureService.save(adventure);
> }
> ```

> **Los datos incompletos causan un error 500.** [Adventure.java](src/main/java/com/example/Adventure_API/entity/Adventure.java#L22), líneas 22 a 38.
> **Por qué está mal:** sin `blogCompleted`, la base rechaza el registro y la API responde como si ella hubiera fallado. También acepta `-5` fotos y la fecha `"ayer"`.
> **Cómo mejorarlo:** agregar `spring-boot-starter-validation` y poner las reglas en la entidad. Con `@Valid`, la API responde 400.
>
> ```java
> @PositiveOrZero
> private Long numPhotos;
>
> @NotNull
> private Boolean blogCompleted;
> ```
>
> Probado: rechaza ambos casos y ya no sobrescribe.

### Mejoras opcionales

- Usar `LocalDate` para la fecha. Primero hay que cambiar los datos de ejemplo, que tienen `0000-00-00`.
- Responder 201 al crear.
- Quitar la importación de `org.apache.coyote.Response`, que no se usa.
- Usar `/traveladventures?country=` y `?state=` para que las dos búsquedas sean iguales.

### Configuración modificada

- Los datos de MySQL se leen de variables de entorno.
- En los datos de ejemplo se repararon los acentos dañados.

## Conceptos para repasar

- [Capas de una API con Spring](../../Guia%20de%20estudio%20-%20Teoria.md)
- `@PathVariable` y `@RequestParam`
- Consultas por nombre de método

[Volver a los trabajos](../README.md)
