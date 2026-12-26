# Unidad 1 — Obtener y procesar datos

Cómo pasar de una medida del mundo real, como la temperatura, a un dato que se puede guardar y analizar.

## Tabla de Contenidos

1. [Qué es el internet de las cosas](#1-qué-es-el-internet-de-las-cosas)
2. [Adquisición de datos](#2-adquisición-de-datos)
3. [Cómo elegir el hardware](#3-cómo-elegir-el-hardware)
4. [Sensores](#4-sensores)
5. [Actuadores](#5-actuadores)
6. [Estructura de un programa](#6-estructura-de-un-programa)
7. [Señales digitales](#7-señales-digitales)
8. [Señales analógicas y PWM](#8-señales-analógicas-y-pwm)
9. [Medir el tiempo](#9-medir-el-tiempo)
10. [Componentes de las prácticas](#10-componentes-de-las-prácticas)
11. [Guardar en una tarjeta microSD](#11-guardar-en-una-tarjeta-microsd)
12. [Guardar en una base de datos](#12-guardar-en-una-base-de-datos)
13. [Analizar los datos con Python](#13-analizar-los-datos-con-python)
14. [Errores frecuentes](#14-errores-frecuentes)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Qué es el internet de las cosas

El internet de las cosas (IoT) conecta objetos físicos a una red para medir, enviar datos y recibir órdenes. Un sistema se divide en tres capas:

```mermaid
flowchart LR
    A[Percepción: sensores y actuadores] --> B[Red: Wi-Fi, Bluetooth, LoRa]
    B --> C[Aplicación: tableros, avisos y órdenes]
    C --> B --> A
```

| Capa | Pregunta que responde | Ejemplo |
|---|---|---|
| Percepción | ¿Qué pasa en el lugar? | Sensor de humedad del suelo |
| Red | ¿Cómo viaja el dato? | Placa ESP8266 con Wi-Fi |
| Aplicación | ¿Qué hago con el dato? | Página que muestra la humedad |

---

## 2. Adquisición de datos

Es el proceso de convertir una señal del mundo real en números que una computadora puede mostrar, guardar y analizar.

El mundo es **analógico**: la temperatura sube poco a poco y pasa por todos los valores intermedios. Las computadoras son **digitales**: solo guardan unos y ceros. Por eso hace falta convertir.

| | Analógico | Digital |
|---|---|---|
| Valores | Continuos | Separados en pasos |
| Ejemplo | Perilla de volumen | Interruptor |
| Fotografía | Rollo de película | Imagen con pixeles |

Intervienen tres elementos:

| Elemento | Función |
|---|---|
| Sensor | Reacciona a una magnitud física |
| Transductor | Convierte esa reacción en una señal eléctrica |
| Transmisor | Ajusta la señal para que se pueda enviar y leer |

```mermaid
flowchart LR
    M[Temperatura] --> S[Sensor] --> T[Transductor: voltaje] --> C[Convertidor analógico a digital] --> P[Programa]
```

Muchos módulos ya incluyen los tres. El DHT11, por ejemplo, entrega el número listo.

---

## 3. Cómo elegir el hardware

Diez puntos que conviene decidir antes de comprar:

| Punto | Qué preguntar |
|---|---|
| 1. Propósito | ¿Qué problema resuelve? ¿Debe medir, procesar, enviar o actuar? |
| 2. Sensores y actuadores | ¿Qué se mide y qué se controla? ¿Con qué precisión y rango? |
| 3. Procesamiento | ¿Basta un microcontrolador o hace falta una computadora pequeña? |
| 4. Conectividad | ¿A qué distancia y con cuántos datos? |
| 5. Energía | ¿Batería, sol o corriente eléctrica? |
| 6. Robustez | ¿Habrá polvo, agua, golpes o calor? |
| 7. Almacenamiento | ¿Los datos se guardan en la placa o en la nube? |
| 8. Costo | ¿Cuánto cuestan el material, el armado y el mantenimiento? |
| 9. Escalabilidad | ¿Se podrán agregar más dispositivos? |
| 10. Disponibilidad | ¿Se consigue el material y sus repuestos? |

### Placas

| Placa | Úsala para | Entradas analógicas | Wi-Fi |
|---|---|---:|---|
| Arduino Uno | Aprender y controlar circuitos | 6 | No |
| ESP8266 (NodeMCU) | Proyectos sencillos con red | 1 | Sí |
| ESP32 | Proyectos con más sensores | Hasta 18 | Sí, y Bluetooth |
| Raspberry Pi | Cámaras, bases de datos o varios programas | 0 | Sí, en casi todas |

### Conexión

| Tecnología | Alcance | Consumo |
|---|---|---|
| Wi-Fi | Una casa u oficina | Alto |
| Bluetooth de bajo consumo | Pocos metros | Bajo |
| Zigbee | Una casa, de aparato en aparato | Bajo |
| LoRa y NB-IoT | Kilómetros, con pocos datos | Bajo |
| 5G y Ethernet | Conexiones rápidas y estables | Alto |

En [Propuesta de riego automático](Trabajos/1.%20propuesta-de-riego-automatico/README.md) se aplican los diez puntos.

---

## 4. Sensores

### Según lo que miden

| Magnitud | Sensores comunes |
|---|---|
| Temperatura | LM35, DS18B20, termistor NTC |
| Temperatura y humedad | DHT11, DHT22, SHT31 |
| Presión del aire | BMP280, BME280 |
| Luz | Fotorresistencia (LDR), BH1750, TSL2561 |
| Distancia | HC-SR04 |
| Movimiento e inclinación | MPU6050, ADXL345 |
| Peso | Celda de carga con HX711 |
| Gas | MQ-7, para monóxido de carbono |
| Contacto de un dedo | TTP223 |

### Según su salida

| Tipo | Qué entrega | Ejemplos |
|---|---|---|
| Analógica | Un voltaje que cambia | LDR, LM35, MQ-7 |
| Digital de dos estados | Encendido o apagado | Sensor infrarrojo de obstáculos |
| Digital con datos | Un número, por un protocolo | DHT11, DS18B20, BMP280 |

### Según su funcionamiento

- **Pasivos:** solo cambian una propiedad, como su resistencia. Hace falta un circuito para medirla. Ejemplos: LDR y termistor.
- **Activos:** se alimentan y entregan una señal lista para leer. Ejemplos: DHT11 y BMP280.

Algunos libros usan estos dos nombres al revés, así que conviene revisar cómo los define cada uno.

También se clasifican por el medio que usan para detectar: ópticos (luz), inductivos (metales), capacitivos (cambios de carga eléctrica) y piezoeléctricos (presión o vibración).

---

## 5. Actuadores

Un actuador hace lo contrario que un sensor: recibe una señal y cambia algo en el mundo.

| Acción | Actuadores | Uso |
|---|---|---|
| Girar a un ángulo | Servomotor SG90 | Mover una compuerta |
| Girar paso a paso | Motor 28BYJ-48 | Impresoras 3D |
| Empujar | Solenoide | Cerraduras eléctricas |
| Conectar otra carga | Relevador | Lámparas y bombas |
| Enfriar o calentar | Celda Peltier | Refrigeradores pequeños |
| Iluminar o mostrar | LED, pantalla OLED | Avisos y datos |
| Sonar | Zumbador (*buzzer*) | Alarmas |

Según su energía pueden ser **eléctricos**, **neumáticos** (aire comprimido) o **hidráulicos** (líquido a presión).

Un pin de la placa entrega muy poca corriente: alcanza para un LED con su resistencia, pero no para un motor. Los motores, bombas y lámparas necesitan un relevador o un transistor, y su propia fuente.

---

## 6. Estructura de un programa

Un programa de Arduino se llama *sketch* y está escrito en C++. Tiene dos funciones obligatorias:

```cpp
#include <DHT.h>       // agrega una biblioteca
#define LED 13         // da un nombre a un valor

void setup() {         // se ejecuta una vez, al encender
  pinMode(LED, OUTPUT);
  Serial.begin(9600);
}

void loop() {          // se repite sin parar
  digitalWrite(LED, HIGH);
  delay(1000);
  digitalWrite(LED, LOW);
  delay(1000);
}
```

`setup` prepara los pines y las bibliotecas. `loop` contiene el trabajo de la placa.

| Tipo | Guarda | Detalle |
|---|---|---|
| `bool` | `true` o `false` | |
| `char` | Un carácter, como `'a'` | Lleva comillas simples |
| `int` | Números enteros | De -32 768 a 32 767 en Arduino Uno. En ESP8266, hasta unos 2147 millones |
| `long` | Enteros grandes | |
| `unsigned long` | Enteros grandes sin signo | El tipo de `millis()` |
| `float` | Números con decimales | |

El **monitor serie** muestra lo que escribe la placa con `Serial.print`. Es la forma más sencilla de revisar un programa. Su velocidad debe ser igual a la de `Serial.begin`.

---

## 7. Señales digitales

Solo tienen dos estados: `HIGH`, que es el voltaje de la placa, y `LOW`, que es 0 V. Un Arduino Uno trabaja a 5 V y un ESP8266, a 3.3 V.

| Función | Qué hace |
|---|---|
| `pinMode(pin, modo)` | Configura el pin como `INPUT`, `INPUT_PULLUP` u `OUTPUT` |
| `digitalRead(pin)` | Devuelve `HIGH` o `LOW` |
| `digitalWrite(pin, valor)` | Pone el pin en `HIGH` o `LOW` |

### Resistencia *pull-up*

Un pin que no está conectado a nada lee valores al azar. Una resistencia *pull-up* lo mantiene en `HIGH` hasta que el botón lo une con GND. `INPUT_PULLUP` activa una que ya está dentro de la placa.

```mermaid
flowchart LR
    V[Voltaje] --> R[Resistencia interna] --> P((Pin)) --> B[Botón] --> G[GND]
```

| Botón | Lectura |
|---|---|
| Suelto | `HIGH` |
| Presionado | `LOW` |

Ejemplo: [lectura y escritura de señales](Trabajos/2.%20lectura-y-escritura-de-senales/README.md).

---

## 8. Señales analógicas y PWM

### Leer

`analogRead(pin)` convierte un voltaje en un número de 0 a 1023, porque usa 10 bits y 2¹⁰ = 1024 valores.

En un Arduino Uno, cada paso vale 5 V ÷ 1024 ≈ 0.0049 V. Una lectura de 512 son unos 2.5 V.

### Escribir

Los pines no pueden entregar un voltaje intermedio. `analogWrite` lo imita con **PWM**: enciende y apaga el pin muy rápido, y cambia la parte del tiempo que pasa encendido.

| Valor | Tiempo encendido | LED |
|---:|---:|---|
| 0 | 0 % | Apagado |
| 64 | 25 % | Tenue |
| 127 | 50 % | Medio |
| 255 | 100 % | Máximo |

En Arduino Uno solo funciona en los pines marcados con `~`: 3, 5, 6, 9, 10 y 11.

### Cambiar de escala

La lectura llega a 1023 y la escritura a 255. `map` convierte de un rango a otro:

```cpp
int lectura = analogRead(A0);
int brillo = map(lectura, 0, 1023, 0, 255);
analogWrite(9, brillo);
```

En las versiones anteriores a la 3 del soporte para ESP8266, `analogWrite` llegaba a 1023. Si el LED se ve muy tenue, agrega `analogWriteRange(255);` en `setup`.

---

## 9. Medir el tiempo

| Función | Qué hace |
|---|---|
| `delay(ms)` | Detiene el programa esos milisegundos |
| `delayMicroseconds(us)` | Lo detiene esos microsegundos |
| `millis()` | Dice cuántos milisegundos lleva encendida la placa |

Durante un `delay`, la placa no lee botones ni mensajes. Para repetir una tarea sin detener lo demás se usa `millis`:

```cpp
unsigned long anterior = 0;

void loop() {
  if (millis() - anterior >= 500) {
    anterior = millis();
    // esta parte se repite cada medio segundo
  }
  // aquí se pueden leer botones todo el tiempo
}
```

`millis` vuelve a cero después de unos 50 días. La resta sigue dando el resultado correcto si las variables son `unsigned long`.

El trabajo [LED con control remoto](Trabajos/5.%20control-remoto-infrarrojo/README.md) muestra la diferencia: con `delay`, el botón de apagado dejó de funcionar.

---

## 10. Componentes de las prácticas

### Fotorresistencia (LDR)

Su resistencia baja cuando hay más luz. Un pin no mide resistencia, solo voltaje; por eso se arma un **divisor de voltaje** con otra de 10 kΩ. El voltaje del punto medio va a la entrada analógica.

### Sensor infrarrojo de obstáculos

Un LED emite luz infrarroja y un receptor mide la que rebota. Detecta objetos de unos milímetros a pocos centímetros. El color y el material influyen, así que no sirve para medir distancias.

### Control remoto infrarrojo

El calor y el sol también emiten infrarrojo. Para distinguirse, el control hace parpadear su luz unas 38 000 veces por segundo (38 kHz). El receptor solo atiende esa frecuencia y entrega el código de cada botón. No atraviesa paredes.

### Relevador

Es un interruptor movido por un electroimán. Separa el circuito de la placa del circuito de la carga.

| Terminal | Significado |
|---|---|
| COM | Contacto común |
| NO (*normally open*) | Abierto en reposo; se une a COM al activarlo |
| NC (*normally closed*) | Cerrado en reposo; se separa al activarlo |

Muchos módulos se activan con `LOW`.

### Sensor ultrasónico HC-SR04

Envía un sonido que no se escucha y mide cuánto tarda el eco:

```text
distancia en cm = tiempo en microsegundos × 0.034 ÷ 2
```

Se divide entre 2 porque el sonido va y regresa. Un eco de 1000 microsegundos corresponde a 17 cm.

---

## 11. Guardar en una tarjeta microSD

Una tarjeta es barata, tiene mucho espacio y no necesita internet. Se conecta por **SPI**:

| Línea | Función |
|---|---|
| MOSI | De la placa al módulo |
| MISO | Del módulo a la placa |
| SCK | Reloj que marca el ritmo |
| CS | Elige con qué dispositivo hablar; se activa en `LOW` |

El orden siempre es el mismo:

```cpp
File archivo = SD.open("datos.txt", FILE_WRITE);
if (archivo) {
  archivo.println(analogRead(A0));
  archivo.close();
}
```

Si falta `close()`, los datos pueden perderse y la memoria se agota. Ejemplo: [registro en microSD](Trabajos/6.%20registro-en-microsd/README.md).

---

## 12. Guardar en una base de datos

Una base de datos permite reunir las lecturas de muchos dispositivos, buscarlas por fecha y conservar un historial.

La placa no se conecta directamente a MySQL. Habla con un servidor web, que revisa los datos y los guarda:

```mermaid
flowchart LR
    E[ESP8266] -- HTTP --> A[Servidor web con PHP] -- SQL --> M[(MySQL)]
    M --> P[Análisis y gráficas]
```

**XAMPP** instala Apache, PHP y MySQL en una computadora para hacer pruebas. Las páginas se guardan en `C:\xampp\htdocs\`.

El dato que llega del dispositivo nunca se debe pegar en la consulta. En [Sensor DHT11 a MySQL](Trabajos/7.%20sensor-dht11-a-mysql/README.md) hay un ejemplo del problema y su corrección.

---

## 13. Analizar los datos con Python

**Jupyter Notebook** permite escribir código por partes, llamadas *celdas*, y ver el resultado de cada una junto con textos y gráficas.

| Biblioteca | Uso |
|---|---|
| pandas | Leer y resumir tablas |
| Matplotlib | Hacer gráficas |
| Seaborn | Gráficas estadísticas con menos código |

```bash
pip install jupyter pandas matplotlib seaborn
jupyter notebook
```

Leer un archivo y obtener el promedio de cada minuto:

```python
import pandas as pd

df = pd.read_csv("datos.csv")
df["fecha"] = pd.to_datetime(df["fecha"], format="%d/%m/%Y %H:%M")
print(df.groupby("fecha")["temperatura"].mean())
```

Las celdas comparten variables. Si se ejecutan en desorden, una puede usar un valor viejo. Antes de entregar, conviene usar **Restart & Run All**.

Ejemplo: [análisis de temperatura y humedad](Trabajos/8.%20analisis-de-datos-con-python/README.md).

---

## 14. Errores frecuentes

| Error | Qué pasa | Solución |
|---|---|---|
| Unir texto y número con `+` | Sale el texto cortado | Usar dos `Serial.print` |
| Conectar un LED sin resistencia | Se quema el LED o el pin | Agregar 220 Ω |
| Conectar un motor directo al pin | La placa se reinicia o se daña | Usar un relevador o transistor con su propia fuente |
| Olvidar la tierra común | Lecturas al azar | Unir los GND de todos los circuitos |
| Esperar con `delay` | No responden los botones | Usar `millis` |
| Conectar una señal de 5 V a un ESP8266 | Se puede dañar el pin | Usar un convertidor de nivel |
| Velocidad distinta en el monitor | Aparecen símbolos | Igualar los baudios |
| Escribir la contraseña del Wi-Fi en el programa | Se publica al compartirlo | Guardarla en un archivo aparte que no se suba |

---

## 15. Preguntas de repaso

<details>
<summary>¿Por qué un botón con `INPUT_PULLUP` lee `LOW` al presionarlo?</summary>

La resistencia interna mantiene el pin en `HIGH`. Al presionar, el botón lo conecta con GND y baja a 0 V.

</details>

<details>
<summary>Si `analogRead` devuelve 307 en un Arduino Uno, ¿qué voltaje hay?</summary>

307 × 5 ÷ 1024 ≈ 1.5 V.

</details>

<details>
<summary>¿Para qué sirve la segunda resistencia junto a una LDR?</summary>

Forma un divisor de voltaje. Así, el cambio de resistencia se convierte en un cambio de voltaje que el pin puede medir.

</details>

<details>
<summary>¿Por qué no se controla una bomba directamente con un pin?</summary>

Necesita más corriente de la que entrega el pin. Se usa un relevador o un transistor, con otra fuente.

</details>

<details>
<summary>¿Qué ventaja tiene `millis` sobre `delay`?</summary>

Permite contar el tiempo sin detener el programa, así que la placa sigue atendiendo botones y mensajes.

</details>

<details>
<summary>¿Qué diferencia hay entre los contactos NO y NC?</summary>

NO está abierto hasta que se activa el relevador. NC está cerrado y se abre al activarlo.

</details>

<details>
<summary>¿Cuándo conviene una microSD y cuándo una base de datos?</summary>

La microSD sirve sin internet y para un solo dispositivo. La base de datos, para consultar desde cualquier lugar y reunir varios dispositivos.

</details>

<details>
<summary>Un eco del HC-SR04 tarda 580 microsegundos. ¿A qué distancia está el objeto?</summary>

580 × 0.034 ÷ 2 ≈ 9.9 cm.

</details>

---

## 16. Para profundizar

- [Referencia del lenguaje de Arduino](https://docs.arduino.cc/language-reference/).
- [Documentación de ESP8266 para Arduino](https://arduino-esp8266.readthedocs.io/).
- [Simulador Wokwi](https://wokwi.com/).
- [Circuitos en Tinkercad](https://www.tinkercad.com/circuits).
- [Primeros pasos con pandas](https://pandas.pydata.org/docs/getting_started/index.html).
- [Trabajos de la unidad](Trabajos/README.md).

[Volver a la materia](../README.md)
