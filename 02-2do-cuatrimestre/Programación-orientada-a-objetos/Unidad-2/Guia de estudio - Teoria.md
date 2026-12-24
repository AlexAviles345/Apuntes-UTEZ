# Unidad 2 — Fundamentos del lenguaje Java

Antes de diseñar programas con muchas clases hace falta dominar las piezas del lenguaje: tipos de datos, decisiones, ciclos, métodos y las clases que ya vienen con Java.

## Tabla de Contenidos

1. [Entorno de desarrollo](#1-entorno-de-desarrollo)
2. [Estructura de un programa y palabras reservadas](#2-estructura-de-un-programa-y-palabras-reservadas)
3. [Tipos de datos, variables y constantes](#3-tipos-de-datos-variables-y-constantes)
4. [Leer datos del teclado](#4-leer-datos-del-teclado)
5. [Estructuras de decisión](#5-estructuras-de-decisión)
6. [Ciclos](#6-ciclos)
7. [Métodos](#7-métodos)
8. [Paquetes e import](#8-paquetes-e-import)
9. [Cadenas de caracteres](#9-cadenas-de-caracteres)
10. [Clase Math](#10-clase-math)
11. [Números aleatorios](#11-números-aleatorios)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Preguntas tipo examen resueltas](#13-preguntas-tipo-examen-resueltas)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Entorno de desarrollo

```mermaid
flowchart LR
    A[Programa.java] -->|javac| B[Programa.class]
    B -->|java| C[JVM]
    C --> D[Windows, Linux o macOS]
```

`javac` traduce el código a **bytecode**, un formato que no depende del sistema operativo. La **JVM** lo ejecuta en cada equipo.

| Sigla | Qué es | Para qué se usa |
|---|---|---|
| JVM | Máquina virtual de Java | Ejecuta el bytecode |
| JRE | JVM más las bibliotecas | Usar programas de Java |
| JDK | JRE más compilador y herramientas | Desarrollar en Java |

Un **IDE**, como NetBeans, IntelliJ IDEA o Eclipse, reúne editor, compilador y depurador. Los proyectos de estos IDE suelen usar una de estas organizaciones:

| | Ant | Maven |
|---|---|---|
| Archivo principal | `build.xml` | `pom.xml` |
| Código | `src/paquete/Clase.java` | `src/main/java/paquete/Clase.java` |
| Bibliotecas | Se agregan a mano como `.jar` | Se declaran en el `pom.xml` y se descargan solas |

## 2. Estructura de un programa y palabras reservadas

```java
package ejemplo;                      // 1. Paquete al que pertenece

import java.util.Scanner;             // 2. Clases de otros paquetes

public class Saludo {                 // 3. Clase, en un archivo Saludo.java

    public static void main(String[] args) {   // 4. Punto de inicio
        System.out.println("Hola");            // 5. Instrucción
    }
}
```

En `public static void main(String[] args)`:

- `public`: la JVM puede llamarlo desde fuera de la clase.
- `static`: se ejecuta sin crear un objeto.
- `void`: no devuelve un valor.
- `String[] args`: recibe los argumentos de la línea de comandos.

Las **palabras reservadas** tienen un significado fijo y no sirven como nombre de variable:

| Grupo | Palabras |
|---|---|
| Tipos | `boolean`, `byte`, `char`, `short`, `int`, `long`, `float`, `double`, `void` |
| Decisiones y ciclos | `if`, `else`, `switch`, `case`, `default`, `for`, `while`, `do`, `break`, `continue` |
| Clases y objetos | `class`, `interface`, `enum`, `extends`, `implements`, `new`, `this`, `super`, `abstract`, `final`, `static`, `instanceof` |
| Acceso | `public`, `protected`, `private` |
| Errores | `try`, `catch`, `finally`, `throw`, `throws` |
| Otras | `package`, `import`, `return` |

`goto` y `const` también están reservadas, aunque Java no las usa. `String` no es una palabra reservada, es una clase.

**Convenciones de nombres:** `PrecioFinal` para clases, `precioFinal` para variables y métodos, y `PRECIO_MAXIMO` para constantes.

## 3. Tipos de datos, variables y constantes

| Tipo | Guarda | Rango o precisión |
|---|---|---|
| `int` | Enteros | De -2 147 483 648 a 2 147 483 647 |
| `long` | Enteros grandes | Hasta unos 9.2 × 10¹⁸. Se escribe `5000000000L` |
| `double` | Decimales | 15 a 16 cifras significativas |
| `float` | Decimales con menos precisión | 6 a 7 cifras. Se escribe `3.5f` |
| `char` | Un carácter | `'A'`, entre comillas simples |
| `boolean` | `true` o `false` | |
| `String` | Texto. No es primitivo, es una clase | `"Hola"`, entre comillas dobles |

Una **variable** puede cambiar. Una **constante** se declara con `final` y solo recibe un valor:

```java
int alumnos = 30;
final double IVA = 0.16;
```

**Tres errores frecuentes con números:**

```java
public class Numericos {
    public static void main(String[] args) {
        // 1. División entera: entre dos int se pierden los decimales
        System.out.println(7 / 2);            // 3
        System.out.println(7 / 2.0);          // 3.5
        System.out.println((double) 7 / 2);   // 3.5

        // 2. Desbordamiento: al pasar el límite, vuelve a empezar desde los negativos
        System.out.println(Integer.MAX_VALUE + 1);   // -2147483648

        // 3. Los decimales son aproximados
        System.out.println(0.1 + 0.2);        // 0.30000000000000004
    }
}
```

El primero ocurre en [Ecuaciones y números](Trabajos/5.%20ecuaciones-y-numeros/README.md) y el segundo en [Factorial](Trabajos/3.%20ciclos/README.md).

**Dividir entre cero.** Con enteros lanza `ArithmeticException`. Con `double` no hay error: el resultado es `Infinity`, o `NaN` si es 0.0 entre 0.0.

## 4. Leer datos del teclado

`Scanner` lee lo que escribe el usuario:

| Método | Lee |
|---|---|
| `nextInt()` | Un entero |
| `nextDouble()` | Un decimal |
| `next()` | Una palabra, hasta el primer espacio |
| `nextLine()` | Toda la línea |
| `hasNextInt()` | Nada. Responde si lo siguiente es un entero |

**El salto de línea pendiente.** `nextInt()` toma el número, pero deja el Enter sin leer. Si después se llama a `nextLine()`, este encuentra ese Enter y devuelve un texto vacío. Se resuelve con un `nextLine()` extra:

```java
int edad = leer.nextInt();
leer.nextLine();                  // Consume el Enter
String nombre = leer.nextLine();
```

**Validar la entrada.** Si se espera un número y llega una letra, `nextInt()` lanza `InputMismatchException`. Este ciclo pregunta hasta recibir un dato correcto:

```java
int edad;
while (true) {
    System.out.print("Edad: ");
    if (leer.hasNextInt()) {
        edad = leer.nextInt();
        if (edad > 0) break;
    } else {
        leer.next();              // Descarta lo que no es un número
    }
    System.out.println("Escribe un entero mayor que cero");
}
```

Usa un solo `Scanner` para todo el programa. Varios `Scanner` sobre el teclado pueden quitarse datos entre sí.

## 5. Estructuras de decisión

**`if` y `else`.** Se revisan en orden y solo se ejecuta el primer bloque que se cumpla:

```java
if (imc < 18.5) {
    categoria = "Peso bajo";
} else if (imc < 25) {
    categoria = "Peso normal";
} else {
    categoria = "Sobrepeso u obesidad";
}
```

**Operador ternario.** Elige entre dos valores en una línea: `condición ? siVerdadero : siFalso`.

```java
String resultado = nota < 7 ? "Reprobado" : "Aprobado";
```

**`switch`.** Compara una variable con valores exactos:

```java
switch (figura) {
    case 1:
        System.out.println("Cuadrado");
        break;
    case 2:
        System.out.println("Rectángulo");
        break;
    default:
        System.out.println("Opción incorrecta");
}
```

Sin `break`, la ejecución continúa con el siguiente caso aunque no coincida. Es el error que tiene el rectángulo de [Primeros programas](Trabajos/1.%20primeros-programas/README.md). Desde Java 14 existe una forma que no lo necesita: `case 1 -> System.out.println("Cuadrado");`.

| Usa | Cuando |
|---|---|
| `if` | Hay rangos o condiciones combinadas |
| `switch` | Se compara una variable con varios valores exactos |
| Ternario | Se elige entre dos valores cortos |

**Operadores lógicos.** `&&` exige que se cumplan las dos condiciones, `||` pide al menos una y `!` invierte. Los dos primeros no evalúan la segunda parte si la primera ya decide el resultado.

## 6. Ciclos

| Ciclo | Cuándo usarlo | Mínimo de vueltas |
|---|---|---|
| `for` | Se conoce el número de repeticiones | 0 |
| `while` | Se repite mientras algo se cumpla | 0 |
| `do-while` | Hay que hacerlo al menos una vez, como mostrar un menú | 1 |

```java
for (int i = 1; i <= 3; i++) {
    System.out.print(i + " ");        // 1 2 3
}

int n = 100;
int divisiones = 0;
while (n > 1) {
    n = n / 2;
    divisiones++;                     // Termina en 6
}

int opcion;
do {
    System.out.print("1. Seguir  2. Salir: ");
    opcion = leer.nextInt();
} while (opcion != 2);
```

- `break` termina el ciclo y `continue` salta a la siguiente vuelta.
- Un **contador** aumenta de uno en uno y empieza en 0.
- Un **acumulador** de suma empieza en 0 y uno de producto en 1.
- Si la condición nunca deja de cumplirse, el ciclo es infinito. Revisa que algo dentro del ciclo la cambie.

## 7. Métodos

Un **método** es un bloque con nombre que se puede usar varias veces. En otros lenguajes se le llama función.

```java
modificador tipoDeRetorno nombre(tipo parametro1, tipo parametro2) {
    return valor;
}
```

```java
public class Calculadora {

    // De instancia: necesita un objeto
    public int sumar(int a, int b) {
        return a + b;
    }

    // Estático: pertenece a la clase
    public static double promedio(int a, int b) {
        return (a + b) / 2.0;
    }

    // Sobrecarga: mismo nombre, distintos parámetros
    public double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculadora c = new Calculadora();
        System.out.println(c.sumar(2, 3));              // 5
        System.out.println(c.sumar(2.5, 3));            // 5.5
        System.out.println(Calculadora.promedio(7, 8)); // 7.5
    }
}
```

| | Método de instancia | Método estático |
|---|---|---|
| Se llama con | `objeto.metodo()` | `Clase.metodo()` |
| Puede usar atributos del objeto | Sí | No |
| Ejemplo de Java | `frase.length()` | `Math.sqrt(9)` |

**Alcance.** Una variable declarada dentro de un método solo existe ahí. Para usarla en otro hay que enviarla como parámetro o declararla en la clase. Es la causa de que [Historia](Trabajos/2.%20condicionales-y-metodos/README.md) no compile.

**Sobrecarga.** Los métodos deben diferir en sus parámetros. Cambiar solo el tipo de retorno no basta y produce un error de compilación.

## 8. Paquetes e import

Un **paquete** es una carpeta de clases relacionadas. Organiza el código y evita choques entre clases con el mismo nombre.

```java
package tienda.ventas;            // Archivo tienda/ventas/Ticket.java

import java.util.Scanner;         // Una clase
import java.time.*;               // Todas las clases de un paquete
import tienda.inventario.Producto; // Una clase propia
```

- `package` va en la primera línea de código y coincide con la ruta de carpetas.
- `import` evita escribir el nombre completo, `java.util.Scanner`, cada vez.
- `java.lang` se importa solo. Por eso `String`, `Math` y `System` no necesitan `import`.
- El asterisco no incluye los subpaquetes.

## 9. Cadenas de caracteres

Una cadena es una secuencia de caracteres numerados desde 0:

| Carácter | J | a | v | a |
|---|---|---|---|---|
| Posición | 0 | 1 | 2 | 3 |

```java
public class Cadenas {
    public static void main(String[] args) {
        String s = "Hoy es un buen día";
        System.out.println(s.length());                 // 18
        System.out.println(s.charAt(0));                // H
        System.out.println(s.substring(4, 6));          // es
        System.out.println(s.substring(10));            // buen día
        System.out.println(s.indexOf("buen"));          // 10
        System.out.println(s.indexOf("u", 9));          // 11, busca desde la posición 9
        System.out.println(s.indexOf("noche"));         // -1, no está
        System.out.println(s.contains("día"));          // true
        System.out.println(s.toUpperCase());            // HOY ES UN BUEN DÍA
        System.out.println(s.replace(' ', '-'));        // Hoy-es-un-buen-día
        System.out.println(s.split(" ").length);        // 5 palabras
        System.out.println("hola".equals("Hola"));      // false
        System.out.println("hola".equalsIgnoreCase("Hola")); // true
    }
}
```

- `substring(inicio, fin)` incluye el inicio y **excluye** el fin. `substring(4, 6)` toma las posiciones 4 y 5.
- **Compara el contenido con `equals`, no con `==`.** El operador `==` pregunta si las dos variables apuntan al mismo objeto, no si dicen lo mismo.
- **Los `String` son inmutables.** `s.toUpperCase()` devuelve una cadena nueva y no cambia `s`. Hay que guardar el resultado: `s = s.toUpperCase();`.
- Para construir un texto por partes dentro de un ciclo conviene `StringBuilder`.

Se practica en [Cadenas de caracteres](Trabajos/4.%20cadenas/README.md).

## 10. Clase Math

Reúne funciones matemáticas. Todas son estáticas, así que se usan sin crear un objeto.

| Método | Resultado | Ejemplo |
|---|---|---|
| `Math.pow(x, y)` | x elevado a y | `pow(2, 3)` → 8.0 |
| `Math.sqrt(x)` | Raíz cuadrada | `sqrt(16)` → 4.0 |
| `Math.abs(x)` | Valor absoluto | `abs(-5)` → 5 |
| `Math.max(x, y)`, `Math.min(x, y)` | El mayor o el menor | `max(3, 7)` → 7 |
| `Math.round(x)` | Entero más cercano | `round(2.5)` → 3 |
| `Math.ceil(x)` | Redondea hacia arriba | `ceil(2.1)` → 3.0 |
| `Math.floor(x)` | Redondea hacia abajo | `floor(2.9)` → 2.0 |
| `Math.exp(x)`, `Math.log(x)` | e elevado a x y logaritmo natural | `log(Math.E)` → 1.0 |
| `Math.sin(x)`, `cos`, `tan` | Funciones trigonométricas, en radianes | `sin(Math.PI / 2)` → 1.0 |
| `Math.toRadians(x)`, `toDegrees` | Convierte grados y radianes | `toRadians(180)` → 3.14159… |

También incluye las constantes `Math.PI` y `Math.E`.

La raíz cuadrada de un negativo es `NaN`. Se detecta con `Double.isNaN(x)`, porque `NaN == NaN` siempre es falso.

## 11. Números aleatorios

```java
import java.util.Random;

Random random = new Random();
```

| Llamada | Devuelve |
|---|---|
| `random.nextInt()` | Cualquier `int`, positivo o negativo |
| `random.nextInt(10)` | De 0 a 9 |
| `random.nextInt(10) + 1` | De 1 a 10 |
| `random.nextInt(5, 11)` | De 5 a 10, desde Java 17 |
| `random.nextDouble()` | De 0.0 a menos de 1.0 |

El límite superior **nunca se incluye**. Para un rango cualquiera se usa esta fórmula:

```java
int valor = random.nextInt(maximo - minimo + 1) + minimo;
```

Para un dado, de 1 a 6: `random.nextInt(6 - 1 + 1) + 1`, es decir, `nextInt(6) + 1`. Escribir `nextInt(99) + 1` para obtener de 1 a 100 deja fuera el 100, como pasa en el [juego de adivinar](Trabajos/3.%20ciclos/README.md).

## 12. Preguntas de repaso

**1. ¿Cuánto vale `7 / 2` en Java?**
3, porque los dos son enteros. Con `7 / 2.0` el resultado es 3.5.

**2. ¿Qué pasa si falta un `break` en un `switch`?**
Se ejecutan también las instrucciones de los casos siguientes, hasta encontrar un `break` o el final.

**3. ¿Por qué `main` es estático?**
Porque la JVM lo llama antes de que exista algún objeto de la clase.

**4. ¿Cómo se comparan dos cadenas?**
Con `equals`, o con `equalsIgnoreCase` para no distinguir mayúsculas.

**5. ¿Qué ciclo conviene para un menú?**
`do-while`, porque el menú debe mostrarse al menos una vez.

**6. ¿Qué diferencia hay entre parámetro y argumento?**
El parámetro es la variable en la definición del método. El argumento es el valor que se envía al llamarlo.

## 13. Preguntas tipo examen resueltas

**1.** ¿Qué imprime `System.out.println("Java".substring(1, 3));`?

- a) `Ja`
- b) `av`
- c) `ava`
- d) `va`

<details>
<summary>Ver respuesta</summary>

**b)** Las posiciones son J=0, a=1, v=2, a=3. Se incluye la 1 y se excluye la 3, así que quedan las posiciones 1 y 2: `av`.

</details>

**2.** ¿Cuánto vale `x` al terminar?

```java
int x = 0;
for (int i = 0; i < 5; i++) {
    if (i == 2) continue;
    x += i;
}
```

- a) 10
- b) 8
- c) 1
- d) 7

<details>
<summary>Ver respuesta</summary>

**b)** `continue` salta la suma cuando `i` vale 2. Se suman 0 + 1 + 3 + 4 = 8. Con `break` en su lugar, el resultado sería 1.

</details>

**3.** ¿Qué valores puede dar `random.nextInt(20) + 5`?

- a) De 5 a 20
- b) De 5 a 25
- c) De 5 a 24
- d) De 0 a 25

