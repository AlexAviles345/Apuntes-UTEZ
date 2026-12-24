# Apuntes de ciclos

[App.java](Ciclos/src/App.java) muestra los tres ciclos de Java con el mismo propósito: imprimir números consecutivos.

| Ciclo | Líneas | Imprime |
|---|---|---|
| `for` | 3 a 5 | 1 a 10 |
| `while` | 7 a 11 | 1 a 5 |
| `do-while` | 13 a 17 | 1 a 5 |

En el `for`, el inicio, la condición y el incremento están en una sola línea. En los otros dos, la variable se declara antes y se incrementa dentro del bloque. Si se olvida ese incremento, el ciclo nunca termina.

La diferencia entre `while` y `do-while` aparece cuando la condición es falsa desde el inicio. Con `x = 10`, el `while` no imprimiría nada y el `do-while` imprimiría `10` una vez.

## Ejecución

```bash
java Ciclos/src/App.java
```

## Revisión

**Comprobado con:** ejecución del programa. La salida coincide con la tabla.

## Conceptos para repasar

- [Ciclos](../../Guia%20de%20estudio%20-%20Teoria.md#7-ciclos)
