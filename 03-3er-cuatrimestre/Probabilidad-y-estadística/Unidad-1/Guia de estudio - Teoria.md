# Unidad 1 — Muestreo y estadística descriptiva

Mil datos sueltos no dicen nada. Esta unidad muestra cómo elegir qué datos tomar, cómo ordenarlos en una tabla y cómo resumirlos en pocos números sin perder lo importante.

## Tabla de Contenidos

1. [Población y muestra](#1-población-y-muestra)
2. [Tipos de datos](#2-tipos-de-datos)
3. [Métodos de muestreo](#3-métodos-de-muestreo)
4. [Números aleatorios](#4-números-aleatorios)
5. [Frecuencias de datos cualitativos](#5-frecuencias-de-datos-cualitativos)
6. [Frecuencias de datos cuantitativos](#6-frecuencias-de-datos-cuantitativos)
7. [Histograma y ojiva](#7-histograma-y-ojiva)
8. [Medidas de tendencia central](#8-medidas-de-tendencia-central)
9. [Medidas con datos agrupados](#9-medidas-con-datos-agrupados)
10. [Medidas de dispersión](#10-medidas-de-dispersión)
11. [Qué medida usar](#11-qué-medida-usar)
12. [Los cálculos en Python](#12-los-cálculos-en-python)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Población y muestra

| Concepto | Qué es | Ejemplo |
|---|---|---|
| **Población** | Todos los elementos que interesa estudiar | Las 50 000 peticiones que recibió un servidor en el día |
| **Muestra** | Una parte de la población | 200 de esas peticiones |
| **Parámetro** | Un número que describe a la población | El tiempo promedio de las 50 000 |
| **Estadístico** | Un número que describe a la muestra | El tiempo promedio de las 200 |

El parámetro es lo que se quiere saber. El estadístico es lo que se puede calcular. Por eso llevan símbolos distintos:

| Medida | Población | Muestra |
|---|:---:|:---:|
| Tamaño | $N$ | $n$ |
| Media | $\mu$ | $\bar{x}$ |
| Desviación estándar | $\sigma$ | $s$ |
| Proporción | $p$ | $\bar{p}$ |

**Por qué usar una muestra:**

- Revisar a toda la población tarda o cuesta demasiado.
- No se puede llegar a todos los elementos.
- La prueba destruye el objeto, como medir cuánto resiste una pieza hasta romperse.
- Una muestra bien elegida da un resultado suficientemente bueno.

## 2. Tipos de datos

```mermaid
flowchart TD
    D[Datos] --> C[Cualitativos<br/>describen una categoría]
    D --> Q[Cuantitativos<br/>son números con los que se opera]
    C --> C1["Tipo de falla, sistema operativo"]
    Q --> Q1["Discretos: se cuentan<br/>usuarios, errores"]
    Q --> Q2["Continuos: se miden<br/>tiempo, peso, temperatura"]
```

Un dato escrito con números no siempre es cuantitativo. Un código postal o un número de puerto son **etiquetas**: promediarlos no significa nada.

## 3. Métodos de muestreo

Los cuatro métodos usan el azar. Cambia la forma de aplicarlo.

![Cuatro cuadrículas de 60 puntos: 12 al azar, uno de cada cinco, cuatro de cada estrato y tres grupos completos](imagenes/01-tipos-de-muestreo.webp)

| Método | Cómo se hace | Cuándo conviene | Cuidado con |
|---|---|---|---|
| **Aleatorio simple** | Cada elemento tiene la misma probabilidad de salir | Hay una lista completa y manejable | Puede dejar fuera a un grupo pequeño |
| **Sistemático** | Se elige un inicio al azar y luego uno de cada $k$ | Los elementos llegan en fila: registros, clientes, piezas | Un patrón en la lista que coincida con $k$ |
| **Estratificado** | Se separa en grupos parecidos por dentro (**estratos**) y se toma una parte de cada uno | Hay grupos distintos entre sí y todos deben aparecer | Hay que conocer el tamaño de cada estrato |
| **Por conglomerados** | Se separa en grupos variados por dentro, se eligen algunos al azar y se estudian | La población está dispersa, por ejemplo por ciudades | Si los grupos se parecen poco entre sí, el resultado es menos preciso |

**Sistemático.** De 200 cuentas se quieren revisar 20:

```math
k = \frac{N}{n} = \frac{200}{20} = 10
```

Si el inicio al azar es 7, se revisan las cuentas 7, 17, 27, …, 197. Cuando $k$ no es entero se redondea hacia abajo, para no salirse de la lista.

**Estratificado.** Una escuela tiene 150 alumnos de software, 90 de redes y 60 de diseño. Para una muestra de 40 se respeta la proporción de cada carrera:

| Estrato | Alumnos | Proporción | En la muestra |
|---|---:|---:|---:|
| Software | 150 | 0.50 | 20 |
| Redes | 90 | 0.30 | 12 |
| Diseño | 60 | 0.20 | 8 |
| **Total** | **300** | **1.00** | **40** |

> **Estrato y conglomerado no son lo mismo.** De los estratos se toma una parte de **todos**. De los conglomerados se eligen solo **algunos**.

## 4. Números aleatorios

Elegir «al azar» a ojo no es aleatorio: se tiende a escoger lo que está a la mano. Para evitarlo se numera la población y se usan números aleatorios.

**Con una tabla de números aleatorios:**

1. Numera los elementos con la misma cantidad de dígitos: de 001 a 200.
2. Elige un punto de inicio cualquiera en la tabla.
3. Lee grupos de tres dígitos, uno tras otro.
4. Descarta los que no existan, como 583, y los repetidos.
5. Termina al completar la muestra.

**Con Python:**

```python
import random

random.seed(7)
muestra = random.sample(range(1, 201), 5)
print(sorted(muestra))
```

```text
[13, 39, 83, 102, 167]
```

`sample` no repite elementos. `seed` fija la secuencia, para que otra persona obtenga la misma muestra y pueda comprobar el resultado.

## 5. Frecuencias de datos cualitativos

La **frecuencia absoluta** cuenta cuántas veces aparece una categoría. La **relativa** la compara con el total y la **porcentual** la expresa en porcentaje:

```math
f_r = \frac{f}{n} \qquad\qquad f_p = f_r \times 100
```

Una mesa de ayuda recibió 40 reportes:

| Tipo de reporte | $f$ | $f_r$ | $f_p$ |
|---|---:|---:|---:|
| Red | 14 | 0.35 | 35 % |
| Software | 12 | 0.30 | 30 % |
| Contraseñas | 8 | 0.20 | 20 % |
| Hardware | 6 | 0.15 | 15 % |
| **Total** | **40** | **1.00** | **100 %** |

![Barras horizontales: red 14, software 12, contraseñas 8 y hardware 6](imagenes/02-barras.webp)

- La **gráfica de barras** compara cantidades. Es más fácil de leer si las barras van de mayor a menor.
- La **gráfica de pastel** muestra partes de un total. Cada rebanada mide $f_r \times 360$ grados: la de red mide 126°. Funciona con pocas categorías.

## 6. Frecuencias de datos cuantitativos

Con números que casi no se repiten, contar cada valor no resume nada. Se agrupan en **clases**.

**Ejemplo:** tiempo de respuesta, en milisegundos, de 30 peticiones ya ordenadas.

```text
 82  88  95  99 104 107 110 113 115 118
121 123 125 126 128 131 133 134 137 140
142 145 148 151 156 162 167 174 185 202
```

**Paso 1. Número de clases.** La **regla de Sturges** da un punto de partida:

```math
k = 1 + 3.322 \log_{10}(n) = 1 + 3.322 \log_{10}(30) = 5.91 \approx 6
```

**Paso 2. Ancho de clase.** Si no sale exacto, se redondea hacia arriba para que quepan todos los datos.

```math
t = \frac{V_{max} - V_{min}}{k} = \frac{202 - 82}{6} = 20
```

**Paso 3. Límites.** Se empieza en el menor y se suma el ancho.

**Paso 4. Marca de clase.** Es el punto medio y representa a toda la clase:

```math
x_i = \frac{L_{inferior} + L_{superior}}{2}
```

**Paso 5. Frecuencias.** Se cuenta cuántos datos caen en cada clase y se acumulan.

| Clase | $x_i$ | $f_i$ | $F_i$ | $f_r$ | $F_r$ |
|---|---:|---:|---:|---:|---:|
| [82, 102) | 92 | 4 | 4 | 0.1333 | 0.1333 |
| [102, 122) | 112 | 7 | 11 | 0.2333 | 0.3667 |
| [122, 142) | 132 | 9 | 20 | 0.3000 | 0.6667 |
| [142, 162) | 152 | 5 | 25 | 0.1667 | 0.8333 |
| [162, 182) | 172 | 3 | 28 | 0.1000 | 0.9333 |
| [182, 202] | 192 | 2 | 30 | 0.0667 | 1.0000 |

El corchete `[` incluye el valor y el paréntesis `)` lo deja fuera. Así, 142 pertenece solo a la cuarta clase.

**Cómo se lee:** $f_i = 9$ significa que 9 peticiones tardaron entre 122 y 142 ms. $F_r = 0.6667$ significa que dos de cada tres tardaron menos de 142 ms.

**Límites y fronteras.** Con datos enteros también se escriben clases que no se tocan, como 82–101 y 102–121. En ese caso la **frontera** es el punto medio entre las dos: 101.5. Con intervalos `[ )` no hace falta.

> **Comprobación rápida:** la suma de $f_i$ es $n$, la última $F_i$ es $n$ y la suma de $f_r$ es 1. Si no, falta o sobra un dato.

El trabajo [Tablas de distribución de frecuencias](Trabajos/1.%20tablas-de-frecuencias/README.md) aplica estos pasos en una hoja de cálculo.

## 7. Histograma y ojiva

![A la izquierda, histograma con frecuencias 4, 7, 9, 5, 3 y 2. A la derecha, ojiva que llega a 30 y marca la mediana en 130.9 ms](imagenes/03-histograma-y-ojiva.webp)

| Gráfica | Qué muestra | Cómo se hace |
|---|---|---|
| **Histograma** | Dónde se concentran los datos y qué forma tienen | Una barra por clase, sin espacio entre ellas |
| **Ojiva** | Cuántos datos hay por debajo de un valor | Una línea con el límite superior y la frecuencia acumulada, que empieza en cero |

En un histograma las barras se tocan porque los valores son continuos. En una gráfica de barras van separadas porque son categorías.

**Forma.** En el ejemplo la cola larga queda a la derecha: hay pocas peticiones muy lentas. Se llama **asimetría positiva** o sesgo a la derecha, y es normal en tiempos de respuesta.

## 8. Medidas de tendencia central

Resumen los datos en un valor «típico». **Ejemplo:** commits por día durante 9 días, ya ordenados: 1, 2, 3, 4, 5, 5, 5, 8, 12.

**Media.** Suma todo y divide entre la cantidad:

```math
\bar{x} = \frac{\sum x}{n} = \frac{45}{9} = 5
```

La fórmula de la población es igual, con $\mu$ y $N$.

**Mediana.** Es el valor del centro, con los datos **ordenados**.

- Si $n$ es impar, es el dato de en medio. Aquí es el quinto: 5.
- Si $n$ es par, es el promedio de los dos del centro. En las 30 peticiones: $(128 + 131) / 2 = 129.5$.

**Moda.** Es el valor que más se repite: 5. Puede haber dos (**bimodal**), más de dos (**multimodal**) o ninguna.

**Mitad de rango.** Es el punto medio entre el menor y el mayor:

```math
\frac{V_{max} + V_{min}}{2} = \frac{12 + 1}{2} = 6.5
```

**Qué pasa con un valor extremo.** Si el último día hubo 57 commits en lugar de 12:

| Medida | Con 12 | Con 57 |
|---|---:|---:|
| Media | 5 | 10 |
| Mediana | 5 | 5 |
| Moda | 5 | 5 |
| Mitad de rango | 6.5 | 29 |

La media se duplicó por un solo dato. La mediana no cambió: por eso se dice que es **resistente**.

## 9. Medidas con datos agrupados

Si solo se tiene la tabla, los datos exactos se perdieron. Se aproximan suponiendo que cada clase se reparte de forma pareja. Los ejemplos usan la tabla de las 30 peticiones.

**Media.** Cada marca de clase cuenta tantas veces como su frecuencia:

```math
\bar{x} = \frac{\sum f_i x_i}{n} = \frac{368 + 784 + 1188 + 760 + 516 + 384}{30} = \frac{4000}{30} = 133.33
```

**Mediana.** Se busca la clase donde la frecuencia acumulada llega a $n / 2 = 15$. Es la tercera, [122, 142):

```math
Me = L_i + \frac{\frac{n}{2} - F_{i-1}}{f_i} \cdot t = 122 + \frac{15 - 11}{9} \cdot 20 = 130.89
```

- $L_i$: límite inferior de esa clase.
- $F_{i-1}$: acumulada de la clase **anterior**.
- $f_i$: frecuencia de esa clase.
- $t$: ancho de clase.

**Moda.** Se usa la clase con mayor frecuencia, que también es la tercera:

```math
Mo = L_i + \frac{f_i - f_{i-1}}{(f_i - f_{i-1}) + (f_i - f_{i+1})} \cdot t = 122 + \frac{9 - 7}{(9 - 7) + (9 - 5)} \cdot 20 = 128.67
```

| Medida | Con la tabla | Con los 30 datos |
|---|---:|---:|
| Media | 133.33 | 132.03 |
| Mediana | 130.89 | 129.50 |
| Moda | 128.67 | No hay, ningún valor se repite |

**Si las clases tienen anchos distintos**, no se compara la frecuencia sino la **altura** $h_i = f_i / t_i$. Una clase el doble de ancha reúne más datos solo por ser más grande.

## 10. Medidas de dispersión

Dos servidores pueden promediar 120 ms: uno siempre tarda 120 y el otro va de 20 a 300. La media es igual, la experiencia no. La **dispersión** mide qué tan separados están los datos.

Con los commits (media 5):

| $x$ | $x - \bar{x}$ | $\lvert x - \bar{x} \rvert$ | $(x - \bar{x})^2$ |
|---:|---:|---:|---:|
| 1 | −4 | 4 | 16 |
| 2 | −3 | 3 | 9 |
| 3 | −2 | 2 | 4 |
| 4 | −1 | 1 | 1 |
| 5 | 0 | 0 | 0 |
| 5 | 0 | 0 | 0 |
| 5 | 0 | 0 | 0 |
| 8 | 3 | 3 | 9 |
| 12 | 7 | 7 | 49 |
| **Suma** | **0** | **20** | **88** |

Las diferencias siempre suman cero. Por eso se toma el valor absoluto o se elevan al cuadrado.

| Medida | Fórmula | Resultado |
|---|:---:|---:|
| **Rango** | $V_{max} - V_{min}$ | 11 |
| **Desviación media** | $\sum \lvert x - \bar{x} \rvert / n$ | 20 / 9 = 2.22 |
| **Varianza de una población** | $\sigma^2 = \sum (x - \mu)^2 / N$ | 88 / 9 = 9.78 |
| **Varianza de una muestra** | $s^2 = \sum (x - \bar{x})^2 / (n - 1)$ | 88 / 8 = 11 |

La **desviación estándar** es la raíz de la varianza. Regresa el resultado a la unidad original, porque la varianza queda en unidades al cuadrado:

```math
\sigma = \sqrt{9.78} = 3.13 \qquad\qquad s = \sqrt{11} = 3.32
```

> **Por qué se divide entre n − 1.** La muestra se compara con su propia media, que siempre le queda más cerca que la de la población. Dividir entre $n$ daría una dispersión demasiado pequeña. Quitar 1 lo compensa.

**Con datos agrupados** cada cuadrado se multiplica por su frecuencia. Con las peticiones y $\bar{x} = 133.33$, esa suma es 23 146.67:

```math
s^2 = \frac{\sum f_i (x_i - \bar{x})^2}{n - 1} = \frac{23146.67}{29} = 798.16 \qquad\qquad s = 28.25
```

**Coeficiente de variación.** Expresa la desviación como porcentaje de la media:

```math
CV = \frac{s}{\bar{x}} \times 100
```

Sirve para comparar grupos con medias o unidades distintas:

| Servidor | Media | Desviación | CV |
|---|---:|---:|---:|
| A | 120 ms | 12 ms | 10 % |
| B | 20 ms | 6 ms | 30 % |

A tiene la desviación mayor, pero B es el más irregular en proporción a lo que tarda.

## 11. Qué medida usar

| Situación | Centro | Dispersión |
|---|---|---|
| Datos sin valores extremos | Media | Desviación estándar |
| Hay valores extremos: salarios, tiempos de respuesta | Mediana | Rango o percentiles |
| Datos cualitativos | Moda | Frecuencias |
| Comparar grupos con medias muy distintas | Media | Coeficiente de variación |

Comparar la media y la mediana da una pista de la forma. Si la media es claramente mayor, hay valores altos que la jalan.

## 12. Los cálculos en Python

El módulo `statistics` viene con Python y separa población (`p`) de muestra:

```python
import statistics as st

commits = [1, 2, 3, 4, 5, 5, 5, 8, 12]

print("Media:", st.mean(commits))
print("Mediana:", st.median(commits))
print("Moda:", st.multimode(commits))
print("Desviación poblacional:", round(st.pstdev(commits), 2))
print("Desviación muestral:", round(st.stdev(commits), 2))
```

```text
Media: 5
Mediana: 5
Moda: [5]
Desviación poblacional: 3.13
Desviación muestral: 3.32
```

> **Cuidado con los valores predeterminados.** `numpy.std()` divide entre $n$, y `DataFrame.std()` de pandas divide entre $n - 1$. Con los mismos datos dan resultados distintos. En NumPy se cambia con `ddof=1`.

Para la tabla completa, consulta [frecuencias.py](Trabajos/1.%20tablas-de-frecuencias/frecuencias.py).

## 13. Preguntas de repaso

**1.** Se mide el peso de 10 frascos de una producción de 5 000 y el promedio es 410 g. ¿Es un parámetro o un estadístico?

<details>
<summary>Ver respuesta</summary>

Un estadístico, porque se calculó con una muestra. El parámetro sería el promedio de los 5 000 frascos.

</details>

**2.** Una fábrica produce lotes de 10 piezas con un molde de 10 cavidades. ¿Por qué es mala idea revisar una de cada 10?

<details>
<summary>Ver respuesta</summary>

Siempre se revisaría la pieza de la misma cavidad. Si otra cavidad está dañada, nunca se detecta. El orden de la lista coincide con $k$, que es el problema del muestreo sistemático.

</details>

**3.** ¿En qué se diferencian un histograma y una gráfica de barras?

<details>
<summary>Ver respuesta</summary>

El histograma muestra datos cuantitativos agrupados en clases seguidas, por eso las barras se tocan y su orden no se puede cambiar. La gráfica de barras muestra categorías separadas, que se pueden ordenar como convenga.

</details>

**4.** Una empresa publica que su salario promedio es de 30 000 pesos, pero casi todos ganan 12 000. ¿Puede ser cierto?

<details>
<summary>Ver respuesta</summary>

Sí. Unos pocos salarios muy altos suben la media. La mediana describiría mejor lo que gana una persona típica.

</details>

**5.** ¿Puede ser negativa la desviación estándar? ¿Y cero?

<details>
<summary>Ver respuesta</summary>

Negativa no, porque es la raíz de una suma de cuadrados. Cero sí, cuando todos los datos son iguales.

</details>

## 14. Ejercicios resueltos

**1.** Con 64 datos entre 15 y 99, ¿cuántas clases recomienda Sturges y de qué ancho?

<details>
<summary>Ver solución</summary>

```math
k = 1 + 3.322 \log_{10}(64) = 7.0 \qquad\qquad t = \frac{99 - 15}{7} = 12
```

Siete clases de ancho 12: [15, 27), [27, 39), …, [87, 99].

</details>

**2.** Calcula la media, la mediana, la moda y la desviación muestral de 6, 9, 4, 9, 7.

<details>
<summary>Ver solución</summary>

Ordenados: 4, 6, 7, 9, 9.

- Media: $35 / 5 = 7$
- Mediana: 7
- Moda: 9
- Cuadrados: $9 + 1 + 0 + 4 + 4 = 18$, así que $s^2 = 18 / 4 = 4.5$ y $s = 2.12$

</details>

**3.** De esta tabla, obtén la media y la mediana.

| Clase | $f_i$ |
|---|---:|
| [0, 10) | 5 |
| [10, 20) | 8 |
| [20, 30) | 12 |
| [30, 40] | 5 |

<details>
<summary>Ver solución</summary>

Las marcas son 5, 15, 25 y 35, y $n = 30$.

```math
\bar{x} = \frac{25 + 120 + 300 + 175}{30} = \frac{620}{30} = 20.67
```

Las acumuladas son 5, 13, 25 y 30. La mitad, 15, cae en [20, 30):

```math
Me = 20 + \frac{15 - 13}{12} \cdot 10 = 21.67
```

</details>

**4.** El grupo A tiene media 80 y desviación 8. El grupo B tiene media 50 y desviación 7. ¿Cuál es más uniforme?

<details>
<summary>Ver solución</summary>

- A: $8 / 80 = 0.10$, un CV de 10 %.
- B: $7 / 50 = 0.14$, un CV de 14 %.

El grupo A es más uniforme, aunque su desviación sea mayor.

</details>

## 15. Para profundizar

- [Módulo `statistics`](https://docs.python.org/es/3/library/statistics.html), documentación de Python
- [Módulo `random`](https://docs.python.org/es/3/library/random.html), documentación de Python
- [Histogramas](https://www.itl.nist.gov/div898/handbook/eda/section3/histogra.htm), manual de estadística del NIST
- [Introducción a la estadística](https://openstax.org/details/books/introducci%C3%B3n-estad%C3%ADstica), libro gratuito de OpenStax
- [Unidad 2: probabilidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
