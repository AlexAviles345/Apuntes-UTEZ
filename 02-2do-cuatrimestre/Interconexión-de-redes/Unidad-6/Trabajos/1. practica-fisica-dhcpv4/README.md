# Práctica física de DHCPv4

Dos routers reales que entregan direcciones a las computadoras de su red. Práctica realizada en equipo en el laboratorio.

## Objetivo

Configurar cada router como servidor DHCP y comunicar las dos redes con rutas estáticas.

| Requisito | Estado |
|---|---|
| Activar el enlace serial y crear las rutas | Cumple |
| Configurar el servidor DHCP en ambos routers | Cumple |
| Obtener la dirección de forma automática | Cumple |
| Comunicar las dos computadoras | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC 1<br/>recibe 192.168.10.10"] --- R1["Router 1<br/>F0/0: 192.168.10.1"]
    R1 -- "10.2.2.0/30<br/>.2 — .1" --- R2["Router 2<br/>G0/1: 192.168.30.1"]
    R2 --- PC2["PC 2<br/>recibe 192.168.30.2"]
```

## Configuración

Router 2:

```text
interface g0/1
 ip address 192.168.30.1 255.255.255.0
 no shutdown
ip dhcp pool RED.30
 network 192.168.30.0 255.255.255.0
 default-router 192.168.30.1
ip route 192.168.10.0 255.255.255.0 s0/0/1
```

Router 1 atiende la red `192.168.10.0` y tiene una ruta hacia `192.168.30.0` por `s0/0/0`. Su configuración de DHCP no quedó registrada, pero sí la dirección que entregó.

En la computadora se elige **Obtener una dirección IP automáticamente** y se revisa con `ipconfig /all`.

## Comprobación

Router 2 conoce la red del otro extremo por la ruta estática, marcada con `S`:

![Tabla de rutas de Router 2](imagenes/01-tabla-de-rutas.webp)

| Dato recibido | PC 1 | PC 2 |
|---|---|---|
| Dirección | 192.168.10.10 | 192.168.30.2 |
| Máscara | 255.255.255.0 | 255.255.255.0 |
| Puerta de enlace | 192.168.10.1 | 192.168.30.1 |
| Duración | 1 día | 1 día |

`show ip dhcp binding` mostró esas mismas direcciones como `Automatic`.

El ping entre las computadoras respondió 4 de 4 en ambos sentidos. `TTL=126` indica que cruzó dos routers:

![Ping correcto a 192.168.10.10](imagenes/02-ping-entre-redes.webp)

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación de las rutas, las asignaciones y las respuestas registradas durante la práctica.

### Lo que está bien

- Cada computadora recibió dirección, máscara y puerta de enlace correctas.
- Se verificó en los dos lados: en el router y en la computadora.

### Errores y cómo corregirlos

> **No se reservaron direcciones para equipos fijos.** Conjunto `RED.30`, que entregó `192.168.30.2`, la primera libre.
> **Por qué está mal:** el router protege solo su propia dirección. Una impresora o un servidor configurado a mano podría terminar con una dirección ya entregada.
> **Cómo mejorarlo:** antes de crear el conjunto, `ip dhcp excluded-address 192.168.30.1 192.168.30.9`.

> **Las computadoras no recibieron servidor DNS.** Falta en el conjunto.
> **Por qué está mal:** podrían llegar a una dirección IP, pero no abrir una página por su nombre.
> **Cómo mejorarlo:** agregar `dns-server` con la dirección del servidor.

### Mejoras opcionales

- Usar un nombre de conjunto sin punto, como `RED30`, para que sea más fácil de leer.
- Al terminar en un equipo compartido, borrar las asignaciones con `clear ip dhcp binding *`.

## Conceptos para repasar

- [Configurar el servidor](../../Guia%20de%20estudio%20-%20Teoria.md#4-configurar-el-servidor-en-un-router)
- [Resumen de DHCPv4](../../../Unidad-5/Trabajos/2.%20resumen-dhcpv4/README.md)

[Volver a la materia](../../../README.md)
