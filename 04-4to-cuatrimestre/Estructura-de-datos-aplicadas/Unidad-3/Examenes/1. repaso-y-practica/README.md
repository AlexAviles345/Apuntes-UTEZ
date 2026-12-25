# Examen de la Unidad 3: lista enlazada

Dos versiones de una lista enlazada simple con búsqueda por posición, eliminación e inserción en cualquier lugar.

## Objetivo

| Requisito | `examen` | `prueba2Examen` |
|---|---|---|
| Insertar al final y mostrar | [Líneas 8 a 34](examen/src/SinglyLinkedList.java#L8): cumple | [Líneas 8 a 38](prueba2Examen/src/SinglyLinkedList.java#L8): cumple |
| Buscar y devolver la posición | [Línea 36](examen/src/SinglyLinkedList.java#L36): cumple parcialmente | [Línea 40](prueba2Examen/src/SinglyLinkedList.java#L40): cumple parcialmente |
| Eliminar un dato | [Línea 56](examen/src/SinglyLinkedList.java#L56): cumple parcialmente | [Línea 58](prueba2Examen/src/SinglyLinkedList.java#L58): cumple parcialmente |
| Insertar en una posición | [Línea 74](examen/src/SinglyLinkedList.java#L74): cumple parcialmente | [Línea 76](prueba2Examen/src/SinglyLinkedList.java#L76): cumple parcialmente |

## Cómo funciona

Para eliminar o insertar en medio hacen falta dos variables: `temp`, el nodo actual, y `anterior`, el que está antes. Eliminar consiste en que `anterior` se salte a `temp`:

```mermaid
flowchart LR
    A["60"] -->|nuevo enlace| C["90"] --> D["100"]
    B["20 (eliminado)"] -.-> C
```

Salida de `examen`:

```text
Mostrando todo: 60->20->90->100->40->null
posicion de 90: 2
 indice de 90: 2
Eliminar el 20: 60->90->100->40->null
Insertar 35 en la posicion 2 :60->90->35->100->40->null
```

## Ejecución

Desde esta carpeta, usa `examen` o `prueba2Examen`:

```bash
javac -encoding UTF-8 -d out/examen examen/src/*.java
java -cp out/examen App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los datos del programa dan el resultado correcto, pero varios casos comunes fallan.
**Comprobado con:** eliminar el primero, el último y un dato que no existe; insertar al inicio, al final, fuera de rango y en una lista vacía; y números mayores que 127.

### Lo que está bien

- La inserción en la posición 0 actualiza la cabeza.
- Devuelve -1 cuando el dato no existe.
- La segunda versión separa la búsqueda de los mensajes.

### Errores y cómo corregirlos

> **Eliminar el primer elemento cierra el programa.** [examen, línea 65](examen/src/SinglyLinkedList.java#L65) y [prueba2Examen, línea 67](prueba2Examen/src/SinglyLinkedList.java#L67).
> **Por qué está mal:** antes de la cabeza no hay nodo, así que `anterior` es `null`. Usarlo lanza `NullPointerException`.
> **Cómo mejorarlo:** si no hay anterior, la nueva cabeza es el siguiente nodo.
>
> ```java
> if (anterior == null) {
>     cabeza = temp.siguiente;
> } else {
>     anterior.siguiente = temp.siguiente;
> }
> ```

> **Buscar y eliminar comparan con `==`.** [examen, líneas 45 y 64](examen/src/SinglyLinkedList.java#L45); [prueba2Examen, líneas 48 y 66](prueba2Examen/src/SinglyLinkedList.java#L48).
> **Por qué está mal:** compara objetos `Integer`, no sus valores. Con números mayores que 127 no los encuentra.
> **Cómo mejorarlo:** `temp.dato.equals(dato)`.

> **Una posición fuera de rango se comporta distinto en cada versión.** [examen, línea 92](examen/src/SinglyLinkedList.java#L92) y [prueba2Examen, línea 86](prueba2Examen/src/SinglyLinkedList.java#L86).
> **Por qué está mal:** con el índice 9 en una lista de 5, la primera versión agrega al final sin avisar. Si la lista está vacía y el índice es 1, se cierra con `NullPointerException`. La segunda no inserta nada, ni siquiera cuando se pide el lugar que sigue al último, que es válido.
> **Cómo mejorarlo:** avanzar hasta el nodo anterior e informar si se pudo insertar.
>
> ```java
> public boolean insertarEn(int index, Integer dato) {
>     if (index < 0) {
>         return false;
>     }
>     Nodo nuevo = new Nodo(dato);
>     if (index == 0) {
>         nuevo.siguiente = cabeza;
>         cabeza = nuevo;
>         return true;
>     }
>     Nodo anterior = cabeza;
>     for (int i = 0; i < index - 1 && anterior != null; i++) {
>         anterior = anterior.siguiente;
>     }
>     if (anterior == null) {
>         return false;
>     }
>     nuevo.siguiente = anterior.siguiente;
>     anterior.siguiente = nuevo;
>     return true;
> }
> ```

### Casos que conviene probar

| Caso | Resultado esperado |
|---|---|
| Eliminar el primero, el último y el único elemento | La lista queda bien enlazada |
| Eliminar un dato que no existe | No cambia nada |
| Insertar en 0, en medio y al final | Conserva el orden |
| Insertar en una posición negativa o mayor que el tamaño | Se rechaza |
| Usar cualquier operación en una lista vacía | No se cierra |

## Conceptos para repasar

- [Lista enlazada simple](../../Guia%20de%20estudio%20-%20Teoria.md#7-lista-enlazada-simple)
- [Comparar objetos](../../Guia%20de%20estudio%20-%20Teoria.md#6-comparar-objetos)

[Volver a los trabajos](../../Trabajos/README.md)
