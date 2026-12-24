# Unidad 1 — Geometría y trigonometría

Medir figuras, cuerpos y ángulos. La segunda mitad resuelve triángulos: con unos pocos datos se obtienen los demás, algo que se usa para calcular alturas, distancias y giros en pantalla.

## Tabla de Contenidos

1. [Perímetro, área y volumen](#1-perímetro-área-y-volumen)
2. [Perímetros y áreas de figuras](#2-perímetros-y-áreas-de-figuras)
3. [Áreas de triángulos](#3-áreas-de-triángulos)
4. [Polígonos regulares](#4-polígonos-regulares)
5. [Volumen y área superficial](#5-volumen-y-área-superficial)
6. [Ángulos](#6-ángulos)
7. [Ángulos entre rectas](#7-ángulos-entre-rectas)
8. [Grados y radianes](#8-grados-y-radianes)
9. [Tipos de triángulos](#9-tipos-de-triángulos)
10. [Teorema de Pitágoras](#10-teorema-de-pitágoras)
11. [Funciones trigonométricas](#11-funciones-trigonométricas)
12. [El círculo unitario](#12-el-círculo-unitario)
13. [Ley de senos y ley de cosenos](#13-ley-de-senos-y-ley-de-cosenos)
14. [Identidades trigonométricas](#14-identidades-trigonométricas)
15. [Trigonometría en Python](#15-trigonometría-en-python)
16. [Preguntas de repaso](#16-preguntas-de-repaso)
17. [Ejercicios resueltos](#17-ejercicios-resueltos)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Perímetro, área y volumen

| Medida | Qué mide | Unidades | Ejemplo |
|---|---|---|---|
| **Perímetro** | El contorno | m, cm | Cinta para rodear una caja |
| **Área** | La superficie | m², cm² | Pintura para una pared |
| **Volumen** | El espacio que ocupa un cuerpo | m³, cm³ | Agua que cabe en un tanque |

**Antes de calcular, usa la misma unidad.** Un rectángulo de 2.5 m por 40 cm mide 250 × 40 = 10 000 cm², o 2.5 × 0.4 = 1 m². Multiplicar 2.5 × 40 no significa nada.

> **Las unidades cuadradas y cúbicas no se convierten igual.** 1 m son 100 cm, pero 1 m² son $100^2$ = 10 000 cm² y 1 m³ son $100^3$ = 1 000 000 cm³. Para capacidad: 1 dm³ es 1 litro y 1 m³ son 1000 litros.

## 2. Perímetros y áreas de figuras

El perímetro siempre es la suma de los lados. Para el área:

![Ocho figuras con sus medidas y su fórmula de área](imagenes/01-areas.webp)

| Figura | Perímetro | Área | Ejemplo de área |
|---|:---:|:---:|---|
| Cuadrado de lado $l$ | $4l$ | $l^2$ | $l = 5$: 25 |
| Cuadrado de diagonal $d$ | $2\sqrt{2} \cdot d$ | $d^2 / 2$ | $d = 8$: 32 |
| Rectángulo | $2(b + h)$ | $bh$ | 6 × 4 = 24 |
| Paralelogramo | $2(b + c)$ | $bh$ | 9 × 4 = 36 |
| Trapecio | $B + b + c + d$ | $(B + b)h / 2$ | (14 + 8) × 5 / 2 = 55 |
| Rombo | $4l$ | $D \cdot d / 2$ | 24 × 10 / 2 = 120 |
| Círculo | $2\pi r$ | $\pi r^2$ | $r = 6$: 113.10 |
| Sector circular | $2r + \text{arco}$ | $\frac{\alpha}{360} \pi r^2$ | $r = 6$, 60°: 18.85 |
| Corona circular | $2\pi(R + r)$ | $\pi(R^2 - r^2)$ | $R = 10$, $r = 6$: 201.06 |

**La altura no es el lado inclinado.** Es la distancia perpendicular a la base. En el paralelogramo y el trapecio casi nunca coinciden.

**Partes del círculo:**

| Parte | Qué es |
|---|---|
| **Centro** | Punto que está a la misma distancia de todo el borde |
| **Radio**, $r$ | Del centro al borde |
| **Diámetro**, $2r$ | De borde a borde, pasando por el centro |
| **Circunferencia** | El borde. El círculo es lo que hay dentro |
| **Arco** | Una parte del borde. Mide $\frac{\alpha}{360} \cdot 2\pi r$ |
| **Sector** | La «rebanada» entre dos radios |

Un semicírculo es un sector de 180° y un cuadrante, uno de 90°.

**Figuras compuestas.** Se separan en figuras conocidas y se suman, o se restan los huecos. Una cancha con dos semicírculos en los extremos es un rectángulo más un círculo completo.

## 3. Áreas de triángulos

La fórmula depende de lo que se conoce:

| Se conoce | Área | Ejemplo |
|---|:---:|---|
| Base y altura | $\dfrac{bh}{2}$ | 8 y 5: 20 |
| Los dos catetos | $\dfrac{c_1 \cdot c_2}{2}$ | 6 y 8: 24 |
| Dos lados y el ángulo entre ellos | $\dfrac{ab \cdot \sin \alpha}{2}$ | 6, 10 y 30°: 15 |
| Los tres lados | $\sqrt{s(s - a)(s - b)(s - c)}$ | 7, 8 y 9: 26.83 |
| Equilátero, con su lado | $\dfrac{\sqrt{3}}{4} L^2$ | 6: 15.59 |
| Equilátero, con su altura | $\dfrac{\sqrt{3}}{3} h^2$ | 5.196: 15.59 |

**Fórmula de Herón.** $s$ es el **semiperímetro**, la mitad del perímetro. Con lados 7, 8 y 9:

```math
s = \frac{7 + 8 + 9}{2} = 12 \qquad\qquad A = \sqrt{12(5)(4)(3)} = \sqrt{720} = 26.83
```

## 4. Polígonos regulares

Todos sus lados y ángulos son iguales. La **apotema** $a$ va del centro a la mitad de un lado. Con $n$ lados de medida $L$:

```math
P = nL \qquad\qquad A = \frac{P \cdot a}{2}
```

Si falta la apotema o el lado, se obtiene con el triángulo rectángulo que se forma desde el centro:

```math
\theta = \frac{180}{n} \qquad\qquad a = \frac{L}{2 \cdot \tan \theta} \qquad\qquad L = 2a \cdot \tan \theta
```

**Ejemplo.** Hexágono de lado 4: $\theta = 180 / 6 = 30$ grados.

```math
a = \frac{4}{2 \cdot \tan 30^\circ} = 3.464 \qquad\qquad A = \frac{24(3.464)}{2} = 41.57
```

## 5. Volumen y área superficial

El **área superficial** es la suma de todas las caras.

| Cuerpo | Área superficial | Volumen |
|---|:---:|:---:|
| Cubo de arista $a$ | $6a^2$ | $a^3$ |
| Prisma recto | $P_{base} \cdot h + 2A_{base}$ | $A_{base} \cdot h$ |
| Pirámide regular | $\dfrac{P_{base} \cdot a_l}{2} + A_{base}$ | $\dfrac{A_{base} \cdot h}{3}$ |
| Cilindro | $2\pi r(h + r)$ | $\pi r^2 h$ |
| Cono | $\pi r g + \pi r^2$ | $\dfrac{\pi r^2 h}{3}$ |
| Esfera | $4\pi r^2$ | $\dfrac{4}{3} \pi r^3$ |

$a_l$ es la **apotema lateral** de la pirámide y $g$ la **generatriz** del cono: las dos se miden sobre la cara inclinada, no hacia arriba.

**Patrón:** los cuerpos que terminan en punta ocupan **un tercio** del que tiene la misma base y altura.

**Ejemplo.** Cono de radio 3 y altura 4. Primero la generatriz, con Pitágoras: $g = \sqrt{3^2 + 4^2} = 5$.

```math
A = \pi(3)(5) + \pi(3)^2 = 75.40 \qquad\qquad V = \frac{\pi(3)^2(4)}{3} = 37.70
```

## 6. Ángulos

**Según su medida:**

| Ángulo | Medida |
|---|---|
| Nulo | 0° |
| Agudo | Entre 0° y 90° |
| Recto | 90° |
| Obtuso | Entre 90° y 180° |
| Llano | 180° |
| Cóncavo | Entre 180° y 360° |
| Completo | 360° |

Un ángulo **convexo** mide menos de 180°, así que los agudos, rectos y obtusos lo son.

**Según su relación con otro:**

| Relación | Condición | Ejemplo |
|---|---|---|
| **Complementarios** | Suman 90° | 35° y 55° |
| **Suplementarios** | Suman 180° | 110° y 70° |
| **Conjugados** | Suman 360° | 290° y 70° |
| **Consecutivos** | Comparten el vértice y un lado | |
| **Adyacentes** | Son consecutivos y forman una línea recta, así que suman 180° | |
| **Opuestos por el vértice** | Se forman al cruzar dos rectas y son **iguales** | |

## 7. Ángulos entre rectas

Cuando una recta cruza dos paralelas se forman ocho ángulos, pero solo hay dos medidas distintas:

![Dos rectas paralelas cortadas por otra, con los ángulos numerados del 1 al 8 en dos colores](imagenes/02-paralelas-y-transversal.webp)

| Nombre | Parejas | Relación |
|---|---|---|
| Opuestos por el vértice | 1 y 3, 2 y 4, 5 y 7, 6 y 8 | Iguales |
| Correspondientes | 1 y 5, 2 y 6, 3 y 7, 4 y 8 | Iguales |
| Alternos internos | 3 y 5, 4 y 6 | Iguales |
| Alternos externos | 1 y 7, 2 y 8 | Iguales |
| Un ángulo de cada color | 1 y 2, 4 y 5… | Suman 180° |

Si el ángulo 1 mide 65°, también miden 65° el 3, el 5 y el 7. Los demás miden 115°.

**Ángulos con lados paralelos o perpendiculares.** Dos ángulos cuyos lados son paralelos entre sí, o perpendiculares entre sí, son iguales si ambos son agudos u obtusos, y suplementarios si uno es agudo y el otro obtuso.

## 8. Grados y radianes

**Grados, minutos y segundos.** Una vuelta son 360°, un grado son 60 minutos (′) y un minuto son 60 segundos (″).

```math
35^\circ 15' 36'' = 35 + \frac{15}{60} + \frac{36}{3600} = 35.26^\circ
```

De vuelta: los decimales por 60 dan los minutos, y los decimales de esos minutos por 60 dan los segundos. $0.26 \times 60 = 15.6$ minutos, y $0.6 \times 60 = 36$ segundos.

**Radianes.** Un radián es el ángulo que abarca un arco del mismo largo que el radio. Una vuelta son $2\pi$ radianes, por eso $180^\circ = \pi$.

```math
\text{radianes} = \text{grados} \cdot \frac{\pi}{180} \qquad\qquad \text{grados} = \text{radianes} \cdot \frac{180}{\pi}
```

| Grados | 30° | 45° | 60° | 90° | 150° | 180° | 270° | 360° |
|---|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|
| Radianes | $\pi/6$ | $\pi/4$ | $\pi/3$ | $\pi/2$ | $5\pi/6$ | $\pi$ | $3\pi/2$ | $2\pi$ |

Un radián equivale a 57.296°.

## 9. Tipos de triángulos

Los tres ángulos de cualquier triángulo suman **180°**.

| Por sus lados | | Por sus ángulos | |
|---|---|---|---|
| **Equilátero** | Tres iguales, y cada ángulo de 60° | **Acutángulo** | Los tres son agudos |
| **Isósceles** | Dos iguales, y dos ángulos iguales | **Rectángulo** | Uno es de 90° |
| **Escaleno** | Todos distintos | **Obtusángulo** | Uno es obtuso |

Las dos clasificaciones se combinan: un triángulo puede ser isósceles y rectángulo, con ángulos de 45°, 45° y 90°.

**Desigualdad del triángulo.** Cada lado mide menos que la suma de los otros dos. Con 2, 3 y 8 no se puede formar un triángulo.

## 10. Teorema de Pitágoras

Solo vale en triángulos **rectángulos**. La **hipotenusa** $c$ es el lado opuesto al ángulo recto, y siempre es el más largo:

```math
c^2 = a^2 + b^2 \qquad\qquad a = \sqrt{c^2 - b^2} \qquad\qquad b = \sqrt{c^2 - a^2}
```

**Ejemplo.** Una escalera de 5 m se apoya en una pared, con la base a 1.4 m. La escalera es la hipotenusa:

```math
h = \sqrt{5^2 - 1.4^2} = \sqrt{23.04} = 4.8 \text{ m}
```

> **Para buscar un cateto se resta, no se suma.** Si el resultado es mayor que la hipotenusa, algo salió mal.

## 11. Funciones trigonométricas

Relacionan un ángulo agudo de un triángulo rectángulo con sus lados:

![Triángulo rectángulo con el ángulo alfa, el cateto opuesto, el adyacente y la hipotenusa](imagenes/03-triangulo-rectangulo.webp)

| Función | Definición | Su recíproca | Definición |
|---|:---:|---|:---:|
| **Seno** | opuesto / hipotenusa | **Cosecante** | hipotenusa / opuesto |
| **Coseno** | adyacente / hipotenusa | **Secante** | hipotenusa / adyacente |
| **Tangente** | opuesto / adyacente | **Cotangente** | adyacente / opuesto |

Opuesto y adyacente dependen del ángulo que se use. Desde el otro ángulo agudo se intercambian.

**Cuál usar:**

1. Marca el lado que conoces y el que buscas.
2. Elige la función que tenga esos dos.
3. Despeja. Si buscas el ángulo, usa la función inversa: $\sin^{-1}$, $\cos^{-1}$ o $\tan^{-1}$.

**Ejemplo 1.** A 20 m de un edificio, la punta se ve con un ángulo de 35°. Se conoce el adyacente y se busca el opuesto:

```math
\tan 35^\circ = \frac{h}{20} \quad \Rightarrow \quad h = 20 \cdot \tan 35^\circ = 14.0 \text{ m}
```

Si el ángulo se midió desde los ojos, falta sumar esa altura.

**Ejemplo 2.** Una rampa sube 1 m en 12 m de recorrido. Su ángulo es $\sin^{-1}(1/12) = 4.78$ grados.

## 12. El círculo unitario

El triángulo rectángulo solo sirve para ángulos de 0° a 90°. Para los demás se usa un círculo de radio 1: el punto a un ángulo $\theta$ tiene coordenadas $(\cos \theta, \sin \theta)$.

![Círculo de radio 1 con los ángulos cada 30 grados y el seno y el coseno de 30 grados](imagenes/04-circulo-unitario.webp)

Por eso el seno y el coseno siempre están entre −1 y 1, y se repiten cada 360°. También explica los signos en cada cuadrante.

| Ángulo | 0° | 30° | 45° | 60° | 90° |
|---|:---:|:---:|:---:|:---:|:---:|
| Seno | 0 | $1/2$ | $\sqrt{2}/2$ | $\sqrt{3}/2$ | 1 |
| Coseno | 1 | $\sqrt{3}/2$ | $\sqrt{2}/2$ | $1/2$ | 0 |
| Tangente | 0 | $\sqrt{3}/3$ | 1 | $\sqrt{3}$ | No existe |

El coseno es el seno leído al revés, porque $\cos \theta = \sin(90^\circ - \theta)$. La tangente de 90° no existe: habría que dividir entre cero.

## 13. Ley de senos y ley de cosenos

Resuelven **cualquier** triángulo. Cada lado lleva la letra del ángulo que tiene enfrente: el lado $a$ es opuesto al ángulo $A$.

**Ley de senos:**

```math
\frac{a}{\sin A} = \frac{b}{\sin B} = \frac{c}{\sin C}
```

**Ley de cosenos:**

```math
a^2 = b^2 + c^2 - 2bc \cdot \cos A
```

```math
\cos A = \frac{b^2 + c^2 - a^2}{2bc}
```

| Se conoce | Usa |
|---|---|
| Dos ángulos y un lado | Senos |
| Dos lados y el ángulo **entre** ellos | Cosenos |
| Los tres lados | Cosenos, despejando el ángulo |
| Dos lados y un ángulo que **no** está entre ellos | Senos, con cuidado |

**Ejemplo con senos.** $A = 40^\circ$, $B = 65^\circ$ y $a = 12$:

```math
b = \frac{12 \cdot \sin 65^\circ}{\sin 40^\circ} = 16.92 \qquad\qquad C = 180^\circ - 40^\circ - 65^\circ = 75^\circ
```

**Ejemplo con cosenos.** $b = 8$, $c = 11$ y $A = 37^\circ$:

```math
a = \sqrt{8^2 + 11^2 - 2(8)(11) \cdot \cos 37^\circ} = \sqrt{44.44} = 6.67
```

Si $A = 90^\circ$, el coseno vale 0 y la ley de cosenos se convierte en Pitágoras.

> **Caso ambiguo.** Con dos lados y un ángulo que no está entre ellos puede haber dos triángulos, uno o ninguno. La calculadora solo da el ángulo agudo. El otro posible es 180° menos ese valor, y hay que revisar si cabe.

## 14. Identidades trigonométricas

Son igualdades que se cumplen para todos los ángulos donde existen las funciones. Sirven para simplificar.

| Recíprocas | Cocientes | Pitagóricas |
|:---:|:---:|:---:|
| $\csc \alpha = \dfrac{1}{\sin \alpha}$ | $\tan \alpha = \dfrac{\sin \alpha}{\cos \alpha}$ | $\sin^2 \alpha + \cos^2 \alpha = 1$ |
| $\sec \alpha = \dfrac{1}{\cos \alpha}$ | $\cot \alpha = \dfrac{\cos \alpha}{\sin \alpha}$ | $\tan^2 \alpha + 1 = \sec^2 \alpha$ |
| $\cot \alpha = \dfrac{1}{\tan \alpha}$ | | $1 + \cot^2 \alpha = \csc^2 \alpha$ |

$\sin^2 \alpha$ significa $(\sin \alpha)^2$: primero el seno y luego el cuadrado.

**De dónde salen.** La primera pitagórica es el teorema de Pitágoras en el círculo unitario. Las otras dos se obtienen al dividirla entre $\cos^2 \alpha$ y entre $\sin^2 \alpha$.

**Ejemplo.** Simplificar $\tan \alpha \cdot \csc \alpha$. Conviene pasar todo a senos y cosenos:

```math
\tan \alpha \cdot \csc \alpha = \frac{\sin \alpha}{\cos \alpha} \cdot \frac{1}{\sin \alpha} = \frac{1}{\cos \alpha} = \sec \alpha
```

> **$\sin^{-1} x$ no es $1 / \sin x$.** El primero es la función inversa, que devuelve un ángulo. El segundo es la cosecante.

## 15. Trigonometría en Python

`math` trabaja en **radianes**, igual que JavaScript y Java. Es el error más común al programar con ángulos:

```python
import math

print("Mal:", round(math.sin(30), 3))
print("Bien:", round(math.sin(math.radians(30)), 3))

# Altura del edificio
print("Altura:", round(20 * math.tan(math.radians(35)), 2))

# Ángulo de la rampa
print("Rampa:", round(math.degrees(math.asin(1 / 12)), 2))

# Punto a 60 grados en un círculo de radio 100 con centro en (300, 200)
angulo = math.radians(60)
x = 300 + 100 * math.cos(angulo)
y = 200 + 100 * math.sin(angulo)
print("Punto:", round(x, 1), round(y, 1))
```

```text
Mal: -0.988
Bien: 0.5
Altura: 14.0
Rampa: 4.78
Punto: 350.0 286.6
```

El último cálculo coloca los números de un reloj o las opciones de un menú circular. En una pantalla el eje y crece hacia **abajo**, así que los ángulos avanzan en el sentido de las manecillas.

## 16. Preguntas de repaso

**1.** Si se duplica el lado de un cuadrado, ¿qué pasa con su perímetro y con su área?

<details>
<summary>Ver respuesta</summary>

El perímetro se duplica y el área se multiplica por 4. En un cubo, el volumen se multiplicaría por 8.

</details>

**2.** ¿Puede un triángulo tener dos ángulos obtusos?

<details>
<summary>Ver respuesta</summary>

No. Dos ángulos mayores de 90° ya suman más de 180°, que es el total de los tres.

</details>

**3.** ¿Cómo saber si un triángulo de lados 9, 12 y 15 es rectángulo?

<details>
<summary>Ver respuesta</summary>

Se comprueba Pitágoras con el lado mayor como hipotenusa: $81 + 144 = 225 = 15^2$. Sí lo es.

</details>

**4.** ¿Por qué el seno de un ángulo agudo nunca llega a 1?

<details>
<summary>Ver respuesta</summary>

Porque es el cateto opuesto entre la hipotenusa, y la hipotenusa siempre es más larga. Vale 1 solo a 90°, donde ya no hay triángulo.

</details>

**5.** Un programa calcula `Math.cos(180)` y obtiene −0.598 en lugar de −1. ¿Qué pasó?

<details>
<summary>Ver respuesta</summary>

Tomó 180 como radianes. Falta convertir: `Math.cos(180 * Math.PI / 180)`.

</details>

## 17. Ejercicios resueltos

**1.** Un tanque cilíndrico mide 1.2 m de diámetro y 1.5 m de alto. ¿Cuántos litros caben?

<details>
<summary>Ver solución</summary>

El radio es 0.6 m:

```math
V = \pi (0.6)^2 (1.5) = 1.696 \text{ m}^3 = 1696 \text{ litros}
```

</details>

**2.** Una pantalla de 24 pulgadas en diagonal tiene proporción 16:9. ¿Cuánto mide de ancho y de alto?

<details>
<summary>Ver solución</summary>

El ancho es $16k$ y el alto $9k$:

$(16k)^2 + (9k)^2 = 24^2 \quad \Rightarrow \quad k = \dfrac{24}{\sqrt{337}} = 1.3074$

Ancho: 20.92 pulgadas. Alto: 11.77 pulgadas.

</details>

**3.** Dos lados de un terreno miden 7 y 10 m, y forman un ángulo de 48°. Calcula el tercer lado y el área.

<details>
<summary>Ver solución</summary>

```math
c = \sqrt{7^2 + 10^2 - 2(7)(10) \cdot \cos 48^\circ} = 7.44 \text{ m} \qquad A = \frac{7(10) \cdot \sin 48^\circ}{2} = 26.01 \text{ m}^2
```

</details>

**4.** Encuentra el ángulo mayor de un triángulo de lados 5, 7 y 9.

<details>
<summary>Ver solución</summary>

El mayor está frente al lado de 9:

```math
\cos C = \frac{5^2 + 7^2 - 9^2}{2(5)(7)} = \frac{-7}{70} = -0.1 \quad \Rightarrow \quad C = 95.74^\circ
```

El coseno negativo indica que es obtuso.

</details>

**5.** Simplifica $\cot \alpha \cdot \sin \alpha$ y $(1 - \cos^2 \alpha) \cdot \csc \alpha$.

<details>
<summary>Ver solución</summary>

$\cot \alpha \cdot \sin \alpha = \dfrac{\cos \alpha}{\sin \alpha} \cdot \sin \alpha = \cos \alpha$

$(1 - \cos^2 \alpha) \cdot \csc \alpha = \sin^2 \alpha \cdot \dfrac{1}{\sin \alpha} = \sin \alpha$

</details>

## 18. Para profundizar

- [Módulo `math`](https://docs.python.org/es/3/library/math.html), documentación de Python
- [`Math.sin()` en JavaScript](https://developer.mozilla.org/es/docs/Web/JavaScript/Reference/Global_Objects/Math/sin), MDN
- [Precálculo](https://openstax.org/details/books/prec%C3%A1lculo-2ed), libro gratuito de OpenStax
- [Unidad 2: geometría analítica](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [Formulario de la materia](../Guia%20de%20estudio%20-%20Formulario.md)
