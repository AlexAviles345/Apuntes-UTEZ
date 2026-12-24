# Unidad 2 — Probabilidad y distribuciones

La estadística describe lo que ya pasó. La probabilidad mide qué tan posible es lo que aún no pasa. Esta unidad va de contar casos con conjuntos hasta calcular probabilidades con las distribuciones más usadas.

## Tabla de Contenidos

1. [Conjuntos](#1-conjuntos)
2. [Operaciones y diagramas de Venn](#2-operaciones-y-diagramas-de-venn)
3. [Reglas de conteo](#3-reglas-de-conteo)
4. [Experimentos y sucesos](#4-experimentos-y-sucesos)
5. [Probabilidad clásica](#5-probabilidad-clásica)
6. [Unión, intersección y diferencia de sucesos](#6-unión-intersección-y-diferencia-de-sucesos)
7. [Probabilidad condicionada e independencia](#7-probabilidad-condicionada-e-independencia)
8. [Variables aleatorias y valor esperado](#8-variables-aleatorias-y-valor-esperado)
9. [Distribución binomial](#9-distribución-binomial)
10. [Distribución de Poisson](#10-distribución-de-poisson)
11. [Distribución uniforme](#11-distribución-uniforme)
12. [Distribución normal](#12-distribución-normal)
13. [Qué distribución usar](#13-qué-distribución-usar)
14. [Los cálculos en Python](#14-los-cálculos-en-python)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Ejercicios resueltos](#16-ejercicios-resueltos)
17. [Para profundizar](#17-para-profundizar)

---

## 1. Conjuntos

Un **conjunto** es una colección de elementos sin repetir y sin orden. Se escribe de dos formas:

- **Por extensión**, con todos sus elementos: $B = \lbrace 3, 6, 9 \rbrace$
- **Por comprensión**, con la regla que cumplen: $B = \lbrace x \in U \mid x \text{ es múltiplo de 3} \rbrace$

| Símbolo | Se lee | Ejemplo |
|:---:|---|---|
| $\in$ | Pertenece a | $3 \in B$ |
| $\notin$ | No pertenece a | $4 \notin B$ |
| $\mid$ | Tal que | $x \mid x \gt 0$ |
| $\subset$ | Es subconjunto de | $B \subset U$ |
| $\varnothing$ | Conjunto vacío | No tiene elementos |
| $U$ | Conjunto universo | Todos los elementos posibles |
| $n(B)$ | Cardinalidad: cuántos elementos tiene | $n(B) = 3$ |
| ℕ, ℤ, ℝ | Naturales, enteros y reales | −2 ∈ ℤ |

## 2. Operaciones y diagramas de Venn

Un **diagrama de Venn** dibuja el universo como rectángulo y cada conjunto como círculo.

![Cuatro diagramas de Venn con la unión, la intersección, la diferencia y el complemento sombreados](imagenes/01-operaciones-con-conjuntos.webp)

**Ejemplo.** Con $U$ = números del 1 al 10, $A$ = pares y $B$ = múltiplos de 3:

| Operación | Resultado |
|---|---|
| Unión, $A \cup B$ | 2, 3, 4, 6, 8, 9, 10 |
| Intersección, $A \cap B$ | 6 |
| Diferencia, $A - B$ | 2, 4, 8, 10 |
| Diferencia, $B - A$ | 3, 9 |
| Complemento, $\overline{A}$ | 1, 3, 5, 7, 9 |

$A - B$ y $B - A$ son distintas. El orden importa.

**Contar la unión.** Si se suman los dos conjuntos, lo que comparten se cuenta dos veces, así que se resta una:

```math
n(A \cup B) = n(A) + n(B) - n(A \cap B) = 5 + 3 - 1 = 7
```

**Leyes de De Morgan.** Negar una unión la convierte en intersección, y al revés:

| Lo contrario de | Es | En palabras |
|---|:---:|---|
| $A \cup B$ | $\overline{A} \cap \overline{B}$ | No está en A y tampoco en B |
| $A \cap B$ | $\overline{A} \cup \overline{B}$ | Falta en A, en B o en los dos |

Se usan todo el tiempo al programar: `!(a || b)` equivale a `!a && !b`.

**En Python** los conjuntos tienen estas operaciones:

```python
A = {2, 4, 6, 8, 10}
B = {3, 6, 9}
U = set(range(1, 11))

print("Unión:", sorted(A | B))
print("Intersección:", sorted(A & B))
print("Diferencia:", sorted(A - B))
print("Complemento de A:", sorted(U - A))
```

```text
Unión: [2, 3, 4, 6, 8, 9, 10]
Intersección: [6]
Diferencia: [2, 4, 8, 10]
Complemento de A: [1, 3, 5, 7, 9]
```

## 3. Reglas de conteo

Para calcular una probabilidad hay que saber cuántos resultados existen, sin escribirlos todos.

**Experimento de varios pasos.** Se multiplican las opciones de cada paso. Probar una página en 3 sistemas operativos, 2 navegadores y 4 resoluciones pide:

```math
3 \times 2 \times 4 = 24 \text{ pruebas}
```

Un **diagrama de árbol** muestra cada camino. Con dos servidores, cada uno activo o caído, hay $2 \times 2 = 4$ resultados:

```mermaid
flowchart LR
    I((Inicio)) --> A1[Servidor 1 activo]
    I --> C1[Servidor 1 caído]
    A1 --> R1[Servidor 2 activo]
    A1 --> R2[Servidor 2 caído]
    C1 --> R3[Servidor 2 activo]
    C1 --> R4[Servidor 2 caído]
```

**Factorial.** $n!$ es el producto de todos los enteros de $n$ a 1: $5! = 120$. Por definición, $0! = 1$.

**Combinaciones y permutaciones.** Las dos eligen $n$ objetos de un grupo de $N$ sin repetir. La diferencia es si importa el orden.

| | Combinación | Permutación |
|---|---|---|
| ¿Importa el orden? | No | Sí |
| Fórmula | $\dfrac{N!}{n!(N - n)!}$ | $\dfrac{N!}{(N - n)!}$ |
| De 8 personas, elegir 3… | para un equipo | para líder, revisor y documentador |
| Resultado | 56 | 336 |

```math
C = \frac{8!}{3! \cdot 5!} = \frac{8 \cdot 7 \cdot 6}{3 \cdot 2 \cdot 1} = 56 \qquad\qquad P = \frac{8!}{5!} = 8 \cdot 7 \cdot 6 = 336
```

Cada equipo de 3 se puede ordenar de $3! = 6$ formas, por eso $56 \times 6 = 336$.

> **Si se puede repetir, no es ninguna de las dos.** Un NIP de 4 dígitos tiene $10^4$ = 10 000 opciones, porque un dígito puede salir varias veces.

## 4. Experimentos y sucesos

| Concepto | Qué es | Al lanzar un dado |
|---|---|---|
| **Experimento aleatorio** | No se sabe el resultado antes de hacerlo | Lanzarlo |
| **Espacio muestral**, $E$ | Todos los resultados posibles | 1, 2, 3, 4, 5, 6 |
| **Suceso** | Un subconjunto del espacio muestral | «Sale par»: 2, 4, 6 |
| **Suceso elemental** | Un solo resultado | «Sale 5» |
| **Suceso seguro** | Siempre ocurre | «Sale menos de 7» |
| **Suceso imposible**, $\varnothing$ | Nunca ocurre | «Sale 8» |
| **Suceso contrario**, $\overline{A}$ | Ocurre cuando $A$ no ocurre | De «sale par», «sale impar» |

## 5. Probabilidad clásica

Si todos los resultados son **igual de probables**, se usa la regla de Laplace:

```math
P(A) = \frac{\text{resultados favorables}}{\text{resultados posibles}}
```

**Ejemplo.** Una caja tiene 12 memorias USB: 5 de 32 GB, 4 de 64 GB y 3 de 128 GB. Al sacar una sin ver:

```math
P(64) = \frac{4}{12} = 0.3333
```

**Propiedades:**

- Siempre está entre 0 y 1: $0 \leq P(A) \leq 1$
- El suceso seguro vale $P(E) = 1$ y el imposible $P(\varnothing) = 0$
- El contrario completa el 1: $P(\overline{A}) = 1 - P(A)$

La última ahorra trabajo. «Por lo menos uno» suele ser más fácil como 1 menos «ninguno».

> **La regla de Laplace no siempre aplica.** Un archivo puede abrirse o no abrirse, y eso no significa que haya 50 % de cada uno. Los resultados deben ser igual de probables.

## 6. Unión, intersección y diferencia de sucesos

**Ejemplo para esta sección y la siguiente.** De 60 estudiantes, 35 programan en Java, 28 en Python y 12 en los dos.

| | Java | No Java | Total |
|---|---:|---:|---:|
| **Python** | 12 | 16 | 28 |
| **No Python** | 23 | 9 | 32 |
| **Total** | 35 | 25 | 60 |

Con $J$ = Java y $T$ = Python: $P(J) = 0.5833$, $P(T) = 0.4667$ y $P(J \cap T) = 0.2$.

| Pregunta | Operación | Cálculo |
|---|---|---|
| ¿Usa Java **o** Python? | $P(J \cup T) = P(J) + P(T) - P(J \cap T)$ | (35 + 28 − 12) / 60 = 0.85 |
| ¿Usa los **dos**? | $P(J \cap T)$ | 12 / 60 = 0.20 |
| ¿Usa **solo** Java? | $P(J \cap \overline{T}) = P(J) - P(J \cap T)$ | 23 / 60 = 0.3833 |
| ¿Usa **solo** Python? | $P(\overline{J} \cap T) = P(T) - P(J \cap T)$ | 16 / 60 = 0.2667 |
| ¿No usa **ninguno**? | $P(\overline{J} \cap \overline{T}) = 1 - P(J \cup T)$ | 9 / 60 = 0.15 |

**Sucesos compatibles e incompatibles.** Dos sucesos son **incompatibles** si no pueden ocurrir juntos: $A \cap B = \varnothing$, así que $P(A \cap B) = 0$. Solo en ese caso la unión es una suma simple:

```math
P(A \cup B) = P(A) + P(B)
```

Java y Python son compatibles, porque 12 personas usan los dos.

## 7. Probabilidad condicionada e independencia

$P(A \mid B)$ es la probabilidad de $A$ **sabiendo que ya ocurrió** $B$. El total deja de ser todo el grupo y pasa a ser solo $B$:

```math
P(A \mid B) = \frac{P(A \cap B)}{P(B)}
```

- De los que usan Java, ¿qué parte usa Python? $P(T \mid J) = 12 / 35 = 0.3429$
- De los que usan Python, ¿qué parte usa Java? $P(J \mid T) = 12 / 28 = 0.4286$

No son iguales. Confundirlas es uno de los errores más comunes: «si llueve hay nubes» no es lo mismo que «si hay nubes llueve».

**Independencia.** Dos sucesos son independientes si uno no cambia la probabilidad del otro. Se comprueba así:

```math
P(A \cap B) = P(A) \cdot P(B)
```

Con Java y Python: $0.5833 \times 0.4667 = 0.2722$, distinto de 0.2. Son **dependientes**.

**Uso práctico.** Dos servidores independientes están disponibles 99 % del tiempo cada uno:

| Sistema | Cálculo | Disponibilidad |
|---|---|---:|
| Necesita los **dos** | $0.99 \times 0.99$ | 98.01 % |
| Basta con **uno** | $1 - 0.01 \times 0.01$ | 99.99 % |

Por eso duplicar un servidor ayuda, y depender de más piezas estorba. El cálculo solo sirve si las fallas son independientes: dos servidores con la misma corriente eléctrica no lo son.

> **Incompatible no es independiente.** Si dos sucesos no pueden ocurrir juntos, saber que uno pasó asegura que el otro no. Eso es dependencia.

## 8. Variables aleatorias y valor esperado

Una **variable aleatoria** asigna un número al resultado de un experimento.

| | Discreta | Continua |
|---|---|---|
| Valores | Se cuentan: 0, 1, 2… | Cualquiera dentro de un intervalo |
| Ejemplo | Errores en un despliegue | Segundos que tarda |
| La probabilidad se lee en | La altura de la barra | El **área** bajo la curva |
| Probabilidad de un valor exacto | Puede ser mayor que 0 | Siempre es 0 |

**Truco para distinguirlas:** toma dos valores posibles. Si todo lo que está en medio también es posible, es continua.

Una **distribución de probabilidad** reúne cada valor con su probabilidad. Las probabilidades suman 1.

**Ejemplo.** Pruebas que fallan en cada compilación:

| $x$ | $P(x)$ | $x \cdot P(x)$ | $x^2 \cdot P(x)$ |
|---:|---:|---:|---:|
| 0 | 0.50 | 0.00 | 0.00 |
| 1 | 0.25 | 0.25 | 0.25 |
| 2 | 0.15 | 0.30 | 0.60 |
| 3 | 0.10 | 0.30 | 0.90 |
| **Suma** | **1.00** | **0.85** | **1.75** |

**Valor esperado.** Es el promedio a la larga:

```math
E(x) = \mu = \sum x \cdot P(x) = 0.85
```

No tiene que ser un valor posible: nunca fallan 0.85 pruebas. Significa que en 100 compilaciones se esperan unas 85 fallas.

**Varianza:**

```math
\sigma^2 = \sum x^2 \cdot P(x) - \mu^2 = 1.75 - 0.85^2 = 1.0275 \qquad\qquad \sigma = 1.01
```

## 9. Distribución binomial

Cuenta los éxitos en un número fijo de intentos. Se usa cuando:

1. Hay $n$ ensayos, y se sabe cuántos desde el principio.
2. Cada uno tiene solo dos resultados: éxito o fracaso.
3. La probabilidad de éxito $p$ no cambia.
4. Los ensayos son independientes.

```math
f(x) = \binom{n}{x} p^x (1 - p)^{n - x} \qquad\qquad \binom{n}{x} = \frac{n!}{x!(n - x)!}
```

- $\binom{n}{x}$: de cuántas formas se acomodan los $x$ éxitos.
- $p^x$: probabilidad de los éxitos.
- $(1 - p)^{n - x}$: probabilidad de los fracasos. La probabilidad de un fracaso es $1 - p$.

«Éxito» es lo que se cuenta, aunque sea algo malo.

**Ejemplo.** Una API falla en 5 % de las peticiones. Se envían 20:

```math
f(0) = (0.95)^{20} = 0.3585
```

```math
f(1) = 20 (0.05)(0.95)^{19} = 0.3774
```

| Pregunta | Cálculo | Resultado |
|---|---|---:|
| ¿Exactamente 2 fallas? | $f(2)$ | 0.1887 |
| ¿Máximo 2? | $f(0) + f(1) + f(2)$ | 0.9245 |
| ¿Por lo menos 1? | $1 - f(0)$ | 0.6415 |

**Media y varianza:**

```math
\mu = np = 20(0.05) = 1 \qquad\qquad \sigma^2 = np(1 - p) = 0.95
```

![A la izquierda, binomial con n = 20 y p = 0.05. A la derecha, Poisson con media 4](imagenes/02-binomial-y-poisson.webp)

## 10. Distribución de Poisson

Cuenta cuántas veces ocurre algo en un **intervalo** de tiempo o de espacio. No hay un número fijo de intentos: solo se conoce el promedio.

Condiciones:

- La probabilidad de que ocurra es la misma en dos intervalos de igual tamaño.
- Lo que pasa en un intervalo no afecta a los demás.

```math
f(x) = \frac{\mu^x e^{-\mu}}{x!} \qquad\qquad e \approx 2.71828
```

$\mu$ es el promedio de ocurrencias **en ese intervalo**.

**Ejemplo.** Un servicio recibe 4 solicitudes por minuto en promedio:

```math
f(2) = \frac{4^2 e^{-4}}{2!} = 0.1465
```

| Pregunta | Cálculo | Resultado |
|---|---|---:|
| ¿Ninguna en un minuto? | $f(0) = e^{-4}$ | 0.0183 |
| ¿Máximo 2? | $f(0) + f(1) + f(2)$ | 0.2381 |
| ¿Más de 6? | $1 - P(x \leq 6)$ | 0.1107 |

> **Ajusta la media al intervalo.** Para 30 segundos el promedio es 2, no 4. La probabilidad de no recibir ninguna sube a $e^{-2} = 0.1353$.

En Poisson la media y la varianza son iguales. Aquí $\sigma^2 = 4$ y $\sigma = 2$.

## 11. Distribución uniforme

Es continua: todos los valores entre $a$ y $b$ son igual de probables. Su gráfica es un rectángulo de área 1.

```math
f(x) = \frac{1}{b - a} \quad \text{si } a \leq x \leq b, \qquad f(x) = 0 \quad \text{en otro caso}
```

La probabilidad es el área: base por altura.

**Ejemplo.** Un respaldo empieza en cualquier momento de una ventana de 40 minutos. La altura es $1 / 40 = 0.025$.

```math
P(10 \leq x \leq 25) = (25 - 10)(0.025) = 0.375
```

```math
\mu = \frac{a + b}{2} = 20 \qquad\qquad \sigma = \sqrt{\frac{(b - a)^2}{12}} = 11.55
```

![Rectángulo de la distribución uniforme con el área de 10 a 25, y curva normal con el área de 180 a 215](imagenes/03-uniforme-y-normal.webp)

> **$f(x)$ no es una probabilidad.** Es una densidad, y puede ser mayor que 1. Con una ventana de 0.5 minutos la altura es 2, y el área sigue siendo 1.

## 12. Distribución normal

Describe datos que se juntan alrededor de un centro y se vuelven raros al alejarse, como estaturas o errores de medición. Su curva tiene forma de campana.

- Es simétrica. La media, la mediana y la moda son iguales.
- $\mu$ la mueve a los lados y $\sigma$ la hace más ancha.
- Nunca toca el eje, y su área total es 1.

![Campana normal con 68.27 % de los datos a una desviación, 95.45 % a dos y 99.73 % a tres](imagenes/04-regla-empirica.webp)

**Normal estándar.** Su área no se calcula con una fórmula sencilla. Por eso cualquier normal se convierte a una sola, con media 0 y desviación 1, que está en tablas:

```math
z = \frac{x - \mu}{\sigma}
```

$z$ dice a cuántas desviaciones está un valor de la media. Si es negativo, está por debajo.

**Tabla acumulada.** Da el área a la **izquierda** de $z$:

| $z$ | $P(Z \leq z)$ | | $z$ | $P(Z \leq z)$ |
|---:|---:|---|---:|---:|
| 0.00 | 0.5000 | | 1.50 | 0.9332 |
| 0.50 | 0.6915 | | 1.645 | 0.9500 |
| 0.60 | 0.7257 | | 1.96 | 0.9750 |
| 0.80 | 0.7881 | | 2.00 | 0.9772 |
| 1.00 | 0.8413 | | 2.576 | 0.9950 |
| 1.20 | 0.8849 | | 3.00 | 0.9987 |

Para un $z$ negativo se usa la simetría: $P(Z \leq -0.80) = 1 - 0.7881 = 0.2119$.

**Los tres casos.** El tiempo de carga de una página es normal, con $\mu = 200$ ms y $\sigma = 25$ ms:

| Pregunta | $z$ | Cálculo | Resultado |
|---|---|---|---:|
| ¿Menos de 230? | 1.20 | Se lee directo | 0.8849 |
| ¿Más de 250? | 2.00 | $1 - 0.9772$ | 0.0228 |
| ¿Entre 180 y 215? | −0.80 y 0.60 | $0.7257 - 0.2119$ | 0.5138 |

**Al revés: de la probabilidad al valor.** ¿Qué tiempo no superan 95 % de las cargas? El área 0.95 corresponde a $z = 1.645$:

```math
x = \mu + z \sigma = 200 + 1.645(25) = 241.1 \text{ ms}
```

Ese valor es el **percentil 95**, muy usado para medir servicios.

> **Haz siempre un dibujo.** Marca la media, el valor y el área que buscas. Si el área se ve menor que la mitad y te dio 0.88, falta restarla de 1.

## 13. Qué distribución usar

```mermaid
flowchart TD
    A{¿Se cuenta o se mide?} -->|Se cuenta| B{¿Hay un número fijo de intentos?}
    A -->|Se mide| C{¿Todos los valores son igual de probables?}
    B -->|Sí| D[Binomial<br/>n y p]
    B -->|No, solo un promedio por intervalo| E[Poisson<br/>μ]
    C -->|Sí| F[Uniforme<br/>a y b]
    C -->|No, se juntan en el centro| G[Normal<br/>μ y σ]
```

El diagrama solo cubre las cuatro de esta unidad. Los tiempos de respuesta reales, por ejemplo, suelen tener una cola larga a la derecha y la normal no siempre los describe bien.

**Relación útil.** Una binomial con $n$ grande y $p$ pequeña se parece a una Poisson con $\mu = np$.

## 14. Los cálculos en Python

`scipy.stats` tiene todas estas distribuciones. En las discretas, `pmf` da la probabilidad de un valor exacto. En todas, `cdf` da la acumulada, igual que las tablas.

```python
from math import comb, perm
from scipy.stats import binom, poisson, uniform, norm

print("Combinaciones:", comb(8, 3), " Permutaciones:", perm(8, 3))

print("Binomial, exactamente 2:", round(binom.pmf(2, n=20, p=0.05), 4))
print("Binomial, máximo 2:", round(binom.cdf(2, n=20, p=0.05), 4))
print("Poisson, más de 6:", round(1 - poisson.cdf(6, mu=4), 4))
print("Uniforme, de 10 a 25:", round(uniform.cdf(25, 0, 40) - uniform.cdf(10, 0, 40), 4))

print("Normal, menos de 230:", round(norm.cdf(230, loc=200, scale=25), 4))
print("Normal, percentil 95:", round(norm.ppf(0.95, loc=200, scale=25), 1))
```

```text
Combinaciones: 56  Permutaciones: 336
Binomial, exactamente 2: 0.1887
Binomial, máximo 2: 0.9245
Poisson, más de 6: 0.1107
Uniforme, de 10 a 25: 0.375
Normal, menos de 230: 0.8849
Normal, percentil 95: 241.1
```

El último decimal puede cambiar entre la tabla y el programa. Entre 180 y 215 la tabla da 0.5138 y SciPy 0.5139, porque la tabla redondea cada área antes de restar.

## 15. Preguntas de repaso

**1.** ¿Cuándo $P(A \cup B)$ es igual a $P(A) + P(B)$?

<details>
<summary>Ver respuesta</summary>

Solo cuando son incompatibles. Si pueden ocurrir juntos, hay que restar la intersección para no contarla dos veces.

</details>

**2.** ¿Combinación o permutación? a) Elegir 5 cartas de una baraja. b) Los tres primeros lugares de una carrera.

<details>
<summary>Ver respuesta</summary>

a) Combinación: la mano es la misma en cualquier orden. b) Permutación: no es igual llegar primero que tercero.

</details>

**3.** En una distribución continua, ¿por qué $P(x \leq 5)$ y $P(x \lt 5)$ son iguales?

<details>
<summary>Ver respuesta</summary>

Porque la probabilidad de un valor exacto es 0: una línea no tiene área. En una discreta sí son diferentes.

</details>

**4.** Una moneda cayó cinco veces en águila. ¿Qué probabilidad hay de que la sexta también?

<details>
<summary>Ver respuesta</summary>

0.5, si la moneda es justa. Los lanzamientos son independientes y no guardan memoria. Lo poco probable era obtener las seis seguidas **antes** de empezar: $0.5^6 = 0.0156$.

</details>

**5.** ¿Por qué no se usa la binomial para contar las visitas a un sitio en una hora?

<details>
<summary>Ver respuesta</summary>

Porque no hay un número fijo de intentos ni una probabilidad de éxito en cada uno. Solo se conoce el promedio por hora, que es el caso de Poisson.

</details>

## 16. Ejercicios resueltos

**1.** De 100 equipos, 40 necesitan más memoria, 30 un disco nuevo y 10 las dos cosas. ¿Qué probabilidad hay de que un equipo al azar no necesite nada?

<details>
<summary>Ver solución</summary>

$P(M \cup D) = 0.40 + 0.30 - 0.10 = 0.60$

$P(\text{nada}) = 1 - 0.60 = 0.40$

</details>

**2.** Con los datos anteriores: si un equipo necesita disco, ¿qué probabilidad hay de que también necesite memoria? ¿Son independientes?

<details>
<summary>Ver solución</summary>

$P(M \mid D) = \dfrac{0.10}{0.30} = 0.3333$

No son independientes: $0.40 \times 0.30 = 0.12$, distinto de 0.10.

</details>

**3.** Un examen tiene 10 preguntas con 4 opciones cada una. Si se contesta al azar, ¿qué probabilidad hay de acertar exactamente 3? ¿Cuántos aciertos se esperan?

<details>
<summary>Ver solución</summary>

Binomial con $n = 10$ y $p = 0.25$:

$f(3) = \binom{10}{3} (0.25)^3 (0.75)^7 = 120(0.015625)(0.133484) = 0.2503$

Se esperan $np = 2.5$ aciertos.

</details>

**4.** Un foro recibe 6 mensajes por hora. ¿Qué probabilidad hay de recibir exactamente 1 en 20 minutos?

<details>
<summary>Ver solución</summary>

Veinte minutos son un tercio de hora, así que $\mu = 2$:

$f(1) = \dfrac{2^1 e^{-2}}{1!} = 0.2707$

</details>

**5.** La duración de una batería es normal, con media de 10 horas y desviación de 1.5. ¿Qué parte dura más de 13? ¿Y entre 8.5 y 11.5?

<details>
<summary>Ver solución</summary>

- $z = (13 - 10) / 1.5 = 2$, y $1 - 0.9772 = 0.0228$. Dura más de 13 horas 2.28 %.
- 8.5 y 11.5 están a una desviación de la media: 0.8413 − 0.1587 = 0.6826, que coincide con la regla de 68 %.

</details>

## 17. Para profundizar

- [Estadística con SciPy](https://docs.scipy.org/doc/scipy/reference/stats.html), documentación oficial
- [Conjuntos en Python](https://docs.python.org/es/3/tutorial/datastructures.html#sets), documentación oficial
- [Distribuciones de probabilidad](https://www.itl.nist.gov/div898/handbook/eda/section3/eda36.htm), manual de estadística del NIST
- [Unidad 1: estadística descriptiva](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [Unidad 3: estimación y regresión](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
