# Unidad 2 — Operadores y estructuras de decisión

Un programa que solo calcula hace siempre lo mismo. Las decisiones le permiten responder de forma distinta según los datos. Esta guía explica cómo se escriben las condiciones en Java y qué estructura conviene en cada caso.

## Tabla de Contenidos

1. [Jerarquía de operadores](#1-jerarquía-de-operadores)
2. [Condiciones y comparaciones](#2-condiciones-y-comparaciones)
3. [Operadores lógicos](#3-operadores-lógicos)
4. [Estructura if](#4-estructura-if)
5. [Estructura switch](#5-estructura-switch)
6. [Operador ternario](#6-operador-ternario)
7. [Caracteres y código ASCII](#7-caracteres-y-código-ascii)
8. [Leer números y textos con Scanner](#8-leer-números-y-textos-con-scanner)
9. [Preguntas de repaso](#9-preguntas-de-repaso)

## 1. Jerarquía de operadores

Java no evalúa siempre de izquierda a derecha. Primero resuelve los operadores de mayor prioridad:

| Prioridad | Operadores | Ejemplo |
|---|---|---|
| 1 | Paréntesis | `(6 + 3) * 2` es `18` |
| 2 | `++`, `--`, `!`, signo negativo | `!activo` |
| 3 | `*`, `/`, `%` | `10 + 5 * 2` es `20` |
| 4 | `+`, `-` | `8 - 3 + 1` es `6` |
| 5 | `<`, `<=`, `>`, `>=` | `edad >= 18` |
| 6 | `==`, `!=` | `opcion == 1` |
| 7 | `&&` | `a && b` |
| 8 | `\|\|` | `a \|\| b` |
| 9 | `? :` | `x > 0 ? "sí" : "no"` |
| 10 | `=`, `+=`, `-=` | `total += 5` |

Los operadores aritméticos con la misma prioridad se resuelven de izquierda a derecha.

Java no tiene un operador de potencia. Se usa `Math.pow(4, 2)`, y para la raíz cuadrada, `Math.sqrt(36)`. Ambos devuelven `double`. El símbolo `^` existe, pero hace otra operación: XOR.

El desarrollo paso a paso de cinco operaciones está en [Jerarquía de operadores](Trabajos/1.%20jerarquia-de-operadores/README.md).

### El operador módulo

`%` devuelve el residuo de una división. Sirve para saber si un número es divisible entre otro:

```java
numero % 2 == 0    // Es par
numero % 5 == 0    // Es múltiplo de 5
```

Con números negativos, el residuo conserva el signo: `-7 % 2` es `-1`. Por eso, para detectar impares es más seguro escribir `numero % 2 != 0` que `numero % 2 == 1`.

## 2. Condiciones y comparaciones

Una condición es una expresión cuyo resultado es `true` o `false`.

| Operador | Significado |
|---|---|
| `==` | Es igual a |
| `!=` | Es distinto de |
| `>` y `<` | Mayor y menor |
| `>=` y `<=` | Mayor o igual, menor o igual |

`=` asigna y `==` compara. Son operadores distintos.

### Los textos se comparan con equals

`==` funciona con números, caracteres y booleanos. Con `String` compara si ambas variables apuntan al mismo objeto, no si dicen lo mismo:

```java
String a = new String("hola");
System.out.println(a == "hola");        // false
System.out.println(a.equals("hola"));   // true
```

`equalsIgnoreCase` compara sin distinguir mayúsculas. `isBlank()` indica si un texto está vacío o solo tiene espacios.

## 3. Operadores lógicos

Permiten unir condiciones:

| A | B | `A && B` | `A \|\| B` | `!A` |
|---|---|---|---|---|
| `true` | `true` | `true` | `true` | `false` |
| `true` | `false` | `false` | `true` | `false` |
| `false` | `true` | `false` | `true` | `true` |
| `false` | `false` | `false` | `false` | `true` |

- `&&` exige que se cumplan todas las condiciones.
- `||` necesita que se cumpla al menos una.
- `!` invierte el resultado.

`&&` se evalúa antes que `||`. Si una condición los mezcla, los paréntesis evitan dudas:

```java
if ((edad >= 18 && tieneBoleto) || esInvitado) {
    // Puede entrar
}
```

### Evaluación en cortocircuito

Java se detiene en cuanto conoce el resultado. En `a && b`, si `a` es falsa, `b` no se evalúa. Eso permite proteger una operación que podría fallar:

```java
if (!nombre.isEmpty() && nombre.charAt(0) == 'A') {
    // charAt solo se ejecuta si el texto tiene al menos un carácter
}
```

### Rangos

Para saber si un valor está entre dos límites hacen falta dos comparaciones. `0 <= x <= 10` no compila en Java:

```java
if (calificacion >= 0 && calificacion <= 10) { ... }
```

## 4. Estructura if

```mermaid
flowchart TD
    A{"¿Se cumple la condición?"} -- Sí --> B["Bloque if"]
    A -- No --> C["Bloque else"]
    B --> D["Continúa el programa"]
    C --> D
```

| Forma | Cuándo usarla |
|---|---|
| `if` | Hacer algo solo si se cumple una condición |
| `if` y `else` | Elegir entre dos caminos |
| `if`, `else if` y `else` | Elegir uno entre varios casos |
| `if` anidado | Una decisión depende del resultado de otra |

En una cadena de `else if` solo se ejecuta el primer bloque verdadero, así que el orden importa:

```java
if (calificacion >= 90) {
    System.out.println("A");
} else if (calificacion >= 80) {
    System.out.println("B");
} else {
    System.out.println("Menor que 80");
}
```

Si se preguntara primero por `>= 80`, un 95 recibiría una `B`.

El `else` final también merece atención: atrapa todo lo que no se previó. Conviene preguntarse qué valores caen ahí, sobre todo los empates y los datos no válidos. Ese descuido aparece en [Ejercicios de condicionales](Trabajos/2.%20condicionales/README.md).

## 5. Estructura switch

`switch` compara una variable con valores exactos. Es más legible que una cadena larga de `if` cuando hay un menú o una lista de opciones:

```java
switch (opcion) {
    case 1:
        System.out.println("Agregar");
        break;
    case 2:
        System.out.println("Buscar");
        break;
    default:
        System.out.println("Opción no válida");
}
```

`break` termina el `switch`. Sin él, la ejecución continúa con el siguiente `case`, aunque su valor no coincida. `default` se ejecuta cuando ningún caso coincide.

Varios valores pueden compartir resultado. Desde Java 14 existe además una forma con flecha que no necesita `break` y puede devolver un valor:

```java
int dias = switch (mes) {
    case 4, 6, 9, 11 -> 30;
    case 2 -> 28;
    default -> 31;
};
```

`switch` no sirve para rangos como `edad >= 18`. Para eso se usa `if`. Hay un ejemplo completo en [Meses del año](Examenes/1.%20meses-del-año/README.md).

## 6. Operador ternario

Elige entre dos valores en una sola línea:

```java
String mensaje = (num >= 18) ? "Es mayor de edad" : "Es menor";
```

Se lee así: si la condición se cumple, toma el valor que sigue a `?`. Si no, toma el que sigue a `:`.

Es útil para asignar o mostrar un valor. Si hay más de dos resultados o cada caso hace varias cosas, un `if` se entiende mejor.

## 7. Caracteres y código ASCII

Cada carácter se guarda como un número. ASCII define 128 códigos, del 0 al 127. Java usa Unicode, que conserva esos mismos códigos y agrega los de otros alfabetos.

| Caracteres | Códigos |
|---|---|
| `'0'` a `'9'` | 48 a 57 |
| `'A'` a `'Z'` | 65 a 90 |
| `'a'` a `'z'` | 97 a 122 |

```java
char letra = 'A';
int codigo = (int) letra;    // 65
char otra = (char) 98;       // 'b'
```

Como los códigos son consecutivos, se puede comprobar un rango. Es más claro escribir los caracteres que sus números:

```java
if (caracter >= '0' && caracter <= '9') { ... }
```

`Character.isDigit(caracter)` y `Character.isLetter(caracter)` resuelven los casos comunes.

Las vocales con acento tienen su propio código. `'á'` no es igual a `'a'`, y ninguna de las dos es igual a `'A'`.

## 8. Leer números y textos con Scanner

`nextInt()` y `nextDouble()` leen el número, pero dejan pendiente el salto de línea de la tecla Enter. Si después se usa `nextLine()`, este recibe ese salto y devuelve un texto vacío. La solución es una lectura adicional:

```java
int edad = leer.nextInt();
leer.nextLine();                    // Consume el salto de línea pendiente
String nombre = leer.nextLine();
```

Los caracteres de un texto se obtienen por posición, empezando en 0:

```java
char primera = nombre.charAt(0);
char ultima = nombre.charAt(nombre.length() - 1);
```

Si el texto está vacío, `charAt(0)` termina el programa con `StringIndexOutOfBoundsException`.

## 9. Preguntas de repaso

**1. ¿Cuánto vale `10 + 5 * 2 - 3 / 3`?**
19. Primero se resuelven `5 * 2` y `3 / 3`, y después `10 + 10 - 1`.

**2. ¿Por qué no se debe comparar un `String` con `==`?**
Porque compara si es el mismo objeto. El contenido se compara con `equals`.

**3. ¿Qué pasa si se omite `break` en un `case`?**
La ejecución continúa en el siguiente `case`.

**4. ¿Qué diferencia hay entre `&&` y `||`?**
`&&` exige que ambas condiciones se cumplan. A `||` le basta con una.

**5. ¿Por qué `(num > 100) ? "Mayor que 100" : "Menor que 100"` está incompleto?**
Porque con 100 muestra «Menor que 100». Falta el caso de igualdad.

**6. ¿Qué código tiene `'a'` y cuál tiene `'A'`?**
97 y 65. Por eso Java distingue mayúsculas y minúsculas al comparar.

**7. ¿Por qué se agrega un `nextLine()` después de `nextInt()`?**
Para consumir el salto de línea que quedó pendiente.

## Para profundizar

- [Precedencia de operadores en Java](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/operators.html)
- [Instrucción switch](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html)
