# Ejercicios de condicionales

Ocho programas que toman decisiones con `if`, `switch` y el operador ternario.

## Objetivo

Los objetivos se deducen del título, los mensajes y los comentarios de cada programa.

| Programa | Objetivo | Estado |
|---|---|---|
| [Porcentaje](Ejercicios/src/Porcentaje.java) | Calcular el porcentaje de hombres y mujeres entre cuatro personas mayores de edad | Cumple parcialmente |
| [NombreConVocales](NombreConVocales/src/NombreConVocales.java) y [V2](NombreConVocales/src/NombreConVocalesV2.java) | Indicar si un nombre empieza y termina con vocal | Cumple parcialmente |
| [MenuNumeros](MenuNumeros/src/MenuNumeros.java) | Menú con `switch`: cuadrado, cubo y par o impar | Cumple parcialmente |
| [CodigoAscii](AsciiCode/src/CodigoAscii.java) y [versión con ciclo](MenuNumeros/src/CodigoAscii.java) | Rechazar un nombre que empieza y termina con número, y mostrar el código de la primera letra | Cumple |
| [OperadorTernario](OperadorTernario/src/OperadorTernario.java) | Describir un número con cinco condiciones | Cumple parcialmente |
| [HorasTrabajadas](HorasTrabajadas/src/HorasTrabajadas.java) | Calcular el sueldo semanal con horas extra | Cumple |
| [NumeroMayorMenor](Mayor3Numeros/src/NumeroMayorMenor.java) | Encontrar el mayor y el menor de tres números | Cumple parcialmente |

## Cómo funciona

**Dos formas de resolver lo mismo.** `NombreConVocales` escribe las cinco comparaciones con `||`. La versión 2 guarda las vocales en un arreglo y las recorre. La segunda es más corta de modificar si cambia la lista.

**Rangos de caracteres.** `CodigoAscii` comprueba si un carácter es un dígito con `>= 48 && <= 57`. La versión que está en `MenuNumeros` recorre esos diez códigos con un ciclo. Ambas dan el mismo resultado y la primera es más directa.

**Horas extra.** El sueldo es de $20 por hora hasta 56 horas semanales. Las siguientes se pagan a $25:

| Horas | Cálculo | Sueldo |
|---|---|---|
| 40 | 40 × 20 | $800 |
| 56 | 56 × 20 | $1,120 |
| 60 | 56 × 20 + 4 × 25 | $1,220 |

**Validar antes de contar.** `Porcentaje` solo avanza a la siguiente persona cuando la edad es válida, porque `i++` está dentro del `if`.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java Ejercicios/src/Porcentaje.java
java NombreConVocales/src/NombreConVocales.java
java MenuNumeros/src/MenuNumeros.java
java AsciiCode/src/CodigoAscii.java
java OperadorTernario/src/OperadorTernario.java
java HorasTrabajadas/src/HorasTrabajadas.java
java Mayor3Numeros/src/NumeroMayorMenor.java
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación sin avisos y ejecución con casos normales, empates, valores negativos, decimales y texto vacío. Los casos normales funcionan. Los errores aparecen en los límites.

### Lo que está bien

- Los comentarios explican qué hace cada bloque.
- `NombreConVocales` convierte a minúsculas antes de comparar, así que `Ana` y `ana` se tratan igual.
- Se consume el salto de línea pendiente después de `nextInt()`.

### Errores y cómo corregirlos

> **100 aparece como «menor que 100».** [OperadorTernario.java](OperadorTernario/src/OperadorTernario.java), línea 18.
> **Por qué está mal:** la condición es `num > 100` y todo lo demás cae en el segundo texto, también el 100. En la línea 14 ocurre algo parecido: 0 se describe como positivo.
> **Cómo mejorarlo:** contemplar la igualdad.
>
> ```java
> String comparacion = num > 100 ? "Es mayor que 100"
>                    : num < 100 ? "Es menor que 100"
>                    : "Es igual a 100";
> ```

