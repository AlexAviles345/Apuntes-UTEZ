# Direcciones MAC e IP

Seguir un paquete salto por salto para ver qué direcciones cambian. Práctica realizada en equipo en Cisco Packet Tracer, con el modo de simulación.

## Objetivo

| Requisito | Estado |
|---|---|
| Registrar las direcciones de un ping dentro de la misma red | Cumple |
| Registrar las direcciones de un ping hacia otra red | Cumple |
| Comparar el comportamiento de cada dispositivo | Cumple |

## Topología

```mermaid
flowchart LR
    A["172.16.31.5"] --- S1["Switch 1"]
    H["Hub"] --- S1
    B["172.16.31.2"] --- H
    S1 --- R["Router"]
    R --- S0["Switch 0"]
    S0 --- AP["Punto de acceso"]
    AP -.- C["10.10.10.2"]
```

## Procedimiento

1. Haz un ping normal para que los equipos completen sus tablas ARP.
2. Cambia al modo de simulación y repite el ping.
3. Abre el paquete en cada dispositivo y anota las direcciones de la pestaña de salida.
4. Compara los tramos.

## Qué se observa

**Dentro de la misma red**, de 172.16.31.5 a 172.16.31.2, las MAC son las de ambos equipos durante todo el recorrido.

**Hacia otra red**, de 172.16.31.5 a 10.10.10.2:

| Dispositivo | MAC de origen | MAC de destino | IP de origen | IP de destino |
|---|---|---|---|---|
| 172.16.31.5 | PC de origen | Router, lado 172 | 172.16.31.5 | 10.10.10.2 |
| Switch 1 | PC de origen | Router, lado 172 | No la usa | No la usa |
| Router | Router, lado 10 | PC de destino | 172.16.31.5 | 10.10.10.2 |
| Switch 0 | Router, lado 10 | PC de destino | No la usa | No la usa |
| 10.10.10.2, respuesta | PC de destino | Router, lado 10 | 10.10.10.2 | 172.16.31.5 |

El router retira la trama que recibió y crea otra para la siguiente red. Por eso las MAC cambian ahí y en ningún otro punto.

## Qué hace cada dispositivo

| Dispositivo | Comportamiento |
|---|---|
| Hub | Repite la señal por todos los puertos. Los equipos a los que no va dirigida la descartan |
| Switch | Usa la MAC de destino y no modifica la trama |
| Punto de acceso | Convierte entre el formato de Ethernet y el de Wi-Fi, 802.11 |
| Router | Usa la IP de destino y crea una trama nueva |

En la trama, la MAC de **destino** va primero. Así un switch puede decidir por dónde enviarla antes de recibirla completa.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las tablas de cada recorrido. La simulación no se repitió.

### Lo que está bien

- Se compararon un recorrido local y uno remoto, y así queda clara la función del router.
- Se registró también la respuesta, donde origen y destino se invierten.

### Errores y cómo corregirlos

> **El punto de acceso se clasificó como dispositivo de capa 1.** Comparación con el hub.
> **Por qué está mal:** el hub solo repite señales y sí es de capa 1. El punto de acceso lee las direcciones MAC y cambia el formato de la trama, así que trabaja en la capa 2.
> **Cómo mejorarlo:** separar ambos dispositivos en la tabla, como aparece arriba.

## Conceptos para repasar

- [Cómo viaja un paquete entre redes](../../Guia%20de%20estudio%20-%20Teoria.md#4-cómo-viaja-un-paquete-entre-redes)
- [Hub, switch y router](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#5-hub-switch-y-router)

[Volver a los trabajos](../README.md)
