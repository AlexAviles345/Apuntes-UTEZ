# Examen: personas y CURP

Servicio web que registra personas, revisa que su edad y su CURP coincidan con la fecha de nacimiento y les asigna una clave.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Persona con nombre, edad, fecha de nacimiento y CURP | [Persona.java](src/main/java/com/example/demo/model/Persona.java) | Cumple |
| `GET` que lista a las personas | [PersonaController.java](src/main/java/com/example/demo/controller/PersonaController.java#L20-L23), líneas 20 a 23 | Cumple |
| `POST` que crea una persona | [PersonaController.java](src/main/java/com/example/demo/controller/PersonaController.java#L25-L28), líneas 25 a 28 | Cumple parcialmente |
| Clave: 4 primeras letras de la CURP + 2 últimas + número consecutivo | [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L60-L66), líneas 60 a 66 | Cumple parcialmente |
| Comparar la edad con la fecha de nacimiento | [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L33-L43), líneas 33 a 43 | Cumple parcialmente |
| Comparar la CURP con la fecha de nacimiento | [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L45-L58), líneas 45 a 58 | Cumple parcialmente |
| Sin base de datos | Lista en memoria | Cumple |

## Cómo funciona

```mermaid
flowchart TD
    P["POST /personas"] --> V{"¿Datos completos?"}
    V -- "no" --> E1["400"]
    V -- "sí" --> A{"¿La edad coincide?"}
    A -- "no" --> E2["500"]
    A -- "sí" --> C{"¿La CURP coincide?"}
    C -- "no" --> E2
    C -- "sí" --> G["Crea la clave y guarda"] --> R["200"]
```

La fecha está en los caracteres 5 a 10 de la CURP:

| Caracteres | Contenido | En `PEXA010315MMSRNAA9` |
|---|---|---|
| 1 a 4 | Letras de apellidos y nombre | `PEXA` |
| 5 a 10 | Año, mes y día | `010315` |
| 11 | Sexo | `M` |
| 12 y 13 | Estado | `MS` |
| 14 a 16 | Consonantes internas | `RNA` |
| 17 | Evita repetidos. Número hasta 1999, letra desde 2000 | `A` |
| 18 | Dígito verificador | `9` |

La clave de esa persona, si es la primera, es `PEXAA9001`. La CURP es inventada y su dígito verificador no se calculó.

## Ejecución

Necesita Java 17 o posterior y [Maven](https://maven.apache.org/download.cgi). También se puede abrir la carpeta en IntelliJ IDEA.

```bash
mvn spring-boot:run
```

Desde Postman, envía a `POST http://localhost:8080/personas`:

```json
{
  "nombre": "Ana Prueba",
  "edad": 25,
  "fechaNacimiento": "2001-03-15",
  "curp": "PEXA010315MMSRNAA9"
}
```

La edad debe ser la que se cumple **hoy**: cámbiala según la fecha en que lo pruebes. Usa siempre datos inventados.

### Configuración modificada

Se quitaron los archivos del editor, los compilados y la copia incluida de Maven. El código no cambió.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Con datos correctos funciona, pero las reglas del examen responden 500 y acepta CURP imposibles.
**Comprobado con:** Java 21 y Spring Boot 4.0.3. Se enviaron 16 casos y 600 peticiones a la vez, con datos inventados. Las correcciones de abajo se probaron con los mismos casos.

### Lo que está bien

- Separa controlador, servicio y modelo.
- Recibe el servicio por constructor.
- Calcula la edad con `Period`, que toma en cuenta si ya pasó el cumpleaños.
- Aunque alguien envíe un `consecutivo`, el servidor lo reemplaza por el suyo.

### Errores y cómo corregirlos

> **Un dato incorrecto responde 500 y sin explicación.** [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L41), líneas 41 y 56.
> **Por qué está mal:** `RuntimeException` significa que falló el servidor. El mensaje "La edad no coincide" nunca llega al cliente.
> **Cómo mejorarlo:** lanzar `ResponseStatusException` y agregar una clase que arme las respuestas:
>
> ```java
> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
>         "La edad no coincide con la fecha de nacimiento");
> ```
>
> ```java
> @RestControllerAdvice
> public class ManejadorDeErrores {
>
>     @ExceptionHandler(MethodArgumentNotValidException.class)
>     public ResponseEntity<Map<String, String>> camposInvalidos(MethodArgumentNotValidException e) {
>         Map<String, String> errores = new HashMap<>();
>         e.getBindingResult().getFieldErrors()
>                 .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
>         return ResponseEntity.badRequest().body(errores);
>     }
>
>     @ExceptionHandler(ResponseStatusException.class)
>     public ResponseEntity<Map<String, String>> reglaIncumplida(ResponseStatusException e) {
>         return ResponseEntity.status(e.getStatusCode())
>                 .body(Map.of("error", String.valueOf(e.getReason())));
>     }
> }
> ```

> **Solo revisa el largo de la CURP.** [Persona.java](src/main/java/com/example/demo/model/Persona.java#L22), línea 22.
> **Por qué está mal:** acepta `1111010315999999##`, minúsculas y hasta `<b>!010315********`, que podría terminar como código en una página.
> **Cómo mejorarlo:** revisar el formato:
>
> ```java
> @Pattern(regexp = "[A-Z]{4}\\d{6}[HM][A-Z]{5}[A-Z0-9]\\d",
>         message = "La CURP no tiene el formato correcto")
> private String curp;
> ```
>
> Las claves permitidas pueden cambiar, así que conviene consultar el instructivo oficial.

> **Se pierden personas y se repiten claves.** [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L14-L15), líneas 14 y 15.
> **Por qué está mal:** Spring atiende varias peticiones a la vez con el mismo servicio. `ArrayList` y `contador++` no están hechos para eso. En una prueba, 600 peticiones respondieron 200, pero solo quedaron **508** personas y **428** claves distintas.
> **Cómo mejorarlo:** agregar `synchronized` a `crearPersona` y a `obtenerPersonas`, y devolver `List.copyOf(personas)`. Con el cambio quedaron 600 y 600. Con una base de datos, el número lo daría ella.

> **Acepta fechas futuras y siglos equivocados.** [PersonaService.java](src/main/java/com/example/demo/service/PersonaService.java#L48-L53), líneas 48 a 53.
> **Por qué está mal:** alguien que nace el próximo año se registra con edad 0. Además, compara solo dos cifras del año: 1901 y 2001 son iguales.
> **Cómo mejorarlo:** agregar `@Past` a `fechaNacimiento`. Para el siglo, comparar el carácter 17: número hasta 1999 y letra desde 2000.

> **Permite registrar dos veces la misma CURP.**
> **Por qué está mal:** la CURP identifica a una sola persona.
> **Cómo mejorarlo:** buscarla antes de guardar y responder 409.

> **La lista muestra la CURP y la fecha completas a cualquiera.** [PersonaController.java](src/main/java/com/example/demo/controller/PersonaController.java#L20-L23), líneas 20 a 23.
> **Por qué está mal:** son datos personales y el servicio no pide iniciar sesión.
> **Cómo mejorarlo:** pedir autenticación y devolver otra clase con solo el nombre y la clave.

### Mejoras opcionales

- Responder **201** al crear, con `@ResponseStatus(HttpStatus.CREATED)`.
- Calcular la edad en lugar de pedirla. Aquí se pide porque el examen quería comparar ambas.
- Escribir pruebas para cada regla. La única incluida solo revisa que la aplicación inicie.

## Conceptos para repasar

- [Validar todo lo que entra](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#validar-todo-lo-que-entra)
- [Responder errores sin dar pistas](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-responder-errores-sin-dar-pistas)

[Volver a los exámenes](../README.md)
