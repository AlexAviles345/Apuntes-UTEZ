# Unidad 1 — Fundamentos de electricidad y circuitos

Un dispositivo de IoT empieza en un circuito: un sensor que necesita cierto voltaje, un LED que no debe recibir demasiada corriente, un pin que solo entrega unos cuantos miliamperes. Esta unidad reúne las leyes que permiten calcular esos valores antes de conectar nada.

## Tabla de Contenidos

1. [Magnitudes y unidades](#1-magnitudes-y-unidades)
2. [Ley de Ohm](#2-ley-de-ohm)
3. [Potencia eléctrica](#3-potencia-eléctrica)
4. [Circuito en serie](#4-circuito-en-serie)
5. [Circuito en paralelo](#5-circuito-en-paralelo)
6. [Leyes de Kirchhoff](#6-leyes-de-kirchhoff)
7. [Método de mallas](#7-método-de-mallas)
8. [Método de nodos](#8-método-de-nodos)
9. [Ondas periódicas](#9-ondas-periódicas)
10. [Medir con el multímetro](#10-medir-con-el-multímetro)
11. [Aplicación: el resistor de un LED](#11-aplicación-el-resistor-de-un-led)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Magnitudes y unidades

| Magnitud | Símbolo | Unidad | Qué significa |
|---|---|---|---|
| Voltaje o tensión | V | volt (V) | La diferencia de potencial que empuja la corriente entre dos puntos |
| Corriente | I | ampere (A) | Cuánta carga pasa por un punto cada segundo |
| Resistencia | R | ohm (Ω) | Qué tanto se opone un material al paso de la corriente |
| Potencia | P | watt (W) | Cuánta energía se usa cada segundo |

Una comparación útil es una tubería: el voltaje es la presión, la corriente es el caudal y la resistencia es lo angosto del tubo.

**Prefijos que aparecen todo el tiempo**

| Prefijo | Factor | Ejemplo |
|---|---|---|
| mega (M) | × 1 000 000 | 1 MΩ = 1 000 000 Ω |
| kilo (k) | × 1 000 | 4.7 kΩ = 4 700 Ω |
| mili (m) | ÷ 1 000 | 20 mA = 0.020 A |
| micro (µ) | ÷ 1 000 000 | 95 µA = 0.000095 A |

> [!IMPORTANT]
> Las fórmulas de esta unidad usan volts, amperes y ohms. Convierte los prefijos **antes** de sustituir.

---

## 2. Ley de Ohm

La corriente es proporcional al voltaje e inversamente proporcional a la resistencia:

```math
V = I \cdot R \qquad I = \frac{V}{R} \qquad R = \frac{V}{I}
```

| Si… | y la resistencia no cambia, entonces… |
|---|---|
| duplicas el voltaje | la corriente se duplica |

| Si… | y el voltaje no cambia, entonces… |
|---|---|
| duplicas la resistencia | la corriente baja a la mitad |

**Ejemplo.** ¿Qué corriente pasa por un resistor de 220 Ω conectado a 3.3 V?

```math
I = \frac{3.3\ \text{V}}{220\ \Omega} = 0.015\ \text{A} = 15\ \text{mA}
```

---

## 3. Potencia eléctrica

```math
P = V \cdot I \qquad P = I^2 \cdot R \qquad P = \frac{V^2}{R}
```

Las tres son la misma fórmula combinada con la ley de Ohm. Se elige la que use los datos que ya tienes.

La potencia de un resistor se convierte en calor. Cada resistor tiene un límite, y los más comunes en prácticas son de ¼ W (0.25 W).

**Ejemplo.** Un resistor de 100 Ω conectado directo a una batería de 9 V:

```math
P = \frac{9^2}{100} = 0.81\ \text{W}
```

Son más de tres veces el límite de un resistor de ¼ W: se calienta y se daña, aunque el circuito esté bien conectado.

---

## 4. Circuito en serie

Los componentes van uno detrás de otro: solo hay un camino para la corriente.

```mermaid
flowchart LR
    F["Fuente +"] --> R1["R1"] --> R2["R2"] --> R3["R3"] --> G["Fuente −"]
```

```math
R_T = R_1 + R_2 + \dots + R_n
```

```math
I_T = I_1 = I_2 = \dots = I_n
```

```math
V_T = V_1 + V_2 + \dots + V_n
```

**Pasos para resolverlo**

1. Suma las resistencias para obtener la total.
2. Calcula la corriente total: I = V / R total.
3. Multiplica esa misma corriente por cada resistencia para obtener su caída de voltaje.
4. Comprueba que las caídas sumen el voltaje de la fuente.

El resistor más grande se queda con la mayor parte del voltaje. Con dos resistores, eso da el **divisor de voltaje**:

```math
V_{R2} = V_T \cdot \frac{R_2}{R_1 + R_2}
```

En IoT se usa para bajar una señal de 5 V a un pin que solo admite 3.3 V. Con R1 = 1 kΩ y R2 = 2 kΩ, 5 V se convierten en 3.33 V.

---

## 5. Circuito en paralelo

Todos los componentes comparten los mismos dos puntos: la corriente se reparte entre varios caminos.

```mermaid
flowchart LR
    F["Fuente +"] --> R1["R1"] --> G["Fuente −"]
    F --> R2["R2"] --> G
    F --> R3["R3"] --> G
```

```math
R_T = \frac{1}{\frac{1}{R_1} + \frac{1}{R_2} + \dots + \frac{1}{R_n}}
```

```math
V_T = V_1 = V_2 = \dots = V_n
```

```math
I_T = I_1 + I_2 + \dots + I_n
```

Con solo dos resistores hay una forma más corta:

```math
R_T = \frac{R_1 \cdot R_2}{R_1 + R_2}
```

> [!TIP]
> La resistencia total en paralelo siempre es **menor** que la más pequeña de las ramas. Si tu resultado es mayor, hay un error.

| | Serie | Paralelo |
|---|---|---|
| Corriente | La misma en todos | Se reparte |
| Voltaje | Se reparte | El mismo en todos |
| Resistencia total | Mayor que la más grande | Menor que la más pequeña |
| Si un componente se abre | Se apaga todo | Los demás siguen funcionando |

---

## 6. Leyes de Kirchhoff

Cuando hay más de una fuente o las ramas no son serie ni paralelo puros, la ley de Ohm sola no alcanza. Se agregan dos leyes:

**Ley de corrientes (nodos).** En un punto de unión, lo que entra es igual a lo que sale:

```math
\sum I_{\text{entra}} = \sum I_{\text{sale}}
```

**Ley de voltajes (mallas).** Al recorrer un camino cerrado, lo que suben las fuentes es igual a lo que baja en los resistores:

```math
\sum V_{\text{fuentes}} = \sum V_{\text{resistores}}
```

| Método | Incógnitas | Conviene cuando |
|---|---|---|
| Mallas | Las corrientes de cada malla | Hay pocas mallas y muchas fuentes de voltaje |
| Nodos | El voltaje de cada nodo | Hay muchas ramas que llegan a los mismos puntos |

---

## 7. Método de mallas

1. Dibuja una corriente en cada malla. El sentido es libre.
2. Recorre cada malla y escribe la suma de voltajes igual a cero.
3. En un resistor **compartido** pasan las dos corrientes:
   - si van en sentidos opuestos, se restan: `R · (I₁ − I₂)`
   - si van en el mismo sentido, se suman: `R · (I₁ + I₂)`
4. Resuelve el sistema de ecuaciones.
5. Si una corriente sale negativa, va al revés de como la dibujaste. El valor es correcto.

Con dos mallas siempre queda un sistema de esta forma:

```math
\begin{cases} A \cdot I_1 + B \cdot I_2 = C \\ D \cdot I_1 + E \cdot I_2 = F \end{cases}
```

y se puede resolver directo por determinantes:

```math
I_1 = \frac{E \cdot C - B \cdot F}{A \cdot E - D \cdot B} \qquad I_2 = \frac{A \cdot F - D \cdot C}{A \cdot E - D \cdot B}
```

**Ejemplo.** Con 12·I₁ − 5·I₂ = 10 y −5·I₁ + 50·I₂ = 3:

| Letra | A | B | C | D | E | F |
|---|---|---|---|---|---|---|
| Valor | 12 | −5 | 10 | −5 | 50 | 3 |

```math
I_1 = \frac{50 \cdot 10 - (-5) \cdot 3}{12 \cdot 50 - (-5)(-5)} = \frac{515}{575} = 0.8957\ \text{A}
```

```math
I_2 = \frac{12 \cdot 3 - (-5) \cdot 10}{575} = \frac{86}{575} = 0.1496\ \text{A}
```

> [!WARNING]
> B y D incluyen su signo. Olvidar el signo negativo es la causa más común de un resultado equivocado con esta fórmula.

---

## 8. Método de nodos

1. Elige un nodo como referencia y asígnale 0 V (tierra).
2. Nombra el voltaje de los demás nodos: V_A, V_B…
3. En cada nodo, escribe que las corrientes que entran son iguales a las que salen. Cada corriente se expresa con la ley de Ohm: (voltaje de un lado − voltaje del otro) / resistencia de la rama.
4. Despeja el voltaje del nodo.
5. Con ese voltaje, calcula cada corriente.

**Ejemplo.** Dos ramas llegan al nodo A: 12 V con 11 Ω y 9 V con 22 Ω. Otra rama de 9 Ω va a tierra.

```math
\frac{12 - V_A}{11} + \frac{9 - V_A}{22} = \frac{V_A}{9}
```

```math
V_A = \frac{297}{49} = 6.061\ \text{V}
```

La comprobación es sumar las corrientes: 0.540 + 0.134 = 0.674 A, que es lo que sale por la rama de 9 Ω (0.673 A, por redondeo).

---

## 9. Ondas periódicas

Una señal que se repite se describe con cuatro valores:

| Magnitud | Símbolo | Unidad | Qué significa |
|---|---|---|---|
| Periodo | T | segundo (s) | Cuánto tarda un ciclo |
| Frecuencia | f | hertz (Hz) | Cuántos ciclos hay por segundo |
| Longitud de onda | λ | metro (m) | Qué distancia avanza la onda en un ciclo |
| Velocidad | v | metro por segundo (m/s) | Qué tan rápido avanza la onda |

```math
T = \frac{1}{f} \qquad f = \frac{1}{T} \qquad v = \frac{\lambda}{T} = \lambda \cdot f
```

> [!NOTE]
> La **v** minúscula de velocidad no es la **V** de voltaje. Cuando las dos aparecen en el mismo problema, conviene escribirlas distinto.

| Señal de IoT | Frecuencia | Velocidad | Longitud de onda |
|---|---|---|---|
| Sensor ultrasónico | 40 kHz | 343 m/s (sonido en aire) | 8.6 mm |
| Wi-Fi y Bluetooth | 2.4 GHz | 300 000 000 m/s | 12.5 cm |

---

## 10. Medir con el multímetro

| Qué mides | Cómo se conecta | Cuidado |
|---|---|---|
| Voltaje | En **paralelo**: una punta en cada lado del componente | El circuito debe estar encendido |
| Corriente | En **serie**: se abre el circuito y la corriente pasa por el multímetro | Nunca conectarlo directo a los dos polos de una fuente: es un cortocircuito |
| Resistencia | Una punta en cada extremo | El circuito debe estar **apagado** y el resistor separado del resto |

- No toques el metal de las puntas al medir resistencias grandes: tu cuerpo queda en paralelo y baja la lectura.
- Fíjate en el prefijo de la pantalla. 82 mV no son 82 V: son 0.082 V.
- Si un resultado no se parece al cálculo, revisa la conexión antes de culpar a la teoría.

---

## 11. Aplicación: el resistor de un LED

Un LED no limita su propia corriente: necesita un resistor en serie. El voltaje que no usa el LED cae en el resistor.

```math
R = \frac{V_{\text{pin}} - V_{\text{LED}}}{I}
```

**Ejemplo.** Pin de 3.3 V, LED rojo de 2 V y 10 mA:

```math
R = \frac{3.3 - 2}{0.010} = 130\ \Omega
```

Se elige el valor comercial siguiente hacia arriba: 150 Ω o 220 Ω. Con uno mayor el LED brilla un poco menos, pero el pin queda protegido. En una placa ESP8266 cada pin entrega como máximo 12 mA.

---

## 12. Preguntas de repaso

<details>
<summary>1. ¿Qué pasa con la corriente si el voltaje se duplica y la resistencia también?</summary>

Queda igual. I = V / R, y si ambos se duplican el cociente no cambia.
</details>

<details>
<summary>2. ¿Por qué en serie la suma de los voltajes debe dar el de la fuente?</summary>

Por la ley de voltajes de Kirchhoff: en un camino cerrado, lo que sube la fuente se reparte por completo entre los resistores.
</details>

<details>
<summary>3. Dos resistores de 100 Ω en paralelo, ¿cuánto dan?</summary>

50 Ω. Con n resistores iguales en paralelo, la total es el valor de uno entre n.
</details>

<details>
<summary>4. ¿Qué significa que una corriente de malla salga negativa?</summary>

Que circula en sentido contrario al que se dibujó. La magnitud es correcta.
</details>

<details>
<summary>5. Un resistor de 47 Ω a 5 V, ¿puede ser de ¼ W?</summary>

No. P = 5² / 47 = 0.53 W, más del doble de su límite.
</details>

<details>
<summary>6. ¿Por qué no se conecta un multímetro en modo de corriente a los dos polos de una batería?</summary>

En ese modo su resistencia es casi cero, así que sería un cortocircuito: se quema el fusible o se daña el equipo.
</details>

<details>
<summary>7. Un sensor entrega 5 V y el pin admite 3.3 V. ¿Qué circuito lo resuelve?</summary>

Un divisor de voltaje con dos resistores en serie, por ejemplo de 1 kΩ y 2 kΩ, tomando la señal en el resistor de 2 kΩ.
</details>

---

## 13. Para profundizar

- [Ley de Ohm y resistores — SparkFun](https://learn.sparkfun.com/tutorials/voltage-current-resistance-and-ohms-law/all)
- [Circuitos en serie y en paralelo — SparkFun](https://learn.sparkfun.com/tutorials/series-and-parallel-circuits/all)
- [Divisores de voltaje — SparkFun](https://learn.sparkfun.com/tutorials/voltage-dividers/all)
- [Cómo usar un multímetro — SparkFun](https://learn.sparkfun.com/tutorials/how-to-use-a-multimeter/all)
- Siguiente tema: [Unidad 2 — Hardware, sensores y comunicación](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
