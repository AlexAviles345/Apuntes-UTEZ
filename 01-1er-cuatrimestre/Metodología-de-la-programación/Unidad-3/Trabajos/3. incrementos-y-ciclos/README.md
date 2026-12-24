# Incrementos y ciclos

Siete programas sobre el operador `++` y las tres estructuras de repetición.

## Objetivo

Los objetivos se deducen del título, los mensajes y los comentarios de cada programa.

| Programa | Objetivo | Estado |
|---|---|---|
| [Ejercicio4](Ejercicio4/src/App.java) | Predecir la salida de `x++` y `++x` con una prueba de escritorio | Cumple |
| [CicloFor](EstructurasRepeticion5/src/CicloFor.java) | Imprimir del 1 al 50 separados con guiones y un asterisco al inicio | Cumple |
| [CicloWhile](EstructurasRepeticion5/src/CicloWhile.java) | Contar los cuadrados pares del 1 al 100 | Cumple |
| [CicloDoWhile](EstructurasRepeticion5/src/CicloDoWhile.java) | Pedir un número hasta adivinar el correcto | Cumple |
| [NumerosConsecutivos](BreakContinue/src/NumerosConsecutivos.java) | Encontrar tres números consecutivos que sumen 75 | Cumple |
| [IngresaCaracteres](BreakContinue/src/IngresaCaracteres.java) | Contar las vocales escritas hasta recibir `salir` | Cumple |
| [CuentaNumeros](BreakContinue/src/CuentaNumeros.java) | Contar los dígitos de un texto | Cumple |

## Prueba de escritorio de Ejercicio4

Una prueba de escritorio consiste en seguir el programa línea por línea y anotar el valor de cada variable. Así se comprueba la lógica antes de ejecutar.

| Código | `x` después | Imprime |
|---|---|---|
| `int x = 10;` | 10 | |
| `println(x);` | 10 | 10 |
| `x++;` | 11 | |
| `println(x);` | 11 | 11 |
| `println(++x);` | 12 | 12 |
| `println(x++);` | 13 | 12 |
| `println(x);` | 13 | 13 |
| `println(x++);` | 14 | 13 |
| `println(++x);` | 15 | 15 |
| `println(++x);` | 16 | 16 |
| `++x;` | 17 | |
| `x++;` | 18 | |
| `println(++x);` | 19 | 19 |
| `println(x++);` | 20 | 19 |
| `println(++x);` | 21 | 21 |

La fila de `println(x++)` es la clave: imprime 12 y después `x` pasa a 13.

## Cómo funcionan los demás

- **CicloFor** imprime el separador antes de cada número, salvo en el primero. Así no sobra un guion al final: `*1-2-3-…-50`.
- **CicloWhile** repite mientras `i*i <= 100`. Los cuadrados pares son 4, 16, 36, 64 y 100, así que muestra `5`.
- **NumerosConsecutivos** prueba grupos de tres números y usa `break` al encontrar `24, 25 y 26`. También se puede resolver con una ecuación: `n + (n + 1) + (n + 2) = 75`, de donde `n = 24`.
- **CuentaNumeros** revisa cada carácter y cuenta los que están entre los códigos 48 y 57. Con `a1b22` muestra `3`.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java Ejercicio4/src/App.java
java EstructurasRepeticion5/src/CicloDoWhile.java
java BreakContinue/src/CuentaNumeros.java
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación sin avisos y ejecución de los siete programas. La prueba de escritorio coincide con la salida real.

### Lo que está bien

- Cada ciclo se usa en el caso que le conviene.
- `CicloDoWhile` repite la pregunta sin duplicar código.

### Errores y cómo corregirlos

> **Presionar Enter sin escribir detiene el programa.** [IngresaCaracteres.java](BreakContinue/src/IngresaCaracteres.java), línea 18.
> **Por qué está mal:** `charAt(0)` no tiene ningún carácter que devolver y lanza `StringIndexOutOfBoundsException`.
> **Cómo mejorarlo:** comprobar que haya texto.
>
> ```java
> if (letraString.isEmpty()) {
>     System.out.println("Escribe una letra o la palabra salir");
>     continue;
> }
> ```

### Mejoras opcionales

> **El resultado se muestra aunque no se encuentre.** [NumerosConsecutivos.java](BreakContinue/src/NumerosConsecutivos.java), línea 20.
> **Por qué conviene cambiarlo:** `suman75` se activa, pero nadie la consulta. Si se buscara otra suma que no existe, el programa mostraría los últimos números probados como si fueran correctos.
> **Cómo mejorarlo:** imprimir solo dentro de `if (suman75)`.

- `IngresaCaracteres` revisa solo la primera letra. Si se escribe `hola`, no cuenta ninguna vocal porque empieza con `h`.
- `letraString.equals("salir") == false` se puede escribir como `!letraString.equals("salir")`.
- En `CuentaNumeros`, `Character.isDigit(cadena.charAt(i))` es más claro que los códigos 48 y 57. El mensaje debería decir «dígitos», porque `22` cuenta como dos.
- `CicloDoWhile` sería más interesante con un número aleatorio y pistas de «mayor» o «menor».

## Conceptos para repasar

- [Contadores, acumuladores e incrementos](../../Guia%20de%20estudio%20-%20Teoria.md#6-contadores-acumuladores-e-incrementos)
- [Ciclos](../../Guia%20de%20estudio%20-%20Teoria.md#7-ciclos)

[Volver a los trabajos](../README.md)
