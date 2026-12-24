# Rutas conectadas con IPv6

Tres routers en línea con direcciones IPv6. Cada ruta indica por qué interfaz sale el paquete. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Comunicar tres redes IPv6 con rutas estáticas conectadas directamente.

| Requisito | Estado |
|---|---|
| Asignar direcciones IPv6 | Cumple |
| Activar el enrutamiento IPv6 | Cumple |
| Crear las rutas por interfaz de salida | Cumple |
| Comunicar las tres redes locales | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC1<br/>acad:3::10"] --- R1["Router1"]
    R1 -- "acad:2::/64" --- R2["Router2"]
    R2 -- "cafe:1::/64" --- R3["Router3"]
    PC2["PC2<br/>acad:1::10"] --- R2
    R3 --- PC3["PC3<br/>cafe:2::10"]
```

Todas las direcciones empiezan con `2001:db8:`, el prefijo reservado para documentación y ejemplos.

| Router | Red local | Enlaces seriales |
|---|---|---|
| Router1 | 2001:db8:acad:3::1/64 | acad:2::1 en S0/1/0 |
| Router2 | 2001:db8:acad:1::1/64 | acad:2::2 en S0/1/0 y cafe:1::2 en S0/1/1 |
| Router3 | 2001:db8:cafe:2::1/64 | cafe:1::1 en S0/1/1 |

## Configuración

```text
! En los tres routers
ipv6 unicast-routing

! Router1
ipv6 route 2001:db8:acad:1::/64 s0/1/0
ipv6 route 2001:db8:cafe:1::/64 s0/1/0
ipv6 route 2001:db8:cafe:2::/64 s0/1/0

! Router2
ipv6 route 2001:db8:acad:3::/64 s0/1/0
ipv6 route 2001:db8:cafe:2::/64 s0/1/1

! Router3
ipv6 route 2001:db8:acad:1::/64 s0/1/1
ipv6 route 2001:db8:acad:2::/64 s0/1/1
ipv6 route 2001:db8:acad:3::/64 s0/1/1
```

Archivo de la práctica: [conectadas-ipv6.pkt](conectadas-ipv6.pkt).

## Comprobación

PC1 llega a PC3 después de cruzar los tres routers:

![Ping desde PC1 hacia 2001:db8:cafe:2::10 con TTL 125](imagenes/01-ping-ipv6.webp)

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las rutas del archivo y cálculo del recorrido de ida y vuelta. Las seis combinaciones entre computadoras se comunican.

### Lo que está bien

- `ipv6 unicast-routing` está activo en los tres routers. Sin él, no reenviarían paquetes.
- Usar solo la interfaz de salida es válido aquí, porque los enlaces son seriales y del otro lado hay un único equipo.

### Mejoras opcionales

- En enlaces Ethernet hay que agregar la dirección del vecino, porque del otro lado puede haber muchos equipos.
- Router1 y Router3 tienen una sola salida. Bastaría con `ipv6 route ::/0 s0/1/0` y `ipv6 route ::/0 s0/1/1`.

## Conceptos para repasar

- [Ruta conectada directamente](../../Guia%20de%20estudio%20-%20Teoria.md#4-ruta-conectada-directamente)
- [Rutas estáticas con IPv6](../../Guia%20de%20estudio%20-%20Teoria.md#9-rutas-estáticas-con-ipv6)

[Volver a los trabajos](../README.md)
