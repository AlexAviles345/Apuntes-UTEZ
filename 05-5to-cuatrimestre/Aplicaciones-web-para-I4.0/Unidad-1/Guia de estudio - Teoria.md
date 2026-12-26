# Unidad 1 — APIs seguras con Spring Boot

Qué es la Industria 4.0, cómo viaja la información por la red y cómo crear una API que la proteja.

## Tabla de Contenidos

1. [La Industria 4.0](#1-la-industria-40)
2. [Cómo se comunican los equipos](#2-cómo-se-comunican-los-equipos)
3. [HTTP](#3-http)
4. [HTTPS y TLS](#4-https-y-tls)
5. [SSH y SFTP](#5-ssh-y-sftp)
6. [REST](#6-rest)
7. [Spring Boot y sus capas](#7-spring-boot-y-sus-capas)
8. [Relaciones con JPA](#8-relaciones-con-jpa)
9. [Validar datos y responder errores](#9-validar-datos-y-responder-errores)
10. [Documentar con Swagger](#10-documentar-con-swagger)
11. [Spring Security](#11-spring-security)
12. [Basic Auth](#12-basic-auth)
13. [JSON Web Tokens](#13-json-web-tokens)
14. [Errores frecuentes](#14-errores-frecuentes)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. La Industria 4.0

Es la unión de la producción con tecnologías digitales, para crear fábricas conectadas que se adaptan solas. El término se presentó en 2011, en la Feria de Hannover, como parte de un plan del gobierno alemán.

| Revolución | Época aproximada | Qué la impulsó |
|---|---|---|
| Primera | 1760 a 1840 | Vapor, agua y máquinas |
| Segunda | 1870 a 1914 | Electricidad y producción en serie |
| Tercera | Desde 1960 | Electrónica, computadoras y automatización |
| Cuarta | Desde 2011 | Equipos conectados, datos e inteligencia artificial |

### Principios

| Principio | Qué significa |
|---|---|
| Interconexión | Máquinas, dispositivos y personas comparten datos |
| Transparencia | Los datos forman una copia digital del proceso |
| Asistencia técnica | Los sistemas ayudan a decidir o hacen tareas peligrosas |
| Descentralización | Cada sistema puede decidir por su cuenta |

### Tecnologías

| Tecnología | Uso |
|---|---|
| Internet de las cosas (IoT) | Sensores que envían datos |
| Inteligencia artificial | Predecir fallas y mejorar procesos |
| *Big data* | Analizar grandes cantidades de datos |
| Robótica | Tareas repetitivas o de precisión |
| Realidad aumentada y virtual | Capacitación y simulación |
| Impresión 3D | Prototipos y piezas a la medida |
| Cómputo en la nube | Guardar y procesar sin servidores propios |
| Ciberseguridad | Proteger todo lo anterior |

Las aplicaciones web son el punto de encuentro: reciben los datos, los guardan y los muestran.

---

## 2. Cómo se comunican los equipos

La información se divide en **paquetes** que pasan por varios nodos hasta su destino. El modelo **OSI** separa el trabajo en siete capas. En internet se usa el modelo **TCP/IP**, que las agrupa en cuatro:

| Capa TCP/IP | Capas OSI | Protocolos | Qué hace |
|---|---|---|---|
| Aplicación | 5, 6 y 7 | HTTP, HTTPS, SSH, DNS, SMTP | Da un servicio al programa |
| Transporte | 4 | TCP, UDP | Lleva datos entre programas |
| Internet | 3 | IP, ICMP | Encuentra el camino entre redes |
| Acceso a la red | 1 y 2 | Ethernet, Wi-Fi | Mueve datos dentro de una red |

- **TCP** confirma que todo llegó y en orden. Lo usan las páginas web tradicionales.
- **UDP** es más rápido y no confirma. Se usa en llamadas y juegos.

El **DNS** traduce un nombre, como `ejemplo.com`, a una dirección IP.

---

## 3. HTTP

**HTTP** (*Hypertext Transfer Protocol*) define cómo se piden y entregan los recursos de la web. Siempre inicia el cliente:

```mermaid
sequenceDiagram
    participant C as Navegador
    participant D as DNS
    participant S as Servidor
    C->>D: ¿Dónde está ejemplo.com?
    D-->>C: Su dirección IP
    C->>S: Conexión TCP
    C->>S: GET /productos
    S-->>C: 200 OK y los datos
```

Una solicitud y su respuesta son texto:

```http
GET /productos HTTP/1.1
Host: ejemplo.com
Accept: application/json
```

```http
HTTP/1.1 200 OK
Content-Type: application/json

[{ "id": 1, "nombre": "Café" }]
```

Desde HTTP/1.1, la conexión se puede reutilizar para varias solicitudes.

### Métodos

| Método | Acción | ¿Repetirlo cambia el resultado? |
|---|---|---|
| `GET` | Consultar | No |
| `POST` | Crear | Sí, puede crear otro |
| `PUT` | Reemplazar | No |
| `PATCH` | Cambiar una parte | Depende |
| `DELETE` | Eliminar | No |

### Códigos de respuesta

| Código | Significado |
|---|---|
| 200 OK | Correcto |
| 201 Created | Se creó un recurso |
| 204 No Content | Correcto, sin contenido |
| 400 Bad Request | Los datos no son válidos |
| 401 Unauthorized | Falta identificarse |
| 403 Forbidden | Identificado, pero sin permiso |
| 404 Not Found | No existe |
| 409 Conflict | Choca con el estado actual, como un dato repetido |
| 500 Internal Server Error | Falló el servidor |

Los que empiezan con 4 indican un problema del cliente. Los que empiezan con 5, del servidor.

---

## 4. HTTPS y TLS

HTTP viaja como texto normal. Quien esté en medio de la red puede leerlo o cambiarlo. **HTTPS** es HTTP dentro de una conexión protegida con **TLS**.

| | HTTP | HTTPS |
|---|---|---|
| Puerto habitual | 80 | 443 |
| Cifrado | No | Sí |

TLS ofrece tres cosas:

1. **Confidencialidad:** los datos van cifrados.
2. **Integridad:** se detecta si alguien los modificó.
3. **Autenticación:** un certificado demuestra que el servidor es quien dice ser.

```mermaid
sequenceDiagram
    participant C as Navegador
    participant S as Servidor
    C->>S: Hola, estos cifrados conozco
    S-->>C: Usemos este. Aquí está mi certificado
    C->>C: Revisa el certificado
    C->>S: Acuerdan una clave
    Note over C,S: Todo lo demás va cifrado
```

**SSL** es la versión anterior a TLS y ya no es segura. El nombre se sigue usando por costumbre.

HTTPS protege el **camino**. No significa que el sitio sea honesto: una página falsa también puede tener certificado.

---

## 5. SSH y SFTP

**SSH** (*Secure Shell*) permite controlar otro equipo de forma segura. Reemplazó a Telnet, que enviaba todo como texto normal, incluidas las contraseñas. Usa el puerto 22.

1. El cliente se conecta y el servidor muestra su identidad.
2. Acuerdan cómo cifrar la conexión.
3. El cliente se identifica con contraseña o con un par de claves.
4. Ya se pueden ejecutar comandos o enviar archivos.

Con un **par de claves**, la pública se copia al servidor y la privada nunca sale de tu equipo. Es más seguro que una contraseña.

```bash
ssh-keygen -t ed25519
ssh usuario@servidor
```

**SFTP** transfiere archivos sobre SSH:

| | FTP | SFTP |
|---|---|---|
| Cifrado | No | Sí |
| Conexiones | Dos: comandos y datos | Una sola |
| Puerto habitual | 21 | 22 |

```bash
sftp usuario@servidor
put informe.pdf      # sube un archivo
get datos.csv        # descarga un archivo
ls                   # muestra los archivos
```

---

## 6. REST

**REST** (*Representational State Transfer*) es un estilo para diseñar APIs. Una API que lo sigue se llama **RESTful**.

| Principio | Qué significa |
|---|---|
| Cliente y servidor separados | Cada uno puede cambiar sin afectar al otro |
| Sin estado | Cada solicitud incluye todo lo necesario. El servidor no recuerda las anteriores |
| Interfaz uniforme | Las direcciones nombran recursos y los métodos indican la acción |
| Respuestas almacenables | Se indica si una respuesta se puede guardar para reutilizarla |

| Acción | Bien | Mal |
|---|---|---|
| Listar | `GET /estudiantes` | `GET /estudiantes/getAll` |
| Consultar uno | `GET /estudiantes/5` | `GET /getEstudiante?id=5` |
| Crear | `POST /estudiantes` | `POST /estudiantes/save` |
| Eliminar | `DELETE /estudiantes/5` | `GET /estudiantes/borrar/5` |

---

## 7. Spring Boot y sus capas

**Spring** es un conjunto de herramientas para crear aplicaciones en Java. **Spring Boot** lo configura por ti e incluye un servidor web.

```mermaid
flowchart LR
    A["Cliente"] --> B["Controller"]
    B --> C["Service"]
    C --> D["Repository"]
    D --> E[("Base de datos")]
```

| Capa | Anotación | Qué hace |
|---|---|---|
| Controlador | `@RestController` | Recibe la petición y responde |
| Servicio | `@Service` | Aplica las reglas |
| Repositorio | `JpaRepository` | Consulta la base |
| Entidad | `@Entity` | Representa una tabla |

```java
@Entity
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    // constructor vacío, getters y setters
}

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTitulo(String titulo);
}

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroService servicio;

    public LibroController(LibroService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Libro> todos() {
        return servicio.todos();
    }

    @GetMapping("/{id}")
    public Libro uno(@PathVariable Long id) {
        return servicio.uno(id);
    }
}
```

- **Inyección de dependencias:** Spring crea `LibroService` y lo entrega en el constructor.
- `findByTitulo` no necesita SQL. Spring crea la consulta a partir del nombre.

### De dónde sale cada dato

| Anotación | Ejemplo |
|---|---|
| `@PathVariable` | `/libros/5` |
| `@RequestParam` | `/libros?autor=Rulfo` |
| `@RequestBody` | El JSON del cuerpo |

### Configuración

Los datos de conexión van en `application.properties`, y los privados se leen de variables de entorno:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

`update` crea tablas y columnas que falten. No cambia tipos ni borra columnas, así que en producción se usan migraciones.

---

## 8. Relaciones con JPA

```java
@ManyToOne
@JoinColumn(name = "ciudad_id")
private Ciudad ciudad;
```

Significa que **muchos** registros de esta tabla pueden tener **una** misma ciudad. En la base se crea la llave foránea `ciudad_id`.

| Anotación | Ejemplo |
|---|---|
| `@ManyToOne` | Muchos estudiantes viven en una ciudad |
| `@OneToMany` | Una ciudad tiene muchos estudiantes |
| `@OneToOne` | Un usuario tiene un perfil |
| `@ManyToMany` | Un estudiante lleva varias materias, y cada materia tiene varios estudiantes |

Al guardar basta con el identificador: `{ "nombre": "Ana", "ciudad": { "id": 1 } }`. Antes conviene buscar esa ciudad para confirmar que existe.

---

## 9. Validar datos y responder errores

Con `spring-boot-starter-validation`, las reglas se escriben en la entidad y se activan con `@Valid`:

```java
@NotBlank
private String nombre;

@Min(0)
private Integer edad;

@PostMapping
public Estudiante guardar(@Valid @RequestBody Estudiante estudiante) { ... }
```

Si algo no cumple, Spring responde 400.

Cuando un registro no existe, el código correcto es 404:

```java
public Libro uno(Long id) {
    return repositorio.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el libro " + id));
}
```

Lanzar `RuntimeException` responde 500, que significa que falló el servidor.

---

## 10. Documentar con Swagger

La dependencia `springdoc-openapi-starter-webmvc-ui` lee los controladores y crea una página para ver y probar cada ruta. Por omisión está en `/swagger-ui.html`.

Si la API está protegida, hay que permitir `/v3/api-docs/**` y `/swagger-ui/**`, o las rutas que se hayan configurado.

---

## 11. Spring Security

Revisa cada petición antes de que llegue al controlador.

| Concepto | Pregunta que responde |
|---|---|
| **Autenticación** | ¿Quién eres? |
| **Autorización** | ¿Qué puedes hacer? |

```java
@Bean
SecurityFilterChain seguridad(HttpSecurity http) throws Exception {
    return http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/auth/login", "/error").permitAll()
                    .anyRequest().authenticated())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .build();
}
```

- `anyRequest().authenticated()` protege todo lo que no se permitió antes.
- `/error` debe permitirse. Si no, un 404 o un 500 llega al cliente como 401 o 403.
- **CSRF** es un ataque que aprovecha las *cookies* de sesión. `disable()` apaga la protección: es aceptable con tokens en una cabecera, pero no con *cookies*.

### Guardar contraseñas

| Técnica | ¿Se puede revertir? | Uso |
|---|---|---|
| Codificar (Base64) | Sí, cualquiera | Transportar datos |
| Cifrar (AES) | Sí, con la clave | Guardar datos que se vuelven a leer |
| *Hash* (BCrypt) | No | Contraseñas |

BCrypt agrega un valor aleatorio a cada contraseña. Dos personas con la misma tienen resultados distintos.

### Formas de autenticarse

| Forma | Cómo funciona | Cuándo usarla |
|---|---|---|
| Basic Auth | Envía usuario y contraseña siempre | Pruebas y APIs internas |
| JWT | Envía un token firmado | APIs que usan páginas y aplicaciones |
| OAuth 2.0 | Otra empresa confirma tu identidad | «Entrar con Google» |

---

## 12. Basic Auth

El cliente une usuario y contraseña con dos puntos, los codifica en Base64 y los envía en cada petición:

```http
Authorization: Basic YWRtaW46YWRtaW4=
```

| Ventajas | Desventajas |
|---|---|
| Fácil de implementar | Base64 no protege: requiere HTTPS |
| Todos los navegadores lo entienden | La contraseña viaja en cada petición |
| No necesita guardar sesión | No hay forma simple de cerrar sesión |

---

## 13. JSON Web Tokens

Un **JWT** es un texto firmado que identifica al usuario. Tiene tres partes separadas por puntos:

```text
eyJhbGciOi...  .  eyJzdWIiOi...  .  4pcPyMD09o...
   cabecera          contenido          firma
```

| Parte | Contiene |
|---|---|
| Cabecera | Tipo de token y algoritmo de firma |
| Contenido (*payload*) | Usuario, fecha de creación, caducidad y otros datos |
| Firma | Comprueba que nadie modificó lo anterior |

El contenido **no está cifrado**. Cualquiera puede leerlo, así que nunca lleva contraseñas. Lo que nadie puede hacer sin la clave es modificarlo sin que se note.

```mermaid
flowchart LR
    A["Iniciar sesión"] --> B["La API firma<br>un token"]
    B --> C["El cliente<br>lo guarda"]
    C --> D["Lo envía en<br>cada petición"]
    D --> E{"¿Firma válida<br>y vigente?"}
    E -->|Sí| F["Responde"]
    E -->|No| G["401"]
```

| Ventajas | Desventajas |
|---|---|
| El servidor no guarda sesiones | Si lo roban, sirve hasta que caduca |
| Funciona con varios servidores | Cancelarlo antes requiere una lista aparte |

Recomendaciones: duración corta, clave larga guardada fuera del código y siempre HTTPS.

---

## 14. Errores frecuentes

| Error | Qué ocurre | Solución |
|---|---|---|
| Contraseña en la dirección | Queda en historiales y registros | `POST` con los datos en el cuerpo |
| `RuntimeException` si no existe | Responde 500 | `ResponseStatusException` con 404 |
| No permitir `/error` | Todo parece un 403 | Agregarla a las rutas públicas |
| Guardar con el `id` que envía el cliente | Sobrescribe otro registro | `setId(null)` al crear |
| Código postal como número | `01000` se convierte en `1000` | Usar texto |
| Claves en el código | Cualquiera que lo lea puede usarlas | Variables de entorno |
| Creer que Base64 cifra | La contraseña queda expuesta | Usar HTTPS |
| Creer que `ddl-auto=update` cambia tipos | La columna sigue igual | `ALTER TABLE` o migraciones |

---

## 15. Preguntas de repaso

<details>
<summary>¿Qué protege HTTPS que HTTP no?</summary>

Cifra los datos, detecta cambios y confirma la identidad del servidor.

</details>

<details>
<summary>¿Qué diferencia hay entre 401 y 403?</summary>

401 significa que falta identificarse. 403, que ya se sabe quién eres, pero no tienes permiso.

</details>

<details>
<summary>¿Se puede leer el contenido de un JWT sin la clave?</summary>

Sí. La clave solo sirve para firmarlo y comprobarlo. Por eso no debe llevar datos privados.

</details>

<details>
<summary>¿Por qué se dice que REST no tiene estado?</summary>

Porque el servidor no recuerda peticiones anteriores. Cada una incluye todo lo que necesita, como el token.

</details>

<details>
<summary>¿Por qué usar BCrypt y no AES para contraseñas?</summary>

AES se puede revertir con la clave. BCrypt no, y además es lento a propósito para dificultar los intentos masivos.

</details>

<details>
<summary>¿Qué hace el servicio que no debería hacer el controlador?</summary>

Aplicar las reglas, como comprobar que un registro exista. El controlador solo recibe y responde.

</details>

---

## 16. Para profundizar

- [Spring Boot paso a paso](Guia%20de%20estudio%20-%20Spring%20Boot%20paso%20a%20paso.md): una API completa desde cero, con página web e inicio de sesión
- [Spring Boot en la práctica](Guia%20de%20estudio%20-%20Spring%20Boot%20en%20la%20practica.md): tareas programadas, registros, correos y errores comunes
- [HTTP en MDN](https://developer.mozilla.org/es/docs/Web/HTTP).
- [Crear una API REST con Spring](https://spring.io/guides/gs/rest-service).
- [Documentación de Spring Security](https://docs.spring.io/spring-security/reference/).
- [Métodos de consulta de Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).
- [Introducción a JWT](https://jwt.io/introduction).
- [Riesgos de seguridad en APIs, de OWASP](https://owasp.org/API-Security/).
- [Trabajos de la unidad](Trabajos/README.md).

[Volver a la materia](../README.md)
