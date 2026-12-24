# Configuración de routers

Dos routers unidos por un enlace serial. El primero atiende dos redes IPv4 y el segundo, dos redes IPv6. Práctica individual en Cisco Packet Tracer.

## Objetivo

Asignar direcciones a routers y computadoras, proteger ambos routers y comprobar la comunicación dentro de cada lado.

| Requisito | Estado |
|---|---|
| Asignar las direcciones a routers y computadoras | Cumple |
| Comunicar PC1 con PC2 | Cumple |
| Comunicar PC3 con PC4 | Cumple |
| Configurar nombre, contraseñas y aviso | Cumple |
| Ocultar las contraseñas | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC1<br/>172.16.20.10/25"] --- S1["S1"] --- R1["R1"]
    PC2["PC2<br/>172.16.20.138/25"] --- S2["S2"] --- R1
    R1 -- "209.165.200.224/30" --- R2["R2"]
    R2 --- S3["S3"] --- PC3["PC3<br/>2001:db8:c0de:12::a/64"]
    R2 --- S4["S4"] --- PC4["PC4<br/>2001:db8:c0de:13::a/64"]
```

| Router | Interfaz | Dirección | Red que atiende |
|---|---|---|---|
| R1 | G0/0/0 | 172.16.20.1/25 | 172.16.20.0/25 |
| R1 | G0/0/1 | 172.16.20.129/25 | 172.16.20.128/25 |
| R1 | S0/1/0 | 209.165.200.225/30 | Enlace serial |
| R2 | G0/0/0 | 2001:db8:c0de:12::1/64 | Red de PC3 |
| R2 | G0/0/1 | 2001:db8:c0de:13::1/64 | Red de PC4 |
| R2 | S0/1/0 | 209.165.200.226/30 | Enlace serial |

El prefijo `/25` divide `172.16.20.0/24` en dos mitades. PC1 y PC2 parecen vecinas, pero están en redes distintas y necesitan al router.

## Configuración

```text
interface g0/0/0
 ip address 172.16.20.1 255.255.255.128
 no shutdown
interface g0/0/1
 ip address 172.16.20.129 255.255.255.128
 no shutdown
interface s0/1/0
 ip address 209.165.200.225 255.255.255.252
 no shutdown
```

En R2, las interfaces de las computadoras llevan IPv6. `ipv6 unicast-routing` permite pasar paquetes de una red a la otra:

```text
ipv6 unicast-routing
interface g0/0/0
 ipv6 address 2001:db8:c0de:12::1/64
 no shutdown
interface g0/0/1
 ipv6 address 2001:db8:c0de:13::1/64
 no shutdown
```

## Archivo de Packet Tracer

[configuracion-de-routers.pkt](configuracion-de-routers.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real.

## Comprobación

PC2 a PC1, dentro del lado IPv4:

![Respuesta de 172.16.20.10 a cuatro paquetes](imagenes/01-ping-ipv4.webp)

PC3 a PC4, dentro del lado IPv6:

![Respuesta de 2001:db8:c0de:13::a a cuatro paquetes](imagenes/02-ping-ipv6.webp)

El valor `TTL=127` indica que el paquete pasó por un router: salió con 128 y el router le restó 1.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las direcciones del archivo y cálculo del recorrido entre los cuatro equipos.

### Lo que está bien

- Las dos mitades `/25` están bien calculadas y no se enciman.
- Cada computadora usa como puerta de enlace la interfaz de su propia red.
- Ambos routers tienen contraseñas en consola, acceso remoto y modo privilegiado.

### Errores y cómo corregirlos

> **La configuración no está guardada.** Ambos routers del archivo carecen de configuración de inicio.
> **Por qué está mal:** al apagar un router se perderían direcciones y contraseñas.
> **Cómo mejorarlo:** ejecutar `copy running-config startup-config` en cada router.

### Mejoras opcionales

> **Los lados IPv4 e IPv6 no se comunican entre sí.** R1 y R2.
> **Por qué conviene cambiarlo:** la práctica no lo pedía, pero un equipo que solo usa IPv4 no puede hablar con uno que solo usa IPv6.
> **Cómo mejorarlo:** configurar las dos versiones en todas las interfaces (*dual stack*) y agregar rutas en ambos routers.

- Limitar las líneas VTY a SSH con usuarios propios.

## Conceptos para repasar

- [Interfaces con IPv4 e IPv6](../../Guia%20de%20estudio%20-%20Teoria.md#4-interfaces-con-ipv4-e-ipv6)
- [Leer el resultado de un ping](../../Guia%20de%20estudio%20-%20Teoria.md#8-leer-el-resultado-de-un-ping)

[Volver a los trabajos](../README.md)
