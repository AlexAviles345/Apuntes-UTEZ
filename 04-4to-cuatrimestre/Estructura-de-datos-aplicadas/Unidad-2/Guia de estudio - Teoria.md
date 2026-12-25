# Unidad 2 — Arreglos

Explica cómo guardar varios valores en un arreglo, trabajar con matrices y ordenar los datos con cuatro métodos.

## Tabla de Contenidos

1. [Arreglos de una dimensión](#1-arreglos-de-una-dimensión)
2. [Recorrer un arreglo](#2-recorrer-un-arreglo)
3. [Imprimir, copiar y comparar](#3-imprimir-copiar-y-comparar)
4. [Operaciones frecuentes](#4-operaciones-frecuentes)
5. [Arreglos de dos dimensiones](#5-arreglos-de-dos-dimensiones)
6. [Operaciones con matrices](#6-operaciones-con-matrices)
7. [Algoritmos de ordenamiento](#7-algoritmos-de-ordenamiento)
8. [Comparación de los cuatro métodos](#8-comparación-de-los-cuatro-métodos)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Arreglos de una dimensión

Un **arreglo** guarda varios valores del mismo tipo, uno junto al otro en la memoria. Su tamaño se define al crearlo y no cambia.

```java
int[] vacio = new int[5];           // cinco ceros
int[] edades = {18, 20, 19};        // tres valores conocidos
edades[1] = 21;                     // cambia el segundo
System.out.println(edades.length);  // 3
```

La primera posición es 0 y la última es `length - 1`:

| Posición | 0 | 1 | 2 |
|---|---|---|---|
| Valor | 18 | 21 | 19 |

Pedir una posición que no existe lanza `ArrayIndexOutOfBoundsException`.

Al crear un arreglo con `new`, Java lo llena con un valor inicial: 0 en los números, `false` en `boolean` y `null` en los objetos. Un arreglo de objetos recién creado **no contiene objetos**, solo espacios vacíos.

| Ventajas | Desventajas |
|---|---|
| Acceso directo a cualquier posición: O(1) | El tamaño es fijo |
| Poca memoria adicional | Para crecer hay que crear otro y copiar los datos |
| Fáciles de usar si se conoce la cantidad | Insertar o eliminar en medio obliga a mover elementos |

## 2. Recorrer un arreglo

```java
int[] numeros = {4, 9, 1, 2, 7};

for (int i = 0; i < numeros.length; i++) {
    System.out.println("Posición " + i + ": " + numeros[i]);
}

for (int numero : numeros) {
    System.out.println(numero);
}
```

| | `for` | *for-each* |
|---|---|---|
| Conoce la posición | Sí | No |
| Puede cambiar los elementos | Sí | No: la variable es una copia |
| Puede ir hacia atrás o saltar | Sí | No |
| Riesgo de salirse del arreglo | Sí | No |

La condición es `i < length`. Con `i <= length` el último paso se sale del arreglo.

## 3. Imprimir, copiar y comparar

Un arreglo es un objeto. Al imprimirlo aparece su tipo y su código *hash*, no su contenido:

| Texto | Significado |
|---|---|
| `[` | Es un arreglo |
| `I` | De `int`. Otros: `D` es `double`, `Z` es `boolean`, `Ljava.lang.String;` es `String` |
| `@5acf9800` | Código *hash* en hexadecimal |

La clase `Arrays` resuelve las tareas más comunes:

```java
import java.util.Arrays;

int[] original = {3, 1, 2};
int[] copia = Arrays.copyOf(original, original.length);
int[] masGrande = Arrays.copyOf(original, 5);

System.out.println(Arrays.toString(original));        // [3, 1, 2]
System.out.println(Arrays.toString(masGrande));       // [3, 1, 2, 0, 0]
System.out.println(original == copia);                // false
System.out.println(Arrays.equals(original, copia));   // true
```

| Método | Qué hace |
|---|---|
| `Arrays.toString(a)` | Lo convierte en texto; para matrices, `deepToString` |
| `Arrays.copyOf(a, n)` | Copia los primeros `n`; rellena si faltan |
| `Arrays.equals(a, b)` | Compara el contenido |
| `Arrays.fill(a, v)` | Pone el mismo valor en todas las posiciones |
| `Arrays.sort(a)` | Lo ordena |
| `Arrays.binarySearch(a, v)` | Busca en un arreglo **ya ordenado** |

## 4. Operaciones frecuentes

**Encontrar el mayor.** Se empieza con el primer elemento, no con 0. De lo contrario falla cuando todos son negativos.

```java
static int mayor(int[] datos) {
    int mayor = datos[0];
    for (int dato : datos) {
        if (dato > mayor) {
            mayor = dato;
        }
    }
    return mayor;
}
```

**Insertar y eliminar.** Cuando no se usa todo el arreglo, un contador dice cuántos elementos hay. Al eliminar, los siguientes avanzan un lugar:

```java
static int eliminar(int[] datos, int cantidad, int posicion) {
    for (int i = posicion; i < cantidad - 1; i++) {
        datos[i] = datos[i + 1];
    }
    return cantidad - 1;
}
```

**Concatenar.** Se crea un arreglo con la suma de los tamaños y se copian los dos:

```java
static int[] concatenar(int[] a, int[] b) {
    int[] resultado = Arrays.copyOf(a, a.length + b.length);
    for (int i = 0; i < b.length; i++) {
        resultado[a.length + i] = b[i];
    }
    return resultado;
}
```

**Producto escalar.** Multiplica cada pareja y suma los resultados. Da un número, y los dos arreglos deben medir lo mismo:

```math
[8, 9, 6] \cdot [8, 7, 9] = 8 \times 8 + 9 \times 7 + 6 \times 9 = 181
```

**Costos:**

| Operación | Costo |
|---|---|
| Leer o cambiar una posición | O(1) |
| Buscar un valor | O(n) |
| Buscar en un arreglo ordenado, con búsqueda binaria | O(log n) |
| Insertar o eliminar en medio | O(n) |

### Búsqueda binaria

Compara con el elemento central y descarta la mitad en cada paso. Solo sirve si el arreglo está ordenado.

```java
static int buscar(int[] ordenado, int valor) {
    int inicio = 0, fin = ordenado.length - 1;
    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        if (ordenado[medio] == valor) {
            return medio;
        }
        if (ordenado[medio] < valor) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }
    return -1;
}
```

## 5. Arreglos de dos dimensiones

Una **matriz** se usa con dos posiciones: primero la fila y después la columna.

```java
int[][] matriz = {
    {2, 5, 7},
    {4, 9, 6},
    {3, 2, 8}
};

System.out.println(matriz[1][2]);        // 6: fila 1, columna 2
System.out.println(matriz.length);       // 3 filas
System.out.println(matriz[0].length);    // 3 columnas
```

Para recorrerla se usan dos ciclos: el exterior para las filas y el interior para las columnas.

```java
for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        System.out.print(matriz[i][j] + " ");
    }
    System.out.println();
}
```

En Java, una matriz es un arreglo cuyos elementos son otros arreglos. Por eso las filas pueden medir distinto; se le llama **arreglo irregular**. Usar `matriz[i].length` en el ciclo interior funciona en los dos casos.

```java
int[][] irregular = {{1, 2, 3}, {4, 5, 6, 7}, {8, 9}};
System.out.println(irregular[2].length);   // 2
```

## 6. Operaciones con matrices

**Suma.** Se suman las posiciones iguales. Las dos matrices deben tener las mismas filas y columnas.

```math
\begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix} + \begin{bmatrix} 5 & 6 \\ 7 & 8 \end{bmatrix} = \begin{bmatrix} 6 & 8 \\ 10 & 12 \end{bmatrix}
```

**Diagonal principal.** Son las posiciones donde la fila y la columna son iguales. Basta un ciclo con `matriz[i][i]`.

**Multiplicación.** No se multiplican posiciones iguales. Cada resultado combina una **fila** de la primera con una **columna** de la segunda:

```math
\begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix} \times \begin{bmatrix} 5 & 6 \\ 7 & 8 \end{bmatrix} = \begin{bmatrix} 1 \times 5 + 2 \times 7 & 1 \times 6 + 2 \times 8 \\ 3 \times 5 + 4 \times 7 & 3 \times 6 + 4 \times 8 \end{bmatrix} = \begin{bmatrix} 19 & 22 \\ 43 & 50 \end{bmatrix}
```

Las columnas de la primera deben ser tantas como las filas de la segunda. El orden importa: A × B casi nunca es igual que B × A.

```java
static int[][] multiplicar(int[][] a, int[][] b) {
    int[][] resultado = new int[a.length][b[0].length];
    for (int i = 0; i < a.length; i++) {
        for (int j = 0; j < b[0].length; j++) {
            for (int k = 0; k < b.length; k++) {
                resultado[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    return resultado;
}
```

## 7. Algoritmos de ordenamiento

Los ejemplos ordenan `5, 2, 4, 1` de menor a mayor.

### Burbuja

Compara vecinos y los intercambia si están al revés. En cada vuelta, el mayor de los que faltan queda al final.

| Vuelta | Resultado |
|---|---|
| 1 | 2, 4, 1, **5** |
| 2 | 2, 1, **4**, **5** |
| 3 | 1, **2**, **4**, **5** |
| 4 | Sin cambios: termina |

```java
static void burbuja(int[] datos) {
    boolean huboCambios = true;
    for (int fin = datos.length - 1; fin > 0 && huboCambios; fin--) {
        huboCambios = false;
        for (int i = 0; i < fin; i++) {
            if (datos[i] > datos[i + 1]) {
                int aux = datos[i];
                datos[i] = datos[i + 1];
                datos[i + 1] = aux;
                huboCambios = true;
            }
        }
    }
}
```

### Selección

Busca el menor de los que faltan y lo intercambia con el primero sin ordenar.

| Vuelta | Menor encontrado | Resultado |
|---|---|---|
| 1 | 1 | **1**, 2, 4, 5 |
| 2 | 2 | **1**, **2**, 4, 5 |
| 3 | 4 | **1**, **2**, **4**, 5 |

```java
static void seleccion(int[] datos) {
    for (int i = 0; i < datos.length - 1; i++) {
        int menor = i;
        for (int j = i + 1; j < datos.length; j++) {
            if (datos[j] < datos[menor]) {
                menor = j;
            }
        }
        int aux = datos[i];
        datos[i] = datos[menor];
        datos[menor] = aux;
    }
}
```

### Inserción

Funciona como acomodar cartas en la mano: toma la siguiente y la coloca en su lugar entre las que ya están ordenadas.

| Paso | Se inserta | Resultado |
|---|---|---|
| 1 | 2 | **2**, **5**, 4, 1 |
| 2 | 4 | **2**, **4**, **5**, 1 |
| 3 | 1 | **1**, **2**, **4**, **5** |

```java
static void insercion(int[] datos) {
    for (int i = 1; i < datos.length; i++) {
        int actual = datos[i];
        int j = i - 1;
        while (j >= 0 && datos[j] > actual) {
            datos[j + 1] = datos[j];
            j--;
        }
        datos[j + 1] = actual;
    }
}
```

### Quicksort

Aplica [divide y vencerás](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-divide-y-vencerás):

1. Elige un **pivote**.
2. **Particiona**: los menores quedan a su izquierda y los mayores a su derecha. El pivote ya está en su lugar.
3. Repite con cada lado hasta que tenga un elemento o ninguno.

Con `9, 7, 5, 11, 12, 2, 14, 3, 10, 6` y el último número como pivote:

| Paso | Arreglo |
|---|---|
| Pivote 6 | 5, 2, 3, **6**, 12, 7, 14, 9, 10, 11 |
| Izquierda, pivote 3 | 2, **3**, 5 |
| Derecha, pivote 11 | 7, 9, 10, **11**, 14, 12 |
| Resto, pivotes 10 y 12 | 7, 9, **10** y **12**, 14 |

```java
static void quicksort(int[] datos, int inicio, int fin) {
    if (inicio >= fin) {
        return;
    }
    int medio = inicio + (fin - inicio) / 2;
    intercambiar(datos, medio, fin);
    int pivote = datos[fin];
    int menores = inicio;
    for (int i = inicio; i < fin; i++) {
        if (datos[i] < pivote) {
            intercambiar(datos, i, menores);
            menores++;
        }
    }
    intercambiar(datos, menores, fin);
    quicksort(datos, inicio, menores - 1);
    quicksort(datos, menores + 1, fin);
}

static void intercambiar(int[] datos, int a, int b) {
    int aux = datos[a];
    datos[a] = datos[b];
    datos[b] = aux;
}
```

Este código usa el elemento central como pivote. Elegir siempre el último es más simple, pero con datos ya ordenados deja todos los elementos de un solo lado: se vuelve lento y puede agotar la pila de llamadas.

## 8. Comparación de los cuatro métodos

| | Mejor caso | Promedio | Peor caso | Memoria adicional | Estable |
|---|---|---|---|---|---|
| Burbuja | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Selección | O(n²) | O(n²) | O(n²) | O(1) | No |
| Inserción | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Quicksort | O(n log n) | O(n log n) | O(n²) | O(log n) en promedio | No |

Un método es **estable** si los elementos iguales conservan su orden original. Importa al ordenar objetos: por ejemplo, alumnos por grupo que ya estaban ordenados por nombre.

| Situación | Buena opción |
|---|---|
| Pocos datos, o casi ordenados | Inserción |
| Muchos datos | Quicksort |
| Intercambiar es muy costoso | Selección: hace como máximo un intercambio por vuelta |
| Aprender cómo funciona | Burbuja |
| Un programa real | `Arrays.sort` |

`Arrays.sort` usa una variante de quicksort para los primitivos y un método estable para los objetos.

## 9. Preguntas de repaso

<details><summary>¿Por qué leer una posición de un arreglo es O(1)?</summary>

Porque los elementos están juntos y miden lo mismo. La dirección se calcula con una multiplicación y una suma, sin recorrer los anteriores.

</details>

<details><summary>¿Qué hay dentro de new String[3] recién creado?</summary>

Tres `null`. Usar un método de cualquiera de ellos lanza `NullPointerException`.

</details>

<details><summary>¿Se puede multiplicar una matriz de 2 × 3 por una de 2 × 3?</summary>

No. La primera tiene 3 columnas y la segunda 2 filas. Sí se podría por una de 3 × 2, y el resultado sería de 2 × 2.

</details>

<details><summary>¿Cuándo tarda más quicksort con el último elemento como pivote?</summary>

Cuando los datos ya están ordenados, en cualquiera de los dos sentidos. Todas las particiones dejan un lado vacío.

</details>

<details><summary>¿Qué método conviene para agregar un dato a un arreglo ya ordenado?</summary>

Inserción. Solo mueve los elementos mayores que el nuevo.

</details>

## 10. Para profundizar

- [Arreglos](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html), en el tutorial oficial de Java.
- [Clase Arrays](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Arrays.html), en la documentación de Java 17.

Siguiente tema: [Unidad 3 — Listas, conjuntos y mapas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
