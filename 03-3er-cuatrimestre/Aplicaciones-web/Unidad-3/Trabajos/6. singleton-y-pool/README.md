# Patrón Singleton y pool de conexiones

Investigación individual sobre dos formas de administrar objetos que conviene no crear muchas veces.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Definición, componentes, ventajas y desventajas de Singleton | Cumple |
| Ejemplo de Singleton | No cumple, el código no compila |
| Qué es un pool de conexiones y cuándo usarlo | Cumple |
| Ejemplo de un pool | Cumple parcialmente |

## Singleton

Garantiza que una clase tenga **un solo objeto** y da un punto para obtenerlo. Sirve para algo que por naturaleza es único, como la configuración de la aplicación.

| Pieza | Para qué |
|---|---|
| Constructor `private` | Nadie más puede usar `new` |
| Atributo `static` | Guarda el único objeto |
| Método `static` | Lo entrega a quien lo pida |

```java
public final class Configuracion {
    private final String idioma;

    private Configuracion() {
        System.out.println("Se crea la única instancia");
        idioma = "es";
    }

    private static class Contenedor {
        private static final Configuracion INSTANCIA = new Configuracion();
    }

    public static Configuracion obtener() {
        return Contenedor.INSTANCIA;
    }

    public String getIdioma() {
        return idioma;
    }

    public static void main(String[] args) {
        Configuracion a = Configuracion.obtener();
        Configuracion b = Configuracion.obtener();
        System.out.println(a == b);
        System.out.println(b.getIdioma());
    }
}
```

```text
Se crea la única instancia
true
es
```

El constructor se ejecutó una vez, aunque se pidió el objeto dos veces. La clase interna `Contenedor` se carga hasta que se usa, y Java asegura que eso ocurra una sola vez aunque haya varios hilos.

| Ventajas | Desventajas |
|---|---|
| Un solo objeto en toda la aplicación | Cualquier clase puede usarlo, y es difícil saber cuáles dependen de él |
| Se crea hasta que se necesita | Complica las pruebas, porque no se puede sustituir con facilidad |
| | Necesita cuidado especial con varios hilos |

## Pool de conexiones

Abrir una conexión con la base de datos es lento: hay que establecer la comunicación, revisar la contraseña y reservar memoria. Un **pool** abre varias al inicio y las presta.

```mermaid
flowchart LR
    A[Petición 1] --> P
    B[Petición 2] --> P
    C[Petición 3] --> P
    P["Pool: 5 conexiones abiertas"] --> M[(MySQL)]
```

1. El código pide una conexión con `getConnection()`.
2. El pool entrega una libre. Si todas están ocupadas, la petición espera.
3. Al llamar a `close()`, la conexión **regresa al pool**. No se cierra de verdad.

**Medición.** 200 consultas `SELECT 1`, una después de otra, con MySQL en la misma computadora:

| Forma | Tiempo |
|---|---|
| Una conexión nueva por consulta | 2482 ms |
| Pool de 5 conexiones con HikariCP | 49 ms |

Es la mediana de tres ejecuciones. El tiempo cambia según el equipo.

<details>
<summary>Código de la medición</summary>

Necesita HikariCP, SLF4J y MySQL Connector/J. Los datos de conexión se leen de las variables `DB_URL`, `DB_USER` y `DB_PASSWORD`.

```java
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Pool {
    private static final String URL = System.getenv("DB_URL");
    private static final String USUARIO = System.getenv("DB_USER");
    private static final String CLAVE = System.getenv("DB_PASSWORD");

    interface Origen { Connection abrir() throws Exception; }

    static long medir(Origen origen, int veces) throws Exception {
        long inicio = System.nanoTime();
        for (int i = 0; i < veces; i++) {
            try (Connection con = origen.abrir();
                 PreparedStatement ps = con.prepareStatement("SELECT 1");
                 ResultSet rs = ps.executeQuery()) {
                rs.next();
            }
        }
        return (System.nanoTime() - inicio) / 1_000_000;
    }

    public static void main(String[] args) throws Exception {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(URL);
        config.setUsername(USUARIO);
        config.setPassword(CLAVE);
        config.setMaximumPoolSize(5);

        try (HikariDataSource pool = new HikariDataSource(config)) {
            medir(pool::getConnection, 20);
            System.out.println("Sin pool: " + medir(() -> DriverManager.getConnection(URL, USUARIO, CLAVE), 200) + " ms");
            System.out.println("Con pool: " + medir(pool::getConnection, 200) + " ms");
        }
    }
}
```

</details>

**Cómo se relacionan.** Una aplicación necesita un solo pool. Por eso es común guardarlo en un Singleton. Lo que **no** debe ser Singleton es una `Connection`: si dos personas la usan a la vez, se mezclan sus transacciones.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La teoría es correcta y completa. El ejemplo de Singleton no compila y el del pool puede perder conexiones.
**Comprobado con:** lectura de los ejemplos, y ejecución de los programas de esta página con Java 17 y MySQL 8.0.

### Lo que está bien

- Incluye las desventajas de Singleton, que muchas explicaciones omiten.
- Explica por qué las conexiones persistentes no son la solución para muchos usuarios.

### Errores y cómo corregirlos

> **El Singleton no compila.**
> **Por qué está mal:** el método está declarado como `public static getInstance()`. Falta el tipo de lo que devuelve.
> **Cómo mejorarlo:** `public static Singleton getInstance()`.

> **El ejemplo puede crear dos objetos.**
> **Por qué está mal:** revisa `if (instance == null)` sin protección. En una aplicación web, dos peticiones simultáneas pueden pasar la condición al mismo tiempo. El propio trabajo menciona este riesgo, pero el código no lo atiende.
> **Cómo mejorarlo:** usar la clase interna de arriba, o un `enum` con un solo valor.

> **La conexión no siempre regresa al pool.**
> **Por qué está mal:** `conn.close()` está dentro del `try`. Si la consulta falla, esa línea no se ejecuta. Después de varios errores el pool se queda sin conexiones y la aplicación deja de responder.
> **Cómo mejorarlo:** `try (Connection conn = pool.getConnection())`, que la devuelve siempre.

> **Dice que «la clase Singleton es privada».**
> **Por qué está mal:** la clase es pública. Lo privado es su constructor.

### Mejoras opcionales

- El ejemplo usa Oracle y la materia usa MySQL. HikariCP funciona con ambos.
- `setInitialPoolSize(5)` indica cuántas conexiones se abren al inicio. También hace falta un máximo.

## Fuentes consultadas

[Singleton, en Refactoring Guru](https://refactoring.guru/es/design-patterns/singleton) · [Patrón Singleton](https://www.ionos.mx/digitalguide/paginas-web/desarrollo-web/patron-singleton/) · [Patrones de diseño](https://reactiveprogramming.io/blog/es/patrones-de-diseno/singleton) · [Recomendaciones sobre el pool](http://www.juntadeandalucia.es/servicios/madeja/contenido/recurso/218) · [Pool de conexiones](https://programmingbrain.com/2022/01/que-es-pool-conexiones-base-datos)

## Conceptos para repasar

- [Singleton y pool](../../Guia%20de%20estudio%20-%20Teoria.md#8-singleton-y-pool-de-conexiones)

[Volver a los trabajos](../README.md)
