# LED con control remoto infrarrojo

Controla un LED con los botones de un control remoto. Hay tres versiones: la primera solo lo enciende y apaga, la segunda agrega todas las funciones y la tercera corrige el parpadeo.

## Objetivo

| Requisito | Estado |
|---|---|
| OK enciende y POWER apaga | Cumple |
| MÁS y MENOS cambian el brillo poco a poco | Cumple |
| FLIP hace parpadear el LED cada medio segundo | Cumple |
| POWER detiene el parpadeo | Cumple solo en la versión 3 |
| MENÚ muestra las funciones disponibles | Cumple parcialmente: falta FLIP |

## Cómo funciona

Cada botón del control manda un número. El programa lo recibe con la biblioteca **IRremote** y decide qué hacer:

| Botón | Código | Acción |
|---|---:|---|
| OK | 158 | Brillo al máximo (255) |
| POWER | 168 | Apagar |
| MÁS | 140 | Subir 51 |
| MENOS | 156 | Bajar 51 |
| FLIP | 130 | Parpadear cada 500 ms |
| MENÚ | 145 | Mostrar las funciones |

El brillo se guarda en `contadorLED`. Como 255 entre 51 es 5, hay cinco niveles exactos.

| Versión | Programa | Diferencia |
|---|---|---|
| 1 | [remoto.ino](remoto/remoto.ino) | Solo OK y POWER |
| 2 | [EJERCICIO_IR.ino](EJERCICIO_IR/EJERCICIO_IR.ino) | Todos los botones; parpadea con `delay` |
| 3 | [Practica_IR_version_2.ino](Practica_IR_version_2/Practica_IR_version_2.ino) | Parpadea con `millis`, sin detener el programa |

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Instala la biblioteca **IRremote** (versión 3 o posterior) en **Herramientas → Administrar bibliotecas**.

Conecta el LED en el pin 6 y el receptor infrarrojo en el 8. Los códigos cambian según el control: abre el monitor serie a 9600 baudios, presiona cada botón y copia los números que aparezcan.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Se presionó POWER 300 veces en momentos distintos del parpadeo.

### Lo que está bien

- La versión 3 mide el tiempo con `millis` y atendió las 300 pulsaciones de POWER.
- El brillo no se sale del rango: se revisa antes de sumar o restar.
- `switch` deja cada botón en su propio bloque.

### Errores y cómo corregirlos

> **La primera versión no compila.** [remoto.ino](remoto/remoto.ino#L13), línea 13.
> **Por qué está mal:** la instrucción termina con `:` en lugar de `;`.
> **Cómo mejorarlo:** `Serial.begin(9600);`.

> **POWER no detiene el parpadeo en la versión 2.** [EJERCICIO_IR.ino](EJERCICIO_IR/EJERCICIO_IR.ino#L55-L62), líneas 55 a 62.
> **Por qué está mal:** mientras parpadea, el programa espera un segundo con `delay`. Si en ese tiempo llega POWER, la línea 62 llama a `resume()`, que borra la señal sin haberla leído. En la simulación se atendieron 0 de 300 pulsaciones: el LED solo se detiene al reiniciar la placa.
> **Cómo mejorarlo:** llamar a `resume()` solo después de leer un código y parpadear sin `delay`, como en la versión 3:
>
> ```cpp
> if (receiver.decode()) {
>   btn_value = receiver.decodedIRData.command;
>   // ... atender el botón
>   receiver.resume();
> }
>
> if (parpadear && millis() - tiempoAnterior >= 500) {
>   tiempoAnterior = millis();
>   estadoLED = !estadoLED;
>   analogWrite(LED, estadoLED ? 255 : 0);
> }
> ```

> **Mantener presionado FLIP lo activa y desactiva varias veces.** [Practica_IR_version_2.ino](Practica_IR_version_2/Practica_IR_version_2.ino#L54-L57), líneas 54 a 57.
> **Por qué está mal:** el control repite la señal cada 110 ms mientras se presiona. En 0.6 segundos el parpadeo cambió 6 veces, así que el estado final depende de cuánto dure la pulsación.
> **Cómo mejorarlo:** ignorar las repeticiones, que la biblioteca marca:
>
> ```cpp
> bool repetida = receiver.decodedIRData.flags & IRDATA_FLAGS_IS_REPEAT;
>
> case 130: // FLIP
>   if (!repetida) parpadear = !parpadear;
>   break;
> ```

> **Al detener el parpadeo con FLIP, el brillo no coincide.** [Practica_IR_version_2.ino](Practica_IR_version_2/Practica_IR_version_2.ino#L55), línea 55.
> **Por qué está mal:** el LED se queda como estaba en ese instante, encendido al máximo o apagado, aunque `contadorLED` valga 102.
> **Cómo mejorarlo:** al terminar, volver al brillo guardado: `if (!parpadear) analogWrite(LED, contadorLED);`.

> **El menú no menciona FLIP.** [EJERCICIO_IR.ino](EJERCICIO_IR/EJERCICIO_IR.ino#L45-L52) y [Practica_IR_version_2.ino](Practica_IR_version_2/Practica_IR_version_2.ino#L59-L66).
> **Por qué está mal:** el menú debe mostrar todas las funciones y falta el parpadeo.
> **Cómo mejorarlo:** agregar `Serial.println("FLIP - Parpadear");`.

### Mejoras opcionales

- Dar nombre a los códigos, por ejemplo `const int BTN_POWER = 168;`, para no depender de los comentarios.

## Conceptos para repasar

- Señal infrarroja modulada a 38 kHz
- `delay` frente a `millis`
- Cambiar un estado con un botón
- Señales repetidas

[Volver a los trabajos](../README.md)
