# Palíndromo con pila y cola

Comprueba si una palabra se lee igual en los dos sentidos comparando lo que sale de una pila con lo que sale de una cola.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Usar una pila y una cola propias | [App.java](Palindromo/src/App.java#L16), líneas 16 y 17 | Cumple |
| Decir si la palabra es un palíndromo | [`esPalindromo`](Palindromo/src/App.java#L14) | Cumple parcialmente |

## Cómo funciona

Cada letra entra a las dos estructuras. La cola las devuelve en el orden original y la pila al revés. Si todas las parejas coinciden, es un palíndromo.

| | 1.ª | 2.ª | 3.ª | 4.ª |
|---|---|---|---|---|
| Cola de `hola` | h | o | l | a |
| Pila de `hola` | a | l | o | h |
| ¿Iguales? | No | No | No | No |

```text
reconocer es palindromo? = true
hola es palindromo? = false
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Palindromo/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Funciona con palabras en minúsculas sin acentos ni `ñ`.
**Comprobado con:** `reconocer`, `hola`, `Ana`, `ñañ` y una entrada vacía.

### Lo que está bien

- La solución muestra con claridad la diferencia entre LIFO y FIFO.
- El método devuelve un `boolean` y no depende de la entrada por teclado.

### Errores y cómo corregirlos

> **Compara caracteres con `!=`.** [App.java](Palindromo/src/App.java#L34), línea 34.
> **Por qué está mal:** `poll()` y `pop()` devuelven objetos `Character`. `!=` compara si son el mismo objeto. Java solo reutiliza los que tienen código hasta 127, así que con `ñañ` responde `false`.
> **Cómo mejorarlo:** usar `equals`. También se puede terminar en cuanto una pareja no coincide.
>
> ```java
> if (!queue.poll().equals(stack.pop())) {
>     return false;
> }
> ```

> **Las mayúsculas cambian el resultado.** [App.java](Palindromo/src/App.java#L9), línea 9.
> **Por qué está mal:** `Ana` responde `false` porque `A` y `a` son caracteres distintos.
> **Cómo mejorarlo:** normalizar el texto antes de comparar. Esta línea también permite frases, como `Anita lava la tina`:
>
> ```java
> String limpia = palabra.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
> ```

### Mejoras opcionales

- El comentario de la línea 34 dice "devuelve true", pero ahí se asigna `false`.
- Los acentos también cuentan como letras distintas: `á` no es igual a `a`.

## Conceptos para repasar

- [Problemas que se resuelven con pilas y colas](../../Guia%20de%20estudio%20-%20Teoria.md#6-problemas-que-se-resuelven-con-pilas-y-colas)
- [Comparar objetos](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-comparar-objetos)

[Volver a los trabajos](../README.md)
