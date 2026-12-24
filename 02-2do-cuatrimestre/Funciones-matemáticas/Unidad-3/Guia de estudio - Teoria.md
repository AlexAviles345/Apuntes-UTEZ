# Unidad 3 — Vectores y funciones

Dos ideas que aparecen en casi todo programa. Un vector guarda hacia dónde y cuánto, como la velocidad de un personaje. Una función recibe un valor y devuelve otro, igual que en el código.

## Tabla de Contenidos

1. [Escalares y vectores](#1-escalares-y-vectores)
2. [Componentes, magnitud y dirección](#2-componentes-magnitud-y-dirección)
3. [El ángulo y su cuadrante](#3-el-ángulo-y-su-cuadrante)
4. [Operaciones con vectores](#4-operaciones-con-vectores)
5. [Suma por componentes](#5-suma-por-componentes)
6. [Qué es una función](#6-qué-es-una-función)
7. [Dominio y rango](#7-dominio-y-rango)
8. [Puntos importantes de una gráfica](#8-puntos-importantes-de-una-gráfica)
9. [Tipos de funciones](#9-tipos-de-funciones)
10. [Transformaciones de una gráfica](#10-transformaciones-de-una-gráfica)
11. [Cómo crecen las funciones](#11-cómo-crecen-las-funciones)
12. [Vectores y funciones en Python](#12-vectores-y-funciones-en-python)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Escalares y vectores

| | Escalar | Vector |
|---|---|---|
| Qué tiene | Solo una cantidad | Cantidad, dirección y sentido |
| Ejemplos | Temperatura, masa, precio | Fuerza, velocidad, desplazamiento |
| Cómo se escribe | 25 °C | $\vec{A} = (3, 4)$ |

- **Magnitud:** qué tan largo es. Se escribe $\lvert \vec{A} \rvert$ y nunca es negativa.
- **Dirección:** el ángulo de la recta sobre la que está.
- **Sentido:** hacia qué lado apunta la flecha.

«80 km/h» es una rapidez, un escalar. «80 km/h hacia el norte» es una velocidad, un vector.

## 2. Componentes, magnitud y dirección

Un vector se puede dar de dos formas y se pasa de una a otra con un triángulo rectángulo:

![A la izquierda, el vector A = (3, 4) con sus componentes, magnitud 5 y ángulo de 53.13 grados. A la derecha, la suma de A = (3, 4) y B = (5, −1), que da R = (8, 3)](imagenes/01-vectores.webp)

**De componentes a magnitud y ángulo:**

```math
\lvert \vec{A} \rvert = \sqrt{A_x^2 + A_y^2} = \sqrt{3^2 + 4^2} = 5
```

```math
\theta = \tan^{-1} \left( \frac{A_y}{A_x} \right) = \tan^{-1} \left( \frac{4}{3} \right) = 53.13^\circ
```

**De magnitud y ángulo a componentes:**

```math
A_x = \lvert \vec{A} \rvert \cos \theta \qquad\qquad A_y = \lvert \vec{A} \rvert \sin \theta
```

**Ejemplo.** Un vector de magnitud 10 a 30°: $A_x = 10 \cos 30^\circ = 8.66$ y $A_y = 10 \sin 30^\circ = 5$.

El ángulo se mide desde el eje x positivo, en sentido contrario al reloj. Si te lo dan desde el eje y, conviértelo primero.

## 3. El ángulo y su cuadrante

$\tan^{-1}$ solo devuelve valores entre −90° y 90°. Si $A_x$ es negativa, el resultado apunta al lado contrario:

| Vector | $\tan^{-1}(A_y / A_x)$ | Ángulo correcto |
|---|:---:|:---:|
| (3, 3) | 45° | 45° |
| (−3, 3) | −45° | **135°** |
| (−3, −3) | 45° | **225°**, o −135° |
| (3, −3) | −45° | −45°, o 315° |

La división pierde los signos: $3 / (-3)$ y $(-3) / 3$ dan lo mismo.

**Regla:** si $A_x$ es negativa, suma 180° al resultado. En código usa `atan2(y, x)`, que recibe las dos componentes por separado y también acepta $A_x = 0$.

## 4. Operaciones con vectores

Con $\vec{A} = (3, 4)$ y $\vec{B} = (5, -1)$:

| Operación | Cómo se hace | Resultado |
|---|---|:---:|
| **Suma** | Componente con componente | (8, 3) |
| **Resta** $\vec{A} - \vec{B}$ | Componente menos componente | (−2, 5) |
| **Por un escalar** $2\vec{A}$ | Se multiplican todas las componentes | (6, 8) |
| **Vector opuesto** $-\vec{A}$ | Cambia el signo. Mismo tamaño, sentido contrario | (−3, −4) |
| **Vector unitario** | Se divide entre su magnitud | (0.6, 0.8) |

El **vector unitario** mide 1 y conserva solo la dirección. Sirve para mover un objeto a la misma velocidad hacia cualquier lado: dirección unitaria por velocidad.

La **resta** $\vec{B} - \vec{A}$ da el vector que va de $A$ a $B$, y su magnitud es la [distancia entre los dos puntos](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#2-distancia-entre-dos-puntos).

**Gráficamente**, para sumar se coloca el inicio del segundo vector en la punta del primero. La **resultante** va del inicio del primero a la punta del último. El orden no cambia el resultado.

> **Las magnitudes no se suman.** $\lvert \vec{A} \rvert = 5$ y $\lvert \vec{B} \rvert = 5.10$, pero la suma mide 8.54, no 10.10. Solo se suman si los dos apuntan igual.

## 5. Suma por componentes

Es el método cuando los vectores se dan con magnitud y ángulo.

**Ejemplo.** Dos fuerzas jalan un objeto: 50 N a 20° y 80 N a 110°.

| Fuerza | $x = F \cos \theta$ | $y = F \sin \theta$ |
|---|---:|---:|
| 50 N a 20° | 46.98 | 17.10 |
| 80 N a 110° | −27.36 | 75.18 |
| **Resultante** | **19.62** | **92.28** |

```math
\lvert \vec{R} \rvert = \sqrt{19.62^2 + 92.28^2} = 94.34 \text{ N} \qquad\qquad \theta = \tan^{-1} \left( \frac{92.28}{19.62} \right) = 78^\circ
```

Las dos fuerzas forman 90° entre sí, así que se puede comprobar con Pitágoras: $\sqrt{50^2 + 80^2} = 94.34$.

## 6. Qué es una función

Una **función** es una regla que da a cada entrada **exactamente una** salida. Se escribe $y = f(x)$:

- $x$: la variable independiente, la entrada.
- $f(x)$: la variable dependiente, la salida.

Dos entradas pueden dar la misma salida, como $f(x) = x^2$ con 2 y −2. Lo que no puede pasar es que una entrada dé dos salidas.

**Prueba de la línea vertical.** Si alguna recta vertical corta la gráfica en más de un punto, no es una función.

| Curva | ¿Es función? | Por qué |
|---|:---:|---|
| Parábola $y = x^2$ | Sí | Cada vertical la corta una vez |
| Circunferencia $x^2 + y^2 = 9$ | No | Con $x = 0$ hay dos valores: 3 y −3 |
| Recta horizontal $y = 4$ | Sí | Es la función constante |
| Recta vertical $x = 4$ | No | Una entrada, infinitas salidas |

> **En programación.** Una función matemática siempre devuelve lo mismo con la misma entrada y no cambia nada más. En código eso se llama **función pura**. `random()` o una que modifica una variable global no lo son.

## 7. Dominio y rango

- **Dominio:** los valores de $x$ que se pueden usar.
- **Rango:** los valores de $y$ que la función produce.

Para el dominio, empieza con todos los reales, $\mathbb{R}$, y quita lo que no se puede calcular:

| Si hay… | Condición | Ejemplo | Dominio |
|---|---|---|---|
| Un denominador | Distinto de 0 | $\dfrac{x + 3}{x - 2}$ | Todos menos 2 |
| Una raíz par | Contenido mayor o igual a 0 | $\sqrt{x + 4}$ | $[-4, \infty)$ |
| Un logaritmo | Contenido mayor que 0 | $\log(3x + 2)$ | $(-2/3, \infty)$ |

El corchete incluye el extremo y el paréntesis no. El infinito siempre lleva paréntesis.

El dominio es lo que un programa valida antes de calcular. Si no lo revisa, en Python `math.sqrt(-1)` y `math.log(0)` lanzan `ValueError`, y dividir entre cero, `ZeroDivisionError`.

## 8. Puntos importantes de una gráfica

| Elemento | Qué es | Cómo se obtiene |
|---|---|---|
| **Ordenada al origen** | Corte con el eje y | Se calcula $f(0)$ |
| **Ceros o raíces** | Cortes con el eje x | Se resuelve $f(x) = 0$ |
| **Vértice** | Punto más alto o más bajo de una parábola | $x = -b / (2a)$ |
| **Asíntota vertical** | Recta $x = k$ donde la función crece o baja sin límite | Donde el denominador es 0 y el numerador no |
| **Asíntota horizontal** | Valor al que se acerca $y$ cuando $x$ es muy grande | Se compara el grado de arriba y el de abajo |
| **Periodo** | Cada cuánto se repite | En $\cos(bx)$ es $2\pi / b$ |
| **Amplitud** | Altura desde el centro de la onda | En $a \cos(x)$ es $\lvert a \rvert$ |

**Asíntota horizontal de una racional**, según el grado de cada polinomio:

| Grados | Asíntota horizontal | Ejemplo |
|---|---|---|
| Menor arriba | $y = 0$ | $\dfrac{1}{x}$ |
| Iguales | División de los coeficientes principales | $\dfrac{2x + 1}{x - 3}$ se acerca a 2 |
| Mayor arriba | No hay | $\dfrac{x^2}{x + 1}$ |

## 9. Tipos de funciones

**Algebraicas:** usan solo sumas, restas, productos, divisiones, potencias y raíces.

| Tipo | Forma | Dominio | Gráfica |
|---|:---:|---|---|
| **Constante** | $f(x) = c$ | $\mathbb{R}$ | Recta horizontal |
| **Lineal** | $f(x) = mx + b$ | $\mathbb{R}$ | Recta inclinada |
| **Cuadrática** | $f(x) = ax^2 + bx + c$ | $\mathbb{R}$ | Parábola |
| **Cúbica** | $f(x) = ax^3 + bx^2 + cx + d$ | $\mathbb{R}$ | Curva con hasta dos cambios de dirección |
| **Racional** | $f(x) = \dfrac{P(x)}{Q(x)}$ | Donde $Q(x) \neq 0$ | Ramas separadas por asíntotas |
| **Irracional** | $f(x) = \sqrt[n]{g(x)}$ | Si $n$ es par, donde $g(x) \geq 0$ | Media curva, si es raíz cuadrada |

En la cuadrática y la cúbica, $a \neq 0$. Si fuera cero, el grado bajaría.

**Trascendentes:** no se pueden escribir solo con esas operaciones.

| Tipo | Forma | Dominio | Gráfica |
|---|:---:|---|---|
| **Exponencial** | $f(x) = a^x$ | $\mathbb{R}$ | Crece cada vez más rápido si $a \gt 1$ |
| **Logarítmica** | $f(x) = \log_a(x)$ | $x \gt 0$ | Crece cada vez más lento si $a \gt 1$ |
| **Trigonométrica** | $\sin x$, $\cos x$, $\tan x$ | $\mathbb{R}$ en seno y coseno | Se repite |

En las dos primeras, la base cumple $a \gt 0$ y $a \neq 1$. Son **inversas** entre sí: $2^5 = 32$ y $\log_2(32) = 5$.

> **$x^2$ y $2^x$ no son del mismo tipo.** En la primera la variable es la base, y es cuadrática. En la segunda es el exponente, y es exponencial.

**La cuadrática.** El discriminante, $b^2 - 4ac$, indica cuántos ceros reales tiene:

```math
x = \frac{-b \pm \sqrt{b^2 - 4ac}}{2a}
```

| Discriminante | Ceros reales | Ejemplo |
|---|---|---|
| Positivo | Dos | $x^2 - 5x + 6$: 2 y 3 |
| Cero | Uno | $x^2 - 6x + 9$: 3 |
| Negativo | Ninguno | $3x^2 - 5x + 5$ |

Abre hacia arriba si $a \gt 0$, con un mínimo en el vértice. Abre hacia abajo si $a \lt 0$, con un máximo.

El trabajo [Tipos de funciones](Trabajos/1.%20tipos-de-funciones/README.md) tiene la gráfica de un ejemplo de cada uno.

## 10. Transformaciones de una gráfica

A partir de una gráfica conocida se obtienen otras sin calcular punto por punto:

| Cambio | Efecto | Con $f(x) = x^2$ |
|---|---|---|
| $f(x) + k$ | Sube $k$ unidades | $x^2 + 3$ sube 3 |
| $f(x - h)$ | Se mueve $h$ a la **derecha** | $(x - 2)^2$ tiene vértice en (2, 0) |
| $f(x + h)$ | Se mueve $h$ a la **izquierda** | $(x + 2)^2$ tiene vértice en (−2, 0) |
| $a \cdot f(x)$ | Se estira en vertical si $a \gt 1$ | $3x^2$ es más angosta |
| $-f(x)$ | Se refleja en el eje x | $-x^2$ abre hacia abajo |
| $f(-x)$ | Se refleja en el eje y | $x^2$ queda igual, es simétrica |

Dentro del paréntesis todo va al revés. $x - 2$ mueve a la derecha porque ahora se necesita una $x$ dos unidades mayor para obtener el mismo resultado.

## 11. Cómo crecen las funciones

En programación, el tiempo de un algoritmo depende del tamaño de la entrada, $n$. El tipo de función dice qué pasará cuando haya más datos:

![Gráfica del crecimiento de log₂ n, n, n² y 2ⁿ: la exponencial supera a las demás desde valores pequeños de n](imagenes/02-crecimiento.webp)

| $n$ | $\log_2 n$ | $n$ | $n^2$ | $2^n$ |
|---:|---:|---:|---:|---:|
| 8 | 3 | 8 | 64 | 256 |
| 16 | 4 | 16 | 256 | 65 536 |
| 64 | 6 | 64 | 4096 | 18 trillones |

| Función | Ejemplo de algoritmo |
|---|---|
| Constante | Leer una posición de un arreglo |
| Logarítmica | Búsqueda binaria |
| Lineal | Recorrer una lista |
| Cuadrática | Dos ciclos anidados, como el ordenamiento burbuja |
| Exponencial | Probar todos los subconjuntos |

La búsqueda binaria descarta la mitad en cada paso. Por eso, si la lista crece al doble, solo necesita un paso más.

## 12. Vectores y funciones en Python

```python
import math

a, b = (3, 4), (5, -1)
suma = (a[0] + b[0], a[1] + b[1])
print("Suma:", suma, "Magnitud:", round(math.hypot(*suma), 3))

v = (-3, 3)
print("Con atan: ", math.degrees(math.atan(v[1] / v[0])))
print("Con atan2:", math.degrees(math.atan2(v[1], v[0])))


def mover(posicion, destino, velocidad):
    """Avanza hacia el destino sin pasarse."""
    dx, dy = destino[0] - posicion[0], destino[1] - posicion[1]
    distancia = math.hypot(dx, dy)
    if distancia <= velocidad:
        return destino
    return (posicion[0] + dx / distancia * velocidad,
            posicion[1] + dy / distancia * velocidad)


print("Nueva posición:", mover((0, 0), (30, 40), 5))


def f(x):
    """(x + 3) / (x - 2), con su dominio validado."""
    if x == 2:
        raise ValueError("x = 2 no está en el dominio")
    return (x + 3) / (x - 2)


for x in (0, 3, 2.001, 1000):
    print(f"f({x}) = {f(x):.4f}")
```

```text
Suma: (8, 3) Magnitud: 8.544
Con atan:  -45.0
Con atan2: 135.0
Nueva posición: (3.0, 4.0)
f(0) = -1.5000
f(3) = 6.0000
f(2.001) = 5001.0000
f(1000) = 1.0050
```

`mover` usa un vector unitario, así que el objeto avanza 5 unidades en cualquier dirección. Si solo sumara 5 a cada componente, en diagonal avanzaría 7.07.

Los dos últimos valores de `f` muestran sus asíntotas: cerca de $x = 2$ crece sin límite, y con una $x$ grande se acerca a 1.

## 13. Preguntas de repaso

**1.** ¿Pueden dos vectores tener la misma magnitud y ser diferentes?

<details>
<summary>Ver respuesta</summary>

Sí. (3, 4) y (−4, 3) miden 5, pero apuntan a lados distintos.

</details>

**2.** ¿Cuándo da cero la suma de dos vectores?

<details>
<summary>Ver respuesta</summary>

Cuando son opuestos: misma magnitud y dirección, con sentido contrario.

</details>

**3.** ¿Cuál es la diferencia entre $f(x) = x^3$ y $f(x) = 3^x$?

<details>
<summary>Ver respuesta</summary>

La primera es cúbica y puede dar negativos. La segunda es exponencial y siempre es positiva. Con $x = 10$ dan 1000 y 59 049.

</details>

**4.** ¿Por qué $\log(0)$ no existe?

<details>
<summary>Ver respuesta</summary>

Porque ningún exponente hace que $10^x$ sea 0. Se acerca cuando $x$ es muy negativa, pero nunca llega.

</details>

**5.** ¿Una función puede cruzar el eje y dos veces?

<details>
<summary>Ver respuesta</summary>

No. Tendría dos valores en $x = 0$. El eje x sí lo puede cruzar muchas veces.

</details>

## 14. Ejercicios resueltos

**1.** Encuentra la magnitud y el ángulo de (−6, 8).

<details>
<summary>Ver solución</summary>

Magnitud: $\sqrt{36 + 64} = 10$.

$\tan^{-1}(8 / (-6)) = -53.13$ grados. Como la componente en x es negativa, se suman 180: el ángulo es 126.87°.

</details>

**2.** Un dron vuela 6 km a 45° y luego 4 km a 180°. ¿A qué distancia quedó del inicio y en qué dirección?

<details>
<summary>Ver solución</summary>

| Tramo | $x$ | $y$ |
|---|---:|---:|
| 6 km a 45° | 4.243 | 4.243 |
| 4 km a 180° | −4 | 0 |
| **Total** | **0.243** | **4.243** |

Quedó a $\sqrt{0.243^2 + 4.243^2} = 4.25$ km, a 86.73°.

</details>

**3.** Encuentra el dominio de $f(x) = \dfrac{\sqrt{x - 1}}{x - 5}$.

<details>
<summary>Ver solución</summary>

Hay dos condiciones: la raíz pide $x \geq 1$ y el denominador, $x \neq 5$. El dominio es $[1, 5) \cup (5, \infty)$.

</details>

**4.** Encuentra el vértice, los ceros y el rango de $f(x) = x^2 - 4x - 5$.

<details>
<summary>Ver solución</summary>

- Vértice: $x = 4 / 2 = 2$ y $f(2) = 4 - 8 - 5 = -9$. Es (2, −9).
- Ceros: $(x - 5)(x + 1) = 0$, así que son 5 y −1.
- Rango: abre hacia arriba, así que es $[-9, \infty)$.

</details>

**5.** Una aplicación tiene 1000 usuarios y crece 50 % cada mes. ¿En qué mes pasa de 10 000?

<details>
<summary>Ver solución</summary>

Es exponencial: $U(t) = 1000 \cdot 1.5^t$. Se despeja con logaritmos:

```math
1.5^t = 10 \quad \Rightarrow \quad t = \frac{\log 10}{\log 1.5} = 5.68
```

En el mes 6. Para comprobar, en el 5 tiene 7594 y en el 6, 11 391.

</details>

**6.** Encuentra la amplitud, el periodo y el rango de $f(x) = 3 \sin(2x) + 1$.

<details>
<summary>Ver solución</summary>

- Amplitud: 3.
- Periodo: $2\pi / 2 = \pi$.
- Rango: el seno va de −1 a 1. Por 3, de −3 a 3. Más 1, queda $[-2, 4]$.

</details>

## 15. Para profundizar

- [`math.atan2`](https://docs.python.org/es/3/library/math.html#math.atan2) y [`math.hypot`](https://docs.python.org/es/3/library/math.html#math.hypot), documentación de Python
- [Precálculo](https://openstax.org/details/books/prec%C3%A1lculo-2ed), libro gratuito de OpenStax
- [Unidad 1: funciones trigonométricas](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#11-funciones-trigonométricas)
- [Unidad 2: geometría analítica](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
