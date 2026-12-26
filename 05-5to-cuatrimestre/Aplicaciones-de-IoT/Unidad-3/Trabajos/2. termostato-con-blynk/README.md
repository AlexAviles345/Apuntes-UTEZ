# Proyecto integrador: termostato con Blynk

Sistema que mide la temperatura y controla un aire acondicionado y un calefactor, representados con dos ventiladores. Se maneja con botones o desde el teléfono, con la plataforma Blynk. Se hizo en equipo.

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar la temperatura en la pantalla y en Blynk | Cumple |
| Mostrar la humedad en la pantalla y en Blynk | Cumple parcialmente: en la pantalla está comentada |
| Fijar la temperatura deseada desde el teléfono | Cumple |
| Modo automático | Cumple parcialmente: no deja descansar a los equipos |
| Modo manual con botones y desde el teléfono | Cumple parcialmente: se pierden pulsaciones cortas |
| Indicar con LEDs qué equipo está encendido | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    S[Sensor DHT11] --> E[ESP8266]
    B[Dos botones] --> E
    E <-- Wi-Fi --> K[Blynk]
    K <--> T[Teléfono o navegador]
    E --> O[Pantalla OLED]
    E --> R1[Relevador y ventilador del aire]
    E --> R2[Relevador y ventilador del calefactor]
    E --> L[LED azul y LED rojo]
```

| Capa | En este proyecto |
|---|---|
| Percepción | Sensor DHT11, que mide el ambiente |
| Red | ESP8266 con Wi-Fi |
| Aplicación | Blynk, donde se ven los datos y se dan órdenes |

### Tablero en Blynk

![Tablero con temperatura, humedad, dos interruptores, temperatura deseada y modo](imagenes/tablero-blynk.webp)

Blynk usa **pines virtuales**, que son canales para enviar y recibir datos:

| Pin virtual | Contenido | Dirección |
|---|---|---|
| V0 | Temperatura | Placa a Blynk |
| V1 | Humedad | Placa a Blynk |
| V2 | Aire acondicionado | Ambas |
| V3 | Calefactor | Ambas |
| V4 | Modo: 0 manual y 1 automático | Blynk a placa |
| V5 | Temperatura deseada | Blynk a placa |

### Conexiones

| Componente | Pin en ESP8266 |
|---|---|
| Sensor DHT11 | D4 |
| Pantalla OLED | D2 (SDA) y D1 (SCL) |
| Relevador del aire y del calefactor | D7 y D6 |
| LED azul y LED rojo | D8 y D0 |
| Botón del aire y del calefactor | D3 y D5 |

Los relevadores se activan con `LOW`. El circuito se probó primero en un simulador, con un ESP32 y un DHT22 porque ahí no están las piezas originales:

![Circuito en el simulador](imagenes/circuito-simulado.webp)

La pantalla del prototipo real, en modo manual y con el calefactor encendido:

![Pantalla OLED del prototipo](imagenes/prototipo.webp)

### Funcionamiento

- Cada 2 segundos lee el sensor, actualiza la pantalla y envía los datos.
- Cada 0.1 segundos revisa los botones.
- En automático, enciende el aire si la temperatura es mayor que la deseada, o el calefactor si es menor.
- En manual, encender un equipo apaga el otro.

El programa está en [termostato.ino](termostato/termostato.ino).

## Ejecución

1. Crea una cuenta en [Blynk](https://blynk.io/), una plantilla para ESP8266 y los seis pines virtuales de la tabla. V5 debe aceptar decimales.
2. En la carpeta `termostato`, copia `credenciales.example.h` con el nombre `credenciales.h`. Escribe tu red y los tres datos que entrega Blynk.
3. En Arduino IDE instala **Blynk**, **DHT sensor library**, **Adafruit Unified Sensor**, **Adafruit SSD1306** y **Adafruit GFX Library**.
4. Agrega el soporte para ESP8266 en **Archivo → Preferencias**, con esta dirección: `http://arduino.esp8266.com/stable/package_esp8266com_index.json`.
5. Sube el programa y abre el monitor serie a 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora del arranque, los botones, los dos modos y las fallas del sensor y del Wi-Fi. Las fotos muestran el prototipo funcionando.

### Lo que está bien

- El sistema completo funcionó: sensor, pantalla, relevadores, botones y teléfono.
- Las tareas se reparten con `BlynkTimer`, sin `delay` en `loop`.
- En manual nunca quedan encendidos los dos equipos.
- Si se usa un interruptor de Blynk en modo automático, el programa lo regresa a su estado real.

### Errores y cómo corregirlos

