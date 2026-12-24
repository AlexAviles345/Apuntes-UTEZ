# Primeros programas

Cuatro programas de consola para practicar la entrada de datos, las condiciones y el uso de un menú en Java.

## Objetivo

| Programa | Objetivo | Estado |
|---|---|---|
| [HolaMundo](HolaMundo/src/main/java/com/mycompany/holamundo/HolaMundo.java) | Imprimir «Hola Mundo» | Cumple |
| [ParImpar](ParImpar/src/main/java/com/mycompany/parimpar/ParImpar.java) | Decir si un número es par o impar | Cumple |
| [CalculadoraDescuentos](CalculadoraDescuentos/src/main/java/com/mycompany/calculadoradescuentos/CalculadoraDescuentos.java) | Aplicar un descuento a un precio | Cumple parcialmente |
| [FormasGeometricas](FormasGeometricas/src/main/java/com/mycompany/formasgeometricas/FormasGeometricas.java) | Calcular área y perímetro de un cuadrado, un rectángulo y un círculo | Cumple parcialmente |

## Cómo funciona

**Par o impar.** El operador `%` da el residuo de una división. Si el residuo entre 2 es 0, el número es par. Funciona también con negativos: `-3` se reconoce como impar.

**Descuento.** Se cobra el porcentaje que queda después del descuento:

```java
precioFinal = (100 - descuento)/100 * precio;
```

Con un precio de 250 y un descuento de 20 %, se paga el 80 %: `$200.0`.

**Menú de figuras.** Un `do-while` repite el menú hasta recibir una opción válida, y un `switch` elige la fórmula:

```text
Ingrese el numero de la figura: 1
Ingrese la medida de un lado: 5

Nombre de la figura: Cuadrado
Perimetro = 20.0 unidades
Area = 25.0 unidades cuadradas
```

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java HolaMundo/src/main/java/com/mycompany/holamundo/HolaMundo.java
java ParImpar/src/main/java/com/mycompany/parimpar/ParImpar.java
java CalculadoraDescuentos/src/main/java/com/mycompany/calculadoradescuentos/CalculadoraDescuentos.java
java FormasGeometricas/src/main/java/com/mycompany/formasgeometricas/FormasGeometricas.java
```

También se pueden abrir en NetBeans, porque son proyectos Maven. Sus `pom.xml` piden Java 17 o posterior.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación y ejecución con valores normales, negativos, cero y opciones fuera del menú.

### Lo que está bien

- `ParImpar` acierta con positivos, negativos y cero.
- El menú de figuras no avanza hasta recibir un número de 1 a 3.
- Los resultados indican la unidad de medida.

### Errores y cómo corregirlos

> **El rectángulo siempre termina como círculo.** [FormasGeometricas.java](FormasGeometricas/src/main/java/com/mycompany/formasgeometricas/FormasGeometricas.java), línea 56.
> **Por qué está mal:** al caso 2 le falta `break`. Después de calcular el rectángulo, el programa sigue con el caso 3, pide un radio y reemplaza el resultado. Con base 4 y altura 3 debería mostrar área 12, pero pide un radio y muestra los datos del círculo.
> **Cómo mejorarlo:** cerrar el caso.
>
> ```java
> case 2:
>     // ... cálculos del rectángulo
>     area = base * altura;
>     break;
> ```

> **Se acepta un descuento negativo.** [CalculadoraDescuentos.java](CalculadoraDescuentos/src/main/java/com/mycompany/calculadoradescuentos/CalculadoraDescuentos.java), líneas 28 y 31.
> **Por qué está mal:** la condición solo revisa que el descuento no pase de 100. Con un precio de 100 y un descuento de -50, el precio final sube a `$150.0`.
> **Cómo mejorarlo:** revisar los dos extremos.
>
> ```java
> while (descuento < 0 || descuento > 100 || precio < 0);
> ```

> **Las figuras aceptan medidas negativas.** [FormasGeometricas.java](FormasGeometricas/src/main/java/com/mycompany/formasgeometricas/FormasGeometricas.java), líneas 44, 52, 54 y 61.
> **Por qué está mal:** un lado de -5 da un perímetro de -20.
> **Cómo mejorarlo:** pedir la medida de nuevo mientras sea menor o igual a cero.

### Mejoras opcionales

- Si se escribe una letra en lugar de un número, los programas se detienen con `InputMismatchException`. Se evita con `leer.hasNextInt()` antes de leer.
- Mostrar los decimales con formato: `System.out.printf("Area = %.2f%n", area);`.
- En `ParImpar`, `Scanner` se importa dos veces, en las líneas 7 y 13.

## Conceptos para repasar

- [Estructuras de decisión](../../Guia%20de%20estudio%20-%20Teoria.md#5-estructuras-de-decisión)
- [Leer datos del teclado](../../Guia%20de%20estudio%20-%20Teoria.md#4-leer-datos-del-teclado)

[Volver a los trabajos](../README.md)
