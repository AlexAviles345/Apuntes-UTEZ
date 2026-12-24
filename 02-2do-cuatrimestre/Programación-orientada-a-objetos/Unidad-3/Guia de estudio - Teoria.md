# Unidad 3 — Clases, colecciones e interfaces gráficas

La Unidad 1 explicó las ideas de la programación orientada a objetos y la Unidad 2 el lenguaje. Aquí se juntan: clases completas, grupos de objetos, manejo de errores, ventanas y una base de datos.

## Tabla de Contenidos

1. [Construir una clase](#1-construir-una-clase)
2. [Encapsulamiento en la práctica](#2-encapsulamiento-en-la-práctica)
3. [Miembros estáticos](#3-miembros-estáticos)
4. [Herencia y polimorfismo en código](#4-herencia-y-polimorfismo-en-código)
5. [Clases abstractas e interfaces](#5-clases-abstractas-e-interfaces)
6. [Arreglos y ArrayList](#6-arreglos-y-arraylist)
7. [Excepciones](#7-excepciones)
8. [Interfaces gráficas con JavaFX](#8-interfaces-gráficas-con-javafx)
9. [Conexión a MySQL con JDBC](#9-conexión-a-mysql-con-jdbc)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Preguntas tipo examen resueltas](#11-preguntas-tipo-examen-resueltas)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Construir una clase

Una clase suele tener cuatro partes, en este orden: atributos, constructores, métodos y `toString`.

```java
public class Pelicula {
    private String titulo;
    private int minutos;

    public Pelicula(String titulo, int minutos) {
        this.titulo = titulo;
        this.minutos = minutos;
    }

    public Pelicula(String titulo) {
        this(titulo, 90);
    }

    public String duracion() {
        return minutos / 60 + " h " + minutos % 60 + " min";
    }

    @Override
    public String toString() {
        return titulo + " (" + duracion() + ")";
    }

    public static void main(String[] args) {
        Pelicula a = new Pelicula("Roma", 135);
        Pelicula b = new Pelicula("Corto");
        System.out.println(a); // Roma (2 h 15 min)
        System.out.println(b); // Corto (1 h 30 min)
    }
}
```

| Elemento | Para qué sirve |
|---|---|
| Constructor | Deja el objeto listo para usarse. Se llama igual que la clase y no tiene tipo de retorno, ni siquiera `void` |
| `this.titulo` | El atributo del objeto. Distingue el atributo del parámetro con el mismo nombre |
| `this(titulo, 90)` | Llama a otro constructor de la misma clase para no repetir código |
| `toString()` | Texto que se muestra al imprimir el objeto. Sin él aparece algo como `Pelicula@1b6d3586` |

Si no escribes ningún constructor, Java agrega uno vacío. En cuanto escribes uno, ese constructor automático desaparece.

**Las variables guardan referencias, no objetos.** Con `Pelicula c = a;` no se crea otra película: `a` y `c` señalan a la misma. Una variable que vale `null` no señala a ningún objeto, y llamar a un método con ella lanza `NullPointerException`.

| Comparación | Qué revisa |
|---|---|
| `a == c` | Si es el mismo objeto |
| `a.equals(c)` | Si el contenido es igual, cuando la clase define `equals` |

## 2. Encapsulamiento en la práctica

Los atributos se declaran `private` y los setters revisan el valor antes de guardarlo.

```java
public class Termometro {
    private static final double CERO_ABSOLUTO = -273.15;
    private double celsius;

    public Termometro(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius < CERO_ABSOLUTO) {
            throw new IllegalArgumentException("No existe una temperatura menor que " + CERO_ABSOLUTO);
        }
        this.celsius = celsius;
    }

    public double getFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        Termometro t = new Termometro(25);
        System.out.println(t.getFahrenheit()); // 77.0
    }
}
```

- El constructor usa el setter. Así la regla se escribe una sola vez y también se cumple al crear el objeto.
- `getFahrenheit()` calcula el valor. No hace falta otro atributo, que podría quedar distinto del primero.
- Un setter que solo asigna, sin validar, protege poco. Crea únicamente los que se necesiten.

## 3. Miembros estáticos

Un miembro `static` pertenece a la clase. Hay una sola copia, compartida por todos los objetos.

```java
public class Boleto {
    private static int vendidos = 0;
    private final int folio;

    public Boleto() {
        vendidos++;
        folio = vendidos;
    }

    public int getFolio() {
        return folio;
    }

    public static int getVendidos() {
        return vendidos;
    }

    public static void main(String[] args) {
        Boleto a = new Boleto();
        Boleto b = new Boleto();
        System.out.println(a.getFolio() + " " + b.getFolio()); // 1 2
        System.out.println(Boleto.getVendidos());              // 2
    }
}
```

| | De instancia | Estático |
|---|---|---|
| Copias | Una por objeto | Una por clase |
| Se llama con | `a.getFolio()` | `Boleto.getVendidos()` |
| Puede usar `this` | Sí | No, porque no hay un objeto |
| Ejemplos de Java | `texto.length()` | `Math.sqrt(9)`, `Integer.parseInt("5")` |

`main` es estático porque Java lo ejecuta antes de que exista algún objeto. Por eso no puede usar directamente atributos de instancia.

Una constante se declara `static final` y su nombre va en mayúsculas: `static final double IVA = 0.16;`.

## 4. Herencia y polimorfismo en código

```java
class Notificacion {
    protected String mensaje;

    Notificacion(String mensaje) {
        this.mensaje = mensaje;
    }

    void enviar() {
        System.out.println("Aviso: " + mensaje);
    }
}

class Correo extends Notificacion {
    private String destino;

    Correo(String mensaje, String destino) {
        super(mensaje);
        this.destino = destino;
    }

    @Override
    void enviar() {
        System.out.println("Correo a " + destino + ": " + mensaje);
    }

    void adjuntar(String archivo) {
        System.out.println("Se adjunta " + archivo);
    }
}

class Sms extends Notificacion {
    Sms(String mensaje) {
        super(mensaje);
    }

    @Override
    void enviar() {
        super.enviar();
        System.out.println("Enviado por SMS");
    }
}

public class Avisos {
    public static void main(String[] args) {
        Notificacion[] avisos = {new Correo("Hola", "ana@example.com"), new Sms("Hola")};
        for (Notificacion aviso : avisos) {
            aviso.enviar();
            if (aviso instanceof Correo) {
                ((Correo) aviso).adjuntar("foto.webp");
            }
        }
    }
}
```

```text
Correo a ana@example.com: Hola
Se adjunta foto.webp
Aviso: Hola
Enviado por SMS
```

| Regla | Explicación |
|---|---|
| El constructor del padre va primero | Si el padre no tiene un constructor vacío, la hija debe llamar a `super(...)` |
| `super.enviar()` | Ejecuta la versión del padre y permite agregarle algo |
| El tipo de la variable decide **qué** se puede llamar | `aviso.adjuntar(...)` no compila, porque `Notificacion` no tiene ese método |
| El tipo del objeto decide **cuál versión** se ejecuta | `aviso.enviar()` usa la de `Correo` o la de `Sms` |
| `instanceof` y conversión | Permiten usar un método propio de la hija, después de comprobar el tipo |

`@Override` es opcional, pero ayuda: si el nombre o los parámetros no coinciden con los del padre, el compilador avisa.

**No repitas un atributo del padre en la hija.** Si ambas declaran `puesto`, el objeto tiene dos atributos distintos con el mismo nombre. Los métodos del padre siguen usando el suyo.

## 5. Clases abstractas e interfaces

Una **clase abstracta** es una clase incompleta. No se pueden crear objetos de ella, solo de sus hijas. Un **método abstracto** no tiene cuerpo: obliga a cada hija a escribirlo.

Una **interfaz** es una lista de métodos que una clase se compromete a tener.

```java
interface Descargable {
    double pesoMb();
}

abstract class Producto {
    protected String nombre;
    protected double precio;

    Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    abstract double costoEnvio();

    double total() {
        return precio + costoEnvio();
    }
}

class LibroImpreso extends Producto {
    LibroImpreso(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    double costoEnvio() {
        return 80;
    }
}

class LibroDigital extends Producto implements Descargable {
    LibroDigital(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    double costoEnvio() {
        return 0;
    }

    @Override
    public double pesoMb() {
        return 4.5;
    }
}

public class Libreria {
    public static void main(String[] args) {
        Producto[] carrito = {new LibroImpreso("Aura", 200), new LibroDigital("Aura", 120)};
        for (Producto p : carrito) {
            System.out.println(p.nombre + ": " + p.total());
        }
    }
}
```

El programa muestra `Aura: 280.0` y `Aura: 120.0`. `total()` está escrito una sola vez y usa el envío que define cada hija.

| | Clase abstracta | Interfaz |
|---|---|---|
| Se usa cuando | Las clases son del mismo tipo y comparten código | Clases distintas ofrecen la misma capacidad |
| Atributos | De cualquier tipo | Solo constantes |
| Constructor | Sí | No |
| Cuántas admite una clase | Una con `extends` | Varias con `implements` |
| Métodos con código | Sí | Sí, con `default` o `static` |

Los métodos de una interfaz son públicos. Por eso `pesoMb()` lleva `public` en la clase.

## 6. Arreglos y ArrayList

Un **arreglo** tiene un tamaño fijo. Las posiciones empiezan en 0 y la última es `length - 1`.

```java
public class Notas {
    public static void main(String[] args) {
        double[] notas = {8.5, 9, 7};
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        System.out.println(suma / notas.length); // 8.166666666666666

        int[][] tablero = {{1, 2, 3}, {4, 5, 6}};
        System.out.println(tablero[1][2]);       // 6: fila 1, columna 2
        System.out.println(tablero.length);      // 2 filas
        System.out.println(tablero[0].length);   // 3 columnas
    }
}
```

Al crear un arreglo con `new`, cada posición tiene un valor inicial: `0` en los números, `false` en `boolean` y `null` en los objetos. Un arreglo de objetos recién creado no contiene objetos.

Un **`ArrayList`** crece y se reduce solo.

```java
import java.util.ArrayList;

public class Pendientes {
    public static void main(String[] args) {
        ArrayList<String> tareas = new ArrayList<>();
        tareas.add("Estudiar");
        tareas.add("Comprar pan");
        tareas.add("Leer");

        tareas.set(1, "Comprar leche");
        tareas.remove(0);

        for (String tarea : tareas) {
            System.out.println(tarea); // Comprar leche, después Leer
        }
        System.out.println(tareas.size() + " " + tareas.contains("Leer")); // 2 true
    }
}
```

| Acción | Arreglo | `ArrayList` |
|---|---|---|
| Leer | `a[i]` | `lista.get(i)` |
| Cambiar | `a[i] = x` | `lista.set(i, x)` |
| Agregar | No se puede | `lista.add(x)` |
| Quitar | No se puede | `lista.remove(i)` |
| Tamaño | `a.length` | `lista.size()` |
| Guarda `int` | Sí | No, se usa `Integer` |

**Tres errores comunes:**

- Llegar a una posición que no existe. El ciclo correcto usa `i < a.length`, sin igual.
- Quitar elementos mientras se recorre la lista con `for (T x : lista)`. Lanza `ConcurrentModificationException`. Usa `lista.removeIf(condición)` o recorre del final al inicio.
- En un `ArrayList<Integer>`, `remove(5)` quita la **posición** 5. Para quitar el valor se escribe `remove(Integer.valueOf(5))`.

**Una lista de objetos, no varias listas.** Si guardas nombres, precios y cantidades en listas separadas, un error al eliminar mezcla los datos. Es más seguro crear una clase con los tres datos y usar un `ArrayList` de esa clase.

## 7. Excepciones

Una **excepción** es un objeto que representa un error durante la ejecución. Si nadie la atiende, el programa se detiene.

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Repartir {
    static int leerEntero(Scanner leer, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return leer.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Escribe un numero entero");
                leer.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int dulces = leerEntero(leer, "Dulces: ");
        int personas = leerEntero(leer, "Personas: ");
        try {
            System.out.println("Tocan " + dulces / personas);
        } catch (ArithmeticException e) {
            System.out.println("No se puede repartir entre cero");
        } finally {
            System.out.println("Fin");
        }
    }
}
```

| Bloque | Cuándo se ejecuta |
|---|---|
| `try` | Siempre. Se interrumpe en la línea que falla |
| `catch` | Solo si ocurre una excepción de ese tipo |
| `finally` | Siempre, haya error o no |

`leer.nextLine()` dentro del `catch` descarta lo que se escribió mal. Sin esa línea, `nextInt()` vuelve a encontrar el mismo texto y el ciclo no termina.

| Excepción | Causa habitual |
|---|---|
| `NullPointerException` | Usar un método o atributo de una variable `null` |
| `ArrayIndexOutOfBoundsException` | Posición que no existe en un arreglo |
| `IndexOutOfBoundsException` | Lo mismo en una lista |
| `NumberFormatException` | `Integer.parseInt("hola")` o texto vacío |
| `InputMismatchException` | `nextInt()` recibe letras |
| `ArithmeticException` | División entera entre cero |
| `ClassCastException` | Convertir un objeto a una clase que no es la suya |

Con `double`, `8.0 / 0` **no** lanza excepción: da `Infinity`. Hay que comprobarlo con un `if`.

**Dos familias.** El compilador obliga a atender las **comprobadas**, como `SQLException` o `IOException`, con `try` o declarando `throws`. Las **no comprobadas**, como las de la tabla, suelen indicar un error del código y conviene prevenirlas con una condición.

**Lanzar una excepción propia:**

```java
class SaldoInsuficienteException extends Exception {
    SaldoInsuficienteException(double faltante) {
        super("Faltan $" + faltante);
    }
}

public class Monedero {
    private double saldo = 100;

    void pagar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException(monto - saldo);
        }
        saldo -= monto;
    }

    public static void main(String[] args) {
        try {
            new Monedero().pagar(150);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage()); // Faltan $50.0
        }
    }
}
```

- `throw` lanza la excepción. `throws` avisa que el método puede lanzarla.
- Atrapa el tipo más específico que puedas. Un `catch (Exception e)` también oculta errores que no esperabas.
- Un `catch` vacío es peor que no tenerlo: el error ocurre y nadie se entera.

## 8. Interfaces gráficas con JavaFX

**JavaFX** es una biblioteca para crear ventanas. Desde Java 11 se descarga aparte.

```mermaid
flowchart TD
    A[Stage: la ventana] --> B[Scene: el contenido]
    B --> C[Contenedor: AnchorPane, VBox, GridPane]
    C --> D[Label]
    C --> E[TextField]
    C --> F[Button]
```

Un proyecto separa tres archivos:

| Archivo | Contiene |
|---|---|
| Vista `.fxml` | Qué controles hay y dónde están. Se puede dibujar con Scene Builder |
| Controlador `.java` | Qué pasa al usar cada control |
| Clase principal | Hereda de `Application` y abre la ventana |

**Vista.** Archivo `Saludo.fxml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.VBox?>

<VBox spacing="10" xmlns:fx="http://javafx.com/fxml" fx:controller="SaludoController">
    <TextField fx:id="txtNombre" promptText="Tu nombre"/>
    <Button text="Saludar" onAction="#saludar"/>
    <Label fx:id="lblMensaje"/>
</VBox>
```

**Controlador.** Archivo `SaludoController.java`:

```java
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SaludoController {
    @FXML
    private TextField txtNombre;
    @FXML
    private Label lblMensaje;

    @FXML
    private void saludar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Escribe tu nombre").showAndWait();
            return;
        }
        lblMensaje.setText("Hola, " + nombre);
    }
}
```

**Clase principal.** Archivo `Saludo.java`:

```java
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Saludo extends Application {
    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("Saludo.fxml"));
        ventana.setScene(new Scene(raiz, 300, 150));
        ventana.setTitle("Saludo");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

La vista y el controlador se conectan por nombre:

| En la vista | En el controlador | Si no coincide |
|---|---|---|
| `fx:id="txtNombre"` | Atributo `txtNombre` con `@FXML` | El atributo queda en `null` |
| `onAction="#saludar"` | Método `saludar()` con `@FXML` | La ventana no carga |
| `fx:controller="SaludoController"` | Nombre completo de la clase, con su paquete | La ventana no carga |

Contenedores más usados:

| Contenedor | Cómo acomoda los controles |
|---|---|
| `VBox` / `HBox` | En una columna / en una fila |
| `GridPane` | En filas y columnas, útil para formularios |
| `BorderPane` | Arriba, abajo, izquierda, derecha y centro |
| `AnchorPane` | A una distancia fija de los bordes |

**Cambiar de ventana** desde un botón:

```java
Parent raiz = FXMLLoader.load(getClass().getResource("Otra.fxml"));
Stage ventana = (Stage) btnAbrir.getScene().getWindow();
ventana.setScene(new Scene(raiz));
```

Todo lo que se escribe en un `TextField` es texto. Para calcular se convierte con `Integer.parseInt` o `Double.parseDouble`, dentro de un `try` que atienda `NumberFormatException`.

Ejemplos de la unidad: [suma](Trabajos/4.%20suma-javafx/README.md), [calculadora](Trabajos/5.%20calculadora-javafx/README.md) y [salario de un empleado](Trabajos/7.%20salario-empleado/README.md).

## 9. Conexión a MySQL con JDBC

**JDBC** es la parte de Java que se comunica con bases de datos. Cada base necesita su **conector**. El de MySQL es un archivo `.jar` llamado Connector/J.

```mermaid
flowchart LR
    A[Programa] --> B[JDBC]
    B --> C[Connector/J]
    C --> D[(MySQL)]
```

| Clase | Qué representa |
|---|---|
| `Connection` | La conexión abierta con la base |
| `PreparedStatement` | Una consulta con parámetros `?` |
| `ResultSet` | Las filas que devuelve un `SELECT` |

Esta clase hace las cuatro operaciones del CRUD con la tabla `Alumnos` del [ejercicio de la unidad](Apuntes/1.%20crud-java-mysql/README.md). `DAO` significa objeto de acceso a datos.

```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlumnoDao {

    private Connection conectar() throws SQLException {
        String url = "jdbc:mysql://" + System.getenv("DB_HOST") + ":"
                + System.getenv("DB_PORT") + "/" + System.getenv("DB_NAME");
        return DriverManager.getConnection(url, System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
    }

    public void guardar(String nombres, String apellidos) throws SQLException {
        String sql = "INSERT INTO Alumnos (nombres, apellidos) VALUES (?, ?)";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombres);
            ps.setString(2, apellidos);
            ps.executeUpdate();
        }
    }

    public void mostrar() throws SQLException {
        String sql = "SELECT id, nombres, apellidos FROM Alumnos ORDER BY id";
        try (Connection con = conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString("nombres") + " " + rs.getString("apellidos"));
            }
        }
    }

    public boolean modificar(int id, String nombres, String apellidos) throws SQLException {
        String sql = "UPDATE Alumnos SET nombres = ?, apellidos = ? WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombres);
            ps.setString(2, apellidos);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Alumnos WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public static void main(String[] args) throws SQLException {
        AlumnoDao dao = new AlumnoDao();
        dao.guardar("Ana", "Lopez");
        dao.mostrar();
    }
}
```

- **Los parámetros `?` empiezan en 1**, no en 0.
- `executeUpdate()` sirve para `INSERT`, `UPDATE` y `DELETE`. Devuelve cuántas filas cambió: si es 0, ese `id` no existe.
- `executeQuery()` sirve para `SELECT`. `rs.next()` avanza a la siguiente fila y devuelve `false` al terminar.
- El `try` con recursos cierra la conexión aunque haya un error.
- Los datos de conexión vienen de variables de entorno. Nunca se escriben en el código que se sube a un repositorio.

**Por qué no se unen textos.** Con `"... WHERE id = " + texto`, alguien puede escribir `1 OR 1=1` y borrar todas las filas. Ese ataque se llama **inyección SQL**. Con `?`, lo que se escribe siempre se trata como un valor.

## 10. Preguntas de repaso

**1. ¿Qué pasa si una clase tiene solo `Pelicula(String titulo)` y se escribe `new Pelicula()`?**
No compila. Al escribir un constructor, desaparece el que Java agrega automáticamente.

**2. ¿Por qué un método estático no puede usar `this`?**
Porque se ejecuta sin un objeto, así que no hay a quién referirse.

**3. ¿Cuándo conviene una interfaz en lugar de una clase abstracta?**
Cuando clases sin relación entre sí ofrecen la misma capacidad, o cuando una clase ya hereda de otra.

**4. ¿Qué diferencia hay entre `length`, `length()` y `size()`?**
`length` es de los arreglos, `length()` de las cadenas y `size()` de las listas.

**5. ¿Qué diferencia hay entre `throw` y `throws`?**
`throw` lanza una excepción en ese momento. `throws` va en la firma del método y avisa que puede lanzarla.

**6. ¿Qué une un botón de la vista con su código en JavaFX?**
`onAction="#metodo"` en el archivo FXML y un método con ese nombre y `@FXML` en el controlador.

**7. ¿Para qué sirve `PreparedStatement`?**
Para enviar los valores separados de la consulta. Evita la inyección SQL y los errores con comillas.

## 11. Preguntas tipo examen resueltas

**1.** ¿Qué imprime este código?

```java
class Base {
    Base() {
        System.out.print("A ");
    }
}

class Derivada extends Base {
    Derivada() {
        System.out.print("B ");
    }
}

public class Orden {
    public static void main(String[] args) {
        Base x = new Derivada();
    }
}
```

- a) `A`
- b) `B`
- c) `A B`
- d) `B A`

