# Árbol binario de búsqueda

Construye un árbol que mantiene los números ordenados. La segunda versión agrega la búsqueda.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Insertar valores | [`insertarRecursivo`](ArbolBinario/src/ArbolBinario.java#L12) | Cumple |
| Recorrer en orden | [`recorrerInordenRecursivo`](ArbolBinario/src/ArbolBinario.java#L30) | Cumple |
| Buscar un valor | [`buscarRecursivo`](ArbolBinarioConBusqueda/src/ArbolBinario.java#L44) | Cumple |

## Cómo funciona

Cada nodo tiene un valor y hasta dos hijos. Los menores van a la izquierda y los mayores a la derecha. El programa construye este árbol:

```mermaid
flowchart TD
    A(("50")) --> B(("30"))
    A --> C(("70"))
    B --> D(("20"))
    B --> E(("40"))
    C --> F(("60"))
    C --> G(("80"))
```

- **Insertar.** Compara con el nodo actual y baja por el lado que corresponde hasta encontrar un lugar vacío.
- **Recorrer en orden.** Visita la izquierda, el nodo y la derecha. Por eso los números salen ordenados.
- **Buscar.** Para el 40 revisa 50, 30 y 40: tres comparaciones en lugar de siete.

```text
20 30 40 50 60 70 80 
El 40 existe en el arbol? = true
El 45 existe en el arbol? = false
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out ArbolBinarioConBusqueda/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** búsquedas con y sin resultado, árbol vacío, valores repetidos y miles de inserciones al azar y en orden.

### Lo que está bien

- Los métodos públicos ocultan la recursión: quien usa el árbol no necesita conocer los nodos.
- La búsqueda descarta una rama completa en cada paso.

### Mejoras opcionales

- **Valores repetidos.** Se guardan del lado derecho, así que insertar 50 dos veces lo imprime dos veces. Si el árbol debe funcionar como un conjunto, hay que ignorar el valor cuando es igual al del nodo.
- **Datos ya ordenados.** Al insertar 1, 2, 3… cada número queda a la derecha del anterior y el árbol se convierte en una lista. Con 1,000 números en orden la altura fue 1,000; al azar fue 20. Alrededor de 18,000 inserciones en orden se agotó la pila de llamadas (`StackOverflowError`). Los árboles balanceados evitan este problema.
- **Operaciones que faltan.** Eliminar es el siguiente paso natural; el procedimiento está en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#6-eliminar-un-nodo).

## Conceptos para repasar

- [Árbol binario de búsqueda](../../Guia%20de%20estudio%20-%20Teoria.md#3-árbol-binario-de-búsqueda)
- [Recorridos](../../Guia%20de%20estudio%20-%20Teoria.md#5-recorridos)
- [Equilibrio](../../Guia%20de%20estudio%20-%20Teoria.md#7-equilibrio)

[Volver a los trabajos](../README.md)
