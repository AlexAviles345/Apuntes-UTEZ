# Pseudocódigo en PSeInt

Dos algoritmos que agregan decisiones y repeticiones a un programa que solo leía, calculaba y mostraba.

## Objetivo

| Archivo | Objetivo | Estado |
|---|---|---|
| [Suma2.psc](Suma2.psc) | Sumar dos números y volver a pedirlos mientras la suma sea menor que 10 | Cumple |
| [PerimetroFiguras.psc](PerimetroFiguras.psc) | Calcular el perímetro de un cuadrado, un triángulo o un círculo elegido en un menú | Cumple parcialmente |

El objetivo de `PerimetroFiguras.psc` se deduce de lo que hace el programa.

## Cómo funciona

### Suma con condición

```mermaid
flowchart TD
    A([Inicio]) --> B[resultado ← 0]
    B --> C{¿resultado < 10?}
    C -- Sí --> D[/Leer num1 y num2/]
    D --> E[resultado ← num1 + num2]
    E --> C
    C -- No --> F[/Mostrar resultado/]
    F --> G([Fin])
```

`resultado` empieza en `0` para que la condición se cumpla la primera vez. `Mientras` evalúa la condición antes de entrar, así que con un valor inicial de 10 o más nunca pediría los datos. Con las entradas 2 y 3 vuelve a pedir los datos. Con 6 y 7 termina y muestra `13`.

### Perímetro de figuras

| Opción | Figura | Cálculo |
|---|---|---|
| 1 | Cuadrado | `lado * 4` |
| 2 | Triángulo | Suma de tres lados, pedidos dentro de un ciclo |
| 3 | Círculo | `2 * 3.1416 * radio` |

En el triángulo aparecen dos ideas que se usan todo el tiempo. `ladosTriangulo` es un **contador**, porque aumenta de uno en uno. `perimetroF` es un **acumulador**, porque suma en cada vuelta un valor distinto.

## Ejecución

Abre los archivos en [PSeInt](https://pseint.sourceforge.net/) con el perfil **Flexible**, en **Configurar → Opciones del Lenguaje**.

## Revisión

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución en los perfiles Flexible y Estricto. `Suma2.psc` funciona en los dos. `PerimetroFiguras.psc` calcula bien las tres figuras en Flexible y no inicia en Estricto.

### Lo que está bien

- Las variables que se usan en ciclos tienen un valor inicial.
- El menú avisa cuando la opción no existe.
- El triángulo pide los lados en un ciclo, sin repetir tres veces el mismo código.

### Errores y cómo corregirlos

> **El programa no inicia en el perfil Estricto.** [PerimetroFiguras.psc](PerimetroFiguras.psc), línea 29 y cierres de bloque.
> **Por qué está mal:** asigna con `=`, que en pseudocódigo se usa para comparar, y escribe `Fin Si` y `Fin Mientras` separados. El perfil Flexible lo tolera.
> **Cómo mejorarlo:** asignar siempre con `<-`, igual que en el resto del archivo, y escribir `FinSi` y `FinMientras`. Con esos cambios funciona en ambos perfiles.
>
> ```text
> ladosTriangulo <- ladosTriangulo + 1;
> ```

> **Acepta medidas imposibles.** [PerimetroFiguras.psc](PerimetroFiguras.psc), líneas 19, 27 y 36.
> **Por qué está mal:** un cuadrado de lado `-5` tiene un perímetro de `-20`. También calcula el perímetro de un triángulo con lados 1, 1 y 10, que no puede existir.
> **Cómo mejorarlo:** exigir medidas mayores que cero y comprobar que la suma de dos lados siempre sea mayor que el tercero.
>
> ```text
> Si a > 0 Y b > 0 Y c > 0 Y a + b > c Y a + c > b Y b + c > a Entonces
>     Escribir "Perimetro: ", a + b + c;
> SiNo
>     Escribir "Esas medidas no forman un triangulo";
> FinSi
> ```

### Mejoras opcionales

> **`Suma2.psc` no explica por qué vuelve a preguntar.** [Suma2.psc](Suma2.psc), líneas 5 a 11.
> **Por qué conviene cambiarlo:** quien usa el programa puede pensar que falló.
> **Cómo mejorarlo:** mostrar un aviso. `Repetir … Hasta Que` también expresa mejor la intención, porque los datos se piden al menos una vez.
>
> ```text
> Repetir
>     Escribir "Ingrese el primer numero:";
>     Leer num1;
>     Escribir "Ingrese el segundo numero:";
>     Leer num2;
>     resultado <- num1 + num2;
>     Si resultado < 10 Entonces
>         Escribir "La suma debe ser 10 o mayor. Intente de nuevo.";
>     FinSi
> Hasta Que resultado >= 10
> ```

- En el menú, `Segun` se lee mejor que varios `Si` seguidos, porque todas las comparaciones usan la misma variable.

## Conceptos para repasar

- [Símbolos del diagrama de flujo](../../Guia%20de%20estudio%20-%20Teoria.md#en-diagrama-de-flujo)
- [Variables y constantes](../../Guia%20de%20estudio%20-%20Teoria.md#3-variables-y-constantes)

[Volver a los trabajos](../README.md)
