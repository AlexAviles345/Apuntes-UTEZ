# Métodos de ordenamiento

Cuatro programas que ordenan un arreglo de menor a mayor, cada uno con un método distinto.

## Objetivo

| Método | Código | Estado |
|---|---|---|
| Quicksort | [Operaciones.java](QuickSort/src/Operaciones.java) | Cumple |
| Inserción (*insertion sort*) | [Operaciones.java](InsertionSort/src/Operaciones.java) | Cumple |
| Selección (*selection sort*) | [Operaciones.java](SelectionSort/src/Operaciones.java) | Cumple |
| Burbuja (*bubble sort*) | [Operaciones.java](BurbleSort/src/Operaciones.java) | Cumple |

## Cómo funciona

| Método | Idea |
|---|---|
| Quicksort | Elige un pivote, pone los menores a su izquierda y los mayores a su derecha, y repite con cada lado |
| Inserción | Toma el siguiente número y lo acomoda entre los que ya están ordenados |
| Selección | Busca el menor de los que faltan y lo pone en la siguiente posición |
| Burbuja | Compara vecinos y los intercambia hasta que una vuelta termina sin cambios |

Así trabaja la primera partición de Quicksort. El pivote es el último número, 6:

```text
Entrada:   [9, 7, 5, 11, 12, 2, 14, 3, 10, 6]
Partición: [5, 2, 3, 6, 12, 7, 14, 9, 10, 11]
            menores  ^  mayores
```

El 6 ya quedó en su lugar definitivo. Después se ordenan `[5, 2, 3]` y `[12, 7, 14, 9, 10, 11]` por separado.

### Tiempos medidos

Se ordenaron 20,000 números con cada programa. Los tiempos son de una sola computadora y sirven para comparar, no como referencia general.

| Método | Al azar | Ya ordenados | En orden inverso |
|---|---|---|---|
| Quicksort | 1.3 ms | `StackOverflowError` | `StackOverflowError` |
| Inserción | 84 ms | 55 ms | 112 ms |
| Selección | 84 ms | 42 ms | 70 ms |
| Burbuja | 593 ms | 0.02 ms | 550 ms |

## Ejecución

Desde esta carpeta, cambia el nombre por el del método que quieras probar:

```bash
javac -encoding UTF-8 -d out/QuickSort QuickSort/src/*.java
java -cp out/QuickSort App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** 2,000 arreglos al azar por método, con números negativos y repetidos, comparados con `Arrays.sort`. No hubo diferencias. También se midió el tiempo con 20,000 números.

### Lo que está bien

- Los cuatro ordenan correctamente, incluso con repetidos y arreglos vacíos.
- Burbuja se detiene cuando ya no hay cambios.
- Los comentarios explican qué hace cada intercambio.

### Errores y cómo corregirlos

> **Quicksort falla con muchos datos ya ordenados.** [Operaciones.java](QuickSort/src/Operaciones.java#L16), línea 16.
> **Por qué está mal:** el pivote siempre es el último. Si el arreglo ya está ordenado, ese es el mayor y todos los demás quedan de un lado. La recursión baja un nivel por cada elemento y con 20,000 se agota la pila de llamadas.
> **Cómo mejorarlo:** usar el elemento central como pivote. Basta moverlo al final antes de empezar.
>
> ```java
> int medio = inicio + (fin - inicio) / 2;
> int aux = array[medio];
> array[medio] = array[fin];
> array[fin] = aux;
> int pivote = array[fin];
> ```

### Mejoras opcionales

- Inserción sigue comparando después de encontrar el lugar correcto. Con un `break` cuando `array[j] <= extract` deja de recorrer lo que ya está ordenado:

  ```java
  int j = i - 1;
  while (j >= 0 && array[j] > extract) {
      array[j + 1] = array[j];
      j--;
  }
  array[j + 1] = extract;
  ```

- En burbuja, la variable `ordenado` vale `true` cuando hubo un cambio, es decir, cuando todavía **no** está ordenado. `huboCambios` describe mejor su valor.
- El nombre en inglés es *bubble sort*; la carpeta conserva el nombre original, `BurbleSort`.

## Conceptos para repasar

- [Algoritmos de ordenamiento](../../Guia%20de%20estudio%20-%20Teoria.md#7-algoritmos-de-ordenamiento)
- [Comparación de los cuatro métodos](../../Guia%20de%20estudio%20-%20Teoria.md#8-comparación-de-los-cuatro-métodos)

[Volver a los trabajos](../README.md)
