# Subredes de IPv4

Dividir una red en partes iguales para dos áreas de un cliente y dejar espacio para crecer. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Dividir `192.168.0.0/24` con una sola máscara para todas las subredes.

| Requisito | Resultado | Estado |
|---|---|---|
| LAN-A con al menos 50 hosts | 62 disponibles | Cumple |
| LAN-B con al menos 40 hosts | 62 disponibles | Cumple |
| Dos subredes libres para el futuro | Quedan dos | Cumple |
| Comunicación entre ambas redes | `ping` de PC-A a PC-B | Cumple |

## Cómo se eligió la máscara

Hacen falta 4 subredes y 50 hosts en la más grande:

| Prefijo | Subredes | Hosts | ¿Alcanzan las subredes? | ¿Alcanzan los hosts? |
|---|---|---|---|---|
| `/25` | 2 | 126 | No | Sí |
| **`/26`** | **4** | **62** | **Sí** | **Sí** |
| `/27` | 8 | 30 | Sí | No |

Solo `/26` cumple ambas condiciones.

| Subred | Dirección de red | Hosts | Difusión | Uso |
|---|---|---|---|---|
| 1 | 192.168.0.0 | .1 a .62 | .63 | LAN-A |
| 2 | 192.168.0.64 | .65 a .126 | .127 | LAN-B |
| 3 | 192.168.0.128 | .129 a .190 | .191 | Libre |
| 4 | 192.168.0.192 | .193 a .254 | .255 | Libre |

## Topología y direcciones

```mermaid
flowchart LR
    PA["PC-A"] --- SA["Switch LAN-A"] --- R["Router del cliente"]
    R --- SB["Switch LAN-B"] --- PB["PC-B"]
    R --- ISP["Router del proveedor"]
```

| Dispositivo | Interfaz | Dirección | Puerta de enlace |
|---|---|---|---|
| Router del cliente | G0/0 | 192.168.0.1 | |
| Router del cliente | G0/1 | 192.168.0.65 | |
| Switch LAN-A | VLAN 1 | 192.168.0.2 | 192.168.0.1 |
| Switch LAN-B | VLAN 1 | 192.168.0.66 | 192.168.0.65 |
| PC-A | NIC | 192.168.0.62 | 192.168.0.1 |
| PC-B | NIC | 192.168.0.126 | 192.168.0.65 |

Todas usan la máscara `255.255.255.192`. La primera dirección de cada subred es la del router y la última, la de la computadora.

## Configuración

```text
Router(config)# hostname CustomerRouter
CustomerRouter(config)# enable secret <contraseña>
CustomerRouter(config)# line console 0
CustomerRouter(config-line)# password <contraseña>
CustomerRouter(config-line)# login
CustomerRouter(config-line)# exit
CustomerRouter(config)# interface g0/0
CustomerRouter(config-if)# ip address 192.168.0.1 255.255.255.192
CustomerRouter(config-if)# no shutdown
CustomerRouter(config-if)# interface g0/1
CustomerRouter(config-if)# ip address 192.168.0.65 255.255.255.192
CustomerRouter(config-if)# no shutdown
CustomerRouter(config-if)# end
CustomerRouter# copy running-config startup-config
```

En cada switch se asigna la dirección de administración:

```text
Switch(config)# interface vlan 1
Switch(config-if)# ip address 192.168.0.2 255.255.255.192
Switch(config-if)# no shutdown
Switch(config-if)# exit
Switch(config)# ip default-gateway 192.168.0.1
```

Las interfaces de un router están apagadas al inicio. Sin `no shutdown`, la dirección está configurada, pero no responde.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** cálculo de cada subred y revisión de las direcciones. La simulación no se repitió.

### Lo que está bien

- Se compararon todas las máscaras antes de elegir.
- Cada computadora se probó primero con su puerta de enlace y después con la otra red. Ese orden ayuda a localizar una falla.

### Mejoras opcionales

- Con VLSM, LAN-A y LAN-B seguirían en `/26`, pero las futuras áreas podrían ocupar solo lo que necesiten.

## Conceptos para repasar

- [Subredes del mismo tamaño](../../Guia%20de%20estudio%20-%20Teoria.md#2-subredes-del-mismo-tamaño)

[Volver a los trabajos](../README.md)
