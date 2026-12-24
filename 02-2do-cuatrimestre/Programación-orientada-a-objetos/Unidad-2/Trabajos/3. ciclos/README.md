# Ciclos

Dos programas que repiten instrucciones: uno sabe cuántas veces repetir y el otro depende de lo que responda el jugador.

## Objetivo

| Programa | Objetivo | Estado |
|---|---|---|
| [Factorial](Factorial/src/factorial/Factorial.java) | Calcular el factorial de un número | Cumple parcialmente |
| [JuegoNumeroAleatorio](JuegoNumeroAleatorio/src/juegonumeroaleatorio/JuegoNumeroAleatorio.java) | Adivinar un número entre 1 y 100 con pistas y máximo 10 intentos, y poder jugar de nuevo | Cumple parcialmente |

## Cómo funciona

**Factorial.** El factorial de *n* es el producto de los números de 1 a *n*. La variable empieza en 1, porque multiplicar por 0 daría siempre 0:

```java
for(int i = 1; i<=num; i++ ){
    factorial *= i;
}
```

Con 5 calcula 1 × 2 × 3 × 4 × 5 = 120. Con 0 el ciclo no se ejecuta y el resultado es 1, que es correcto.

**Adivinar el número.** En cada vuelta se da una pista y se resta un intento:

```text
Adivina un numero entre 1 y 100
Numero de intentos disponibles: 10
Ingrese un numero: 50

El numero debe ser mayor

Numero de intentos disponibles: 9
Ingrese un numero: 75
```

**¿Alcanzan 10 intentos?** Sí. Si siempre se elige el número de en medio, cada pista descarta la mitad de las opciones: 100, 50, 25, 12, 6, 3, 1. Bastan 7 intentos.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java Factorial/src/factorial/Factorial.java
java JuegoNumeroAleatorio/src/juegonumeroaleatorio/JuegoNumeroAleatorio.java
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución con 0, 5, 12, 13, 34 y -3 en `Factorial`, y 400 partidas automáticas del juego.

### Lo que está bien

- `Factorial` resuelve bien el caso de 0.
- El juego da la pista correcta y descuenta los intentos.
- Al acertar antes del último intento, felicita y termina.

### Errores y cómo corregirlos

> **El último intento termina sin decir si se ganó o se perdió.** [JuegoNumeroAleatorio.java](JuegoNumeroAleatorio/src/juegonumeroaleatorio/JuegoNumeroAleatorio.java), línea 54.
> **Por qué está mal:** al leer el décimo número, `intentos` llega a 0 y el ciclo termina antes de comparar la respuesta. El mensaje «Has perdido» de la línea 50 nunca se muestra, y si se acierta en el décimo intento tampoco aparece la felicitación.
> **Cómo mejorarlo:** comparar justo después de leer y dar el resultado al salir del ciclo.
>
> ```java
> boolean encontrado = false;
> int intentos = 10;
> while (intentos > 0 && !encontrado) {
>     System.out.print("Intentos: " + intentos + ". Ingrese un numero: ");
>     int numero = leer.nextInt();
>     intentos--;
>     if (numero == numAleatorio) {
>         encontrado = true;
>     } else {
>         System.out.println(numero < numAleatorio ? "Es mayor" : "Es menor");
>     }
> }
> System.out.println(encontrado ? "Has ganado" : "Has perdido, era " + numAleatorio);
> ```

> **El número 100 nunca sale.** [JuegoNumeroAleatorio.java](JuegoNumeroAleatorio/src/juegonumeroaleatorio/JuegoNumeroAleatorio.java), línea 24.
> **Por qué está mal:** `nextInt(99)` da valores de 0 a 98, y al sumar 1 quedan de 1 a 99.
> **Cómo mejorarlo:** `random.nextInt(100) + 1`.

> **El factorial es incorrecto a partir de 13.** [Factorial.java](Factorial/src/factorial/Factorial.java), línea 21.
> **Por qué está mal:** un `int` llega hasta 2 147 483 647. El factorial de 13 es 6 227 020 800, no cabe, y el programa muestra 1932053504 sin avisar. A partir de 34 muestra 0.
> **Cómo mejorarlo:** con `long` funciona hasta 20. Para números mayores se usa `BigInteger`.

> **Se calcula el factorial de un número negativo.** [Factorial.java](Factorial/src/factorial/Factorial.java), línea 25.
> **Por qué está mal:** no existe el factorial de -3, pero el programa responde 1.
> **Cómo mejorarlo:** pedir otro número mientras sea menor que 0.

### Mejoras opcionales

- Falta preguntar si se quiere jugar otra vez. Se logra envolviendo la partida en otro `do-while`.
- `!numeroEncontrado` se lee mejor que `numeroEncontrado == false`.

## Conceptos para repasar

- [Ciclos](../../Guia%20de%20estudio%20-%20Teoria.md#6-ciclos)
- [Números aleatorios](../../Guia%20de%20estudio%20-%20Teoria.md#11-números-aleatorios)
- [Rangos de los tipos numéricos](../../Guia%20de%20estudio%20-%20Teoria.md#3-tipos-de-datos-variables-y-constantes)

[Volver a los trabajos](../README.md)
