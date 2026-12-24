# Formulario de Funciones matemáticas

Fórmulas de las tres unidades. La explicación y los ejemplos están en la guía de cada una.

- [Unidad 1: geometría y trigonometría](#unidad-1-geometría-y-trigonometría)
- [Unidad 2: geometría analítica](#unidad-2-geometría-analítica)
- [Unidad 3: vectores y funciones](#unidad-3-vectores-y-funciones)
- [Funciones de Python](#funciones-de-python)

---

## Unidad 1: geometría y trigonometría

[Ver la teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)

### Perímetros y áreas

| Figura | Perímetro | Área |
|---|:---:|:---:|
| Triángulo | $a + b + c$ | $\dfrac{b h}{2}$ |
| Cuadrado | $4L$ | $L^2$ |
| Rectángulo | $2b + 2h$ | $b h$ |
| Rombo | $4L$ | $\dfrac{D d}{2}$ |
| Paralelogramo | $2a + 2b$ | $b h$ |
| Trapecio | $B + b + c + d$ | $\dfrac{(B + b) h}{2}$ |
| Polígono regular de $n$ lados | $n L$ | $\dfrac{P a}{2}$, con $a$ la apotema |
| Círculo | $2 \pi r$ | $\pi r^2$ |
| Sector circular | $2r + \dfrac{\alpha}{360} 2 \pi r$ | $\dfrac{\alpha}{360} \pi r^2$ |
| Corona circular | $2 \pi (R + r)$ | $\pi (R^2 - r^2)$ |

**Triángulo con dos lados y el ángulo entre ellos:** $A = \dfrac{a b \cdot \sin C}{2}$

**Apotema de un polígono regular:** $a = \dfrac{L}{2 \cdot \tan(180^\circ / n)}$

**Fórmula de Herón**, el área de un triángulo con sus tres lados:

```math
s = \frac{a + b + c}{2} \qquad\qquad A = \sqrt{s(s - a)(s - b)(s - c)}
```

### Volúmenes y áreas superficiales

| Cuerpo | Volumen | Área superficial |
|---|:---:|:---:|
| Cubo | $a^3$ | $6a^2$ |
| Prisma rectangular | $l a h$ | $2(l a + l h + a h)$ |
| Prisma | $A_b h$ | $2A_b + P_b h$ |
| Pirámide regular | $\dfrac{A_b h}{3}$ | $A_b + \dfrac{P_b a_p}{2}$ |
| Cilindro | $\pi r^2 h$ | $2 \pi r (r + h)$ |
| Cono | $\dfrac{\pi r^2 h}{3}$ | $\pi r (r + g)$ |
| Esfera | $\dfrac{4}{3} \pi r^3$ | $4 \pi r^2$ |

$A_b$ y $P_b$ son el área y el perímetro de la base, $a_p$ la apotema de una cara lateral y $g = \sqrt{r^2 + h^2}$ la generatriz.

### Trigonometría

**Triángulo rectángulo**, con $c$ como hipotenusa:

| Teorema de Pitágoras | Seno | Coseno | Tangente |
|:---:|:---:|:---:|:---:|
| $c^2 = a^2 + b^2$ | $\dfrac{\text{opuesto}}{\text{hipotenusa}}$ | $\dfrac{\text{adyacente}}{\text{hipotenusa}}$ | $\dfrac{\text{opuesto}}{\text{adyacente}}$ |

**Cualquier triángulo:**

| Ley de senos | Ley de cosenos | Ángulo con los tres lados |
|:---:|:---:|:---:|
| $\dfrac{a}{\sin A} = \dfrac{b}{\sin B} = \dfrac{c}{\sin C}$ | $a^2 = b^2 + c^2 - 2 b c \cdot \cos A$ | $\cos A = \dfrac{b^2 + c^2 - a^2}{2 b c}$ |

**Identidades:**

| Recíprocas | Cociente | Pitagóricas |
|:---:|:---:|:---:|
| $\csc \theta = \dfrac{1}{\sin \theta}$ | $\tan \theta = \dfrac{\sin \theta}{\cos \theta}$ | $\sin^2 \theta + \cos^2 \theta = 1$ |
| $\sec \theta = \dfrac{1}{\cos \theta}$ | $\cot \theta = \dfrac{\cos \theta}{\sin \theta}$ | $1 + \tan^2 \theta = \sec^2 \theta$ |
| $\cot \theta = \dfrac{1}{\tan \theta}$ | | $1 + \cot^2 \theta = \csc^2 \theta$ |

**Grados y radianes:** $\text{rad} = \text{grados} \cdot \dfrac{\pi}{180}$

| | 0° | 30° | 45° | 60° | 90° |
|---|:---:|:---:|:---:|:---:|:---:|
| Radianes | 0 | $\pi/6$ | $\pi/4$ | $\pi/3$ | $\pi/2$ |
| Seno | 0 | $1/2$ | $\sqrt{2}/2$ | $\sqrt{3}/2$ | 1 |
| Coseno | 1 | $\sqrt{3}/2$ | $\sqrt{2}/2$ | $1/2$ | 0 |
| Tangente | 0 | $\sqrt{3}/3$ | 1 | $\sqrt{3}$ | No existe |

## Unidad 2: geometría analítica

[Ver la teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

### Puntos y segmentos

| Dato | Fórmula |
|---|:---:|
| Distancia | $d = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$ |
| Punto medio | $\left( \dfrac{x_1 + x_2}{2}, \dfrac{y_1 + y_2}{2} \right)$ |
| División en la razón $r = AR / RB$ | $\left( \dfrac{x_1 + r x_2}{1 + r}, \dfrac{y_1 + r y_2}{1 + r} \right)$ |

### Rectas

| Dato | Fórmula |
|---|:---:|
| Pendiente | $m = \dfrac{y_2 - y_1}{x_2 - x_1} = \tan \theta$ |
| Punto y pendiente | $y - y_1 = m(x - x_1)$ |
| Pendiente y ordenada al origen | $y = mx + b$ |
| General | $Ax + By + C = 0$ |
| Simétrica | $\dfrac{x}{a} + \dfrac{y}{b} = 1$ |
| Paralelas | $m_1 = m_2$ |
| Perpendiculares | $m_1 \cdot m_2 = -1$ |
| Ángulo agudo entre dos rectas | $\tan \theta = \left\lvert \dfrac{m_1 - m_2}{1 + m_1 m_2} \right\rvert$ |
| Distancia de un punto a una recta | $d = \dfrac{\lvert A x_1 + B y_1 + C \rvert}{\sqrt{A^2 + B^2}}$ |

### Cónicas con centro o vértice en (h, k)

| Curva | Ecuación | Focos | Relación |
|---|:---:|:---:|:---:|
| Circunferencia | $(x - h)^2 + (y - k)^2 = r^2$ | — | — |
| Elipse horizontal | $\dfrac{(x - h)^2}{a^2} + \dfrac{(y - k)^2}{b^2} = 1$ | $(h \pm c, k)$ | $c^2 = a^2 - b^2$ |
| Elipse vertical | $\dfrac{(x - h)^2}{b^2} + \dfrac{(y - k)^2}{a^2} = 1$ | $(h, k \pm c)$ | $c^2 = a^2 - b^2$ |
| Parábola vertical | $(x - h)^2 = 4p(y - k)$ | $(h, k + p)$ | Directriz $y = k - p$ |
| Parábola horizontal | $(y - k)^2 = 4p(x - h)$ | $(h + p, k)$ | Directriz $x = h - p$ |
| Hipérbola horizontal | $\dfrac{(x - h)^2}{a^2} - \dfrac{(y - k)^2}{b^2} = 1$ | $(h \pm c, k)$ | $c^2 = a^2 + b^2$ |
| Hipérbola vertical | $\dfrac{(y - k)^2}{a^2} - \dfrac{(x - h)^2}{b^2} = 1$ | $(h, k \pm c)$ | $c^2 = a^2 + b^2$ |

En la parábola, si $p$ es negativa abre hacia abajo o hacia la izquierda.

| | Lado recto | Excentricidad |
|---|:---:|:---:|
| Elipse e hipérbola | $\dfrac{2b^2}{a}$ | $e = \dfrac{c}{a}$ |
| Parábola | $\lvert 4p \rvert$ | $e = 1$ |

**Asíntotas de la hipérbola:** horizontal, $y - k = \pm \dfrac{b}{a}(x - h)$. Vertical, $y - k = \pm \dfrac{a}{b}(x - h)$.

**Ecuación general**, $Ax^2 + Cy^2 + Dx + Ey + F = 0$: circunferencia si $A = C$, elipse si tienen el mismo signo, parábola si uno es cero e hipérbola si tienen signos contrarios.

## Unidad 3: vectores y funciones

[Ver la teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)

### Vectores

| Dato | Fórmula |
|---|:---:|
| Magnitud | $\lvert \vec{R} \rvert = \sqrt{R_x^2 + R_y^2}$ |
| Componentes | $R_x = R \cdot \cos \theta$ y $R_y = R \cdot \sin \theta$ |
| Ángulo | $\theta = \tan^{-1}(R_y / R_x)$. Si $R_x$ es negativa, suma 180° |
| Suma | $(A_x + B_x, A_y + B_y)$ |
| Resta | $(A_x - B_x, A_y - B_y)$ |
| Por un escalar | $(k A_x, k A_y)$ |
| Vector unitario | $\dfrac{\vec{A}}{\lvert \vec{A} \rvert}$ |

### Funciones

| Dato | Fórmula |
|---|:---:|
| Ceros de la cuadrática | $x = \dfrac{-b \pm \sqrt{b^2 - 4ac}}{2a}$ |
| Vértice de la cuadrática | $x = -\dfrac{b}{2a}$ |
| Periodo de $\sin(bx)$ y $\cos(bx)$ | $\dfrac{2\pi}{\lvert b \rvert}$ |
| Cambio de base de un logaritmo | $\log_a x = \dfrac{\log x}{\log a}$ |
| Logaritmo y exponencial | $\log_a x = y$ equivale a $a^y = x$ |

| Dominio, si hay… | Condición |
|---|---|
| Un denominador | Distinto de 0 |
| Una raíz par | Contenido mayor o igual a 0 |
| Un logaritmo | Contenido mayor que 0 |

## Funciones de Python

Todas son de `math`. Las trigonométricas usan **radianes**.

| Función | Qué calcula |
|---|---|
| `math.radians(g)`, `math.degrees(r)` | Convierte entre grados y radianes |
| `math.sin(r)`, `math.cos(r)`, `math.tan(r)` | Funciones trigonométricas |
| `math.asin(v)`, `math.acos(v)`, `math.atan(v)` | El ángulo a partir del valor |
| `math.atan2(y, x)` | El ángulo de un vector, con el cuadrante correcto |
| `math.hypot(x, y)` | Hipotenusa o magnitud de un vector |
| `math.dist(a, b)` | Distancia entre dos puntos |
| `math.sqrt(x)`, `math.log10(x)`, `math.log(x, base)` | Raíz y logaritmos |

[Volver a la materia](README.md)
