# Práctica de la ley de Ohm

Práctica de laboratorio en equipo: se montó un circuito en serie y uno en paralelo en una protoboard, se midieron con un multímetro y se compararon las mediciones con el cálculo.

## Objetivo

Aplicar la ley de Ohm en circuitos reales y comprobar si los valores medidos coinciden con los teóricos.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Medir cada resistor y la fuente | Pasos 1 y 2 de cada circuito | Cumple |
| Montar un circuito en serie y medir sus voltajes | Circuito en serie | Cumple |
| Montar un circuito en paralelo y medir sus voltajes | Circuito en paralelo | No cumple: se midieron unos 85 mV donde debía haber casi 9.6 V |
| Calcular los valores teóricos | Las dos tablas de cálculo | Cumple, con un error en la corriente total del paralelo |
| Comparar lo teórico con lo práctico | Tabla de resultados | Cumple parcialmente: la tabla no muestra los voltajes que se midieron en paralelo |

## Materiales

- 6 resistores de distintos valores, mayores de 100 Ω
- 6 jumpers macho a macho
- 1 batería de 9 V con su broche
- 1 protoboard de 830 puntos
- 1 multímetro digital

## Circuito en serie

![Protoboard con tres resistores conectados uno detrás de otro y una batería de 9 V](imagenes/montaje-serie.webp)

![Esquema del circuito en serie: fuente de 9.6 V con resistores de 95 kiloohms, 5.6 kiloohms y 220 ohms](imagenes/circuito-serie.webp)

**Procedimiento**

1. Medir cada resistor por separado: 95 kΩ, 5.6 kΩ y 0.22 kΩ.
2. Medir la batería: 9.6 V.
3. Conectar los tres resistores uno detrás de otro, entre las líneas de alimentación.
4. Medir el voltaje en cada resistor.
5. Medir la resistencia total entre los dos extremos.

**Cálculo**

```math
R_T = 95000 + 5600 + 220 = 100820\ \Omega
```

```math
I_T = \frac{9.6\ \text{V}}{100820\ \Omega} = 0.0000952\ \text{A} = 95.2\ \mu\text{A}
```

| Variable | Teórico | Medido | Diferencia |
|---|---:|---:|---:|
| R total | 100 820 Ω | 104 800 Ω | +3.9 % |
| V en R1 | 9.044 V | 8.64 V | −4.5 % |
| V en R2 | 0.53 V | 0.44 V | −17 % |
| V en R3 | 0.020 V | 0.019 V | −8 % |

## Circuito en paralelo

![Protoboard con tres resistores en paralelo, cada uno conectado con jumpers a las dos líneas de alimentación](imagenes/montaje-paralelo.webp)

![Esquema del circuito en paralelo: fuente de 9.6 V con resistores de 980, 220 y 101.2 ohms](imagenes/circuito-paralelo.webp)

**Procedimiento**

1. Medir los tres resistores nuevos: 980 Ω, 220 Ω y 101.2 Ω.
2. Colocar cada resistor atravesando el canal central y conectar sus dos extremos a las líneas de alimentación.
3. Medir el voltaje en cada resistor.
4. Medir la resistencia total.

**Cálculo**

```math
R_T = \frac{1}{\frac{1}{980} + \frac{1}{220} + \frac{1}{101.2}} = 64.74\ \Omega
```

| Variable | Teórico entregado | Teórico correcto | Medido |
|---|---:|---:|---:|
| R total | 64.73 Ω | 64.74 Ω | 62 Ω |
| I total | 0.148606 A | 0.1483 A | No se midió |
| I en R1 | 0.00979 A | 0.0098 A | No se midió |
| I en R2 | 0.04363 A | 0.0436 A | No se midió |
| I en R3 | 0.09486 A | 0.0949 A | No se midió |
| V en R1 | 9.6 V | 9.6 V | 0.0893 V |
| V en R2 | 9.6 V | 9.6 V | 0.0838 V |
| V en R3 | 9.6 V | 9.6 V | 0.0825 V |

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** recálculo de los dos circuitos y revisión de las mediciones y las fotografías del reporte.

### Lo que está bien

