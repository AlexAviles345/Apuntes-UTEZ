# Señales analógicas y semáforo

Cinco programas: leer un botón, leer un potenciómetro, cambiar el brillo de un LED y dos versiones de un semáforo que funciona mientras se presiona un botón.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Leer una entrada digital | [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino#L16-L19), líneas 16 a 19 | Cumple |
| Leer una entrada analógica | [lectura_analogica.ino](proyecto/lectura_analogica/lectura_analogica.ino#L15-L18), líneas 15 a 18 | Cumple |
| Cambiar el brillo de un LED con PWM | [escritura_analogica.ino](proyecto/escritura_analogica/escritura_analogica.ino#L18-L32), líneas 18 a 32 | Cumple |
| Semáforo con verde, verde intermitente, amarillo y rojo | [semaforo.ino](proyecto/semaforo/semaforo.ino#L30-L57), líneas 30 a 57 | Cumple |
| Apagar el semáforo al soltar el botón | [semaforo2.ino](proyecto/semaforo2/semaforo2.ino#L30-L140), líneas 30 a 140 | Cumple parcialmente: tarda hasta 5 segundos y a veces enciende el amarillo |

## Cómo funciona

**Potenciómetro.** `analogRead(A0)` devuelve un número de 0 a 1023 según la posición de la perilla.

**Brillo.** `analogWrite` enciende y apaga el pin muy rápido. El segundo valor dice qué parte del tiempo está encendido: 0 es apagado, 127 la mitad y 255 siempre.

**Semáforo.** Con el botón presionado, la secuencia completa dura 17.5 segundos:

```mermaid
stateDiagram-v2
    [*] --> Apagado
    Apagado --> Verde: Botón presionado
    Verde --> Intermitente: 5 s
    Intermitente --> Amarillo: 3.5 s
    Amarillo --> Rojo: 2 s y 1 s de pausa
    Rojo --> Apagado: 5 s y 1 s de pausa
```

| Programa | Pines |
|---|---|
| [lectura_digital.ino](proyecto/lectura_digital/lectura_digital.ino) | Botón en D6 |
| [lectura_analogica.ino](proyecto/lectura_analogica/lectura_analogica.ino) | Potenciómetro en A0 |
| [escritura_analogica.ino](proyecto/escritura_analogica/escritura_analogica.ino) | LED en D5 y botón en D6 |
| [semaforo.ino](proyecto/semaforo/semaforo.ino) y [semaforo2.ino](proyecto/semaforo2/semaforo2.ino) | Rojo en D1, amarillo en D2, verde en D3 y botón en D6 |

## Ejecución

1. Prepara el Arduino IDE como indica la [guía de la unidad 2](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide).
2. Conecta cada LED con un resistor de 220 Ω, el botón entre D6 y tierra, y el potenciómetro entre 3V y tierra con su pin central en A0.
3. Abre el programa, elige **NodeMCU 1.0** y súbelo.
4. Para las lecturas, abre el monitor serie a 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** compilación de los cinco programas para NodeMCU con el núcleo ESP8266 3.1.2, sin errores, y simulación de los dos semáforos con un reloj virtual, soltando el botón en distintos momentos. No se probó con la placa.

| Se suelta el botón a los… | `semaforo` | `semaforo2` |
|---|---|---|
| 0.3 s | Termina los 17.5 s completos | Se apaga a los 5 s |
| 8.3 s | Termina los 17.5 s completos | Enciende el amarillo a los 8.5 s, con el botón ya suelto, y se apaga a los 10.5 s |

### Lo que está bien

- La secuencia tiene los tiempos y el parpadeo de un semáforo real.
- La segunda versión nace de haber notado un problema de la primera: no respondía al soltar el botón.
- La lectura analógica está bien separada: leer, guardar y mostrar.

### Errores y cómo corregirlos

> **`delay` impide ver el botón.** [semaforo.ino](proyecto/semaforo/semaforo.ino#L30-L57), líneas 30 a 57.
>
> **Por qué está mal:** durante un `delay` la placa no hace nada más. Aunque sueltes el botón al primer instante, el semáforo termina los 17.5 segundos.
>
> **Cómo mejorarlo:** en lugar de esperar, pregunta cuánto tiempo ha pasado con `millis()`. Esta versión se apaga en cuanto se suelta el botón y es más corta que las dos entregadas:
>
> ```cpp
> const int ROJO = D1, AMARILLO = D2, VERDE = D5, BOTON = D6;
>
> struct Paso { int pin; bool encendido; unsigned long ms; };
> const Paso PASOS[] = {
>   {VERDE, true, 5000},  {VERDE, false, 500}, {VERDE, true, 500}, {VERDE, false, 500},
>   {VERDE, true, 500},   {VERDE, false, 500}, {VERDE, true, 500}, {VERDE, false, 500},
>   {AMARILLO, true, 2000}, {AMARILLO, false, 1000},
>   {ROJO, true, 5000},     {ROJO, false, 1000}
> };
> const int TOTAL = sizeof(PASOS) / sizeof(PASOS[0]);
>
> int paso = -1;               // -1 significa apagado
> unsigned long inicio = 0;
>
> void apagar() {
>   digitalWrite(ROJO, LOW);
>   digitalWrite(AMARILLO, LOW);
>   digitalWrite(VERDE, LOW);
> }
>
> void setup() {
>   pinMode(ROJO, OUTPUT);
>   pinMode(AMARILLO, OUTPUT);
>   pinMode(VERDE, OUTPUT);
>   pinMode(BOTON, INPUT_PULLUP);
> }
>
> void loop() {
>   if (digitalRead(BOTON) == HIGH) {   // suelto
>     apagar();
>     paso = -1;
>     return;
>   }
>   if (paso == -1 || millis() - inicio >= PASOS[paso].ms) {
>     paso = (paso + 1) % TOTAL;
>     digitalWrite(PASOS[paso].pin, PASOS[paso].encendido ? HIGH : LOW);
>     inicio = millis();
>   }
> }
> ```

> **El amarillo enciende con el botón suelto.** [semaforo2.ino](proyecto/semaforo2/semaforo2.ino#L105-L107), líneas 105 a 107.
>
> **Por qué está mal:** antes de cada paso se vuelve a leer el botón, pero falta esa lectura antes del amarillo. El `if` usa el valor de medio segundo atrás: si soltaste el botón en ese lapso, el amarillo enciende 2 segundos de todos modos.
>
> **Cómo mejorarlo:** agrega `estado = digitalRead(BOTON);` antes de la línea 105. El problema de fondo es que el mismo bloque aparece doce veces y en una de ellas se olvidó una línea. Una función evita ese tipo de error:
>
> ```cpp
> // Devuelve false si el botón ya no está presionado.
> bool paso(int pin, int nivel, unsigned long ms) {
>   if (digitalRead(BOTON) == HIGH) return false;
>   digitalWrite(pin, nivel);
>   delay(ms);
>   return true;
> }
> ```

> **El botón todavía tarda hasta 5 segundos.** [semaforo2.ino](proyecto/semaforo2/semaforo2.ino#L32-L34), líneas 32 a 34.
>
> **Por qué está mal:** se revisa el botón entre un paso y otro, pero cada paso sigue siendo un `delay`. En la simulación, al soltarlo a los 0.3 segundos el verde siguió encendido hasta los 5.
>
> **Cómo mejorarlo:** usa la versión con `millis()` de arriba. Agregar más revisiones entre `delay` no lo resuelve.

### Mejoras opcionales

- Mueve el LED verde de D3 a D5. D3 define cómo arranca la placa y conviene dejarlo libre.
- Agrega `analogWriteRange(255);` en `setup()`. El núcleo 3 del ESP8266 ya usa ese rango, pero en las versiones 2 era de 0 a 1023 y 127 daba un brillo muy bajo.
- Borra los bloques comentados al final de los semáforos: vienen de otro programa.
- Muestra el voltaje además del número: `valor * 3.3 / 1023`.

## Conceptos para repasar

- [Señales analógicas y PWM](../../Guia%20de%20estudio%20-%20Teoria.md#4-señales-analógicas-y-pwm)
- [Esperar sin detener el programa](../../Guia%20de%20estudio%20-%20Teoria.md#5-esperar-sin-detener-el-programa)

[Volver a los trabajos](../README.md)
