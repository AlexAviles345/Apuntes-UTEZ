# Bot de Telegram para luces y alarma

Una placa ESP8266 recibe órdenes desde un chat de Telegram para encender dos luces, y manda un aviso cuando se activa un sensor.

## Objetivo

| Requisito | Estado |
|---|---|
| Encender y apagar dos luces desde el chat | Cumple |
| Consultar el estado de las luces | Cumple |
| Mostrar la lista de opciones | Cumple parcialmente: no responde a `/help` |
| Avisar cuando se activa el sensor | Cumple parcialmente: repite el aviso sin parar |

## Cómo funciona

```mermaid
sequenceDiagram
    participant U as Chat de Telegram
    participant T as Servidor de Telegram
    participant E as ESP8266
    U->>T: /focoSalaOn
    loop Cada 250 ms
        E->>T: ¿Hay mensajes nuevos?
    end
    T-->>E: /focoSalaOn
    Note over E: Enciende el LED rojo
    E->>T: Luz de la sala encendida
    T-->>U: Luz de la sala encendida
```

| Mensaje | Acción |
|---|---|
| `/focoSalaOn` y `/focoSalaOff` | LED rojo, en D6 |
| `/focoPatioOn` y `/focoPatioOff` | LED verde, en D5 |
| `/apagarTodo` | Apaga los dos |
| `/report` | Muestra el estado de las luces |
| `help` | Muestra las opciones |

El sensor está en D7. El LED de la placa se enciende cuando hay Wi-Fi.

La placa se conecta por HTTPS. Por eso el programa consulta la hora de internet: la necesita para comprobar si el certificado de Telegram está vigente.

## Ejecución

1. En Telegram, busca **BotFather**, envía `/newbot` y guarda el token que te da.
2. Busca **IDBot**, envía `/getid` y guarda tu número de chat.
3. En la carpeta `ESP8266_TELEGRAM`, copia `credenciales.example.h` con el nombre `credenciales.h` y escribe tu red, el token y el número de chat.
4. Instala las bibliotecas **UniversalTelegramBot** y **ArduinoJson**.
5. Sube el programa a una placa ESP8266 y escribe a tu bot.

El token es la contraseña del bot. Si se publica por error, cámbialo en BotFather con `/revoke`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real. Se enviaron mensajes desde dos chats distintos.

### Lo que está bien

- Usa HTTPS y comprueba el certificado del servidor.
- Atiende todos los mensajes pendientes antes de continuar.
- El reporte lee el estado real de los pines, no una variable que podría estar atrasada.

### Errores y cómo corregirlos

> **Cualquier persona puede controlar las luces.** [ESP8266_TELEGRAM.ino](ESP8266_TELEGRAM/ESP8266_TELEGRAM.ino#L41-L51), líneas 41 a 51.
> **Por qué está mal:** no se revisa quién escribe. En la simulación, un chat desconocido encendió la luz y la respuesta llegó al dueño. Los bots se pueden encontrar por su nombre.
> **Cómo mejorarlo:** comparar el chat antes de atender el mensaje:
>
> ```cpp
> String chat_id = bot.messages[i].chat_id;
> if (chat_id != CHAT_ID) {
>   bot.sendMessage(chat_id, "No tienes permiso", "");
>   continue;
> }
> ```

> **El aviso del sensor se repite sin parar.** [ESP8266_TELEGRAM.ino](ESP8266_TELEGRAM/ESP8266_TELEGRAM.ino#L159-L162), líneas 159 a 162.
> **Por qué está mal:** mientras el sensor esté activo, cada vuelta envía otro mensaje. En un minuto simulado fueron 86. Telegram limita los envíos y puede bloquear el bot un rato, y las órdenes tardan más en atenderse.
> **Cómo mejorarlo:** avisar solo cuando cambia de estado:
>
> ```cpp
> int alarma = digitalRead(sensor);
> if (alarma == LOW && alarmaAnterior == HIGH) {
>   bot.sendMessage(CHAT_ID, "Movimiento detectado", "");
> }
> alarmaAnterior = alarma;
> ```

> **El bot no responde a `/help`.** [ESP8266_TELEGRAM.ino](ESP8266_TELEGRAM/ESP8266_TELEGRAM.ino#L108), línea 108.
> **Por qué está mal:** solo reconoce `help` y `Help`. Los demás comandos llevan diagonal, así que es lo primero que alguien escribiría.
> **Cómo mejorarlo:** agregar `/help` y también `/start`, que Telegram envía al abrir un bot.

### Mejoras opcionales

- Consultar mensajes cada segundo en lugar de cada 250 ms. Cada consulta detiene la placa un momento.
- Usar `INPUT_PULLUP` en el sensor. Sin resistencia, un cable suelto puede activar la alarma.
- Decir «Movimiento» o «Apertura» según el sensor: el comentario habla de una puerta y el mensaje, de movimiento.

### Configuración modificada

- La red, la contraseña, el token y el número de chat pasaron a `credenciales.h`, que no se sube.

## Conceptos para repasar

- API de Telegram
- Preguntar al servidor cada cierto tiempo
- Autorización: quién puede dar órdenes
- Certificados y HTTPS

[Volver a los trabajos](../README.md)
