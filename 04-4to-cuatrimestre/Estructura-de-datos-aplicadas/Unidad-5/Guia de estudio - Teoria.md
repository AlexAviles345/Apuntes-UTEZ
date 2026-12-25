# Unidad 5 — Árboles binarios

Explica qué es un árbol, cómo se ordenan los datos en un árbol binario de búsqueda y de cuántas formas se puede recorrer.

## Tabla de Contenidos

1. [Qué es un árbol](#1-qué-es-un-árbol)
2. [Tipos de árboles binarios](#2-tipos-de-árboles-binarios)
3. [Árbol binario de búsqueda](#3-árbol-binario-de-búsqueda)
4. [Insertar y buscar](#4-insertar-y-buscar)
5. [Recorridos](#5-recorridos)
6. [Eliminar un nodo](#6-eliminar-un-nodo)
7. [Equilibrio](#7-equilibrio)
8. [Árboles en Java](#8-árboles-en-java)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Qué es un árbol

Un **árbol** organiza los datos por niveles. A diferencia de una lista, cada nodo puede tener varios siguientes.

```mermaid
flowchart TD
    A(("50")) --> B(("30"))
    A --> C(("70"))
    B --> D(("20"))
    B --> E(("40"))
    C --> F(("60"))
    C --> G(("80"))
```

| Término | Significado | En el ejemplo |
|---|---|---|
| Raíz | El nodo de arriba; no tiene padre | 50 |
| Padre e hijo | Dos nodos unidos directamente | 30 es padre de 20 |
| Hoja | Un nodo sin hijos | 20, 40, 60 y 80 |
| Subárbol | Un nodo con todos sus descendientes | 70, 60 y 80 |
| Nivel | Distancia desde la raíz | 50 está en el nivel 0 |
| Altura | Número de niveles | 3 |

Algunos libros cuentan la altura por enlaces y no por niveles; en ese caso sería 2. Conviene revisar qué definición se usa.

**Ejemplos:** las carpetas de un disco, los elementos de una página HTML y el organigrama de una empresa.

## 2. Tipos de árboles binarios

En un **árbol binario**, cada nodo tiene como máximo dos hijos: izquierdo y derecho.

| Tipo | Característica |
|---|---|
| Lleno | Cada nodo tiene cero o dos hijos |
| Completo | Todos los niveles están llenos, salvo quizá el último, que se llena de izquierda a derecha |
| Perfecto | Todos los nodos internos tienen dos hijos y todas las hojas están en el mismo nivel |
| Equilibrado | Las alturas de los dos lados de cada nodo son parecidas |
| Degenerado | Cada nodo tiene un solo hijo; se comporta como una lista |

Un árbol perfecto de altura $h$ tiene $2^h - 1$ nodos. Con 20 niveles caben más de un millón de datos, y para encontrar uno se necesitan como máximo 20 comparaciones.

## 3. Árbol binario de búsqueda

Un **árbol binario de búsqueda** (BST, por sus siglas en inglés) cumple una regla en **todos** sus nodos:

- Lo que está a la izquierda es menor.
- Lo que está a la derecha es mayor.

La regla incluye a todo el subárbol, no solo a los hijos directos. En este árbol, el 55 es hijo derecho de 30 y es mayor que 30. Aun así está mal ubicado, porque queda a la izquierda de 50:

```mermaid
flowchart TD
    A(("50")) --> B(("30"))
    A --> C(("70"))
    B --> D(("20"))
    B --> E(("55"))
    style E stroke:#c62828,stroke-width:3px
```

Los valores repetidos necesitan una regla fija: ignorarlos, enviarlos siempre a la derecha o guardar un contador en el nodo.

## 4. Insertar y buscar

Las dos operaciones siguen el mismo camino: comparar y bajar por un lado.

**Insertar 65** en el árbol del inicio:

| Paso | Nodo | Comparación | Hacia |
|---|---|---|---|
| 1 | 50 | 65 es mayor | Derecha |
| 2 | 70 | 65 es menor | Izquierda |
| 3 | 60 | 65 es mayor | Derecha |
| 4 | vacío | | Se crea el nodo |

```java
class Nodo {
    int valor;
    Nodo izquierda, derecha;

    Nodo(int valor) {
        this.valor = valor;
    }
}

static Nodo insertar(Nodo nodo, int valor) {
    if (nodo == null) {
        return new Nodo(valor);
    }
    if (valor < nodo.valor) {
        nodo.izquierda = insertar(nodo.izquierda, valor);
    } else if (valor > nodo.valor) {
        nodo.derecha = insertar(nodo.derecha, valor);
    }
    return nodo;
}

static boolean buscar(Nodo nodo, int valor) {
    if (nodo == null) {
        return false;
    }
    if (valor == nodo.valor) {
        return true;
    }
    return valor < nodo.valor
            ? buscar(nodo.izquierda, valor)
            : buscar(nodo.derecha, valor);
}
```

Este código ignora los repetidos. `insertar` devuelve el nodo para que el padre lo vuelva a enlazar; así el árbol vacío no necesita un caso aparte.

La búsqueda se puede escribir también con un ciclo, porque solo baja por un camino:

```java
static boolean buscarConCiclo(Nodo nodo, int valor) {
    while (nodo != null && nodo.valor != valor) {
        nodo = valor < nodo.valor ? nodo.izquierda : nodo.derecha;
    }
    return nodo != null;
}
```

## 5. Recorridos

Recorrer es visitar todos los nodos una vez. Los tres primeros cambian solo el momento en que se visita el nodo actual:

| Recorrido | Orden | Resultado | Para qué sirve |
|---|---|---|---|
| Inorden | Izquierda, nodo, derecha | 20 30 40 50 60 70 80 | Obtener los datos ordenados |
| Preorden | Nodo, izquierda, derecha | 50 30 20 40 70 60 80 | Copiar o guardar el árbol |
| Postorden | Izquierda, derecha, nodo | 20 40 30 60 80 70 50 | Eliminar o calcular de abajo hacia arriba |
| Por niveles | De arriba hacia abajo | 50 30 70 20 40 60 80 | Recorrer por distancia a la raíz |

```java
static void inorden(Nodo nodo) {
    if (nodo != null) {
        inorden(nodo.izquierda);
        System.out.print(nodo.valor + " ");
        inorden(nodo.derecha);
    }
}
```

Para los otros dos basta mover la línea que imprime. El recorrido por niveles usa una [cola](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#3-colas): se saca un nodo y se forman sus hijos.

```java
static void porNiveles(Nodo raiz) {
    Queue<Nodo> pendientes = new ArrayDeque<>();
    if (raiz != null) {
        pendientes.offer(raiz);
    }
    while (!pendientes.isEmpty()) {
        Nodo nodo = pendientes.poll();
        System.out.print(nodo.valor + " ");
        if (nodo.izquierda != null) pendientes.offer(nodo.izquierda);
        if (nodo.derecha != null) pendientes.offer(nodo.derecha);
    }
}
```

Todos visitan cada nodo una vez, así que cuestan O(n).

## 6. Eliminar un nodo

Hay tres casos, según cuántos hijos tenga:

| Caso | Qué se hace |
|---|---|
| Es una hoja | Se quita |
| Tiene un hijo | El hijo ocupa su lugar |
| Tiene dos hijos | Se reemplaza su valor por el menor de su lado derecho y se elimina ese menor |

El menor del lado derecho se llama **sucesor**. Es el siguiente en orden, así que la regla del árbol se conserva. Al eliminar 50 en el ejemplo, su lugar lo ocupa el 60:

```mermaid
flowchart TD
    A(("60")) --> B(("30"))
    A --> C(("70"))
    B --> D(("20"))
    B --> E(("40"))
    C --> G(("80"))
```

```java
static Nodo eliminar(Nodo nodo, int valor) {
    if (nodo == null) {
        return null;
    }
    if (valor < nodo.valor) {
        nodo.izquierda = eliminar(nodo.izquierda, valor);
    } else if (valor > nodo.valor) {
        nodo.derecha = eliminar(nodo.derecha, valor);
    } else if (nodo.izquierda == null) {
        return nodo.derecha;
    } else if (nodo.derecha == null) {
        return nodo.izquierda;
    } else {
        Nodo sucesor = nodo.derecha;
        while (sucesor.izquierda != null) {
            sucesor = sucesor.izquierda;
        }
        nodo.valor = sucesor.valor;
        nodo.derecha = eliminar(nodo.derecha, sucesor.valor);
    }
    return nodo;
}
```

## 7. Equilibrio

El costo de insertar, buscar y eliminar depende de la **altura**. La altura depende del orden en que llegan los datos.

Al insertar 10, 20, 30 y 40 en ese orden, el árbol es una línea:

```mermaid
flowchart LR
    A(("10")) --> B(("20")) --> C(("30")) --> D(("40"))
```

| | Equilibrado | Degenerado |
|---|---|---|
| Altura con 1,000 nodos | 10 | 1,000 |
| Buscar | O(log n) | O(n) |

Al insertar 1,000 números al azar en el [programa de la unidad](Trabajos/1.%20arbol-binario-de-busqueda/README.md), la altura fue 20: no es perfecta, pero sigue siendo pequeña. En orden, fue 1,000.

Los árboles **autoequilibrados** se reorganizan al insertar y eliminar. Los más conocidos son:

- **AVL:** la diferencia de alturas entre los dos lados de un nodo es como máximo 1.
- **Rojo-negro:** es menos estricto y hace menos cambios. Lo usa Java en `TreeMap`.

```java
static int altura(Nodo nodo) {
    if (nodo == null) {
        return 0;
    }
    return 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));
}
```

## 8. Árboles en Java

En un programa real se usan `TreeSet` y `TreeMap`, que ya están equilibrados:

```java
TreeSet<Integer> arbol = new TreeSet<>(List.of(50, 30, 70, 20, 40));
System.out.println(arbol.first());        // 20
System.out.println(arbol.ceiling(35));    // 40: el primero que es 35 o mayor
System.out.println(arbol.headSet(40));    // [20, 30]
```

| Operación | Arreglo ordenado | Lista enlazada | Árbol equilibrado | Tabla *hash* |
|---|---|---|---|---|
| Buscar | O(log n) | O(n) | O(log n) | O(1) en promedio |
| Insertar | O(n) | O(1) al inicio | O(log n) | O(1) en promedio |
| Recorrer en orden | O(n) | Hay que ordenar | O(n) | Hay que ordenar |
| Buscar por rango | Sí | No | Sí | No |

El árbol conviene cuando los datos cambian y además deben mantenerse ordenados.

## 9. Preguntas de repaso

<details><summary>¿Qué recorrido devuelve los datos ordenados?</summary>

Inorden, porque visita primero los menores, después el nodo y al final los mayores.

</details>

<details><summary>¿Cómo queda un BST si se insertan 5, 3, 8, 1 y 4?</summary>

5 es la raíz. 3 es su hijo izquierdo y 8 el derecho. 1 y 4 son hijos de 3, a la izquierda y a la derecha.

</details>

<details><summary>¿Por qué buscar en un árbol puede ser O(n)?</summary>

Porque, si los datos se insertaron en orden, cada nodo tiene un solo hijo y hay que pasar por todos.

</details>

<details><summary>¿Qué valor reemplaza a un nodo con dos hijos al eliminarlo?</summary>

El menor de su lado derecho. También funciona el mayor de su lado izquierdo.

</details>

<details><summary>¿Qué estructura necesita el recorrido por niveles?</summary>

Una cola, porque los nodos se visitan en el orden en que se descubren.

</details>

## 10. Para profundizar

- [TreeMap](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html), en la documentación de Java 17.
- [TreeSet](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html), en la documentación de Java 17.

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
