# Apuntes de condicionales

Programas cortos que muestran cada forma de tomar decisiones en Java. La explicación de cada estructura está en la [guía de teoría](../../Guia%20de%20estudio%20-%20Teoria.md).

## Contenido

| Programa | Qué muestra | Salida o comportamiento |
|---|---|---|
| [Ifs](Ifs/src/App.java) | `if`, `if-else`, `else if` e `if` anidado | Un mensaje por cada estructura |
| [MayorEdad](MayorEdad/src/App.java) | `&&` y `\|\|` combinados con el código de un carácter | `Hola` o `Adios` |
| [OperadorTernario](OperadorTernario/src/OperadorTernario.java) | Elegir un texto en una línea | `Es mayor de edad` |
| [OR1](Or's/src/OR1.java) y [OR2](Or's/src/OR2.java) | Diferencia entre `\|\|` y `&&` con situaciones cotidianas | Dos mensajes cada uno |
| [Ascii](Or's/src/Ascii.java) | Un número guardado como `char` | `75 = K`, `247 = ÷` |
| [Despensa](EjercicioVideo/src/Despensa.java) | Menú de puestos y cálculo de sueldo | Sueldo según la opción |

## Una condición que conviene leer con calma

`MayorEdad` pide nombre y edad, y saluda solo si se cumple esta condición:

```java
if((edad >= 18 && asciCode == 97 && edad%2 == 0 && isWoman)||(isWoman && asciCode == 101 && edad >= 18))
```

Tiene dos grupos unidos por `||`. Basta con que uno se cumpla completo:

| Entrada | Primer grupo | Segundo grupo | Resultado |
|---|---|---|---|
| `ana`, 20 | Empieza con `a` (97) y la edad es par | No empieza con `e` | `Hola` |
| `elena`, 19 | No empieza con `a` | Empieza con `e` (101) y es mayor de edad | `Hola` |
| `Ana`, 20 | `A` es 65, no 97 | No empieza con `e` | `Adios` |

El último caso muestra que las mayúsculas tienen otro código. `nombre.toLowerCase().charAt(0)` lo resuelve.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java Ifs/src/App.java
java "Or's/src/OR1.java"
```

## Revisión

**Comprobado con:** compilación sin avisos y ejecución de todos los programas.

### Errores y cómo corregirlos

> **El sueldo se muestra dos veces.** [Despensa.java](EjercicioVideo/src/Despensa.java), línea 32.
> **Por qué ocurre:** la misma instrucción está repetida en la línea.
> **Cómo mejorarlo:** borrar una de las dos.

> **El menú repite un puesto.** [Despensa.java](EjercicioVideo/src/Despensa.java), líneas 11 y 13.
> **Por qué ocurre:** las opciones 1 y 3 dicen «Repositor», aunque tienen sueldos distintos. El usuario no puede saber cuál elegir.
> **Cómo mejorarlo:** escribir el nombre correcto del tercer puesto.

### Mejoras opcionales

- En `Despensa`, la condición de la línea 31 repite las comparaciones anteriores. Mostrar el sueldo solo cuando `sueldo > 0` evita modificar dos lugares al agregar un puesto.
- El sueldo de la opción 3 aparece como `31648.577999999998`. `System.out.printf("Tu sueldo es: $%.2f%n", sueldo)` lo muestra con dos decimales.
- En `Ascii`, el carácter 149 no se ve porque en Unicode es un carácter de control. ASCII termina en 127.
