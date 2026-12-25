# LED por Bluetooth

Examen en equipo de dos personas: una aplicación de Android enciende y apaga tres LED conectados a una placa ESP8266, como si fueran las luces de una casa.

![Celular con la aplicación abierta junto a la protoboard; las luces de la sala y la habitación están encendidas en la aplicación y en el circuito](imagenes/app-y-circuito.webp)

## Objetivo

Armar un circuito con tres LED, comunicarlo por Bluetooth con una aplicación propia y comprobar que responde.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Circuito con tres LED | [examen.ino](proyecto/examen/examen.ino#L10-L12), líneas 10 a 12, y la fotografía | Cumple |
| Comunicación con el módulo Bluetooth | [examen.ino](proyecto/examen/examen.ino#L6-L7), líneas 6 a 7 | Cumple |
| Encender y apagar cada LED por separado | [examen.ino](proyecto/examen/examen.ino#L34-L62), líneas 34 a 62 | Cumple |
| Aplicación móvil con botones | [Sistema_de_control.aia](proyecto/app/Sistema_de_control.aia) | Cumple parcialmente: no permite desconectarse |
| Reporte del desarrollo | Resumido en esta página | Cumple parcialmente: nombra otra placa y otro voltaje |

## Cómo funciona

```mermaid
sequenceDiagram
    participant P as Persona
    participant A as Aplicación
    participant B as Módulo HC-05
    participant E as ESP8266
    participant L as LED
    P->>A: Toca ON en SALA
    A->>B: Letra A por Bluetooth
    B->>E: Letra A por serial a 9600
    E->>L: Pin D5 en alto
    A->>P: Cambia el foco y dice "luz de la sala encendida"
```

Cada botón envía una letra y el programa la compara:

| Habitación en la aplicación | Pin | Encender | Apagar |
|---|---|:---:|:---:|
| Sala (rojo) | D5 | `A` | `B` |
| Cocina (verde en la aplicación, amarillo en el código) | D6 | `C` | `D` |
| Habitación (azul) | D7 | `E` | `F` |

El programa guarda la última letra en `val`. Si no llega nada nuevo, repite la misma instrucción y el LED no cambia.

### Conexiones

| Componente | Pin de la placa |
|---|---|
| LED rojo, amarillo y azul, cada uno con su resistor a tierra | D5, D6 y D7 |
| TXD del módulo | D1, que el programa usa para recibir |
| RXD del módulo | D2, que el programa usa para enviar |
| VCC del módulo | VU (5 V) |
| GND del módulo | G |

![Tres LED con sus resistores en la protoboard, conectados con jumpers a la placa](imagenes/conexion-de-los-led.webp)

![Módulo Bluetooth con la leyenda "Power 3.6V a 6V" y sus cables de alimentación conectados a los pines G y VU de la placa](imagenes/modulo-bluetooth.webp)

### Bloques de la aplicación

Al tocar un botón, la aplicación envía la letra, cambia el color, cambia la imagen del foco y lo dice en voz alta:

![Bloques del botón ON de la sala: enviar la letra A, poner fondo rojo, cambiar la imagen y hablar](imagenes/bloques-encender.webp)

## Ejecución

**Placa**

1. En el Arduino IDE, agrega `https://arduino.esp8266.com/stable/package_esp8266com_index.json` en *Preferencias → Gestor de URLs adicionales de tarjetas* e instala **esp8266** desde el gestor de tarjetas.
2. Abre [examen.ino](proyecto/examen/examen.ino) y elige la placa **NodeMCU 1.0 (ESP-12E Module)**.
3. Conecta la placa por USB, elige su puerto y sube el programa.

**Aplicación**

1. Entra a [MIT App Inventor](https://appinventor.mit.edu/) y elige *Proyectos → Importar proyecto (.aia)*.
2. Sube [Sistema_de_control.aia](proyecto/app/Sistema_de_control.aia) y genera la aplicación desde el menú *Generar*.
3. Empareja el módulo desde los ajustes de Bluetooth del celular. La clave de fábrica del HC-05 suele ser `1234` o `0000`.
4. Abre la aplicación y elige el módulo en **CONECTAR**.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** compilación del programa para NodeMCU con el núcleo ESP8266 3.1.2, sin errores; lectura de todos los bloques de la aplicación, y revisión de las fotografías. No se volvió a probar con la placa.

### Lo que está bien

- Las fotografías muestran el sistema funcionando: el estado de la aplicación coincide con los LED.
- La aplicación pide los permisos de Bluetooth que exige Android 12 y lo hace en orden, uno después del otro.
- Un protocolo de una letra por acción es simple, fácil de depurar y suficiente para tres luces.
- La aplicación avisa con color, imagen y voz, lo que ayuda a la accesibilidad.

### Errores y cómo corregirlos

> **Después de conectarse no hay forma de desconectarse.** Bloque *SelectorDeLista1.DespuésDeSelección* de la [aplicación](proyecto/app/Sistema_de_control.aia).
>
> ![Bloques que se ejecutan al conectar: SelectorDeLista1 habilitado verdadero y DESCONECTAR habilitado falso](imagenes/bloques-conectar.webp)
>
> **Por qué está mal:** al conectar, el bloque pone `DESCONECTAR.Habilitado` en `falso`. El botón se pinta de rojo, pero no responde. Los valores son los mismos que en el bloque de desconexión: se copiaron sin invertirlos. La única salida es cerrar la aplicación.
>
> **Cómo mejorarlo:** al conectar, `SelectorDeLista1.Habilitado = falso` y `DESCONECTAR.Habilitado = verdadero`. Al desconectar, al revés, como ya está.

> **Si la conexión falla, la aplicación no dice nada.** Mismo bloque.
>
> **Por qué está mal:** hay un `si … entonces`, pero no un `si no`. Si el módulo está apagado, la persona toca CONECTAR y no ve ninguna respuesta. Además, los botones ON y OFF envían la letra y cambian el foco sin revisar la conexión: la pantalla puede mostrar una luz encendida que en realidad está apagada.
>
> **Cómo mejorarlo:** agrega un `si no` con el aviso "No se pudo conectar". En cada botón, revisa primero `ClienteBluetooth1.Conectado` y cambia la imagen solo si es verdadero.

> **El reporte describe otra placa.** Resumen, marco teórico, objetivo y conclusiones del reporte.
>
> **Por qué está mal:** habla de un ESP32, que ya incluye Bluetooth. La placa usada es una ESP8266: así aparece en la lista de materiales y en las fotografías, y los pines `D1`, `D5`… son los suyos. Justo porque el ESP8266 **no** tiene Bluetooth hizo falta el módulo HC-05.
>
> **Cómo mejorarlo:** cambia ESP32 por ESP8266 y explica que el módulo externo aporta el Bluetooth.

> **El voltaje del módulo está mal descrito.** Paso 2 de la metodología del reporte.
>
> **Por qué está mal:** dice que el módulo se conectó a 3.3 V y llama VSS al pin de alimentación. El módulo indica *Power 3.6V–6V*, así que 3.3 V no alcanza. En la fotografía el cable va a VU, que entrega 5 V: el circuito está bien y el texto no. Quien siga el reporte puede tener un módulo que no enciende o se desconecta.
>
> **Cómo mejorarlo:** escribe "VCC a VU (5 V) y GND a G". VSS es otro nombre de tierra, no de la alimentación.

### Mejoras opcionales

- Usa el mismo color en todos lados: el segundo LED es amarillo en el código, verde en los botones y transparente en el circuito.
- Agrega `Serial.println(val)` para ver en la computadora las letras que llegan. Facilita saber si falla el Bluetooth o el LED.
- Cambia los seis `if` por un `switch`: solo se cumple un caso y queda más claro.
- Agrupa las acciones que se repiten en un procedimiento de App Inventor con tres datos: letra, color e imagen.

### Configuración modificada

- En el proyecto de la aplicación se cambió el nombre de usuario de las carpetas internas por `estudiante`. App Inventor lo reemplaza por el tuyo al importarlo.
- En el encabezado del programa se cambiaron los nombres por "equipo de 2".

## Conceptos para repasar

- [Comunicación serial](../../Guia%20de%20estudio%20-%20Teoria.md#8-comunicación-serial)
- [Bluetooth con el módulo HC-05](../../Guia%20de%20estudio%20-%20Teoria.md#9-bluetooth-con-el-módulo-hc-05)

[Volver a la materia](../../../README.md)
