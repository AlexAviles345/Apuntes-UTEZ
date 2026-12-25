# Principios para la IoT

La materia recorre el camino de un dispositivo conectado: las leyes de la electricidad, los sensores y las placas, la programación y el envío de datos a internet.

**Cuatrimestre:** 4to
**Tecnologías:** ESP8266 (NodeMCU), Arduino, C++, MIT App Inventor y ThingsBoard

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Fundamentos de electricidad y circuitos | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Hardware, sensores y comunicación | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) · [Examen](Unidad-2/Examenes/1.%20led-por-bluetooth/README.md) |
| 3 | Programación de la placa y datos en la nube | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 1 a 3 | Proyecto integrador | [Monitor de nivel de agua](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Ley de Ohm](Unidad-1/Trabajos/1.%20ley-de-ohm/README.md) | Circuitos en serie y en paralelo | Cumple parcialmente |
| 1 | [Leyes de Kirchhoff](Unidad-1/Trabajos/2.%20leyes-de-kirchhoff/README.md) | Método de mallas y método de nodos | Cumple |
| 1 | [Práctica de la ley de Ohm](Unidad-1/Trabajos/3.%20practica-ley-de-ohm/README.md) | Montaje en protoboard y mediciones | Cumple parcialmente |
| 2 | [Hardware abierto y sistemas embebidos](Unidad-2/Trabajos/1.%20hardware-abierto/README.md) | Conceptos, características y ejemplos | Cumple parcialmente |
| 2 | [Sensores, actuadores y microcontroladores](Unidad-2/Trabajos/2.%20sensores-y-actuadores/README.md) | Clasificación y ejemplos | Cumple parcialmente |
| 2 | [LED por Bluetooth](Unidad-2/Examenes/1.%20led-por-bluetooth/README.md) | Examen: circuito y aplicación móvil | Cumple parcialmente |
| 3 | [LED y lectura digital](Unidad-3/Trabajos/1.%20led-y-lectura-digital/README.md) | Salidas, entradas y monitor serie | Cumple parcialmente |
| 3 | [Señales analógicas y semáforo](Unidad-3/Trabajos/2.%20analogicas-y-semaforo/README.md) | Potenciómetro, PWM y secuencias | Cumple parcialmente |
| 3 | [Ciclos y monitor serie](Unidad-3/Trabajos/3.%20ciclos-y-monitor-serie/README.md) | `for`, `while`, `switch` y órdenes | Cumple parcialmente |
| 3 | [Alarma de parque](Unidad-3/Trabajos/4.%20alarma-de-parque/README.md) | Sensor ultrasónico y buzzer | No cumple |
| 1 a 3 | [Monitor de nivel de agua](Proyecto-integrador/README.md) | Sistema completo con panel en la nube | Cumple parcialmente |

## Cómo ejecutar los programas

| Tipo | Qué necesitas | Cómo se inicia |
|---|---|---|
| Programas `.ino` | [Arduino IDE](https://www.arduino.cc/en/software), el paquete **esp8266** y una placa NodeMCU | Abrir el archivo, elegir la placa y el puerto, y subirlo |
| Aplicación `.aia` | Una cuenta de [MIT App Inventor](https://appinventor.mit.edu/) y un celular con Android | *Proyectos → Importar proyecto (.aia)* |

La instalación paso a paso está en la [guía de la unidad 2](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide). Sin placa se puede comprobar que un programa compila con el botón *Verificar*.
