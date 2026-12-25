# Introducción a Spring Boot

Investigación individual sobre Spring Boot, JPA, ORM y las anotaciones que se usan para construir una API.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar Spring Boot, JPA y ORM | Cumple parcialmente |
| Definir 20 anotaciones | Cumple |

## Contenido

**Spring Boot** es una herramienta basada en Spring Framework para crear aplicaciones en Java. Configura casi todo de forma automática y trae un servidor web incluido, así que la aplicación se ejecuta sin instalar uno aparte.

**ORM** (*Object-Relational Mapping*) es la técnica de convertir objetos en registros de una base de datos y al revés. Así se trabaja con clases en lugar de escribir SQL para cada operación.

**JPA** es la especificación de Java para hacer ORM. Define las anotaciones y las reglas; **Hibernate** es la implementación que Spring Boot usa para cumplirlas.

### Anotaciones de la entidad

| Anotación | Para qué sirve |
|---|---|
| `@Entity` | Indica que la clase representa una tabla |
| `@Table` | Define el nombre de la tabla |
| `@Id` | Marca la clave primaria |
| `@GeneratedValue` | Indica cómo se genera la clave |
| `@Column` | Configura una columna: nombre, longitud, si acepta nulos |
| `@OneToOne` | Relación de uno a uno |
| `@OneToMany` | Relación de uno a muchos |
| `@ManyToOne` | Relación de muchos a uno |
| `@ManyToMany` | Relación de muchos a muchos |

### Anotaciones de las capas

| Anotación | Para qué sirve |
|---|---|
| `@RestController` | Marca un controlador cuyos métodos devuelven datos, normalmente JSON |
| `@RequestMapping` | Define la ruta base del controlador |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Relacionan un método con una petición HTTP |
| `@CrossOrigin` | Permite peticiones desde otro origen, en un método o en toda la clase |
| `@Service` | Marca la capa con las reglas del negocio |
| `@Transactional` | Ejecuta el método dentro de una transacción |
| `@Repository` | Marca la capa que accede a la base de datos |
| `@Autowired` | Pide a Spring que proporcione un objeto |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son correctas en lo general, pero una está desactualizada y falta mostrar las anotaciones en código.
**Comprobado con:** la documentación de Spring y las API de esta unidad, que usan estas anotaciones.

### Lo que está bien

- Reúne en una lista las anotaciones que después aparecen en todos los proyectos.
- Relaciona JPA con ORM: una es la especificación y la otra, la técnica.

### Errores y cómo corregirlos

> **La definición de JPA corresponde a una versión antigua.**
> **Por qué está mal:** la llama *Java Persistence API* y la ubica en Java EE y EJB3. Hoy se llama **Jakarta Persistence**. Desde Spring Boot 3 los paquetes empiezan con `jakarta`, y con el nombre anterior el código no compila.
> **Cómo mejorarlo:**
>
> ```java
> import jakarta.persistence.Entity;   // Spring Boot 3
> // import javax.persistence.Entity;  // versiones anteriores
> ```

> **No hay ejemplos.**
> **Por qué está mal:** veinte definiciones sueltas no muestran cómo trabajan juntas.
> **Cómo mejorarlo:** agregar una entidad y su controlador, como en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#4-entidades).

## Conceptos para repasar

- [Spring Boot](../../Guia%20de%20estudio%20-%20Teoria.md#1-spring-boot)
- [Entidades](../../Guia%20de%20estudio%20-%20Teoria.md#4-entidades) y [relaciones](../../Guia%20de%20estudio%20-%20Teoria.md#5-relaciones)

[Volver a los trabajos](../README.md)
