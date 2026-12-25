# Unidad 2 — Hardware, sensores y comunicación

Un dispositivo de IoT percibe algo, decide qué hacer, actúa y se comunica. Esta unidad presenta las piezas que hacen cada parte y la forma en que se hablan entre ellas.

## Tabla de Contenidos

1. [Qué es el internet de las cosas](#1-qué-es-el-internet-de-las-cosas)
2. [Hardware abierto](#2-hardware-abierto)
3. [Sistemas embebidos](#3-sistemas-embebidos)
4. [Sensores](#4-sensores)
5. [Actuadores](#5-actuadores)
6. [Microcontroladores y placas](#6-microcontroladores-y-placas)
7. [Los pines de la NodeMCU ESP8266](#7-los-pines-de-la-nodemcu-esp8266)
8. [Comunicación serial](#8-comunicación-serial)
9. [Bluetooth con el módulo HC-05](#9-bluetooth-con-el-módulo-hc-05)
10. [Una aplicación con App Inventor](#10-una-aplicación-con-app-inventor)
11. [Preparar el Arduino IDE](#11-preparar-el-arduino-ide)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Qué es el internet de las cosas

Es la conexión de objetos físicos a una red para que envíen datos o reciban órdenes sin que una persona intervenga cada vez. Se organiza en capas:

| Capa | Qué hace | Ejemplo |
|---|---|---|
| Percepción | Toma datos del entorno o actúa sobre él | Sensor ultrasónico, LED, buzzer |
| Red | Lleva los datos | Wi-Fi, Bluetooth, MQTT |
| Aplicación | Guarda, muestra y avisa | Un panel en la nube, una aplicación móvil |

```mermaid
flowchart LR
    S["Sensor"] --> M["Microcontrolador"]
    M --> A["Actuador"]
    M <-->|"Wi-Fi o Bluetooth"| N["Nube o celular"]
    N --> P["Persona"]
```

---

## 2. Hardware abierto

Es un objeto físico cuyo diseño se publica con una licencia que permite **estudiarlo, modificarlo, fabricarlo y venderlo**. Lo define la *Open Source Hardware Association* (OSHWA).

| Se comparte | Ejemplo |
|---|---|
| Esquemas eléctricos y diseño de la placa | Arduino Uno |
| Planos de piezas | RepRap, una impresora 3D que fabrica parte de sus propias piezas |
| Lista de materiales e instrucciones | Kits educativos |

Que el diseño sea abierto no significa que la placa sea gratis: se paga la fabricación. Tampoco significa que todos sus chips sean abiertos.

---

## 3. Sistemas embebidos

Un sistema embebido es una computadora hecha para **una función específica** dentro de un aparato más grande: una lavadora, un cajero, un marcapasos.

| | Computadora personal | Sistema embebido |
|---|---|---|
| Tareas | Muchas | Una o pocas |
| Memoria | Gigabytes | Kilobytes o megabytes |
| Consumo | Decenas de watts | Miliwatts a pocos watts |
| Arranque | Segundos o minutos | Casi inmediato |
| Interfaz | Teclado y pantalla | A veces solo un LED |

Sus cuatro partes son sensores, microcomputadora, actuadores y software.

---

## 4. Sensores

Un sensor convierte una magnitud física en una señal eléctrica.

| Según… | Tipos |
|---|---|
| La señal que entregan | **Digital:** dos estados o datos codificados. **Analógica:** cualquier valor en un rango |
| Lo que miden | Distancia, luz, temperatura, humedad, presión, movimiento, campo magnético |

| Sensor | Mide | Señal | Alimentación |
|---|---|---|---|
| Botón | Si está presionado | Digital | La del pin |
| Potenciómetro | Posición de una perilla | Analógica | 3.3 V |
| HC-SR04 | Distancia de 2 a 400 cm | Duración de un pulso | 5 V |
| DHT11 | Temperatura y humedad | Digital codificada | 3.3 a 5 V |
| PIR | Movimiento de personas | Digital | 5 V |

**Palabras que describen un sensor**

- **Rango:** los valores mínimo y máximo que puede medir.
- **Resolución:** el cambio más pequeño que distingue.
- **Exactitud:** qué tan cerca está del valor real.
- **Precisión:** qué tan parecidas son varias lecturas seguidas.

---

## 5. Actuadores

Un actuador convierte una orden eléctrica en una acción física.

| Actuador | Acción | Cómo se controla |
|---|---|---|
| LED | Luz | Un pin en alto o bajo, o PWM para el brillo |
| Buzzer activo | Un tono fijo | Un pin en alto o bajo: ya genera el sonido por dentro |
| Buzzer pasivo | Tonos distintos | Necesita una señal que oscile: `tone()` |
| Relevador | Abre o cierra otro circuito | Un pin, con su transistor o módulo |
| Servomotor | Gira a un ángulo | Pulsos de 1 a 2 ms |

Por su energía también se clasifican en eléctricos, neumáticos (aire), hidráulicos (líquido), térmicos y mecánicos.

> [!WARNING]
> Un pin entrega unos cuantos miliamperes. Un motor o un relevador no se conecta directo: se usa un transistor o un módulo con su propia alimentación.

---

## 6. Microcontroladores y placas

Un **microcontrolador** es un chip con procesador, memoria y entradas y salidas. Una **placa de desarrollo** es la tarjeta que lo hace fácil de usar: agrega el conector USB, el regulador de voltaje y los pines.

| Placa | Chip | Voltaje de los pines | Wi-Fi | Bluetooth | Entradas analógicas |
|---|---|---|:---:|:---:|:---:|
| Arduino Uno R3 | ATmega328P | 5 V | No | No | 6 |
| NodeMCU | ESP8266 | 3.3 V | Sí | No | 1 |
| ESP32 DevKit | ESP32 | 3.3 V | Sí | Sí | Hasta 18 |
| Raspberry Pi Pico | RP2040 | 3.3 V | No (la Pico W, sí) | No (la Pico W, sí) | 3 |

El ESP8266 no tiene Bluetooth: por eso se le agrega un módulo como el HC-05.

---

## 7. Los pines de la NodeMCU ESP8266

El nombre impreso en la placa (D1, D2…) no es el número del chip (GPIO). En el código usa el nombre impreso.

| Pin | GPIO | ¿Se puede usar libremente? |
|---|:---:|---|
| D0 | 16 | Sí, pero sin interrupciones ni `INPUT_PULLUP` |
| D1 | 5 | Sí |
| D2 | 4 | Sí |
| D3 | 0 | Con cuidado: debe estar en **alto** al encender |
| D4 | 2 | Con cuidado: debe estar en **alto** al encender; suele tener el LED de la placa |
| D5 | 14 | Sí |
| D6 | 12 | Sí |
| D7 | 13 | Sí |
| D8 | 15 | Con cuidado: debe estar en **bajo** al encender |
| RX (D9) | 3 | Lo usa el puerto USB para recibir |
| TX (D10) | 1 | Lo usa el puerto USB para enviar |
| A0 | — | Única entrada analógica, de 0 a 1023 |

> [!IMPORTANT]
> Si un sensor conectado a D3, D4 o D8 fuerza el nivel contrario al encender, la placa **no arranca el programa**. Empieza siempre por D1, D2, D5, D6 y D7.

Otros límites que conviene recordar:

- Los pines trabajan a 3.3 V. Una señal de 5 V necesita un divisor de voltaje.
- Cada pin entrega como máximo 12 mA.
- **3V** entrega 3.3 V. **VU** o **VIN** entrega los 5 V del USB.

---

## 8. Comunicación serial

Los datos se envían un bit tras otro por un cable, y otro cable sirve para la respuesta.

- **TX** transmite y **RX** recibe. Se conectan **cruzados**: TX de uno con RX del otro.
- Los dos equipos comparten tierra (GND).
- Los dos usan la misma velocidad en baudios. Si no coincide, se leen símbolos sin sentido.

```cpp
void setup() {
  Serial.begin(9600);
}

void loop() {
  if (Serial.available() > 0) {   // ¿llegó algo?
    char letra = Serial.read();   // lee un carácter
    Serial.print("Recibi: ");
    Serial.println(letra);
  }
}
```

La placa ya usa su puerto serial para el USB. Cuando hace falta otro, `SoftwareSerial` crea uno en dos pines libres:

```cpp
#include <SoftwareSerial.h>

SoftwareSerial bluetooth(D1, D2);  // RX, TX

void setup() {
  Serial.begin(9600);
  bluetooth.begin(9600);
}

void loop() {
  if (bluetooth.available()) Serial.write(bluetooth.read());
  if (Serial.available()) bluetooth.write(Serial.read());
}
```

Este programa es un puente: lo que escribes en el monitor serie llega al módulo, y su respuesta aparece en la pantalla.

---

## 9. Bluetooth con el módulo HC-05

Bluetooth conecta dos equipos cercanos por radio en la banda de 2.4 GHz. El HC-05 convierte esa conexión en un puerto serial.

| Pin del módulo | Se conecta a |
|---|---|
| VCC | 5 V (VU en la NodeMCU) |
| GND | G |
| TXD | El pin que recibe en la placa, por ejemplo D1 |
| RXD | El pin que envía en la placa, por ejemplo D2 |
| EN o KEY | En alto solo para configurarlo |

**Configurarlo con comandos AT.** Se enciende el módulo con EN en alto (o con su botón presionado) y se le habla a **38400** baudios, terminando cada línea con salto de línea y retorno de carro.

| Comando | Para qué sirve |
|---|---|
| `AT` | Comprobar que responde: contesta `OK` |
| `AT+NAME?` | Consultar el nombre |
| `AT+NAME=MiModulo` | Cambiar el nombre |
| `AT+UART=9600,0,0` | Velocidad, bits de parada y paridad |
| `AT+ROLE?` | Consultar el papel |
| `AT+ROLE=0` | Esclavo: espera a que lo conecten |
| `AT+ROLE=1` | Maestro: busca y se conecta |
| `AT+ADDR?` | Consultar su dirección |
| `AT+CMODE=0` | Conectarse solo a una dirección fija |
| `AT+BIND=1234,56,ABCDEF` | Dirección del módulo al que se conectará, separada con comas |

Para unir dos placas, una se configura como maestro con la dirección de la otra. Para usar un celular, el módulo se queda como esclavo.

---

## 10. Una aplicación con App Inventor

[MIT App Inventor](https://appinventor.mit.edu/) crea aplicaciones de Android uniendo bloques. Para hablar con el HC-05 se necesitan:

| Componente | Función |
|---|---|
| Selector de lista | Mostrar los equipos emparejados y elegir uno |
| Cliente Bluetooth | Conectar, enviar y recibir. No se ve en pantalla |
| Botones | Enviar una letra por cada acción |
| Notificador | Avisar si se conectó o no |

```mermaid
flowchart TD
    A["Abrir la aplicación"] --> B["Pedir permisos de Bluetooth"]
    B --> C["Elegir el módulo de la lista"]
    C --> D{"¿Conectó?"}
    D -->|"Sí"| E["Habilitar DESCONECTAR y los botones"]
    D -->|"No"| F["Avisar y permitir otro intento"]
    E --> G["Cada botón envía su letra"]
```

Antes de enviar, conviene revisar `ClienteBluetooth1.Conectado`. Si se cambia la imagen sin revisar, la pantalla muestra algo que quizá no ocurrió.

---

## 11. Preparar el Arduino IDE

1. Instala el [Arduino IDE](https://www.arduino.cc/en/software).
2. En *Archivo → Preferencias → Gestor de URLs adicionales de tarjetas*, agrega:

```text
https://arduino.esp8266.com/stable/package_esp8266com_index.json
```

3. En *Herramientas → Placa → Gestor de tarjetas*, busca **esp8266** e instálalo.
4. Elige la placa **NodeMCU 1.0 (ESP-12E Module)** y el puerto donde apareció.
5. Si no aparece ningún puerto, falta el controlador del chip USB de la placa, que suele ser CH340 o CP2102. También revisa que el cable sea de datos y no solo de carga.

Todo programa tiene dos funciones: `setup()` se ejecuta una vez al encender y `loop()` se repite sin parar.

---

## 12. Preguntas de repaso

<details>
<summary>1. ¿Cuál es la diferencia entre un sensor y un actuador?</summary>

El sensor convierte algo físico en una señal eléctrica. El actuador convierte una señal eléctrica en algo físico.
</details>

<details>
<summary>2. ¿Una placa NodeMCU es un microcontrolador?</summary>

No. Es una placa de desarrollo. El microcontrolador es el chip ESP8266 que lleva montado.
</details>

<details>
<summary>3. ¿Por qué una ESP8266 necesita un HC-05 y una ESP32 no?</summary>

Porque el ESP8266 solo tiene Wi-Fi. El ESP32 incluye Wi-Fi y Bluetooth.
</details>

<details>
<summary>4. ¿Cómo se conectan TX y RX entre dos equipos?</summary>

Cruzados: TX de uno con RX del otro, y las tierras unidas.
</details>

<details>
<summary>5. El monitor serie muestra símbolos extraños. ¿Qué revisas primero?</summary>

Que la velocidad elegida en el monitor sea la misma de `Serial.begin()`.
</details>

<details>
<summary>6. ¿Por qué conviene no usar D3 para la señal de un sensor?</summary>

Porque ese pin (GPIO0) debe estar en alto al encender. Si el sensor lo mantiene en bajo, la placa entra en modo de programación y no ejecuta el programa.
</details>

<details>
<summary>7. ¿Qué diferencia hay entre un buzzer activo y uno pasivo?</summary>

El activo suena con solo recibir voltaje. El pasivo necesita una señal que oscile, como la de `tone()`.
</details>

---

## 13. Para profundizar

- [Documentación del núcleo ESP8266 para Arduino](https://arduino-esp8266.readthedocs.io/en/latest/)
- [Referencia del lenguaje Arduino](https://docs.arduino.cc/language-reference/)
- [Definición de hardware de fuente abierta — OSHWA](https://www.oshwa.org/definition/)
- [Bluetooth en App Inventor](https://ai2.appinventor.mit.edu/reference/components/connectivity.html)
- Siguiente tema: [Unidad 3 — Programación de la placa y datos en la nube](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
