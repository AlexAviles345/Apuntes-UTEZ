# Categorías y productos

API resuelta en clase para repasar un CRUD con dos entidades y un cambio de estado.

## Objetivo

Objetivo inferido del código y de la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Administrar categorías | [CategoryService.java](api/src/main/java/utez/edu/mx/examenu2/modules/category/CategoryService.java) | Cumple |
| Administrar productos con su categoría | [ProductService.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductService.java) | Cumple parcialmente |
| Activar y desactivar un producto | [ProductRepository.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductRepository.java#L17), líneas 17 a 19 | Cumple |

## Cómo funciona

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : agrupa
    CATEGORY {
        bigint id PK
        varchar name
    }
    PRODUCT {
        bigint id PK
        varchar name
        varchar description
        int stock
        bit status
        bigint id_category FK
    }
```

| Método y ruta | Qué hace |
|---|---|
| `GET /api/category` y `GET /api/category/{id}` | Consulta categorías |
| `POST /api/category` y `PUT /api/category` | Registra o actualiza una categoría |
| `GET /api/product` y `GET /api/product/{id}` | Consulta productos |
| `POST /api/product` y `PUT /api/product` | Registra o actualiza un producto |
| `PUT /api/product/changestatus/{id}` | Cambia el estado de un producto |

El cambio de estado se hace con una sola instrucción. `NOT status` convierte el activo en inactivo y al revés, sin consultar antes su valor:

```java
@Modifying
@Query(value = "UPDATE product SET status = NOT status WHERE id = :id", nativeQuery = true)
void changeStatus(@Param("id") long id);
```

`@Modifying` es necesario en las consultas que cambian datos.

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Crea la base de datos:

   ```sql
   CREATE DATABASE tienda;
   ```

2. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/tienda` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |

3. Inicia la aplicación. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Importa la [colección de Postman](productos.postman_collection.json). Registra primero una categoría y después un producto.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las rutas funcionan, pero un producto agotado no puede volver a tener existencias.
**Comprobado con:** la API en ejecución con MySQL. Se probaron todas las rutas, existencias en cero y negativas, y registros inexistentes.

### Lo que está bien

- El repositorio cambia el estado con una sola consulta.
- Al actualizar un producto conserva su estado actual.
- Usa una clase común para las respuestas.

### Errores y cómo corregirlos

> **Un producto con cero existencias no se puede reabastecer.** [ProductService.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductService.java#L69), línea 69.
> **Por qué está mal:** si las existencias actuales son 0, conserva el 0 e ignora el valor nuevo. Aun así responde "Operación exitosa".
> **Cómo mejorarlo:** eliminar esa línea, para que se guarde la cantidad que llega.

> **Acepta existencias negativas.** [ProductService.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductService.java#L47), líneas 47 y 48.
> **Por qué está mal:** la condición devuelve 0 cuando el valor es 0 y, si no, el mismo valor. No cambia nada.
> **Cómo mejorarlo:**
>
> ```java
> if (product.getStock() < 0) {
>     return customResponseEntity.get400();
> }
> ```

> **Los códigos no son iguales en casos iguales.** [ProductService.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductService.java#L33), líneas 33, 66 y 89, y [CategoryService.java](api/src/main/java/utez/edu/mx/examenu2/modules/category/CategoryService.java#L47), líneas 47 a 51.
> **Por qué está mal:** un producto que no existe responde 400 al consultarlo o actualizarlo, y 404 al cambiar su estado. Registrar una categoría responde 200, y registrar un producto, 201.
> **Cómo mejorarlo:** usar 404 cuando no existe, 201 al crear y 200 al actualizar.

> **Los datos no válidos responden 500.** [ProductService.java](api/src/main/java/utez/edu/mx/examenu2/modules/product/ProductService.java#L45), líneas 45 a 59.
> **Por qué está mal:** si falta el nombre, el `catch` no alcanza a responder 400 porque la transacción ya está marcada para deshacerse.
> **Cómo mejorarlo:** atender el error con `@RestControllerAdvice`, como se explica en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores).

> **Dos peticiones pueden mezclar sus respuestas.** [CustomResponseEntity.java](api/src/main/java/utez/edu/mx/examenu2/utils/CustomResponseEntity.java#L12), línea 12.
> **Por qué está mal:** `body` es un atributo compartido por todas las peticiones.
> **Cómo mejorarlo:** declararlo dentro de cada método.

### Mejoras opcionales

- El mensaje "Operacion exitosamessage" tiene texto de más.

### Configuración modificada

- Los datos de conexión se leen del archivo `.env`.

## Conceptos para repasar

- [Repositorios](../../Guia%20de%20estudio%20-%20Teoria.md#6-repositorios)
- [Respuestas y errores](../../Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores)

[Volver a la materia](../../../README.md)
