# Sensor infrarrojo y relevador

Dos prácticas hechas en equipo. La primera detecta objetos con un sensor infrarrojo. La segunda prende y apaga una carga con un relevador.

## Objetivo

| Requisito | Estado |
|---|---|
| 2A: encender el LED al detectar un objeto y apagarlo después | Cumple |
| 2A: escribir «objeto detectado» o «sin detectar» | Cumple |
| 2B: activar una carga con un relevador cada cierto tiempo | Cumple |
| 2B: escribir «carga activada» o «carga desactivada» | No |

## Cómo funciona

El sensor infrarrojo emite luz y mide la que regresa. Si hay un objeto cerca, su salida cambia a `LOW`:

```mermaid
flowchart LR
    S[Sensor en D1] --> Q{¿Lee LOW?}
    Q -- Sí --> A[LED encendido: objeto detectado]
    Q -- No --> B[LED apagado: sin detectar]
```

El relevador es un interruptor que se mueve con electricidad. La placa controla la bobina con poca corriente y el contacto conecta una carga que necesita más.

| Práctica | Programa | Pines en ESP8266 |
|---|---|---|
| 2A | [Practica_2A.ino](Practica_2A/Practica_2A.ino) | Sensor en D1 y LED en D2 |
| 2B | [Practica_2B.ino](Practica_2B/Practica_2B.ino) | Relevador en D5 |

## Ejecución

Necesita [Arduino IDE](https://www.arduino.cc/en/software/). Abre la carpeta del programa que quieras probar, elige tu placa en **Herramientas → Placa** y súbelo. Los pines son de una placa ESP8266 (NodeMCU). El monitor serie usa 9600 baudios.

Para probar el relevador usa un LED o un ventilador pequeño. No conectes aparatos a la corriente de la casa sin supervisión.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. El relevador cambió cada 1000 ms.

### Lo que está bien

- La práctica 2A considera que el sensor entrega `LOW` al detectar, que es lo contrario de lo que se espera.
- El relevador alterna con tiempos exactos.
- El comentario de la línea 19 explica esa lectura invertida.

### Errores y cómo corregirlos

> **Falta avisar el estado de la carga.** [Practica_2B.ino](Practica_2B/Practica_2B.ino#L8-L17), líneas 8 a 17.
> **Por qué está mal:** la práctica pide escribir «carga activada» o «carga desactivada», pero el programa no inicia el monitor serie ni escribe nada.
> **Cómo mejorarlo:** agregar el monitor y un mensaje en cada cambio:
>
> ```cpp
> void setup() {
>   pinMode(RELEVADOR, OUTPUT);
>   Serial.begin(9600);
> }
>
> void loop() {
>   digitalWrite(RELEVADOR, LOW);
>   Serial.println("Carga activada");
>   delay(1000);
>   digitalWrite(RELEVADOR, HIGH);
>   Serial.println("Carga desactivada");
>   delay(1000);
> }
> ```
>
> Muchos módulos se activan con `LOW`. Si el tuyo trabaja al revés, intercambia los mensajes.

### Mejoras opcionales

- En la práctica 2A, escribir solo cuando cambia el estado. Ahora repite el mensaje sin pausa.
- Borrar la variable `encendido` de la práctica 2B, que no se usa.
- Escribir `HIGH` en el pin antes de `pinMode`, para que el relevador no se active al encender la placa.

### Configuración modificada

- Se quitaron los nombres del equipo de los comentarios.

## Conceptos para repasar

- Señales activas en `LOW`
- Relevador: bobina, contacto NO y contacto NC
- Reflexión de luz infrarroja

[Volver a los trabajos](../README.md)
