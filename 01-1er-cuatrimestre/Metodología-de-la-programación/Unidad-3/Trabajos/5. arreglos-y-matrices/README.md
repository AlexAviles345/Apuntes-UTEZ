# Arreglos y matrices

Seis programas que guardan, recorren y transforman grupos de datos.

## Objetivo

Los objetivos se deducen del título, los mensajes y los comentarios de cada programa.

| Programa | Objetivo | Estado |
|---|---|---|
| [ArregloGalletas](ArregloGalletas/src/App.java) | Llenar un arreglo, contar un precio y sumar el total | Cumple |
| [Arreglos Bidimensionales](Arreglos%20Bidimensionales/src/App.java) | Llenar e imprimir una matriz de 4 × 4 | Cumple |
| [EjercicioAlumnos](EjercicioAlumnos/src/App.java) | Calcular la media y mostrar qué alumnos la superan | Cumple |
| [MatrizNumerosRandom](MatrizNumerosRandom/src/NumerosRandom.java) | Crear una matriz de *m* × *n* con números aleatorios | Cumple |
| [SumaMatrices](SumaMatrices/src/SumaArreglos.java) | Sumar dos matrices de al menos 3 × 3 | Cumple |
| [OrdenarArreglos](OrdenarArreglos/src/OrdenamientoBurbuja.java) | Ordenar un arreglo con el método burbuja | Cumple |

## Cómo funciona

**Arreglos paralelos.** `ArregloGalletas` guarda los nombres en un arreglo y los precios en otro. La posición los relaciona: `galletas[2]` cuesta `precios[2]`.

**Dos recorridos.** `EjercicioAlumnos` necesita leer todas las notas antes de comparar, porque la media no se conoce hasta el final. Por eso usa un ciclo para sumar y otro para buscar las notas superiores. Con 5, 8, 9 y 10, la media es 8 y muestra a los alumnos `3 y 4`.

**Suma de matrices.** Se suman las posiciones iguales, así que ambas matrices deben tener el mismo tamaño:

```java
matrizC[i][j] = matrizA[i][j] + matrizB[i][j];
```

El programa divide el trabajo en tres métodos: generar un número, llenar una matriz e imprimirla. `ImprimirMatriz` se usa tres veces sin repetir sus ciclos.

**Ordenamiento.** El intercambio necesita una variable auxiliar. Sin ella, el primer valor se perdería al sobrescribirlo:

```java
cambio = arreglo[j];
arreglo[j] = arreglo[j+1];
arreglo[j+1] = cambio;
```

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java ArregloGalletas/src/App.java
java "Arreglos Bidimensionales/src/App.java"
java EjercicioAlumnos/src/App.java
java MatrizNumerosRandom/src/NumerosRandom.java
java SumaMatrices/src/SumaArreglos.java
java OrdenarArreglos/src/OrdenamientoBurbuja.java
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación sin avisos y ejecución con casos normales, elementos repetidos, tamaño 0 y números de tres cifras.

### Lo que está bien

- Los ciclos usan `length`, así que funcionan con cualquier tamaño.
- `EjercicioAlumnos` escribe la lista de forma natural: `2, 3 y 4`.
- `SumaMatrices` valida el tamaño y separa las tareas en métodos.

### Errores y cómo corregirlos

> **Aparece un texto extraño entre los resultados.** [App.java](ArregloGalletas/src/App.java), línea 27.
> **Por qué está mal:** `System.out.println(galletas)` no muestra los elementos, sino algo como `[Ljava.lang.String;@7ea37dbf`.
> **Cómo mejorarlo:** usar `Arrays.toString(galletas)` con `import java.util.Arrays;`, o eliminar la línea, porque el arreglo ya se imprimió antes.

> **Con 0 alumnos la media es `NaN`.** [App.java](EjercicioAlumnos/src/App.java), línea 22.
> **Por qué está mal:** divide 0.0 entre 0. Con un número negativo el programa se detiene al crear el arreglo.
> **Cómo mejorarlo:** pedir de nuevo la cantidad mientras sea menor que 1.

### Mejoras opcionales

> **La burbuja repite comparaciones innecesarias.** [OrdenamientoBurbuja.java](OrdenarArreglos/src/OrdenamientoBurbuja.java), líneas 29 y 30.
> **Por qué conviene cambiarlo:** después de cada vuelta, los últimos elementos ya están en su lugar. Con 5 datos hace 16 comparaciones cuando bastan 10.
> **Cómo mejorarlo:** acortar el recorrido y terminar si no hubo cambios.
>
> ```java
> boolean huboCambio = true;
> for (int i = 0; i < arreglo.length - 1 && huboCambio; i++) {
>     huboCambio = false;
>     for (int j = 0; j < arreglo.length - 1 - i; j++) {
>         if (arreglo[j] > arreglo[j + 1]) {
>             int cambio = arreglo[j];
>             arreglo[j] = arreglo[j + 1];
>             arreglo[j + 1] = cambio;
>             huboCambio = true;
>         }
>     }
> }
> ```

> **Las columnas se desalinean con números de tres cifras o negativos.** [App.java](Arreglos%20Bidimensionales/src/App.java), líneas 20 a 23.
> **Por qué conviene cambiarlo:** solo se agrega un espacio cuando el número es menor que 10.
> **Cómo mejorarlo:** dar un ancho fijo con `System.out.printf("%5d", matriz[i][j]);`.

> **La fórmula de los números aleatorios es difícil de leer.** [NumerosRandom.java](MatrizNumerosRandom/src/NumerosRandom.java), línea 45, y [SumaArreglos.java](SumaMatrices/src/SumaArreglos.java), línea 42.
> **Por qué conviene cambiarlo:** el rango pedido es de 0 a 10. Si `Math.random()` devolviera exactamente 0, el resultado sería 11. Es muy improbable, pero posible.
> **Cómo mejorarlo:** usar un método hecho para esto. Requiere `import java.util.concurrent.ThreadLocalRandom;`.
>
> ```java
> return ThreadLocalRandom.current().nextInt(minimo, maximo + 1);
> ```

- En `SumaMatrices`, las líneas 19 y 20 crean matrices que se reemplazan enseguida. Basta con `int[][] matrizA = llenarMatriz(filas, columnas);`.
- `ImprimirMatriz` debería empezar con minúscula, como los demás métodos.
- El comentario de la línea 37 de `ArregloGalletas` dice que cuenta el precio 18, pero ese ciclo suma el total.

## Conceptos para repasar

- [Arreglos y matrices](../../Guia%20de%20estudio%20-%20Teoria.md#8-arreglos-y-matrices)
- [Métodos](../../Guia%20de%20estudio%20-%20Teoria.md#9-métodos)

[Volver a los trabajos](../README.md)
