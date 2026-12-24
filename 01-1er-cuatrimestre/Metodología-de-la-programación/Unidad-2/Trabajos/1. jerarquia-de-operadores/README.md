# Jerarquía de operadores

Cinco operaciones resueltas paso a paso y comprobadas con un programa en Java.

## Objetivo

Resolver cada expresión respetando la prioridad de los operadores y confirmar el resultado en [Jerarquias.java](Jerarquias/src/Jerarquias.java).

## Desarrollo

| # | Expresión | Pasos | Resultado |
|---|---|---|---|
| 1 | `5 * 4 + 8 / 2 - 1` | 20 + 4 − 1 | 23 |
| 2 | `10 + 5 * 2 - 3 / 3` | 10 + 10 − 1 | 19 |
| 3 | `(6 + 3) * 2 - 8 / 4` | 9 × 2 − 2 = 18 − 2 | 16 |
| 4 | `4² + (4 * 5) / 2 - 3` | 16 + 20 / 2 − 3 = 16 + 10 − 3 | 23 |
| 5 | `8(4 - 2√36) + 7(3 * 2 / 2)²` | 8(4 − 12) + 7(3)² = −64 + 63 | −1 |

La operación 5 es la más completa. Primero se resuelve la raíz, después la multiplicación dentro del paréntesis y al final la resta:

```text
8(4 - 2√36) + 7(3 * 2 / 2)²
8(4 - 2 * 6) + 7(6 / 2)²
8(4 - 12) + 7(3)²
8(-8) + 7(9)
-64 + 63
-1
```

## De la notación matemática a Java

| Notación | Java |
|---|---|
| 4² | `Math.pow(4, 2)` |
| √36 | `Math.sqrt(36)` |
| 8(4 − 12) | `8*(4-12)` |

En Java la multiplicación siempre se escribe. `8(4-12)` no compila.

## Ejecución

```bash
java Jerarquias/src/Jerarquias.java
```

```text
Operacion 1: 23.0
Operacion 2: 19.0
Operacion 3: 16.0
Operacion 4: 23.0
Operacion 5: -1.0
```

El `.0` aparece porque `resultado` es de tipo `double`.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** ejecución del programa. Los cinco resultados coinciden con el desarrollo.

### Mejoras opcionales

> **Las divisiones se hacen entre enteros.** [Jerarquias.java](Jerarquias/src/Jerarquias.java), líneas 5 a 17.
> **Por qué conviene cuidarlo:** aquí todas son exactas, así que no afecta. Con `9 / 2` el resultado sería `4`, aunque la variable sea `double`, porque la división ocurre antes de guardar el valor.
> **Cómo mejorarlo:** escribir un operando con decimales, `9 / 2.0`.

## Conceptos para repasar

- [Jerarquía de operadores](../../Guia%20de%20estudio%20-%20Teoria.md#1-jerarquía-de-operadores)

[Volver a los trabajos](../README.md)
