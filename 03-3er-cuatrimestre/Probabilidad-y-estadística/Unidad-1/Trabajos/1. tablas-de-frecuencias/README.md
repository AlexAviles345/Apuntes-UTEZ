# Tablas de distribución de frecuencias

Práctica individual en una hoja de cálculo: agrupar 21 datos en clases, calcular sus frecuencias, graficarlas y obtener las medidas del conjunto.

## Objetivo

El objetivo se deduce de la hoja: construir una tabla de frecuencias con la regla de Sturges y describir los datos con sus medidas.

| Requisito | Estado |
|---|---|
| Número de clases y ancho | Cumple |
| Límites y marca de clase | Cumple parcialmente |
| Frecuencias absoluta, relativa y porcentual, con sus acumuladas | Cumple |
| Histograma | Cumple parcialmente |
| Media, mediana y moda | Cumple |
| Varianza y desviación estándar | Cumple parcialmente |

## Cómo funciona

**Datos, ya ordenados:** 695, 922, 1183, 2259, 3167, 3305, 4397, 4688, 4715, 4721, 5667, 6745, 6821, 7342, 7499, 7597, 7780, 7940, 8918, 9808 y 9925. La hoja no indica qué miden ni en qué unidad.

**1. Número de clases.** Con la regla de Sturges y $n = 21$:

```math
k = 1 + 3.322 \log_{10}(21) = 5.39 \approx 5
```

**2. Ancho de clase.** Es el rango entre el número de clases:

```math
t = \frac{9925 - 695}{5} = 1846
```

**3. Tabla.** La primera clase empieza en el dato menor. Cada una de las siguientes suma 1846.

| Clase | Marca $x_i$ | $f_i$ | $F_i$ | $f_r$ | $F_r$ | Porcentual | Porcentual acumulada |
|---|---:|---:|---:|---:|---:|---:|---:|
| [695, 2541) | 1618 | 4 | 4 | 0.1905 | 0.1905 | 19.05 % | 19.05 % |
| [2541, 4387) | 3464 | 2 | 6 | 0.0952 | 0.2857 | 9.52 % | 28.57 % |
| [4387, 6233) | 5310 | 5 | 11 | 0.2381 | 0.5238 | 23.81 % | 52.38 % |
| [6233, 8079) | 7156 | 7 | 18 | 0.3333 | 0.8571 | 33.33 % | 85.71 % |
| [8079, 9925] | 9002 | 3 | 21 | 0.1429 | 1.0000 | 14.29 % | 100 % |

![Histograma con las frecuencias 4, 2, 5, 7 y 3 en las cinco clases](imagenes/01-histograma.webp)

La clase con más datos es [6233, 8079): reúne la tercera parte.

**4. Medidas.** Se calcularon con los 21 datos, sin agrupar.

| Medida | Función de la hoja | Resultado |
|---|---|---:|
| Media | `AVERAGE` | 5528.29 |
| Mediana | `MEDIAN` | 5667 |
| Moda | — | No hay, ningún valor se repite |
| Varianza | `VAR.P` | 7 743 492.97 |
| Desviación estándar | `STDEV.P` | 2782.71 |

### Fórmulas de la hoja

Con los datos en `A2:A22`, `n` en `B24`, `k` en `C25` y el ancho en `B26`:

| Columna | Fórmula |
|---|---|
| Límite inferior | `=C2+$B$26` |
| Límite superior | `=C3`, el inferior de la clase siguiente |
| Marca de clase | `=(C2+D2)/2` |
| Frecuencia acumulada | `=F3+G2` |
| Frecuencia relativa | `=F2/$B$24` |
| Frecuencia porcentual | `=H2*100` |

El signo `$` fija la celda, así que la fórmula se puede arrastrar sin que cambie la referencia a `n` o al ancho.

## Ejecución

[frecuencias.py](frecuencias.py) repite la práctica en Python y agrega las medidas para datos agrupados. No necesita librerías, salvo `matplotlib` para el histograma.

