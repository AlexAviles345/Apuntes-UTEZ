# Unidad 3 — Plataformas y proyectos de IoT

Cómo mostrar los datos, dar órdenes desde el teléfono y armar un sistema completo.

## Tabla de Contenidos

1. [Plataformas de IoT](#1-plataformas-de-iot)
2. [Blynk](#2-blynk)
3. [Bots de Telegram](#3-bots-de-telegram)
4. [Cómo funciona un termostato](#4-cómo-funciona-un-termostato)
5. [Diseñar para las fallas](#5-diseñar-para-las-fallas)
6. [Dos ideas para practicar](#6-dos-ideas-para-practicar)
7. [Errores frecuentes](#7-errores-frecuentes)
8. [Preguntas de repaso](#8-preguntas-de-repaso)
9. [Para profundizar](#9-para-profundizar)

---

## 1. Plataformas de IoT

Una plataforma recibe los datos de los dispositivos, los guarda, los muestra y permite enviar órdenes. Evita programar todo eso desde cero.

| Plataforma | Se usa para | Forma de conexión |
|---|---|---|
| Blynk | Aplicaciones de teléfono sin programarlas | Biblioteca propia |
| ThingsBoard | Tableros y reglas; se puede instalar en un servidor propio | MQTT y HTTP |
| Arduino Cloud | Proyectos con placas Arduino y ESP | Biblioteca propia |
| Telegram | Avisos y órdenes por chat | API por HTTPS |

Antes de elegir una, revisa cuántos dispositivos y mensajes permite gratis, si se pueden exportar los datos y qué pasa si el servicio cierra.

---

## 2. Blynk

### Conceptos

| Concepto | Significado |
|---|---|
| Plantilla | Describe un tipo de dispositivo y su tablero |
| Dispositivo | Una placa concreta creada con la plantilla |
| Token | Contraseña con la que la placa se identifica |
| Pin virtual | Canal numerado para enviar y recibir valores, como V0 |
| Widget | Elemento del tablero: medidor, interruptor o deslizador |

Un pin virtual no es un pin físico. V0 puede llevar la temperatura aunque el sensor esté conectado en D4.

### Programa base

```cpp
#include "credenciales.h"      // plantilla, token y red
#define BLYNK_PRINT Serial
#include <ESP8266WiFi.h>
#include <BlynkSimpleEsp8266.h>

BlynkTimer timer;

void enviarDatos() {
  Blynk.virtualWrite(V0, analogRead(A0));
}

BLYNK_WRITE(V1) {              // se ejecuta al cambiar V1 en el tablero
  digitalWrite(D5, param.asInt());
}

void setup() {
  pinMode(D5, OUTPUT);
  Blynk.begin(BLYNK_AUTH_TOKEN, WIFI_SSID, WIFI_PASSWORD);
  timer.setInterval(2000L, enviarDatos);
}

void loop() {
  Blynk.run();
  timer.run();
}
```

| Instrucción | Qué hace |
|---|---|
| `Blynk.virtualWrite(pin, valor)` | Envía un valor al tablero |
| `BLYNK_WRITE(pin)` | Recibe un valor del tablero |
| `Blynk.syncVirtual(pin)` | Pide el último valor guardado |
| `timer.setInterval(ms, función)` | Repite una función sin detener el programa |

`loop` debe quedar libre. Un `delay` ahí corta la conexión con Blynk.

---

## 3. Bots de Telegram

Un bot es una cuenta de Telegram controlada por un programa. La placa pregunta cada cierto tiempo si hay mensajes nuevos, los atiende y contesta.

```mermaid
flowchart LR
    U[Persona] --> T[Servidor de Telegram]
    E[ESP8266] -- ¿Hay mensajes? --> T
    T -- /focoSalaOn --> E
    E -- Luz encendida --> T --> U
```

1. **BotFather** crea el bot y entrega un token.
2. Cada conversación tiene un número, el `chat_id`.
3. El programa compara ese número para obedecer solo a su dueño.

El token da control total del bot. Quien lo tenga puede leer los mensajes y contestar en su nombre.

Ejemplo: [bot de Telegram para luces y alarma](Trabajos/1.%20bot-de-telegram/README.md).

---

## 4. Cómo funciona un termostato

Mide la temperatura, la compara con la deseada y decide qué equipo encender:

```mermaid
flowchart TD
    A[Leer la temperatura] --> B{¿Es mayor que la deseada más el margen?}
    B -- Sí --> C[Encender el aire]
    B -- No --> D{¿Es menor que la deseada menos el margen?}
    D -- Sí --> E[Encender el calefactor]
    D -- No --> F[Seguir como estaba hasta llegar a la deseada]
    C --> A
    E --> A
    F --> A
```

### Histéresis

Es la diferencia entre el punto donde se enciende un equipo y el punto donde se apaga. Sin ella, una variación de una décima lo prende y apaga a cada momento.

| Temperatura deseada: 25 °C | Sin margen | Con margen de 0.5 °C |
|---|---|---|
| Sube a 25.1 | Enciende el aire | No hace nada |
| Sube a 25.5 | Encendido | Enciende el aire |
| Baja a 25.0 | Lo apaga | Lo apaga |
| Baja a 24.9 | Enciende el calefactor | No hace nada |

Los equipos con compresor también necesitan descansar unos minutos entre cada encendido.

### Modos

| Modo | Quién decide |
|---|---|
| Automático | El programa, según la temperatura |
| Manual | La persona, con un botón o desde el teléfono |

---

## 5. Diseñar para las fallas

Un sistema que controla aparatos debe quedar en un estado seguro cuando algo sale mal:

| Falla | Riesgo | Qué hacer |
|---|---|---|
| El sensor deja de responder | Se decide con un dato viejo | Contar las fallas y apagar todo |
| No hay internet | El programa se queda esperando | Seguir trabajando en el lugar y conectarse después |
| Se va la luz | Los equipos arrancan todos juntos | Definir el estado de los pines antes de configurarlos |
| La placa se traba | Un equipo queda encendido | Usar un *watchdog*, que la reinicia |
| Alguien consigue el token | Controla los aparatos | Cambiarlo y revisar quién da cada orden |

### Pines que se deben evitar en ESP8266

Al encender, la placa revisa algunos pines para decidir cómo arrancar:

| Pin | Condición al encender |
|---|---|
| D3 (GPIO 0) | Debe estar en `HIGH`; en `LOW` espera un programa nuevo |
| D4 (GPIO 2) | Debe estar en `HIGH` |
| D8 (GPIO 15) | Debe estar en `LOW` |

D1, D2, D5, D6 y D7 no tienen esa restricción.

---

## 6. Dos ideas para practicar

### Sistema de climatización

- Muestra la temperatura en una pantalla y en el teléfono.
- Un LED azul y un ventilador representan el aire; un LED rojo y otro ventilador, el calefactor.
- En automático decide según la temperatura deseada. En manual, la persona usa un botón para cada equipo.

Está resuelto en [termostato con Blynk](Trabajos/2.%20termostato-con-blynk/README.md).

### Control de la calidad del aire

- Mide el CO₂ y lo muestra en una pantalla y en una gráfica por tiempo.
- Si pasa del límite, abre una ventila con un servomotor, enciende un LED rojo y suena una alarma cada medio segundo durante 10 segundos.
- Con aire limpio, el LED es verde.
- En manual, la ventila se mueve con un potenciómetro.
- Sin internet, la pantalla sigue funcionando.

Los sensores económicos, como el MQ-135, solo dan una idea aproximada. Para medir CO₂ se necesita uno como el MH-Z19 o el SCD40.

---

## 7. Errores frecuentes

| Error | Qué pasa | Solución |
|---|---|---|
| Publicar el token | Otras personas controlan el dispositivo | Cancelarlo y crear otro |
| Usar `delay` en `loop` con Blynk | Se corta la conexión | Usar `BlynkTimer` |
| Enviar datos en cada vuelta | Se agotan los mensajes gratuitos | Enviar cada pocos segundos |
| Comparar decimales con `==` | Casi nunca son iguales | Usar un margen |
| Avisar mientras dura la alarma | Llegan decenas de mensajes | Avisar solo cuando cambia |
| Suponer que `LOW` apaga el relevador | Trabaja al revés | Revisar si el módulo se activa con `LOW` |

---

## 8. Preguntas de repaso

<details>
<summary>¿Qué es un pin virtual?</summary>

Un canal de Blynk para enviar o recibir un valor. No corresponde a un pin físico de la placa.

</details>

<details>
<summary>¿Para qué sirve la histéresis en un termostato?</summary>

Evita que un equipo se encienda y apague a cada momento cuando la temperatura está cerca de la deseada.

</details>

<details>
<summary>¿Por qué un bot debe revisar el `chat_id`?</summary>

Porque cualquier persona puede escribirle. Al compararlo, solo obedece a su dueño.

</details>

<details>
<summary>¿Qué debe hacer el sistema si el sensor falla?</summary>

Dejar de decidir con el último dato, apagar los equipos y avisar.

</details>

<details>
<summary>¿Por qué es mejor `BlynkTimer` que `delay`?</summary>

Repite tareas sin detener el programa, así que la conexión sigue activa.

</details>

<details>
<summary>¿Qué pasa si D3 está en `LOW` al encender un ESP8266?</summary>

La placa entra en el modo para recibir un programa y no ejecuta el que ya tiene.

</details>

---

## 9. Para profundizar

- [Documentación de Blynk](https://docs.blynk.io/en).
- [API de bots de Telegram](https://core.telegram.org/bots/api).
- [Biblioteca UniversalTelegramBot](https://github.com/witnessmenow/Universal-Arduino-Telegram-Bot).
- [Documentación de ThingsBoard](https://thingsboard.io/docs/).
- [Seguridad en IoT, de OWASP](https://owasp.org/www-project-internet-of-things/).
- [Trabajos de la unidad](Trabajos/README.md).

[Volver a la materia](../README.md)
