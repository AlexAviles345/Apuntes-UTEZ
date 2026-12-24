# Suma de números en PSeInt y Java

El mismo algoritmo escrito en pseudocódigo y en Java. Sirve para ver qué se conserva al pasar de uno a otro y qué detalles agrega el lenguaje.

## Objetivo

Leer dos números, sumarlos y mostrar el resultado.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Leer dos números | `Leer` en [Suma.psc](Suma.psc), `nextInt()` en [App.java](SumaNumeros/src/App.java) | Cumple |
| Sumarlos y mostrar el resultado | Asignación a `resultado` y salida, en ambos archivos | Cumple |

## Cómo se corresponden

| Paso | PSeInt | Java |
|---|---|---|
| Declarar | `Definir num1 Como Real;` | `int primerNumero = 0;` |
| Mostrar | `Escribir "...";` | `System.out.println("...");` |
| Leer | `Leer num1;` | `primerNumero = leer.nextInt();` |
| Asignar | `resultado <- num1 + num2;` | `resultado = primerNumero + segundoNumero;` |

En Java hacen falta tres elementos que el pseudocódigo no necesita: una clase, el método `main`, donde empieza la ejecución, y un objeto `Scanner` para leer el teclado.

Las dos versiones no aceptan lo mismo. PSeInt declara `Real`, que admite decimales. Java usa `int`, que solo admite enteros.

## Ejecución

```bash
java SumaNumeros/src/App.java
```

```text
Dame el primer numero:
4
Dame el segundo numero:
5
El resultado es: 9
```

## Revisión

**Resultado:** Cumple.
**Comprobado con:** ejecución de ambos programas con 4 y 5.

### Mejoras opcionales

> **La versión de Java no acepta decimales.** [App.java](SumaNumeros/src/App.java), líneas 11 y 14.
> **Por qué ocurre:** `nextInt()` espera un entero. Con `2.5` el programa termina con `InputMismatchException`.
> **Cómo mejorarlo:** usar `double` y `nextDouble()`, como hace la versión de PSeInt.

> **Una suma muy grande da un resultado incorrecto.** [App.java](SumaNumeros/src/App.java), línea 16.
> **Por qué ocurre:** `2147483647 + 1` supera el límite de `int` y el programa muestra `-2147483648`.
> **Cómo mejorarlo:** usar `long`, o `Math.addExact(a, b)` para que el desbordamiento produzca un error visible.

## Conceptos para repasar

- [Algoritmo, pseudocódigo y diagrama de flujo](../../Guia%20de%20estudio%20-%20Teoria.md#2-algoritmo-pseudocódigo-y-diagrama-de-flujo)
- [Errores comunes con los números](../../Guia%20de%20estudio%20-%20Teoria.md#5-errores-comunes-con-los-números)
