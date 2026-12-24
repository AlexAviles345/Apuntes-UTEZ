# Unidad 1 — Algoritmos, variables y tipos de datos

Antes de escribir código hay que saber qué datos entran, qué se hace con ellos y qué debe salir. Esta guía recorre ese camino con un mismo ejemplo, la suma de dos números, y después explica cómo guarda Java los datos.

## Tabla de Contenidos

1. [El recorrido de los datos](#1-el-recorrido-de-los-datos)
2. [Algoritmo, pseudocódigo y diagrama de flujo](#2-algoritmo-pseudocódigo-y-diagrama-de-flujo)
3. [Variables y constantes](#3-variables-y-constantes)
4. [Tipos de datos en Java](#4-tipos-de-datos-en-java)
5. [Errores comunes con los números](#5-errores-comunes-con-los-números)
6. [Identificadores](#6-identificadores)
7. [Tipado estático y dinámico](#7-tipado-estático-y-dinámico)
8. [Preguntas de repaso](#8-preguntas-de-repaso)

## 1. El recorrido de los datos

Casi cualquier programa se puede describir con cuatro pasos:

| Paso | Qué ocurre | En la suma de dos números |
|---|---|---|
| Entrada | El programa recibe datos del teclado, un archivo o la red | Se leen los dos números |
| Proceso | Se calculan, comparan o transforman los datos | Se suman |
| Almacenamiento | El resultado se guarda para usarlo después | Se guarda en `resultado` |
| Salida | El resultado se muestra o se envía a otro lugar | Se imprime en la consola |

El almacenamiento puede ser temporal o permanente. Una variable vive en memoria y se pierde al terminar el programa. Un archivo o una base de datos conserva la información.

Separar estos pasos ayuda a encontrar errores. Si el resultado es incorrecto, se puede revisar primero si la entrada llegó bien y después si el cálculo es el adecuado.

## 2. Algoritmo, pseudocódigo y diagrama de flujo

Un **algoritmo** es una secuencia finita y ordenada de pasos que resuelve un problema. El pseudocódigo y el diagrama de flujo son dos formas de representarlo. El algoritmo es la idea, y se puede escribir en cualquiera de ellas o en un lenguaje de programación.

### En pasos

1. Pedir el primer número.
2. Pedir el segundo número.
3. Sumarlos y guardar el resultado.
4. Mostrar el resultado.

### En pseudocódigo

El **pseudocódigo** describe los pasos con palabras cercanas al lenguaje natural y con estructuras de programación. No tiene una sintaxis universal. PSeInt usa la suya para poder ejecutarlo.

```text
Escribir "Ingrese el primer numero:";
Leer num1;
Escribir "Ingrese el segundo numero:";
Leer num2;

resultado <- num1 + num2;

Escribir "Resultado: ", resultado;
```

### En diagrama de flujo

```mermaid
flowchart TD
    A([Inicio]) --> B[/Leer num1/]
    B --> C[/Leer num2/]
    C --> D[resultado ← num1 + num2]
    D --> E[/Mostrar resultado/]
    E --> F([Fin])
```

| Símbolo | Nombre | Uso |
|---|---|---|
| Óvalo | Inicio o fin | Marca dónde empieza y dónde termina |
| Flecha | Línea de flujo | Indica cuál es el siguiente paso |
| Paralelogramo | Entrada o salida | Lee o muestra datos |
| Rectángulo | Proceso | Hace un cálculo o una asignación |
| Rombo | Decisión | Evalúa una condición y elige un camino |

El mismo algoritmo en PSeInt y en Java está en [Suma de números](Apuntes/1.%20suma-de-numeros/README.md). El rombo se usa en [Pseudocódigo en PSeInt](Trabajos/1.%20pseudocodigo/README.md), donde el programa repite la captura según una condición.

## 3. Variables y constantes

Una **variable** es un espacio con nombre cuyo valor puede cambiar durante la ejecución. Una **constante** recibe un valor y ya no cambia. En Java se declara con `final`:

```java
int edad = 18;
edad = 19;                  // Correcto

final double PI = 3.1416;
PI = 3.14;                  // Error de compilación
```

Declarar una constante evita modificar por accidente un valor que debe ser fijo. También le da un nombre: `PI * radio` se entiende mejor que `3.1416 * radio`. Se usa en [Área del círculo](Trabajos/2.%20areas-y-promedio/README.md).

### Dónde existe una variable

En Java se distinguen por el lugar donde se declaran:

| Variable | Dónde se declara | Quién puede usarla |
|---|---|---|
| Local | Dentro de un método o bloque | Solo ese método o bloque |
| De instancia | En la clase, sin `static` | Cada objeto tiene la suya |
| De clase | En la clase, con `static` | Se comparte entre todos los objetos |

A veces se llama **global** a una variable de clase, porque varios métodos pueden usarla. Java no tiene variables globales fuera de una clase.

## 4. Tipos de datos en Java

El tipo indica qué valores admite una variable y qué operaciones se pueden hacer con ella. Java tiene ocho tipos primitivos:

| Tipo | Guarda | Tamaño | Rango |
|---|---|---|---|
| `byte` | Entero | 8 bits | -128 a 127 |
| `short` | Entero | 16 bits | -32,768 a 32,767 |
| `int` | Entero | 32 bits | -2,147,483,648 a 2,147,483,647 |
| `long` | Entero | 64 bits | Aproximadamente ±9.2 × 10¹⁸ |
| `float` | Decimal | 32 bits | Alrededor de 7 dígitos de precisión |
| `double` | Decimal | 64 bits | Alrededor de 15 dígitos de precisión |
| `char` | Un carácter | 16 bits | `'\u0000'` a `'\uffff'` |
| `boolean` | Lógico | No definido por el lenguaje | `true` o `false` |

Para empezar, conviene usar `int` para enteros y `double` para decimales. Un literal `long` lleva `L` al final y uno `float` lleva `f`:

```java
long poblacion = 8000000000L;
float temperatura = 36.5f;
```

`String` guarda texto, pero no es un tipo primitivo. Es una clase, y por eso tiene métodos como `length()` o `charAt()`. Un `char` se escribe con comillas simples (`'A'`) y un `String` con comillas dobles (`"A"`).

### Valores iniciales

Los atributos de una clase y los elementos de un arreglo reciben un valor predeterminado: `0`, `0.0`, `false`, `'\u0000'` o `null`. **Las variables locales no.** Si se intenta leer una sin asignarle valor, el programa no compila:

```java
int x;
System.out.println(x);   // error: variable x might not have been initialized
```

## 5. Errores comunes con los números

### División entre enteros

Si los dos operandos son enteros, Java descarta los decimales:

```java
System.out.println(5 / 2);     // 2
System.out.println(5 / 2.0);   // 2.5
```

El promedio de 7, 8 y 10 sería `8` con variables `int` y `8.33` con `double`. Por eso [PromedioNumeros](Trabajos/2.%20areas-y-promedio/README.md) usa `double`.

### Desbordamiento

Un `int` que supera su límite no muestra un error. Da la vuelta y continúa desde el extremo negativo:

```java
System.out.println(2147483647 + 1);          // -2147483648
System.out.println((long) 2147483647 + 1);   // 2147483648
```

### Decimales que no son exactos

`double` trabaja en binario, y valores como `0.1` no tienen una representación exacta:

```java
System.out.println(0.1 + 0.2);   // 0.30000000000000004
```

Para mostrar un resultado basta con redondear la salida con `System.out.printf("%.2f%n", valor)`. Para dinero se usa `BigDecimal`.

## 6. Identificadores

Un identificador es el nombre de una variable, una constante, un método, una clase o un paquete.

**Reglas.** Si no se cumplen, el programa no compila:

- Empieza con una letra, `_` o `$`. Después puede llevar números.
- No lleva espacios ni símbolos como `@`, `#` o `-`.
- No puede ser una palabra reservada, como `class`, `for` o `if`.
- Distingue mayúsculas de minúsculas: `edad` y `Edad` son nombres distintos.

Aunque `$` es válido, por convención no se usa en código escrito a mano. Desde Java 9, `_` por sí solo ya no sirve como nombre.

**Convenciones.** El programa compila sin ellas, pero facilitan la lectura:

| Elemento | Estilo | Ejemplo |
|---|---|---|
| Clase | UpperCamelCase | `PromedioNumeros` |
| Variable y método | lowerCamelCase | `primerNumero`, `calcularArea()` |
| Constante | Mayúsculas con guion bajo | `IVA_GENERAL` |

El nombre debe explicar para qué sirve. `resultado` dice más que `r`.

## 7. Tipado estático y dinámico

En un lenguaje de **tipado estático**, como Java, el tipo de cada variable se conoce al compilar y no cambia. En uno de **tipado dinámico**, como JavaScript o Python, el tipo pertenece al valor y la misma variable puede recibir valores de tipos distintos.

```java
int a = 1;
a = "hola";     // Java: error de compilación
```

```javascript
let a = 1;
a = "hola";     // JavaScript: permitido
```

A veces se dice que JavaScript es «no tipado», pero sus valores sí tienen tipo. Lo que cambia es el momento en que se comprueba.

### Ventajas y desventajas

| Aspecto | Estático | Dinámico |
|---|---|---|
| Errores de tipo | Aparecen al compilar, antes de ejecutar | Aparecen al ejecutar la línea que los causa |
| Cantidad de código | Mayor, porque normalmente se declaran los tipos | Menor, y resulta más fácil empezar |
| Resultado de una función | Su declaración indica qué tipo devuelve | Hay que leer el código o la documentación |
| Cambiar el tipo de una variable | No se puede | Se puede, aunque facilita confusiones |
| Ejemplos | Java, C#, Go | JavaScript, Python, PHP |

El tipado estático ayuda en proyectos grandes, donde un cambio puede afectar muchos archivos. El dinámico es cómodo para programas cortos y pruebas rápidas.

Desde Java 10 se puede escribir `var` en una variable local para no repetir el tipo. Aun así, el tipado sigue siendo estático:

```java
var a = 1;      // Java deduce que es int
a = "hola";     // error de compilación
```

## 8. Preguntas de repaso

**1. ¿Cuál es la diferencia entre un algoritmo y un pseudocódigo?**
El algoritmo es la secuencia de pasos. El pseudocódigo es una forma de escribirla.

**2. ¿Qué símbolo representa una decisión en un diagrama de flujo?**
El rombo.

**3. ¿Qué imprime `System.out.println(7 / 2);`?**
`3`, porque ambos operandos son enteros.

**4. ¿Qué ocurre si se suma 1 al valor máximo de un `int`?**
Se desborda y el resultado es el valor mínimo, `-2147483648`.

**5. ¿`2numero` es un identificador válido?**
No. Un identificador no puede empezar con un número.

**6. ¿Todas las variables tienen un valor predeterminado en Java?**
No. Lo tienen los atributos y los elementos de los arreglos. Las variables locales deben recibir un valor antes de leerse.

**7. ¿Por qué conviene declarar `PI` con `final`?**
Porque su valor no debe cambiar, y así el compilador lo impide.

**8. ¿Qué ventaja tiene el tipado estático frente al dinámico?**
Los errores de tipo se detectan al compilar, antes de que el programa se ejecute.

## Para profundizar

- [Tipos primitivos en los tutoriales de Java](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html)
- [Variables y convenciones de nombres](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/variables.html)
- [Identificadores en la especificación de Java](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html)