<details>
<summary>Ver respuesta</summary>

**c)** El constructor de la hija llama primero al del padre, aunque no se escriba `super()`.

</details>

**2.** ¿Cuánto vale `Contador.total` al final?

```java
class Contador {
    static int total = 0;
    int propio = 0;

    void sumar() {
        total++;
        propio++;
    }
}

public class Prueba {
    public static void main(String[] args) {
        Contador a = new Contador();
        Contador b = new Contador();
        a.sumar();
        a.sumar();
        b.sumar();
        System.out.println(Contador.total + " " + a.propio + " " + b.propio);
    }
}
```

<details>
<summary>Ver respuesta</summary>

Imprime `3 2 1`. `total` es estático y lo comparten los dos objetos. `propio` es distinto en cada uno.

</details>

**3.** ¿Qué excepción lanza `int[] a = new int[3]; a[3] = 5;`?

- a) `NullPointerException`
- b) `ArrayIndexOutOfBoundsException`
- c) `NumberFormatException`
- d) Ninguna

<details>
<summary>Ver respuesta</summary>

**b)** Las posiciones válidas son 0, 1 y 2.

</details>

**4.** `Empleado` es abstracta. ¿Qué línea no compila?

- a) `Empleado e = new Gerente();`
- b) `Empleado e = new Empleado();`
- c) `Empleado[] lista = new Empleado[5];`
- d) `ArrayList<Empleado> lista = new ArrayList<>();`

