# Tráfico con Wireshark

Observar lo que viaja por la red cuando se usa `ping`, primero con una computadora cercana y después con un sitio de Internet. Práctica realizada en equipo.

## Objetivo

| Requisito | Cómo se resuelve | Estado |
|---|---|---|
| Identificar la dirección IP y MAC propias | `ipconfig /all` | Cumple |
| Hacer ping a otra computadora y ver el tráfico | Filtro `icmp` en Wireshark | Cumple |
| Identificar la IP y la MAC del otro equipo | Encabezados del paquete capturado | Cumple |
| Hacer ping a sitios de Internet | `ping` con un nombre de dominio | Cumple |

## Procedimiento

1. Consulta tus direcciones con `ipconfig /all`. Anota la IPv4, la dirección física y la puerta de enlace.
2. Abre Wireshark, elige la interfaz conectada e inicia la captura.
3. Escribe `icmp` en la barra de filtro.
4. Haz ping a otra computadora de la red y detén la captura.
5. Selecciona un paquete y abre sus secciones **Ethernet II** e **Internet Protocol**.
6. Repite el proceso con un dominio.

## Qué se observa

Cada `ping` genera pares de paquetes. Este ejemplo usa direcciones reservadas para documentación:

| Origen | Destino | Protocolo | Información |
|---|---|---|---|
| 192.0.2.10 | 192.0.2.20 | ICMP | Echo (ping) request |
| 192.0.2.20 | 192.0.2.10 | ICMP | Echo (ping) reply |

La diferencia más importante está en la dirección MAC de destino:

| Destino del ping | IP de destino | MAC de destino |
|---|---|---|
| Computadora de la misma red | La de esa computadora | La de esa computadora |
| Sitio de Internet | La del sitio | La del router |

La MAC del sitio nunca aparece, porque solo sirve dentro de su propia red local. La computadora entrega la trama a su puerta de enlace y esta se encarga del resto.

El TTL también cambia. Windows envía sus paquetes con TTL 128. Una respuesta de un equipo cercano conserva un valor alto, y la de un sitio lejano llega con uno menor, porque cada router resta 1.

## Un resultado que puede engañar

```text
Haciendo ping a 192.0.2.64 con 32 bytes de datos:
Respuesta desde 198.51.100.2: TTL expirado en tránsito.
Respuesta desde 198.51.100.2: TTL expirado en tránsito.

Paquetes: enviados = 4, recibidos = 4, perdidos = 0 (0% perdidos)
```

Indica 0 % de pérdida, pero **no hubo conexión**. Quien contestó fue un router, para avisar que descartó el paquete. Windows cuenta ese aviso como recibido. Siempre hay que revisar que la respuesta venga del destino.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de los resultados de cada prueba. La captura no se repitió.

### Lo que está bien

- El filtro `icmp` separa el tráfico del ping del resto.
- Se comparó un destino local con dos de Internet.

### Mejoras opcionales

- Explicar los intentos fallidos. Los mensajes de tiempo agotado y TTL expirado dan pistas distintas.
- Agregar el filtro `arp` antes del primer ping. Permite ver cómo la computadora pregunta por la MAC del destino.
- Usar `tracert` para ver los routers del camino.

> Captura solo en redes propias o donde tengas permiso. Una captura contiene direcciones y puede incluir datos de otras personas, así que no conviene publicarla.

## Conceptos para repasar

- [Direcciones de un dispositivo](../../Guia%20de%20estudio%20-%20Teoria.md#3-direcciones-de-un-dispositivo)
- [Comprobar la conexión con ping](../../Guia%20de%20estudio%20-%20Teoria.md#6-comprobar-la-conexión-con-ping)

[Volver a los trabajos](../README.md)
