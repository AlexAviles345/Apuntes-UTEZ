# Monitor de nivel de agua

Proyecto en equipo de cinco personas: un sensor ultrasónico mide el nivel de agua de un recipiente, una barra de LED lo muestra, un buzzer avisa y una placa ESP8266 envía los datos a un panel en internet.

El prototipo es un recipiente de plástico. En la tapa van la placa, el sensor y una fila de LED, y en la parte baja hay una salida con tapa de rosca.

## Objetivo

Construir un sistema que muestre el nivel de un líquido en el recipiente y también de forma remota.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Recipiente con entrada y salida regulable | Prototipo | Cumple parcialmente: la salida se tapa con una tapa de rosca, no con una llave que regule |
| Sensor que mida el nivel | [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L120-L134), líneas 120 a 134 | Cumple |
| Barra de LED con el porcentaje actual | [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L150-L190), líneas 150 a 190 | Cumple parcialmente: usa 6 de los 10 LED pedidos y siempre queda uno encendido |
| Alarma sonora con menos del 10 % | [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L181-L190), líneas 181 a 190 | No cumple: suena cuando está casi lleno |
| Microcontrolador que lleve la programación | [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino) | Cumple |
| Envío en tiempo real a una plataforma en la nube | [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L147-L148), líneas 147 a 148 | Cumple parcialmente: envía centímetros, no porcentaje |

## Cómo funciona

```mermaid
flowchart LR
    A["Agua"] --> S["Sensor HC-SR04 en la tapa"]
    S -->|"tiempo del eco"| E["ESP8266"]
    E --> L["6 LED"]
    E --> Z["Buzzer"]
    E -->|"Wi-Fi y MQTT"| T["ThingsBoard"]
    T --> P["Panel en el navegador"]
```

El sensor está en la tapa y mira hacia abajo: **menos distancia significa más agua**. Cada segundo el programa mide, resta la lectura a 25 cm (recipiente vacío), envía el resultado y enciende los LED.

| Distancia medida | Valor que envía | LED encendidos | Buzzer |
|---|---:|:---:|:---:|
| Más de 20 cm | 0 a 4 | 1 | — |
| 18 a 20 cm | 5 a 7 | 2 | — |
| 14 a 17 cm | 8 a 11 | 3 | — |
| 11 a 13 cm | 12 a 14 | 4 | — |
| 8 a 10 cm | 15 a 17 | 5 | — |
| 7 cm o menos | 18 a 25 | 6 | Suena |

![Placa ESP8266 en una protoboard con el sensor ultrasónico y la fila de LED](imagenes/circuito.webp)

### Conexiones

| Componente | Pin |
|---|---|
| TRIG y ECHO del sensor | D0 y D3 |
| Buzzer | D8 |
| LED, del más bajo al más alto | D1, D2, D4, D5, D7 y D9 (RX) |

### Panel en la nube

| Primera prueba | Versión final |
|---|---|
| ![Panel con un tanque al 16 % y una barra que marca 17 %](imagenes/panel-porcentaje.webp) | ![Barra de nivel del tanque que marca 21 en una escala de 0 a 25](imagenes/panel-nivel.webp) |

## Ejecución

1. Prepara el Arduino IDE como indica la [guía de la unidad 2](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide).
2. En el gestor de bibliotecas instala estas versiones, porque el programa no compila con las más nuevas:

| Biblioteca | Versión |
|---|---|
| ThingsBoard | 0.6.0 |
| ArduinoJson | 6.18.5 |
| PubSubClient | 2.8 o posterior |
| DHT sensor library | Cualquiera; el programa la incluye, pero no la usa |

