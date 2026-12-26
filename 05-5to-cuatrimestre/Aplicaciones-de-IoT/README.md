# Aplicaciones de IoT

La materia enseña a construir dispositivos que miden el mundo real, envían los datos por internet y reciben órdenes.

**Cuatrimestre:** 5to
**Tecnologías:** Arduino Uno, ESP8266, C++, Python, PHP, MySQL, MQTT, Blynk y Telegram

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Obtener y procesar datos | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Comunicación entre dispositivos | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) · [Examen](Unidad-2/Examenes/1.%20uart-con-botones-y-led/README.md) |
| 3 | Plataformas y proyectos de IoT | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Propuesta de riego automático](Unidad-1/Trabajos/1.%20propuesta-de-riego-automatico/README.md) | Elegir el hardware de un proyecto | Cumple parcialmente |
| 1 | [Lectura y escritura de señales](Unidad-1/Trabajos/2.%20lectura-y-escritura-de-senales/README.md) | Botones, potenciómetros y LEDs | Cumple |
| 1 | [Fotorresistencia y LED](Unidad-1/Trabajos/3.%20fotorresistencia-y-led/README.md) | Sensor de luz y PWM | Cumple parcialmente |
| 1 | [Sensor infrarrojo y relevador](Unidad-1/Trabajos/4.%20sensor-infrarrojo-y-relevador/README.md) | Detectar objetos y activar una carga | Cumple parcialmente |
| 1 | [LED con control remoto infrarrojo](Unidad-1/Trabajos/5.%20control-remoto-infrarrojo/README.md) | Códigos infrarrojos y `millis` | Cumple parcialmente |
| 1 | [Registro en una tarjeta microSD](Unidad-1/Trabajos/6.%20registro-en-microsd/README.md) | SPI y archivos | Cumple parcialmente |
| 1 | [Sensor DHT11 a MySQL](Unidad-1/Trabajos/7.%20sensor-dht11-a-mysql/README.md) | Wi-Fi, PHP y base de datos | Cumple parcialmente |
| 1 | [Análisis con Python](Unidad-1/Trabajos/8.%20analisis-de-datos-con-python/README.md) | pandas y Matplotlib | Cumple parcialmente |
| 2 | [Comunicación serial con la PC](Unidad-2/Trabajos/1.%20comunicacion-serial-con-la-pc/README.md) | Recibir letras desde la computadora | Cumple |
| 2 | [UART entre dos placas](Unidad-2/Trabajos/2.%20uart-entre-dos-placas/README.md) | Enviar y recibir por dos cables | Cumple parcialmente |
| 2 | [I2C: maestro y esclavo](Unidad-2/Trabajos/3.%20i2c-maestro-y-esclavo/README.md) | Direcciones y respuestas | Cumple |
| 2 | [Pantalla OLED](Unidad-2/Trabajos/4.%20pantalla-oled/README.md) | Texto, animaciones e imágenes | Cumple parcialmente |
| 2 | [Temperatura y humedad en OLED](Unidad-2/Trabajos/5.%20temperatura-y-humedad-en-oled/README.md) | Sensor DHT11 y pantalla | Cumple parcialmente |
| 2 | [Petición HTTP POST](Unidad-2/Trabajos/6.%20peticion-http-post/README.md) | Enviar datos a un servidor | Cumple parcialmente |
| 2 | [LED con MQTT](Unidad-2/Trabajos/7.%20led-con-mqtt/README.md) | Publicar y suscribirse | Cumple parcialmente |
| 2 | [UART con botones y LED](Unidad-2/Examenes/1.%20uart-con-botones-y-led/README.md) | Examen: dos placas que se controlan | Cumple parcialmente |
| 3 | [Bot de Telegram](Unidad-3/Trabajos/1.%20bot-de-telegram/README.md) | Controlar una placa desde un chat | Cumple parcialmente |
| 3 | [Termostato con Blynk](Unidad-3/Trabajos/2.%20termostato-con-blynk/README.md) | Proyecto integrador | Cumple parcialmente |

Varios trabajos se hicieron en equipo. Se indica en cada uno.

## Cómo ejecutar los programas

1. Instala [Arduino IDE](https://www.arduino.cc/en/software/).
2. Para las placas ESP8266, agrega esta dirección en **Archivo → Preferencias → Gestor de URLs adicionales**:

   ```text
   http://arduino.esp8266.com/stable/package_esp8266com_index.json
   ```

   Después instala **esp8266** en **Herramientas → Placa → Gestor de tarjetas**.
3. Abre la carpeta del programa. Su nombre es igual al del archivo `.ino`.
4. Si la carpeta tiene `credenciales.example.h`, copia ese archivo con el nombre `credenciales.h` y escribe tus datos.
5. Instala las bibliotecas que indica cada trabajo, elige la placa y el puerto, y sube el programa.

Sin material también se puede practicar en [Wokwi](https://wokwi.com/) o [Tinkercad](https://www.tinkercad.com/circuits).
