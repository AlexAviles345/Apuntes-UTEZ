# Unidad 1 — Paradigma orientado a objetos

Un programa puede organizarse como una lista de instrucciones o como un conjunto de objetos que colaboran. Esta unidad explica la segunda forma y sus cuatro pilares: abstracción, encapsulamiento, herencia y polimorfismo.

## Tabla de Contenidos

1. [Qué es la programación orientada a objetos](#1-qué-es-la-programación-orientada-a-objetos)
2. [Clase y objeto](#2-clase-y-objeto)
3. [Abstracción](#3-abstracción)
4. [Encapsulamiento](#4-encapsulamiento)
5. [Herencia](#5-herencia)
6. [Polimorfismo](#6-polimorfismo)
7. [Leer y dibujar un diagrama de clases](#7-leer-y-dibujar-un-diagrama-de-clases)
8. [Cómo pasar de un problema a sus clases](#8-cómo-pasar-de-un-problema-a-sus-clases)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Preguntas tipo examen resueltas](#10-preguntas-tipo-examen-resueltas)
11. [Para profundizar](#11-para-profundizar)

---

## 1. Qué es la programación orientada a objetos

La **programación orientada a objetos (POO)** agrupa los datos y las operaciones que trabajan con ellos en una misma unidad, llamada objeto.

| | Programación estructurada | Programación orientada a objetos |
|---|---|---|
| Unidad principal | Función | Clase |
| Datos | Separados de las funciones que los usan | Junto a los métodos que los usan |
| Para reutilizar | Se llama a la función | Se crea un objeto o se hereda de una clase |

La ventaja se nota cuando el programa crece. Si el saldo de una cuenta solo se puede cambiar con los métodos de la cuenta, hay un único lugar donde buscar un error de saldo.

## 2. Clase y objeto

Una **clase** es el molde: dice qué datos y qué acciones tendrá algo. Un **objeto** es un ejemplar concreto creado con ese molde, también llamado **instancia**.

| Concepto | En la clase `Libro` | En un objeto |
|---|---|---|
| **Atributo**, un dato | `titulo`, `paginas` | `"Pedro Páramo"`, `124` |
| **Método**, una acción | `leer()`, `avance()` | Se ejecuta con los datos de ese libro |
| **Constructor** | `Libro(titulo, paginas)` | Se llama al escribir `new Libro(...)` |

```java
public class Libro {
    String titulo;
    int paginas;
    int leidas = 0;

    public Libro(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    public void leer(int cantidad) {
        leidas = Math.min(leidas + cantidad, paginas);
    }

    public static void main(String[] args) {
        Libro a = new Libro("Pedro Páramo", 124);
        Libro b = new Libro("Aura", 62);
        a.leer(30);
        System.out.println(a.leidas + " y " + b.leidas); // 30 y 0
    }
}
```

`a` y `b` salen de la misma clase, pero cada uno guarda sus propios valores. Leer 30 páginas de uno no cambia el otro.

> **Tener valores distintos no es polimorfismo.** Dos objetos de la misma clase con datos diferentes son dos instancias. El polimorfismo es otra cosa y se explica en la [sección 6](#6-polimorfismo).

## 3. Abstracción

**Abstraer** es elegir qué datos y acciones importan para el problema y dejar fuera los demás.

El mismo auto se modela distinto según el sistema:

| Sistema | Atributos que interesan | Se ignora |
|---|---|---|
| Agencia de ventas | marca, modelo, precio, color | placas, último servicio |
| Taller mecánico | placas, kilometraje, último servicio | precio de venta |
| Videojuego de carreras | velocidad máxima, aceleración | placas, precio |

Una buena clase tiene una sola responsabilidad y sus atributos describen a esa cosa, no a otra. El número de un pedido pertenece al pedido, no al mesero que lo atiende.

## 4. Encapsulamiento

**Encapsular** es proteger el estado interno del objeto y permitir que cambie solo por medio de sus métodos.

```java
public class Cuenta {
    private double saldo = 0;

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }
        saldo += monto;
    }

    public boolean retirar(double monto) {
        if (monto <= 0 || monto > saldo) {
            return false;
        }
        saldo -= monto;
        return true;
    }
}
```

Como `saldo` es privado, ninguna otra clase puede escribir `cuenta.saldo = -500`. La regla «no se puede retirar más de lo que hay» se cumple siempre.

Java controla la visibilidad con estos modificadores:

| Modificador | Símbolo UML | Misma clase | Mismo paquete | Subclase en otro paquete | Cualquier clase |
|---|---|---|---|---|---|
| `private` | `-` | Sí | No | No | No |
| sin modificador | `~` | Sí | Sí | No | No |
| `protected` | `#` | Sí | Sí | Sí | No |
| `public` | `+` | Sí | Sí | Sí | Sí |

Un **getter** (`getSaldo`) devuelve un valor y un **setter** (`setNombre`) lo cambia. No hace falta crear los dos para cada atributo: la cuenta no tiene `setSaldo` a propósito.

## 5. Herencia

La **herencia** permite crear una clase a partir de otra. La original es la **superclase** o clase padre. La nueva es la **subclase** o clase hija y recibe los atributos y métodos de su padre.

```java
class Vehiculo {
    protected String placas;

    Vehiculo(String placas) {
        this.placas = placas;
    }

    void arrancar() {
        System.out.println(placas + " arranca");
    }
}

class Taxi extends Vehiculo {
    private String licencia;

    Taxi(String placas, String licencia) {
        super(placas);
        this.licencia = licencia;
    }

    void cobrar(double tarifa) {
        System.out.println("Licencia " + licencia + " cobra $" + tarifa);
    }
}
```

- `extends` indica de qué clase se hereda. En Java una clase solo puede tener **una** superclase.
- `super(placas)` llama al constructor del padre. Debe ser lo primero que hace el constructor de la hija.
- Un `Taxi` puede usar `arrancar()` sin escribirlo de nuevo.

**La prueba «es un».** La herencia tiene sentido si la frase funciona: *un taxi es un vehículo*. Si la frase correcta es *tiene un*, no hay herencia, sino un atributo: *un auto tiene un motor*.

## 6. Polimorfismo

**Polimorfismo** significa que la misma llamada produce un comportamiento distinto según el objeto que la recibe.

```java
class Figura {
    void dibujar() {
        System.out.println("Figura");
    }
}

class Circulo extends Figura {
    @Override
    void dibujar() {
        System.out.println("Círculo");
    }
}

class Triangulo extends Figura {
    @Override
    void dibujar() {
        System.out.println("Triángulo");
    }
}

public class Lienzo {
    public static void main(String[] args) {
        Figura[] figuras = {new Circulo(), new Triangulo()};
        for (Figura f : figuras) {
            f.dibujar(); // Círculo, después Triángulo
        }
    }
}
```

El ciclo solo conoce `Figura`. Aun así, cada objeto responde a su manera, y si mañana se agrega `Rectangulo`, el ciclo no cambia.

| | Sobrescritura (*override*) | Sobrecarga (*overload*) |
|---|---|---|
| Dónde ocurre | En la subclase | Normalmente en la misma clase |
| Parámetros | Iguales | Distintos en número, tipo u orden |
| Cuándo se decide cuál se usa | Al ejecutar, según el objeto | Al compilar, según los argumentos |
| Ejemplo | `dibujar()` en `Circulo` | `sumar(int, int)` y `sumar(double, double)` |

La palabra polimorfismo, sin más detalle, casi siempre se refiere a la sobrescritura.

## 7. Leer y dibujar un diagrama de clases

Cada clase es un rectángulo con tres partes: nombre, atributos y métodos.

```mermaid
classDiagram
    class Vehiculo {
        #String placas
        +arrancar()
    }
    class Taxi {
        -String licencia
        +cobrar(double tarifa)
    }
    class Autobus {
        -int capacidad
        +subirPasajeros(int cantidad)
    }
    Vehiculo <|-- Taxi
    Vehiculo <|-- Autobus
```

| Relación | Se lee | Símbolo |
|---|---|---|
| Herencia | *es un* | Línea con triángulo vacío que apunta al padre |
| Asociación | *usa* o *conoce a* | Línea simple |
| Agregación | *tiene*, y la parte puede existir sola | Rombo vacío del lado del todo |
| Composición | *tiene*, y la parte desaparece con el todo | Rombo relleno del lado del todo |

El triángulo apunta de la hija al padre, no al revés. Un objeto se dibuja aparte, con su nombre y su clase subrayados: <ins>aura : Libro</ins>.

## 8. Cómo pasar de un problema a sus clases

1. Subraya los **sustantivos** del enunciado. Son candidatos a clases o atributos.
2. Subraya los **verbos**. Son candidatos a métodos.
3. Si un sustantivo tiene datos propios, es una clase. Si es solo un valor, es un atributo.
4. Busca características repetidas entre clases y pregúntate si pasan la prueba «es un».
5. Pregunta qué acción hacen todas, pero cada una a su manera. Ahí está el polimorfismo.

**Ejemplo:** *Un cliente compra productos electrónicos en línea y los paga con tarjeta o transferencia.*

| Pilar | Cómo aparece |
|---|---|
| Abstracción | Clases `Cliente`, `Producto`, `Pedido` y `Pago`, solo con los datos de la compra |
| Encapsulamiento | `Producto.existencias` es privado y solo cambia con `vender(cantidad)` |
| Herencia | `PagoTarjeta` y `PagoTransferencia` son un `Pago` |
| Polimorfismo | `pago.procesar()` se llama igual, pero cada tipo de pago lo resuelve distinto |

Los trabajos de la unidad aplican este proceso: [pedido en un restaurante](Trabajos/1.%20representacion-de-clases/README.md) y [tipos de archivo](Examenes/1.%20herencia/README.md).

## 9. Preguntas de repaso

**1. ¿Qué diferencia hay entre una clase y un objeto?**
La clase es la definición. El objeto es un ejemplar creado a partir de ella, con sus propios valores.

**2. ¿Para qué sirve declarar un atributo como `private`?**
Para que solo la clase pueda cambiarlo y así se respeten sus reglas.

**3. ¿Qué ve una subclase de los atributos privados de su padre?**
Existen en el objeto, pero no puede usarlos por su nombre. Necesita un getter o que sean `protected`.

**4. ¿Cómo se comprueba si dos clases deben relacionarse con herencia?**
Con la frase «es un». Si no suena correcta, probablemente es una asociación.

**5. ¿Qué condición necesita el polimorfismo por sobrescritura?**
Una superclase o interfaz común y al menos una subclase que redefina el método.

## 10. Preguntas tipo examen resueltas

**1.** Un programa tiene `Animal a = new Perro();` y ambas clases definen `hacerSonido()`. ¿Cuál se ejecuta con `a.hacerSonido()`?

- a) La de `Animal`, porque la variable es de tipo `Animal`
- b) La de `Perro`
- c) Las dos, primero la de `Animal`
- d) Ninguna, no compila

<details>
<summary>Ver respuesta</summary>

**b)** El tipo de la variable decide qué métodos se pueden llamar. El tipo del objeto decide cuál versión se ejecuta. Como el objeto es un `Perro`, se usa su versión.

</details>

**2.** ¿Qué pilar se rompe si cualquier clase puede escribir `alumno.promedio = 15`?

- a) Herencia
- b) Polimorfismo
- c) Encapsulamiento
- d) Abstracción

<details>
<summary>Ver respuesta</summary>

**c)** El atributo está expuesto. Con `private` y un método que valide el rango, el objeto nunca queda con un promedio imposible.

