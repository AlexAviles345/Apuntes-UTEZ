# Spring Boot paso a paso

Una API completa desde cero: se crea el proyecto, se conecta a MySQL, se valida, se usa desde una página web y se protege con inicio de sesión. El ejemplo es una biblioteca con categorías y libros.

Cada parte se apoya en la anterior. Los conceptos están en [APIs seguras con Spring Boot](Guia%20de%20estudio%20-%20Teoria.md).

## Tabla de Contenidos

1. [Qué se va a construir](#1-qué-se-va-a-construir)
2. [Crear el proyecto](#2-crear-el-proyecto)
3. [El primer controlador](#3-el-primer-controlador)
4. [Recibir datos](#4-recibir-datos)
5. [Un CRUD en memoria](#5-un-crud-en-memoria)
6. [Conectar MySQL](#6-conectar-mysql)
7. [Las entidades](#7-las-entidades)
8. [El repositorio y las consultas](#8-el-repositorio-y-las-consultas)
9. [Respuestas con el mismo formato](#9-respuestas-con-el-mismo-formato)
10. [Validar los datos](#10-validar-los-datos)
11. [El servicio](#11-el-servicio)
12. [El controlador](#12-el-controlador)
13. [Los cuatro tipos de relación](#13-los-cuatro-tipos-de-relación)
14. [Permitir el uso desde una página: CORS](#14-permitir-el-uso-desde-una-página-cors)
15. [Una página que usa la API](#15-una-página-que-usa-la-api)
16. [Inicio de sesión con JWT](#16-inicio-de-sesión-con-jwt)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Qué se va a construir

```mermaid
flowchart LR
    P[Página web] -->|JSON| C[Controlador]
    C --> S[Servicio]
    S --> R[Repositorio]
    R --> B[(MySQL)]
```

| Capa | Qué hace |
|---|---|
| **Controlador** | Recibe la petición y responde |
| **Servicio** | Aplica las reglas |
| **Repositorio** | Consulta y guarda en la base |
| **Entidad** | Representa una tabla |
| **DTO** | Define qué datos se aceptan en una petición |

**Carpetas del proyecto:**

```text
src/main/java/com/ejemplo/biblioteca/
├── BibliotecaApplication.java
├── categoria/     Categoria, CategoriaRepository, CategoriaService, CategoriaController
├── libro/         Libro, LibroRepository, LibroDto, LibroService, LibroController
├── comun/         Respuesta, ErroresController, CorsConfig
└── seguridad/     Usuario, Rol, TokenService, FiltroJwt, SeguridadConfig...
```

También se puede agrupar por capa: `model`, `repository`, `service`, `controller`. Lo importante es usar una sola forma en todo el proyecto.

**Qué se necesita:** Java 21, MySQL 8, un editor como IntelliJ IDEA o VS Code, y Postman o Thunder Client para probar.

---

## 2. Crear el proyecto

En [Spring Initializr](https://start.spring.io/) se elige:

| Opción | Valor |
|---|---|
| Project | Maven |
| Language | Java |
| Spring Boot | La versión estable más reciente, sin `SNAPSHOT` ni `M1` |
| Group | `com.ejemplo` |
| Artifact | `biblioteca` |
| Packaging | Jar |
| Java | 21 |
| Dependencies | **Spring Web** |

Se descarga un ZIP, se descomprime y se abre la carpeta en el editor. Esta guía se probó con Spring Boot 3.5.

| Archivo | Para qué sirve |
|---|---|
| `pom.xml` | Lista de dependencias |
| `BibliotecaApplication.java` | Inicia la aplicación |
| `application.properties` | Configuración |

```java
@SpringBootApplication
public class BibliotecaApplication {
    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }
}
```

Se inicia con el botón del editor o con `./mvnw spring-boot:run` (en Windows, `mvnw.cmd spring-boot:run`). La API queda en `http://localhost:8080`.

No hay que instalar un servidor: **Tomcat ya viene incluido**. Para usar otro puerto se agrega `server.port=8081` a la configuración.

> Las clases deben estar dentro del paquete de la clase principal o en uno de sus subpaquetes. Si no, Spring no las encuentra y la ruta responde 404.

---

## 3. El primer controlador

**`ejemplos/SaludoController.java`**

```java
@RestController
@RequestMapping("/api/saludos")
public class SaludoController {

    @GetMapping("/hola-mundo")
    public String hola() {
        return "Hola, mundo";
    }
}
```

| Anotación | Qué indica |
|---|---|
| `@RestController` | La clase recibe peticiones y devuelve datos |
| `@RequestMapping` | Inicio de todas las rutas de la clase |
| `@GetMapping` | El método responde a `GET` en esa ruta |

Al abrir `http://localhost:8080/api/saludos/hola-mundo` aparece `Hola, mundo`.

Las rutas se escriben en minúsculas y con guion entre palabras: `/hola-mundo`, no `/holaMundo`.

**El editor agrega los `import`.** En estos hay varias opciones y conviene revisar cuál se elige:

| Nombre | Paquete correcto |
|---|---|
| `@Entity`, `@Id`, `@Table` | `jakarta.persistence` |
| `@Transactional` | `org.springframework.transaction.annotation` |
| `@NotNull`, `@Size` | `jakarta.validation.constraints` |
| `@Query`, `@EntityGraph` | `org.springframework.data.jpa.repository` |
| `User` | `org.springframework.security.core.userdetails` |
| `List`, `Map` | `java.util` |

---

## 4. Recibir datos

Hay tres formas, según dónde viaja el dato:

| Anotación | Dónde viaja | Ejemplo |
|---|---|---|
| `@PathVariable` | En la ruta | `/libros/5` |
| `@RequestParam` | Después de `?` | `/libros/buscar?texto=mar` |
| `@RequestBody` | En el cuerpo, como JSON | `{"titulo": "El faro"}` |

**`ejemplos/DatosController.java`**

```java
@RestController
@RequestMapping("/api/datos")
public class DatosController {

    @GetMapping("/saludo/{nombre}")
    public String saludar(@PathVariable String nombre) {
        return "Hola, " + nombre;
    }

    @GetMapping("/suma/{a}/{b}")
    public long sumar(@PathVariable long a, @PathVariable long b) {
        return a + b;
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam(defaultValue = "todo") String texto) {
        return "Buscando: " + texto;
    }

    @PostMapping("/productos")
    public Producto recibir(@RequestBody Producto producto) {
        return producto;
    }

    public record Producto(String nombre, double precio) {}
}
```

| Petición | Respuesta |
|---|---|
| `GET /api/datos/saludo/Ana` | `Hola, Ana` |
| `GET /api/datos/suma/4/6` | `10` |
| `GET /api/datos/suma/4/x` | 400: `x` no es un número |
| `GET /api/datos/buscar` | `Buscando: todo` |

El nombre entre llaves debe ser igual al del parámetro.

**Enviar un JSON.** En Postman o Thunder Client se elige `POST`, después *Body*, *raw* y *JSON*:

```json
{
  "nombre": "Cuaderno",
  "precio": 35.5
}
```

Spring convierte el JSON en un objeto `Producto`. Los nombres deben coincidir: si se envía `"Nombre"`, el campo queda en `null`.

Un `record` es una clase corta para transportar datos. Java crea el constructor y los métodos para leerlos: `producto.nombre()`.

---

## 5. Un CRUD en memoria

Antes de usar una base de datos conviene practicar las cuatro operaciones con una colección.

| Operación | Verbo | Ruta | Código si sale bien |
|---|---|---|---|
| Consultar todos | `GET` | `/api/autores` | 200 |
| Consultar uno | `GET` | `/api/autores/1` | 200 |
| Crear | `POST` | `/api/autores` | 201 |
| Actualizar | `PUT` | `/api/autores/1` | 200 |
| Eliminar | `DELETE` | `/api/autores/1` | 204, sin contenido |

**`ejemplos/AutorController.java`**

```java
@RestController
@RequestMapping("/api/autores")
public class AutorController {

    public record Autor(Long id, String nombre, String pais) {}

    private final Map<Long, Autor> autores = new ConcurrentHashMap<>();
    private final AtomicLong siguiente = new AtomicLong(1);

    @GetMapping
    public Collection<Autor> listar() {
        return autores.values();
    }

    @GetMapping("/{id}")
    public Autor buscar(@PathVariable Long id) {
        Autor autor = autores.get(id);
        if (autor == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el autor " + id);
        }
        return autor;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Autor crear(@RequestBody Autor datos) {
        Autor autor = new Autor(siguiente.getAndIncrement(), datos.nombre(), datos.pais());
        autores.put(autor.id(), autor);
        return autor;
    }

    @PutMapping("/{id}")
    public Autor actualizar(@PathVariable Long id, @RequestBody Autor datos) {
        buscar(id);
        Autor autor = new Autor(id, datos.nombre(), datos.pais());
        autores.put(id, autor);
        return autor;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        buscar(id);
        autores.remove(id);
    }
}
```

- El `id` lo asigna el servidor. El que envíe el cliente se ignora.
- Si no existe, se responde 404. Devolver `null` con código 200 parece un éxito.
- Se usa `ConcurrentHashMap` porque muchas peticiones comparten el mismo controlador. Un `ArrayList` puede fallar si dos personas guardan a la vez.
- Los datos se pierden al reiniciar. Por eso se necesita una base.

---

## 6. Conectar MySQL

**1. Se agregan las dependencias** en `pom.xml`, dentro de `<dependencies>`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

No llevan `<version>`: Spring Boot elige las que funcionan juntas. Después se recargan las dependencias en el editor.

**2. Se crea la base:**

```sql
CREATE DATABASE biblioteca;
```

**3. Se configura `application.properties`:**

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USUARIO}
spring.datasource.password=${DB_CONTRASENA}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false
```

`${DB_URL}` se lee de una variable de entorno, que se define en el editor (*Run configuration*, *Environment variables*) o en la terminal. Así la contraseña no queda en el código.

- `show-sql=true` muestra en la consola cada consulta que se ejecuta.
- `open-in-view=false` libera la conexión al terminar el servicio, sin esperar a que se envíe la respuesta.

| Variable | Ejemplo |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/biblioteca` |
| `DB_USUARIO` | `biblioteca_app` |
| `DB_CONTRASENA` | La del usuario de MySQL |

**`ddl-auto` decide qué pasa con las tablas al iniciar:**

| Valor | Qué hace | Cuándo se usa |
|---|---|---|
| `none` | Nada | En producción |
| `validate` | Compara las tablas con las clases y falla si no coinciden | En producción |
| `update` | Crea lo que falta. No borra columnas | Al desarrollar |
| `create` | **Borra** las tablas y las crea al iniciar | Pruebas |
| `create-drop` | Igual, y también las borra al cerrar | Pruebas automáticas |

> `create` y `create-drop` eliminan todos los datos.

**Ver la base desde el editor.** En IntelliJ IDEA Ultimate: *Database*, *+*, *Data Source*, *MySQL*; se escriben los datos y se presiona *Test Connection*. También sirve MySQL Workbench. Este paso solo es para consultar: la aplicación usa `application.properties`.

Si no conecta, revisa los [errores comunes](Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md#6-errores-comunes-y-cómo-resolverlos).

---

## 7. Las entidades

Una entidad es una clase que representa una tabla. Cada atributo es una columna.

**`categoria/Categoria.java`**

```java
@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<Libro> libros = new ArrayList<>();

    protected Categoria() {}

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    // getters y setters
}
```

**`libro/Libro.java`**

```java
@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false)
    private int ejemplares;

    @Column(nullable = false)
    private boolean activo = true;

    @CreationTimestamp
    @Column(name = "creado_en", nullable = false, updatable = false)
    private Instant creadoEn;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    protected Libro() {}

    public Libro(String titulo, int ejemplares, Categoria categoria) {
        this.titulo = titulo;
        this.ejemplares = ejemplares;
        this.categoria = categoria;
    }

    // getters y setters
}
```

Los *getters* y *setters* los genera el editor (*Generate* o *Source Action*). Un atributo sin *getter* no aparece en el JSON; si ninguno tiene, la petición falla. JPA también necesita el constructor sin parámetros.

| Anotación | Qué indica |
|---|---|
| `@Entity` | La clase es una tabla |
| `@Table(name)` | Nombre de la tabla |
| `@Id` | Llave primaria |
| `@Column` | Nombre, largo, si es obligatoria o única |
| `@CreationTimestamp` | Guarda la fecha al crear |
| `updatable = false` | La columna no cambia al actualizar |

**La fecha también la puede poner MySQL.** En ese caso Java no la envía:

```java
@Column(name = "creado_en", insertable = false, updatable = false,
        columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
private Instant creadoEn;
```

**Cómo se genera el `id`:**

| Estrategia | Cómo funciona | Cuándo conviene |
|---|---|---|
| `IDENTITY` | La base lo aumenta (`AUTO_INCREMENT`) | MySQL |
| `SEQUENCE` | Usa una secuencia de la base | PostgreSQL y Oracle |
| `TABLE` | Guarda el último número en una tabla | Casi nunca: es lenta |
| `AUTO` | Hibernate elige | Proyectos que cambian de base |

En MySQL, `AUTO` crea una tabla adicional para los números. Con `IDENTITY` eso no pasa.

---

## 8. El repositorio y las consultas

Se crea una interfaz. Spring escribe la clase al iniciar.

**`categoria/CategoriaRepository.java`**

```java
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByActivoTrueOrderByNombre();

    boolean existsByNombreAndIdNot(String nombre, Long id);
}
```

`JpaRepository<Categoria, Long>` recibe la entidad y el tipo de su `id`. Ya incluye:

| Método | Qué hace |
|---|---|
| `findAll()` | Todos los registros |
| `findById(id)` | Uno, dentro de un `Optional` |
| `save(objeto)` | Crea, o actualiza si ya tiene `id` |
| `existsById(id)` | `true` o `false` |
| `count()` | Cuántos hay |
| `deleteById(id)` | Lo borra |

**Las demás consultas se pueden escribir de tres formas:**

**`libro/LibroRepository.java`**

```java
public interface LibroRepository extends JpaRepository<Libro, Long> {

    // 1. Con el nombre del método
    List<Libro> findByActivoTrueOrderByTitulo();

    List<Libro> findByCategoriaIdAndActivoTrue(Long categoriaId);

    boolean existsByTituloAndIdNot(String titulo, Long id);

    // 2. Con JPQL: usa los nombres de las clases
    @Query("SELECT l FROM Libro l WHERE l.titulo LIKE CONCAT('%', :texto, '%')")
    List<Libro> buscar(@Param("texto") String texto);

    @Query("SELECT l FROM Libro l WHERE l.ejemplares < ?1")
    List<Libro> conMenosDe(int cantidad);

    // 3. Con SQL: usa los nombres de las tablas
    @Query(value = "SELECT * FROM libros WHERE YEAR(creado_en) = :anio", nativeQuery = true)
    List<Libro> registradosEn(@Param("anio") int anio);
}
```

| Forma | Ventaja | Cuándo conviene |
|---|---|---|
| Nombre del método | No se escribe la consulta | Condiciones cortas |
| JPQL | Funciona en cualquier base y se revisa al iniciar | Uniones y filtros |
| SQL nativo | Permite funciones de MySQL | Reportes |

**Palabras para los nombres de métodos:**

| Palabra | Ejemplo | Equivale a |
|---|---|---|
| `And`, `Or` | `findByTituloAndActivo` | `titulo = ? AND activo = ?` |
| `Containing` | `findByTituloContaining` | `titulo LIKE '%?%'` |
| `StartingWith` | `findByTituloStartingWith` | `titulo LIKE '?%'` |
| `GreaterThan`, `LessThan` | `findByEjemplaresLessThan` | `ejemplares < ?` |
| `Between` | `findByEjemplaresBetween` | `BETWEEN ? AND ?` |
| `Not` | `existsByTituloAndIdNot` | `id <> ?` |
| `OrderBy...Desc` | `findByActivoTrueOrderByTituloDesc` | `ORDER BY titulo DESC` |

- `:texto` busca el parámetro por su nombre. `?1` usa su posición y empieza en 1.
- Los valores nunca se unen con `+`. Con parámetros, un texto malicioso no puede cambiar la consulta.

---

## 9. Respuestas con el mismo formato

Si todas las respuestas tienen la misma forma, la página las maneja con un solo código.

**`comun/Respuesta.java`**

```java
public record Respuesta(Tipo tipo, String mensaje, Object datos) {

    public enum Tipo { EXITO, ADVERTENCIA, ERROR }

    public static Respuesta exito(String mensaje, Object datos) {
        return new Respuesta(Tipo.EXITO, mensaje, datos);
    }

    public static Respuesta advertencia(String mensaje, Object datos) {
        return new Respuesta(Tipo.ADVERTENCIA, mensaje, datos);
    }

    public static Respuesta error(String mensaje) {
        return new Respuesta(Tipo.ERROR, mensaje, null);
    }
}
```

```json
{
  "tipo": "EXITO",
  "mensaje": "Libro registrado",
  "datos": { "id": 1, "titulo": "El faro", "ejemplares": 3, "activo": true }
}
```

**`ResponseEntity`** permite elegir el código, el cuerpo y los encabezados:

```java
return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);   // 201
return ResponseEntity.ok(respuesta);                                // 200
return ResponseEntity.badRequest().body(respuesta);                 // 400
return ResponseEntity.notFound().build();                           // 404 sin cuerpo
```

| Tipo | Código | Ejemplo |
|---|---|---|
| `EXITO` | 200 o 201 | Se guardó el libro |
| `ADVERTENCIA` | 400, 404 o 409 | Falta un dato, no existe, ya existe |
| `ERROR` | 500 | Falló la base de datos |

El mensaje no sustituye al código. Una respuesta 200 con `"tipo": "ERROR"` confunde a las herramientas y a `fetch`, que solo revisan el código.

---

## 10. Validar los datos

Un DTO define qué se acepta. Así nadie puede enviar campos que no debe cambiar, como `activo` o `creadoEn`.

**`libro/LibroDto.java`**

```java
public record LibroDto(
        @NotNull(groups = Actualizar.class, message = "Falta el id")
        Long id,

        @NotBlank(groups = {Crear.class, Actualizar.class}, message = "Escribe el título")
        @Size(max = 100, groups = {Crear.class, Actualizar.class}, message = "Usa 100 letras o menos")
        String titulo,

        @NotNull(groups = {Crear.class, Actualizar.class}, message = "Escribe cuántos hay")
        @PositiveOrZero(groups = {Crear.class, Actualizar.class}, message = "No puede ser negativo")
        Integer ejemplares,

        @NotNull(groups = {Crear.class, Actualizar.class}, message = "Elige una categoría")
        Long categoriaId) {

    public interface Crear {}
    public interface Actualizar {}
}
```

Los **grupos** cambian las reglas según la operación: el `id` solo es obligatorio al actualizar. Se explican en [validar según la operación](Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md#4-validar-según-la-operación).

`ejemplares` es `Integer` y no `int`. Un `int` que no se envía vale 0 y parecería correcto.

**Convertir los errores en respuestas claras:**

**`comun/ErroresController.java`**

```java
@RestControllerAdvice
public class ErroresController {
    private static final Logger log = LoggerFactory.getLogger(ErroresController.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Respuesta> datosNoValidos(MethodArgumentNotValidException e) {
        Map<String, String> errores = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(Respuesta.advertencia("Revisa los datos", errores));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Respuesta> conCodigo(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(Respuesta.advertencia(e.getReason(), null));
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Respuesta> baseDeDatos(DataAccessException e) {
        log.error("Falló la base de datos", e);
        return ResponseEntity.internalServerError().body(Respuesta.error("No se pudo completar la operación"));
    }
}
```

Ejemplo de respuesta con código 400:

```json
{
  "tipo": "ADVERTENCIA",
  "mensaje": "Revisa los datos",
  "datos": {
    "titulo": "Escribe el título",
    "ejemplares": "No puede ser negativo"
  }
}
```

El detalle técnico se guarda en el registro y no se envía al usuario: puede revelar tablas o consultas.

---

## 11. El servicio

Aquí van las reglas: que no se repitan títulos, que la categoría exista y que un libro se desactive en vez de borrarse.

**`libro/LibroService.java`**

```java
@Service
public class LibroService {
    private final LibroRepository libros;
    private final CategoriaRepository categorias;

    public LibroService(LibroRepository libros, CategoriaRepository categorias) {
        this.libros = libros;
        this.categorias = categorias;
    }

    @Transactional(readOnly = true)
    public List<Libro> listar() {
        return libros.findAll();
    }

    @Transactional(readOnly = true)
    public List<Libro> activos() {
        return libros.findByActivoTrueOrderByTitulo();
    }

    @Transactional(readOnly = true)
    public List<Libro> porCategoria(Long categoriaId) {
        return libros.findByCategoriaIdAndActivoTrue(categoriaId);
    }

    @Transactional(readOnly = true)
    public List<Libro> buscar(String texto) {
        return libros.buscar(texto);
    }

    @Transactional(readOnly = true)
    public Libro uno(Long id) {
        return libros.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el libro " + id));
    }

    @Transactional
    public Libro crear(LibroDto datos) {
        String titulo = tituloLibre(datos.titulo(), 0L);
        return libros.save(new Libro(titulo, datos.ejemplares(), categoria(datos.categoriaId())));
    }

    @Transactional
    public Libro actualizar(LibroDto datos) {
        Libro libro = uno(datos.id());
        libro.setTitulo(tituloLibre(datos.titulo(), datos.id()));
        libro.setEjemplares(datos.ejemplares());
        libro.setCategoria(categoria(datos.categoriaId()));
        return libro;
    }

    @Transactional
    public Libro cambiarEstado(Long id) {
        Libro libro = uno(id);
        libro.setActivo(!libro.isActivo());
        return libro;
    }

    private String tituloLibre(String titulo, Long id) {
        String limpio = titulo.trim();
        if (libros.existsByTituloAndIdNot(limpio, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un libro con ese título");
        }
        return limpio;
    }

    private Categoria categoria(Long id) {
        return categorias.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.BAD_REQUEST, "No existe la categoría " + id));
    }
}
```

**Anotaciones que usa Spring para crear y unir las clases:**

| Anotación | Qué indica |
|---|---|
| `@Service` | Clase con reglas |
| `@Repository` | Acceso a datos. En una interfaz `JpaRepository` no hace falta |
| `@Component` | Cualquier otra clase que Spring debe crear |
| `@Autowired` | Pide un objeto a Spring |

Con un solo constructor, `@Autowired` no se escribe. Se prefiere el constructor a poner `@Autowired` en cada atributo: los campos pueden ser `final` y la clase se prueba con facilidad.

**`@Transactional`: todo o nada.** Si algo falla a la mitad, los cambios se deshacen.

- `readOnly = true` se usa cuando solo se consulta.
- Al cambiar una entidad dentro de una transacción, JPA guarda el cambio al terminar. Por eso `actualizar` no llama a `save`.
- Se deshace con excepciones de tipo `RuntimeException`. Con una excepción que obliga a usar `try`, como `IOException`, se necesita `rollbackFor`.

**¿Por qué no borrar?** Un libro puede tener préstamos anteriores. Con `activo = false` deja de mostrarse y su historial se conserva. A esto se le llama **borrado lógico**.

---

## 12. El controlador

**`libro/LibroController.java`**

```java
@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private final LibroService servicio;

    public LibroController(LibroService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public Respuesta listar() {
        return Respuesta.exito("Todos los libros", servicio.listar());
    }

    @GetMapping("/activos")
    public Respuesta activos() {
        return Respuesta.exito("Libros activos", servicio.activos());
    }

    @GetMapping("/buscar")
    public Respuesta buscar(@RequestParam String texto) {
        return Respuesta.exito("Resultados", servicio.buscar(texto));
    }

    @GetMapping("/{id}")
    public Respuesta uno(@PathVariable Long id) {
        return Respuesta.exito("Libro encontrado", servicio.uno(id));
    }

    @PostMapping
    public ResponseEntity<Respuesta> crear(
            @Validated(LibroDto.Crear.class) @RequestBody LibroDto datos) {
        Respuesta respuesta = Respuesta.exito("Libro registrado", servicio.crear(datos));
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping
    public Respuesta actualizar(
            @Validated(LibroDto.Actualizar.class) @RequestBody LibroDto datos) {
        return Respuesta.exito("Libro actualizado", servicio.actualizar(datos));
    }

    @PatchMapping("/{id}/estado")
    public Respuesta cambiarEstado(@PathVariable Long id) {
        return Respuesta.exito("Estado actualizado", servicio.cambiarEstado(id));
    }
}
```

`PUT` reemplaza todos los datos. `PATCH` cambia solo una parte, por eso se usa para el estado.

<details>
<summary>Código de las categorías: servicio y controlador</summary>

Siguen el mismo patrón, con menos datos.

**`categoria/CategoriaService.java`**

```java
@Service
public class CategoriaService {
    private final CategoriaRepository categorias;

    public CategoriaService(CategoriaRepository categorias) {
        this.categorias = categorias;
    }

    @Transactional(readOnly = true)
    public List<Categoria> listar() {
        return categorias.findAll();
    }

    @Transactional(readOnly = true)
    public List<Categoria> activas() {
        return categorias.findByActivoTrueOrderByNombre();
    }

    @Transactional
    public Categoria crear(String nombre) {
        return categorias.save(new Categoria(nombreLibre(nombre, 0L)));
    }

    @Transactional
    public Categoria actualizar(Long id, String nombre) {
        Categoria categoria = una(id);
        categoria.setNombre(nombreLibre(nombre, id));
        return categoria;
    }

    @Transactional
    public Categoria cambiarEstado(Long id) {
        Categoria categoria = una(id);
        categoria.setActivo(!categoria.isActivo());
        return categoria;
    }

    private Categoria una(Long id) {
        return categorias.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la categoría " + id));
    }

    private String nombreLibre(String nombre, Long id) {
        String limpio = nombre.trim();
        if (categorias.existsByNombreAndIdNot(limpio, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe esa categoría");
        }
        return limpio;
    }
}
```

**`categoria/CategoriaController.java`**

```java
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService servicio;
    private final LibroService libros;

    public CategoriaController(CategoriaService servicio, LibroService libros) {
        this.servicio = servicio;
        this.libros = libros;
    }

    public record Datos(
            @NotBlank(message = "Escribe el nombre")
            @Size(max = 50, message = "Usa 50 letras o menos")
            String nombre) {}

    @GetMapping
    public Respuesta listar() {
        return Respuesta.exito("Todas las categorías", servicio.listar());
    }

    @GetMapping("/activas")
    public Respuesta activas() {
        return Respuesta.exito("Categorías activas", servicio.activas());
    }

    @GetMapping("/{id}/libros")
    public Respuesta libros(@PathVariable Long id) {
        return Respuesta.exito("Libros de la categoría", libros.porCategoria(id));
    }

    @PostMapping
    public ResponseEntity<Respuesta> crear(@Valid @RequestBody Datos datos) {
        Respuesta respuesta = Respuesta.exito("Categoría registrada", servicio.crear(datos.nombre()));
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping("/{id}")
    public Respuesta actualizar(@PathVariable Long id, @Valid @RequestBody Datos datos) {
        return Respuesta.exito("Categoría actualizada", servicio.actualizar(id, datos.nombre()));
    }

    @PatchMapping("/{id}/estado")
    public Respuesta cambiarEstado(@PathVariable Long id) {
        return Respuesta.exito("Estado actualizado", servicio.cambiarEstado(id));
    }
}
```

</details>

**Probar en orden:**

| Paso | Petición | Cuerpo | Código |
|---|---|---|---|
| 1 | `POST /api/categorias` | `{"nombre": "Novela"}` | 201 |
| 2 | `POST /api/libros` | `{"titulo": "El faro", "ejemplares": 3, "categoriaId": 1}` | 201 |
| 3 | `POST /api/libros` | El mismo | 409: ya existe |
| 4 | `POST /api/libros` | `{"titulo": " ", "ejemplares": -1}` | 400 con tres mensajes |
| 5 | `PUT /api/libros` | `{"id": 1, "titulo": "El faro", "ejemplares": 5, "categoriaId": 1}` | 200 |
| 6 | `PATCH /api/libros/1/estado` | Ninguno | 200: queda inactivo |
| 7 | `GET /api/libros/activos` | Ninguno | 200: lista vacía |
| 8 | `GET /api/libros/99` | Ninguno | 404 |

---

## 13. Los cuatro tipos de relación

| Relación | Ejemplo | Cómo queda en MySQL |
|---|---|---|
| `@OneToOne` | Un socio y su credencial | Llave foránea única |
| `@OneToMany` | Una categoría y sus libros | No crea columna en esta tabla |
| `@ManyToOne` | Muchos libros en una categoría | Llave foránea |
| `@ManyToMany` | Libros y etiquetas | Una tabla intermedia |

**Uno a uno**

**`ejemplos/Credencial.java`**

```java
@Entity
public class Credencial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "socio_id", unique = true)
    private Socio socio;

    // getters y setters
}
```

**`ejemplos/Socio.java`**

```java
@Entity
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "socio")
    @JsonIgnore
    private Credencial credencial;

    // getters y setters
}
```

**Uno a muchos y muchos a uno** son la misma relación vista desde cada lado. Es la de `Categoria` y `Libro` de la [sección 7](#7-las-entidades).

**Muchos a muchos**

**`ejemplos/Articulo.java`**

```java
@Entity
public class Articulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(name = "articulo_etiqueta",
            joinColumns = @JoinColumn(name = "articulo_id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id"))
    private Set<Etiqueta> etiquetas = new HashSet<>();

    // getters y setters
}
```

**`ejemplos/Etiqueta.java`**

```java
@Entity
public class Etiqueta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "etiquetas")
    @JsonIgnore
    private Set<Articulo> articulos = new HashSet<>();

    // getters y setters
}
```

**Quién guarda la relación.** El lado con `@JoinColumn` o `@JoinTable` es el dueño: lo que se asigna ahí se guarda. El lado con `mappedBy` solo consulta y su valor es **el nombre del atributo** del otro lado, no el de la columna.

**`@JsonIgnore` evita un ciclo.** Sin él, al convertir a JSON la categoría incluye sus libros, cada libro incluye su categoría, y así sin fin. La petición termina con un error. Se pone en el lado que no hace falta mostrar.

Para decidir si las partes se borran junto con el todo, lee [composición y agregación](Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md#3-composición-y-agregación).

---

## 14. Permitir el uso desde una página: CORS

El navegador bloquea las respuestas de otro **origen**. Un origen es la unión de protocolo, dominio y puerto: `http://localhost:5500` y `http://localhost:8080` son distintos. La API debe indicar qué orígenes acepta.

**Opción 1. En un controlador:**

```java
@CrossOrigin(origins = "http://localhost:5500")
@RestController
public class LibroController { ... }
```

**Opción 2. Para toda la API.** Es la recomendada: queda en un solo lugar.

**`comun/CorsConfig.java`**

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registro) {
        registro.addMapping("/api/**")
                .allowedOrigins("http://localhost:5500", "http://127.0.0.1:5500")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE")
                .allowedHeaders("Content-Type", "Authorization");
    }
}
```

- `*` permite cualquier página. Solo se justifica en una API pública sin sesión.
- CORS lo aplica el navegador. Postman no lo revisa, así que una petición puede funcionar ahí y fallar en la página.
- **CORS no protege la API.** Para eso está el inicio de sesión.

---

## 15. Una página que usa la API

Tres archivos en una carpeta aparte: `libros.html`, `libros.js` y `api.js`. Se abren con la extensión *Live Server* de VS Code, que usa el puerto 5500.

**`api.js`**: envía las peticiones y revisa la respuesta. Lo comparten todas las páginas.

```js
const API = "http://localhost:8080/api";

async function pedir(ruta, metodo = "GET", datos) {
  const respuesta = await fetch(API + ruta, {
    method: metodo,
    headers: { "Content-Type": "application/json" },
    body: datos ? JSON.stringify(datos) : undefined,
  });
  const cuerpo = await respuesta.json();
  if (!respuesta.ok) {
    const detalles = Object.values(cuerpo.datos ?? {});
    throw new Error([cuerpo.mensaje, ...detalles].join(". "));
  }
  return cuerpo.datos;
}
```

`fetch` no falla con un 400 o un 500. Por eso se revisa `respuesta.ok`.

<details>
<summary><code>libros.html</code>: menú lateral, tabla y formulario en una ventana</summary>

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Libros</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body>
  <div class="d-md-flex min-vh-100">
    <nav class="bg-dark p-3" aria-label="Principal">
      <p class="text-white fs-5">Biblioteca</p>
      <ul class="nav nav-pills flex-md-column">
        <li class="nav-item"><a class="nav-link text-white" href="categorias.html">Categorías</a></li>
        <li class="nav-item"><a class="nav-link active" aria-current="page" href="libros.html">Libros</a></li>
      </ul>
    </nav>

    <main class="container-fluid p-4">
      <div class="d-flex justify-content-between align-items-center mb-3">
        <h1 class="h3">Libros</h1>
        <button id="nuevo" class="btn btn-primary">Registrar</button>
      </div>
      <p id="aviso" class="alert alert-info" role="status" hidden></p>
      <div class="table-responsive">
        <table class="table align-middle">
          <thead>
            <tr><th>Título</th><th>Categoría</th><th>Ejemplares</th><th>Estado</th><th>Acciones</th></tr>
          </thead>
          <tbody id="tabla"></tbody>
        </table>
      </div>
    </main>
  </div>

  <div id="ventana" class="modal fade" tabindex="-1" aria-labelledby="titulo-ventana" aria-hidden="true">
    <div class="modal-dialog">
      <form id="formulario" class="modal-content">
        <div class="modal-header">
          <h2 id="titulo-ventana" class="modal-title fs-5">Libro</h2>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
        </div>
        <div class="modal-body">
          <p id="error" class="text-danger" role="alert"></p>
          <label class="form-label" for="titulo">Título</label>
          <input id="titulo" name="titulo" class="form-control mb-3" maxlength="100" required>
          <label class="form-label" for="ejemplares">Ejemplares</label>
          <input id="ejemplares" name="ejemplares" type="number" min="0" class="form-control mb-3" required>
          <label class="form-label" for="categoriaId">Categoría</label>
          <select id="categoriaId" name="categoriaId" class="form-select" required></select>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
          <button class="btn btn-primary">Guardar</button>
        </div>
      </form>
    </div>
  </div>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
  <script src="api.js"></script>
  <script src="libros.js"></script>
</body>
</html>
```

</details>

**`libros.js`**

```js
const tabla = document.querySelector("#tabla");
const aviso = document.querySelector("#aviso");
const error = document.querySelector("#error");
const formulario = document.querySelector("#formulario");
const ventana = new bootstrap.Modal("#ventana");
let idActual = null;

function avisar(texto) {
  aviso.textContent = texto;
  aviso.hidden = false;
}

function crearBoton(texto, alPresionar) {
  const boton = document.createElement("button");
  boton.className = "btn btn-sm btn-outline-secondary me-2";
  boton.textContent = texto;
  boton.addEventListener("click", alPresionar);
  return boton;
}

async function cargarLibros() {
  const libros = await pedir("/libros");
  tabla.replaceChildren();
  for (const libro of libros) {
    const fila = tabla.insertRow();
    fila.insertCell().textContent = libro.titulo;
    fila.insertCell().textContent = libro.categoria.nombre;
    fila.insertCell().textContent = libro.ejemplares;
    fila.insertCell().textContent = libro.activo ? "Activo" : "Inactivo";
    fila.insertCell().append(
      crearBoton("Editar", () => abrir(libro)),
      crearBoton(libro.activo ? "Desactivar" : "Activar", () => cambiarEstado(libro)),
    );
  }
}

async function cargarCategorias() {
  const categorias = await pedir("/categorias/activas");
  const opciones = categorias.map(({ id, nombre }) => new Option(nombre, id));
  formulario.categoriaId.replaceChildren(...opciones);
}

function abrir(libro) {
  idActual = libro?.id ?? null;
  error.textContent = "";
  formulario.reset();
  if (libro) {
    formulario.titulo.value = libro.titulo;
    formulario.ejemplares.value = libro.ejemplares;
    formulario.categoriaId.value = libro.categoria.id;
  }
  ventana.show();
}

async function cambiarEstado(libro) {
  try {
    await pedir(`/libros/${libro.id}/estado`, "PATCH");
    await cargarLibros();
  } catch (e) {
    avisar(e.message);
  }
}

formulario.addEventListener("submit", async (evento) => {
  evento.preventDefault();
  const datos = {
    id: idActual,
    titulo: formulario.titulo.value,
    ejemplares: Number(formulario.ejemplares.value),
    categoriaId: Number(formulario.categoriaId.value),
  };
  try {
    await pedir("/libros", idActual ? "PUT" : "POST", datos);
    ventana.hide();
    avisar("Libro guardado");
    await cargarLibros();
  } catch (e) {
    error.textContent = e.message;
  }
});

document.querySelector("#nuevo").addEventListener("click", () => abrir());

Promise.all([cargarCategorias(), cargarLibros()])
  .catch(() => avisar("No se pudo conectar con la API"));
```

| Parte | Por qué se hace así |
|---|---|
| `textContent` | Muestra el dato como texto. Con `innerHTML`, un título con código HTML se ejecutaría |
| `preventDefault()` | Evita que el formulario recargue la página |
| `idActual` | Con valor, se actualiza; sin valor, se crea |
| `Number(...)` | Un campo siempre entrega texto |

<details>
<summary>Página de categorías: qué cambia</summary>

`categorias.html` es una copia con estos cambios:

- El título, `h1` y la clase `active` del menú.
- La tabla solo tiene Nombre, Estado y Acciones.
- El formulario solo tiene un campo, `nombre`.

**`categorias.js`** conserva `avisar`, `crearBoton` y `cambiarEstado` (con la ruta `/categorias/`). Lo demás queda así:

```js
async function cargarCategorias() {
  const categorias = await pedir("/categorias");
  tabla.replaceChildren();
  for (const categoria of categorias) {
    const fila = tabla.insertRow();
    fila.insertCell().textContent = categoria.nombre;
    fila.insertCell().textContent = categoria.activo ? "Activa" : "Inactiva";
    fila.insertCell().append(
      crearBoton("Editar", () => abrir(categoria)),
      crearBoton(categoria.activo ? "Desactivar" : "Activar", () => cambiarEstado(categoria)),
    );
  }
}

formulario.addEventListener("submit", async (evento) => {
  evento.preventDefault();
  const datos = { nombre: formulario.nombre.value };
  try {
    if (idActual) {
      await pedir(`/categorias/${idActual}`, "PUT", datos);
    } else {
      await pedir("/categorias", "POST", datos);
    }
    ventana.hide();
    await cargarCategorias();
  } catch (e) {
    error.textContent = e.message;
  }
});
```

</details>

---

## 16. Inicio de sesión con JWT

La persona envía su correo y contraseña una vez. La API devuelve un **token** firmado que se envía en las siguientes peticiones.

```mermaid
sequenceDiagram
    actor U as Usuario
    participant F as Filtro
    participant A as API
    U->>A: POST /api/acceso con correo y contraseña
    A-->>U: Token y fecha de vencimiento
    U->>F: GET /api/libros con el token
    F->>F: Revisa la firma y la fecha
    F->>A: Continúa con el usuario y sus roles
    A-->>U: Lista de libros
```

### Paso 1. Dependencias y configuración

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.13.0</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.13.0</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.13.0</version>
    <scope>runtime</scope>
</dependency>
```

`jjwt` no pertenece a Spring, por eso lleva versión. Al agregar `security`, **todas las rutas quedan bloqueadas** hasta terminar el paso 6.

```properties
jwt.clave=${JWT_CLAVE}
jwt.minutos=60
admin.correo=${ADMIN_CORREO}
admin.contrasena=${ADMIN_CONTRASENA}
```

La clave se genera con `openssl rand -base64 32`. Quien la tenga puede crear tokens de cualquier usuario, así que nunca va en el código.

### Paso 2. Usuarios y roles

Un usuario puede tener varios roles y un rol pertenece a varios usuarios: es una relación de muchos a muchos.

**`seguridad/Rol.java`**

```java
@Entity
@Table(name = "roles")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String nombre;

    protected Rol() {}

    public Rol(String nombre) {
        this.nombre = nombre;
    }

    // getters y setters
}
```

**`seguridad/Usuario.java`**

```java
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String correo;

    @Column(nullable = false, length = 100)
    private String contrasena;

    @ManyToMany
    @JoinTable(name = "usuario_rol",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id"))
    private Set<Rol> roles = new HashSet<>();

    protected Usuario() {}

    public Usuario(String correo, String contrasena, Set<Rol> roles) {
        this.correo = correo;
        this.contrasena = contrasena;
        this.roles = roles;
    }

    // getters y setters
}
```

**`seguridad/RolRepository.java`**

```java
public interface RolRepository extends JpaRepository<Rol, Long> {}
```

**`seguridad/UsuarioRepository.java`**

```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @EntityGraph(attributePaths = "roles")
    Optional<Usuario> findByCorreo(String correo);
}
```

`@EntityGraph` trae los roles en la misma consulta. Sin él, leerlos después produce `LazyInitializationException`.

### Paso 3. Decirle a Spring cómo buscar un usuario

**`seguridad/UsuarioDetalles.java`**

```java
@Service
public class UsuarioDetalles implements UserDetailsService {
    private final UsuarioRepository usuarios;

    public UsuarioDetalles(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) {
        Usuario usuario = usuarios.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Datos incorrectos"));
        String[] roles = usuario.getRoles().stream().map(Rol::getNombre).toArray(String[]::new);
        return User.withUsername(usuario.getCorreo())
                .password(usuario.getContrasena())
                .roles(roles)
                .build();
    }
}
```

### Paso 4. Crear y leer tokens

**`seguridad/TokenService.java`**

```java
@Service
public class TokenService {
    private final SecretKey clave;
    private final Duration duracion;

    public TokenService(@Value("${jwt.clave}") String clave, @Value("${jwt.minutos}") long minutos) {
        this.clave = Keys.hmacShaKeyFor(Decoders.BASE64.decode(clave));
        this.duracion = Duration.ofMinutes(minutos);
    }

    public record Token(String token, Instant vence) {}

    public Token crear(String correo) {
        Instant vence = Instant.now().plus(duracion);
        String texto = Jwts.builder()
                .subject(correo)
                .expiration(Date.from(vence))
                .signWith(clave)
                .compact();
        return new Token(texto, vence);
    }

    public String leerCorreo(String token) {
        return Jwts.parser().verifyWith(clave).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}
```

`leerCorreo` lanza una excepción si el token fue modificado o ya venció. El contenido de un token se puede leer sin la clave, así que nunca se guarda ahí una contraseña.

### Paso 5. El filtro

Se ejecuta antes que los controladores y revisa el encabezado `Authorization: Bearer <token>`.

**`seguridad/FiltroJwt.java`**

```java
@Component
public class FiltroJwt extends OncePerRequestFilter {
    private final TokenService tokens;
    private final UsuarioDetalles usuarios;

    public FiltroJwt(TokenService tokens, UsuarioDetalles usuarios) {
        this.tokens = tokens;
        this.usuarios = usuarios;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest peticion, HttpServletResponse respuesta,
                                    FilterChain cadena) throws ServletException, IOException {
        String encabezado = peticion.getHeader("Authorization");
        if (encabezado != null && encabezado.startsWith("Bearer ")) {
            try {
                String correo = tokens.leerCorreo(encabezado.substring(7));
                UserDetails usuario = usuarios.loadUserByUsername(correo);
                SecurityContextHolder.getContext().setAuthentication(
                        UsernamePasswordAuthenticationToken.authenticated(
                                usuario, null, usuario.getAuthorities()));
            } catch (JwtException | IllegalArgumentException | UsernameNotFoundException e) {
                SecurityContextHolder.clearContext();
            }
        }
        cadena.doFilter(peticion, respuesta);
    }
}
```

Si el token no sirve, la petición continúa sin usuario y las reglas del siguiente paso la rechazan.

### Paso 6. Las reglas

**`seguridad/SeguridadConfig.java`**

```java
@Configuration
public class SeguridadConfig {

    @Bean
    SecurityFilterChain reglas(HttpSecurity http, FiltroJwt filtro) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(sesion -> sesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(rutas -> rutas
                        .requestMatchers("/api/acceso", "/error").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/**").hasAnyRole("ADMIN", "LECTOR")
                        .anyRequest().hasRole("ADMIN"))
                .exceptionHandling(errores -> errores
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .addFilterBefore(filtro, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager autenticador(AuthenticationConfiguration configuracion) throws Exception {
        return configuracion.getAuthenticationManager();
    }
}
```

| Línea | Qué hace |
|---|---|
| `csrf.disable()` | Se puede quitar porque el token no viaja en una cookie |
| `cors(...)` | Usa la configuración de la [sección 14](#14-permitir-el-uso-desde-una-página-cors) |
| `STATELESS` | El servidor no guarda sesiones |
| `permitAll()` | Ruta sin sesión |
| `hasRole("ADMIN")` | Solo ese rol |
| `HttpStatusEntryPoint` | Responde 401 cuando falta la sesión. Sin esta línea responde 403 |

Las reglas se revisan de arriba hacia abajo y se aplica la primera que coincide. `anyRequest()` va al final.

### Paso 7. La ruta para entrar

**`seguridad/AccesoController.java`**

```java
@RestController
@RequestMapping("/api/acceso")
public class AccesoController {
    private final AuthenticationManager autenticador;
    private final TokenService tokens;

    public AccesoController(AuthenticationManager autenticador, TokenService tokens) {
        this.autenticador = autenticador;
        this.tokens = tokens;
    }

    public record Datos(@NotBlank(message = "Escribe el correo") String correo,
                        @NotBlank(message = "Escribe la contraseña") String contrasena) {}

    @PostMapping
    public Respuesta entrar(@Valid @RequestBody Datos datos) {
        try {
            autenticador.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(
                    datos.correo(), datos.contrasena()));
        } catch (AuthenticationException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos");
        }
        return Respuesta.exito("Sesión iniciada", tokens.crear(datos.correo()));
    }
}
```

El mensaje es el mismo si falla el correo o la contraseña. Así no se revela quién tiene cuenta.

### Paso 8. El primer administrador

`CommandLineRunner` ejecuta un método al iniciar la aplicación.

**`seguridad/DatosIniciales.java`**

```java
@Component
public class DatosIniciales implements CommandLineRunner {
    private final UsuarioRepository usuarios;
    private final RolRepository roles;
    private final PasswordEncoder encoder;
    private final String correo;
    private final String contrasena;

    public DatosIniciales(UsuarioRepository usuarios, RolRepository roles, PasswordEncoder encoder,
                          @Value("${admin.correo}") String correo,
                          @Value("${admin.contrasena}") String contrasena) {
        this.usuarios = usuarios;
        this.roles = roles;
        this.encoder = encoder;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (usuarios.count() > 0) {
            return;
        }
        Rol admin = roles.save(new Rol("ADMIN"));
        roles.save(new Rol("LECTOR"));
        usuarios.save(new Usuario(correo, encoder.encode(contrasena), Set.of(admin)));
    }
}
```

`encoder.encode` guarda un *hash*: un texto del que no se puede recuperar la contraseña.

### Paso 9. Probar

1. `POST /api/acceso` con `{"correo": "...", "contrasena": "..."}` y copiar el token de la respuesta.
2. En la siguiente petición, abrir *Authorization*, elegir *Bearer Token* y pegarlo.

| Petición | Código |
|---|---|
| Entrar con una contraseña incorrecta | 401 |
| `GET /api/libros` sin token | 401 |
| `GET /api/libros` con un token modificado o vencido | 401 |
| `GET /api/libros` con token de `LECTOR` | 200 |
| `POST /api/libros` con token de `LECTOR` | 403: tiene sesión, pero no permiso |
| `POST /api/libros` con token de `ADMIN` | 201 |

### Paso 10. Enviar el token desde la página

En `api.js` cambian los encabezados y se agrega el caso del 401:

```js
const API = "http://localhost:8080/api";

async function pedir(ruta, metodo = "GET", datos) {
  const encabezados = { "Content-Type": "application/json" };
  const token = sessionStorage.getItem("token");
  if (token) encabezados.Authorization = `Bearer ${token}`;

  const respuesta = await fetch(API + ruta, {
    method: metodo,
    headers: encabezados,
    body: datos ? JSON.stringify(datos) : undefined,
  });
  if (respuesta.status === 401 && ruta !== "/acceso") {
    sessionStorage.removeItem("token");
    location.href = "entrar.html";
  }
  const cuerpo = await respuesta.json().catch(() => ({ mensaje: `Error ${respuesta.status}` }));
  if (!respuesta.ok) {
    const detalles = Object.values(cuerpo.datos ?? {});
    throw new Error([cuerpo.mensaje, ...detalles].join(". "));
  }
  return cuerpo.datos;
}
```

**`entrar.html`** tiene el formulario y guarda el token:

```html
<form id="acceso">
  <label for="correo">Correo</label>
  <input id="correo" type="email" autocomplete="username" required>
  <label for="contrasena">Contraseña</label>
  <input id="contrasena" type="password" autocomplete="current-password" required>
  <button>Entrar</button>
  <p id="error" role="alert"></p>
</form>
<script src="api.js"></script>
<script>
  document.querySelector("#acceso").addEventListener("submit", async (evento) => {
    evento.preventDefault();
    try {
      const { token } = await pedir("/acceso", "POST", {
        correo: document.querySelector("#correo").value,
        contrasena: document.querySelector("#contrasena").value,
      });
      sessionStorage.setItem("token", token);
      location.href = "libros.html";
    } catch (e) {
      document.querySelector("#error").textContent = e.message;
    }
  });
</script>
```

`sessionStorage` se borra al cerrar la pestaña. Cualquier código de la página puede leerlo, por eso es importante no usar `innerHTML` con datos de otras personas.

**Lo que sigue:** tareas programadas, registros y recuperación de contraseña están en [Spring Boot en la práctica](Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md).

---

## 17. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre @PathVariable y @RequestParam?</summary>

`@PathVariable` lee una parte de la ruta (`/libros/5`). `@RequestParam` lee un valor después de `?` (`/libros/buscar?texto=mar`).

</details>

<details>
<summary>¿Qué estrategia de id conviene con MySQL?</summary>

`IDENTITY`, porque usa el `AUTO_INCREMENT` de la tabla.

</details>

<details>
<summary>¿Por qué no se usa ddl-auto=create en producción?</summary>

Porque borra las tablas y sus datos cada vez que inicia la aplicación.

</details>

<details>
<summary>Escribe el método que busca libros inactivos ordenados por título, sin usar @Query.</summary>

`List<Libro> findByActivoFalseOrderByTitulo();`

</details>

<details>
<summary>En actualizar() no aparece save(). ¿Por qué se guarda el cambio?</summary>

Porque el método es `@Transactional`. JPA detecta que la entidad cambió y la guarda al terminar.

</details>

<details>
<summary>¿Qué valor lleva mappedBy?</summary>

El nombre del atributo en la otra clase. En `Categoria` es `"categoria"`, porque así se llama en `Libro`.

</details>

<details>
<summary>La petición funciona en Postman, pero no en la página. ¿Qué revisarías primero?</summary>

La configuración de CORS: el origen de la página debe estar permitido, con el mismo puerto.

</details>

<details>
<summary>¿Qué diferencia hay entre 401 y 403?</summary>

401: falta iniciar sesión o el token no sirve. 403: hay sesión, pero el rol no tiene permiso.

</details>

<details>
<summary>¿Se puede guardar una contraseña dentro de un JWT?</summary>

No. La firma evita que lo modifiquen, pero cualquiera puede leer su contenido.

</details>

---

## 18. Para profundizar

- [Crear una API REST, guía de Spring](https://spring.io/guides/gs/rest-service)
- [Consultas con Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html)
- [Entidades y relaciones con JPA](https://jakarta.ee/learn/docs/jakartaee-tutorial/current/persist/persistence-intro/persistence-intro.html)
- [CORS en MDN](https://developer.mozilla.org/es/docs/Web/HTTP/Guides/CORS)
- [Arquitectura de Spring Security](https://docs.spring.io/spring-security/reference/servlet/architecture.html)

[Volver a la materia](../README.md)
