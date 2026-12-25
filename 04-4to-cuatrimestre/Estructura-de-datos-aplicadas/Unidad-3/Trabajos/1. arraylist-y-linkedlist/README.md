# ArrayList y LinkedList

Compara las dos listas principales de Java y practica sus operaciones. Incluye un ejemplo de clase genérica.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Crear una clase genérica | [Box.java](ClasesGenericas/src/Box.java) | Cumple |
| Agregar, obtener, insertar y eliminar en un `ArrayList` | [ExampleArrayList.java](Listas/src/ExampleArrayList.java#L7), líneas 7 a 30 | Cumple |
| Las mismas operaciones en un `LinkedList` | [ExampleArrayList.java](Listas/src/ExampleArrayList.java#L34), líneas 34 a 50 | Cumple |
| Cuadro comparativo de las dos listas | [Comparación](#comparación) | Cumple parcialmente: corregido |

## Cómo funciona

**Clase genérica.** `Box<T>` guarda un objeto de cualquier tipo. El tipo se elige al crearla: `Box<String>` solo acepta textos y `Box<Integer>` solo números.

**Listas.** Las dos variables se declaran como `List<String>`. Cambiar de una implementación a otra solo requiere modificar lo que está después de `new`.

```java
List<String> frutas = new ArrayList<>();
List<String> frutasLink = new LinkedList<>();
```

### Comparación

| | `ArrayList` | `LinkedList` |
|---|---|---|
| Cómo guarda los datos | Un arreglo que crece cuando se llena | Nodos enlazados al anterior y al siguiente |
| Leer por posición | Rápido: va directo | Lento: avanza nodo por nodo |
| Agregar al final | Rápido | Rápido |
| Agregar al inicio | Lento: recorre todos los elementos un lugar | Rápido |
| Agregar en medio por posición | Mueve la mitad de los elementos | Primero tiene que llegar hasta ahí |
| Memoria | Menor | Mayor: cada nodo guarda dos referencias |
| Otros usos | Lectura frecuente | También funciona como cola y como pila |
| Ejemplos | Lista de compras, agenda de contactos, lista de reproducción | Turnos de atención, historial de navegación |

Medición con un millón de números en una sola computadora:

| Operación | `ArrayList` | `LinkedList` |
|---|---|---|
| 200 lecturas en medio | 0.1 ms | 200 ms |
| 200 inserciones en medio | 15 a 40 ms | 191 a 217 ms |
| 200 inserciones al inicio | 49 a 80 ms | menos de 0.1 ms |
| Memoria de la lista por elemento | 4.8 bytes | 24 bytes |

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Listas/src/*.java
java -cp out ExampleArrayList
```

La clase genérica se ejecuta con `javac -encoding UTF-8 -d out ClasesGenericas/src/*.java` y `java -cp out App`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El código es correcto. El cuadro comparativo original tenía un error importante.
**Comprobado con:** ejecución de los dos programas y medición de tiempo y memoria.

### Lo que está bien

- Practica las mismas operaciones en las dos listas, así que se pueden comparar.
- Declara las variables con la interfaz `List`.

### Errores y cómo corregirlos

> **Las diferencias estaban invertidas en el cuadro.**
> **Por qué está mal:** decía que `LinkedList` es más rápida para leer por índice y ocupa menos memoria, y que `ArrayList` ocupa más "debido a los nodos". Es al revés: los nodos son de `LinkedList`, y `ArrayList` es la que lee por índice directamente.
> **Cómo mejorarlo:** la tabla de [Comparación](#comparación) ya está corregida.

> **El comentario llama *arrow function* a `<>`.** [ExampleArrayList.java](Listas/src/ExampleArrayList.java#L7), líneas 7 y 34.
> **Por qué está mal:** `<>` es el **operador diamante**. Le pide a Java deducir el tipo que ya se escribió a la izquierda. Las funciones flecha se escriben con `->`.
> **Cómo mejorarlo:** `// operador diamante: Java deduce que es <String>`.

### Mejoras opcionales

- En una lista de enteros, `remove(1)` elimina la **posición** 1. Para eliminar el número 1 se escribe `remove(Integer.valueOf(1))`.

## Conceptos para repasar

- [Genéricos](../../Guia%20de%20estudio%20-%20Teoria.md#1-genéricos)
- [ArrayList y LinkedList](../../Guia%20de%20estudio%20-%20Teoria.md#3-arraylist-y-linkedlist)

[Volver a los trabajos](../README.md)
