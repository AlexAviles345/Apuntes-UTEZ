# Leyes de Kirchhoff

Cuatro ejercicios con circuitos de dos fuentes: dos resueltos por el método de mallas y dos por el método de nodos. El segundo circuito se resuelve con los dos métodos, así que sirve para comprobar que llegan a lo mismo.

## Objetivo

Encontrar la corriente de cada rama y, en el método de nodos, también el voltaje del nodo.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Resolver dos circuitos por mallas | Mallas 1 y 2 | Cumple |
| Resolver dos circuitos por nodos | Nodos 1 y 2 | Cumple |
| Marcar el sentido de las corrientes | En los cuatro circuitos | Cumple |
| Interpretar una corriente negativa | Mallas 2 y Nodos 2 | Cumple |

## Método de mallas

### Mallas 1

![Circuito de dos mallas: fuente de 10 V con resistores de 1 y 6 ohms a la izquierda, resistor compartido de 5 ohms y fuente de 3 V con resistores de 15 y 30 ohms a la derecha](imagenes/mallas-1.webp)

Las dos corrientes de malla giran en sentido contrario a las manecillas del reloj. Por el resistor de 5 Ω pasan en sentidos opuestos, por eso se restan.

**Malla 1**

```math
-10 + 6I_1 + 5(I_1 - I_2) + 1I_1 = 0 \quad\Rightarrow\quad 12I_1 - 5I_2 = 10
```

**Malla 2**

```math
-3 + 15I_2 + 5(I_2 - I_1) + 30I_2 = 0 \quad\Rightarrow\quad -5I_1 + 50I_2 = 3
```

**Sustitución.** De la primera ecuación se despeja I₁ y se sustituye en la segunda:

```math
I_1 = \frac{10 + 5I_2}{12}
```

```math
50I_2 - 5\left(\frac{10 + 5I_2}{12}\right) = 3 \quad\Rightarrow\quad 575I_2 = 86
```

| Corriente | Operación | Resultado |
|---|---|---:|
| I₂ | 86 / 575 | 0.1495 A |
| I₁ | (10 + 5 · 0.1495) / 12 | 0.8956 A |
| I₃ | I₁ − I₂ | 0.7461 A |

### Mallas 2

![Circuito de dos mallas: fuente de 6 V con resistores de 7, 2 y 9 ohms a la izquierda, resistor compartido de 11 ohms y fuente de 10 V con un resistor de 4 ohms a la derecha](imagenes/mallas-2.webp)

Aquí las dos corrientes de malla bajan por el resistor de 11 Ω, por eso se suman.

**Malla 1**

```math
-6 + 7I_1 + 2I_1 + 11(I_1 + I_2) + 9I_1 = 0 \quad\Rightarrow\quad 29I_1 + 11I_2 = 6
```

**Malla 2**

```math
-10 + 4I_2 + 11(I_2 + I_1) = 0 \quad\Rightarrow\quad 11I_1 + 15I_2 = 10
```

**Sustitución**

```math
I_1 = \frac{6 - 11I_2}{29}
```

```math
15I_2 + 11\left(\frac{6 - 11I_2}{29}\right) = 10 \quad\Rightarrow\quad 314I_2 = 224
```

| Corriente | Operación | Resultado |
|---|---|---:|
| I₂ | 224 / 314 | 0.713 A |
| I₁ | (10 − 15 · 0.713) / 11 | −0.063 A |
| I₃ | I₁ + I₂ | 0.65 A |

El signo negativo de I₁ no es un error: significa que esa corriente va al revés de como se dibujó. La fuente de 10 V empuja corriente hacia la de 6 V.

## Método de nodos

### Nodos 1

![Circuito con un nodo A: fuente de 12 V con resistores de 5 y 6 ohms, fuente de 9 V con resistores de 10 y 12 ohms y un resistor de 9 ohms hacia tierra](imagenes/nodos-1.webp)

El nodo B es la referencia (0 V). Los resistores de cada rama están en serie: 5 + 6 = 11 Ω y 10 + 12 = 22 Ω.

