# Cadenas de caracteres

Programa que recorre una frase carácter por carácter para contar, invertir y reemplazar.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Recibir una frase | `leer.nextLine()`, línea 23 | Cumple |
| Contar sus vocales | Dos ciclos anidados, líneas 27 a 33 | Cumple parcialmente |
| Imprimirla en orden inverso | Ciclo descendente, líneas 36 a 38 | Cumple |
| Cambiar los espacios por otro carácter | Ciclo con condición, líneas 41 a 48 | Cumple |

## Cómo funciona

El código está en [EjercicioCadenas.java](EjercicioCadenas/src/ejerciciocadenas/EjercicioCadenas.java).

```text
Ingrese una frase: Hola Mundo

Numero de vocales: 4
Frase inversa: odnuM aloH
Frase sin espacios en blanco: Hola-Mundo
```

**Por qué `nextLine` y no `next`.** `next()` se detiene en el primer espacio y solo leería «Hola».

**Contar vocales.** Se toma un carácter a la vez con `substring(i, i+1)` y se compara con cada elemento del arreglo de vocales. `equalsIgnoreCase` evita tener que escribir también las mayúsculas.

**Invertir.** El ciclo empieza en `length()-1`, porque la primera posición es la 0. En una frase de 10 caracteres, la última posición es la 9.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java EjercicioCadenas/src/ejerciciocadenas/EjercicioCadenas.java
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución con una frase normal, una con acentos, una vacía y una con tabulador.

### Lo que está bien

- Funciona con una frase vacía, sin errores.
- Resuelve los tres puntos con ciclos, que es lo que se quería practicar.
- Los nombres `fraseInversa` y `fraseSinEspacios` dicen qué contienen.

### Errores y cómo corregirlos

> **Las vocales con acento no se cuentan.** [EjercicioCadenas.java](EjercicioCadenas/src/ejerciciocadenas/EjercicioCadenas.java), línea 26.
> **Por qué está mal:** para Java, `ó` y `o` son caracteres distintos. «Canción única» tiene 6 vocales y el programa cuenta 4.
> **Cómo mejorarlo:** incluir las vocales acentuadas y buscar el carácter con `indexOf`, que devuelve -1 si no lo encuentra. También desaparece el segundo ciclo.
>
> ```java
> String vocales = "aeiouáéíóúü";
> String minusculas = frase.toLowerCase();
> for (int i = 0; i < minusculas.length(); i++) {
>     if (vocales.indexOf(minusculas.charAt(i)) >= 0) {
>         numVocales++;
>     }
> }
> ```

### Mejoras opcionales

> **Unir cadenas dentro de un ciclo es lento con textos largos.** Líneas 37, 43 y 46.
> **Por qué conviene cambiarlo:** un `String` no se puede modificar. Cada `+=` crea uno nuevo y copia todo lo anterior.
> **Cómo mejorarlo:** usar `StringBuilder`, que sí se modifica.
>
> ```java
> String fraseInversa = new StringBuilder(frase).reverse().toString();
> ```

- El reemplazo de espacios ya existe en la clase `String`: `frase.replace(' ', '-')`.

## Conceptos para repasar

- [Cadenas de caracteres](../../Guia%20de%20estudio%20-%20Teoria.md#9-cadenas-de-caracteres)
- [Ciclos](../../Guia%20de%20estudio%20-%20Teoria.md#6-ciclos)

[Volver a los trabajos](../README.md)
