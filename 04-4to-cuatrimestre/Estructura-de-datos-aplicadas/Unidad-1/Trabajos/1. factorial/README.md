# Factorial recursivo e iterativo

Calcula el factorial de un número de dos formas: con un método que se llama a sí mismo y con un ciclo.

## Objetivo

Objetivo inferido del programa.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Factorial con recursividad | [`factorialRecursivo`](Recursividad/src/App.java#L14) | Cumple hasta 12 |
| Factorial con un ciclo | [`factorialNormal`](Recursividad/src/App.java#L23) | Cumple hasta 12 |

## Cómo funciona

El factorial de n multiplica todos los enteros desde 1 hasta n. Como 5! = 5 × 4!, el problema se define con una versión más pequeña de sí mismo:

| Parte | En el código | Qué hace |
|---|---|---|
| Caso base | `if (n == 0) return 1;` | Detiene las llamadas |
| Caso recursivo | `return n * factorialRecursivo(n - 1);` | Acerca el problema al caso base |

Cada llamada espera el resultado de la siguiente. Al llegar a 0 empiezan a resolverse de regreso:

```mermaid
flowchart LR
    A["f(3) = 3 × f(2)"] --> B["f(2) = 2 × f(1)"] --> C["f(1) = 1 × f(0)"] --> D["f(0) = 1"]
    D -. 1 .-> C
    C -. 1 .-> B
    B -. 2 .-> A
```

La versión con ciclo guarda el avance en una variable y no necesita llamadas pendientes.

```text
Ingresa un numero: 5
Factorial normal: 120
Factorial recursivo: 120
```

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java Recursividad/src/App.java
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las dos versiones coinciden y son correctas de 0 a 12.
**Comprobado con:** 0, 5, 12, 13, 20 y -1.

### Lo que está bien

- El caso base es 0, así que 0! da 1.
- Las dos versiones se muestran juntas y es fácil compararlas.

### Errores y cómo corregirlos

> **Desde 13 el resultado es incorrecto.** [App.java](Recursividad/src/App.java#L14), líneas 14 a 31.
> **Por qué está mal:** `int` llega hasta 2,147,483,647 y 13! es 6,227,020,800. Java no avisa: da la vuelta y sigue. El programa responde 1932053504 para 13 y un número negativo para 20.
> **Cómo mejorarlo:** con `long` se llega hasta 20!. Para números mayores se usa `BigInteger`.
>
> ```java
> public static BigInteger factorial(int n) {
>     BigInteger resultado = BigInteger.ONE;
>     for (int i = 2; i <= n; i++) {
>         resultado = resultado.multiply(BigInteger.valueOf(i));
>     }
>     return resultado;
> }
> ```

> **Con un número negativo el programa se cierra.** [App.java](Recursividad/src/App.java#L15), línea 15.
> **Por qué está mal:** -1 se convierte en -2, -3 y así sucesivamente. Nunca llega a 0 y se lanza `StackOverflowError`. La versión con ciclo tampoco es correcta: devuelve 1, y el factorial de un negativo no existe.
> **Cómo mejorarlo:** revisar el dato antes de calcular.
>
> ```java
> if (n < 0) {
>     throw new IllegalArgumentException("El número no puede ser negativo");
> }
> ```

## Conceptos para repasar

- [Recursividad](../../Guia%20de%20estudio%20-%20Teoria.md#6-recursividad)
- [Tipos primitivos y sus límites](../../Guia%20de%20estudio%20-%20Teoria.md#2-tipos-primitivos-y-referenciados)

[Volver a los trabajos](../README.md)