<details>
<summary>Ver respuesta</summary>

**c)** `nextInt(20)` da de 0 a 19. Al sumar 5 queda de 5 a 24.

</details>

**4.** ¿Cuáles de estos métodos pueden estar en la misma clase?

```java
int calcular(int a)
int calcular(double a)
double calcular(int a)
```

<details>
<summary>Ver respuesta</summary>

El primero y el segundo, porque cambia el tipo del parámetro. El tercero no puede convivir con el primero: solo cambia el tipo de retorno, y Java no sabría cuál usar en `calcular(5)`.

</details>

**5.** ¿Qué imprime este código?

```java
String s = "hola";
s.toUpperCase();
System.out.println(s);
```

<details>
<summary>Ver respuesta</summary>

`hola`. `toUpperCase()` devuelve una cadena nueva que no se guardó. Para cambiar `s` se escribe `s = s.toUpperCase();`.

</details>

**6.** Escribe un programa que pida 10 números, calcule el promedio y diga cuántos lo superan.

<details>
<summary>Ver respuesta</summary>

El promedio se conoce hasta tener todos los números, así que hay que guardarlos y recorrerlos dos veces.

```java
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = leer.nextDouble();
            suma += numeros[i];
        }

        double promedio = suma / numeros.length;
        int mayores = 0;
        for (double n : numeros) {
            if (n > promedio) {
                mayores++;
            }
        }
        System.out.println("Promedio: " + promedio);
        System.out.println("Por encima del promedio: " + mayores);
    }
}
```

Con los números del 1 al 10, el promedio es 5.5 y 5 números lo superan.

</details>

## 14. Para profundizar

- [Fundamentos del lenguaje](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/index.html), tutorial oficial de Java
- [Clase String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html), documentación de sus métodos
- [Clase Math](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
- [Clase Random](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Random.html)
- [Unidad 3: clases, colecciones e interfaces gráficas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)
