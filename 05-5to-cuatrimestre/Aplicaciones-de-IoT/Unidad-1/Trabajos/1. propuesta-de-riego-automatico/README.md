# Propuesta de riego automático

Propuesta para regar tres plantas en el corredor de una casa, según la humedad de su tierra. Se hizo en equipo y sigue diez puntos que conviene decidir antes de comprar material para un proyecto de IoT.

Es un trabajo de planeación: plantea el problema y el diseño de la solución. No lleva código y el sistema no se construyó.

## Objetivo

| Requisito | Estado |
|---|---|
| Medir la humedad del suelo de cada planta | No cumple: la lista tiene un solo sensor |
| Regar de forma automática | Cumple parcialmente |
| Enviar los datos a ThingsBoard | Cumple en el diseño |
| Mostrar los datos en el lugar | Cumple: pantalla LCD |
| Justificar los diez puntos de la elección del hardware | Cumple parcialmente |

## La propuesta

```mermaid
flowchart LR
    S[Sensor de humedad del suelo] --> E[ESP8266]
    E --> L[Pantalla LCD 20x4]
    E -- Wi-Fi --> T[ThingsBoard]
    E --> R[Relevador]
    R --> B[Bomba de agua]
    B --> P[Plantas]
```

| Punto | Decisión del equipo |
|---|---|
| 1. Propósito | Regar tres plantas y ver la humedad en el lugar y en la nube |
| 2. Sensores y actuadores | Sensor de humedad del suelo, relevador y bomba sumergible |
| 3. Procesamiento | ESP8266: la tarea es sencilla y ya incluye Wi-Fi |
| 4. Conectividad | Wi-Fi |
| 5. Energía | Corriente eléctrica, con suspensión cada 2 horas |
| 6. Robustez | Caja impermeable y cables pegados a la maceta |
| 7. Almacenamiento | No se guardan datos a largo plazo; se ven en tiempo real |
| 8. Costo | Material y mano de obra |
| 9. Escalabilidad | Se pueden agregar sensores para más plantas |
| 10. Disponibilidad | Material común en tiendas de electrónica |

### Costo del material

| Material | Precio |
|---|---:|
| Fuente de alimentación 5 V/12 V | $60 |
| Adaptador de corriente de 12 V y 2 A | $130 |
| Pantalla LCD 20x4 con módulo I2C | $141 |
| Módulo relevador de un canal | $53 |
| ESP8266 NodeMCU | $90 |
| Sensor de humedad del suelo | $40 |
| Manguera flexible | $79 |
| Conectores de manguera | $60 |
| Bomba de agua sumergible de 3 a 5 V | $100 |
| Caja impermeable | $90 |
| Tornillos y soportes | $20 |
| Tabla perforada | $20 |
| Cable UTP | $100 |
| Estaño y pasta para soldar | $50 |
| **Total del material** | **$1033** |
| Servicio: 10 horas de programación y 5 de montaje | $1800 |
| **Total** | **$2833** |

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** suma de los precios y comparación del material con lo que pide el proyecto. El sistema no se construyó.

### Lo que está bien

- Cada decisión se apoya en el lugar donde se instalará el sistema: hay corriente y Wi-Fi, y hace falta proteger los cables.
- El ESP8266 es suficiente y evita comprar un módulo Wi-Fi aparte.
- El costo separa el material y la mano de obra.

### Errores y cómo corregirlos

> **Falta material para tres plantas.** Puntos 2 y 8.
> **Por qué está mal:** la lista tiene un sensor, un relevador y una bomba. Con eso solo se conoce la humedad de una planta y las tres reciben la misma agua, aunque una esté húmeda y otra seca.
> **Cómo mejorarlo:** usar un sensor por planta y una válvula o bomba para cada una, con su propio relevador. Si solo habrá una bomba, el riego no puede ser individual y debe decirse en la propuesta.

> **El ESP8266 no alcanza para tres sensores analógicos.** Punto 3.
> **Por qué está mal:** ese sensor entrega una señal analógica y el ESP8266 solo tiene una entrada de ese tipo, A0. Tres sensores no caben.
> **Cómo mejorarlo:** agregar un convertidor ADS1115, que tiene cuatro entradas analógicas y se conecta por I2C, o elegir un ESP32, que ya trae varias.

> **El total no coincide con la suma.** Punto 8.
> **Por qué está mal:** $1033 de material más $1800 de servicio son $2833, pero la propuesta decía $2850. La tabla de arriba ya tiene la suma correcta.
> **Cómo mejorarlo:** calcular el total con una fórmula en una hoja de cálculo. Si se redondea o se agrega un margen, escribirlo en su propia fila.

> **No se explica cuándo se riega.** Puntos 1 y 5.
> **Por qué está mal:** falta decir con qué humedad empieza y termina el riego, y qué pasa mientras el sistema está suspendido. «Cada 2 horas iniciará una suspensión» no dice cuánto dura.
> **Cómo mejorarlo:** escribir la regla completa. Por ejemplo: despertar cada 30 minutos, medir, regar 5 segundos si la humedad es menor de 30 % y volver a dormir.

### Mejoras opcionales

- Agregar un sensor de nivel en el depósito, porque la bomba se daña si trabaja sin agua.
- Limitar el tiempo de riego por día. Así, un sensor descompuesto no inunda las macetas.
- Usar un sensor capacitivo: el de dos puntas metálicas se oxida en pocas semanas.

## Conceptos para repasar

- Los diez puntos para elegir el hardware: [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#3-cómo-elegir-el-hardware)
- Sensores, actuadores y relevadores
- Entradas analógicas

[Volver a los trabajos](../README.md)