<details>
<summary>Ver respuesta</summary>

**b)** No se crean objetos de una clase abstracta. La opción c) sí compila: crea un arreglo con cinco posiciones en `null`, no cinco empleados.

</details>

**5.** Una tienda guarda productos con nombre, precio y existencias. Escribe una clase que permita vender y que nunca deje existencias negativas. Después calcula el valor total del inventario.

<details>
<summary>Ver respuesta</summary>

```java
import java.util.ArrayList;

class Articulo {
    private final String nombre;
    private final double precio;
    private int existencias;

    Articulo(String nombre, double precio, int existencias) {
        if (precio < 0 || existencias < 0) {
            throw new IllegalArgumentException("Precio y existencias no pueden ser negativos");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
    }

    boolean vender(int cantidad) {
        if (cantidad <= 0 || cantidad > existencias) {
            return false;
        }
        existencias -= cantidad;
        return true;
    }

    double valor() {
        return precio * existencias;
    }

    String getNombre() {
        return nombre;
    }
}

public class Inventario {
    public static void main(String[] args) {
        ArrayList<Articulo> articulos = new ArrayList<>();
        articulos.add(new Articulo("Cuaderno", 30, 10));
        articulos.add(new Articulo("Pluma", 8, 50));

        System.out.println(articulos.get(0).vender(4));  // true
        System.out.println(articulos.get(0).vender(20)); // false

        double total = 0;
        for (Articulo articulo : articulos) {
            total += articulo.valor();
        }
        System.out.println(total); // 580.0
    }
}
```

Quedan 6 cuadernos: 6 × 30 = 180. Las plumas valen 50 × 8 = 400. El total es 580.

</details>

## 12. Para profundizar

- [Clases y objetos](https://docs.oracle.com/javase/tutorial/java/javaOO/index.html), tutorial oficial de Java
- [Interfaces y herencia](https://docs.oracle.com/javase/tutorial/java/IandI/index.html)
- [Excepciones](https://docs.oracle.com/javase/tutorial/essential/exceptions/index.html)
- [Clase ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)
- [JavaFX](https://openjfx.io/openjfx-docs/), instalación y primeros pasos
- [Fundamentos de JDBC](https://docs.oracle.com/javase/tutorial/jdbc/basics/index.html)
