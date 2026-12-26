# Pantalla OLED por I2C

Cuatro programas para encontrar una pantalla OLED, escribir en ella, mostrar una animación y dibujar imágenes.

## Objetivo

| Requisito | Estado |
|---|---|
| Encontrar la dirección de la pantalla | Cumple |
| Mostrar un texto | No cumple: las instrucciones quedaron comentadas |
| Mostrar una animación | Cumple |
| Mostrar imágenes propias | Cumple |

## Cómo funciona

| Orden | Programa | Qué hace |
|---|---|---|
| 1 | [SCANNER_I2C](SCANNER_I2C/SCANNER_I2C.ino) | Prueba las 126 direcciones y muestra cuáles contestan |
| 2 | [PANTALLA_OLED](PANTALLA_OLED/PANTALLA_OLED.ino) | Inicia la pantalla para escribir «HOLA» |
| 3 | [OJO](OJO/OJO.ino) | Repite una animación de 28 cuadros |
| 4 | [Doble_Animacion_Foto](Doble_Animacion_Foto/Doble_Animacion_Foto.ino) | Alterna dos imágenes: una por 2 segundos y otra por 5 |

La pantalla mide 128 × 64 puntos. Cada punto es un bit, encendido o apagado, así que una imagen completa ocupa 128 × 64 ÷ 8 = 1024 bytes.

Cuatro cuadros de la animación:

![Animación de un gato, dibujada a partir de los datos del programa](imagenes/animacion-gato.webp)

Las dos imágenes del último programa:

![Un termómetro y una casa con señal inalámbrica](imagenes/dibujos-propios.webp)

`PROGMEM` guarda las imágenes en la memoria del programa. Sin esa palabra no cabrían en los 2 KB de RAM de un Arduino Uno: la animación mide 14 KB.

Los cambios se preparan en la memoria y aparecen hasta llamar a `display.display()`.

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Instala las bibliotecas **Adafruit SSD1306** y **Adafruit GFX Library**.

Conecta la pantalla por I2C: SDA en A4 y SCL en A5 en un Arduino Uno, o D2 y D1 en un ESP8266. Ejecuta primero `SCANNER_I2C`. Si la dirección no es `0x3C`, cámbiala en los demás programas.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora, y dibujo de las imágenes a partir de los datos de cada programa. No se probó en una pantalla real.

### Lo que está bien

- Buscar la dirección antes de programar evita uno de los errores más comunes con I2C.
- La animación dura 1.2 segundos por vuelta y se repite sin saltos.
- Las imágenes se guardan con `PROGMEM`.

### Errores y cómo corregirlos

> **La pantalla queda en blanco.** [PANTALLA_OLED.ino](PANTALLA_OLED/PANTALLA_OLED.ino#L19-L25), líneas 19 a 25.
> **Por qué está mal:** todo lo que escribe «HOLA» está dentro de un comentario, incluida la llamada a `display.display()`. En la simulación la pantalla se dibujó 0 veces.
> **Cómo mejorarlo:** quitar `/*` y `*/`. Con tamaño 4, «HOLA» mide 96 puntos de ancho y sí cabe.

> **El programa sigue aunque no encuentre la pantalla.** [PANTALLA_OLED.ino](PANTALLA_OLED/PANTALLA_OLED.ino#L14-L16), líneas 14 a 16. [OJO.ino](OJO/OJO.ino#L50) y [Doble_Animacion_Foto.ino](Doble_Animacion_Foto/Doble_Animacion_Foto.ino#L157) ni siquiera lo revisan.
> **Por qué está mal:** si `begin` falla, las siguientes instrucciones usan una memoria que no se reservó y la placa puede reiniciarse.
> **Cómo mejorarlo:** detener el programa después del aviso:
>
> ```cpp
> if (!display.begin(SSD1306_SWITCHCAPVCC, 0x3C)) {
>   Serial.println("No se encontró la pantalla");
>   while (true) delay(1000);
> }
> ```

### Mejoras opcionales

- En `Doble_Animacion_Foto.ino` sobran las constantes `FRAME_...`, la variable `frame` y el comentario «coffee». Quedaron de otro ejemplo.
- Mostrar cada imagen con su tamaño real, usando constantes para el ancho y el alto.

### Configuración modificada

- La animación del gato se generó con [Wokwi Animator](https://wokwi.com/animator) y usa gráficos de [Icons8](https://icons8.com).
- Las dos imágenes de `Doble_Animacion_Foto.ino` se cambiaron por dibujos nuevos, porque las originales eran de otros autores.

## Conceptos para repasar

- Direcciones I2C
- Imágenes de un bit por punto
- `PROGMEM`
- Memoria de la pantalla y `display()`

[Volver a los trabajos](../README.md)
