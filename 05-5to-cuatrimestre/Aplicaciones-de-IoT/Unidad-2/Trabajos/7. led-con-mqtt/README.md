# LED controlado con MQTT

Dos programas que usan MQTT, un protocolo de mensajes para dispositivos. La placa recibe órdenes para un LED y publica mensajes.

## Objetivo

| Requisito | Estado |
|---|---|
| Conectarse a un servidor MQTT | Cumple parcialmente: el primer programa no se identifica |
| Encender y apagar un LED con un mensaje | Cumple |
| Publicar la lectura de un sensor | No cumple: publica un valor fijo |
| Publicar mensajes cada cierto tiempo | Cumple |

## Cómo funciona

En MQTT, los dispositivos no se hablan entre sí. Todos se conectan a un servidor, llamado *broker*, y usan temas:

```mermaid
flowchart LR
    T[Teléfono o PC] -- publica 1 en utez/led --> B((Broker))
    B -- entrega 1 --> E[ESP8266]
    E -- publica en utez/esp8266 --> B
    B -- entrega el mensaje --> T
```

| Programa | Se suscribe a | Publica en |
|---|---|---|
| [Prueba_MQTT](Prueba_MQTT/Prueba_MQTT.ino) | `utez/cecadec` | `utez/docencia6`, cada 5 segundos |
| [mqtt_esp8266](mqtt_esp8266/mqtt_esp8266.ino) | `utez/led` | `utez/esp8266`, cada 2 segundos |

En los dos, el mensaje `1` enciende el LED y `0` lo apaga. El segundo programa se basa en el ejemplo de la biblioteca PubSubClient.

## Ejecución

1. Instala la biblioteca **PubSubClient**.
2. Copia `credenciales.example.h` con el nombre `credenciales.h` en la carpeta del programa y escribe tu red. El broker de ejemplo es público y sirve para pruebas.
3. Sube el programa a una placa ESP8266. `Prueba_MQTT` usa 9600 baudios y `mqtt_esp8266`, 115200.
4. Con un cliente como [MQTT Explorer](https://mqtt-explorer.com/), conéctate al mismo broker y publica `1` en el tema del LED.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación en la computadora con una placa, sensores y botones simulados, y lectura de todo el código. No se probó en una placa real.

### Lo que está bien

- `mqtt_esp8266` crea un identificador distinto en cada conexión.
- También mide el tiempo con `millis`: publicó sin dejar de recibir mensajes.
- Los dos vuelven a suscribirse después de reconectarse.

### Errores y cómo corregirlos

> **Se publica un número fijo.** [Prueba_MQTT.ino](Prueba_MQTT/Prueba_MQTT.ino#L116-L121), líneas 116 a 121.
> **Por qué está mal:** `fotoval` recibe la lectura del sensor y en la siguiente línea se cambia por 21. Con una lectura real de 700 se publicó `Humedad: 21`. Además, el sensor mide luz, no humedad.
> **Cómo mejorarlo:** borrar `fotoval = 21;` y escribir `sprintf(datos, "Luz: %d", fotoval);`.

> **El identificador está vacío.** [Prueba_MQTT.ino](Prueba_MQTT/Prueba_MQTT.ino#L71), línea 71.
> **Por qué está mal:** cada cliente debe tener un nombre único. Algunos brokers rechazan el nombre vacío. Si dos clientes usan el mismo, el broker desconecta al anterior.
> **Cómo mejorarlo:** crear uno distinto, como en `mqtt_esp8266.ino`, línea 68.

> **Las órdenes tardan hasta 5 segundos.** [Prueba_MQTT.ino](Prueba_MQTT/Prueba_MQTT.ino#L124), línea 124.
> **Por qué está mal:** `delay(5000)` detiene toda la placa, incluida la recepción de mensajes.
> **Cómo mejorarlo:** publicar con `millis` y dejar libre a `mqttClient.loop()`:
>
> ```cpp
> if (millis() - ultimoEnvio >= 5000) {
>   ultimoEnvio = millis();
>   mqttClient.publish("utez/docencia6", datos);
> }
> ```

> **Un texto cualquiera apaga el LED.** [Prueba_MQTT.ino](Prueba_MQTT/Prueba_MQTT.ino#L54), línea 54.
> **Por qué está mal:** `atoi` devuelve 0 si el mensaje no es un número. Al recibir `hola`, el LED se apagó.
> **Cómo mejorarlo:** comparar el texto completo: `if (resultS == "1")` y `else if (resultS == "0")`.

> **Se revisa solo la primera letra.** [mqtt_esp8266.ino](mqtt_esp8266/mqtt_esp8266.ino#L53-L58), líneas 53 a 58.
> **Por qué está mal:** el mensaje `10` también enciende el LED. Si llega vacío, se lee un dato que no existe.
> **Cómo mejorarlo:** comprobar el tamaño: `if (length == 1 && payload[0] == '1')`.

> **Cualquiera puede controlar el LED.** [Prueba_MQTT.ino](Prueba_MQTT/Prueba_MQTT.ino#L92) y [mqtt_esp8266.ino](mqtt_esp8266/mqtt_esp8266.ino#L91).
> **Por qué está mal:** en un broker público no hay contraseña ni cifrado. Quien conozca el tema puede leer los datos y mandar órdenes.
> **Cómo mejorarlo:** para un proyecto real, usar un broker propio con usuario, contraseña y TLS, normalmente en el puerto 8883.

### Mejoras opcionales

- Mostrar `resultS` solo cuando llega un mensaje nuevo.
- Guardar los temas en constantes al inicio del programa.

### Configuración modificada

- La red, la contraseña y la dirección del broker pasaron a `credenciales.h`, que no se sube.
- Los mensajes de prueba tenían el nombre de una persona. Ahora dicen «Prueba de conexion» y «Mensaje».

## Conceptos para repasar

- Broker, temas, publicar y suscribirse
- Identificador de cliente
- Función *callback*
- Seguridad en MQTT

[Volver a los trabajos](../README.md)
