# Comunicación UART entre dos placas

Dos placas se mandan caracteres por dos cables. Cada una enciende sus LEDs según el número que recibe de la otra.

## Objetivo

| Requisito | Estado |
|---|---|
| Enviar datos a la otra placa | Cumple |
| Encender un LED según el dato recibido | Cumple parcialmente: responde cada 8 segundos y pierde datos |
| Mostrar lo recibido en el monitor | Cumple parcialmente: también muestra lecturas vacías |

## Cómo funciona

```mermaid
flowchart LR
    subgraph A[Placa A]
      A1[TX]
      A2[RX]
      A3[GND]
    end
    subgraph B[Placa B]
      B1[RX]
      B2[TX]
      B3[GND]
    end
    A1 --> B1
    B2 --> A2
    A3 --- B3
```

Los cables van cruzados: lo que una transmite (TX), la otra lo recibe (RX). El cable de tierra (GND) también es necesario, porque da la misma referencia de voltaje a las dos.

| Programa | Qué hace |
|---|---|
| [comunicacion_uart_leds](comunicacion_uart_leds/comunicacion_uart_leds.ino) | Recibe `1`, `2` o `3` para encender un LED y `7` para apagarlos. Envía `4`, `5`, `6` y `0` |
| [intercambio_datos_microcontroladores](intercambio_datos_microcontroladores/intercambio_datos_microcontroladores.ino) | Primera prueba: envía la letra `a` sin parar |

`SoftwareSerial` crea otro puerto serie en los pines que se elijan. Así, el puerto principal queda libre para el monitor.

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. `comunicacion_uart_leds` usa pines de ESP8266 e `intercambio_datos_microcontroladores`, de Arduino Uno. Si una placa trabaja a 5 V y la otra a 3.3 V, usa un convertidor de nivel entre ellas.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Durante diez minutos simulados, la otra placa envió un dato cada 2 segundos.

### Lo que está bien

- El puerto del monitor y el de la otra placa están separados.
- La opción `7` apaga todos los LEDs.
- Se envían caracteres (`'4'`) y no números, así que se leen igual en el monitor.

### Errores y cómo corregirlos

> **Se pierden datos.** [comunicacion_uart_leds.ino](comunicacion_uart_leds/comunicacion_uart_leds.ino#L46-L53), líneas 46 a 53.
> **Por qué está mal:** cada vuelta espera 8 segundos con `delay` y lee un solo dato, pero en ese tiempo llegan cuatro. La memoria del puerto guarda 64: se llenó a los 176 segundos, y en diez minutos se perdieron 162 datos.
> **Cómo mejorarlo:** leer todo lo que haya llegado y enviar cada 2 segundos con `millis`:
>
> ```cpp
> const char MENSAJES[] = {'4', '5', '6', '0'};
> int turno = 0;
> unsigned long ultimoEnvio = 0;
>
> void loop() {
>   while (mySerial.available()) {
>     atender(mySerial.read());
>   }
>
>   if (millis() - ultimoEnvio >= 2000) {
>     ultimoEnvio = millis();
>     mySerial.write(MENSAJES[turno]);
>     turno = (turno + 1) % 4;
>   }
> }
> ```

> **Se lee aunque no haya datos.** [comunicacion_uart_leds.ino](comunicacion_uart_leds/comunicacion_uart_leds.ino#L24), líneas 24 y 42.
> **Por qué está mal:** `read()` devuelve -1 cuando no hay nada. Guardado en un `char` se vuelve el carácter 255, que el monitor muestra como un símbolo extraño.
> **Cómo mejorarlo:** preguntar antes con `if (mySerial.available())`.

> **La velocidad es muy alta para SoftwareSerial.** [comunicacion_uart_leds.ino](comunicacion_uart_leds/comunicacion_uart_leds.ino#L14), línea 14, e [intercambio_datos_microcontroladores.ino](intercambio_datos_microcontroladores/intercambio_datos_microcontroladores.ino#L10), línea 10.
> **Por qué está mal:** este puerto se imita con programación. En un Arduino Uno no alcanza a leer bien a 115200 baudios y llegan caracteres equivocados.
> **Cómo mejorarlo:** usar 9600 en las dos placas.

> **La primera prueba no muestra nada.** [intercambio_datos_microcontroladores.ino](intercambio_datos_microcontroladores/intercambio_datos_microcontroladores.ino#L13-L19), líneas 13 a 19.
> **Por qué está mal:** lee el dato, pero no lo guarda ni lo imprime. Además envía sin pausa y satura a la otra placa.
> **Cómo mejorarlo:** guardar el dato y agregar una pausa:
>
> ```cpp
> if (mySerial.available()) {
>   entrada = mySerial.read();
>   Serial.println(entrada);
> }
> mySerial.write('a');
> delay(500);
> ```

### Mejoras opcionales

- Borrar el bloque comentado de `comunicacion_uart_leds.ino`. Usa `millis(2000)` como si fuera una pausa, pero `millis` no recibe nada ni espera.
- Definir los mensajes con nombre en ambos programas, para saber qué significa cada número.

### Configuración modificada

- Había tres copias iguales de `comunicacion_uart_leds` y dos de `intercambio_datos_microcontroladores`. Se conservó una de cada una.

## Conceptos para repasar

- UART: TX, RX y tierra común
- Memoria del puerto serie
- Programar sin `delay`

[Volver a los trabajos](../README.md)
