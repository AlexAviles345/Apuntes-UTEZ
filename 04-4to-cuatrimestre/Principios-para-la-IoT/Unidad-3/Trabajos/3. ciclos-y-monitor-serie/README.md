# Ciclos y monitor serie

Cuatro programas: un parpadeo con `for`, otro con `while`, un LED que obedece letras y un sistema de tres LED controlado desde la computadora.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Repetir 15 veces con `for` | [ciclo_for.ino](proyecto/ciclo_for/ciclo_for.ino#L15-L28), líneas 15 a 28 | Cumple parcialmente: solo la primera vez |
| Repetir con `while` | [ciclo_while.ino](proyecto/ciclo_while/ciclo_while.ino#L15-L29), líneas 15 a 29 | Cumple parcialmente: solo la primera vez y con una vuelta de más |
| Encender y apagar un LED con letras | [ejemplo_switch.ino](proyecto/ejemplo_switch/ejemplo_switch.ino#L15-L29), líneas 15 a 29 | Cumple |
| Controlar tres LED y un parpadeo general | [control_sistema.ino](proyecto/control_sistema/control_sistema.ino#L22-L66), líneas 22 a 66 | Cumple |

## Cómo funciona

El programa principal, [control_sistema.ino](proyecto/control_sistema/control_sistema.ino), recibe una letra desde el monitor serie:

| Letra | Qué hace |
|---|---|
| `x` o `X` | Enciende solo el LED 1 (D1) |
| `y` o `Y` | Enciende solo el LED 2 (D2) |
| `z` o `Z` | Enciende solo el LED 3 (D3) |
| `t` o `T` | Apaga todos y los hace parpadear juntos 10 veces, durante 10 segundos |

Dos `case` seguidos sin `break` hacen que la mayúscula y la minúscula compartan la misma acción.

## Ejecución

1. Prepara el Arduino IDE como indica la [guía de la unidad 2](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide).
2. Conecta cada LED con un resistor de 220 Ω a tierra.
3. Abre el programa, elige **NodeMCU 1.0** y súbelo.
4. Abre el monitor serie a 9600 baudios, escribe una letra y presiona Enter.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** compilación de los cuatro programas para NodeMCU con el núcleo ESP8266 3.1.2 y simulación de un minuto de ejecución. Con los avisos activados, el compilador señala `statement has no effect` en la primera parte de los dos `for`. No se probó con la placa.

| Programa | Vueltas del ciclo en un minuto |
|---|---|
| `ciclo_for` | 15, y después solo escribe "ESTAMOS FUERA DEL CICLO FOR" |
| `ciclo_while` | 16, y después solo escribe "ESTAMOS FUERA DEL CICLO WHILE" |
| `control_sistema` | 10 por cada letra `T`, aunque se envíe varias veces |

### Lo que está bien

- El control del sistema acepta mayúsculas y minúsculas y apaga los demás LED en cada caso.
- En ese programa el contador sí vuelve a cero al terminar, y por eso el parpadeo se puede repetir.
- `default` avisa que el programa está esperando.

### Errores y cómo corregirlos

> **El ciclo solo funciona una vez.** [ciclo_for.ino](proyecto/ciclo_for/ciclo_for.ino#L16-L23), líneas 16 a 23, y [ciclo_while.ino](proyecto/ciclo_while/ciclo_while.ino#L16-L24), líneas 16 a 24.
>
> **Por qué está mal:** `x` es global y nunca vuelve a cero. La primera vez que corre `loop()` llega a 15; desde la segunda, la condición ya es falsa y el LED no vuelve a parpadear.
>
> **Cómo mejorarlo:** declara el contador dentro del `for`, que es su lugar. Así empieza de cero cada vez:
>
> ```cpp
> for (int x = 0; x < 15; x++) {
> ```
>
> En el `while`, declara `int x = 0;` dentro de `loop()`, antes del ciclo.

> **El `while` da una vuelta de más.** [ciclo_while.ino](proyecto/ciclo_while/ciclo_while.ino#L16), línea 16.
>
> **Por qué está mal:** `x <= 15` empezando en 0 da 16 vueltas, de 0 a 15. El ejemplo con `for` usa `x < 15` y da 15. Los dos programas querían hacer lo mismo.
>
> **Cómo mejorarlo:** si empiezas en 0, usa `<` con el número de vueltas: `while (x < 15)`.

> **El mensaje de espera se repite sin parar.** [ejemplo_switch.ino](proyecto/ejemplo_switch/ejemplo_switch.ino#L16-L27), líneas 16 a 27, y [control_sistema.ino](proyecto/control_sistema/control_sistema.ino#L23-L64), líneas 23 a 64.
>
> **Por qué está mal:** `Serial.read()` devuelve −1 cuando no llegó nada. Ese valor cae en `default`, así que el aviso se escribe cientos de veces por segundo. También aparece después de cada letra válida, por el salto de línea que envía Enter.
>
> **Cómo mejorarlo:** lee solo cuando haya algo e ignora los saltos de línea:
>
> ```cpp
> if (Serial.available() > 0) {
>   char valor = Serial.read();
>   if (valor == '\n' || valor == '\r') return;
>   switch (valor) {
>     // …
>   }
> }
> ```

### Mejoras opcionales

- En `control_sistema`, escribe `for (int x = 0; x < 10; x++)` y elimina la variable global y el `x=0` del final.
- Mientras parpadea durante 10 segundos, las letras nuevas esperan su turno. Con `millis()` se podrían atender de inmediato.
- Pasa las letras a mayúscula con `toupper(valor)` y deja un solo `case` por acción.
- Corrige los comentarios que hablan del pin 9: el LED está en D1.

## Conceptos para repasar

- [Ciclos dentro de loop](../../Guia%20de%20estudio%20-%20Teoria.md#6-ciclos-dentro-de-loop)
- [Órdenes desde el monitor serie](../../Guia%20de%20estudio%20-%20Teoria.md#7-órdenes-desde-el-monitor-serie)

[Volver a los trabajos](../README.md)
