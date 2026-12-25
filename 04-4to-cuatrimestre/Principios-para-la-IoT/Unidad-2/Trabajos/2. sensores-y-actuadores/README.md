# Sensores, actuadores y microcontroladores

Investigación sobre las tres piezas de un dispositivo de IoT: la que percibe, la que actúa y la que decide.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Definir y clasificar los sensores | Cumple |
| Dar tres ejemplos de sensores | Cumple parcialmente: uno tiene el nombre equivocado |
| Definir y clasificar los actuadores | Cumple |
| Dar tres ejemplos de actuadores | Cumple |
| Definir los microcontroladores y sus características | Cumple parcialmente: varias frases no se entienden |
| Dar dos ejemplos de microcontroladores | Cumple parcialmente: uno es una placa, no un microcontrolador |

## Contenido

### Sensores

Un sensor capta un estímulo del entorno y lo convierte en una señal, normalmente eléctrica, que un circuito puede procesar.

| Tipo | Qué mide |
|---|---|
| De distancia | El espacio entre dos puntos |
| De luz | La luz del ambiente o de un punto |
| De frecuencia de luz | El color de la luz |
| De humedad | La humedad relativa del aire; muchos también miden temperatura |
| Mecánicos | Posición, velocidad, fuerza, presión, vibración |
| Eléctricos | Voltaje, corriente, carga |
| Magnéticos | Campo y flujo magnético |
| Térmicos | Temperatura y flujo de calor |

**Ejemplos entregados**

| Nombre en el trabajo | Descripción en el trabajo |
|---|---|
| Sensor de movimiento para techo | Detecta personas con infrarrojo o microondas y activa luces o alarmas |
| Sensor ultrasónico HC-SR04 | Mide distancia con el tiempo que tarda el eco de un sonido |
| Sensor ultrasónico HC-SR04 | Mide temperatura y humedad con un sensor capacitivo y un termistor |

### Actuadores

Un actuador recibe una orden del controlador y la convierte en una acción física.

| Tipo | Energía que usa |
|---|---|
| Neumático | Aire comprimido |
| Hidráulico | Un líquido a presión |
| Eléctrico | Electricidad, por ejemplo de una batería |
| Térmico | Calor |
| Mecánico | Convierte un movimiento en otro, por ejemplo de giratorio a lineal |

**Ejemplos entregados**

| Actuador | Uso |
|---|---|
| Actuador electromecánico Autospeed | Abre y cierra conductos de admisión o escape |
| Actuador hidráulico Tox Pressotechnik | Movimientos lineales con mucha fuerza para prensar o ensamblar |
| Actuador de obturador de radiador | Regula el paso de aire hacia el radiador de un vehículo |

### Microcontroladores

Un microcontrolador es un circuito integrado programable que reúne procesador, memoria y periféricos de entrada y salida.

**Características entregadas:** bajo consumo, poca memoria de acceso aleatorio, temporizadores y buses de comunicación, y un reloj interno.

**Ejemplos entregados:** AVRMini y Raspberry Pi RP2040.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura completa y comparación con la documentación de los componentes citados.

### Lo que está bien

- Las clasificaciones son amplias e incluyen el tipo de energía de cada actuador.
- El HC-SR04 y su funcionamiento están bien explicados. Es el sensor que se usa después en la [alarma de parque](../../../Unidad-3/Trabajos/4.%20alarma-de-parque/README.md) y en el [proyecto integrador](../../../Proyecto-integrador/README.md).
- Las dos primeras secciones llevan definición, clasificación y ejemplos, en el mismo orden.

### Errores y cómo corregirlos

> **Dos sensores distintos tienen el mismo nombre.** Tercer ejemplo de sensores.
>
> **Por qué está mal:** se llama "Sensor Ultrasónico HC-SR04", pero la descripción habla de temperatura y humedad, con un sensor capacitivo, un termistor y una salida digital. Eso es un DHT11 o un DHT22. El título se copió del ejemplo anterior.
>
> **Cómo mejorarlo:** cambia el nombre a "Sensor de temperatura y humedad DHT11".

> **AVRMini no es un microcontrolador.** Primer ejemplo de microcontroladores.
>
> **Por qué está mal:** la propia descripción dice que es una tarjeta de circuito impreso. El microcontrolador es el chip que va montado en ella, de la familia AVR. El segundo ejemplo, el RP2040, sí es un chip, y su placa es la Raspberry Pi Pico.
>
> **Cómo mejorarlo:** usa el ATmega328P, que es el chip del Arduino Uno, y aclara la diferencia entre chip y placa.

> **Características que no se entienden.** Lista de características de los microcontroladores.
>
> **Por qué está mal:** frases como "son compatibles para reducir el consumo" o "disponen de ondas de alta frecuencia, las cuales configuran los impulsos del reloj" no explican una característica concreta.
>
> **Cómo mejorarlo:** "consumen poca energía y tienen modos de reposo" y "un oscilador marca el ritmo al que se ejecutan las instrucciones, por ejemplo 80 MHz".

### Mejoras opcionales

- Elige ejemplos que uses en clase: LED, buzzer y servomotor como actuadores, y ESP8266 como microcontrolador. Los tres actuadores entregados son industriales o automotrices.
- Relaciona las tres partes con un caso completo: un DHT11 mide la temperatura, el ESP8266 decide y un ventilador se enciende.

## Conceptos para repasar

- [Sensores](../../Guia%20de%20estudio%20-%20Teoria.md#4-sensores)
- [Actuadores](../../Guia%20de%20estudio%20-%20Teoria.md#5-actuadores)
- [Microcontroladores y placas](../../Guia%20de%20estudio%20-%20Teoria.md#6-microcontroladores-y-placas)

[Volver a los trabajos](../README.md)
