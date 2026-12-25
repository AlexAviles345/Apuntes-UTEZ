# LED y lectura digital

Tres programas cortos: hacer parpadear un LED, leer un botón y encender el LED con el botón.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Encender y apagar un LED cada segundo | [led_encendido.ino](proyecto/led_encendido/led_encendido.ino#L16-L22), líneas 16 a 22 | Cumple |
| Leer un botón y mostrar su estado | [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino#L17-L27), líneas 17 a 27 | Cumple parcialmente: los mensajes están invertidos |
| Encender el LED al presionar el botón | [lectura_digital_led.ino](proyecto/lectura_digital_led/lectura_digital_led.ino#L19-L31), líneas 19 a 31 | Cumple parcialmente: el LED responde bien, los mensajes no |

## Cómo funciona

El botón se conecta entre el pin y tierra, y se configura con `INPUT_PULLUP`. Esa opción activa una resistencia interna que mantiene el pin en alto mientras nadie presiona:

| Botón | Lectura | Mensaje que muestra el programa | LED |
|---|:---:|---|---|
| Suelto | 1 (`HIGH`) | `ACTIVADO` | Apagado |
| Presionado | 0 (`LOW`) | `DESACTIVADO` | Encendido |

```mermaid
flowchart LR
    V["3.3 V"] --- R["Resistencia interna"] --- P["Pin D5"]
    P --- B["Botón"] --- G["Tierra"]
```

| Programa | Pines |
|---|---|
| [led_encendido.ino](proyecto/led_encendido/led_encendido.ino) | LED en D5 |
| [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino) | Botón en D5 |
| [lectura_digital_led.ino](proyecto/lectura_digital_led/lectura_digital_led.ino) | Botón en D5 y LED en D6 |

## Ejecución

1. Prepara el Arduino IDE como indica la [guía de la unidad 2](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide).
2. Conecta el LED con un resistor de 220 Ω a tierra y el botón entre su pin y tierra.
3. Abre el programa, elige **NodeMCU 1.0** y súbelo.
4. Abre el monitor serie a 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** compilación de los tres programas para NodeMCU con el núcleo ESP8266 3.1.2, sin errores, y simulación de su lógica. No se probó con la placa.

### Lo que está bien

- `INPUT_PULLUP` evita agregar una resistencia externa y las lecturas al azar de un pin sin conectar.
- El LED enciende al presionar: la lógica invertida del botón está bien resuelta en la salida.
- Los pines tienen nombre con `#define`, así que cambiarlos toma una sola línea.

### Errores y cómo corregirlos

> **Los mensajes dicen lo contrario de lo que pasa.** [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino#L19-L26), líneas 19 a 26, y [lectura_digital_led.ino](proyecto/lectura_digital_led/lectura_digital_led.ino#L21-L30), líneas 21 a 30.
>
> **Por qué está mal:** con `INPUT_PULLUP`, `HIGH` significa que el botón está **suelto**. El programa muestra `ACTIVADO` sin que nadie toque nada y `DESACTIVADO` al presionar. En el segundo programa se nota más: aparece `DESACTIVADO` justo cuando el LED enciende.
>
> **Cómo mejorarlo:** compara con `LOW` y dale nombre a la condición:
>
> ```cpp
> bool presionado = digitalRead(BOTON) == LOW;
> Serial.println(presionado ? "ACTIVADO" : "DESACTIVADO");
> digitalWrite(LED, presionado ? HIGH : LOW);
> ```

> **El monitor serie se llena sin parar.** [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino#L17-L27), líneas 17 a 27.
>
> **Por qué está mal:** `loop()` se repite miles de veces por segundo y cada vuelta escribe dos líneas. No se alcanza a leer nada y se pierde el momento en que cambió el botón.
>
> **Cómo mejorarlo:** escribe solo cuando el estado cambia. Guarda la lectura anterior y compara:
>
> ```cpp
> int anterior = HIGH;
>
> void loop() {
>   int estado = digitalRead(BOTON);
>   if (estado != anterior) {
>     Serial.println(estado == LOW ? "ACTIVADO" : "DESACTIVADO");
>     anterior = estado;
>     delay(30);  // deja pasar el rebote del botón
>   }
> }
> ```

> **Comentarios copiados que no corresponden.** [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino#L7-L12), líneas 7 a 12.
>
> **Por qué está mal:** dicen "definimos dónde conectamos el LED" y "configuramos el pin como salida", pero ese pin es la entrada de un botón. Un comentario falso confunde más que no tener ninguno.
>
> **Cómo mejorarlo:** corrige el texto o bórralo. `pinMode(BOTON, INPUT_PULLUP)` ya se explica solo.

### Mejoras opcionales

- Usa `const int LED = D5;` en lugar de `#define`: el compilador revisa el tipo y los errores se entienden mejor.

## Conceptos para repasar

- [Entradas y salidas digitales](../../Guia%20de%20estudio%20-%20Teoria.md#2-entradas-y-salidas-digitales)
- [El rebote de un botón](../../Guia%20de%20estudio%20-%20Teoria.md#3-el-rebote-de-un-botón)

[Volver a los trabajos](../README.md)
