# Fotorresistencia y LED

Dos prácticas con una fotorresistencia (LDR), hechas en equipo. La primera enciende un LED cuando hay poca luz. La segunda cambia su brillo: a menos luz, más brillo.

## Objetivo

| Requisito | Estado |
|---|---|
| 1A: encender el LED con menos de 30 % de luz | Cumple |
| 1A: mostrar el porcentaje | No cumple: el texto sale cortado y sin número |
| 1B: cambiar el brillo en proporción inversa a la luz | Cumple parcialmente: el LED llega a 15 % de su brillo |
| 1B: mostrar la luz y el brillo de 0 a 100 % | Cumple |

## Cómo funciona

La LDR cambia su resistencia con la luz. Junto con una resistencia de 10 kΩ forma un divisor de voltaje, que el pin A0 puede leer:

```mermaid
flowchart LR
    V[3.3 V] --> L[LDR] --> A((A0)) --> R[Resistencia de 10 kΩ] --> G[GND]
```

Con más luz, la LDR tiene menos resistencia y A0 recibe más voltaje. El programa convierte la lectura a porcentaje:

| Práctica | Cálculo | Acción |
|---|---|---|
| [1A](Practica_1A/Practica_1A.ino) | `porcentaje = valor * 100 / 1024` | LED en D1 si es menor de 30 |
| [1B](Practica_1B/Practica_1B.ino) | `porcentajeLed = 100 - porcentajeResistencia` | Brillo del LED en D2 |

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Los pines `D1` y `D2` son de una placa ESP8266 (NodeMCU). El monitor serie usa 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real.

### Lo que está bien

- La LDR y la resistencia están bien planteadas como divisor de voltaje.
- El cálculo inverso de la práctica 1B es correcto: 25 % de luz da 75 % de brillo.
- El LED de la práctica 1A se enciende y apaga en el límite pedido.

### Errores y cómo corregirlos

> **El porcentaje no aparece en el monitor.** [Practica_1A.ino](Practica_1A/Practica_1A.ino#L23), línea 23.
> **Por qué está mal:** en C++, `"texto" + numero` no une el número al texto: avanza esa cantidad de letras. Con 3 % se imprimió `Porcentaje:` sin los espacios, con 10 % solo `aje:` y con valores mayores se lee memoria que no corresponde.
> **Cómo mejorarlo:** imprimir cada parte por separado:
>
> ```cpp
> Serial.print("Porcentaje: ");
> Serial.println(porcentaje);
> ```

> **El LED nunca llega a su brillo máximo.** [Practica_1B.ino](Practica_1B/Practica_1B.ino#L29), línea 29.
> **Por qué está mal:** la conversión está al revés. Para pasar de 0-100 a 0-255 se multiplica por 255 y se divide entre 100. Con el código entregado, un brillo de 100 % manda 39 de 255.
>
> | Luz | Brillo esperado | Valor entregado | Valor correcto |
> |---:|---:|---:|---:|
> | 0 % | 100 % | 39 | 255 |
> | 25 % | 75 % | 29 | 191 |
> | 50 % | 50 % | 19 | 127 |
> | 75 % | 25 % | 9 | 63 |
> **Cómo mejorarlo:** invertir los números o usar `map`:
>
> ```cpp
> int brillo = map(porcentajeLed, 0, 100, 0, 255);
> analogWrite(LED, brillo);
> ```

> **El máximo de la lectura es 1023.** [Practica_1A.ino](Practica_1A/Practica_1A.ino#L7) y [Practica_1B.ino](Practica_1B/Practica_1B.ino#L7), línea 7.
> **Por qué está mal:** la entrada analógica tiene 1024 valores, pero empiezan en 0. Con 1024 como máximo, la luz completa da 99 % en lugar de 100 %.
> **Cómo mejorarlo:** `int valorMaximo = 1023;`.

### Mejoras opcionales

- Agregar una pausa de unos 200 ms para leer con calma el monitor.
- Usar dos límites en la práctica 1A, por ejemplo encender con menos de 30 y apagar con más de 35. Así el LED no parpadea cuando la luz está justo en 30 %.
- En un Arduino Uno, `valor * 100` no cabe en un `int` de 16 bits. Ahí conviene usar `long`.

### Configuración modificada

- Se quitaron los nombres del equipo de los comentarios.

## Conceptos para repasar

- Divisor de voltaje
- Conversión de escalas con `map`
- PWM
- Unir texto y números en C++

[Volver a los trabajos](../README.md)
