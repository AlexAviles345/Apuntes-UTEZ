# Unidad 3 — Programación de la placa y datos en la nube

Con el circuito armado falta decirle qué hacer. Esta unidad va del primer LED que parpadea a un dispositivo que mide, decide sin detenerse y envía sus datos a un panel en internet.

## Tabla de Contenidos

1. [Estructura de un programa](#1-estructura-de-un-programa)
2. [Entradas y salidas digitales](#2-entradas-y-salidas-digitales)
3. [El rebote de un botón](#3-el-rebote-de-un-botón)
4. [Señales analógicas y PWM](#4-señales-analógicas-y-pwm)
5. [Esperar sin detener el programa](#5-esperar-sin-detener-el-programa)
6. [Ciclos dentro de loop](#6-ciclos-dentro-de-loop)
7. [Órdenes desde el monitor serie](#7-órdenes-desde-el-monitor-serie)
8. [Sensor ultrasónico](#8-sensor-ultrasónico)
9. [Buzzer activo y pasivo](#9-buzzer-activo-y-pasivo)
10. [Conectarse a Wi-Fi](#10-conectarse-a-wi-fi)
11. [Enviar datos con MQTT y ThingsBoard](#11-enviar-datos-con-mqtt-y-thingsboard)
12. [Proteger las claves](#12-proteger-las-claves)
13. [Encontrar errores](#13-encontrar-errores)
14. [Preguntas de repaso](#14-preguntas-de-repaso)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Estructura de un programa

```cpp
const int LED = D5;          // nombres para los pines

void setup() {               // una sola vez, al encender
  pinMode(LED, OUTPUT);
}

void loop() {                // se repite sin parar
  digitalWrite(LED, HIGH);
  delay(1000);               // 1000 ms = 1 segundo
  digitalWrite(LED, LOW);
  delay(1000);
}
```

| Parte | Para qué sirve |
|---|---|
| Constantes y variables globales | Lo que usan varias funciones |
| `setup()` | Configurar pines, monitor serie y conexiones |
| `loop()` | Leer, decidir y actuar |

---

## 2. Entradas y salidas digitales

| Instrucción | Qué hace |
|---|---|
| `pinMode(pin, OUTPUT)` | El pin entrega voltaje |
| `pinMode(pin, INPUT)` | El pin lee; sin nada conectado, el valor cambia al azar |
| `pinMode(pin, INPUT_PULLUP)` | El pin lee y una resistencia interna lo mantiene en alto |
| `digitalWrite(pin, HIGH)` | 3.3 V en el pin |
| `digitalRead(pin)` | Devuelve `HIGH` (1) o `LOW` (0) |

Con `INPUT_PULLUP` el botón va entre el pin y tierra, y la lectura queda **invertida**:

| Botón | Lectura |
|---|---|
| Suelto | `HIGH` |
| Presionado | `LOW` |

Para no confundirse, conviene guardar la respuesta con un nombre claro:

```cpp
const int BOTON = D6, LED = D5;

void setup() {
  pinMode(BOTON, INPUT_PULLUP);
  pinMode(LED, OUTPUT);
}

void loop() {
  bool presionado = digitalRead(BOTON) == LOW;
  digitalWrite(LED, presionado ? HIGH : LOW);
}
```

---

## 3. El rebote de un botón

Al presionar un botón, sus láminas metálicas chocan y se separan varias veces en unos milisegundos. El programa ve muchas pulsaciones en lugar de una. Se soluciona ignorando los cambios que ocurren demasiado pronto:

```cpp
const int BOTON = D6, LED = D5;
bool encendido = false;
int anterior = HIGH;
unsigned long ultimoCambio = 0;

void setup() {
  pinMode(BOTON, INPUT_PULLUP);
  pinMode(LED, OUTPUT);
}

void loop() {
  int lectura = digitalRead(BOTON);
  if (lectura != anterior && millis() - ultimoCambio > 30) {
    ultimoCambio = millis();
    anterior = lectura;
    if (lectura == LOW) {          // solo al presionar
      encendido = !encendido;
      digitalWrite(LED, encendido ? HIGH : LOW);
    }
  }
}
```

---

## 4. Señales analógicas y PWM

**Leer.** `analogRead(A0)` devuelve un número de 0 a 1023. En la NodeMCU, 1023 corresponde a unos 3.3 V:

```math
V = \text{lectura} \cdot \frac{3.3}{1023}
```

**Escribir.** La placa no puede entregar 1.65 V. Lo que hace es encender y apagar el pin muy rápido: eso es **PWM**. El *ciclo de trabajo* es la parte del tiempo que está encendido.

| Instrucción | Ciclo de trabajo | En un LED |
|---|:---:|---|
| `analogWrite(LED, 0)` | 0 % | Apagado |
| `analogWrite(LED, 127)` | 50 % | Brillo intermedio |
| `analogWrite(LED, 255)` | 100 % | Encendido |

```cpp
const int LED = D5;

void setup() {
  pinMode(LED, OUTPUT);
  analogWriteRange(255);   // evita diferencias entre versiones del núcleo
}

void loop() {
  int lectura = analogRead(A0);
  analogWrite(LED, map(lectura, 0, 1023, 0, 255));   // la perilla controla el brillo
}
```

> [!NOTE]
> El núcleo ESP8266 usa el rango 0 a 255 desde la versión 3. En las anteriores era 0 a 1023, así que el mismo programa daba otro brillo.

---

## 5. Esperar sin detener el programa

`delay(5000)` detiene todo durante 5 segundos: no se leen botones, no se mide y se puede perder la conexión. La alternativa es anotar la hora y preguntar si ya pasó el tiempo:

```cpp
const int LED = D5;
const unsigned long INTERVALO = 1000;
unsigned long anterior = 0;
bool encendido = false;

void setup() {
  pinMode(LED, OUTPUT);
}

void loop() {
  if (millis() - anterior >= INTERVALO) {
    anterior = millis();
    encendido = !encendido;
    digitalWrite(LED, encendido ? HIGH : LOW);
  }
  // aquí se puede leer un botón o un sensor sin esperar
}
```

`millis()` devuelve los milisegundos desde que encendió la placa. Se guarda en `unsigned long`. La resta `millis() - anterior` sigue siendo correcta incluso cuando el contador vuelve a cero, unos 49 días después.

| | `delay` | `millis` |
|---|---|---|
| Dificultad | Muy fácil | Requiere una variable más |
| Hace otras cosas mientras espera | No | Sí |
| Conviene para | Pruebas cortas | Cualquier programa con botones, sensores o red |

---

## 6. Ciclos dentro de loop

`loop()` ya es un ciclo. Uno adicional sirve para repetir algo un número fijo de veces:

```cpp
const int LED = D5;

void setup() {
  pinMode(LED, OUTPUT);
}

void loop() {
  for (int i = 0; i < 3; i++) {   // i nace y muere aquí
    digitalWrite(LED, HIGH);
    delay(200);
    digitalWrite(LED, LOW);
    delay(200);
  }
  delay(2000);
}
```

> [!IMPORTANT]
> Declara el contador dentro del `for`. Si es global, conserva su último valor y el ciclo solo funciona la primera vez que corre `loop()`.

| Empieza en | Condición | Vueltas |
|---|---|---|
| 0 | `i < 15` | 15 |
| 0 | `i <= 15` | 16 |

---

## 7. Órdenes desde el monitor serie

```cpp
const int LED = D5;

void setup() {
  Serial.begin(9600);
  pinMode(LED, OUTPUT);
}

void loop() {
  if (Serial.available() == 0) return;      // no llegó nada

  char orden = toupper(Serial.read());      // acepta mayúscula y minúscula
  switch (orden) {
    case 'A':
      digitalWrite(LED, HIGH);
      break;
    case 'B':
      digitalWrite(LED, LOW);
      break;
    case '\n':
    case '\r':
      break;                                // Enter: se ignora
    default:
      Serial.println("Orden desconocida");
  }
}
```

Sin `Serial.available()`, la lectura devuelve −1 en cada vuelta y el caso `default` se ejecuta miles de veces.

---

## 8. Sensor ultrasónico

El HC-SR04 envía un sonido de 40 kHz y mantiene su pin ECHO en alto el tiempo que tarda en regresar.

```math
d = \frac{t \cdot 0.034}{2}
```

`d` en centímetros, `t` en microsegundos y 0.034 cm/µs es la velocidad del sonido. Se divide entre dos porque el sonido va y vuelve.

```cpp
const int TRIG = D6, ECHO = D5;

float medirCm() {
  digitalWrite(TRIG, LOW);
  delayMicroseconds(5);
  digitalWrite(TRIG, HIGH);
  delayMicroseconds(10);
  digitalWrite(TRIG, LOW);

  unsigned long t = pulseIn(ECHO, HIGH, 25000);
  if (t == 0) return -1;      // no hubo eco
  return t * 0.034 / 2;
}

void setup() {
  Serial.begin(9600);
  pinMode(TRIG, OUTPUT);
  pinMode(ECHO, INPUT);
}

void loop() {
  float cm = medirCm();
  if (cm < 0) Serial.println("Sin eco");
  else Serial.println(cm);
  delay(60);                  // deja apagar el eco anterior
}
```

| Dato | Valor |
|---|---|
| Rango | 2 a 400 cm |
| Alimentación | 5 V |
| Corriente al medir | Unos 15 mA |
| Ángulo de detección | Unos 15° |

- **ECHO entrega 5 V.** La placa trabaja a 3.3 V: usa un divisor con 1 kΩ y 2 kΩ.
- **Un 0 no es "muy cerca".** `pulseIn` devuelve 0 cuando no hubo respuesta.
- Para medir líquidos, la superficie debe estar tranquila y al menos a 2 cm del sensor.

**De distancia a porcentaje.** Con el sensor en la tapa, menos distancia significa más líquido:

```math
\text{nivel} = \frac{d_{\text{vacío}} - d}{d_{\text{vacío}} - d_{\text{lleno}}} \cdot 100
```

Si el recipiente vacío mide 25 cm y lleno 5 cm, una lectura de 15 cm es 50 %.

---

## 9. Buzzer activo y pasivo

| | Activo | Pasivo |
|---|---|---|
| Por dentro | Tiene su propio oscilador | Solo la lámina que vibra |
| Suena con | `digitalWrite(pin, HIGH)` | `tone(pin, frecuencia)` |
| Tonos | Uno | Cualquiera |
| Se apaga con | `digitalWrite(pin, LOW)` | `noTone(pin)` |

Con `digitalWrite`, un buzzer pasivo solo hace un clic.

```cpp
const int BUZZER = D1;

void setup() {
  pinMode(BUZZER, OUTPUT);
}

void loop() {
  tone(BUZZER, 1000);   // 1000 Hz
  delay(200);
  noTone(BUZZER);
  delay(800);
}
```

---

## 10. Conectarse a Wi-Fi

```cpp
#include <ESP8266WiFi.h>

const char* RED = "NOMBRE_DE_TU_RED";
const char* CLAVE = "CLAVE_DE_TU_RED";

void setup() {
  Serial.begin(9600);
  WiFi.mode(WIFI_STA);              // se conecta a una red, no crea otra
  WiFi.begin(RED, CLAVE);
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.println(WiFi.localIP());
}

void loop() {}
```

- El ESP8266 solo usa redes de **2.4 GHz**.
- No funciona en redes que piden usuario y clave en una página web.
- La placa se reconecta sola si la red vuelve. No hace falta llamar a `WiFi.begin` una y otra vez.

---

## 11. Enviar datos con MQTT y ThingsBoard

**MQTT** es un protocolo ligero para dispositivos. Nadie habla directo con nadie: todos pasan por un *broker*.

```mermaid
flowchart LR
    P["Placa: publica nivel = 60"] --> B["Broker"]
    B --> D["Panel suscrito"]
    B --> C["Celular suscrito"]
```

| Palabra | Significado |
|---|---|
| Broker | El servidor que recibe y reparte los mensajes |
| Publicar | Enviar un mensaje a un tema |
| Suscribirse | Pedir los mensajes de un tema |
| Tema (*topic*) | El nombre del canal, por ejemplo `v1/devices/me/telemetry` |

**ThingsBoard** es una plataforma de IoT que incluye el broker, guarda los datos y los muestra en paneles.

1. Crea un dispositivo en la plataforma y copia su **token de acceso**: identifica a la placa.
2. La placa se conecta y publica en formato JSON: `{"nivel": 60}`.
3. En un panel, agrega un indicador que lea la clave `nivel`.

Se puede hacer con cualquier biblioteca de MQTT. Con PubSubClient:

```cpp
#include <ESP8266WiFi.h>
#include <PubSubClient.h>
#include "claves.h"        // RED, CLAVE, SERVIDOR y TOKEN

WiFiClient red;
PubSubClient mqtt(red);
unsigned long ultimoEnvio = 0, ultimoIntento = 0;

void setup() {
  Serial.begin(9600);
  WiFi.mode(WIFI_STA);
  WiFi.begin(RED, CLAVE);
  mqtt.setServer(SERVIDOR, 1883);
}

void loop() {
  if (WiFi.status() != WL_CONNECTED) return;

  if (!mqtt.connected()) {
    if (millis() - ultimoIntento > 5000) {        // un intento cada 5 s, sin detenerse
      ultimoIntento = millis();
      mqtt.connect("nivel-de-agua", TOKEN, "");   // el token va como usuario
    }
    return;
  }

  mqtt.loop();                                    // mantiene viva la conexión
  if (millis() - ultimoEnvio > 5000) {
    ultimoEnvio = millis();
    char mensaje[32];
    snprintf(mensaje, sizeof(mensaje), "{\"nivel\": %d}", 60);
    mqtt.publish("v1/devices/me/telemetry", mensaje);
  }
}
```

> [!TIP]
> Envía cada varios segundos o cuando el valor cambie. Una medición por segundo casi siempre es más de lo necesario y las cuentas gratuitas tienen límites.

---

## 12. Proteger las claves

La contraseña del Wi-Fi y el token no deben quedar en el programa que se comparte. Se guardan en un archivo aparte:

```cpp
// claves.h — no se sube al repositorio
#pragma once
const char* RED = "NOMBRE_DE_TU_RED";
const char* CLAVE = "CLAVE_DE_TU_RED";
const char* SERVIDOR = "mqtt.thingsboard.cloud";
const char* TOKEN = "TOKEN_DEL_DISPOSITIVO";
```

1. Agrega `claves.h` al `.gitignore`.
2. Sube un `claves.example.h` con los nombres y sin los valores.
3. Si una clave ya se publicó, borrarla del archivo no basta: queda en el historial. **Cámbiala.**

El puerto 1883 viaja sin cifrar. Para un producto real se usa el 8883 con TLS.

---

## 13. Encontrar errores

| Lo que ves | Qué revisar |
|---|---|
| `was not declared in this scope` | Falta declarar la variable o el nombre está mal escrito |
| `expected ';' before…` | Falta un punto y coma en la línea **anterior** |
| Símbolos extraños en el monitor | La velocidad no coincide |
| La placa no arranca con el sensor conectado | Algo está en D3, D4 o D8 |
| La placa se reinicia sola | `loop()` tarda demasiado sin un `delay` o `yield`, o falta corriente |
| Un botón cambia solo | Falta `INPUT_PULLUP` |
| Siempre mide 0 | No llega el eco: revisa los cables y los 5 V |
| No aparece el puerto | Cable solo de carga o falta el controlador USB |

**Método:** prueba cada componente con su propio programa, únelos de dos en dos y muestra en el monitor serie los valores que usa cada decisión.

---

## 14. Preguntas de repaso

<details>
<summary>1. Con INPUT_PULLUP, ¿qué se lee cuando el botón está suelto?</summary>

`HIGH`. La resistencia interna mantiene el pin en alto hasta que el botón lo une con tierra.
</details>

<details>
<summary>2. ¿Por qué un semáforo hecho con delay no se apaga al soltar el botón?</summary>

Porque durante cada `delay` la placa no ejecuta nada más, ni siquiera la lectura del botón.
</details>

<details>
<summary>3. ¿Qué hace analogWrite(LED, 64) con el rango de 0 a 255?</summary>

Mantiene el pin encendido la cuarta parte del tiempo: el LED brilla poco.
</details>

<details>
<summary>4. ¿Por qué se divide entre dos en la fórmula del sensor ultrasónico?</summary>

Porque el tiempo medido incluye la ida y el regreso del sonido.
</details>

<details>
<summary>5. El sensor devuelve 0. ¿El objeto está pegado?</summary>

No. Significa que no se recibió eco. El programa debe tratarlo como un caso aparte.
</details>

<details>
<summary>6. ¿Qué papel tiene el broker en MQTT?</summary>

Recibe lo que publican los dispositivos y lo reparte a quienes están suscritos a ese tema.
</details>

<details>
<summary>7. Subiste por error el token de un dispositivo. ¿Basta con borrarlo del archivo?</summary>

No. Sigue en el historial del repositorio. Hay que generar uno nuevo en la plataforma.
</details>

<details>
<summary>8. ¿Qué nivel tiene un tanque de 25 cm si el sensor mide 20 cm y lleno mide 5 cm?</summary>

(25 − 20) / (25 − 5) · 100 = 25 %.
</details>

---

## 15. Para profundizar

- [Referencia del núcleo ESP8266: pines, PWM y tiempo](https://arduino-esp8266.readthedocs.io/en/latest/reference.html)
- [Wi-Fi en el ESP8266](https://arduino-esp8266.readthedocs.io/en/latest/esp8266wifi/readme.html)
- [Parpadear sin delay — Arduino](https://docs.arduino.cc/built-in-examples/digital/BlinkWithoutDelay/)
- [API MQTT de dispositivos — ThingsBoard](https://thingsboard.io/docs/reference/mqtt-api/)
- [Fundamentos de MQTT](https://mqtt.org/getting-started/)
- Siguiente tema: [Proyecto integrador — Monitor de nivel de agua](../Proyecto-integrador/README.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
