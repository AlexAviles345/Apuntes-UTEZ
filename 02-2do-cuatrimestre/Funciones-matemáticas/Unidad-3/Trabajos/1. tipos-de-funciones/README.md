# Tipos de funciones

Trabajo individual: definir nueve tipos de funciones, separarlos en algebraicas y trascendentes, y graficar un ejemplo de cada uno.

## Objetivo

El objetivo se deduce del contenido: reconocer cada tipo de función por su expresión y por la forma de su gráfica.

| Requisito | Estado |
|---|---|
| Definición de los nueve tipos | Cumple parcialmente |
| Clasificación en algebraicas y trascendentes | Cumple parcialmente |
| Un ejemplo de cada tipo | Cumple |
| Gráfica de cada ejemplo | Cumple |

## Contenido

Las gráficas originales se hicieron en GeoGebra. Estas se generan con [`graficas.py`](graficas.py), que marca además los puntos importantes y, en naranja, las asíntotas.

### Funciones algebraicas

![Gráficas de las seis funciones algebraicas: constante, lineal, cuadrática, cúbica, irracional y racional](imagenes/01-algebraicas.webp)

| Tipo | Definición |
|---|---|
| **Constante** | Da el mismo resultado con cualquier $x$ |
| **Lineal** | Polinomio de grado 1, $f(x) = mx + b$. Su gráfica es una recta |
| **Cuadrática** | Polinomio de grado 2, $f(x) = ax^2 + bx + c$, con $a \neq 0$ |
| **Cúbica** | Polinomio de grado 3, con $a \neq 0$ |
| **Irracional** | La variable está dentro de una raíz, $f(x) = \sqrt[n]{g(x)}$ |
| **Racional** | División de dos polinomios, con la variable en el denominador |

| Función | Dominio | Rango | Puntos importantes |
|---|:---:|:---:|---|
| $f(x) = 4$ | $\mathbb{R}$ | Solo el 4 | Corta al eje y en 4 |
| $f(x) = \frac{1}{2}x + 3$ | $\mathbb{R}$ | $\mathbb{R}$ | Cero en −6, corta al eje y en 3 |
| $f(x) = 3x^2 - 5x + 5$ | $\mathbb{R}$ | $[2.92, \infty)$ | Vértice (0.83, 2.92), sin ceros reales |
| $f(x) = x^3 - 7x^2 + 12x - 7$ | $\mathbb{R}$ | $\mathbb{R}$ | Cero en 4.81, máximo local (1.13, −0.94), mínimo local (3.54, −7.88) |
| $f(x) = \sqrt{x + 4}$ | $[-4, \infty)$ | $[0, \infty)$ | Empieza en (−4, 0), corta al eje y en 2 |
| $f(x) = \dfrac{x + 3}{x - 2}$ | Todos menos 2 | Todos menos 1 | Cero en −3, asíntotas $x = 2$ y $y = 1$ |

### Funciones trascendentes

![Gráficas de las tres funciones trascendentes: exponencial, logarítmica y trigonométrica](imagenes/02-trascendentes.webp)

| Tipo | Definición |
|---|---|
| **Exponencial** | La variable está en el exponente, $f(x) = a^x$, con $a \gt 0$ y $a \neq 1$ |
| **Logarítmica** | Es la inversa de la exponencial: a qué exponente se eleva la base $a$ para obtener $x$ |
| **Trigonométrica** | Seno, coseno, tangente y las que salen de ellas, aplicadas a cualquier ángulo |

| Función | Dominio | Rango | Puntos importantes |
|---|:---:|:---:|---|
| $f(x) = 6^x$ | $\mathbb{R}$ | $(0, \infty)$ | Pasa por (0, 1) y (1, 6), asíntota $y = 0$ |
| $f(x) = \log_{10}(3x + 2)$ | $(-2/3, \infty)$ | $\mathbb{R}$ | Cero en −1/3, corta al eje y en 0.30, asíntota $x = -2/3$ |
| $f(x) = \cos(2x + 9)$ | $\mathbb{R}$ | $[-1, 1]$ | Se repite cada $\pi$, máximo en $x = -4.5$, corta al eje y en −0.91 |

### De dónde salen algunos valores

**Vértice de la cuadrática.** $x = 5 / 6 = 0.83$ y $f(5/6) = 35/12 = 2.92$. Como el mínimo está arriba del eje x, no hay ceros reales. El discriminante lo confirma: $25 - 60 = -35$.