3. Crea un dispositivo en [ThingsBoard](https://thingsboard.cloud/) y copia su token de acceso.
4. En [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L5-L13), líneas 5 a 13, escribe el nombre de tu red, su contraseña, el token y el servidor. `demo.thingsboard.io` ahora redirige a ThingsBoard Cloud: usa el servidor MQTT que indique tu cuenta.
5. Elige **NodeMCU 1.0**, sube el programa y abre el monitor serie a 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** compilación para NodeMCU con el núcleo ESP8266 3.1.2, ThingsBoard 0.6.0 y ArduinoJson 6.18.5, sin errores; simulación del programa con 12 distancias, y revisión de las fotografías y el reporte. No se probó con la placa ni se envió ningún dato.

### Lo que está bien

- El sistema completo funcionó: las fotografías del reporte muestran el prototipo, los LED y los dos paneles.
- El sensor en la tapa no toca el agua. Es una buena decisión de diseño.
- La medición, el envío y la conexión están en funciones separadas.
- El envío usa `millis()` en lugar de `delay`, así que la conexión se mantiene activa entre mediciones.
- Si se pierde el Wi-Fi o el servidor, el programa intenta recuperar la conexión.

### Errores y cómo corregirlos

> **La alarma suena al revés.** [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L181-L190), líneas 181 a 190.
>
> **Por qué está mal:** se pidió avisar cuando quede **menos del 10 %**. El buzzer suena con 7 cm o menos de distancia, que corresponde a un recipiente al 72 % o más. Con el recipiente vacío no hay ningún aviso. El reporte dice que la alarma suena al 10 %, pero el código no lo hace.
>
> **Cómo mejorarlo:** calcula el porcentaje una sola vez y decide con él:
>
> ```cpp
> digitalWrite(buzzerA, nivel < 10 ? HIGH : LOW);
> ```

> **Se envían centímetros como si fueran porcentaje.** [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L140-L148), líneas 140 a 148.
>
> **Por qué está mal:** `distanciaInvertida` va de 0 a 25. La primera versión del panel le puso el signo %, y la final muestra 21 en una escala de 25. Para saber que eso es 84 % hay que hacer la cuenta. Además, el comentario de la línea 140 dice que 0 es lleno y 25 vacío, y es al contrario.
>
> **Cómo mejorarlo:** convierte antes de enviar, con la distancia medida a recipiente vacío y a recipiente lleno. El sensor no mide a menos de 2 cm, así que "lleno" debe quedar por debajo de él:
>
> ```cpp
> const float VACIO = 25, LLENO = 5;
> int nivel = constrain((VACIO - distancia) * 100 / (VACIO - LLENO), 0, 100);
> tb.sendTelemetryInt("nivel", nivel);
> ```

> **Si el sensor no responde, el sistema dice que está lleno.** [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L128-L129), líneas 128 a 129.
>
> **Por qué está mal:** `pulseIn` devuelve 0 cuando no recibe eco. Con distancia 0 se envía 25, se encienden los seis LED y suena el buzzer. Un cable suelto se ve igual que un tanque lleno.
>
> **Cómo mejorarlo:** haz que la función avise si hubo eco y no envíes nada cuando falle. También hay que cambiar `void` por `bool` en la línea 49:
>
> ```cpp
> bool medirDistancia(long &distancia) {
>   // … los mismos pulsos en TRIG …
>   long tiempo = pulseIn(ECHO, HIGH, 25000);
>   if (tiempo == 0) return false;
>   distancia = tiempo * 0.0340 / 2;
>   return true;
> }
>
> // en enviarDistancia():
> if (!medirDistancia(distancia)) {
>   Serial.println("Sin eco: revisa el sensor");
>   return;
> }
> ```

> **Siempre queda un LED encendido.** [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L151-L160), líneas 151 a 160.
>
> **Por qué está mal:** la línea 151 enciende `led2` antes de decidir. Cuando la distancia pasa de 25 cm, el comentario dice "Todos apagados", pero ese LED ya quedó encendido: el recipiente vacío se ve igual que uno con un poco de agua.
>
> **Cómo mejorarlo:** cambia esa línea a `LOW`, o reemplaza todos los casos por un ciclo:
>
> ```cpp
> const int LEDS[] = {led2, led3, led5, led6, led8, led9};
> int encendidos = map(nivel, 0, 100, 0, 6);
> for (int i = 0; i < 6; i++) {
>   digitalWrite(LEDS[i], i < encendidos ? HIGH : LOW);
> }
> ```

> **El sensor está en un pin que decide cómo arranca la placa.** [nivel_de_agua.ino](nivel_de_agua/nivel_de_agua.ino#L27-L40), líneas 27 a 40.
>
> **Por qué está mal:** D3 (GPIO0) debe estar en alto al encender. ECHO permanece en bajo mientras no mide, así que la placa puede entrar en modo de programación y no ejecutar nada. También se usa D9, que es el pin RX del puerto USB: su LED parpadea al subir el programa y puede estorbar la carga.
>
> **Cómo mejorarlo:** conecta ECHO en D5, D6 o D7 y deja D3 libre. Si faltan pines, usa un registro 74HC595, que controla ocho LED con tres pines. Así también se llega a los 10 LED pedidos encadenando dos.

> **ECHO entrega más voltaje del que admite el pin.** Diagrama de conexión y [línea 61](nivel_de_agua/nivel_de_agua.ino#L61).
>
> **Por qué está mal:** el HC-SR04 trabaja a 5 V y su salida también. Los pines del ESP8266 trabajan a 3.3 V. Puede funcionar un tiempo y dañar el pin después.
>
> **Cómo mejorarlo:** agrega un divisor de voltaje con 1 kΩ y 2 kΩ en ECHO.

> **El diagrama y el reporte describen otro equipo.** Marco teórico, materiales y diagrama del reporte.
>
> ![Diagrama con una placa Arduino UNO, seis LED, un buzzer y el sensor ultrasónico](imagenes/diagrama-de-conexion.webp)
>
> **Por qué está mal:** el diagrama muestra un Arduino UNO; el marco teórico, un Arduino R4 WiFi y una pantalla LCD; la lista de materiales, dos microcontroladores y un módulo Bluetooth. El prototipo usa una sola NodeMCU ESP8266, sin pantalla ni Bluetooth. Quien siga el reporte no puede repetir el proyecto. También anuncia cuatro capas y explica tres.
>
> **Cómo mejorarlo:** escribe el reporte a partir del prototipo terminado. La tabla de conexiones de esta página sale directo del código.

### Mejoras opcionales

- Revisa el tipo de buzzer: la lista dice "pasivo", y uno pasivo no suena con `digitalWrite`. Usa uno activo o `tone()`.
- Quita `#include <DHT.h>` de la línea 2: no hay ningún sensor de temperatura.
- Guarda las claves en un archivo aparte, como explica la [guía de la unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#12-proteger-las-claves).
- Promedia cinco mediciones: el agua en movimiento hace saltar la lectura.
- Corrige el dato del sensor: 2 mA es su consumo en reposo. Al medir usa unos 15 mA.
- Configura en ThingsBoard una alarma que avise al celular cuando el nivel baje del 10 %.

### Configuración modificada

- El nombre de la red Wi-Fi, su contraseña y el token del dispositivo se reemplazaron por textos de ejemplo en las líneas 6, 7 y 10. El resto del programa es el original.

## Conceptos para repasar

- [Sensor ultrasónico y porcentaje de llenado](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#8-sensor-ultrasónico)
- [Enviar datos con MQTT y ThingsBoard](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#11-enviar-datos-con-mqtt-y-thingsboard)
- [Los pines de la NodeMCU ESP8266](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#7-los-pines-de-la-nodemcu-esp8266)

[Volver a la materia](../README.md)