- Cada resistor se midió antes de usarse, en lugar de confiar en el valor de sus colores.
- El circuito en serie confirma la ley: el resistor más grande se queda con casi todo el voltaje.
- Las corrientes de rama del circuito en paralelo están bien calculadas.

### Errores y cómo corregirlos

> **El circuito en paralelo no estaba recibiendo la batería.** Tabla de resultados del reporte.
>
> **Por qué está mal:** en paralelo cada resistor debe tener casi el mismo voltaje que la fuente. Se midieron 89.3, 83.8 y 82.5 mV, más de cien veces menos. La tabla comparativa anotó 9.6 V como valor práctico y no mencionó esas lecturas, así que la conclusión de que todo se cumplió no está respaldada.
>
> **Cómo mejorarlo:** cuando una medición no se parece al cálculo, hay que buscar la falla antes de concluir. En la fotografía las columnas de la protoboard coinciden, así que lo más probable es un mal contacto: los cables de la batería son de hilos trenzados y apenas se apoyan en el orificio. Estaña las puntas o usa un broche con terminal rígida, mide primero el voltaje entre las líneas de alimentación y, si no hay unos 9 V, revisa la conexión antes de seguir.

> **La corriente total del paralelo está mal calculada.** Desarrollo teórico del circuito en paralelo.
>
> **Por qué está mal:** se anotó 9.6 V / 64.73 Ω = 0.148606 A, pero esa división da 0.1483 A. La suma de las ramas que aparece al lado, 0.14828 A, sí es correcta: los dos resultados debían coincidir y no se notó la diferencia.
>
> **Cómo mejorarlo:** I total = 0.1483 A. Usa la suma de las ramas como comprobación y, si no coincide, repite la división.

> **Conversión de unidades al revés.** Anotación del voltaje total en paralelo.
>
> **Por qué está mal:** se escribió 0.82 mV = 82 V. Un milivolt es la milésima parte de un volt, así que 82 mV son 0.082 V.
>
> **Cómo mejorarlo:** para pasar de mV a V se divide entre 1000. Si el resultado sale más grande que la batería, la conversión está invertida.

> **El resistor de 95 kΩ se midió tocando las puntas.** Paso 1 del circuito en serie.
>
> **Por qué está mal:** la resistencia total medida (104.8 kΩ) es mayor que la suma de las tres mediciones (100.82 kΩ), y eso no puede pasar si todas están bien. En las fotografías del reporte los dedos sujetan las puntas del multímetro: el cuerpo queda en paralelo con el resistor y baja la lectura. Con un resistor de 100 kΩ la suma sería 105.8 kΩ, mucho más cerca de lo medido.
>
> **Cómo mejorarlo:** coloca el resistor en la protoboard y mide con las puntas, sin tocar el metal. El efecto casi no se nota en resistores pequeños, pero sí a partir de decenas de kΩ.

> **Falta revisar la potencia de los resistores.** Circuito en paralelo.
>
> **Por qué está mal:** con 9.6 V, el resistor de 101.2 Ω disiparía 0.91 W y el de 220 Ω, 0.42 W. Los resistores de estas prácticas suelen ser de ¼ W: si la batería hubiera estado bien conectada, se habrían calentado hasta dañarse. Además, 148 mA es mucha corriente para una batería de 9 V.
>
> **Cómo mejorarlo:** calcula P = V² / R antes de montar. Para no pasar de ¼ W con 9.6 V, cada resistor debe ser de al menos 370 Ω.

### Mejoras opcionales

- Mide también las corrientes, con el multímetro en serie con cada rama. La tabla del reporte las deja vacías, y son la mitad de la ley de Ohm.
- Mide la resistencia con la batería desconectada: el multímetro usa su propia corriente y una fuente externa altera la lectura.
- Corrige la fórmula del texto del reporte: dice `1/((1/R1) + (1/R2) + (R/3))` y el último término es `1/R3`.

## Conceptos para repasar

- [Potencia eléctrica](../../Guia%20de%20estudio%20-%20Teoria.md#3-potencia-eléctrica)
- [Circuito en paralelo](../../Guia%20de%20estudio%20-%20Teoria.md#5-circuito-en-paralelo)
- [Medir con el multímetro](../../Guia%20de%20estudio%20-%20Teoria.md#10-medir-con-el-multímetro)

[Volver a los trabajos](../README.md)
