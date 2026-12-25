# Estructura de datos aplicadas

La materia explica cómo organizar la información dentro de un programa. Empieza con la recursividad y los arreglos, sigue con las colecciones de Java y construye desde cero listas, pilas, colas y árboles.

**Cuatrimestre:** 4to
**Tecnologías:** Java 17, Spring Boot y MySQL

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Conceptos básicos y recursividad | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Arreglos y ordenamiento | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Listas, conjuntos y mapas | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) · [Examen](Unidad-3/Examenes/1.%20repaso-y-practica/README.md) |
| 4 | Pilas y colas | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-4/Trabajos/README.md) · [Examen](Unidad-4/Examenes/1.%20intercalar-pila-y-cola/README.md) |
| 5 | Árboles binarios | [Teoría](Unidad-5/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-5/Trabajos/README.md) |
| 1 a 5 | Proyecto integrador | [Supermercado](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Factorial](Unidad-1/Trabajos/1.%20factorial/README.md) | Recursión y ciclo para el mismo problema | Cumple parcialmente |
| 1 | [Invertir una cadena](Unidad-1/Trabajos/2.%20invertir-cadena/README.md) | Recursión con texto | Cumple |
| 1 | [Fibonacci](Unidad-1/Trabajos/3.%20fibonacci/README.md) | Costo de repetir llamadas | Cumple parcialmente |
| 1 | [Ejercicios de recursividad](Unidad-1/Trabajos/4.%20ejercicios-de-recursividad/README.md) | Casos base y recursivos | Cumple parcialmente |
| 2 | [Arreglos y foreach](Unidad-2/Trabajos/1.%20arreglos-y-foreach/README.md) | Recorrer, sumar y buscar el mayor | Cumple parcialmente |
| 2 | [Agenda de contactos](Unidad-2/Trabajos/2.%20agenda-de-contactos/README.md) | Agregar, buscar y eliminar en un arreglo de objetos | Cumple parcialmente |
| 2 | [Operaciones con arreglos](Unidad-2/Trabajos/3.%20operaciones-con-arreglos/README.md) | Concatenar, quitar duplicados y producto escalar | Cumple parcialmente |
| 2 | [Arreglos bidimensionales](Unidad-2/Trabajos/4.%20arreglos-bidimensionales/README.md) | Suma, producto y diagonal de matrices | Cumple parcialmente |
| 2 | [Métodos de ordenamiento](Unidad-2/Trabajos/5.%20metodos-de-ordenamiento/README.md) | Quicksort, inserción, selección y burbuja | Cumple |
| 3 | [ArrayList y LinkedList](Unidad-3/Trabajos/1.%20arraylist-y-linkedlist/README.md) | Genéricos y operaciones con listas | Cumple parcialmente |
| 3 | [Conjuntos](Unidad-3/Trabajos/2.%20conjuntos/README.md) | `HashSet`, `LinkedHashSet` y `TreeSet` | Cumple parcialmente |
| 3 | [Mapas](Unidad-3/Trabajos/3.%20mapas/README.md) | `HashMap` y `TreeMap` | Cumple |
| 3 | [Lista enlazada simple](Unidad-3/Trabajos/4.%20lista-enlazada-simple/README.md) | Nodos, recorrido y búsqueda | Cumple parcialmente |
| 3 | [Repaso y práctica](Unidad-3/Examenes/1.%20repaso-y-practica/README.md) | Examen: insertar y eliminar en una lista enlazada | Cumple parcialmente |
| 4 | [Pilas](Unidad-4/Trabajos/1.%20pilas/README.md) | Pila de Java, pila propia y paréntesis balanceados | Cumple parcialmente |
| 4 | [Colas](Unidad-4/Trabajos/2.%20colas/README.md) | Cola de Java y cola circular propia | Cumple |
| 4 | [Rotar una cola](Unidad-4/Trabajos/3.%20rotar-cola/README.md) | Mover los primeros elementos al final | Cumple parcialmente |
| 4 | [Turnos de clínica](Unidad-4/Trabajos/4.%20turnos-de-clinica/README.md) | Simulación con la cola propia | Cumple |
| 4 | [Palíndromo](Unidad-4/Trabajos/5.%20palindromo/README.md) | Comparar una pila con una cola | Cumple parcialmente |
| 4 | [Invertir una frase](Unidad-4/Trabajos/6.%20invertir-frase/README.md) | Cambiar el orden de las palabras | Cumple |
| 4 | [Invertir una cola](Unidad-4/Trabajos/7.%20invertir-cola/README.md) | Pila como estructura de apoyo | Cumple parcialmente |
| 4 | [Separar pares e impares](Unidad-4/Trabajos/8.%20separar-pares-e-impares/README.md) | Elegir la estructura según el dato | Cumple |
| 4 | [Intercalar una pila y una cola](Unidad-4/Examenes/1.%20intercalar-pila-y-cola/README.md) | Examen: combinar dos estructuras | Cumple parcialmente |
| 5 | [Árbol binario de búsqueda](Unidad-5/Trabajos/1.%20arbol-binario-de-busqueda/README.md) | Insertar, recorrer y buscar con recursión | Cumple |
| 1 a 5 | [Supermercado](Proyecto-integrador/README.md) | Pila y cola propias en una API | Cumple parcialmente |

## Cómo ejecutar los programas

Los programas de consola necesitan un JDK 17 o posterior. Cada README indica sus comandos; casi todos siguen este formato, desde la carpeta del trabajo:

```bash
javac -encoding UTF-8 -d out Proyecto/src/*.java
java -cp out App
```

`Proyecto` es el nombre de la carpeta que contiene `src`. En algunos trabajos hay varias, y cada una es un programa independiente.

El proyecto integrador necesita además Maven y MySQL. Sus pasos están en su [README](Proyecto-integrador/README.md#ejecución).
