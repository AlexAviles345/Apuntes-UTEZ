# I2C: maestro y esclavo

Dos placas Arduino se comunican por I2C. El maestro manda la letra `a` y pide una respuesta; el esclavo contesta `b`.

## Objetivo

| Requisito | Estado |
|---|---|
| Enviar un dato del maestro al esclavo | Cumple |
| Pedir un dato al esclavo | Cumple |
| Mostrar en cada monitor lo que llegó | Cumple |

## Cómo funciona

![Dos Arduino Uno conectados por I2C](imagenes/conexion-i2c.webp)

I2C usa dos cables para todos los dispositivos, más la tierra:

| Cable | Arduino Uno | Función |
|---|---|---|
| SDA | A4 | Datos |
| SCL | A5 | Reloj, que marca el ritmo |
| GND | GND | Tierra común |

Cada esclavo tiene una dirección. Aquí es `0x27`:

```mermaid
sequenceDiagram
    participant M as Maestro
    participant E as Esclavo 0x27
    M->>E: beginTransmission, write('a'), endTransmission
    Note over E: onReceive ejecuta recepcion()
    M->>E: requestFrom(0x27, 1)
    Note over E: onRequest ejecuta peticion()
    E-->>M: 'b'
```

El esclavo no hace nada en `loop`. Sus dos funciones se ejecutan solas cuando el maestro le habla.

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Sube [Configuracion_maestro](Configuracion_maestro/Configuracion_maestro.ino) a una placa y [Configuracion_esclavo](Configuracion_esclavo/Configuracion_esclavo.ino) a la otra. Con cables largos, agrega una resistencia de 4.7 kΩ entre cada línea y 5 V.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real.

### Lo que está bien

- La dirección es la misma en los dos programas.
- `onReceive` y `onRequest` están registradas en `setup`.
- El maestro pide exactamente un byte, que es lo que manda el esclavo.

### Errores y cómo corregirlos

> **El maestro no revisa si el esclavo está conectado.** [Configuracion_maestro.ino](Configuracion_maestro/Configuracion_maestro.ino#L19), línea 19.
> **Por qué está mal:** `endTransmission()` devuelve 0 si alguien contestó, pero ese valor se ignora. Si un cable se suelta, el programa no avisa.
> **Cómo mejorarlo:** guardar el resultado y mostrar el error:
>
> ```cpp
> byte error = Wire.endTransmission();
> if (error != 0) {
>   Serial.print("El esclavo no responde. Código: ");
>   Serial.println(error);
> }
> ```

> **El maestro no hace pausas.** [Configuracion_maestro.ino](Configuracion_maestro/Configuracion_maestro.ino#L14-L27), líneas 14 a 27.
> **Por qué está mal:** manda y pide datos miles de veces por segundo. El esclavo no alcanza a escribirlos en su monitor.
> **Cómo mejorarlo:** agregar `delay(1000);` al final de `loop`.

> **El esclavo escribe en el monitor durante una interrupción.** [Configuracion_esclavo.ino](Configuracion_esclavo/Configuracion_esclavo.ino#L23-L29), líneas 23 a 29.
> **Por qué está mal:** `recepcion` se ejecuta interrumpiendo al programa. `Serial.println` es lento y puede bloquear la placa si se llena su memoria.
> **Cómo mejorarlo:** solo guardar el dato y mostrarlo en `loop`:
>
> ```cpp
> volatile char recibido = 0;
>
> void recepcion(int cantidad) {
>   while (Wire.available()) recibido = Wire.read();
> }
>
> void loop() {
>   if (recibido != 0) {
>     Serial.println(recibido);
>     recibido = 0;
>   }
> }
> ```

### Mejoras opcionales

- Guardar la dirección en una constante: `const byte ESCLAVO = 0x27;`.
- Corregir el comentario del maestro que habla de UART. I2C es síncrono, porque usa un reloj.
- Muchas pantallas LCD también usan `0x27`. Conviene elegir otra dirección para la placa.

## Conceptos para repasar

- I2C: SDA, SCL y direcciones
- Comunicación síncrona y asíncrona
- Interrupciones y `volatile`

[Volver a los trabajos](../README.md)
