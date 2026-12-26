# Unidad 2 — Comunicación entre dispositivos

Cómo se pasan datos una placa, sus módulos, otras placas y un servidor.

## Tabla de Contenidos

1. [Tipos de comunicación](#1-tipos-de-comunicación)
2. [UART](#2-uart)
3. [I2C](#3-i2c)
4. [Pantalla OLED](#4-pantalla-oled)
5. [HTTP](#5-http)
6. [MQTT](#6-mqtt)
7. [Proteger las credenciales](#7-proteger-las-credenciales)
8. [Errores frecuentes](#8-errores-frecuentes)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Tipos de comunicación

| Criterio | Opción | Significado |
|---|---|---|
| Cantidad de líneas | Serial | Los bits van uno tras otro por la misma línea |
| | Paralela | Varios bits viajan a la vez, cada uno por su línea |
| Ritmo | Asíncrona | Los dos lados acuerdan una velocidad |
| | Síncrona | Una línea de reloj marca cada bit |
| Dirección | Half duplex | Se habla por turnos |
| | Full duplex | Los dos hablan al mismo tiempo |

Los tres protocolos más usados entre una placa y sus módulos:

| | UART | I2C | SPI |
|---|---|---|---|
| Líneas, además de GND | 2 | 2 | 4 |
| Ritmo | Asíncrono | Síncrono | Síncrono |
| Dirección | Full duplex | Half duplex | Full duplex |
| Dispositivos | 2 | Hasta 112 con direcciones de 7 bits | Uno por cada línea CS |
| Velocidad habitual | 9600 a 115 200 bit/s | 100 000 a 400 000 bit/s | Varios millones de bit/s |
| Ejemplo | Monitor serie | Pantalla OLED | Tarjeta microSD |

---

## 2. UART

Es la comunicación de dos equipos por dos cables. Van **cruzados**: el que transmite (TX) se conecta al que recibe (RX).

```mermaid
flowchart LR
    A[TX de la placa A] --> B[RX de la placa B]
    C[TX de la placa B] --> D[RX de la placa A]
    E[GND de A] --- F[GND de B]
```

Cada carácter se envía con un bit de inicio, ocho de datos y uno de fin. A 9600 baudios, eso permite unos 960 caracteres por segundo.

| Instrucción | Qué hace |
|---|---|
| `Serial.begin(9600)` | Inicia el puerto con esa velocidad |
| `Serial.available()` | Dice cuántos caracteres han llegado |
| `Serial.read()` | Lee uno; devuelve -1 si no hay |
| `Serial.write('a')` | Envía un byte |
| `Serial.println(x)` | Envía un texto con salto de línea |

```cpp
if (Serial.available()) {
  char dato = Serial.read();
  Serial.println(dato);
}
```

### Un segundo puerto

El Arduino Uno tiene un solo puerto y lo comparte con el cable USB. `SoftwareSerial` crea otro en los pines que elijas:

```cpp
#include <SoftwareSerial.h>
SoftwareSerial otraPlaca(8, 9);   // RX, TX

void setup() {
  otraPlaca.begin(9600);
}
```

Como se imita con programación, conviene usar 9600 baudios.

Los datos que llegan esperan en una memoria de 64 caracteres. Si el programa tarda en leerlos, los nuevos se pierden. Ejemplos: [UART entre dos placas](Trabajos/2.%20uart-entre-dos-placas/README.md) y [examen de la unidad](Examenes/1.%20uart-con-botones-y-led/README.md).

---

## 3. I2C

Conecta muchos dispositivos con las mismas dos líneas: **SDA**, para los datos, y **SCL**, para el reloj. Un **maestro** dirige y los **esclavos** contestan cuando se les llama por su dirección. En textos recientes se llaman *controller* y *target*.

| Placa | SDA | SCL |
|---|---|---|
| Arduino Uno | A4 | A5 |
| ESP8266 (NodeMCU) | D2 | D1 |

| Instrucción | Quién la usa | Qué hace |
|---|---|---|
| `Wire.begin()` | Maestro | Inicia el bus |
| `Wire.begin(0x27)` | Esclavo | Inicia el bus con su dirección |
| `Wire.beginTransmission(dir)` | Maestro | Empieza un envío |
| `Wire.write(dato)` | Ambos | Agrega un byte |
| `Wire.endTransmission()` | Maestro | Envía y devuelve 0 si alguien contestó |
| `Wire.requestFrom(dir, n)` | Maestro | Pide *n* bytes |
| `Wire.available()` | Ambos | Dice cuántos bytes quedan por leer |
| `Wire.read()` | Ambos | Lee un byte |
| `Wire.onReceive(f)` | Esclavo | Ejecuta `f` cuando recibe datos |
| `Wire.onRequest(f)` | Esclavo | Ejecuta `f` cuando le piden datos |

`onReceive` y `onRequest` son **interrupciones**: detienen el programa un instante. Deben ser cortas y no usar `Serial.print` ni `delay`.

Si no conoces la dirección de un módulo, usa el [escáner I2C](Trabajos/4.%20pantalla-oled/README.md). Prueba todas y muestra las que contestan. Dos módulos con la misma dirección no pueden compartir las líneas.

---

## 4. Pantalla OLED

La SSD1306 es una pantalla de 128 × 64 puntos que se conecta por I2C, casi siempre en la dirección `0x3C`. Cada punto emite su propia luz.

```cpp
#include <Wire.h>
#include <Adafruit_GFX.h>
#include <Adafruit_SSD1306.h>

Adafruit_SSD1306 display(128, 64, &Wire, -1);

void setup() {
  if (!display.begin(SSD1306_SWITCHCAPVCC, 0x3C)) {
    while (true) delay(1000);
  }
  display.clearDisplay();
  display.setTextSize(2);
  display.setTextColor(WHITE);
  display.setCursor(0, 0);
  display.print("Hola");
  display.display();
}

void loop() {}
```

Las instrucciones dibujan en la memoria. Nada se ve hasta llamar a `display.display()`.

| Tamaño | Ancho y alto de cada letra | Letras por renglón |
|---:|---|---:|
| 1 | 6 × 8 | 21 |
| 2 | 12 × 16 | 10 |
| 3 | 18 × 24 | 7 |
| 4 | 24 × 32 | 5 |

Una imagen se convierte en una lista de bytes, donde cada bit es un punto. Hay herramientas como [image2cpp](https://javl.github.io/image2cpp/) que lo hacen. Se guarda con `PROGMEM` para no llenar la memoria RAM.

---

## 5. HTTP

Es el protocolo de las páginas web. El dispositivo hace una petición y el servidor contesta.

| | GET | POST |
|---|---|---|
| Uso | Pedir información | Enviar información |
| Dónde van los datos | En la dirección | En el cuerpo |
| Ejemplo | `/datos?dia=5` | `user=ana&edad=20` |

```cpp
#include <ESP8266WiFi.h>
#include <ESP8266HTTPClient.h>

WiFiClient cliente;
HTTPClient http;

http.begin(cliente, "http://192.168.1.100/index.php");
http.addHeader("Content-Type", "application/x-www-form-urlencoded");
int codigo = http.POST("temp=25.5&hum=60");

if (codigo == 200) {
  Serial.println(http.getString());
}
http.end();
```

| Código | Significado |
|---|---|
| 200 | Correcto |
| 400 | Los datos no son válidos |
| 404 | La página no existe |
| 500 | Falló el servidor |
| Negativo | La placa no pudo conectarse |

Para que otra computadora de la red se conecte, usa su dirección IP. `localhost` siempre es el propio equipo, y para la placa sería la placa misma.

Ejemplo: [petición HTTP POST](Trabajos/6.%20peticion-http-post/README.md).

---

## 6. MQTT

Es un protocolo ligero de mensajes, pensado para dispositivos con poca memoria o mala conexión. Todos se conectan a un servidor llamado **broker**.

```mermaid
flowchart LR
    S1[Sensor de la sala] -- casa/sala/temp --> B((Broker))
    S2[Sensor del patio] -- casa/patio/temp --> B
    B -- casa/# --> P[Tablero]
    B -- casa/sala/temp --> V[Ventilador]
```

| Concepto | Significado |
|---|---|
| Publicar | Enviar un mensaje a un tema |
| Suscribirse | Pedir los mensajes de un tema |
| Tema (*topic*) | Nombre con niveles separados por `/` |
| `+` | Reemplaza un nivel: `casa/+/temp` |
| `#` | Reemplaza todos los niveles que siguen: `casa/#` |

La **calidad del servicio** (QoS) dice cuánto se esfuerza en entregar cada mensaje:

| QoS | Entrega | Uso |
|---:|---|---|
| 0 | Como máximo una vez | Lecturas frecuentes |
| 1 | Al menos una vez; puede repetirse | Avisos |
| 2 | Exactamente una vez | Órdenes que no deben repetirse |

| | HTTP | MQTT |
|---|---|---|
| Quién empieza | Siempre el dispositivo | El broker entrega en cuanto hay un mensaje |
| Conexión | Suele abrirse en cada petición | Permanece abierta |
| Mejor para | Consultar páginas y APIs | Órdenes y lecturas en tiempo real |

Un broker público sirve para practicar, pero cualquiera puede leer y publicar. Un sistema real necesita usuario, contraseña y TLS. Ejemplo: [LED con MQTT](Trabajos/7.%20led-con-mqtt/README.md).

---

## 7. Proteger las credenciales

La red, las contraseñas y los tokens no deben quedar en el programa que se comparte. En estos trabajos se guardan en `credenciales.h`:

```cpp
#pragma once
#define WIFI_SSID "nombre-de-tu-red"
#define WIFI_PASSWORD "contraseña-de-tu-red"
```

El programa solo las usa por su nombre:

```cpp
#include "credenciales.h"
WiFi.begin(WIFI_SSID, WIFI_PASSWORD);
```

`credenciales.h` está en `.gitignore`. En el repositorio solo se publica `credenciales.example.h`, con valores de ejemplo.

---

## 8. Errores frecuentes

| Error | Qué pasa | Solución |
|---|---|---|
| Conectar TX con TX | No llega nada | Cruzar los cables |
| No unir las tierras | Llegan caracteres al azar | Conectar GND con GND |
| Leer sin preguntar por `available()` | Aparece un símbolo extraño | Leer solo si hay datos |
| Usar `delay` largos | Se pierden mensajes | Usar `millis` |
| Olvidar `display.display()` | La pantalla no cambia | Llamarla al terminar de dibujar |
| Escribir `localhost` en la placa | No encuentra el servidor | Usar la dirección IP de la computadora |
| Repetir el identificador en MQTT | Los dispositivos se desconectan entre sí | Dar uno distinto a cada uno |
| No llamar a `client.loop()` | No llegan mensajes | Ejecutarla en cada vuelta |

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre comunicación síncrona y asíncrona?</summary>

La síncrona tiene una línea de reloj que marca cada bit. En la asíncrona, los dos lados acuerdan la velocidad antes de empezar.

</details>

<details>
<summary>¿Por qué I2C puede usar solo dos cables para varios módulos?</summary>

Cada módulo tiene una dirección. El maestro la envía al inicio y solo contesta el que la reconoce.

</details>

<details>
<summary>¿Qué devuelve `Serial.read()` si no hay datos?</summary>

Devuelve -1. Por eso primero se consulta `Serial.available()`.

</details>

<details>
<summary>¿Cuántas letras de tamaño 2 caben en un renglón de la pantalla?</summary>

Cada letra ocupa 12 puntos: 128 ÷ 12 = 10 letras completas.

</details>

<details>
<summary>¿Cuánto ocupa una imagen de 128 × 64 en blanco y negro?</summary>

8192 puntos ÷ 8 bits = 1024 bytes.

</details>

<details>
<summary>¿Cuándo conviene MQTT en lugar de HTTP?</summary>

Cuando el dispositivo debe recibir órdenes de inmediato o enviar muchos mensajes pequeños.

</details>

<details>
<summary>¿Qué temas recibe quien se suscribe a `casa/+/temp`?</summary>

`casa/sala/temp` y `casa/patio/temp`, pero no `casa/sala/hum` ni `casa/piso1/sala/temp`.

</details>

---

## 10. Para profundizar

- [Biblioteca Wire de Arduino](https://docs.arduino.cc/language-reference/en/functions/communication/wire/).
- [Guía de la pantalla SSD1306](https://learn.adafruit.com/monochrome-oled-breakouts).
- [Biblioteca GFX de Adafruit](https://learn.adafruit.com/adafruit-gfx-graphics-library).
- [Conceptos de MQTT](https://www.hivemq.com/mqtt/).
- [Biblioteca PubSubClient](https://github.com/knolleary/pubsubclient).
- [Trabajos de la unidad](Trabajos/README.md).

[Volver a la materia](../README.md)
