# Serie de Fibonacci

Obtiene el número que ocupa la posición n en la serie 0, 1, 1, 2, 3, 5, 8… con recursividad y con un ciclo.

## Objetivo

Objetivo inferido del programa.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Fibonacci con recursividad | [`fibonacciRecursivo`](Fibonacci/src/Operaciones.java#L4) | Cumple |
| Fibonacci con un ciclo | [`fibonacciIterativo`](Fibonacci/src/Operaciones.java#L20) | No cumple para n = 1 |

## Cómo funciona

Cada número es la suma de los dos anteriores. Hay dos casos base, 0 y 1, porque el cálculo siempre necesita dos valores previos.

La versión recursiva repite trabajo. Para calcular f(4) resuelve f(2) dos veces:

```mermaid
flowchart TD
    A["f(4)"] --> B["f(3)"]
    A --> C["f(2)"]
    B --> D["f(2)"]
    B --> E["f(1)"]
    C --> F["f(1)"]
    C --> G["f(0)"]
    D --> H["f(1)"]
    D --> I["f(0)"]
```

El ciclo solo guarda los dos últimos números y hace una suma por vuelta.

```text
Ingresa un numero: 10
Fibonacci recursivo: 55
Fibonacci iterativo: 55
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Fibonacci/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las dos versiones coinciden, menos en la posición 1.
**Comprobado con:** 0, 1, 2, 10 y -1.

### Lo que está bien

- La versión recursiva tiene los dos casos base que necesita.
- Los comentarios explican qué guarda cada variable.

### Errores y cómo corregirlos

> **Para n = 1 la versión con ciclo responde 0.** [Operaciones.java](Fibonacci/src/Operaciones.java#L21), líneas 21 a 29.
> **Por qué está mal:** el ciclo empieza en 2, así que con n = 1 no se ejecuta y se devuelve `r`, que vale 0. El resultado correcto es 1.
> **Cómo mejorarlo:** devolver los dos primeros valores directamente.
>
> ```java
> if (n < 2) {
>     return n;
> }
> ```

> **Un número negativo cierra el programa.** [Operaciones.java](Fibonacci/src/Operaciones.java#L15), línea 15.
> **Por qué está mal:** la versión recursiva se aleja de los casos base y lanza `StackOverflowError`.
> **Cómo mejorarlo:** pedir otra vez el número cuando sea menor que 0.

### Mejoras opcionales

- El resultado es `int` y se desborda a partir de la posición 47. Con `long` se llega a la 92.
- La versión recursiva se vuelve lenta cerca de la posición 45, porque sus llamadas crecen de forma exponencial. Guardar los resultados ya calculados lo evita.

## Conceptos para repasar

- [Recursión o ciclo](../../Guia%20de%20estudio%20-%20Teoria.md#7-recursión-o-ciclo)
- [Costo de un algoritmo](../../Guia%20de%20estudio%20-%20Teoria.md#8-costo-de-un-algoritmo)

[Volver a los trabajos](../README.md)
