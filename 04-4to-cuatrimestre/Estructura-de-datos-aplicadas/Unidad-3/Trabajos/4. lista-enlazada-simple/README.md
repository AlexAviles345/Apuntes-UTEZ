# Lista enlazada simple

Construye una lista enlazada desde cero, sin las colecciones de Java. Permite insertar al final, mostrar y buscar.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Representar un nodo | [Nodo.java](SingleSimpleList/src/Nodo.java) | Cumple |
| Insertar al final | [`insertar`](SingleSimpleList/src/SinglyLinkedList.java#L8) | Cumple |
| Mostrar la lista | [`mostrar`](SingleSimpleList/src/SinglyLinkedList.java#L26) | Cumple |
| Buscar un dato | [`buscar`](SingleSimpleList/src/SinglyLinkedList.java#L36) | Cumple parcialmente |

## Cómo funciona

Cada nodo guarda un dato y una referencia al siguiente. La lista solo conoce el primero, llamado **cabeza**:

```mermaid
flowchart LR
    C["cabeza"] --> A["10"] --> B["20"] --> D["30"] --> N["null"]
```

Todas las operaciones usan el mismo recorrido: una variable `temp` empieza en la cabeza y avanza con `temp = temp.siguiente`.

- **Insertar** se detiene cuando `temp.siguiente` es `null`, porque necesita el último nodo.
- **Mostrar y buscar** se detienen cuando `temp` es `null`, porque deben revisar todos.

```text
10->20->30->null
El dato 20 si existe en la lista
El dato 25 no existe en la lista
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out SingleSimpleList/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Funciona con los datos del programa, pero la búsqueda falla con números mayores que 127.
**Comprobado con:** lista vacía, búsquedas con y sin resultado, y los datos 100 y 1000.

### Lo que está bien

- Revisa el caso de la lista vacía antes de recorrerla.
- La condición del ciclo cambia según lo que necesita cada método.

### Errores y cómo corregirlos

> **La búsqueda compara con `==`.** [SinglyLinkedList.java](SingleSimpleList/src/SinglyLinkedList.java#L45), línea 45.
> **Por qué está mal:** `dato` es un `Integer`, es decir, un objeto. `==` revisa si son **el mismo objeto**, no si valen lo mismo. Java reutiliza los objetos de -128 a 127, así que con 20 parece funcionar. Al insertar 1000 y buscar 1000 responde que no existe.
> **Cómo mejorarlo:** comparar con `equals`.
>
> ```java
> if (temp.dato.equals(dato)) {
> ```

### Mejoras opcionales

- `insertar` recorre toda la lista cada vez. Guardar también una referencia al último nodo lo evita.
- `buscar` imprime y además devuelve un `boolean`. Si solo devuelve el resultado, quien llama al método decide qué mostrar.
- Los atributos de `Nodo` y la cabeza pueden ser privados.

## Conceptos para repasar

- [Lista enlazada simple](../../Guia%20de%20estudio%20-%20Teoria.md#7-lista-enlazada-simple)
- [Comparar objetos](../../Guia%20de%20estudio%20-%20Teoria.md#6-comparar-objetos)

[Volver a los trabajos](../README.md)