> **Los dos ventiladores se encienden al conectar la placa.** [termostato.ino](termostato/termostato.ino#L394-L408), líneas 394 a 408.
> **Por qué está mal:** al configurar los pines como salida quedan en `LOW`, que activa los relevadores. Se apagan hasta después de la prueba de LEDs, un segundo más tarde. Con aparatos reales, el aire y el calefactor arrancarían juntos en cada apagón.
> **Cómo mejorarlo:** escribir `HIGH` antes de configurar los pines:
>
> ```cpp
> digitalWrite(RELAY_AC, HIGH);
> digitalWrite(RELAY_HEAT, HIGH);
> pinMode(RELAY_AC, OUTPUT);
> pinMode(RELAY_HEAT, OUTPUT);
> ```
>
> Con este cambio, el tiempo encendido al arrancar pasó de 1000 ms a 0.

> **Los equipos se encienden y apagan a cada momento.** [termostato.ino](termostato/termostato.ino#L167-L200), líneas 167 a 200.
> **Por qué está mal:** solo descansan si la temperatura es exactamente la deseada. Con variaciones de 24.9 a 25.1, el aire cambió 79 veces en cinco minutos. Un compresor real se dañaría.
> **Cómo mejorarlo:** dejar un margen, llamado **histéresis**. Cada equipo enciende medio grado después y se apaga al llegar a la temperatura:
>
> ```cpp
> const float MARGEN = 0.5;
>
> void controlarDispositivos() {
>   if (temperatura >= tempDeseada + MARGEN) {
>     if (calefactorEncendido) apagarCalefactor();
>     if (!acEncendido) encenderAC();
>   } else if (temperatura <= tempDeseada - MARGEN) {
>     if (acEncendido) apagarAC();
>     if (!calefactorEncendido) encenderCalefactor();
>   } else if (acEncendido && temperatura <= tempDeseada) {
>     apagarAC();
>   } else if (calefactorEncendido && temperatura >= tempDeseada) {
>     apagarCalefactor();
>   }
> }
> ```
>
> En la misma prueba, el aire cambió una sola vez.

> **Si el sensor falla, el equipo sigue encendido.** [termostato.ino](termostato/termostato.ino#L94-L97), líneas 94 a 97.
> **Por qué está mal:** se conserva la última lectura y se decide con ella. Al desconectar el sensor a 31 °C, el aire siguió encendido y la pantalla mostró 31 °C todo el tiempo.
> **Cómo mejorarlo:** contar las fallas y apagar todo después de varias seguidas:
>
> ```cpp
> if (!isnan(tempLeida) && !isnan(humLeida)) {
>   temperatura = tempLeida;
>   humedad = humLeida;
>   fallos = 0;
> } else if (++fallos >= 5) {
>   apagarAC();
>   apagarCalefactor();
>   return;
> }
> ```

> **Sin Wi-Fi no funcionan ni los botones.** [termostato.ino](termostato/termostato.ino#L449), línea 449.
> **Por qué está mal:** `Blynk.begin` espera hasta conectarse. Si no hay internet, el programa nunca llega a `loop`: después de dos minutos seguía detenido ahí.
> **Cómo mejorarlo:** conectarse sin esperar, y usar Blynk solo si hay red:
>
> ```cpp
> // En setup, en lugar de Blynk.begin
> WiFi.begin(ssid, pass);
> Blynk.config(BLYNK_AUTH_TOKEN);
>
> void loop() {
>   if (WiFi.status() == WL_CONNECTED) Blynk.run();
>   timer.run();
> }
> ```

> **Se pierden pulsaciones cortas.** [termostato.ino](termostato/termostato.ino#L462), línea 462.
> **Por qué está mal:** los botones se revisan cada 100 ms. De 400 pulsaciones de 60 ms, 169 pasaron entre dos revisiones.
> **Cómo mejorarlo:** revisarlos cada 20 ms con `timer.setInterval(20L, leerBotones);` y bajar `debounceDelay` a 15. En la simulación no se perdió ninguna.

> **La temperatura deseada se borra al reiniciar.** [termostato.ino](termostato/termostato.ino#L457-L458), líneas 457 y 458.
> **Por qué está mal:** al arrancar, la placa manda 25 °C y modo manual a Blynk, y reemplaza lo que eligió la persona.
> **Cómo mejorarlo:** pedir los valores guardados en Blynk y quitar esas dos líneas:
>
> ```cpp
> BLYNK_CONNECTED() {
>   Blynk.syncVirtual(V4, V5);
> }
> ```

> **Los LEDs se apagan al cambiar de modo.** [termostato.ino](termostato/termostato.ino#L320-L331), líneas 320 a 331.
> **Por qué está mal:** después del aviso de medio segundo quedan apagados, aunque un equipo siga encendido.
> **Cómo mejorarlo:** al terminar, volver al estado real: `digitalWrite(LED_AZUL, acEncendido);` y `digitalWrite(LED_ROJO, calefactorEncendido);`.

> **El botón del aire puede impedir que la placa inicie.** [termostato.ino](termostato/termostato.ino#L30), línea 30.
> **Por qué está mal:** D3 es un pin que el ESP8266 revisa al encender. Si el botón está presionado en ese momento, la placa espera un programa nuevo en lugar de iniciar.
> **Cómo mejorarlo:** usar otro pin para el botón. Como casi todos están ocupados, se pueden pasar los LEDs a un expansor I2C como el PCF8574 y liberar D0 o D8 para otra función.

### Mejoras opcionales

- Mostrar la humedad en la pantalla: el código existe, pero está comentado y usa el mismo renglón que la temperatura.
- Quitar los `delay(100)` de la línea 181 y 183, que no hacen falta.
- Corregir «Huemedad» y «Calecfactor» en el tablero.
- El reporte del proyecto mencionaba tres botones y los relevadores en los pines contrarios. La tabla de conexiones de arriba sigue el código.

### Configuración modificada

- El programa solo existía dentro del reporte en PDF. Se pasó a un archivo `.ino` y se unieron las líneas cortadas.
- La red, la contraseña y los datos de Blynk pasaron a `credenciales.h`, que no se sube.

## Conceptos para repasar

- Capas de un sistema de IoT
- Pines virtuales
- Histéresis
- Fallar de forma segura
- Pines especiales del ESP8266

[Volver a los trabajos](../README.md)
