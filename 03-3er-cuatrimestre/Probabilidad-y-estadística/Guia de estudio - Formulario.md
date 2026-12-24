# Formulario de Probabilidad y estadística

Fórmulas de las tres unidades. La explicación y los ejemplos están en la guía de cada una.

- [Unidad 1: estadística descriptiva](#unidad-1-estadística-descriptiva)
- [Unidad 2: probabilidad y distribuciones](#unidad-2-probabilidad-y-distribuciones)
- [Unidad 3: estimación y regresión](#unidad-3-estimación-y-regresión)
- [Funciones de Python](#funciones-de-python)

---

## Unidad 1: estadística descriptiva

[Ver la teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)

### Tabla de frecuencias

| Dato | Fórmula |
|---|:---:|
| Número de clases (regla de Sturges) | $k = 1 + 3.322 \log_{10}(n)$ |
| Ancho de clase | $t = (V_{max} - V_{min}) / k$ |
| Marca de clase | $x_i = (L_{inferior} + L_{superior}) / 2$ |
| Frecuencia relativa | $f_r = f_i / n$ |
| Frecuencia porcentual | $f_p = f_r \times 100$ |

### Tendencia central

| Medida | Datos sin agrupar | Datos agrupados |
|---|:---:|:---:|
| Media | $\dfrac{\sum x}{n}$ | $\dfrac{\sum f_i x_i}{n}$ |
| Mediana | El valor del centro, ya ordenados | $L_i + \dfrac{n/2 - F_{i-1}}{f_i} \cdot t$ |
| Moda | El valor que más se repite | $L_i + \dfrac{f_i - f_{i-1}}{(f_i - f_{i-1}) + (f_i - f_{i+1})} \cdot t$ |
| Mitad de rango | $\dfrac{V_{max} + V_{min}}{2}$ | — |

### Dispersión

| Medida | Población | Muestra |
|---|:---:|:---:|
| Varianza, sin agrupar | $\sigma^2 = \dfrac{\sum (x - \mu)^2}{N}$ | $s^2 = \dfrac{\sum (x - \bar{x})^2}{n - 1}$ |
| Varianza, agrupados | $\sigma^2 = \dfrac{\sum f_i (x_i - \mu)^2}{N}$ | $s^2 = \dfrac{\sum f_i (x_i - \bar{x})^2}{n - 1}$ |
| Desviación estándar | $\sigma = \sqrt{\sigma^2}$ | $s = \sqrt{s^2}$ |
| Coeficiente de variación | $\dfrac{\sigma}{\mu} \times 100$ | $\dfrac{s}{\bar{x}} \times 100$ |

Rango: $V_{max} - V_{min}$. Desviación media: $\sum \lvert x - \bar{x} \rvert / n$.

## Unidad 2: probabilidad y distribuciones

[Ver la teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

### Símbolos

| Símbolo | Significado | Símbolo | Significado |
|:---:|---|:---:|---|
| $\in$ | Pertenece a | $\varnothing$ | Conjunto vacío |
| $\mid$ | Tal que, o «dado que» | $\overline{A}$ | Complemento de $A$ |
| $\cup$ | Unión | $n(A)$ | Número de elementos de $A$ |
| $\cap$ | Intersección | $\mathbb{N}, \mathbb{Z}, \mathbb{R}$ | Naturales, enteros y reales |

### Conteo

| Regla | Fórmula | Cuándo |
|---|:---:|---|
| Varios pasos | $n_1 \cdot n_2 \cdot n_3 \cdots$ | Una elección después de otra |
| Combinaciones | $\dfrac{N!}{n!(N - n)!}$ | No importa el orden |
| Permutaciones | $\dfrac{N!}{(N - n)!}$ | Importa el orden |

$N$ es el total de objetos y $n$ cuántos se eligen.

### Probabilidad

| Regla | Fórmula |
|---|:---:|
| Clásica | $P(A) = \dfrac{\text{favorables}}{\text{posibles}}$ |
| Suceso seguro e imposible | $P(E) = 1 \qquad P(\varnothing) = 0$ |
| Suceso contrario | $P(\overline{A}) = 1 - P(A)$ |
| Unión | $P(A \cup B) = P(A) + P(B) - P(A \cap B)$ |
| Incompatibles | $A \cap B = \varnothing$, así que $P(A \cap B) = 0$ |
| Diferencia | $P(A \cap \overline{B}) = P(A) - P(A \cap B)$ |
| De Morgan | $P(\overline{A} \cap \overline{B}) = 1 - P(A \cup B)$ |
| De Morgan | $P(\overline{A} \cup \overline{B}) = 1 - P(A \cap B)$ |
| Condicionada | $P(A \mid B) = \dfrac{P(A \cap B)}{P(B)}$ |
| Independientes | $P(A \cap B) = P(A) \cdot P(B)$ |

### Distribuciones

| Distribución | Función | Media | Varianza |
|---|:---:|:---:|:---:|
| Discreta general | $P(x)$ | $\sum x P(x)$ | $\sum x^2 P(x) - \mu^2$ |
| **Binomial** | $\dbinom{n}{x} p^x (1 - p)^{n - x}$ | $np$ | $np(1 - p)$ |
| **Poisson** | $\dfrac{\mu^x e^{-\mu}}{x!}$ | $\mu$ | $\mu$ |
| **Uniforme** | $\dfrac{1}{b - a}$, si $a \leq x \leq b$ | $\dfrac{a + b}{2}$ | $\dfrac{(b - a)^2}{12}$ |
| **Normal** | Se usa $z = \dfrac{x - \mu}{\sigma}$ | $\mu$ | $\sigma^2$ |

En la binomial, $p$ es la probabilidad de un éxito y $1 - p$ la de un fracaso.

**Normal:** a una desviación de la media está 68.27 % de los datos, a dos 95.45 % y a tres 99.73 %.

## Unidad 3: estimación y regresión

[Ver la teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)

### Intervalos de confianza

| Se estima | Intervalo |
|---|:---:|
| Media, con $\sigma$ conocida | $\bar{x} \pm z_{\alpha/2} \dfrac{\sigma}{\sqrt{n}}$ |
| Media, sin conocer $\sigma$ | $\bar{x} \pm t_{\alpha/2} \dfrac{s}{\sqrt{n}}$, con $n - 1$ grados de libertad |
| Proporción | $\bar{p} \pm z_{\alpha/2} \sqrt{\dfrac{\bar{p}(1 - \bar{p})}{n}}$ |
| Tamaño de muestra | $n = \left( \dfrac{z_{\alpha/2} \cdot \sigma}{E} \right)^2$, hacia arriba |

| Confianza | 90 % | 95 % | 99 % |
|---|---:|---:|---:|
| $z_{\alpha/2}$ | 1.645 | 1.960 | 2.576 |

### Correlación y regresión

| Dato | Fórmula |
|---|:---:|
| Correlación | $r = \dfrac{\sum (x - \bar{x})(y - \bar{y})}{(n - 1) s_x s_y}$ |
| Recta | $\hat{y} = b + mx$ |
| Pendiente | $m = \dfrac{\sum xy - \sum x \sum y / n}{\sum x^2 - (\sum x)^2 / n} = r \dfrac{s_y}{s_x}$ |
| Ordenada al origen | $b = \bar{y} - m \bar{x}$ |
| Determinación | $r^2$ |

## Funciones de Python

| Para obtener | Función |
|---|---|
| Media, mediana y moda | `statistics.mean`, `median`, `multimode` |
| Desviación de población o de muestra | `statistics.pstdev`, `statistics.stdev` |
| Combinaciones y permutaciones | `math.comb`, `math.perm` |
| Binomial | `scipy.stats.binom.pmf(x, n, p)` |
| Poisson | `scipy.stats.poisson.pmf(x, mu)` |
| Área a la izquierda en la normal | `scipy.stats.norm.cdf(x, media, desviacion)` |
| Valor a partir del área | `scipy.stats.norm.ppf(area, media, desviacion)` |
| Correlación y regresión | `scipy.stats.linregress(x, y)` |

[Volver a la materia](README.md)