Las corrientes que entran al nodo A son iguales a las que salen:

```math
\frac{12 - V_A}{11} + \frac{9 - V_A}{22} = \frac{V_A - 0}{9}
```

Con denominador común 198:

```math
\frac{22V_A + 9V_A + 18V_A}{198} = \frac{216 + 81}{198} \quad\Rightarrow\quad 49V_A = 297
```

```math
V_A = \frac{297}{49} = 6.061\ \text{V}
```

| Corriente | Operación | Resultado |
|---|---|---:|
| I₁ | (12 − 6.061) / 11 | 0.539 A |
| I₂ | (9 − 6.061) / 22 | 0.133 A |
| I₃ | 6.061 / 9 | 0.673 A |

**Comprobación:** I₁ + I₂ = 0.672 A ≈ I₃ = 0.673 A. La diferencia de una milésima viene del redondeo.

### Nodos 2

![El mismo circuito de Mallas 2 con el nodo A marcado y el nodo B conectado a tierra](imagenes/nodos-2.webp)

Es el mismo circuito de Mallas 2. La rama izquierda suma 7 + 2 + 9 = 18 Ω.

```math
\frac{6 - V_A}{18} + \frac{10 - V_A}{4} = \frac{V_A}{11}
```

Con denominador común 396:

```math
\frac{36V_A + 22V_A + 99V_A}{396} = \frac{132 + 990}{396} \quad\Rightarrow\quad 157V_A = 1122
```

```math
V_A = \frac{1122}{157} = 7.146\ \text{V}
```

| Corriente | Operación | Resultado |
|---|---|---:|
| I₁ | (6 − 7.146) / 18 | −0.063 A (va en sentido contrario) |
| I₂ | (10 − 7.146) / 4 | 0.713 A |
| I₃ | 7.146 / 11 | 0.649 A |

Los dos métodos dan las mismas corrientes que en Mallas 2.

## Revisión del trabajo

**Resultado:** Cumple

**Comprobado con:** solución de los tres sistemas de ecuaciones con todos los decimales y comparación entre los dos métodos en el circuito repetido.

| Circuito | Valores exactos |
|---|---|
| Mallas 1 | I₁ = 0.89565 A, I₂ = 0.14957 A, I₃ = 0.74609 A |
| Mallas 2 y Nodos 2 | I₁ = −0.06369 A, I₂ = 0.71338 A, I₃ = 0.64968 A, V_A = 7.14650 V |
| Nodos 1 | I₁ = 0.53989 A, I₂ = 0.13358 A, I₃ = 0.67347 A, V_A = 6.06122 V |

### Lo que está bien

- Las corrientes del resistor compartido se restan en un circuito y se suman en el otro, según el sentido elegido. Es donde más se falla en el método de mallas.
- La corriente negativa se interpreta bien, en lugar de cambiarle el signo sin explicación.
- El circuito repetido da lo mismo por los dos métodos.

### Mejoras opcionales

- **Conserva el signo hasta el final.** En Mallas 2 y Nodos 2, el valor negativo se volvió positivo a mitad del ejercicio y luego se restó. Funciona, pero es más seguro escribir `I₃ = I₁ + I₂ = −0.063 + 0.713`.
- **Redondea en lugar de recortar.** Varios valores exactos terminan más cerca de la milésima siguiente: 0.53989 es 0.540, no 0.539, y −0.06369 es −0.064, no −0.063.
- **Comprueba también con voltajes.** En Mallas 1: 6 · 0.8956 + 5 · 0.7461 + 1 · 0.8956 = 10.0 V, igual que la fuente.

## Conceptos para repasar

- [Leyes de Kirchhoff](../../Guia%20de%20estudio%20-%20Teoria.md#6-leyes-de-kirchhoff)
- [Método de mallas](../../Guia%20de%20estudio%20-%20Teoria.md#7-método-de-mallas)
- [Método de nodos](../../Guia%20de%20estudio%20-%20Teoria.md#8-método-de-nodos)

[Volver a los trabajos](../README.md)
