# Unidad 3 — Lenguaje Java, ciclos y arreglos

La unidad empieza por lo que ocurre cuando se ejecuta un programa de Java. Después agrega las herramientas que permiten trabajar con muchos datos: objetos, ciclos, arreglos y métodos. Termina con JavaScript en una página web.

## Tabla de Contenidos

1. [Lenguajes de alto y bajo nivel](#1-lenguajes-de-alto-y-bajo-nivel)
2. [Cómo se ejecuta un programa de Java](#2-cómo-se-ejecuta-un-programa-de-java)
3. [Partes de un programa](#3-partes-de-un-programa)
4. [Qué aporta un IDE](#4-qué-aporta-un-ide)
5. [Programación orientada a objetos](#5-programación-orientada-a-objetos)
6. [Contadores, acumuladores e incrementos](#6-contadores-acumuladores-e-incrementos)
7. [Ciclos](#7-ciclos)
8. [Arreglos y matrices](#8-arreglos-y-matrices)
9. [Métodos](#9-métodos)
10. [JavaScript en una página web](#10-javascript-en-una-página-web)
11. [Preguntas de repaso](#11-preguntas-de-repaso)

## 1. Lenguajes de alto y bajo nivel

El nivel indica qué tan cerca está un lenguaje de las instrucciones del procesador.

| Nivel | Características | Dónde se usa | Ejemplos |
|---|---|---|---|
| Bajo | Depende de cada procesador y controla sus registros y memoria | Arranque y partes críticas de un sistema operativo, controladores | Lenguaje máquina, ensamblador |
| Alto | Se acerca al lenguaje humano y sirve en distintas computadoras | Aplicaciones, páginas web, videojuegos | Fortran, Java, Python, JavaScript |

Las primeras computadoras se programaban con interruptores, cables y tarjetas. El ensamblador cambió esos números por nombres cortos de instrucciones. Fortran, publicado por IBM en 1957, fue de los primeros lenguajes de alto nivel de uso amplio.

## 2. Cómo se ejecuta un programa de Java

```mermaid
flowchart LR
    A["Programa.java"] -->|javac| B["Programa.class<br/>bytecode"]
    B -->|java| C["JVM"]
    C --> D["Instrucciones<br/>del procesador"]
```

1. `javac` revisa el código y lo convierte en **bytecode**, que se guarda en un archivo `.class`.
2. La **JVM**, o máquina virtual de Java, carga ese bytecode y lo ejecuta.
3. El compilador **JIT** (Just In Time) detecta las partes que más se usan y las traduce a instrucciones del procesador mientras el programa corre.

El mismo `.class` funciona en Windows, Linux o macOS, porque cada sistema tiene su propia JVM. Java combina compilación e interpretación, así que llamarlo solo «compilado» o solo «interpretado» deja fuera la mitad del proceso.

| Sigla | Qué es |
|---|---|
| JVM | Ejecuta el bytecode |
| JRE | La JVM y las bibliotecas para ejecutar programas |
| JDK | Todo lo anterior y las herramientas para desarrollar, como `javac` y `jar` |

### Desde la terminal

```bash
javac Saludo.java     # Crea Saludo.class
java Saludo           # Ejecuta la clase, sin escribir .class
```

Los textos que se escriben después del nombre llegan al programa en `args`:

```bash
java Saludo Ana Luis
```

El compilador encuentra errores de sintaxis y de tipos antes de ejecutar. No encuentra errores de lógica, como una resta donde debía ir una suma. Hay una práctica completa en [Compilación e IDE de Java](Trabajos/1.%20compilacion-e-ides/README.md).

### Empaquetar en un JAR

Un **JAR** reúne las clases y recursos de un programa en un solo archivo:

```bash
jar cfe saludo.jar Saludo Saludo.class
java -jar saludo.jar
```

`c` crea el archivo, `f` indica su nombre y `e` señala la clase que tiene el `main`. Un **WAR** cumple una función similar para las aplicaciones web que se instalan en un servidor como Tomcat.

## 3. Partes de un programa

```java
public class Saludo {                          // Clase
    public static void main(String[] args) {   // Punto de entrada
        System.out.println("Hola");            // Sentencia
    }
}
```

- **Clase.** Una clase `public` debe llamarse igual que su archivo.
- **Método `main`.** Es donde la JVM comienza a ejecutar.
- **Sentencia.** Una instrucción completa. Casi todas terminan con `;`.
- **Comentario.** Texto que el compilador ignora. `//` ocupa una línea y `/* */` puede ocupar varias.
- **Espacios y líneas en blanco.** El compilador ignora los que sobran entre instrucciones. Sirven para ordenar el código.

En `System.out.println`, `System` es una clase de Java, `out` es el objeto que representa la salida de la consola y `println` es el método que escribe y salta de línea.

## 4. Qué aporta un IDE

Un **IDE**, o entorno de desarrollo integrado, reúne en un programa el editor, el compilador y las herramientas para encontrar errores.

| Función | Para qué sirve |
|---|---|
| Resaltado de sintaxis | Distinguir palabras reservadas, textos y variables |
| Autocompletado | Escribir menos y conocer los métodos disponibles |
| Ejecución integrada | Compilar y ejecutar con un botón |
| Depurador | Detener el programa en una línea y ver el valor de las variables |
| Refactorización | Cambiar un nombre en todos los lugares donde se usa |

El depurador es el que más conviene aprender pronto. Evita llenar el código de `println` para averiguar qué valor tiene una variable.

## 5. Programación orientada a objetos

En la programación **procedimental**, el programa es una serie de instrucciones agrupadas en funciones, y los datos se guardan aparte. En la programación **orientada a objetos**, se organiza en objetos que reúnen datos y comportamiento.

| Concepto | Significado | En el proyecto POO |
|---|---|---|
| Clase | Plantilla que describe un tipo de objeto | `Animal` |
| Objeto | Una entidad creada a partir de una clase | `new Dog("Balto", 7, "Pastor aleman")` |
| Atributo | Dato que guarda el objeto | `name`, `age` |
| Método | Acción que puede realizar | `eat()`, `makeSound()` |
| Constructor | Prepara el objeto al crearlo | `Animal(String name, int age)` |

La clase es como la receta y el objeto es el platillo. De una misma receta salen muchos platillos independientes.

La programación orientada a objetos se apoya en cuatro ideas:

- **Abstracción.** La clase incluye solo lo que el programa necesita. `Animal` guarda el nombre y la edad, y deja fuera todo lo demás que se podría decir de un animal.
- **Encapsulamiento.** Los atributos son `private` y se consultan con métodos como `getName()`. La clase decide qué se puede ver o cambiar.
- **Herencia.** `Dog extends Animal` recibe lo que ya sabe hacer `Animal` y agrega lo propio. `super(name, age)` llama al constructor de la clase padre.
- **Polimorfismo.** `Dog` y `Cat` redefinen `makeSound()`. La misma llamada produce un resultado distinto según el objeto.

`@Override` le pide al compilador que confirme que el método existe en la clase padre. Si el nombre está mal escrito, avisa. El ejemplo está en [Introducción a POO](Trabajos/2.%20introduccion-a-poo/README.md).

## 6. Contadores, acumuladores e incrementos

| Variable | Qué hace | Ejemplo |
|---|---|---|
| Contador | Aumenta una cantidad fija, casi siempre 1 | `contador++` |
| Acumulador | Suma un valor distinto en cada vuelta | `total += precio` |

Ambos necesitan un valor inicial, normalmente `0`. Un acumulador de multiplicaciones empieza en `1`, porque multiplicar por 0 anularía todo.

`++` suma 1 y `--` resta 1. La posición importa cuando el valor se usa en la misma línea:

| Expresión | Orden |
|---|---|
| `x++` | Usa el valor actual y después suma |
| `++x` | Suma primero y usa el valor nuevo |

```java
int x = 10;
System.out.println(x++);   // 10, y x queda en 11
System.out.println(++x);   // 12
```

Solo en una línea, `x++;` y `++x;` hacen lo mismo.

## 7. Ciclos

| Ciclo | Cuándo usarlo | Mínimo de repeticiones |
|---|---|---|
| `for` | Se conoce el número de vueltas | 0 |
| `while` | Se repite mientras se cumpla algo que puede ser falso desde el inicio | 0 |
| `do-while` | El bloque debe ejecutarse al menos una vez, como un menú | 1 |

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}

int n = 1;
while (n <= 5) {
    System.out.println(n);
    n++;
}

int opcion;
do {
    opcion = leer.nextInt();
} while (opcion != 0);
```

Un `while` cuya condición nunca cambia es un ciclo infinito. Conviene revisar que algo dentro del bloque acerque la condición a su final.

- `break` termina el ciclo.
- `continue` salta a la siguiente vuelta.

### Ciclos anidados

Un ciclo dentro de otro recorre filas y columnas. Por cada vuelta del ciclo exterior, el interior se ejecuta completo:

```java
for (int fila = 0; fila < 3; fila++) {
    for (int columna = 0; columna <= fila; columna++) {
        System.out.print("*");
    }
    System.out.println();
}
```

```text
*
**
***
```

## 8. Arreglos y matrices

Un arreglo guarda varios valores del mismo tipo. Su tamaño se define al crearlo y no cambia.

```java
double[] precios = { 18, 18, 20, 16, 17 };
String[] nombres = new String[5];
```

Las posiciones empiezan en 0. En un arreglo de 5 elementos, la última es la 4. Usar la 5 lanza `ArrayIndexOutOfBoundsException`. Por eso la condición habitual es `i < arreglo.length`.

`System.out.println(nombres)` no muestra el contenido, sino algo como `[Ljava.lang.String;@7ea37dbf`. Para verlo se usa `Arrays.toString(nombres)`.

Una **matriz** es un arreglo de arreglos. El primer índice es la fila y el segundo la columna:

```java
int[][] matriz = new int[3][4];     // 3 filas y 4 columnas
matriz[0][2] = 7;
```

`matriz.length` da el número de filas y `matriz[i].length` el de columnas de la fila `i`.

### Ordenamiento burbuja

Compara cada elemento con el siguiente y los intercambia si están en desorden. En cada vuelta, el mayor de los restantes llega a su lugar:

| Momento | Arreglo |
|---|---|
| Inicio | 5 3 8 1 3 |
| Vuelta 1 | 3 5 1 3 **8** |
| Vuelta 2 | 3 1 3 **5 8** |
| Vuelta 3 | 1 3 **3 5 8** |

Es fácil de entender, pero lento con muchos datos. En un programa real se usa `Arrays.sort(arreglo)`.

## 9. Métodos

Un método le pone nombre a una tarea y permite reutilizarla:

```java
public static int sumar(int a, int b) {
    return a + b;
}
```

| Parte | Significado |
|---|---|
| `int` | Tipo del valor que devuelve. `void` si no devuelve nada |
| `sumar` | Nombre, normalmente un verbo |
| `int a, int b` | Parámetros que recibe |
| `return` | Entrega el resultado y termina el método |

Si un bloque se repite o necesita un comentario para explicar qué hace, suele ser buen candidato a método. [Suma de matrices](Trabajos/5.%20arreglos-y-matrices/README.md) usa tres.

## 10. JavaScript en una página web

Java y JavaScript son lenguajes distintos, aunque sus nombres se parezcan. JavaScript se ejecuta en el navegador y puede modificar la página.

El navegador representa el HTML como un árbol de objetos llamado **DOM**. JavaScript busca un elemento y lee o cambia su contenido:

```javascript
const texto = document.getElementById("dato1").value;
document.getElementById("demo").textContent = "Escribiste: " + texto;
```

- **Los campos devuelven texto.** `"3" + "5"` es `"35"`. Hay que convertirlos con `Number(texto)`.
- **`NaN`** significa que el valor no es un número. Se detecta con `Number.isNaN(valor)`.
- **`textContent`** inserta texto. `innerHTML` interpreta etiquetas, así que es riesgoso con datos que vienen de fuera.

`fetch` pide datos a un servidor. La respuesta tarda, por eso se usa `await` o `.then()` para continuar cuando llega:

```javascript
const respuesta = await fetch(url);
if (!respuesta.ok) {
    throw new Error("Error " + respuesta.status);
}
const datos = await respuesta.json();
```

Los ejercicios están en [JavaScript en el navegador](Trabajos/6.%20javascript/README.md).

## 11. Preguntas de repaso

**1. ¿Qué contiene un archivo `.class`?**
Bytecode, el resultado de compilar un `.java`.

**2. ¿Qué diferencia hay entre una clase y un objeto?**
La clase es la plantilla. El objeto es una entidad concreta creada con ella.

**3. ¿Qué imprime `int x = 5; System.out.println(x++ + " " + x);`?**
`5 6`. Primero usa el 5, después incrementa y al final lee el valor nuevo.

**4. ¿Qué ciclo conviene para mostrar un menú?**
`do-while`, porque el menú debe aparecer al menos una vez.

**5. ¿Cuál es la última posición de un arreglo de 10 elementos?**
La 9.

**6. ¿Para qué sirve `@Override`?**
Para que el compilador confirme que el método redefine uno de la clase padre.

**7. ¿Por qué `"3" + "5"` da `"35"` en JavaScript?**
Porque son textos y `+` los une. Antes hay que convertirlos a número.

## Para profundizar

- [Comando javac](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html) y [comando jar](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jar.html)
- [Conceptos de orientación a objetos](https://docs.oracle.com/javase/tutorial/java/concepts/index.html)
- [Control de flujo](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/flow.html) y [arreglos](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [Uso de Fetch](https://developer.mozilla.org/es/docs/Web/API/Fetch_API/Using_Fetch)
