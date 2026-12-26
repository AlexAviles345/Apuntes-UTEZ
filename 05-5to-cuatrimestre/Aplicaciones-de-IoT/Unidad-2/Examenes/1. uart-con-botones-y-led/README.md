# Examen: UART con botones y LED

Dos placas Arduino, cada una con un botón y un LED. El botón de una enciende el LED de la otra durante dos segundos.

## Objetivo

| Requisito | Estado |
|---|---|
| Comunicar las dos placas por UART | Cumple |
| Encender el LED de la otra placa al presionar el botón | Cumple |
| Mantenerlo encendido dos segundos | Cumple parcialmente: se acumula si el botón se mantiene |
| Mostrar en el monitor lo recibido | Cumple parcialmente: también muestra lecturas vacías |

## Cómo funciona

![Circuito del examen con dos Arduino Uno](imagenes/circuito.webp)

| Componente | Pin en las dos placas |
|---|---|
| Botón | 6, con `INPUT_PULLUP` |
| LED | 5, con su resistencia |
| RX y TX | 8 y 9, cruzados entre las placas |
| Tierra | GND, compartida |

```mermaid
sequenceDiagram
    participant A as Arduino A
    participant B as Arduino B
    A->>B: 'a' al presionar su botón
    Note over B: LED encendido 2 segundos
    B->>A: 'b' al presionar su botón
    Note over A: LED encendido 2 segundos
```

Los dos programas son iguales, salvo la letra que envían y la que esperan: [ARDUINO_A.ino](ARDUINO_A/ARDUINO_A.ino) y [ARDUINO_B.ino](ARDUINO_B/ARDUINO_B.ino).

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. También puedes armar el circuito en [Tinkercad](https://www.tinkercad.com/circuits), que permite simular las dos placas a la vez.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Se simuló una pulsación de un segundo en cada placa.

### Lo que está bien

- Los cables están cruzados y la tierra es compartida.
- Usa 9600 baudios, una velocidad segura para `SoftwareSerial`.
- Cada placa usa su propia letra, así que es fácil saber quién envió el mensaje.

### Errores y cómo corregirlos

> **El LED sigue encendido mucho después de soltar el botón.** [ARDUINO_A.ino](ARDUINO_A/ARDUINO_A.ino#L20-L32) y [ARDUINO_B.ino](ARDUINO_B/ARDUINO_B.ino#L20-L32), líneas 20 a 32.
> **Por qué está mal:** mientras se presiona, se envía una letra cada 100 ms. Una pulsación de un segundo mandó diez, y la otra placa tardó 20 segundos en atenderlas todas.
> **Cómo mejorarlo:** enviar solo en el momento en que se presiona:
>
> ```cpp
> int anterior = HIGH;
>
> void loop() {
>   int valor = digitalRead(BOTON);
>   if (valor == LOW && anterior == HIGH) {
>     MySerial.write('a');
>   }
>   anterior = valor;
>   // ...
>   delay(20);
> }
> ```

> **El botón no responde mientras el LED está encendido.** [ARDUINO_A.ino](ARDUINO_A/ARDUINO_A.ino#L30) y [ARDUINO_B.ino](ARDUINO_B/ARDUINO_B.ino#L30), línea 30.
> **Por qué está mal:** `delay(2000)` detiene toda la placa. Una pulsación de un segundo en ese tiempo no envió nada.
> **Cómo mejorarlo:** guardar cuándo se encendió y apagarlo después:
>
> ```cpp
> if (MySerial.available() && MySerial.read() == 'b') {
>   digitalWrite(LED, HIGH);
>   encendidoDesde = millis();
> }
> if (digitalRead(LED) == HIGH && millis() - encendidoDesde >= 2000) {
>   digitalWrite(LED, LOW);
> }
> ```

> **El monitor muestra símbolos extraños.** [ARDUINO_A.ino](ARDUINO_A/ARDUINO_A.ino#L24-L25) y [ARDUINO_B.ino](ARDUINO_B/ARDUINO_B.ino#L24-L25), líneas 24 y 25.
> **Por qué está mal:** `read()` devuelve -1 cuando no hay datos, y ese valor se imprime diez veces por segundo.
> **Cómo mejorarlo:** leer e imprimir solo si `MySerial.available()` es mayor que 0.

### Mejoras opcionales

- Definir las letras y la duración como constantes al inicio.

## Conceptos para repasar

- UART con cables cruzados
- Detectar el momento en que se presiona un botón
- `millis` en lugar de `delay`

[Volver a los trabajos de la unidad](../../Trabajos/README.md)