</details>

**3.** Se necesitan las clases `Perro`, `Gato` y `Pez`. Todos tienen nombre y edad, y todos comen. Solo el perro y el gato caminan. ¿Cómo se organizan?

<details>
<summary>Ver respuesta</summary>

1. Lo común a los tres va en la superclase `Animal`: `nombre`, `edad` y `comer()`.
2. `caminar()` no puede ir en `Animal`, porque el pez lo heredaría.
3. Se crea una clase intermedia, `AnimalTerrestre`, que hereda de `Animal` y agrega `caminar()`.
4. `Perro` y `Gato` heredan de `AnimalTerrestre`, y `Pez` hereda de `Animal`.

```mermaid
classDiagram
    class Animal {
        #String nombre
        #int edad
        +comer()
    }
    class AnimalTerrestre {
        +caminar()
    }
    Animal <|-- AnimalTerrestre
    Animal <|-- Pez
    AnimalTerrestre <|-- Perro
    AnimalTerrestre <|-- Gato
```

</details>

**4.** ¿Cuál es un ejemplo de sobrecarga?

- a) `Circulo` y `Cuadrado` redefinen `area()`
- b) Una clase tiene `buscar(int id)` y `buscar(String nombre)`
- c) Una clase tiene dos objetos con distinto nombre
- d) Un atributo es `protected`

<details>
<summary>Ver respuesta</summary>

**b)** Es el mismo nombre con parámetros distintos. La opción a) es sobrescritura.

</details>

## 11. Para profundizar

- [Conceptos de programación orientada a objetos](https://docs.oracle.com/javase/tutorial/java/concepts/index.html), tutorial oficial de Java
- [Control de acceso a los miembros de una clase](https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html)
- [Polimorfismo](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)
- [Unidad 2: fundamentos del lenguaje](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