```bash
python frecuencias.py
python frecuencias.py --grafica
```

```text
n = 21, k = 5, ancho = 1846

Clase           Marca   fi  Fi     fr     fp
[695, 2541)      1618    4   4 0.1905 19.05%
[2541, 4387)     3464    2   6 0.0952  9.52%
[4387, 6233)     5310    5  11 0.2381 23.81%
[6233, 8079)     7156    7  18 0.3333 33.33%
[8079, 9925]     9002    3  21 0.1429 14.29%

                        Sin agrupar   Agrupados
Media                       5528.29     5573.71
Mediana                     5667.00     6048.40
Moda                         no hay     6848.33
Desviación poblacional      2782.71     2436.09
Desviación muestral         2851.43     2496.25
```

Los resultados agrupados son una aproximación: la tabla ya no guarda cada dato, solo cuántos hay en cada clase.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La tabla y las medidas están bien calculadas. Falta aclarar tres decisiones que cambian la lectura.
**Comprobado con:** el conteo y las medidas repetidos en Python. Coinciden todos los valores de la hoja.

### Lo que está bien

- Las clases cubren todos los datos: la primera empieza en el menor y la última termina en el mayor.
- Usa referencias absolutas, así que las columnas se llenan arrastrando.
- Las frecuencias suman 21 y las relativas suman 1, que es la comprobación básica de la tabla.
- Distingue «no hay moda» de una moda igual a cero.

### Errores y cómo corregirlos

> **Usa la varianza y la desviación de una población sin decir que los datos lo son.**
> **Por qué está mal:** `VAR.P` divide entre $n$ y `VAR.S` entre $n - 1$. Con 21 datos la diferencia se nota: 2782.71 contra 2851.43. Si los datos son una muestra, el primer valor queda por debajo de lo que se quiere estimar.
> **Cómo mejorarlo:** escribir si es población o muestra, y usar `STDEV.S` y `VAR.S` en el segundo caso. ✔

> **El límite superior de una clase es también el inferior de la siguiente, sin decir a cuál pertenece.**
> **Por qué está mal:** un dato igual a 2541 cabría en las dos primeras clases y se podría contar dos veces. Aquí no pasa porque ningún dato coincide con un límite.
> **Cómo mejorarlo:** indicar que cada clase incluye su límite inferior y no el superior, salvo la última: `[695, 2541)`. ✔

> **Las frecuencias absolutas están escritas a mano.**
> **Por qué está mal:** son correctas, pero si cambia un dato la tabla no se entera y las demás columnas quedan mal.
> **Cómo mejorarlo:** contarlas con una fórmula. En la última clase, `<` se cambia por `<=`.
>
> ```text
> =COUNTIFS($A$2:$A$22,">="&C2,$A$2:$A$22,"<"&D2)
> ```

> **La gráfica no tiene título ni nombres en los ejes, y cada barra muestra solo su límite inferior.**
> **Por qué está mal:** quien la ve no sabe qué se cuenta ni dónde termina cada clase.
> **Cómo mejorarlo:** nombrar los ejes y poner los límites en los bordes de las barras, como en la imagen de arriba.

### Mejoras opcionales

- Calcular también la media, la mediana y la moda con la tabla, para ver cuánto se alejan de las reales.
- Agregar la ojiva. Las frecuencias acumuladas ya están listas.
- Anotar qué miden los datos y su unidad.
- Probar con 6 clases. Sturges da 5.39 y algunos autores redondean siempre hacia arriba.

## Conceptos para repasar

- [Construir una tabla de frecuencias](../../Guia%20de%20estudio%20-%20Teoria.md#6-frecuencias-de-datos-cuantitativos)
- [Medidas con datos agrupados](../../Guia%20de%20estudio%20-%20Teoria.md#9-medidas-con-datos-agrupados)
- [Población o muestra en la varianza](../../Guia%20de%20estudio%20-%20Teoria.md#10-medidas-de-dispersión)

[Volver a la materia](../../../README.md)
