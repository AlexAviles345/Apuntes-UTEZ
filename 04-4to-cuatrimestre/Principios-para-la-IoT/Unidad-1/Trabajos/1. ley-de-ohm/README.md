# Ley de Ohm

Cinco ejercicios: tres para despejar voltaje, corriente y resistencia, uno de un circuito en serie y uno de un circuito en paralelo.

## Objetivo

Resolver cada ejercicio mostrando la fórmula, la sustitución y las unidades.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Calcular la caída de voltaje en un resistor | Ejercicio 1 | Cumple |
| Calcular la corriente en un resistor | Ejercicio 2 | Cumple, con un redondeo mal hecho |
| Calcular la resistencia que limita una corriente en mA | Ejercicio 3 | Cumple |
| Resolver un circuito en serie de cinco resistores | Ejercicio 4 | Cumple parcialmente: una sustitución está mal escrita y los voltajes no suman 30 V |
| Resolver un circuito en paralelo de cuatro resistores | Ejercicio 5 | Cumple |
| Mostrar fórmulas y unidades | En todos | Cumple |

## Ejercicios resueltos

### 1. Caída de voltaje

¿Cuál es la caída de voltaje en un resistor de 6 Ω si la corriente que transporta es de 2.5 A?

```math
V = I \cdot R = 2.5\ \text{A} \cdot 6\ \Omega = 15\ \text{V}
```

### 2. Corriente

¿Cuál es la corriente a través de un resistor de 72 Ω si la caída de voltaje en él es de 12 V?

```math
I = \frac{V}{R} = \frac{12\ \text{V}}{72\ \Omega} = 0.166\ \text{A}
```

### 3. Resistencia

¿Cuánta resistencia se requiere para limitar la corriente a 1.5 mA si la caída de potencial en el resistor es de 6 V?

Primero se pasa la corriente a amperes: 1.5 mA ÷ 1000 = 0.0015 A.

```math
R = \frac{V}{I} = \frac{6\ \text{V}}{0.0015\ \text{A}} = 4000\ \Omega
```

### 4. Circuito en serie

![Circuito en serie con una fuente de 30 V y cinco resistores de 12, 30, 1000, 25 y 6 ohms](imagenes/circuito-serie.webp)

```math
R_T = 12 + 30 + 1000 + 25 + 6 = 1073\ \Omega
```

```math
I_T = \frac{30\ \text{V}}{1073\ \Omega} = 0.0279\ \text{A}
```

La corriente es la misma en todos los resistores, así que cada caída es V = I · R:

| Resistor | Sustitución entregada | Resultado entregado | Con la corriente bien redondeada (0.02796 A) |
|---|---|---:|---:|
| R1 | 0.0279 A · 12 Ω | 0.3348 V | 0.3355 V |
| R2 | 0.0279 A · 30 Ω | 0.837 V | 0.8388 V |
| R3 | 0.0279 A · 1000 Ω | 27.9 V | 27.9590 V |
| R4 | 0.0279 A · 25 Ω | 0.6975 V | 0.6990 V |
| R5 | 0.1674 A · 6 Ω | 0.1674 V | 0.1678 V |
| **Suma** | | **29.9367 V** | **30.0 V** |

### 5. Circuito en paralelo

![Circuito en paralelo con una fuente de 12 V y cuatro resistores de 6.8 kiloohms, 15 ohms, 2 kiloohms y 20 ohms](imagenes/circuito-paralelo.webp)

```math
R_T = \frac{1}{\frac{1}{6800} + \frac{1}{15} + \frac{1}{2000} + \frac{1}{20}} = 8.5241\ \Omega
```

```math
I_T = \frac{12\ \text{V}}{8.5241\ \Omega} = 1.4077\ \text{A}
```

El voltaje es el mismo en todas las ramas, así que cada corriente es I = V / R:

| Rama | Sustitución | Corriente |
|---|---|---:|
| R1 | 12 V / 6800 Ω | 0.00176 A |
| R2 | 12 V / 15 Ω | 0.8 A |
| R3 | 12 V / 2000 Ω | 0.006 A |
| R4 | 12 V / 20 Ω | 0.6 A |
| **Suma** | | **1.4077 A** |

La suma de las ramas coincide con la corriente total: es la comprobación de que el circuito está bien resuelto.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** recálculo de los cinco ejercicios con todos los decimales.

### Lo que está bien

- Cada ejercicio separa datos, fórmula y sustitución, y todos los resultados llevan unidades.
- El ejercicio 3 convierte los miliamperes a amperes antes de dividir. Es el error más común en estos problemas.
- Los ejercicios 4 y 5 terminan con una suma de comprobación.

### Errores y cómo corregirlos

> **Sustitución mal escrita en R5.** Ejercicio 4.
>
> **Por qué está mal:** se escribió `0.1674 A · 6 Ω = 0.1674 V`. Esa multiplicación da 1.0044 V, no 0.1674 V. En un circuito en serie la corriente es la misma en todos los resistores, así que ahí va 0.0279 A.
>
> **Cómo mejorarlo:** `VR5 = 0.0279 A · 6 Ω = 0.1674 V`. El resultado ya era correcto; lo que se copió mal fue la corriente.

> **La corriente se recortó en lugar de redondearse.** Ejercicios 2 y 4.
>
> **Por qué está mal:** 12 / 72 = 0.16666… se redondea a 0.167 A, no a 0.166 A. En el ejercicio 4, 30 / 1073 = 0.027959 A se anotó como 0.0279 A. Ese recorte se multiplica por 1000 Ω y por eso la suma da 29.94 V en lugar de los 30 V de la fuente.
>
> **Cómo mejorarlo:** guarda todos los decimales en la calculadora y redondea solo al escribir el resultado final. Con 0.02796 A la suma de las caídas ya da 30.0 V.

### Mejoras opcionales

- Agrega la potencia de cada resistor (P = V · I). En el ejercicio 5, R2 disipa 12 V · 0.8 A = 9.6 W: un resistor común de ¼ W se quemaría.
- Expresa las corrientes pequeñas en mA (27.96 mA se lee mejor que 0.02796 A).

## Conceptos para repasar

- [Ley de Ohm](../../Guia%20de%20estudio%20-%20Teoria.md#2-ley-de-ohm)
- [Circuito en serie](../../Guia%20de%20estudio%20-%20Teoria.md#4-circuito-en-serie)
- [Circuito en paralelo](../../Guia%20de%20estudio%20-%20Teoria.md#5-circuito-en-paralelo)

[Volver a los trabajos](../README.md)
