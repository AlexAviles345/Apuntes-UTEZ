# Unidad 2 — Geometría analítica

La geometría analítica pone las figuras en un plano con coordenadas, y así se pueden estudiar con ecuaciones. Es lo que hace un programa cuando dibuja una línea, detecta un clic o calcula si dos objetos chocan.

## Tabla de Contenidos

1. [El plano cartesiano](#1-el-plano-cartesiano)
2. [Distancia entre dos puntos](#2-distancia-entre-dos-puntos)
3. [Punto medio y división de un segmento](#3-punto-medio-y-división-de-un-segmento)
4. [Pendiente de una recta](#4-pendiente-de-una-recta)
5. [Ecuación de la recta](#5-ecuación-de-la-recta)
6. [Rectas paralelas, perpendiculares y ángulo entre ellas](#6-rectas-paralelas-perpendiculares-y-ángulo-entre-ellas)
7. [Intersección de dos rectas](#7-intersección-de-dos-rectas)
8. [Distancia de un punto a una recta](#8-distancia-de-un-punto-a-una-recta)
9. [Las secciones cónicas](#9-las-secciones-cónicas)
10. [Circunferencia](#10-circunferencia)
11. [Elipse](#11-elipse)
12. [Parábola](#12-parábola)
13. [Hipérbola](#13-hipérbola)
14. [Identificar una cónica](#14-identificar-una-cónica)
15. [Coordenadas en un programa](#15-coordenadas-en-un-programa)
16. [Preguntas de repaso](#16-preguntas-de-repaso)
17. [Ejercicios resueltos](#17-ejercicios-resueltos)
18. [Para profundizar](#18-para-profundizar)

---

## 1. El plano cartesiano

Son dos rectas perpendiculares que se cruzan en el **origen**, (0, 0). Cada punto se escribe como $(x, y)$:

- **Abscisa**, $x$: cuánto se mueve a la derecha o a la izquierda.
- **Ordenada**, $y$: cuánto sube o baja.

| Cuadrante | $x$ | $y$ | Ejemplo |
|---|:---:|:---:|---|
| Primero | + | + | (3, 4) |
| Segundo | − | + | (−2, 5) |
| Tercero | − | − | (−1, −6) |
| Cuarto | + | − | (4, −3) |

Un punto con una coordenada igual a cero está sobre un eje, no en un cuadrante.

## 2. Distancia entre dos puntos

Las siguientes secciones usan $A(1, 2)$ y $B(7, 10)$:

![Segmento de A(1, 2) a B(7, 10) con su punto medio M(4, 6), el punto R(2.5, 4) y los catetos de 6 y 8](imagenes/01-segmento.webp)

La diferencia en $x$ y la diferencia en $y$ son los catetos de un triángulo rectángulo. La distancia es la hipotenusa:

```math
d = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}
```

```math
d = \sqrt{(7 - 1)^2 + (10 - 2)^2} = \sqrt{36 + 64} = 10
```

El orden de los puntos no importa, porque las diferencias se elevan al cuadrado.

## 3. Punto medio y división de un segmento

**Punto medio.** Es el promedio de cada coordenada:

```math
M = \left( \frac{x_1 + x_2}{2}, \frac{y_1 + y_2}{2} \right) = \left( \frac{1 + 7}{2}, \frac{2 + 10}{2} \right) = (4, 6)
```

**División en una razón dada.** Un punto $R$ divide el segmento $AB$ en la razón $r = AR / RB$:

```math
R = \left( \frac{x_1 + r x_2}{1 + r}, \frac{y_1 + r y_2}{1 + r} \right)
```

**Ejemplo.** Encontrar el punto a un cuarto del camino de $A$ a $B$. De un lado queda 1 parte y del otro 3, así que $r = 1/3$:

```math
R = \left( \frac{1 + \frac{7}{3}}{\frac{4}{3}}, \frac{2 + \frac{10}{3}}{\frac{4}{3}} \right) = (2.5, 4)
```

> **La razón no es la fracción del total.** «A un cuarto del camino» es $r = 1/3$, no $1/4$, porque compara las dos partes entre sí. El punto medio es $r = 1$.

## 4. Pendiente de una recta

Mide la inclinación: cuánto sube la recta por cada unidad que avanza.

```math
m = \frac{y_2 - y_1}{x_2 - x_1} = \tan \theta
```

Para $A$ y $B$: $m = 8 / 6 = 1.333$, y el ángulo con el eje x es $\tan^{-1}(1.333) = 53.13$ grados.

| Pendiente | Recta |
|---|---|
| Positiva | Sube de izquierda a derecha |
| Negativa | Baja de izquierda a derecha |
| Cero | Horizontal: $y = k$ |
| No existe | Vertical: $x = k$. Habría que dividir entre cero |

## 5. Ecuación de la recta

| Forma | Ecuación | Para qué sirve |
|---|:---:|---|
| **Punto y pendiente** | $y - y_1 = m(x - x_1)$ | Construirla con un punto y la inclinación |
| **Pendiente y ordenada al origen**, o explícita | $y = mx + b$ | Graficar y programar. $b$ es el corte con el eje y |
| **General** | $Ax + By + C = 0$ | Incluye también a las verticales |
| **Simétrica**, o canónica | $\dfrac{x}{a} + \dfrac{y}{b} = 1$ | Ver los cortes: $(a, 0)$ y $(0, b)$ |

**Cómo obtenerla con dos puntos:**

1. Calcula la pendiente: $m = 4/3$.
2. Usa la forma punto y pendiente con cualquiera de los dos: $y - 2 = \frac{4}{3}(x - 1)$.
3. Despeja o acomoda según la forma que pidan.

| Forma | La recta de $A$ y $B$ |
|---|:---:|
| Explícita | $y = \frac{4}{3}x + \frac{2}{3}$ |
| General | $4x - 3y + 2 = 0$ |
| Simétrica | $\dfrac{x}{-1/2} + \dfrac{y}{2/3} = 1$ |

**Comprueba con el otro punto.** En la general, $4(7) - 3(10) + 2 = 0$. Cumple.

La forma simétrica no existe si la recta pasa por el origen o es paralela a un eje.

## 6. Rectas paralelas, perpendiculares y ángulo entre ellas

| Relación | Condición | Ejemplo |
|---|:---:|---|
| **Paralelas** | $m_1 = m_2$ | $y = 2x + 1$ y $y = 2x - 5$ |
| **Perpendiculares** | $m_1 \cdot m_2 = -1$ | $y = 2x + 1$ y $y = -\frac{1}{2}x + 3$ |

La pendiente perpendicular se obtiene al invertir la fracción y cambiar el signo. Una horizontal y una vertical también son perpendiculares, aunque la segunda no tenga pendiente.

**Ángulo entre dos rectas:**

```math
\theta = \tan^{-1} \left| \frac{m_1 - m_2}{1 + m_1 m_2} \right|
```

Las barras de valor absoluto dan el ángulo **agudo**, sin importar cuál recta va primero. El otro es su suplemento.

**Ejemplo.** Entre $y = 2x + 1$ y $y = -x + 4$:

```math
\theta = \tan^{-1} \left| \frac{2 - (-1)}{1 + (2)(-1)} \right| = \tan^{-1}(3) = 71.57^\circ
```

Si el denominador es cero, las rectas son perpendiculares.

## 7. Intersección de dos rectas

El punto que comparten cumple las dos ecuaciones, así que se resuelve el sistema. Hay tres casos:

| Caso | Pendientes | Soluciones |
|---|---|---|
| Se cruzan | Distintas | Un punto |
| Son paralelas | Iguales, con distinta ordenada | Ninguna |
| Son la misma recta | Iguales, con la misma ordenada | Infinitas |

**Ejemplo.** $2x + y = 7$ y $x - y = 2$. Al sumarlas se elimina $y$:

```math
3x = 9 \quad \Rightarrow \quad x = 3, \quad y = 3 - 2 = 1
```

Se cruzan en (3, 1).

## 8. Distancia de un punto a una recta

Es la más corta, la que llega en perpendicular. La recta debe estar en forma general:

```math
d = \frac{\lvert A x_1 + B y_1 + C \rvert}{\sqrt{A^2 + B^2}}
```

**Ejemplo.** De $P(5, 1)$ a la recta $3x + 4y - 4 = 0$:

```math
d = \frac{\lvert 3(5) + 4(1) - 4 \rvert}{\sqrt{3^2 + 4^2}} = \frac{15}{5} = 3
```

Si da cero, el punto está sobre la recta. Un programa de dibujo usa esta idea para saber si hiciste clic en una línea: revisa si la distancia es menor que unos pocos pixeles.

## 9. Las secciones cónicas

Son las curvas que salen al cortar un cono doble con un plano. Cambia la inclinación del corte:

| Corte | Curva | Forma |
|---|---|---|
| Perpendicular al eje del cono | **Circunferencia** | Cerrada y redonda |
| Un poco inclinado, cruza todo el cono | **Elipse** | Cerrada y alargada |
| Paralelo al borde del cono | **Parábola** | Abierta, con una rama |
| Más inclinado, toca los dos conos | **Hipérbola** | Abierta, con dos ramas |

En las cuatro, $(h, k)$ es el centro o el vértice. Si está en el origen, $h$ y $k$ valen cero.

> **El signo se lee al revés.** En $(x - 2)^2 + (y + 1)^2 = 9$, el centro es (2, −1), porque $y + 1 = y - (-1)$.

El trabajo [Secciones cónicas](Trabajos/1.%20secciones-conicas/README.md) tiene la gráfica de cada una con sus elementos.

## 10. Circunferencia

Es el conjunto de puntos a la misma distancia $r$ del centro. Su ecuación es la fórmula de distancia elevada al cuadrado:

```math
(x - h)^2 + (y - k)^2 = r^2
```

**De la general al centro y el radio.** Se completan cuadrados. Con $x^2 + y^2 - 4x + 2y - 4 = 0$:

1. Agrupa y pasa el número: $(x^2 - 4x) + (y^2 + 2y) = 4$
2. Suma a cada grupo la mitad del coeficiente al cuadrado, 4 y 1, también del otro lado: $(x^2 - 4x + 4) + (y^2 + 2y + 1) = 9$
3. Factoriza: $(x - 2)^2 + (y + 1)^2 = 9$

El centro es (2, −1) y el radio $\sqrt{9} = 3$.

> **A la derecha está $r^2$, no $r$.** Si dice 9, el radio es 3.

## 11. Elipse

Es el conjunto de puntos cuya **suma** de distancias a dos puntos fijos, los **focos**, es constante. Esa suma es $2a$.

| | Horizontal | Vertical |
|---|:---:|:---:|
| Ecuación | $\dfrac{(x - h)^2}{a^2} + \dfrac{(y - k)^2}{b^2} = 1$ | $\dfrac{(x - h)^2}{b^2} + \dfrac{(y - k)^2}{a^2} = 1$ |
| Vértices | $(h \pm a, k)$ | $(h, k \pm a)$ |
| Focos | $(h \pm c, k)$ | $(h, k \pm c)$ |

- $a$: semieje mayor. Siempre es el más grande, y su denominador indica la dirección.
- $b$: semieje menor.
- $c$: del centro a un foco. $c^2 = a^2 - b^2$.
- **Lado recto**, el ancho que pasa por un foco: $2b^2 / a$.
- **Excentricidad:** $e = c / a$, entre 0 y 1. Entre más cerca de 0, más redonda.

**Ejemplo.** $\dfrac{x^2}{25} + \dfrac{y^2}{9} = 1$ es horizontal, con $a = 5$ y $b = 3$:

```math
c = \sqrt{25 - 9} = 4 \qquad\qquad LR = \frac{2(9)}{5} = 3.6 \qquad\qquad e = \frac{4}{5} = 0.8
```

Vértices (±5, 0) y focos (±4, 0).

## 12. Parábola

Es el conjunto de puntos a la misma distancia de un punto fijo, el **foco**, y de una recta fija, la **directriz**. El **vértice** queda justo a la mitad.

$p$ es la distancia del vértice al foco, y también del vértice a la directriz.

| Abre hacia | Ecuación | Foco | Directriz |
|---|:---:|:---:|:---:|
| Arriba | $(x - h)^2 = 4p(y - k)$ | $(h, k + p)$ | $y = k - p$ |
| Abajo | $(x - h)^2 = -4p(y - k)$ | $(h, k - p)$ | $y = k + p$ |
| La derecha | $(y - k)^2 = 4p(x - h)$ | $(h + p, k)$ | $x = h - p$ |
| La izquierda | $(y - k)^2 = -4p(x - h)$ | $(h - p, k)$ | $x = h + p$ |

El lado recto mide $4p$. La variable que **no** está al cuadrado indica hacia dónde abre.

**Ejemplo.** $(x - 1)^2 = 8(y - 2)$: como $4p = 8$, entonces $p = 2$. Abre hacia arriba, con vértice (1, 2), foco (1, 4), directriz $y = 0$ y lado recto 8.

> **Dos significados de $p$.** Algunos libros llaman parámetro a la distancia completa del foco a la directriz, que es el doble. Con esa definición la ecuación es $(x - h)^2 = 2p(y - k)$. Revisa cuál usan antes de sustituir.

Una función cuadrática $y = ax^2 + bx + c$ también es una parábola vertical, con $a = 1 / (4p)$. Por ejemplo, el foco de $y = x^2$ está en (0, 1/4).

## 13. Hipérbola

Es el conjunto de puntos cuya **diferencia** de distancias a los dos focos, en valor absoluto, es constante. Esa diferencia es $2a$.

| | Horizontal | Vertical |
|---|:---:|:---:|
| Ecuación | $\dfrac{(x - h)^2}{a^2} - \dfrac{(y - k)^2}{b^2} = 1$ | $\dfrac{(y - k)^2}{a^2} - \dfrac{(x - h)^2}{b^2} = 1$ |
| Vértices | $(h \pm a, k)$ | $(h, k \pm a)$ |
| Focos | $(h \pm c, k)$ | $(h, k \pm c)$ |
| Asíntotas | $y - k = \pm \dfrac{b}{a}(x - h)$ | $y - k = \pm \dfrac{a}{b}(x - h)$ |

- $a$ está siempre en el término **positivo**, aunque sea menor que $b$.
- $c^2 = a^2 + b^2$. Aquí se **suma**.
- **Eje transversal:** une los dos vértices y mide $2a$.
- **Eje conjugado:** es perpendicular, pasa por el centro y mide $2b$.
- **Asíntotas:** rectas a las que las ramas se acercan cada vez más al alejarse.
- **Lado recto:** $2b^2 / a$. **Excentricidad:** $c / a$, mayor que 1.

**Ejemplo.** $\dfrac{x^2}{9} - \dfrac{y^2}{16} = 1$ tiene $a = 3$, $b = 4$ y $c = \sqrt{9 + 16} = 5$. Vértices (±3, 0), focos (±5, 0) y asíntotas $y = \pm \frac{4}{3}x$.

**Para dibujarla:** traza un rectángulo de $2a$ por $2b$ alrededor del centro, prolonga sus diagonales, que son las asíntotas, y dibuja las ramas desde los vértices.

## 14. Identificar una cónica

Con la ecuación general $Ax^2 + Cy^2 + Dx + Ey + F = 0$ basta con ver $A$ y $C$:

| Coeficientes | Curva | Ejemplo |
|---|---|---|
| $A = C$ | Circunferencia | $x^2 + y^2 - 9 = 0$ |
| Mismo signo, distinto valor | Elipse | $4x^2 + 9y^2 - 36 = 0$ |
| Uno de los dos es cero | Parábola | $x^2 - 8y = 0$ |
| Signos contrarios | Hipérbola | $16x^2 - 9y^2 - 144 = 0$ |

Hay casos especiales donde no queda ninguna curva. $x^2 + y^2 + 4 = 0$ no tiene puntos, porque una suma de cuadrados no puede ser negativa.

| | Condición | Relación entre $a$, $b$ y $c$ | Excentricidad |
|---|---|:---:|:---:|
| Circunferencia | Distancia constante al centro | $a = b = r$ | 0 |
| Elipse | Suma constante | $c^2 = a^2 - b^2$ | Menor que 1 |
| Parábola | Distancias iguales | — | 1 |
| Hipérbola | Diferencia constante | $c^2 = a^2 + b^2$ | Mayor que 1 |

## 15. Coordenadas en un programa

```python
import math

A, B = (1, 2), (7, 10)
print("Distancia:", math.dist(A, B))
print("Punto medio:", ((A[0] + B[0]) / 2, (A[1] + B[1]) / 2))


def punto_en(a, b, t):
    """Punto a una fracción t del camino, de 0 a 1."""
    return (a[0] + t * (b[0] - a[0]), a[1] + t * (b[1] - a[1]))


print("A un cuarto:", punto_en(A, B, 0.25))


def chocan(c1, r1, c2, r2):
    """Dos círculos se tocan si sus centros están a r1 + r2 o menos."""
    return math.dist(c1, c2) <= r1 + r2


print("¿Chocan?", chocan((0, 0), 5, (6, 8), 4))
```

```text
Distancia: 10.0
Punto medio: (4.0, 6.0)
A un cuarto: (2.5, 4.0)
¿Chocan? False
```

`punto_en` se conoce como **interpolación lineal** y es la base de las animaciones: $t$ avanza de 0 a 1 y el objeto se mueve de un punto al otro. Usa la fracción del total, no la razón $r$ de la [sección 3](#3-punto-medio-y-división-de-un-segmento). Se relacionan con $t = r / (1 + r)$.

## 16. Preguntas de repaso

**1.** ¿Por qué una recta vertical no se puede escribir como $y = mx + b$?

<details>
<summary>Ver respuesta</summary>

Porque no tiene pendiente: todos sus puntos tienen la misma $x$, y $x_2 - x_1$ vale cero. Se escribe $x = k$, o en forma general.

</details>

**2.** ¿Qué curva es $5x^2 + 5y^2 = 80$?

<details>
<summary>Ver respuesta</summary>

Una circunferencia. Al dividir entre 5 queda $x^2 + y^2 = 16$, con centro en el origen y radio 4.

</details>

**3.** En una elipse, ¿qué pasa si los dos focos se juntan en el centro?

<details>
<summary>Ver respuesta</summary>

$c = 0$, así que $a = b$ y se convierte en una circunferencia.

</details>

**4.** ¿Por qué las antenas parabólicas ponen el receptor en el foco?

<details>
<summary>Ver respuesta</summary>

Porque las señales que llegan paralelas al eje rebotan en la parábola y se juntan ahí.

</details>

**5.** ¿Cómo distinguir una elipse de una hipérbola con solo ver la ecuación?

<details>
<summary>Ver respuesta</summary>

Por el signo entre los cuadrados: la elipse los suma y la hipérbola los resta.

</details>

## 17. Ejercicios resueltos

**1.** Encuentra la ecuación general de la recta que pasa por (2, −1) y es perpendicular a $y = 3x + 4$.

<details>
<summary>Ver solución</summary>

La pendiente perpendicular a 3 es $-1/3$:

```math
y + 1 = -\frac{1}{3}(x - 2) \quad \Rightarrow \quad 3y + 3 = -x + 2 \quad \Rightarrow \quad x + 3y + 1 = 0
```

</details>

**2.** El punto medio de un segmento es (3, 1) y un extremo es (−1, 4). ¿Cuál es el otro?

<details>
<summary>Ver solución</summary>

Se despeja del promedio: $x = 2(3) - (-1) = 7$ y $y = 2(1) - 4 = -2$. Es (7, −2).

</details>

**3.** Encuentra la circunferencia cuyo diámetro va de (−3, 2) a (5, 8).

<details>
<summary>Ver solución</summary>

- Centro: el punto medio, (1, 5).
- Radio: la mitad de la distancia, $\sqrt{64 + 36} / 2 = 5$.

```math
(x - 1)^2 + (y - 5)^2 = 25
```

</details>

**4.** Encuentra el centro, los vértices y los focos de $4x^2 + 9y^2 - 16x + 18y - 11 = 0$.

<details>
<summary>Ver solución</summary>

Se completan cuadrados:

```math
4(x^2 - 4x + 4) + 9(y^2 + 2y + 1) = 11 + 16 + 9 = 36
```

```math
\frac{(x - 2)^2}{9} + \frac{(y + 1)^2}{4} = 1
```

Es una elipse horizontal con centro (2, −1), $a = 3$, $b = 2$ y $c = \sqrt{5} = 2.24$. Vértices (5, −1) y (−1, −1). Focos (4.24, −1) y (−0.24, −1).

</details>

**5.** Encuentra la parábola con foco (3, 2) y vértice (1, 2).

<details>
<summary>Ver solución</summary>

El foco está 2 unidades a la derecha del vértice, así que $p = 2$ y abre a la derecha:

```math
(y - 2)^2 = 8(x - 1)
```

Su directriz es $x = -1$.

</details>

## 18. Para profundizar

- [`math.dist`](https://docs.python.org/es/3/library/math.html#math.dist), documentación de Python
- [Dibujar formas con canvas](https://developer.mozilla.org/es/docs/Web/API/Canvas_API/Tutorial/Drawing_shapes), MDN
- [Precálculo](https://openstax.org/details/books/prec%C3%A1lculo-2ed), libro gratuito de OpenStax
- [Unidad 1: geometría y trigonometría](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [Unidad 3: vectores y funciones](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
