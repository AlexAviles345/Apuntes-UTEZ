# Arreglos bidimensionales

Dos programas con matrices: uno suma, multiplica y obtiene la diagonal; el otro recorre un arreglo con filas de distinto tamaño.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Sumar dos matrices de 3 × 3 | [`sumarMatrices`](ArreglosBi/src/Operaciones.java#L6) | Cumple |
| Multiplicar dos matrices | [`multiplicarMatrices`](ArreglosBi/src/Operaciones.java#L27) | No cumple |
| Sumar la diagonal principal | [`sumarDiagonalMatrices`](ArreglosBi/src/Operaciones.java#L49) | Cumple |
| Recorrer un arreglo irregular | [App.java](ApunteArregloIrregular/src/App.java) | Cumple parcialmente |

## Cómo funciona

**Matrices al azar.** `generarMatriz` llena una matriz con números del 1 al 9 y la imprime. Las tres operaciones la reutilizan.

**Diagonal principal.** Son las posiciones donde la fila y la columna son iguales. En esta matriz es 2 + 9 + 8 = 19:

```text
Matriz 1:
2 5 7
4 9 6
3 2 8

La suma de la diagonal principal es: 19
```

**Arreglo irregular.** En Java, una matriz es un arreglo de arreglos, así que cada fila puede medir distinto. Por eso el ciclo interno usa `arrayB2[i].length` y no un número fijo:

```java
int[][] arrayB2 = {{1, 2, 3}, {4, 5, 6, 7, 8, 9}, {8, 1}};
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out ArreglosBi/src/*.java
java -cp out App
```

El arreglo irregular se ejecuta con `java ApunteArregloIrregular/src/App.java`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La suma y la diagonal son correctas; la multiplicación no.
**Comprobado con:** las tres opciones del menú. La multiplicación se comparó con el resultado calculado aparte.

### Lo que está bien

- `generarMatriz` evita repetir los ciclos que llenan las matrices.
- Los ciclos usan `length` en lugar de escribir el 3.

### Errores y cómo corregirlos

> **La multiplicación no es la de matrices.** [Operaciones.java](ArreglosBi/src/Operaciones.java#L39), línea 39.
> **Por qué está mal:** multiplica posición con posición. En el producto de matrices, cada elemento combina una **fila** de la primera con una **columna** de la segunda.
>
> | Matriz 1 | Matriz 2 | Resultado del programa | Resultado correcto |
> |---|---|---|---|
> | `4 7 5` | `5 1 1` | `20 7 5` | `95 21 66` |
> | `1 7 1` | `5 1 6` | `5 7 6` | `48 10 47` |
> | `8 6 5` | `8 2 4` | `64 12 20` | `110 24 64` |
>
> El primer elemento es 4 × 5 + 7 × 5 + 5 × 8 = 95.
> **Cómo mejorarlo:** agregar un tercer ciclo.
>
> ```java
> for (int i = 0; i < 3; i++) {
>     for (int j = 0; j < 3; j++) {
>         for (int k = 0; k < 3; k++) {
>             arrBi3[i][j] += arrBi1[i][k] * arrBi2[k][j];
>         }
>     }
> }
> ```

> **El arreglo irregular termina con un error.** [App.java](ApunteArregloIrregular/src/App.java#L14), línea 14.
> **Por qué está mal:** pide `arrayB2[2][2]`, pero la fila 2 solo tiene dos elementos, en las posiciones 0 y 1. Java lanza `ArrayIndexOutOfBoundsException`.
> **Cómo mejorarlo:** usar una posición que exista, como `arrayB2[2][1]`, o revisar antes `arrayB2[2].length`.

### Mejoras opcionales

- La diagonal usa un contador para saltar elementos. Un solo ciclo es más claro y también funciona:

  ```java
  for (int i = 0; i < arrBi.length; i++) {
      suma += arrBi[i][i];
  }
  ```

## Conceptos para repasar

- [Arreglos de dos dimensiones](../../Guia%20de%20estudio%20-%20Teoria.md#5-arreglos-de-dos-dimensiones)
- [Operaciones con matrices](../../Guia%20de%20estudio%20-%20Teoria.md#6-operaciones-con-matrices)

[Volver a los trabajos](../README.md)
