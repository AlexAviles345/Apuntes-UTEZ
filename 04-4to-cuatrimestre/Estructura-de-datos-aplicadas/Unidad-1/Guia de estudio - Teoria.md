# Unidad 1 — Conceptos básicos y recursividad

Repasa lo necesario de Java para construir estructuras de datos y explica la recursividad: qué es, cómo se ejecuta y cuándo conviene.

## Tabla de Contenidos

1. [Qué es una estructura de datos](#1-qué-es-una-estructura-de-datos)
2. [Tipos primitivos y referenciados](#2-tipos-primitivos-y-referenciados)
3. [Métodos y alcance de variables](#3-métodos-y-alcance-de-variables)
4. [Clases abstractas e interfaces](#4-clases-abstractas-e-interfaces)
5. [Divide y vencerás](#5-divide-y-vencerás)
6. [Recursividad](#6-recursividad)
7. [Recursión o ciclo](#7-recursión-o-ciclo)
8. [Costo de un algoritmo](#8-costo-de-un-algoritmo)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Qué es una estructura de datos

Una **estructura de datos** es una forma de organizar información para poder agregarla, buscarla y eliminarla. Cada una hace rápidas algunas operaciones y lentas otras, así que la elección depende del problema.

Un **tipo de dato abstracto** describe *qué* operaciones existen, sin decir *cómo* están hechas. Una cola, por ejemplo, permite formar y atender. Por dentro puede usar un arreglo o nodos enlazados.

| Estructura | Se parece a | Unidad |
|---|---|---|
| Arreglo | Casilleros numerados | 2 |
| Lista enlazada | Una cadena de pistas: cada una dice dónde está la siguiente | 3 |
| Conjunto y mapa | Una lista de asistencia sin repetidos; un diccionario | 3 |
| Pila | Una torre de platos | 4 |
| Cola | La fila de un banco | 4 |
| Árbol | Un organigrama | 5 |

## 2. Tipos primitivos y referenciados

Java es un lenguaje **fuertemente tipado**: cada variable tiene un tipo y solo acepta valores compatibles.

### Tipos primitivos

| Tipo | Tamaño | Rango o uso |
|---|---|---|
| `byte` | 8 bits | -128 a 127 |
| `short` | 16 bits | -32,768 a 32,767 |
| `int` | 32 bits | -2,147,483,648 a 2,147,483,647 |
| `long` | 64 bits | Unos 9 trillones, positivos y negativos |
| `float` | 32 bits | Decimales, unos 7 dígitos de precisión |
| `double` | 64 bits | Decimales, unos 15 dígitos; el más usado |
| `char` | 16 bits | Un carácter |
| `boolean` | No lo fija el lenguaje | `true` o `false` |

Cuando un resultado no cabe, Java **no avisa**: da la vuelta al otro extremo del rango. A eso se le llama desbordamiento.

```java
int maximo = Integer.MAX_VALUE;
System.out.println(maximo + 1);   // -2147483648
```

### Tipos referenciados

Las clases, las interfaces, los arreglos y `String` son tipos referenciados. La variable no guarda el objeto, sino una **referencia** que indica dónde está.

| | Primitivo | Referenciado |
|---|---|---|
| La variable guarda | El valor | Una referencia al objeto |
| Puede ser `null` | No | Sí |
| Tiene métodos | No | Sí |
| `==` compara | Los valores | Si son el mismo objeto |
| Para comparar el contenido | `==` | `equals` |

Al copiar una referencia, las dos variables apuntan al mismo objeto:

```java
int[] a = {1, 2, 3};
int[] b = a;
b[0] = 99;
System.out.println(a[0]);   // 99
```

### Clases envoltorio

Cada primitivo tiene una clase equivalente: `int` e `Integer`, `char` y `Character`. Las colecciones solo aceptan objetos, por eso se escribe `ArrayList<Integer>`. Java convierte entre los dos automáticamente, pero la comparación con `==` puede engañar:

```java
Integer x = 127, y = 127;
Integer m = 128, n = 128;
System.out.println(x == y);        // true
System.out.println(m == n);        // false
System.out.println(m.equals(n));   // true
```

Java reutiliza los objetos de -128 a 127. Fuera de ese rango crea otros. La regla segura es usar siempre `equals` con objetos.

## 3. Métodos y alcance de variables

Un método agrupa instrucciones con un nombre para reutilizarlas:

```java
public static int sumar(int a, int b) {
    return a + b;
}
```

| Parte | En el ejemplo | Para qué sirve |
|---|---|---|
| Modificador de acceso | `public` | Quién puede usarlo |
| `static` | `static` | Pertenece a la clase; no necesita un objeto |
| Tipo de retorno | `int` | Qué devuelve; `void` si no devuelve nada |
| Nombre | `sumar` | Cómo se llama |
| Parámetros | `int a, int b` | Los datos que recibe |

El **alcance** indica dónde se puede usar una variable:

| Variable | Dónde se declara | Cuánto dura |
|---|---|---|
| Local | Dentro de un método o bloque | Hasta que termina el bloque |
| De instancia | En la clase, fuera de los métodos | Lo que dure el objeto |
| De clase (`static`) | En la clase, con `static` | Todo el programa; la comparten todos los objetos |

```java
class Contador {
    static int total = 0;   // de clase
    int propio = 0;         // de instancia

    void contar() {
        int paso = 1;       // local
        propio += paso;
        total += paso;
    }
}
```

Si dos objetos `Contador` cuentan una vez cada uno, `propio` vale 1 en los dos y `total` vale 2.

## 4. Clases abstractas e interfaces

Las dos describen lo que otras clases deben tener. Ninguna permite crear objetos directamente.

| | Clase abstracta | Interfaz |
|---|---|---|
| Se usa con | `extends` | `implements` |
| Cuántas acepta una clase | Una | Varias |
| Variables de instancia | Sí | No, solo constantes |
| Métodos con código | Sí | Solo `default`, `static` y `private` |
| Conviene cuando | Las clases son del mismo tipo y comparten código | Clases distintas comparten una capacidad |

```java
interface Imprimible {
    void imprimir();
}

abstract class Figura {
    abstract double area();

    boolean esMayorQue(Figura otra) {
        return area() > otra.area();
    }
}

class Cuadrado extends Figura implements Imprimible {
    private final double lado;

    Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    double area() {
        return lado * lado;
    }

    @Override
    public void imprimir() {
        System.out.println("Cuadrado de área " + area());
    }
}
```

Las colecciones de Java siguen esta idea. `List` es la interfaz; `ArrayList` y `LinkedList` son dos formas de cumplirla.

## 5. Divide y vencerás

Es una técnica para resolver un problema grande con tres pasos:

1. **Dividir** el problema en partes más pequeñas del mismo tipo.
2. **Vencer**: resolver cada parte. Cuando es muy pequeña, la respuesta es directa.
3. **Combinar** las respuestas.

Este método busca el mayor de un arreglo partiéndolo a la mitad:

```java
static int mayor(int[] datos, int inicio, int fin) {
    if (inicio == fin) {
        return datos[inicio];
    }
    int medio = inicio + (fin - inicio) / 2;
    int izquierda = mayor(datos, inicio, medio);
    int derecha = mayor(datos, medio + 1, fin);
    return Math.max(izquierda, derecha);
}
```

```mermaid
flowchart TD
    A["4, 9, 1, 7"] --> B["4, 9"]
    A --> C["1, 7"]
    B --> D["mayor: 9"]
    C --> E["mayor: 7"]
    D --> F["mayor: 9"]
    E --> F
```

Quicksort y la búsqueda en un árbol binario usan la misma idea.

## 6. Recursividad

Un método es **recursivo** cuando se llama a sí mismo. Necesita dos partes:

- **Caso base:** la situación que se responde sin otra llamada. Detiene la recursión.
- **Caso recursivo:** se llama con un problema más pequeño, que se acerca al caso base.

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;                  // caso base
    }
    return n * factorial(n - 1);   // caso recursivo
}
```

### Cómo se ejecuta

Cada llamada espera a que termine la siguiente. Java guarda las que están pendientes en la **pila de llamadas**. Al llegar al caso base, se resuelven en orden contrario:

| Paso | Llamada | Resultado |
|---|---|---|
| 1 | `factorial(4)` espera a `factorial(3)` | |
| 2 | `factorial(3)` espera a `factorial(2)` | |
| 3 | `factorial(2)` espera a `factorial(1)` | |
| 4 | `factorial(1)` es el caso base | 1 |
| 5 | Regresa a `factorial(2)` | 2 × 1 = 2 |
| 6 | Regresa a `factorial(3)` | 3 × 2 = 6 |
| 7 | Regresa a `factorial(4)` | 4 × 6 = 24 |

### Errores comunes

| Error | Consecuencia |
|---|---|
| No hay caso base, o nunca se alcanza | `StackOverflowError` |
| El problema no se hace más pequeño | `StackOverflowError` |
| Falta `return` en el caso recursivo | No compila, o el resultado se pierde |
| Hay demasiados niveles aunque el código sea correcto | `StackOverflowError` |

### Cómo escribir un método recursivo

1. Pregunta cuál es el caso más pequeño y cuál es su respuesta.
2. Supón que el método ya funciona para un problema un poco menor.
3. Usa esa respuesta para resolver el actual.

Con la suma de 1 a `n`: la suma de 1 a 1 es 1. Si ya se conoce la de 1 a `n - 1`, falta agregar `n`.

```java
static int sumarHasta(int n) {
    if (n == 1) {
        return 1;
    }
    return n + sumarHasta(n - 1);
}
```

## 7. Recursión o ciclo

Todo lo que se resuelve con recursión también se puede resolver con ciclos, y viceversa.

| | Recursión | Ciclo |
|---|---|---|
| Memoria | Una llamada pendiente por nivel | Constante |
| Límite | El tamaño de la pila | Ninguno |
| Claridad | Mejor en árboles y problemas que se dividen | Mejor en recorridos simples |

La recursión sale cara si repite trabajo. El método de Fibonacci más conocido calcula varias veces lo mismo:

```mermaid
flowchart TD
    A["fib(4)"] --> B["fib(3)"]
    A --> C["fib(2)"]
    B --> D["fib(2)"]
    B --> E["fib(1)"]
    C --> F["fib(1)"]
    C --> G["fib(0)"]
    D --> H["fib(1)"]
    D --> I["fib(0)"]
```

Aquí `fib(2)` aparece dos veces. El número de llamadas crece muy rápido:

| `n` | Llamadas |
|---|---|
| 10 | 177 |
| 20 | 21,891 |
| 30 | 2,692,537 |
| 40 | 331,160,281 |

Un ciclo solo necesita una vuelta por cada número, porque recuerda los dos anteriores:

```java
static long fibonacci(int n) {
    long anterior = 0, actual = 1;
    for (int i = 0; i < n; i++) {
        long siguiente = anterior + actual;
        anterior = actual;
        actual = siguiente;
    }
    return anterior;
}
```

Otra opción es guardar los resultados ya calculados. Se llama **memoización**.

## 8. Costo de un algoritmo

La **notación O grande** describe cómo crece el trabajo cuando crecen los datos. No mide segundos: compara tendencias.

| Notación | Nombre | Con 1,000 datos, pasos aproximados | Ejemplo |
|---|---|---|---|
| O(1) | Constante | 1 | Leer una posición de un arreglo |
| O(log n) | Logarítmico | 10 | Buscar en un árbol equilibrado |
| O(n) | Lineal | 1,000 | Recorrer una lista |
| O(n log n) | | 10,000 | Quicksort, en promedio |
| O(n²) | Cuadrático | 1,000,000 | Dos ciclos anidados |
| O(2ⁿ) | Exponencial | Inalcanzable | Fibonacci recursivo |

Para calcularlo:

- Un ciclo sobre todos los datos es O(n). Dos ciclos **seguidos** siguen siendo O(n).
- Un ciclo **dentro** de otro es O(n²).
- Si cada paso descarta la mitad, es O(log n).
- Se conserva solo el término que más crece: n² + 3n + 5 se escribe O(n²).

También importa la memoria. El factorial recursivo usa O(n), por las llamadas pendientes; con un ciclo usa O(1).

## 9. Preguntas de repaso

<details><summary>¿Qué diferencia hay entre un tipo de dato abstracto y una estructura de datos?</summary>

El tipo abstracto define las operaciones. La estructura es la forma concreta de guardar los datos para cumplirlas. Una cola es un tipo abstracto; una cola circular con un arreglo es una estructura.

</details>

<details><summary>¿Por qué cambiar b también cambió a en el ejemplo de los arreglos?</summary>

Porque las dos variables guardan una referencia al mismo arreglo. Para tener una copia independiente se usa `a.clone()` o `Arrays.copyOf`.

</details>

<details><summary>¿Cuándo conviene una interfaz y cuándo una clase abstracta?</summary>

La interfaz conviene cuando clases sin relación comparten una capacidad. La clase abstracta conviene cuando las clases son del mismo tipo y comparten atributos o código.

</details>

<details><summary>¿Qué ocurre si a un método recursivo le falta el caso base?</summary>

Se llama a sí mismo sin parar hasta llenar la pila de llamadas, y Java lanza `StackOverflowError`.

</details>

<details><summary>¿Cuál es el costo de un ciclo de n vueltas que contiene otro de n vueltas?</summary>

O(n²), porque el interior se ejecuta completo en cada vuelta del exterior.

</details>

## 10. Para profundizar

- [Tipos primitivos](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html), en el tutorial oficial de Java.
- [Clases abstractas e interfaces](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html), en el tutorial oficial de Java.

Siguiente tema: [Unidad 2 — Arreglos](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