**Asíntota horizontal de la racional.** Arriba y abajo el grado es 1, así que se dividen los coeficientes: $1 / 1 = 1$.

**Dominio de la logarítmica.** $3x + 2 \gt 0$, entonces $x \gt -2/3$. El cero está donde el contenido vale 1: $3x + 2 = 1$.

**Desplazamiento del coseno.** $\cos(2x + 9) = \cos(2(x + 4.5))$: se mueve 4.5 a la izquierda y su periodo es $2\pi / 2 = \pi$.

## Ejecución

```bash
pip install numpy matplotlib
python graficas.py
```

```text
Guardada: algebraicas.png
Guardada: trascendentes.png
```

Para probar otra función, cambia su expresión en la lista `ALGEBRAICAS` o `TRASCENDENTES`. Cada elemento lleva el título, la función, los tramos donde existe, los límites de la gráfica, los puntos y las asíntotas.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los nueve ejemplos corresponden a su tipo y están bien graficados. Una función está en el grupo equivocado, tres definiciones son incompletas y falta el dominio. Las definiciones de arriba ya están corregidas.
**Comprobado con:** `graficas.py`, que dibuja las nueve funciones, y el cálculo de cada cero, vértice y asíntota.

### Lo que está bien

- Los ejemplos no son los más básicos: $\log_{10}(3x + 2)$ y $\cos(2x + 9)$ llevan desplazamientos.
- Casi todas las definiciones incluyen la forma general, como $f(x) = mx + b$.
- La cúbica y la logarítmica indican las condiciones de sus coeficientes: $a \neq 0$ en la primera, $a \gt 0$ y $a \neq 1$ en la segunda.
- Cada gráfica está junto a su expresión.

### Errores y cómo corregirlos

> **La función racional está dentro de las trascendentes.**
> **Por qué está mal:** es una división de polinomios, y dividir es una operación algebraica. Las trascendentes son las que no se pueden escribir solo con sumas, restas, productos, divisiones, potencias y raíces.
> **Cómo mejorarlo:** moverla al grupo de las algebraicas, junto a la irracional.

> **Define la función trigonométrica solo con los lados de un triángulo rectángulo.**
> **Por qué está mal:** en ese triángulo los ángulos van de 0° a 90° y los resultados son positivos. No explica por qué $\cos(2x + 9)$ acepta cualquier $x$, da negativos y se repite.
> **Cómo mejorarlo:** definirla con el [círculo unitario](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#12-el-círculo-unitario).

> **Define la constante como una función lineal, y la lineal como un polinomio de primer grado.**
> **Por qué está mal:** las dos definiciones se contradicen. $f(x) = 4$ no tiene término con $x$, así que su grado es 0, no 1.
> **Cómo mejorarlo:** «función que da el mismo resultado con cualquier $x$». También es correcto decir que su gráfica es una recta horizontal.

> **Faltan las condiciones de la cuadrática y de la exponencial.**
> **Por qué está mal:** con $a = 0$, $ax^2 + bx + c$ ya no es cuadrática. Con $a = 1$, $a^x$ es siempre 1, y con una base negativa no existe en valores como $x = 1/2$.
> **Cómo mejorarlo:** agregar $a \neq 0$ en la primera, y $a \gt 0$ con $a \neq 1$ en la segunda.

> **No indica el dominio ni el rango.**
> **Por qué está mal:** tres de los nueve ejemplos no aceptan cualquier número. $\sqrt{x + 4}$ no existe en $x = -5$, la racional no existe en $x = 2$ y el logaritmo no existe en $x = -1$. Sin ese dato parece que sí.
> **Cómo mejorarlo:** agregarlos junto a cada expresión, como en las tablas de arriba.

### Mejoras opcionales

- Marcar en la gráfica los ceros, el vértice y las asíntotas.
- Agregar un uso real de cada tipo. Por ejemplo, la exponencial en el crecimiento de usuarios.

## Conceptos para repasar

- [Dominio y rango](../../Guia%20de%20estudio%20-%20Teoria.md#7-dominio-y-rango)
- [Puntos importantes de una gráfica](../../Guia%20de%20estudio%20-%20Teoria.md#8-puntos-importantes-de-una-gráfica)
- [Transformaciones](../../Guia%20de%20estudio%20-%20Teoria.md#10-transformaciones-de-una-gráfica)

[Volver a la materia](../../../README.md)
