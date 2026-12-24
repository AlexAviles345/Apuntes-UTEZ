# TCP y UDP

Comparar cómo se comunican cuatro servicios, HTTP, FTP, DNS y correo, y qué protocolo de transporte usa cada uno. Práctica realizada en equipo en el modo de simulación de Cisco Packet Tracer.

## Objetivo

| Requisito | Estado |
|---|---|
| Generar tráfico de los cuatro servicios | Cumple |
| Identificar puertos, números de secuencia e indicadores | Cumple |
| Explicar cuándo la comunicación es confiable | Cumple |

## Qué se observa

| Servicio | Transporte | Puerto del cliente | Puerto del servidor | ¿Confirma la entrega? |
|---|---|---|---|---|
| HTTP | TCP | 1031 | 80 | Sí |
| FTP | TCP | 1025 | 21 | Sí |
| DNS | UDP | Temporal | 53 | No |
| SMTP | TCP | 1025 | 25 | Sí |

Los puertos del cliente son temporales y cambian en cada conexión.

### La conexión ocurre antes que los datos

La PDU de HTTP tarda en aparecer porque primero TCP establece la conexión. En FTP y SMTP, la primera PDU tiene los indicadores `0b00000010`: solo está activo **SYN**.

| Paso | Dirección | Indicadores | Secuencia | Confirmación |
|---|---|---|---|---|
| 1 | Cliente a servidor | SYN | 0 | 0 |
| 2 | Servidor a cliente | SYN, ACK | 0 | 1 |
| 3 | Cliente a servidor | ACK | 1 | 1 |

Los números son relativos: Packet Tracer empieza en 0 para que sea más fácil leerlos. En una conexión real, cada equipo elige un número inicial difícil de predecir.

La primera PDU con contenido de HTTP lleva **ACK** y **PSH**. PSH pide entregar esos datos a la aplicación sin esperar más.

### La respuesta invierte los puertos

Si el cliente envía desde el 1025 hacia el 25, el servidor responde desde el 25 hacia el 1025. Así cada equipo sabe a qué aplicación pertenecen los datos.

### DNS no establece conexión

En UDP no hay números de secuencia ni confirmación. Para una consulta corta, conectarse tardaría más que preguntar otra vez. Si la respuesta no llega, el programa repite la consulta. DNS también puede usar TCP, por ejemplo con respuestas grandes.

### Varias conversaciones en el mismo cable

Los paquetes de los cuatro servicios se alternan en el enlace del servidor. Eso es **multiplexación**, y los puertos permiten separarlos al llegar.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de los valores registrados en cada paso. La simulación no se repitió.

### Lo que está bien

- Se filtró un protocolo a la vez, lo que facilita seguir cada conversación.
- Se comparó la PDU de ida con la de regreso.

### Mejoras opcionales

- Agregar POP3, puerto 110, para completar el recorrido: SMTP envía el correo y POP3 lo descarga.
- Observar también el cierre de la conexión con FIN.
- HTTP, FTP, SMTP y POP3 viajan sin cifrar en esta práctica. Sus versiones seguras usan TLS, y HTTPS trabaja en el puerto 443.

## Conceptos para repasar

- [TCP y UDP](../../Guia%20de%20estudio%20-%20Teoria.md#7-tcp-y-udp)

[Volver a los trabajos](../README.md)
