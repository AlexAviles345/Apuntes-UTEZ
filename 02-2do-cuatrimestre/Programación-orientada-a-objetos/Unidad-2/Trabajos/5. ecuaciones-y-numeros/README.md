# Ecuaciones y números

Cuatro programas que usan las clases `Math` y `Random` para resolver ecuaciones y hacer cálculos con una serie de números.

## Objetivo

| Programa | Objetivo | Estado |
|---|---|---|
| [mavenproject1](mavenproject1/src/main/java/com/mycompany/mavenproject1/Mavenproject1.java) | Resolver un sistema de dos ecuaciones con datos del teclado | No cumple |
| [SiststemaEcuaciones](SiststemaEcuaciones/src/main/java/com/mycompany/siststemaecuaciones/SiststemaEcuaciones.java) | Lo mismo con coeficientes aleatorios, y además resolver una ecuación de segundo grado | Cumple parcialmente |
| [FormulaGeneral](FormulaGeneral/src/main/java/com/mycompany/formulageneral/FormulaGeneral.java) | Resolver una ecuación de segundo grado con datos del teclado | Cumple parcialmente |
| [Numeros](Numeros/src/numeros/Numeros.java) | Sumar pares, multiplicar impares, comparar sus raíces y unir la serie en un texto | Cumple parcialmente |

## Cómo funciona

**Sistema de ecuaciones.** Se usa la regla de Cramer:

```text
ax + by = c        x = (ce - bf) / (ae - bd)
dx + ey = f        y = (af - cd) / (ae - bd)
```

Las dos fórmulas comparten el divisor. Si vale 0, las rectas son paralelas o son la misma, y no hay una solución única.

**Fórmula general.** Una ecuación `ax² + bx + c = 0` tiene hasta dos soluciones:

```java
x1 = (-b + Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
x2 = (-b - Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
```

Con 1, -3 y 2 da `x1 = 2.0` y `x2 = 1.0`.

**Serie de números.** Con el 5, `Numeros` recorre de 1 a 5:

```text
Suma de todos los pares: 6
Producto de todos los impares: 15

Raiz de 6 = 2.449489742783178
Raiz de 15 = 3.872983346207417
La raiz cuadrada de 6 (2.449489742783178) es menor que 5
La raiz cuadrada de 15 (3.872983346207417) es menor que 5

String: 1 2 3 4 5
```

## Ejecución

Desde esta carpeta. `SiststemaEcuaciones` necesita Java 17 o posterior, y los demás Java 11:

```bash
java mavenproject1/src/main/java/com/mycompany/mavenproject1/Mavenproject1.java
java SiststemaEcuaciones/src/main/java/com/mycompany/siststemaecuaciones/SiststemaEcuaciones.java
java FormulaGeneral/src/main/java/com/mycompany/formulageneral/FormulaGeneral.java
java Numeros/src/numeros/Numeros.java
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución con sistemas de solución entera, decimal y sin solución única, ecuaciones con raíces reales y sin ellas, y números de 1 a 23.

### Lo que está bien

- Las fórmulas están bien escritas y los paréntesis respetan el orden de las operaciones.
- `Numeros` valida que el dato sea positivo y resuelve los seis puntos pedidos.

### Errores y cómo corregirlos

> **El sistema de ecuaciones pierde los decimales.** [Mavenproject1.java](mavenproject1/src/main/java/com/mycompany/mavenproject1/Mavenproject1.java), líneas 47 y 48, y [SiststemaEcuaciones.java](SiststemaEcuaciones/src/main/java/com/mycompany/siststemaecuaciones/SiststemaEcuaciones.java), líneas 36 y 37.
> **Por qué está mal:** todas las variables son `int`, así que Java hace una división entera y después guarda el resultado en un `double`. Para `2x + y = 5` y `x + 3y = 6`, la solución es `x = 1.8`, `y = 1.4`. El programa responde `x = 1.0`, `y = 1.0`.
> **Cómo mejorarlo:** convertir el divisor a `double` antes de dividir.
>
> ```java
> double divisor = (a * e) - (b * d);
> x = ((c * e) - (b * f)) / divisor;
> y = ((a * f) - (c * d)) / divisor;
> ```

> **El programa se detiene si no hay solución única.** Mismas líneas.
> **Por qué está mal:** con `x + 2y = 3` y `2x + 4y = 6`, el divisor es 0 y aparece `ArithmeticException: / by zero`. Con coeficientes aleatorios puede pasar en cualquier ejecución.
> **Cómo mejorarlo:** revisar el divisor antes de calcular y avisar que no hay solución única.

> **Una ecuación sin raíces reales muestra `NaN`.** [FormulaGeneral.java](FormulaGeneral/src/main/java/com/mycompany/formulageneral/FormulaGeneral.java), líneas 29 y 30, y `SiststemaEcuaciones.java`, líneas 50 y 51.
> **Por qué está mal:** con 1, 2 y 5, el número dentro de la raíz es -16. `Math.sqrt` de un negativo devuelve `NaN`, que significa «no es un número». Con `a = 0` también falla, porque divide entre 0.
> **Cómo mejorarlo:** calcular primero esa parte, llamada discriminante.
>
> ```java
> double discriminante = b * b - 4 * a * c;
> if (a == 0) {
>     System.out.println("No es de segundo grado");
> } else if (discriminante < 0) {
>     System.out.println("No tiene soluciones reales");
> } else {
>     double raiz = Math.sqrt(discriminante);
>     System.out.println("x1 = " + (-b + raiz) / (2 * a));
>     System.out.println("x2 = " + (-b - raiz) / (2 * a));
> }
> ```

> **El producto de impares se desborda.** [Numeros.java](Numeros/src/numeros/Numeros.java), línea 39.
> **Por qué está mal:** el producto crece muy rápido y no cabe en un `int`. Con 23 muestra -1593436679, su raíz es `NaN` y el programa concluye que «es igual que 23».
> **Cómo mejorarlo:** usar `long`, que funciona hasta el 33, o `BigInteger` para cualquier tamaño.

### Mejoras opcionales

- `FormulaGeneral` guarda los coeficientes en `double`, pero los lee con `nextInt()`. Con 1.5 se detiene. Basta con `nextDouble()`.
- `random.nextInt(limiteI, limiteS)` no incluye el límite superior, así que da de 1 a 9.
- En `Mavenproject1`, `random`, `limiteI` y `limiteS` no se usan.

## Conceptos para repasar

- [División entera y conversión de tipos](../../Guia%20de%20estudio%20-%20Teoria.md#3-tipos-de-datos-variables-y-constantes)
- [Clase Math](../../Guia%20de%20estudio%20-%20Teoria.md#10-clase-math)
- [Números aleatorios](../../Guia%20de%20estudio%20-%20Teoria.md#11-números-aleatorios)

[Volver a los trabajos](../README.md)
