# Proyecto integrador: supermercado

API que simula un supermercado: los clientes llenan un carrito, se forman en la caja y compran. Usa una pila y una cola propias dentro de una aplicación con Spring Boot.

**Tecnologías:** Java 17, Spring Boot 3.4, Spring Data JPA, MySQL y Swagger.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Registrar clientes y productos | [client](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/client) y [product](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product) | Cumple |
| Agregar y eliminar productos del carrito | [ProductCartService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product_cart/ProductCartService.java#L76) | Cumple parcialmente |
| Deshacer la última eliminación con una **pila** | [ProductCartService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product_cart/ProductCartService.java#L168) | Cumple |
| Formar a los clientes en la caja con una **cola** | [BoxService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/box/BoxService.java#L40) | Cumple |
| Comprar y calcular el total | [SupermarketService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/supermarket/SupermarketService.java#L64) | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    A["Registrar cliente<br>y productos"] --> B["Agregar<br>al carrito"]
    B --> C["Formarse<br>en la caja"]
    C --> D["Atender al<br>siguiente"]
    D --> E["Comprar"]
    B -->|eliminar| P[("Pila de<br>eliminados")]
    P -->|deshacer| B
    C -.- Q[("Cola de<br>clientes")]
```

### Dónde se usa cada estructura

| Estructura | Uso | Por qué |
|---|---|---|
| [Queue.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/utils/Queue.java) | Fila de la caja | Se atiende primero a quien llegó primero |
| [Stack.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/utils/Stack.java) | Productos eliminados | Se restaura primero lo último que se eliminó |
| `HashMap` | Una pila por cliente, con su id como clave | Encuentra el historial de cada cliente sin recorrer los demás |

### Datos

```mermaid
erDiagram
    CLIENT ||--o{ PRODUCT_CART : tiene
    PRODUCT ||--o{ PRODUCT_CART : aparece_en
    CLIENT {
        bigint id PK
        varchar name
    }
    PRODUCT {
        bigint id PK
        varchar name
        double price
    }
    PRODUCT_CART {
        bigint id PK
        int amount
        bigint id_client FK
        bigint id_product FK
    }
```

### Rutas

![Rutas de la API agrupadas por controlador en Swagger](imagenes/01-endpoints.webp)

| Método y ruta | Qué hace | Datos que recibe |
|---|---|---|
| `POST /cliente/agregarCliente` | Registra un cliente | `{"name": "Ana"}` |
| `POST /producto/agregarProducto` | Registra un producto | `{"name": "Leche", "price": 25.5}` |
| `POST /carrito/agregar` | Agrega un producto al carrito | `{"amount": 2, "client": {"id": 1}, "product": {"id": 1}}` |
| `GET /carrito/{clienteId}` | Muestra el carrito | |
| `POST /carrito/eliminar` | Quita un producto y lo guarda en la pila | `{"client": {"id": 1}, "product": {"id": 1}}` |
| `POST /carrito/deshacer` | Restaura el último eliminado | `{"client": {"id": 1}}` |
| `POST /caja/agregar` | Forma a un cliente | `{"id": 1}` |
| `GET /caja/obtenerFila` | Muestra quién está formado | |
| `GET /caja/atender` | Pasa al siguiente a la caja | |
| `POST /supermercado/comprar/{id}` | Cobra al cliente que está en la caja y vacía su carrito | |

Las rutas `/cliente` y `/producto` también permiten consultar todos, consultar uno y eliminar.

Respuesta de una compra:

```json
{
  "code": "200",
  "status": "OK",
  "message": "El cliente ha comprado exitosamente",
  "data": {
    "fullPayment": 102.0,
    "client": { "id": 1, "name": "Ana" },
    "products": [
      { "id": 1, "name": "Leche", "price": 25.5, "amount": 2 },
      { "id": 2, "name": "Pan", "price": 17.0, "amount": 3 }
    ]
  }
}
```

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Crea la base de datos:

   ```sql
   CREATE DATABASE supermercado;
   ```

2. Entra a la carpeta `supermercado`, copia [.env.example](supermercado/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/supermercado` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |

3. Inicia la aplicación. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Abre `http://localhost:8080/swagger-ui.html` para probar las rutas, o importa la [colección de Postman](supermercado/postman/supermercado.postman_collection.json).

### Swagger en Spring Boot

La página de pruebas se genera con una dependencia en [pom.xml](supermercado/pom.xml) y dos líneas en [application.properties](supermercado/src/main/resources/application.properties):

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.7.0</version>
</dependency>
```

```properties
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/api-docs
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El recorrido completo de una compra funciona. Los problemas aparecen con productos repetidos y datos no válidos.
**Comprobado con:** la aplicación en ejecución con MySQL. Se probó el recorrido normal, productos repetidos, cantidades negativas, clientes inexistentes y deshacer después de comprar.

### Lo que está bien

- Elige cada estructura por el problema que resuelve: cola para la fila y pila para deshacer.
- Separa controladores, servicios, repositorios y objetos de respuesta.
- Solo puede comprar el cliente que está en la caja.
- No permite formar dos veces a la misma persona en la fila.

### Errores y cómo corregirlos

> **Agregar dos veces el mismo producto altera el carrito.** [ProductCartRepository.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product_cart/ProductCartRepository.java#L25), líneas 25 a 27.
> **Por qué está mal:** la consulta selecciona `p.*`, y con ella el `id` del **producto**. JPA lo toma como si fuera el `id` del registro del carrito. Si la leche se agrega con cantidad 2 y después con 5, los dos registros parecen el mismo y se muestran 2 y 2. El total también sale mal, y al eliminarla la respuesta es un error 500.
> **Cómo mejorarlo:** usar `findProductsInCart`, que ya existe y devuelve solo las columnas del carrito; JPA obtiene el producto por la relación. Además, sumar la cantidad cuando el producto ya está:
>
> ```java
> ProductCart existente = productCartRepository.findProductCartClient(idClient, idProduct);
> if (existente != null) {
>     existente.setAmount(existente.getAmount() + productCart.getAmount());
>     productCart = existente;
> }
> productCartRepository.save(productCart);
> ```

> **Acepta cantidades y precios negativos.** [ProductCartService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product_cart/ProductCartService.java#L76), línea 76, y [ProductService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product/ProductService.java#L59), línea 59.
> **Por qué está mal:** no revisa los datos antes de guardarlos. En la prueba, una compra terminó con un total de -114.0.
> **Cómo mejorarlo:** rechazar los valores no válidos, y comprobar que el cliente y el producto existan.
>
> ```java
> if (productCart.getAmount() <= 0) {
>     return customResponseEntity.get400Response("La cantidad debe ser mayor que cero");
> }
> ```

> **Algunos datos no válidos responden 500.** [ProductCartService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/product_cart/ProductCartService.java#L77), líneas 77 a 85, y [ClientService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/client/ClientService.java#L65), líneas 65 a 73.
> **Por qué está mal:** ocurre al agregar un producto a un cliente que no existe o al eliminar un cliente con productos en su carrito. El `catch` prepara una respuesta 400, pero Spring ya marcó la transacción para deshacerse y lanza otro error al terminar el método.
> **Cómo mejorarlo:** comprobar la condición antes de llamar al repositorio, en lugar de esperar a que falle.

> **Se puede deshacer después de comprar.** [SupermarketService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/supermarket/SupermarketService.java#L83), línea 83.
> **Por qué está mal:** la compra vacía el carrito, pero no la pila de eliminados. `POST /carrito/deshacer` regresa un producto de la compra anterior.
> **Cómo mejorarlo:** borrar el historial del cliente en el mismo punto, con `historyActionsCart.remove(idClient)` desde un método de `ProductCartService`.

> **Una petición `GET` cambia los datos.** [BoxController.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/box/BoxController.java#L20), línea 20.
> **Por qué está mal:** `GET /caja/atender` saca a un cliente de la fila. Los navegadores y otras herramientas pueden repetir un `GET` porque suponen que solo consulta.
> **Cómo mejorarlo:** usar `@PostMapping("/atender")`.

> **Registrar un cliente puede reemplazar a otro.** [ClientService.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/modules/client/ClientService.java#L49), línea 49.
> **Por qué está mal:** si los datos incluyen un `id` que ya existe, `save` actualiza ese registro.
> **Cómo mejorarlo:** usar `client.setId(0)` antes de guardar, o recibir un objeto que no tenga `id`.

> **La respuesta se guarda en un atributo compartido.** [CustomResponseEntity.java](supermercado/src/main/java/utez/edu/mx/integradora4D_EDPAW/utils/CustomResponseEntity.java#L12), línea 12.
> **Por qué está mal:** Spring crea una sola instancia para todas las peticiones. Si dos llegan al mismo tiempo, una puede escribir en la respuesta de la otra.
> **Cómo mejorarlo:** declarar `body` dentro de cada método. En `get201Response`, línea 37, también hay que devolver `HttpStatus.CREATED`.

### Mejoras opcionales

- La fila y los historiales están en memoria: se pierden al reiniciar. Pueden guardarse en una tabla.
- Quien está en la caja puede formarse otra vez, porque solo se revisa la fila.
- Cada vez que alguien se forma se crea una cola más grande y se copian todos. Una capacidad que se duplique, o `ArrayDeque`, reduce ese trabajo.
- `double` no representa con exactitud todos los decimales. Para dinero se usa `BigDecimal`.
- La petición "findAll - ProductCart" de la colección apunta a `GET /carrito`, que no existe y responde 404.

Se probó una versión que suma los productos repetidos, valida la cantidad y la existencia de los datos, y borra el historial al comprar. Los resultados fueron los esperados.

### Configuración modificada

- Los datos de conexión se leen del archivo `.env`.
- `application.properties` se guardó en UTF-8. Con la codificación anterior, Maven no podía procesarlo por los acentos.

## Conceptos para repasar

- [Pilas](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#1-pilas) y [colas](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#3-colas)
- [Mapas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#5-mapas)

[Volver a la materia](../README.md)
