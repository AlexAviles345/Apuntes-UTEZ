# Lectura y escritura de señales

Cinco programas cortos para leer botones y potenciómetros y controlar LEDs. Los tres primeros se hicieron en equipo; los otros dos son ejercicios de clase.

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar ACTIVO o INACTIVO según un botón | Cumple |
| Encender un LED mientras se presiona un botón | Cumple |
| Mostrar el valor de un potenciómetro | Cumple |
| Regular el brillo de un LED con un potenciómetro | Cumple |
| Mezclar los colores de un LED RGB con tres potenciómetros | Cumple |

## Cómo funciona

| Programa | Entrada | Salida |
|---|---|---|
| [estado_del_boton](estado_del_boton/estado_del_boton.ino) | Botón en el pin 2 | Texto en el monitor serie |
| [led_con_boton](led_con_boton/led_con_boton.ino) | Botón en el pin 9 | LED en el pin 8 |
| [potenciometro](potenciometro/potenciometro.ino) | Potenciómetro en A0 | Número de 0 a 1023 |
| [intensidad_led](intensidad_led/intensidad_led.ino) | Potenciómetro en A0 | Brillo del LED en el pin 6 |
| [led_rgb](led_rgb/led_rgb.ino) | Potenciómetros en A0, A1 y A2 | LED RGB en los pines 9, 10 y 11 |

Los botones usan `INPUT_PULLUP`. Con ese modo, el botón va entre el pin y GND, y la lectura queda al revés de lo que parece: `LOW` significa presionado.

`analogRead` entrega de 0 a 1023 y `analogWrite` acepta de 0 a 255. Por eso el brillo se calcula de una de estas dos formas:

```cpp
int intensidad = valorPot / 4;
int intensidad = map(valorPot, 0, 1023, 0, 255);
```

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Los programas usan los pines de un Arduino Uno. Para ver los textos, abre **Herramientas → Monitor serie** con la velocidad indicada en `Serial.begin`.

Cada LED necesita su resistencia de 220 Ω. También puedes armar los circuitos en [Tinkercad](https://www.tinkercad.com/circuits), sin material.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Potenciómetro a 0, 511 y 1023: el brillo fue 0, 127 y 255.

### Lo que está bien

- `INPUT_PULLUP` evita agregar una resistencia para el botón.
- Los pines tienen nombre con `#define`, así que se cambian en un solo lugar.
- El brillo recorre todo el rango, de apagado a máximo.

### Errores y cómo corregirlos

> **El monitor se llena de datos repetidos.** [estado_del_boton.ino](estado_del_boton/estado_del_boton.ino#L10-L21) y los programas con potenciómetro.
> **Por qué está mal:** `loop` se repite sin pausa y escribe el mismo valor cientos de veces por segundo. No se alcanza a leer y el envío frena al programa.
> **Cómo mejorarlo:** escribir solo cuando el valor cambia:
>
> ```cpp
> int anterior = -1;
>
> void loop() {
>   int lectura = digitalRead(2);
>   if (lectura != anterior) {
>     anterior = lectura;
>     Serial.println(lectura == LOW ? "ACTIVO" : "INACTIVO");
>   }
>   delay(20);
> }
> ```

> **Los tres colores se muestran sin nombre.** [led_rgb.ino](led_rgb/led_rgb.ino#L41-L43), líneas 41 a 43.
> **Por qué está mal:** salen tres números seguidos y no se sabe cuál es de cada color.
> **Cómo mejorarlo:** agregar la etiqueta: `Serial.print("Rojo: "); Serial.println(valRojo);`.

### Mejoras opcionales

- En `intensidad_led.ino`, borrar `BOTON` y `valor`, que no se usan.

### Configuración modificada

- Se quitaron los nombres del equipo de los comentarios.

## Conceptos para repasar

- Señales digitales y analógicas
- Resistencia *pull-up*
- PWM y `analogWrite`
- Monitor serie

[Volver a los trabajos](../README.md)
