# Conjuntos

Practica las tres implementaciones de `Set` en Java: colecciones que no aceptan elementos repetidos.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Usar `HashSet` | [ExampleHashSet.java](Conjuntos/src/ExampleHashSet.java) | Cumple |
| Usar `LinkedHashSet` | [ExampleLinkedHashSet.java](Conjuntos/src/ExampleLinkedHashSet.java) | Cumple |
| Usar `TreeSet` | [ExampleTreeSet.java](Conjuntos/src/ExampleTreeSet.java) | Cumple |
| Comparar las tres | [Comparación](#comparación) | Cumple parcialmente: corregido |

## Cómo funciona

Cada programa agrega un elemento repetido a propósito. Ninguno de los tres lo guarda dos veces; lo que cambia es el orden:

| Se agregan | Conjunto | Resultado |
|---|---|---|
| guanabana, manzana, pera, guayaba, sandia, manzana | `HashSet` | `[guanabana, manzana, pera, guayaba, sandia]` |
| perro, gorila, iguana, aguila, perro | `LinkedHashSet` | `[perro, gorila, iguana, aguila]` |
| 50, 10, 15, 3, 32, 10 | `TreeSet` | `[3, 10, 15, 32, 50]` |

El orden del `HashSet` coincide aquí con el de inserción por casualidad. Java no lo garantiza.

### Comparación

| | `HashSet` | `LinkedHashSet` | `TreeSet` |
|---|---|---|---|
| Orden | Ninguno garantizado | El de inserción | De menor a mayor, o el que indique un comparador |
| Cómo guarda los datos | Tabla *hash* | Tabla *hash* con enlaces entre elementos | Árbol balanceado |
| Agregar, buscar y eliminar | O(1) en promedio | O(1) en promedio | O(log n) |
| Memoria medida por elemento | 41.6 bytes | 49.5 bytes | 40.0 bytes |
| Ejemplos | Palabras distintas de un texto, códigos de productos | Páginas visitadas, respuestas de un cuestionario | Eventos en orden alfabético, precios de menor a mayor |

La memoria se midió con un millón de números en una sola computadora.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Conjuntos/src/*.java
java -cp out ExampleHashSet
java -cp out ExampleLinkedHashSet
java -cp out ExampleTreeSet
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los programas son correctos; en la comparación original había dos datos por ajustar.
**Comprobado con:** ejecución de los tres programas y medición de memoria.

### Lo que está bien

- Agrega un repetido en cada ejemplo para demostrar la regla principal de `Set`.
- Muestra que un `Set` no tiene posiciones y cómo copiarlo a una lista cuando se necesitan.

### Errores y cómo corregirlos

> **`TreeSet` no es el que ocupa más memoria.**
> **Por qué está mal:** la comparación original lo decía por su estructura de árbol. En la medición, el que más ocupa es `LinkedHashSet`, porque suma los enlaces de orden a la tabla *hash*.
> **Cómo mejorarlo:** la tabla de arriba usa los valores medidos. Lo que sí cuesta más en `TreeSet` es el tiempo de cada operación.

> **`TreeSet` no sirve para guardar puntajes.**
> **Por qué está mal:** se proponía como ejemplo "almacenar puntajes de jugadores". Si dos personas obtienen 90 puntos, el segundo 90 se descarta por repetido.
> **Cómo mejorarlo:** guardar una lista de jugadores y ordenarla por puntaje.

### Mejoras opcionales

- [ExampleHashSet.java](Conjuntos/src/ExampleHashSet.java#L19), línea 19: usa `print` sin separación y todo queda pegado (`Fruta: guanabanaFruta: manzana…`). Con `println` cada fruta ocupa su línea.

## Conceptos para repasar

- [Conjuntos](../../Guia%20de%20estudio%20-%20Teoria.md#4-conjuntos)
- [Comparar objetos](../../Guia%20de%20estudio%20-%20Teoria.md#6-comparar-objetos)

[Volver a los trabajos](../README.md)
