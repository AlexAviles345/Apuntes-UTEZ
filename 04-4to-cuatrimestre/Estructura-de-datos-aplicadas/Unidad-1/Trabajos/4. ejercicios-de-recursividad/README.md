# Ejercicios de recursividad

Un menú con cuatro problemas que se resuelven con métodos recursivos.

## Objetivo

| Ejercicio | Dónde se resuelve | Estado |
|---|---|---|
| Elevar un número a una potencia | [`ejercicioUno`](EjerciciosPractica/src/Ejercicios.java#L12) | Cumple con exponentes de 0 en adelante |
| Contar cuántas veces aparece una letra | [`ejercicioDos`](EjerciciosPractica/src/Ejercicios.java#L35) | Cumple |
| Calcular la longitud de una cadena sin `length()` | [`ejercicioTres`](EjerciciosPractica/src/Ejercicios.java#L61) | Cumple |
| Sumar los números pares de un arreglo | [`ejercicioCuatro`](EjerciciosPractica/src/Ejercicios.java#L82) | Cumple |

## Cómo funciona

Los cuatro siguen la misma idea: resolver una parte y dejar el resto a la siguiente llamada.

| Ejercicio | Caso base | Qué resuelve cada llamada | Qué deja para la siguiente |
|---|---|---|---|
| Potencia | Exponente 0 → 1 | Multiplica por la base | `exp - 1` |
| Contar letra | Cadena vacía → 0 | Suma 1 si la primera letra coincide | El texto sin la primera letra |
| Longitud | Cadena vacía → 0 | Suma 1 | El texto sin la primera letra |
| Suma de pares | Arreglo vacío → 0 | Suma el primer número si es par | Un arreglo sin el primer número |

Estos resultados se obtuvieron al ejecutar el menú:

| Entrada | Resultado |
|---|---|
| 2 elevado a 10 | 1024 |
| Letra `a` en `banana` | 3 |
| Longitud de `recursividad` | 12 |
| Pares de `1 2 3 4 6` | 12 |

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out EjerciciosPractica/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los cuatro ejercicios funcionan; faltan validaciones en la entrada.
**Comprobado con:** las cuatro opciones, un exponente negativo, 2 elevado a 31 y un texto con espacios.

### Lo que está bien

- Cada método tiene escrito su caso base y su caso recursivo.
- Los nombres de las variables son claros y el menú permite repetir.

### Errores y cómo corregirlos

> **Un texto con espacios cierra el programa.** [App.java](EjerciciosPractica/src/App.java#L39), líneas 39 y 50.
> **Por qué está mal:** `next()` lee solo hasta el primer espacio. Con `Hola mundo` responde que la longitud es 4, y `mundo` se queda pendiente. El menú intenta leerlo como número y lanza `InputMismatchException`.
> **Cómo mejorarlo:** leer la línea completa. El primer `nextLine()` descarta el salto de línea que dejó `nextInt()`.
>
> ```java
> leer.nextLine();
> cadena = leer.nextLine();
> ```

> **Un exponente negativo provoca `StackOverflowError`.** [Ejercicios.java](EjerciciosPractica/src/Ejercicios.java#L19), línea 19.
> **Por qué está mal:** al restar 1 a un negativo nunca se llega a 0.
> **Cómo mejorarlo:** aceptar solo exponentes de 0 en adelante, o devolver `1.0 / potencia(base, -exp)` con un método de tipo `double`.

### Mejoras opcionales

- `ejercicioCuatro` copia el arreglo completo en cada llamada. Es más barato enviar la posición actual:

  ```java
  public int sumarPares(int[] numeros, int i) {
      if (i == numeros.length) return 0;
      int valor = numeros[i] % 2 == 0 ? numeros[i] : 0;
      return valor + sumarPares(numeros, i + 1);
  }
  ```

- 2 elevado a 31 ya no cabe en `int` y aparece como -2147483648. Con `long` hay más margen.
- Los métodos se entienden mejor con nombres como `potencia` o `contarLetra`.

## Conceptos para repasar

- [Recursividad](../../Guia%20de%20estudio%20-%20Teoria.md#6-recursividad)
- [Divide y vencerás](../../Guia%20de%20estudio%20-%20Teoria.md#5-divide-y-vencerás)

[Volver a los trabajos](../README.md)
