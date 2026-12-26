# Comunicación serial con la PC

Enciende tres LEDs con letras que se escriben en la computadora.

## Objetivo

| Requisito | Estado |
|---|---|
| Recibir una letra desde el monitor serie | Cumple |
| Encender un LED con cada letra | Cumple |
| Apagar todos con otra letra | Cumple |

## Cómo funciona

La computadora y la placa se comunican por el cable USB, una letra a la vez:

| Letra | Acción |
|---|---|
| `a` | Enciende el LED de D2 |
| `b` | Enciende el LED de D3 |
| `c` | Enciende el LED de D4 |
| `d` | Apaga los tres |

`Serial.available()` avisa si hay datos. Solo entonces se leen con `Serial.read()`, así que el programa nunca trabaja con una letra vacía.

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre [ProtocoloSerial_Microcontrolador_PC](ProtocoloSerial_Microcontrolador_PC/ProtocoloSerial_Microcontrolador_PC.ino) y súbelo a una placa ESP8266 (NodeMCU). Después abre el monitor serie a 9600 baudios, escribe una letra y presiona Enter.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Se enviaron las cuatro letras, una mayúscula y varias letras juntas.

### Lo que está bien

- Revisa `available()` antes de leer.
- Devuelve la letra recibida, lo que ayuda a confirmar que llegó.
- Ignora sin problema las letras que no conoce y el salto de línea que agrega el monitor.

### Mejoras opcionales

- Aceptar también mayúsculas con `entrada = tolower(Serial.read());`. Ahora `A` no hace nada.
- Avisar cuando la letra no corresponde a ninguna opción.
- D3 y D4 son pines que el ESP8266 revisa al arrancar. Con otros componentes podrían impedir que inicie; D5, D6 y D7 son más seguros.

## Conceptos para repasar

- Comunicación serial asíncrona
- Baudios
- `Serial.available` y `Serial.read`

[Volver a los trabajos](../README.md)
