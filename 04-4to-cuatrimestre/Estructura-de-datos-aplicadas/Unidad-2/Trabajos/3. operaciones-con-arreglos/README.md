# Operaciones con arreglos

Menú con tres operaciones: producto escalar, concatenación y eliminación de duplicados.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Producto escalar de dos arreglos | [`productoEscalar`](OperacionesArreglos/src/Operaciones.java#L7) | No cumple: los suma |
| Concatenar dos arreglos | [`concatenarArreglo`](OperacionesArreglos/src/Operaciones.java#L30) | Cumple |
| Eliminar los duplicados de un arreglo | [`eliminarDuplicados`](OperacionesArreglos/src/Operaciones.java#L61) | Cumple parcialmente |

Los dos primeros arreglos se llenan con números al azar del 1 al 10.

## Cómo funciona

**Concatenar.** Crea un arreglo del doble de tamaño. En la primera mitad copia el primero. En la segunda resta el tamaño del primero para obtener la posición del segundo.

**Eliminar duplicados.** Anota en un texto las posiciones repetidas, por ejemplo `"1-4"`. Después lo separa con `split("-")` y copia al arreglo nuevo solo las posiciones que no están en esa lista.

```text
Arreglo 1: [7, 9, 4]
Arreglo 2: [7, 7, 5]
La concatenacion de los arreglos anteriores es: [7, 9, 4, 7, 7, 5]

Arreglo propuesto: [1, 2, 2, 3, 4, 5]
Arreglo sin numeros repetidos: [1, 2, 3, 4, 5]
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out OperacionesArreglos/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La concatenación es correcta. Las otras dos operaciones necesitan cambios.
**Comprobado con:** las tres opciones, y la eliminación de duplicados con `{1, 2, 3, 2}` y `{1, 2, 3}`.

### Lo que está bien

- Cada operación tiene su propio método y devuelve un arreglo.
- La concatenación usa un solo ciclo.

### Errores y cómo corregirlos

> **El producto escalar suma en lugar de multiplicar.** [Operaciones.java](OperacionesArreglos/src/Operaciones.java#L23), líneas 23 a 25.
> **Por qué está mal:** el producto escalar multiplica cada pareja de elementos y suma los resultados. Da **un solo número**, no un arreglo. Con `[8, 9, 6, 9]` y `[8, 7, 9, 8]` es 64 + 63 + 54 + 72 = 253. El programa responde `[16, 16, 15, 17]`.
> **Cómo mejorarlo:**
>
> ```java
> int producto = 0;
> for (int i = 0; i < arr1.length; i++) {
>     producto += arr1[i] * arr2[i];
> }
> ```

> **Solo encuentra duplicados que están juntos.** [Operaciones.java](OperacionesArreglos/src/Operaciones.java#L68), líneas 68 a 73.
> **Por qué está mal:** compara cada elemento únicamente con el siguiente. En `{1, 2, 3, 2}` no detecta el segundo 2.
> **Cómo mejorarlo:** guardar los valores ya vistos. `LinkedHashSet` descarta los repetidos y conserva el orden.
>
> ```java
> public int[] eliminarDuplicados(int[] arreglo) {
>     Set<Integer> vistos = new LinkedHashSet<>();
>     for (int n : arreglo) {
>         vistos.add(n);
>     }
>     int[] resultado = new int[vistos.size()];
>     int i = 0;
>     for (int n : vistos) {
>         resultado[i++] = n;
>     }
>     return resultado;
> }
> ```

> **Sin duplicados, el programa se cierra.** [Operaciones.java](OperacionesArreglos/src/Operaciones.java#L81), líneas 81 a 88.
> **Por qué está mal:** `"".split("-")` no devuelve un arreglo vacío, sino uno con un texto vacío. Al convertirlo a número se lanza `NumberFormatException`. No se nota porque el arreglo está escrito en el código y sí tiene un repetido.
> **Cómo mejorarlo:** el método anterior también resuelve este caso, y al recibir el arreglo como parámetro se puede probar con otros datos.

## Conceptos para repasar

- [Operaciones frecuentes](../../Guia%20de%20estudio%20-%20Teoria.md#4-operaciones-frecuentes)
- [Conjuntos](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#4-conjuntos)

[Volver a los trabajos](../README.md)
