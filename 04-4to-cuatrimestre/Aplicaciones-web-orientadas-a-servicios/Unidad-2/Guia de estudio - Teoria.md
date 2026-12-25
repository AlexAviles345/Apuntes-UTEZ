# Unidad 2 — API con Spring Boot

Explica cómo construir una API en Java: desde la tabla de la base de datos hasta la respuesta en JSON, con inicio de sesión y permisos por rol.

## Tabla de Contenidos

1. [Spring Boot](#1-spring-boot)
2. [Estructura del proyecto](#2-estructura-del-proyecto)
3. [Configuración](#3-configuración)
4. [Entidades](#4-entidades)
5. [Relaciones](#5-relaciones)
6. [Repositorios](#6-repositorios)
7. [Servicios y transacciones](#7-servicios-y-transacciones)
8. [Controladores](#8-controladores)
9. [Respuestas y errores](#9-respuestas-y-errores)
10. [DTO](#10-dto)
11. [CORS](#11-cors)
12. [Autenticación con JWT](#12-autenticación-con-jwt)
13. [Contraseñas](#13-contraseñas)
14. [Permisos](#14-permisos)
15. [Probar una API](#15-probar-una-api)
16. [Preguntas de repaso](#16-preguntas-de-repaso)
17. [Para profundizar](#17-para-profundizar)

---

## 1. Spring Boot

**Spring** es un conjunto de herramientas para crear aplicaciones en Java. **Spring Boot** lo configura de forma automática: incluye un servidor web y prepara la conexión a la base de datos con unas cuantas líneas.

Su idea central es la **inyección de dependencias**. En lugar de crear los objetos con `new`, se le piden a Spring, que los crea una sola vez y los comparte:

```java
@RestController
public class CarController {
    @Autowired
    private CarService carService; // Spring entrega el objeto
}
```

Como cada objeto se comparte entre todas las peticiones, **no debe guardar datos de una petición en sus atributos**. Dos personas usándolo a la vez se mezclarían.

Un proyecto se crea en [start.spring.io](https://start.spring.io/) con estas dependencias:

| Dependencia | Para qué sirve |
|---|---|
| Spring Web | Crear controladores y responder peticiones |
| Spring Data JPA | Trabajar con la base de datos mediante objetos |
| MySQL Driver | Conectarse a MySQL |
| Spring Security | Proteger las rutas |

## 2. Estructura del proyecto

Cada capa tiene una tarea y solo habla con la siguiente:

```mermaid
flowchart LR
    C["Cliente"] --> K["Controlador<br>recibe y responde"]
    K --> S["Servicio<br>aplica las reglas"]
    S --> R["Repositorio<br>consulta los datos"]
    R --> B[("MySQL")]
```

Una forma de ordenar los archivos es por módulo:

```text
src/main/java/utez/edu/mx/tienda/
├── TiendaApplication.java
├── modules/
│   └── product/
│       ├── Product.java
│       ├── ProductController.java
│       ├── ProductRepository.java
│       └── ProductService.java
└── utils/
```

Las clases deben estar dentro del paquete de la clase principal. Spring solo busca ahí.

## 3. Configuración

Va en `src/main/resources/application.properties`:

```properties
spring.config.import=optional:file:.env[.properties]

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

Los valores entre `${}` se leen del archivo `.env` o de las variables del sistema. Así las contraseñas no quedan en el código ni en el historial de Git.

| `ddl-auto` | Qué hace al iniciar |
|---|---|
| `none` | Nada |
| `validate` | Comprueba que las tablas coincidan con las entidades |
| `update` | Crea lo que falta, sin borrar |
| `create` | Borra las tablas y las crea de nuevo |
| `create-drop` | Igual, y además las borra al terminar |

`update` es práctico al aprender. En producción se usa `validate` y los cambios se hacen con migraciones.

## 4. Entidades

Una entidad es una clase que representa una tabla. Cada objeto es un registro.

```java
@Entity
@Table(name = "car")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "plates", nullable = false, length = 10)
    private String plates;

    @Column(name = "created_at", nullable = false, updatable = false)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate createdAt;

    @PrePersist
    public void setDate() {
        this.createdAt = LocalDate.now();
    }

    // constructor vacío, get y set
}
```

| Parte | Significado |
|---|---|
| `GenerationType.IDENTITY` | La base de datos asigna el id, con `AUTO_INCREMENT` |
| `nullable = false` | La columna no acepta valores vacíos |
| `updatable = false` | El valor no cambia después de crear el registro |
| `@PrePersist` | El método se ejecuta justo antes de insertar |

JPA necesita un constructor sin parámetros.

**Fechas.** Para un día se usa `LocalDate`; para día y hora, `LocalDateTime`. `java.util.Date` guarda un instante, y al cambiar de zona horaria puede mostrar el día anterior. Guardarlas como texto impide ordenar y filtrar.

## 5. Relaciones

| Relación | Ejemplo | Cómo se guarda |
|---|---|---|
| `@ManyToOne` / `@OneToMany` | Muchos autos de una marca | Llave foránea en `car` |
| `@OneToOne` | Un empleado y su cuenta | Llave foránea con `UNIQUE` |
| `@ManyToMany` | Empleados y roles | Tabla intermedia |

```java
// En Car: tiene la llave foránea
@ManyToOne
@JoinColumn(name = "id_brand", nullable = false)
private Brand brand;

// En Brand: el otro lado de la misma relación
@OneToMany(mappedBy = "brand")
@JsonIgnore
private List<Car> cars;
```

`mappedBy` indica el nombre del atributo del otro lado. Sin él, JPA cree que son dos relaciones distintas y crea una tabla de más.

`@JsonIgnore` evita un **ciclo**: la marca muestra sus autos, cada auto su marca, y así sin fin.

```java
@ManyToMany
@JoinTable(
    name = "employee_has_roles",
    joinColumns = @JoinColumn(name = "id_employee"),
    inverseJoinColumns = @JoinColumn(name = "id_rol")
)
private List<Rol> roles;
```

### Cascada

`cascade` aplica a los objetos relacionados la operación que se hace sobre uno. Debe ir **del dueño hacia lo que le pertenece**:

| Caso | ¿Conviene? |
|---|---|
| Eliminar un empleado elimina su cuenta | Sí: `cascade = CascadeType.REMOVE` en el empleado |
| Eliminar una cuenta elimina al empleado | No: la cuenta no es dueña del empleado |

`CascadeType.ALL` incluye guardar, actualizar y eliminar. Conviene usarlo solo cuando el objeto relacionado no existe por sí mismo.

## 6. Repositorios

Un repositorio es una interfaz. Spring escribe su código a partir del nombre de cada método:

```java
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByColor(String color);
    boolean existsByPlates(String plates);
}
```

`JpaRepository` ya incluye `findAll`, `findById`, `save` y `deleteById`. `save` inserta si el objeto no tiene id y actualiza si lo tiene.

Para una consulta propia se usa `@Query`:

```java
@Query(value = "SELECT * FROM car WHERE id_brand = :idBrand", nativeQuery = true)
List<Car> findByBrand(@Param("idBrand") long idBrand);

@Modifying
@Query(value = "UPDATE product SET status = NOT status WHERE id = :id", nativeQuery = true)
int changeStatus(@Param("id") long id);
```

- `:id` recibe el parámetro ya escapado. Unir texto con `+` permitiría una inyección de SQL.
- `@Modifying` es obligatorio en `INSERT`, `UPDATE` y `DELETE`. El método devuelve `void` o la cantidad de filas, nunca una entidad.

## 7. Servicios y transacciones

El servicio contiene las reglas: qué se permite y qué debe ocurrir junto.

Una **transacción** agrupa varias operaciones. O se completan todas o no se guarda ninguna.

```java
@Service
public class PacketService {
    @Transactional
    public void ordenar(Packet packet) {
        for (Article a : packet.getArticles()) {
            if (articleRepository.decrementStockById(a.getId()) == 0) {
                throw new IllegalStateException("Sin existencias");
            }
        }
        packetRepository.save(packet);
    }
}
```

Si el segundo artículo está agotado, la excepción deshace el descuento del primero.

| Opción | Uso |
|---|---|
| `@Transactional(readOnly = true)` | Consultas; evita trabajo innecesario |
| `rollbackFor = Exception.class` | Deshacer también con excepciones comprobadas |

### El error del `try/catch`

```java
@Transactional
public ResponseEntity<?> save(Car car) {
    try {
        carRepository.save(car);
    } catch (Exception e) {
        return ResponseEntity.badRequest().build(); // no llega al cliente
    }
    return ResponseEntity.ok().build();
}
```

Cuando el repositorio falla, marca la transacción para deshacerse. El `catch` atrapa la excepción, pero no quita la marca. Al terminar el método, Spring lanza `UnexpectedRollbackException` y el cliente recibe un 500.

La solución es validar antes de guardar y dejar que los errores salgan del servicio, para atenderlos en otra clase.

### Actualizar sin perder datos

Guardar el objeto recibido reemplaza **todos** los campos. Los que no se enviaron quedan vacíos. Es más seguro modificar el registro que ya existe:

```java
Employee found = employeeRepository.findById(id);
found.setFullName(datos.getFullName());
employeeRepository.save(found);
```

## 8. Controladores

```java
@RestController
@RequestMapping("/api/car")
public class CarController {
    @Autowired
    private CarService carService;

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable long id) {
        return carService.findById(id);
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody Car car) {
        return carService.save(car);
    }
}
```

| Anotación | De dónde toma el dato | Ejemplo |
|---|---|---|
| `@PathVariable` | De la ruta | `/api/car/5` |
| `@RequestParam` | De los parámetros | `/api/car?color=rojo` |
| `@RequestBody` | Del cuerpo en JSON | `{"color": "rojo"}` |

La ruta nombra el recurso y el método indica la acción: `DELETE /api/car/5`, no `GET /api/car/eliminar/5`.

## 9. Respuestas y errores

`ResponseEntity` reúne el código HTTP y el cuerpo:

| Situación | Código |
|---|---|
| Consulta o actualización correcta | 200 |
| Registro creado | 201 |
| Datos no válidos | 400 |
| No ha iniciado sesión | 401 |
| No tiene permiso | 403 |
| No existe | 404 |
| Falla del servidor | 500 |

El código HTTP y el del cuerpo deben coincidir. Los clientes revisan primero el HTTP.

`@RestControllerAdvice` atiende los errores de toda la aplicación en un solo lugar:

```java
@RestControllerAdvice
public class ErroresController {
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> datosNoValidos(DataIntegrityViolationException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("message", "Revisa los datos enviados", "status", 400));
    }
}
```

Si se usa una clase para dar formato a las respuestas, el mapa se crea **dentro** del método:

```java
@Service
public class CustomResponseEntity {
    public ResponseEntity<?> getOk(String message, Object data) {
        Map<String, Object> body = new HashMap<>(); // uno por petición
        body.put("message", message);
        body.put("data", data);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
}
```

## 10. DTO

Un **DTO** (*Data Transfer Object*) es una clase con solo los datos que se envían o se reciben. Sirve para:

- no devolver datos privados, como la contraseña;
- no aceptar campos que el cliente no debe decidir, como su rol;
- cambiar la tabla sin cambiar la API.

```java
public record UserDTO(long id, String name, String email) {
    public static UserDTO de(User u) {
        return new UserDTO(u.getId(), u.getName(), u.getEmail());
    }
}
```

## 11. CORS

Una página en un origen distinto necesita permiso para leer la respuesta de la API. La [Unidad 1](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#10-cors) explica por qué.

```java
@CrossOrigin(origins = "http://localhost:5500")
@RestController
public class EmployeeController { }
```

`origins = "*"` permite cualquier página. Es aceptable en una práctica; en una aplicación real se escribe la dirección exacta. Con Spring Security también hay que activarlo con `http.cors(...)`.

## 12. Autenticación con JWT

Una API REST no recuerda a los usuarios. Por eso, al iniciar sesión entrega un **token** que el cliente envía en cada petición.

Un **JWT** (*JSON Web Token*) tiene tres partes separadas por puntos:

| Parte | Contenido |
|---|---|
| Encabezado | Algoritmo de la firma |
| Datos | Usuario, fecha de creación y vencimiento |
| Firma | Se calcula con las dos anteriores y una clave secreta |

Los datos **no están cifrados**: cualquiera puede leerlos. La firma solo garantiza que nadie los cambió. No se guardan contraseñas en un token.

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as AuthController
    participant F as Filtro
    participant K as Controlador
    C->>A: POST /auth con usuario y contraseña
    A-->>C: token
    C->>F: petición con Authorization: Bearer token
    alt token válido
        F->>K: petición con el usuario y su rol
        K-->>C: 200
    else ausente, alterado o vencido
        F-->>C: 401
    end
```

Pasos para agregarlo a un proyecto:

1. Agregar Spring Security y una biblioteca para JWT, como `jjwt`.
2. Guardar la clave secreta en una variable de entorno. Debe ser larga y aleatoria: `openssl rand -base64 32`.
3. Crear la consulta que busca al usuario por su nombre.
4. Implementar `UserDetailsService`, que convierte al usuario en uno que Spring entiende, con su rol.
5. Crear una clase que genere y valide tokens.
6. Crear un filtro que lea el encabezado `Authorization` y registre al usuario.
7. Configurar qué rutas son públicas.
8. Crear la ruta de inicio de sesión.

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filtros(HttpSecurity http, JWTRequestFilter filtro) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(a -> a
                .requestMatchers("/auth/**", "/error").permitAll()
                .anyRequest().authenticated())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(e -> e.authenticationEntryPoint(
                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
        http.addFilterBefore(filtro, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
```

| Línea | Por qué |
|---|---|
| `csrf.disable()` | La protección CSRF es para sesiones con cookies; aquí se usa un encabezado |
| `"/error"` público | Sin esto, cualquier error se ve como falta de permiso |
| `STATELESS` | El servidor no crea sesiones |
| `HttpStatusEntryPoint` | Responde 401 cuando falta el token |

## 13. Contraseñas

Una contraseña nunca se guarda como texto. Se guarda un resultado que no se puede revertir, calculado con **BCrypt**.

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
```

```java
// Al registrar
user.setPassword(passwordEncoder.encode(datos.getPassword()));

// Al iniciar sesión
boolean correcta = passwordEncoder.matches(escrita, user.getPassword());
```

BCrypt agrega un valor aleatorio, así que dos personas con la misma contraseña tienen resultados distintos. Por eso no se puede comparar dentro de la consulta SQL: se busca al usuario por su nombre y se usa `matches`.

Definir el `PasswordEncoder` no basta. Hay que llamarlo en los dos momentos.

## 14. Permisos

**Autenticar** es saber quién es. **Autorizar** es decidir qué puede hacer.

```java
@DeleteMapping("/{id}")
@Secured("ROLE_ADMIN")
public ResponseEntity<?> delete(@PathVariable long id) { ... }
```

- Una ruta sin `@Secured` queda abierta a cualquiera que haya iniciado sesión. Conviene revisar una por una, sobre todo las que eliminan.
- El rol no basta cuando los datos tienen dueño. Hay que comprobar que el registro sea de quien lo pide, con el usuario del token:

```java
String username = SecurityContextHolder.getContext().getAuthentication().getName();
```

- Ocultar un botón en la página no protege nada. La regla debe estar en el servidor.

## 15. Probar una API

Postman envía peticiones sin necesidad de una página. Por cada ruta conviene probar:

| Prueba | Resultado esperado |
|---|---|
| Datos correctos | 200 o 201 |
| Falta un dato obligatorio | 400 |
| Un id que no existe | 404 |
| Sin token | 401 |
| Con un rol que no corresponde | 403 |
| Consultar después de actualizar | Los datos no enviados siguen iguales |

Las colecciones pueden usar variables, como `{{base}}` y `{{token}}`, para no repetir la dirección ni el token en cada petición. Antes de compartir una colección hay que borrar los tokens guardados.

## 16. Preguntas de repaso

<details><summary>¿Por qué un servicio de Spring no debe guardar datos de una petición en un atributo?</summary>

Porque Spring crea un solo objeto y lo comparte entre todas las peticiones. Dos simultáneas escribirían en el mismo lugar.

</details>

<details><summary>¿Qué diferencia hay entre JPA y Hibernate?</summary>

JPA es la especificación: define anotaciones y reglas. Hibernate es la biblioteca que las cumple.

</details>

<details><summary>¿Cuándo es correcto usar CascadeType.REMOVE?</summary>

Cuando el objeto relacionado pertenece al otro y no tiene sentido sin él, como la cuenta de un empleado.

</details>

<details><summary>¿Por qué un catch dentro de un método con @Transactional puede terminar en un error 500?</summary>

Porque la excepción del repositorio marca la transacción para deshacerse. Atraparla no quita la marca, y Spring lanza otra excepción al terminar.

</details>

<details><summary>Alguien cambia su rol dentro del token. ¿Obtiene más permisos?</summary>

No. La firma deja de coincidir y el servidor rechaza el token. Para calcular otra firma necesitaría la clave secreta.

</details>

<details><summary>Un cliente autenticado pide /api/packet/user/8, pero su id es 5. ¿Basta con revisar su rol?</summary>

No. Su rol permite consultar paquetes, pero esos son de otra persona. También hay que comparar el dueño con el usuario del token.

</details>

## 17. Para profundizar

- [Documentación de Spring Boot](https://docs.spring.io/spring-boot/index.html).
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/index.html), sobre repositorios y consultas.
- [Spring Security](https://docs.spring.io/spring-security/reference/index.html).
- [Introducción a JWT](https://jwt.io/introduction).

Siguiente tema: [Unidad 3 — API con Node.js y Express](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
