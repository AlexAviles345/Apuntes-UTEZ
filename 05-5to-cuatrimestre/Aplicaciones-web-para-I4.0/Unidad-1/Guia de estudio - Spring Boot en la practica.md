# Spring Boot en la práctica

Lo que se agrega a una API cuando ya funciona: tareas automáticas, registros, reglas por operación, correos y errores que se entienden. Los ejemplos usan una biblioteca.

Es la continuación de [Spring Boot paso a paso](Guia%20de%20estudio%20-%20Spring%20Boot%20paso%20a%20paso.md), donde se crea la API desde cero.

## Tabla de Contenidos

1. [Tareas programadas](#1-tareas-programadas)
2. [Registros en lugar de println](#2-registros-en-lugar-de-println)
3. [Composición y agregación](#3-composición-y-agregación)
4. [Validar según la operación](#4-validar-según-la-operación)
5. [Recuperar una contraseña por correo](#5-recuperar-una-contraseña-por-correo)
6. [Errores comunes y cómo resolverlos](#6-errores-comunes-y-cómo-resolverlos)
7. [Preguntas de repaso](#7-preguntas-de-repaso)
8. [Para profundizar](#8-para-profundizar)

---

## 1. Tareas programadas

Una tarea programada se ejecuta sola, sin que alguien haga una petición. Sirve para enviar avisos, borrar datos viejos o crear un respaldo.

**1. Se activan en la clase principal:**

```java
@SpringBootApplication
@EnableScheduling
public class BibliotecaApplication { ... }
```

**2. Se escribe el método en una clase con `@Component`.** Sin esa anotación, Spring no conoce la clase y la tarea nunca se ejecuta.

```java
@Component
public class TareasProgramadas {
    private static final Logger log = LoggerFactory.getLogger(TareasProgramadas.class);

    @Scheduled(cron = "0 0 8 * * *", zone = "America/Mexico_City")
    public void avisarAtrasos() {
        log.info("Buscando préstamos atrasados");
    }
}
```

**La expresión cron** tiene seis partes, en este orden:

```text
0        0        8      *            *      *
segundo  minuto   hora   día del mes  mes    día de la semana
```

| Expresión | Cuándo se ejecuta |
|---|---|
| `0 * * * * *` | Cada minuto |
| `0 */15 * * * *` | Cada 15 minutos |
| `0 0 8 * * *` | Todos los días a las 8:00 |
| `0 30 23 * * *` | Todos los días a las 23:30 |
| `0 0 8 * * MON-FRI` | De lunes a viernes a las 8:00 |
| `0 0 10 1 * *` | El día 1 de cada mes a las 10:00 |
| `0 0 8 L * *` | El último día de cada mes a las 8:00 |

- `*` significa «cualquiera». En los días también se puede escribir `?`, con el mismo efecto.
- El cron de Linux usa cinco partes, sin segundos. Si se copia una expresión de ahí, Spring no inicia.
- Sin `zone` se usa la hora del servidor. En la nube suele ser UTC, seis horas más que en el centro de México.
- Si la aplicación corre en dos servidores, la tarea se ejecuta dos veces.

---

## 2. Registros en lugar de println

Un registro (*log*) guarda qué hizo la aplicación. `System.out.println` solo muestra texto; un registro agrega fecha, nivel y clase, y se puede guardar en un archivo.

```java
private static final Logger log = LoggerFactory.getLogger(LibroService.class);

log.info("Libro {} registrado", libro.getId());
log.error("No se pudo guardar el libro", excepcion);
```

Resultado:

```text
2025-03-05T08:00:00.011-06:00  INFO 17940 --- [scheduling-1] c.e.biblioteca.LibroService : Libro 25 registrado
```

`{}` se sustituye por el valor. La excepción va al final, sin `{}`, y así se guarda completa.

| Nivel | Para qué |
|---|---|
| `ERROR` | Algo falló y hay que atenderlo |
| `WARN` | Funciona, pero puede fallar pronto |
| `INFO` | Pasos importantes: inició, se registró un préstamo |
| `DEBUG` | Detalles para encontrar un error |
| `TRACE` | Cada paso, con el máximo detalle |

Se configura en `application.properties`. Al elegir un nivel se guardan ese y los más graves:

```properties
logging.level.root=info
logging.level.com.ejemplo=debug
logging.file.name=logs/api.log
```

> **Nunca registres contraseñas, tokens ni datos personales.** El archivo lo puede leer cualquiera con acceso al servidor. Agrega `logs/` al `.gitignore`.

---

## 3. Composición y agregación

Las dos unen un objeto con sus partes. La diferencia es qué pasa con las partes cuando se borra el objeto.

| | Composición | Agregación |
|---|---|---|
| **La parte** | No tiene sentido sola | Existe por su cuenta |
| **Ejemplo** | Un pedido y sus renglones | Un estante y sus libros |
| **Al borrar el todo** | Se borran las partes | Las partes se quedan |
| **En SQL** | `ON DELETE CASCADE` | `ON DELETE SET NULL` |

```sql
-- Composición: el renglón se borra con su pedido
CREATE TABLE renglon (
    id INT PRIMARY KEY,
    pedido_id INT NOT NULL,
    FOREIGN KEY (pedido_id) REFERENCES pedido(id) ON DELETE CASCADE
);

-- Agregación: el libro se queda sin estante
CREATE TABLE libro (
    id INT PRIMARY KEY,
    estante_id INT,
    FOREIGN KEY (estante_id) REFERENCES estante(id) ON DELETE SET NULL
);
```

Sin `ON DELETE`, MySQL no permite borrar el estante mientras tenga libros. Es la opción más segura cuando hay duda.

**Con JPA**, la composición se escribe así:

```java
@Entity
public class Pedido {
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Renglon> renglones = new ArrayList<>();

    public void agregar(Renglon renglon) {
        renglon.setPedido(this);
        renglones.add(renglon);
    }
}
```

- `cascade = ALL`: al guardar o borrar el pedido, también se guardan o borran sus renglones.
- `orphanRemoval = true`: al quitar un renglón de la lista, se borra de la base.
- En una agregación no se usa ninguno de los dos. Con `cascade = ALL`, borrar un estante borraría sus libros.

Las anotaciones de cada relación están en [relaciones con JPA](Guia%20de%20estudio%20-%20Teoria.md#8-relaciones-con-jpa).

---

## 4. Validar según la operación

Al crear un libro no se envía `id`. Al actualizarlo, sí. Los **grupos** permiten usar una sola clase con reglas distintas:

```java
public record LibroDto(
        @NotNull(groups = Actualizar.class)
        Long id,

        @NotBlank(groups = {Crear.class, Actualizar.class})
        @Size(max = 100, groups = {Crear.class, Actualizar.class})
        String titulo) {

    public interface Crear {}
    public interface Actualizar {}
}
```

En el controlador se indica el grupo con `@Validated`. `@Valid` no acepta grupos.

```java
@PostMapping
public Libro crear(@Validated(LibroDto.Crear.class) @RequestBody LibroDto libro) { ... }

@PutMapping
public Libro actualizar(@Validated(LibroDto.Actualizar.class) @RequestBody LibroDto libro) { ... }
```

| Petición | Datos | Respuesta |
|---|---|---|
| `POST` | Título | 200 |
| `POST` | Título con solo espacios | 400 |
| `PUT` | Título, sin `id` | 400 |
| `PUT` | `id` y título | 200 |

> **Una regla sin `groups` se ignora** cuando se valida un grupo. No aparece ningún error: el dato incorrecto simplemente pasa.

**Reglas más usadas:**

| Anotación | Comprueba | Se usa en |
|---|---|---|
| `@NotNull` | Que exista | Cualquier tipo |
| `@NotBlank` | Que tenga algún carácter visible | Solo texto |
| `@Size(min, max)` | El largo | Texto y listas |
| `@Min`, `@Max` | El valor | Números |
| `@PositiveOrZero` | Que no sea negativo | Números |
| `@Email` | El formato de un correo | Texto |
| `@Pattern` | Una expresión regular | Texto |

La dependencia `spring-boot-starter-validation` se agrega **sin** `<version>`. Spring Boot elige la que corresponde; una versión fija puede no ser compatible.

Lo básico está en [validar datos](Guia%20de%20estudio%20-%20Teoria.md#9-validar-datos-y-responder-errores).

---

## 5. Recuperar una contraseña por correo

```mermaid
sequenceDiagram
    actor U as Usuario
    participant A as API
    participant B as Base de datos
    participant C as Correo
    U->>A: Escribe su correo
    A->>B: Guarda el hash de un código y su vencimiento
    A->>C: Envía el código
    A-->>U: «Si la cuenta existe, recibirás un código»
    U->>A: Código y contraseña nueva
    A->>B: Compara, revisa la fecha y los intentos
    A-->>U: Contraseña cambiada
```

### Enviar correos

Se agrega `spring-boot-starter-mail` y se configura el servidor. Los datos se leen de variables de entorno:

```properties
spring.mail.host=${CORREO_SERVIDOR}
spring.mail.port=587
spring.mail.username=${CORREO_USUARIO}
spring.mail.password=${CORREO_CONTRASENA}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

Gmail pide una **contraseña de aplicación**, distinta de la de la cuenta. Se crea desde la configuración de seguridad y se puede cancelar.

```java
@Service
public class CorreoService {
    private static final Logger log = LoggerFactory.getLogger(CorreoService.class);
    private final JavaMailSender servidor;
    private final String remitente;

    public CorreoService(JavaMailSender servidor,
                         @Value("${spring.mail.username}") String remitente) {
        this.servidor = servidor;
        this.remitente = remitente;
    }

    @Async
    public void enviar(String para, String asunto, String texto) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom(remitente);
        mensaje.setTo(para);
        mensaje.setSubject(asunto);
        mensaje.setText(texto);
        try {
            servidor.send(mensaje);
        } catch (MailException e) {
            log.error("No se pudo enviar un correo", e);
        }
    }
}
```

`@Async` envía el correo en segundo plano, para que la respuesta no espere. Necesita `@EnableAsync` en la clase principal.

### Crear y revisar el código

```java
private static final SecureRandom AZAR = new SecureRandom();

@Transactional
public void solicitar(String correo) {
    cuentas.findByCorreo(correo).ifPresent(cuenta -> {
        String codigo = String.format("%06d", AZAR.nextInt(1_000_000));
        cuenta.setCodigoHash(encoder.encode(codigo));
        cuenta.setCodigoVence(Instant.now().plus(Duration.ofMinutes(10)));
        cuenta.setIntentos(0);
        correos.enviar(correo, "Tu código", "Código: " + codigo + ". Vence en 10 minutos.");
    });
}

@Transactional
public boolean cambiar(String correo, String codigo, String nueva) {
    Cuenta cuenta = cuentas.findByCorreo(correo).orElse(null);
    if (cuenta == null || cuenta.getCodigoHash() == null
            || cuenta.getIntentos() >= 5
            || Instant.now().isAfter(cuenta.getCodigoVence())) {
        return false;
    }
    if (!encoder.matches(codigo, cuenta.getCodigoHash())) {
        cuenta.setIntentos(cuenta.getIntentos() + 1);
        return false;
    }
    cuenta.setContrasena(encoder.encode(nueva));
    cuenta.setCodigoHash(null);
    return true;
}
```

El método devuelve `false` en vez de lanzar una excepción. Una excepción desharía la transacción y el intento fallido no se contaría.

### Qué revisar

| Error común | Riesgo | Solución |
|---|---|---|
| Usar `Random` | El código se puede predecir | `SecureRandom` |
| Responder «Usuario no encontrado» | Revela quién tiene cuenta | La misma respuesta siempre |
| Código sin vencimiento | Sirve meses después | 10 minutos |
| Intentos sin límite | Se prueban todos los códigos | Cancelarlo después de 5 |
| No borrar el código | Se puede usar otra vez | Borrarlo al cambiar la contraseña |
| Guardar el código como texto | Quien lea la base puede usarlo | Guardar su *hash* |
| `ssl.checkserveridentity=false` | Alguien puede hacerse pasar por el servidor de correo | No desactivarlo |

---

## 6. Errores comunes y cómo resolverlos

Spring muestra varios errores encadenados. La causa real suele estar en el último `Caused by`.

**Al conectar la base de datos**

| Mensaje | Causa | Solución |
|---|---|---|
| `Communications link failure` o `Connection refused` | MySQL está apagado o el puerto es otro | Iniciar el servicio y revisar la dirección |
| `Access denied for user ... (using password: YES)` | Usuario o contraseña incorrectos | Revisar las variables de entorno |
| `Failed to configure a DataSource: 'url' attribute is not specified` | Falta la configuración | Agregar `spring.datasource.url` |
| `You have an error in your SQL syntax` al crear una tabla | Una columna usa una palabra reservada, como `order` | Cambiar el nombre: `@Column(name = "orden")` |

**Al iniciar la aplicación**

| Mensaje | Causa | Solución |
|---|---|---|
| `Error creating bean with name '...Repository'` | Una consulta usa un campo que no existe | Revisar los nombres en `@Query` y en los métodos |
| `Ambiguous mapping` | Dos métodos tienen la misma ruta y el mismo verbo | Cambiar una de las rutas |
| `Requested bean is currently in creation` | Dos clases se necesitan entre sí, o una se pide a sí misma | Mover lo compartido a una tercera clase |
| `HV000030: No validator could be found` | `@NotBlank` en un número. Aparece al validar, no al iniciar | Usar `@NotNull` |
| La anotación `@NotBlank` no se reconoce | Falta la dependencia | Agregar `spring-boot-starter-validation` |

**Al probar una petición**

| Código | Causa | Solución |
|---|---|---|
| `ECONNREFUSED` | La API está apagada o el puerto es otro | Iniciarla y revisar la dirección |
| 400 | El JSON está mal escrito o no cumple una regla | Revisar comillas y datos |
| 404 | La ruta no existe | Comparar con `@RequestMapping` |
| 405 | La ruta existe, pero con otro verbo | Cambiar `GET` por `POST`, por ejemplo |
| 415 | El cuerpo no se envió como JSON | Elegir JSON o agregar `Content-Type: application/json` |

Para responder estos errores con un formato propio, usa [`@RestControllerAdvice`](../../../04-4to-cuatrimestre/Aplicaciones-web-orientadas-a-servicios/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-respuestas-y-errores).

---

## 7. Preguntas de repaso

<details>
<summary>Una clase tiene @Scheduled, pero la tarea no se ejecuta. ¿Qué dos anotaciones revisarías?</summary>

`@EnableScheduling` en la clase principal y `@Component` en la clase de la tarea.

</details>

<details>
<summary>¿Cuándo se ejecuta 0 0 8 * * MON-FRI?</summary>

De lunes a viernes a las 8:00.

</details>

<details>
<summary>Con logging.level.root=info, ¿se guarda log.debug(...)?</summary>

No. Se guardan `INFO`, `WARN` y `ERROR`.

</details>

<details>
<summary>Un equipo y sus jugadores: ¿composición o agregación?</summary>

Agregación. Si el equipo desaparece, los jugadores siguen existiendo.

</details>

<details>
<summary>Una regla @NotBlank no tiene groups y el controlador usa @Validated(Crear.class). ¿Qué pasa?</summary>

Se ignora. El dato vacío se acepta.

</details>

<details>
<summary>¿Por qué conviene responder lo mismo aunque el correo no tenga cuenta?</summary>

Porque una respuesta distinta permite averiguar quién está registrado.

</details>

<details>
<summary>Una petición responde 405. ¿La ruta existe?</summary>

Sí. El verbo HTTP es el incorrecto.

</details>

---

## 8. Para profundizar

- [Tareas programadas en Spring](https://docs.spring.io/spring-framework/reference/integration/scheduling.html)
- [Registros en Spring Boot](https://docs.spring.io/spring-boot/reference/features/logging.html)
- [Correos en Spring Boot](https://docs.spring.io/spring-boot/reference/io/email.html)
- [Recuperar contraseñas, OWASP](https://cheatsheetseries.owasp.org/cheatsheets/Forgot_Password_Cheat_Sheet.html)

[Volver a la materia](../README.md)