> **Con números repetidos, el mensaje queda incompleto.** [NumeroMayorMenor.java](Mayor3Numeros/src/NumeroMayorMenor.java), líneas 20 a 39.
> **Por qué está mal:** todas las comparaciones usan `>` o `<`. Con 5, 5 y 3 ninguna se cumple y el programa muestra `El  numero es el mayor de los tres`.
> **Cómo mejorarlo:** obtener el valor en lugar de su posición.
>
> ```java
> int mayor = Math.max(num1, Math.max(num2, num3));
> int menor = Math.min(num1, Math.min(num2, num3));
> ```

> **2.5 se clasifica como impar.** [MenuNumeros.java](MenuNumeros/src/MenuNumeros.java), línea 34.
> **Por qué está mal:** par e impar solo tienen sentido con enteros, y el programa lee un `double`.
> **Cómo mejorarlo:** comprobar antes si tiene decimales.
>
> ```java
> if (num % 1 != 0) {
>     System.out.println("Solo los numeros enteros son pares o impares");
> } else if (num % 2 == 0) {
>     System.out.println("Es par");
> } else {
>     System.out.println("Es impar");
> }
> ```

> **No reconoce vocales con acento.** [NombreConVocales.java](NombreConVocales/src/NombreConVocales.java), línea 25, y [NombreConVocalesV2.java](NombreConVocales/src/NombreConVocalesV2.java), línea 21.
> **Por qué está mal:** `Álvaro` empieza y termina con vocal, pero `'á'` es un carácter distinto de `'a'`.
> **Cómo mejorarlo:** separar la letra de su acento antes de comparar. Requiere `import java.text.Normalizer;`.
>
> ```java
> static boolean esVocal(char letra) {
>     String base = Normalizer.normalize(String.valueOf(letra), Normalizer.Form.NFD);
>     return "aeiou".indexOf(Character.toLowerCase(base.charAt(0))) >= 0;
> }
> ```

> **Una letra distinta de `h` o `m` cuenta como persona.** [Porcentaje.java](Ejercicios/src/Porcentaje.java), líneas 23 a 32.
> **Por qué está mal:** `i++` se ejecuta aunque la opción no sea válida. Con `h`, `m`, `h` y `x`, los porcentajes son 50 % y 25 %, y no suman 100 %.
> **Cómo mejorarlo:** mover `i++` a cada caso válido y mostrar un aviso en el `else`.

> **Un nombre vacío detiene el programa.** `CodigoAscii`, `NombreConVocales` y la opción de género de `Porcentaje`.
> **Por qué está mal:** `charAt(0)` no tiene nada que devolver y lanza `StringIndexOutOfBoundsException`.
> **Cómo mejorarlo:** repetir la pregunta mientras `nombre.isBlank()` sea verdadero.

### Mejoras opcionales

- `HorasTrabajadas` acepta `-5` y `200` horas. Una semana tiene 168, así que conviene validar el rango.
- Los números 56, 20 y 25 se entienden mejor como constantes: `HORAS_NORMALES`, `PAGO_NORMAL` y `PAGO_EXTRA`.
- En `CodigoAscii`, `segundaLetra` guarda la última letra. `ultimaLetra` sería más claro.
- `MenuNumeros` muestra `Resultado: 0` si la opción no existe. «Opción no válida» no se confunde con un cálculo.

## Conceptos para repasar

- [Estructura if](../../Guia%20de%20estudio%20-%20Teoria.md#4-estructura-if)
- [Estructura switch](../../Guia%20de%20estudio%20-%20Teoria.md#5-estructura-switch)
- [Operador ternario](../../Guia%20de%20estudio%20-%20Teoria.md#6-operador-ternario)
- [Caracteres y código ASCII](../../Guia%20de%20estudio%20-%20Teoria.md#7-caracteres-y-código-ascii)

[Volver a los trabajos](../README.md)
