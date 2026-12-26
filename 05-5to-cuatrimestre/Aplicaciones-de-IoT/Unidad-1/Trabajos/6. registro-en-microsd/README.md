# Registro de datos en una tarjeta microSD

Dos programas que guardan información en una tarjeta microSD y la vuelven a leer. El primero escribe un texto de prueba. El segundo guarda diez lecturas de un potenciómetro.

## Objetivo

| Requisito | Estado |
|---|---|
| Guardar en un archivo de texto y mostrarlo en el monitor | Cumple |
| Tomar una lectura cada 3 segundos | Cumple |
| Guardar diez lecturas | Cumple |
| Mostrar las diez lecturas al terminar | Cumple parcialmente: muestra el archivo en cada vuelta |

## Cómo funciona

![Módulo microSD conectado a un Arduino Uno](imagenes/conexion-microsd.webp)

El módulo se conecta por SPI, un protocolo con una línea de reloj, una de ida y una de regreso:

| Pin del módulo | Arduino Uno | Función |
|---|---|---|
| CS | 10 | Elige el dispositivo |
| DI (MOSI) | 11 | Datos de la placa a la tarjeta |
| DO (MISO) | 12 | Datos de la tarjeta a la placa |
| SCK | 13 | Reloj |
| VCC y GND | 5 V y GND | Alimentación |

| Programa | Qué guarda |
|---|---|
| [escritura_microsd.ino](escritura_microsd/escritura_microsd.ino) | Tres líneas de texto cada 10 segundos |
| [Potenciometro_datos.ino](Potenciometro_datos/Potenciometro_datos.ino) | Diez lecturas de A0, una cada 3 segundos |

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. La biblioteca **SD** viene incluida. Usa una tarjeta con formato FAT32 y abre el monitor serie a 9600 baudios.

También puedes probarlo sin material en [Wokwi](https://wokwi.com/), que simula la placa y la tarjeta.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real.

### Lo que está bien

- Se cierra el archivo después de escribir, que es cuando los datos quedan guardados.
- Los dos programas revisan si el archivo se pudo abrir y avisan si no.
- El segundo programa guarda exactamente diez lecturas.

### Errores y cómo corregirlos

> **El archivo se queda abierto después de la décima lectura.** [Potenciometro_datos.ino](Potenciometro_datos/Potenciometro_datos.ino#L25-L35), líneas 25 a 35.
> **Por qué está mal:** el archivo se abre en cada vuelta, pero solo se cierra si todavía faltan lecturas. Después de diez, cada vuelta deja uno sin cerrar: 20 vueltas dejaron 20. En un Arduino Uno la memoria se acaba y la tarjeta deja de responder.
> **Cómo mejorarlo:** abrir el archivo solo cuando se va a escribir, y mostrarlo una sola vez al final:
>
> ```cpp
> void loop() {
>   if (count < 10) {
>     File archivo = SD.open("practica.txt", FILE_WRITE);
>     if (archivo) {
>       archivo.println(analogRead(potenciometro));
>       archivo.close();
>       count++;
>     }
>     delay(3000);
>     if (count == 10) mostrarArchivo();
>   }
> }
> ```

> **Las lecturas de cada encendido se mezclan.** [Potenciometro_datos.ino](Potenciometro_datos/Potenciometro_datos.ino#L25), línea 25.
> **Por qué está mal:** `FILE_WRITE` agrega al final. Al reiniciar la placa, el archivo ya tenía diez datos y terminó con veinte.
> **Cómo mejorarlo:** borrar el archivo en `setup` con `SD.remove("practica.txt");`, o escribir una línea que separe cada sesión.

> **El programa sigue aunque no haya tarjeta.** [escritura_microsd.ino](escritura_microsd/escritura_microsd.ino#L11-L14), líneas 11 a 14, y [Potenciometro_datos.ino](Potenciometro_datos/Potenciometro_datos.ino#L16-L19).
> **Por qué está mal:** `return` solo sale de `setup`. Después empieza `loop` y repite el error para siempre.
> **Cómo mejorarlo:** detenerse ahí con `while (true) delay(1000);`, o volver a intentar `SD.begin` cada pocos segundos.

> **La tarjeta se llena con el mismo texto.** [escritura_microsd.ino](escritura_microsd/escritura_microsd.ino#L18-L55), líneas 18 a 55.
> **Por qué está mal:** como la escritura está en `loop`, el archivo crece sin límite y cada vez tarda más en mostrarse. En un minuto ya tenía 18 líneas.
> **Cómo mejorarlo:** para una prueba, escribir una sola vez en `setup`.

### Mejoras opcionales

- Guardar también el momento de cada lectura, por ejemplo `millis() / 1000`.
- Quitar el bloque comentado de `escritura_microsd.ino`. Además, su mensaje está al revés: avisa que no encontró el archivo cuando sí lo abrió.

### Configuración modificada

- Se quitaron los nombres del equipo de los comentarios y se corrigió una letra en el nombre del primer programa.

## Conceptos para repasar

- Protocolo SPI
- Abrir, escribir y cerrar archivos
- Fugas de memoria

[Volver a los trabajos](../README.md)
