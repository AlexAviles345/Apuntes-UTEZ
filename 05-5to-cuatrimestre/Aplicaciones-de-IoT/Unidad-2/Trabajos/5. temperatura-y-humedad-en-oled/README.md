# Temperatura y humedad en una pantalla OLED

Lee un sensor DHT11 y muestra la temperatura y la humedad en una pantalla OLED. Se hizo en equipo.

## Objetivo

| Requisito | Estado |
|---|---|
| Leer el sensor DHT11 | Cumple |
| Mostrar las dos medidas en la pantalla | Cumple parcialmente: el texto no cabe en la línea |
| Avisar si el sensor falla | Cumple parcialmente: el aviso se encima |

## Cómo funciona

![Pantalla OLED con 29.80 grados y 38 % de humedad, junto al sensor](imagenes/pantalla-con-lecturas.webp)

1. Se inician el sensor y la pantalla, que muestra «Iniciando...».
2. El sensor informa cada cuánto puede medir. El programa espera ese tiempo entre lecturas.
3. Si la lectura es válida, se escribe en la pantalla y en el monitor.
4. Si no lo es, aparece «ERROR».

`isnan` significa «no es un número». La biblioteca devuelve ese valor cuando no pudo leer el sensor.

| Componente | Pin en ESP8266 |
|---|---|
| Datos del DHT11 | GPIO 14 (D5) |
| SDA y SCL de la pantalla | D2 y D1 |

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Instala **DHT sensor library**, **Adafruit Unified Sensor**, **Adafruit SSD1306** y **Adafruit GFX Library**. El programa es [DHT11_OLED.ino](DHT11_OLED/DHT11_OLED.ino).

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora y revisión de la foto del circuito armado, que muestra lecturas reales.

### Lo que está bien

- Respeta el tiempo mínimo entre lecturas que indica el propio sensor.
- Comprueba las dos medidas por separado con `isnan`.
- La foto confirma que el circuito funcionó.

### Errores y cómo corregirlos

> **Las unidades pasan al siguiente renglón.** [DHT11_OLED.ino](DHT11_OLED/DHT11_OLED.ino#L73-L76), líneas 73 a 76 y 94 a 97.
> **Por qué está mal:** con tamaño 2, cada letra ocupa 12 puntos y solo caben 10 por renglón. `Temp:29.80C` tiene 11 y `Hum: 38.00 %`, 12. En la foto se ve el signo `%` debajo y la `C` cortada.
> **Cómo mejorarlo:** mostrar un solo decimal, que es lo que da el sensor:
>
> ```cpp
> display.print("T: ");
> display.print(event.temperature, 1);
> display.print(" C");
> ```

> **El error de temperatura se encima con la humedad.** [DHT11_OLED.ino](DHT11_OLED/DHT11_OLED.ino#L57-L64), líneas 57 a 64.
> **Por qué está mal:** después de escribir «ERROR» en la altura 20, el programa sigue y escribe la humedad en la altura 30. Cada letra mide 16 puntos de alto, así que se mezclan.
> **Cómo mejorarlo:** agregar `return;` después de mostrar el error, o reservar un renglón para cada medida.

### Mejoras opcionales

- Detener el programa si no se encuentra la pantalla.
- Pasar la escritura del error a una función, porque está repetida.

### Configuración modificada

- Había otra copia con `isnanr` en lugar de `isnan`, que no compila. Se conservó la correcta.

## Conceptos para repasar

- Sensor DHT11
- `isnan`
- Tamaño del texto en la pantalla

[Volver a los trabajos](../README.md)
