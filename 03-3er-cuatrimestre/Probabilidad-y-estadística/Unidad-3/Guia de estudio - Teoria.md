# Unidad 3 — Estimación, correlación y regresión

Con una muestra se puede decir algo de toda la población, siempre que se diga también cuánto se puede fallar. La segunda parte de la unidad busca relaciones entre dos variables y las usa para predecir.

## Tabla de Contenidos

1. [Qué es la inferencia estadística](#1-qué-es-la-inferencia-estadística)
2. [Estimación puntual](#2-estimación-puntual)
3. [Error estándar](#3-error-estándar)
4. [Estimación por intervalo](#4-estimación-por-intervalo)
5. [Qué significa la confianza](#5-qué-significa-la-confianza)
6. [Qué cambia el margen de error](#6-qué-cambia-el-margen-de-error)
7. [Otros intervalos](#7-otros-intervalos)
8. [Diagrama de dispersión](#8-diagrama-de-dispersión)
9. [Coeficiente de correlación](#9-coeficiente-de-correlación)
10. [Regresión lineal](#10-regresión-lineal)
11. [Predecir con la recta](#11-predecir-con-la-recta)
12. [Los cálculos en Python](#12-los-cálculos-en-python)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Qué es la inferencia estadística

Es usar una muestra para sacar conclusiones de la población. Hay dos formas de dar el resultado:

| | Estimación puntual | Estimación por intervalo |
|---|---|---|
| Qué da | Un solo número | Un rango con un nivel de confianza |
| Ejemplo | «El promedio es 140 min» | «Está entre 134 y 146 min, con 95 % de confianza» |
| Ventaja | Es simple | Dice qué tan precisa es |

Todo depende de que la muestra sea aleatoria. Ninguna fórmula corrige una muestra mal elegida.

**Muestra aleatoria simple:**

- **Población finita** de tamaño $N$: cada grupo posible de $n$ elementos tiene la misma probabilidad de salir.
- **Población infinita**, o tan grande que se trata igual: todos los elementos vienen de la misma población y se eligen de forma independiente. Es el caso de un proceso que no termina, como las visitas a un sitio.

## 2. Estimación puntual

Se calcula en la muestra lo mismo que se quiere saber de la población:

| Se quiere saber | Se calcula | Fórmula |
|---|---|:---:|
| Media $\mu$ | Media muestral $\bar{x}$ | $\sum x / n$ |
| Desviación $\sigma$ | Desviación muestral $s$ | $\sqrt{\sum (x - \bar{x})^2 / (n - 1)}$ |
| Proporción $p$ | Proporción muestral $\bar{p}$ | $x / n$ |

La fórmula es el **estimador** y el número que resulta es la **estimación**.

**Ejemplo 1.** Ocho compilaciones de un proyecto tardaron 12, 15, 11, 14, 18, 13, 16 y 13 segundos.

```math
\bar{x} = \frac{112}{8} = 14 \qquad\qquad s = \sqrt{\frac{4 + 1 + 9 + 0 + 16 + 1 + 4 + 1}{7}} = \sqrt{5.14} = 2.27
```

**Ejemplo 2.** De 120 personas encuestadas, 45 usan modo oscuro: $\bar{p} = 45 / 120 = 0.375$.

La estimación casi nunca es igual al parámetro, porque la muestra es solo una parte. Esa diferencia se llama **error de muestreo**.

## 3. Error estándar

Si se tomaran muchas muestras, cada una tendría su propia media. Esas medias también se reparten alrededor de $\mu$, pero mucho más juntas que los datos. Su desviación es el **error estándar**:

```math
\sigma_{\bar{x}} = \frac{\sigma}{\sqrt{n}}
```

Con $\sigma = 15$ y $n = 25$, el error estándar es $15 / 5 = 3$.

**La media muestral se puede tratar como normal** en dos casos:

- La población es normal, con cualquier $n$.
- La muestra es grande. Suele bastar con 30 datos, gracias al **teorema del límite central**. Si la población es muy asimétrica, hacen falta más.

## 4. Estimación por intervalo

Al estimador se le suma y se le resta un **margen de error**:

```math
\text{estimación puntual} \pm \text{margen de error}
```

Para la media, cuando se conoce $\sigma$:

```math
\bar{x} \pm z_{\alpha/2} \frac{\sigma}{\sqrt{n}}
```

$\alpha$ es la probabilidad de que el método falle. Se reparte en las dos colas de la curva, por eso aparece $\alpha/2$.

| Nivel de confianza | $\alpha$ | $\alpha/2$ | $z_{\alpha/2}$ |
|---:|---:|---:|---:|
| 90 % | 0.10 | 0.05 | 1.645 |
| 95 % | 0.05 | 0.025 | 1.960 |
| 99 % | 0.01 | 0.005 | 2.576 |

**Ejemplo.** La duración de una batería sigue una distribución normal con $\sigma = 15$ minutos. En 25 pruebas la media fue de 140 minutos. Con 95 % de confianza:

```math
140 \pm 1.96 \cdot \frac{15}{\sqrt{25}} = 140 \pm 1.96(3) = 140 \pm 5.88
```

El intervalo va de **134.12 a 145.88 minutos**.

**Pasos:**

1. Identifica $\bar{x}$, $\sigma$, $n$ y el nivel de confianza.
2. Comprueba que la población sea normal o que la muestra sea grande.
3. Busca $z_{\alpha/2}$.
4. Calcula el error estándar y el margen.
5. Resta, suma y escribe el resultado con su unidad.

## 5. Qué significa la confianza

El 95 % describe al **método**, no a un intervalo en particular. Si se repite el estudio muchas veces, cerca de 95 de cada 100 intervalos contienen a $\mu$.

![Cuarenta intervalos simulados alrededor de la media 140: 38 la contienen y 2 no](imagenes/01-intervalos-de-confianza.webp)

En esta simulación fallaron 2 de 40. En un estudio real solo hay un intervalo y no se sabe de qué color es.

| Interpretación | ¿Es correcta? |
|---|---|
| «Tenemos 95 % de confianza en que $\mu$ está entre 134.12 y 145.88» | Sí |
| «95 % de las baterías dura entre 134.12 y 145.88» | No. El intervalo habla de la media, no de cada batería |
| «Hay 95 % de probabilidad de que otra media muestral caiga ahí» | No. El intervalo busca a $\mu$, no a otras muestras |

## 6. Qué cambia el margen de error

Con el mismo ejemplo:

| Cambio | Margen | Intervalo |
|---|---:|---|
| 90 % de confianza | 4.94 | 135.07 a 144.94 |
| 95 % de confianza | 5.88 | 134.12 a 145.88 |
| 99 % de confianza | 7.73 | 132.27 a 147.73 |
| 95 % con $n = 100$ | 2.94 | 137.06 a 142.94 |

- **Más confianza, intervalo más ancho.** Para fallar menos hay que abarcar más.
- **Más datos, intervalo más angosto.** Pero va con la raíz: para reducir el margen a la mitad se necesitan **cuatro** veces más datos.

**Tamaño de muestra.** Despejando $n$ se sabe cuántos datos tomar para un margen $E$:

```math
n = \left( \frac{z_{\alpha/2} \cdot \sigma}{E} \right)^2 = \left( \frac{1.96(15)}{3} \right)^2 = 96.04
```

Siempre se redondea **hacia arriba**: 97 pruebas.

## 7. Otros intervalos

**Si no se conoce σ**, que es lo más común, se usa $s$ y la distribución **t de Student** con $n - 1$ grados de libertad. Es parecida a la normal, con las colas más gruesas:

```math
\bar{x} \pm t_{\alpha/2} \frac{s}{\sqrt{n}}
```

Con las ocho compilaciones, $t_{0.025} = 2.365$ para 7 grados de libertad:

```math
14 \pm 2.365 \cdot \frac{2.268}{\sqrt{8}} = 14 \pm 1.90 \quad \Rightarrow \quad 12.10 \text{ a } 15.90
```

Con tan pocos datos, el resultado solo vale si los tiempos siguen una distribución parecida a la normal.

**Para una proporción:**

```math
\bar{p} \pm z_{\alpha/2} \sqrt{\frac{\bar{p}(1 - \bar{p})}{n}}
```

Con el modo oscuro: $0.375 \pm 1.96(0.0442) = 0.375 \pm 0.087$, es decir, de 28.8 % a 46.2 %. Se necesita una muestra con al menos 5 casos de cada respuesta. Aquí hay 45 y 75.

## 8. Diagrama de dispersión

Muestra dos variables medidas en los mismos elementos. Cada punto es un elemento.

- **Eje x:** la variable **independiente**, la que se usa para predecir.
- **Eje y:** la variable **dependiente**, la que se quiere predecir.

![Cuatro diagramas: positiva fuerte con r = 0.92, negativa moderada con r = −0.78, sin relación con r = 0.17 y curva con r = 0](imagenes/02-tipos-de-correlacion.webp)

| Relación | Qué se ve | Ejemplo |
|---|---|---|
| **Positiva** | Cuando una sube, la otra también | Usuarios conectados y uso de memoria |
| **Negativa** | Cuando una sube, la otra baja | Memoria caché y consultas a la base de datos |
| **Sin relación** | Los puntos no siguen un patrón | Largo del nombre y calificación |

Se dibuja **antes** de calcular nada. Muestra curvas, grupos y valores extremos que un número esconde.

## 9. Coeficiente de correlación

$r$ mide qué tan cerca están los puntos de formar una **recta**. Va de −1 a 1.

```math
r = \frac{\sum (x - \bar{x})(y - \bar{y})}{(n - 1) \, s_x \, s_y}
```

| Valor de $r$ | Lectura |
|---|---|
| 1 o −1 | Los puntos forman una recta exacta |
| Cerca de 1 o −1 | Relación lineal fuerte |
| Cerca de ±0.5 | Moderada |
| Cerca de 0 | Débil o sin relación lineal |

El signo da la dirección y el valor absoluto la fuerza: −0.9 es más fuerte que 0.6.

**Ejemplo.** Tiempo de respuesta de un servidor con distinta cantidad de usuarios. Las medias son $\bar{x} = 45$ y $\bar{y} = 149$.

| Usuarios, $x$ | Tiempo (ms), $y$ | $x - \bar{x}$ | $y - \bar{y}$ | Producto |
|---:|---:|---:|---:|---:|
| 10 | 110 | −35 | −39 | 1365 |
| 20 | 118 | −25 | −31 | 775 |
| 30 | 135 | −15 | −14 | 210 |
| 40 | 139 | −5 | −10 | 50 |
| 50 | 158 | 5 | 9 | 45 |
| 60 | 160 | 15 | 11 | 165 |
| 70 | 181 | 25 | 32 | 800 |
| 80 | 191 | 35 | 42 | 1470 |
| | | | **Suma** | **4880** |

Las desviaciones son $s_x = 24.49$ y $s_y = 28.71$:

```math
r = \frac{4880}{7(24.49)(28.71)} = 0.991
```

La relación es positiva y muy fuerte.

> **Correlación no es causa.** La venta de helados y la de ventiladores suben juntas porque hace calor, no porque una cause a la otra. Puede haber una tercera variable, la causa puede ir al revés o puede ser coincidencia.

> **$r = 0$ no significa que no haya relación.** El último diagrama tiene una relación perfecta, pero curva. $r$ solo mide rectas.

## 10. Regresión lineal

La correlación dice qué tan fuerte es la relación. La **regresión** da la ecuación:

```math
\hat{y} = b + m x
```

- $\hat{y}$: valor estimado de $y$.
- $m$: **pendiente**, cuánto cambia $y$ cuando $x$ aumenta 1.
- $b$: **ordenada al origen**, el valor de $\hat{y}$ cuando $x = 0$.

**Mínimos cuadrados.** La diferencia entre el valor real y el estimado es el **residuo**. De todas las rectas posibles se elige la que hace más pequeña la suma de los residuos al cuadrado.

![Ocho puntos y la recta y = 96.71 + 1.162x, con los residuos como líneas verticales](imagenes/03-recta-de-regresion.webp)

Hay tres formas de obtener la pendiente. Las tres dan lo mismo:

```math
m = \frac{\sum (x - \bar{x})(y - \bar{y})}{\sum (x - \bar{x})^2} = \frac{\sum xy - \frac{\sum x \sum y}{n}}{\sum x^2 - \frac{(\sum x)^2}{n}} = r \, \frac{s_y}{s_x}
```

La segunda evita calcular las diferencias. Con $\sum x = 360$, $\sum y = 1192$, $\sum xy = 58520$ y $\sum x^2 = 20400$:

```math
m = \frac{58520 - \frac{360(1192)}{8}}{20400 - \frac{360^2}{8}} = \frac{58520 - 53640}{20400 - 16200} = \frac{4880}{4200} = 1.162
```

Después se obtiene la ordenada:

```math
b = \bar{y} - m \bar{x} = 149 - 1.1619(45) = 96.71
```

**Ecuación:** $\hat{y} = 96.71 + 1.162x$. Cada usuario más agrega 1.16 ms en promedio.

> **No redondees antes de tiempo.** Usa la pendiente con cuatro decimales o más para calcular $b$, y redondea solo el resultado final.

## 11. Predecir con la recta

¿Cuánto tardaría con 55 usuarios?

```math
\hat{y} = 96.71 + 1.1619(55) = 160.6 \text{ ms}
```

**Coeficiente de determinación.** $r^2$ dice qué parte de la variación de $y$ explica la recta. Aquí $r^2 = 0.983$: la cantidad de usuarios explica 98.3 % de la variación del tiempo.

**Límites de la predicción:**

- **Interpolar** es estimar dentro de los datos, de 10 a 80 usuarios. Es razonable.
- **Extrapolar** es salirse. Con 5 000 usuarios la recta da un número, pero nadie comprobó que siga siendo una recta. Lo más probable es que el servidor se sature antes.
- La recta sirve para estimar $y$ a partir de $x$. Para el sentido contrario se calcula otra regresión.

**En 9no** esto se retoma con más variables, curvas y métricas de error en [Aprendizaje supervisado y regresión](../../../09-9no-semestre/Extracci%C3%B3n-de-Conocimiento-en-Bases-de-Datos/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md). Allí la ordenada se escribe $b_0$ y la pendiente $b_1$.

## 12. Los cálculos en Python

```python
import numpy as np
from scipy import stats

# Intervalo con sigma conocida
media, sigma, n = 140, 15, 25
bajo, alto = stats.norm.interval(0.95, loc=media, scale=sigma / np.sqrt(n))
print(f"z: {bajo:.2f} a {alto:.2f}")

# Intervalo sin conocer sigma
tiempos = np.array([12, 15, 11, 14, 18, 13, 16, 13])
bajo, alto = stats.t.interval(0.95, df=len(tiempos) - 1,
                              loc=tiempos.mean(), scale=stats.sem(tiempos))
print(f"t: {bajo:.2f} a {alto:.2f}")

# Correlación y regresión
usuarios = np.array([10, 20, 30, 40, 50, 60, 70, 80])
ms = np.array([110, 118, 135, 139, 158, 160, 181, 191])
recta = stats.linregress(usuarios, ms)
print(f"y = {recta.intercept:.2f} + {recta.slope:.4f}x")
print(f"r = {recta.rvalue:.3f}, r2 = {recta.rvalue ** 2:.3f}")
print(f"Con 55 usuarios: {recta.intercept + recta.slope * 55:.1f} ms")
```

```text
z: 134.12 a 145.88
t: 12.10 a 15.90
y = 96.71 + 1.1619x
r = 0.991, r2 = 0.983
Con 55 usuarios: 160.6 ms
```

`stats.sem` calcula el error estándar con $n - 1$. No hace falta indicarlo.

## 13. Preguntas de repaso

**1.** ¿Qué diferencia hay entre desviación estándar y error estándar?

<details>
<summary>Ver respuesta</summary>

La desviación estándar mide qué tan separados están los **datos**. El error estándar mide cuánto varían las **medias** de distintas muestras. Es más pequeño y baja al aumentar $n$.

</details>

**2.** Dos estudios de lo mismo dan 50 ± 2 y 50 ± 8, los dos con 95 %. ¿Cuál es más útil y qué pudo hacer la diferencia?

<details>
<summary>Ver respuesta</summary>

El primero, porque es más preciso. Lo más probable es que usara una muestra mayor o que sus datos variaran menos.

</details>

**3.** ¿Por qué no usar siempre 100 % de confianza?

<details>
<summary>Ver respuesta</summary>

El intervalo tendría que abarcar todos los valores posibles. Nunca fallaría, pero no diría nada.

</details>

**4.** En un estudio, $r = -0.85$ entre horas de videojuegos y calificación. ¿Los videojuegos bajan la calificación?

<details>
<summary>Ver respuesta</summary>

No se puede afirmar. Hay una relación lineal fuerte y negativa, pero puede haber otra causa, como el tiempo libre o el interés por la escuela. Para hablar de causa se necesita un experimento controlado.

</details>

**5.** Una recta que predice el peso a partir de la estatura tiene $b = -100$. ¿Está mal?

<details>
<summary>Ver respuesta</summary>

No. $b$ es el valor cuando la estatura es 0, que está muy lejos de los datos y no tiene sentido real. Solo sirve para colocar la recta.

</details>

## 14. Ejercicios resueltos

**1.** Una muestra aleatoria dio 6, 9, 7, 10 y 8. Estima la media y la desviación de la población.

<details>
<summary>Ver solución</summary>

- $\bar{x} = 40 / 5 = 8$
- Cuadrados: $4 + 1 + 1 + 4 + 0 = 10$, así que $s = \sqrt{10 / 4} = 1.58$

</details>

**2.** De 200 usuarios, 130 activaron la verificación en dos pasos. Calcula la proporción y su intervalo de 95 %.

<details>
<summary>Ver solución</summary>

```math
\bar{p} = \frac{130}{200} = 0.65 \qquad\qquad 0.65 \pm 1.96 \sqrt{\frac{0.65(0.35)}{200}} = 0.65 \pm 0.066
```

De 58.4 % a 71.6 %.

</details>

**3.** Con $\bar{x} = 50$, $\sigma = 8$ y $n = 64$, calcula los intervalos de 90 % y 99 %.

<details>
<summary>Ver solución</summary>

El error estándar es $8 / 8 = 1$.

- 90 %: $50 \pm 1.645$, de 48.36 a 51.65
- 99 %: $50 \pm 2.576$, de 47.42 a 52.58

</details>

**4.** Obtén la recta de regresión, $r$ y la predicción para $x = 6$.

| $x$ | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|---:|---:|---:|
| $y$ | 2 | 4 | 5 | 4 | 6 |

<details>
<summary>Ver solución</summary>

$\sum x = 15$, $\sum y = 21$, $\sum xy = 71$, $\sum x^2 = 55$, $\sum y^2 = 97$, con medias 3 y 4.2.

```math
m = \frac{71 - \frac{15(21)}{5}}{55 - \frac{15^2}{5}} = \frac{8}{10} = 0.8 \qquad\qquad b = 4.2 - 0.8(3) = 1.8
```

```math
r = \frac{8}{\sqrt{10 \cdot 8.8}} = 0.853
```

El 8.8 es $\sum y^2 - (\sum y)^2 / n = 97 - 88.2$. Para $x = 6$: $\hat{y} = 1.8 + 0.8(6) = 6.6$. Está fuera de los datos, así que es una extrapolación corta y se debe tomar con cuidado.

</details>

## 15. Para profundizar

- [Estadística con SciPy](https://docs.scipy.org/doc/scipy/reference/stats.html), documentación oficial
- [Regresión lineal con `linregress`](https://docs.scipy.org/doc/scipy/reference/generated/scipy.stats.linregress.html), documentación oficial
- [Intervalos de confianza](https://www.itl.nist.gov/div898/handbook/prc/section1/prc14.htm), manual de estadística del NIST
- [Unidad 2: distribución normal](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#12-distribución-normal)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
