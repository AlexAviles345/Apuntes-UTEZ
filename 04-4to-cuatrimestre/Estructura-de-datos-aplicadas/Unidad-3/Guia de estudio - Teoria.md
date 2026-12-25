# Unidad 3 — Listas, conjuntos y mapas

Presenta las colecciones de Java, explica cuándo usar cada una y muestra cómo se construye una lista enlazada desde cero.

## Tabla de Contenidos

1. [Genéricos](#1-genéricos)
2. [Colecciones de Java](#2-colecciones-de-java)
3. [ArrayList y LinkedList](#3-arraylist-y-linkedlist)
4. [Conjuntos](#4-conjuntos)
5. [Mapas](#5-mapas)
6. [Comparar objetos](#6-comparar-objetos)
7. [Lista enlazada simple](#7-lista-enlazada-simple)
8. [Listas dobles y circulares](#8-listas-dobles-y-circulares)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Genéricos

Un **genérico** permite escribir una clase o un método sin decidir el tipo de dato. El tipo se indica al usarlo.

```java
class Caja<T> {
    private T contenido;

    void guardar(T contenido) {
        this.contenido = contenido;
    }

    T sacar() {
        return contenido;
    }
}

Caja<String> texto = new Caja<>();
texto.guardar("hola");
String valor = texto.sacar();
```

`T` es un nombre por convención. Otros comunes son `E` para elemento, y `K` y `V` para clave y valor.

| Sin genéricos | Con genéricos |
|---|---|
| La caja acepta cualquier objeto | Solo acepta el tipo indicado |
| Hay que convertir al sacar: `(String) caja.sacar()` | No hace falta convertir |
| El error aparece al ejecutar | El error aparece al compilar |

- `<>` a la derecha es el **operador diamante**: Java deduce el tipo.
- Solo aceptan objetos. Para números se usa `Integer`, `Double`, etcétera.
- `new Caja()` sin `<>` es un **tipo crudo**. Compila con un aviso, pero pierde la protección.

## 2. Colecciones de Java

Las **colecciones** son estructuras ya construidas y probadas. Se eligen según la pregunta que hay que responder:

```mermaid
flowchart TD
    A{"¿Se guardan parejas<br>de clave y valor?"} -->|Sí| M["Map"]
    A -->|No| B{"¿Se permiten<br>repetidos?"}
    B -->|No| S["Set"]
    B -->|Sí| C{"¿Solo importa quién<br>sale primero?"}
    C -->|Sí| Q["Queue o Deque"]
    C -->|No| L["List"]
```

| Interfaz | Qué garantiza | Implementaciones comunes |
|---|---|---|
| `List` | Orden por posición; acepta repetidos | `ArrayList`, `LinkedList` |
| `Set` | Sin repetidos | `HashSet`, `LinkedHashSet`, `TreeSet` |
| `Map` | Claves únicas, cada una con un valor | `HashMap`, `LinkedHashMap`, `TreeMap` |
| `Queue` y `Deque` | Acceso por los extremos | `ArrayDeque`, `LinkedList`, `PriorityQueue` |

Conviene declarar la variable con la **interfaz**: `List<String> nombres = new ArrayList<>();`. Así se puede cambiar de implementación sin tocar el resto del código.

`Map` no hereda de `Collection`, porque guarda parejas y no elementos sueltos.

## 3. ArrayList y LinkedList

Las dos cumplen `List`. Cambia cómo guardan los datos:

```mermaid
flowchart LR
    subgraph ArrayList
        direction LR
        A0["0: Ana"] ~~~ A1["1: Beto"] ~~~ A2["2: Carla"] ~~~ A3["libre"]
    end
    subgraph LinkedList
        direction LR
        B0["Ana"] <--> B1["Beto"] <--> B2["Carla"]
    end
```

- **`ArrayList`** usa un arreglo. Cuando se llena, crea uno más grande y copia los datos.
- **`LinkedList`** usa nodos. Cada uno conoce al anterior y al siguiente.

| Operación | `ArrayList` | `LinkedList` |
|---|---|---|
| `get(i)` | O(1) | O(n) |
| `add(x)` al final | O(1) en promedio | O(1) |
| `add(0, x)` al inicio | O(n) | O(1) |
| `add(i, x)` en medio | O(n): mueve elementos | O(n): primero tiene que llegar |
| `contains(x)` | O(n) | O(n) |
| Memoria | Menor | Mayor |

En la mayoría de los programas conviene `ArrayList`, porque leer es lo más frecuente. Si solo se agrega y se quita por los extremos, `ArrayDeque` suele ser mejor que `LinkedList`.

Operaciones básicas:

```java
List<String> frutas = new ArrayList<>();
frutas.add("mango");
frutas.add("fresa");
frutas.add(1, "pera");       // [mango, pera, fresa]
frutas.get(0);               // mango
frutas.set(0, "uva");        // [uva, pera, fresa]
frutas.remove("pera");       // [uva, fresa]
frutas.size();               // 2
frutas.contains("fresa");    // true
```

Dos errores frecuentes:

- **`remove` con números.** En una `List<Integer>`, `remove(1)` quita la posición 1. Para quitar el valor 1 se usa `remove(Integer.valueOf(1))`.
- **Eliminar dentro de un *for-each*.** Suele lanzar `ConcurrentModificationException`. La alternativa es `removeIf`:

```java
List<Integer> numeros = new ArrayList<>(List.of(1, 2, 3, 4));
numeros.removeIf(n -> n % 2 == 0);
System.out.println(numeros);   // [1, 3]
```

## 4. Conjuntos

Un `Set` no guarda repetidos. `add` devuelve `false` si el elemento ya estaba.

| | `HashSet` | `LinkedHashSet` | `TreeSet` |
|---|---|---|---|
| Orden | Ninguno garantizado | El de inserción | Ordenado |
| Agregar, buscar y eliminar | O(1) en promedio | O(1) en promedio | O(log n) |
| Acepta `null` | Uno | Uno | No, con el orden natural |
| Conviene para | Saber si algo existe | Quitar repetidos sin perder el orden | Mantener los datos ordenados |

```java
Set<String> vistos = new LinkedHashSet<>(List.of("uno", "dos"));
System.out.println(vistos.add("tres"));   // true
System.out.println(vistos.add("uno"));    // false: ya estaba

Set<Integer> ordenados = new TreeSet<>(List.of(50, 10, 15));
System.out.println(ordenados);            // [10, 15, 50]
```

Un `Set` no tiene posiciones, así que no existe `get(i)`. Se recorre con *for-each*.

También sirve para operaciones entre conjuntos: `addAll` es la unión, `retainAll` la intersección y `removeAll` la diferencia. Los tres modifican el conjunto original.

### Cómo funciona una tabla *hash*

1. Se calcula un número a partir del objeto, con `hashCode`.
2. Ese número indica en qué casilla guardarlo.
3. Para buscarlo se repite el cálculo y se revisa solo esa casilla.

Por eso el tiempo no depende de cuántos elementos hay. Cuando dos objetos caen en la misma casilla se dice que hay una **colisión**, y se distinguen con `equals`.

## 5. Mapas

Un `Map` relaciona una **clave** única con un **valor**, como un diccionario relaciona una palabra con su definición.

```java
Map<String, Integer> edades = new HashMap<>();
edades.put("Ana", 20);
edades.put("Beto", 22);
edades.put("Ana", 21);                    // reemplaza el 20

edades.get("Ana");                        // 21
edades.get("Carla");                      // null: no existe
edades.getOrDefault("Carla", 0);          // 0
edades.containsKey("Beto");               // true
edades.remove("Beto");

for (Map.Entry<String, Integer> pareja : edades.entrySet()) {
    System.out.println(pareja.getKey() + ": " + pareja.getValue());
}
```

| | `HashMap` | `LinkedHashMap` | `TreeMap` |
|---|---|---|---|
| Orden | Ninguno garantizado | El de inserción | Por clave |
| Costo por operación | O(1) en promedio | O(1) en promedio | O(log n) |
| Clave `null` | Una | Una | No, con el orden natural |

**Contar repeticiones** es uno de sus usos más comunes:

```java
Map<String, Integer> cuenta = new TreeMap<>();
for (String palabra : "uno dos uno tres dos uno".split(" ")) {
    cuenta.merge(palabra, 1, Integer::sum);
}
System.out.println(cuenta);   // {dos=2, tres=1, uno=3}
```

**Caché de los más recientes.** `LinkedHashMap` puede ordenar por uso y descartar el más antiguo. Se conoce como caché LRU:

```java
Map<String, Integer> cache = new LinkedHashMap<>(16, 0.75f, true) {
    @Override
    protected boolean removeEldestEntry(Map.Entry<String, Integer> masAntiguo) {
        return size() > 3;
    }
};
cache.put("a", 1);
cache.put("b", 2);
cache.put("c", 3);
cache.get("a");               // "a" pasa a ser el más reciente
cache.put("d", 4);            // se descarta "b"
System.out.println(cache);    // {c=3, a=1, d=4}
```

## 6. Comparar objetos

| Forma | Qué responde |
|---|---|
| `a == b` | ¿Son el mismo objeto? |
| `a.equals(b)` | ¿Tienen el mismo contenido? |
| `a.compareTo(b)` | ¿Cuál va antes? Negativo, cero o positivo |

Las colecciones usan `equals` para buscar. Si una clase propia no lo define, se comporta como `==`. Las que usan *hash* necesitan además `hashCode`, con una regla: **dos objetos iguales deben tener el mismo código *hash***.

```java
class Producto {
    final String clave;

    Producto(String clave) {
        this.clave = clave;
    }

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Producto p && clave.equals(p.clave);
    }

    @Override
    public int hashCode() {
        return clave.hashCode();
    }
}

Set<Producto> productos = new HashSet<>();
productos.add(new Producto("A1"));
System.out.println(productos.contains(new Producto("A1")));   // true
```

Para ordenar se indica el criterio con un `Comparator`:

```java
List<String> nombres = new ArrayList<>(List.of("Carla", "Ana", "Beto"));
nombres.sort(Comparator.comparing(String::length));
System.out.println(nombres);   // [Ana, Beto, Carla]
```

## 7. Lista enlazada simple

Una **lista enlazada** está formada por nodos. Cada nodo tiene un dato y una referencia al siguiente. El último apunta a `null`.

```mermaid
flowchart LR
    C["cabeza"] --> A["60"] --> B["20"] --> D["90"] --> N["null"]
```

```java
class Nodo {
    Integer dato;
    Nodo siguiente;

    Nodo(Integer dato) {
        this.dato = dato;
    }
}
```

La lista solo guarda la **cabeza**. Para llegar a cualquier otro nodo hay que recorrerla.

### Recorrer y buscar

1. Una variable temporal empieza en la cabeza.
2. Mientras no sea `null`, se revisa el dato.
3. Si es el buscado, se termina. Si no, se avanza con `temp = temp.siguiente`.

### Insertar

| Lugar | Qué se cambia |
|---|---|
| Al inicio | El nuevo apunta a la cabeza y pasa a ser la cabeza |
| Al final | El último apunta al nuevo |
| En medio | El nuevo apunta al siguiente y el anterior apunta al nuevo |

El orden importa. Si primero se cambia el anterior, se pierde la referencia al resto de la lista.

### Eliminar

El nodo anterior se salta al que se elimina. Si es la cabeza, no hay anterior y la nueva cabeza es el siguiente:

```java
class Lista {
    Nodo cabeza;

    void insertarAlInicio(Integer dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    boolean eliminar(Integer dato) {
        Nodo anterior = null;
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.dato.equals(dato)) {
                if (anterior == null) {
                    cabeza = temp.siguiente;
                } else {
                    anterior.siguiente = temp.siguiente;
                }
                return true;
            }
            anterior = temp;
            temp = temp.siguiente;
        }
        return false;
    }
}
```

### Casos que siempre hay que probar

- La lista vacía.
- La lista con un solo nodo.
- El primero, el último y uno de en medio.
- Un dato que no existe.

### Comparación con un arreglo

| | Arreglo | Lista enlazada |
|---|---|---|
| Leer la posición `i` | O(1) | O(n) |
| Insertar o eliminar al inicio | O(n) | O(1) |
| Tamaño | Fijo | Crece con cada nodo |
| Memoria por elemento | Solo el dato | El dato y la referencia |

## 8. Listas dobles y circulares

**Doblemente enlazada.** Cada nodo conoce al siguiente y al anterior. Se puede recorrer en los dos sentidos y eliminar un nodo sin buscar al anterior.

```mermaid
flowchart LR
    A["10"] <--> B["20"] <--> C["30"]
```

**Circular.** El último nodo apunta al primero en lugar de a `null`.

```mermaid
flowchart LR
    A["10"] --> B["20"] --> C["30"] --> A
```

| Tipo | Ventaja | Cuidado | Ejemplo |
|---|---|---|---|
| Simple | Usa menos memoria | Solo avanza | Base de una pila |
| Doble | Avanza y retrocede | Hay que actualizar dos referencias por nodo | Historial del navegador |
| Circular | Al terminar vuelve a empezar | El ciclo se detiene al volver a la cabeza, no con `null` | Turnos de un juego, reproducción continua |

`LinkedList` de Java es una lista doblemente enlazada.

## 9. Preguntas de repaso

<details><summary>¿Qué colección usarías para guardar los correos registrados en un sistema?</summary>

`HashSet`, si solo hay que saber si un correo existe. `HashMap`, si a partir del correo hay que obtener al usuario.

</details>

<details><summary>¿Por qué add(i, x) en medio es O(n) en las dos listas?</summary>

`ArrayList` llega de inmediato, pero mueve los elementos siguientes. `LinkedList` no mueve nada, pero tiene que recorrer los nodos hasta la posición.

</details>

<details><summary>¿Qué pasa al usar put con una clave que ya existe?</summary>

El valor nuevo reemplaza al anterior, y `put` devuelve el que se reemplazó.

</details>

<details><summary>¿Qué ocurre si una clase define equals pero no hashCode?</summary>

Dos objetos iguales pueden caer en casillas distintas. `HashSet` guardaría los dos y `HashMap` no encontraría la clave.

</details>

<details><summary>En una lista enlazada simple, ¿por qué hacen falta dos variables para eliminar?</summary>

Porque hay que cambiar la referencia del nodo anterior y la lista no permite retroceder.

</details>

## 10. Para profundizar

- [Colecciones](https://docs.oracle.com/javase/tutorial/collections/index.html), en el tutorial oficial de Java.
- [Genéricos](https://docs.oracle.com/javase/tutorial/java/generics/index.html), en el tutorial oficial de Java.
- [LinkedHashMap](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashMap.html), en la documentación de Java 17.

Siguiente tema: [Unidad 4 — Pilas y colas](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
