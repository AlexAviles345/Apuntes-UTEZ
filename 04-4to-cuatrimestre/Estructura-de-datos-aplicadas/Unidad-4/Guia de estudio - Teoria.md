# Unidad 4 — Pilas y colas

Explica dos estructuras que limitan por dónde entran y salen los datos, cómo construirlas con un arreglo y qué problemas resuelven.

## Tabla de Contenidos

1. [Pilas](#1-pilas)
2. [Pila con un arreglo](#2-pila-con-un-arreglo)
3. [Colas](#3-colas)
4. [Cola circular](#4-cola-circular)
5. [Pilas y colas de Java](#5-pilas-y-colas-de-java)
6. [Problemas que se resuelven con pilas y colas](#6-problemas-que-se-resuelven-con-pilas-y-colas)
7. [Preguntas de repaso](#7-preguntas-de-repaso)
8. [Para profundizar](#8-para-profundizar)

---

## 1. Pilas

Una **pila** (*stack*) sigue la regla **LIFO**: *last in, first out*, el último en entrar es el primero en salir. Funciona como una torre de platos: se pone y se toma siempre el de arriba.

```mermaid
flowchart TD
    E["push: entra"] --> C["plato 3 (cima)"]
    C --> S["pop: sale"]
    C --- B["plato 2"]
    B --- A["plato 1"]
```

| Operación | Qué hace | Costo |
|---|---|---|
| `push(x)` | Agrega en la cima | O(1) |
| `pop()` | Quita el de la cima y lo devuelve | O(1) |
| `peek()` | Devuelve el de la cima sin quitarlo | O(1) |
| `isEmpty()` | Indica si está vacía | O(1) |

Todas son O(1) porque solo tocan la cima, sin importar cuántos elementos haya.

**Dónde se usan:**

- Los botones "atrás" y "adelante" de un navegador.
- La opción "deshacer" de un editor.
- La pila de llamadas de un programa, que hace posible la recursividad.
- Los compiladores, para revisar paréntesis y calcular expresiones.
- Los algoritmos que regresan sobre sus pasos, como salir de un laberinto.

## 2. Pila con un arreglo

Se necesita un arreglo y una variable, `tope`, con la posición del último elemento. Empieza en -1.

| Acción | Arreglo | `tope` |
|---|---|---|
| Vacía | `_ _ _` | -1 |
| `push(10)` | `10 _ _` | 0 |
| `push(20)` | `10 20 _` | 1 |
| `pop()` devuelve 20 | `10 _ _` | 0 |

```java
class Pila<T> {
    private final T[] items;
    private int tope = -1;

    @SuppressWarnings("unchecked")
    Pila(int capacidad) {
        items = (T[]) new Object[capacidad];
    }

    boolean isEmpty() {
        return tope == -1;
    }

    boolean isFull() {
        return tope == items.length - 1;
    }

    void push(T item) {
        if (isFull()) {
            throw new IllegalStateException("La pila está llena");
        }
        items[++tope] = item;
    }

    T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T item = items[tope];
        items[tope--] = null;
        return item;
    }

    T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return items[tope];
    }
}
```

Algunos detalles:

- `++tope` suma **antes** de usar el valor; `tope--` lo usa y **después** resta.
- Java no permite `new T[capacidad]`. Por eso se crea un arreglo de `Object` y se convierte. El arreglo debe quedarse dentro de la clase: usarlo desde fuera puede lanzar `ClassCastException`.
- Al sacar un elemento se escribe `null` en su lugar para liberar la memoria.
- Lanzar una excepción es más seguro que imprimir un aviso y devolver `null`, porque el error no pasa inadvertido.

También se puede construir con una [lista enlazada](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#7-lista-enlazada-simple). La cima es la cabeza y no hay límite de capacidad.

## 3. Colas

Una **cola** (*queue*) sigue la regla **FIFO**: *first in, first out*, el primero en entrar es el primero en salir. Funciona como la fila de un banco.

```mermaid
flowchart LR
    E["offer: entra"] --> C["cliente 3"] --> B["cliente 2"] --> A["cliente 1 (frente)"] --> S["poll: sale"]
```

| Operación | Qué hace | Costo |
|---|---|---|
| `offer(x)` | Agrega al final; también se llama *enqueue* | O(1) |
| `poll()` | Quita el del frente y lo devuelve; también se llama *dequeue* | O(1) |
| `peek()` | Devuelve el del frente sin quitarlo | O(1) |
| `isEmpty()` | Indica si está vacía | O(1) |

**Dónde se usan:**

- La cola de impresión.
- El sistema operativo, para repartir el procesador entre los programas.
- Las redes, para ordenar los paquetes que esperan.
- Los sistemas de turnos.

## 4. Cola circular

Con un arreglo normal, cada `poll` deja un lugar vacío al inicio. Mover todos los elementos lo corrige, pero cuesta O(n). La **cola circular** reutiliza esos lugares: después de la última posición sigue la 0.

El residuo de la división hace el salto. Con capacidad 5, después de la posición 4 sigue `(4 + 1) % 5 = 0`.

| Acción | Arreglo | Frente | Final | Elementos |
|---|---|---|---|---|
| Entran 10, 20, 30, 40, 50 | `10 20 30 40 50` | 0 | 4 | 5 |
| Salen 10 y 20 | `_ _ 30 40 50` | 2 | 4 | 3 |
| Entra 60 | `60 _ 30 40 50` | 2 | 0 | 4 |
| Entra 70 | `60 70 30 40 50` | 2 | 1 | 5 |

```java
class Cola<T> {
    private final T[] items;
    private int frente = 0;
    private int cantidad = 0;

    @SuppressWarnings("unchecked")
    Cola(int capacidad) {
        items = (T[]) new Object[capacidad];
    }

    boolean isEmpty() {
        return cantidad == 0;
    }

    boolean isFull() {
        return cantidad == items.length;
    }

    void offer(T item) {
        if (isFull()) {
            throw new IllegalStateException("La cola está llena");
        }
        items[(frente + cantidad) % items.length] = item;
        cantidad++;
    }

    T poll() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T item = items[frente];
        items[frente] = null;
        frente = (frente + 1) % items.length;
        cantidad--;
        return item;
    }
}
```

La **cantidad** es importante: cuando la cola está llena y cuando está vacía, el frente y el final quedan en la misma relación. Sin el contador no se distinguen.

**No hay que confundir capacidad con cantidad.** La capacidad es cuánto cabe y la cantidad es cuánto hay. Un ciclo que recorre la capacidad saca elementos que no existen. Lo seguro es `while (!cola.isEmpty())`.

## 5. Pilas y colas de Java

| Necesidad | Clase recomendada | Declaración |
|---|---|---|
| Pila | `ArrayDeque` | `Deque<String> pila = new ArrayDeque<>();` |
| Cola | `ArrayDeque` | `Queue<String> cola = new ArrayDeque<>();` |
| Cola por prioridad | `PriorityQueue` | `Queue<Integer> cola = new PriorityQueue<>();` |

`Deque` es una **cola doble**: permite agregar y quitar por los dos extremos, así que sirve como pila y como cola.

```java
import java.util.*;

Deque<String> pila = new ArrayDeque<>();
pila.push("uno");
pila.push("dos");
System.out.println(pila.pop());     // dos

Queue<String> cola = new ArrayDeque<>();
cola.offer("uno");
cola.offer("dos");
System.out.println(cola.poll());    // uno

Queue<Integer> prioridad = new PriorityQueue<>(List.of(5, 1, 3));
System.out.println(prioridad.poll());   // 1: sale el menor
```

- También existe `java.util.Stack`. Es una clase antigua; la documentación recomienda `Deque`.
- `ArrayDeque` no acepta `null`.

Cada operación de una cola tiene dos versiones. Cambian cuando no se puede completar:

| Operación | Lanza una excepción | Devuelve `false` o `null` |
|---|---|---|
| Agregar | `add` | `offer` |
| Quitar | `remove` | `poll` |
| Mirar | `element` | `peek` |

## 6. Problemas que se resuelven con pilas y colas

| Si el problema pide… | Conviene |
|---|---|
| Invertir un orden | Pila |
| Volver al estado anterior | Pila |
| Relacionar algo que abre con algo que cierra | Pila |
| Atender en orden de llegada | Cola |
| Comparar un orden con su inverso | Las dos |

### Paréntesis balanceados

Lo que se abre al último se cierra primero, igual que en una pila.

1. Si llega un símbolo que abre, se guarda.
2. Si llega uno que cierra, debe coincidir con el último guardado.
3. Al final, la pila debe estar vacía.

```java
static boolean balanceado(String expresion) {
    Deque<Character> esperados = new ArrayDeque<>();
    for (char c : expresion.toCharArray()) {
        if (c == '(') esperados.push(')');
        else if (c == '[') esperados.push(']');
        else if (c == '{') esperados.push('}');
        else if (c == ')' || c == ']' || c == '}') {
            if (esperados.isEmpty() || esperados.pop() != c) {
                return false;
            }
        }
    }
    return esperados.isEmpty();
}
```

| Expresión | Resultado | Motivo |
|---|---|---|
| `(a+b)*(c+d)` | Correcta | |
| `((a+b)` | Incorrecta | Queda uno abierto |
| `(a+b))` | Incorrecta | Llega un cierre sin apertura |
| `([)]` | Incorrecta | Se cierran en otro orden |

### Palíndromos

Una palabra es un palíndromo si se lee igual al revés. La cola entrega las letras en orden y la pila las entrega invertidas. Si todas coinciden, lo es. Hay que comparar con `equals`, porque son objetos `Character`.

### Invertir una cola

Se pasan todos los elementos a una pila y después se regresan a la cola. Cada elemento se mueve dos veces, así que el costo es O(n).

### Rotar una cola

Rotar `n` lugares es repetir `n` veces: sacar el primero y formarlo al final. Si `n` es mayor que la cantidad, basta con el residuo.

```java
static <T> void rotar(Queue<T> cola, int n) {
    if (cola.isEmpty()) {
        return;
    }
    for (int i = 0; i < n % cola.size(); i++) {
        cola.offer(cola.poll());
    }
}
```

### Intercalar

Para combinar dos estructuras, se toma un elemento de cada una **mientras quede alguno**. Así funciona aunque tengan cantidades distintas.

## 7. Preguntas de repaso

<details><summary>Entran 1, 2 y 3. ¿En qué orden salen de una pila y de una cola?</summary>

De la pila salen 3, 2, 1. De la cola salen 1, 2, 3.

</details>

<details><summary>¿Por qué el tope de una pila empieza en -1?</summary>

Porque guarda la posición del último elemento. Si no hay ninguno, no puede ser 0, que ya es una posición válida.

</details>

<details><summary>¿Qué problema resuelve la cola circular?</summary>

Reutiliza los lugares que quedan libres al inicio del arreglo sin mover los demás elementos.

</details>

<details><summary>¿Qué diferencia hay entre poll y remove en una cola vacía?</summary>

`poll` devuelve `null`. `remove` lanza `NoSuchElementException`.

</details>

<details><summary>¿Cómo harías una cola con dos pilas?</summary>

Una pila recibe los elementos. Para sacar, si la segunda está vacía, se pasa todo de la primera a la segunda; al invertirse dos veces, los elementos salen en su orden original.

</details>

## 8. Para profundizar

- [Interfaz Deque](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Deque.html), en la documentación de Java 17.
- [Interfaz Queue](https://docs.oracle.com/javase/tutorial/collections/interfaces/queue.html), en el tutorial oficial de Java.

Siguiente tema: [Unidad 5 — Árboles binarios](../Unidad-5/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
