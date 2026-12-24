# ACL con nombre

Dos servidores protegidos con listas que se identifican por su nombre en lugar de un número. Práctica individual en Cisco Packet Tracer.

## Objetivo

Impedir que un equipo llegue al servidor Web y que toda una red llegue al servidor FTP.

| Requisito | Estado |
|---|---|
| Comunicar la red con rutas estáticas | Cumple |
| `bloqueo_web`: PC2 no llega al servidor Web | Cumple |
| `bloqueo_FTP`: la red `192.168.20.0` no llega al servidor FTP | Cumple |
| Verificar el funcionamiento | Cumple |

## Topología

![Dos routers con tres computadoras a la izquierda y dos servidores a la derecha](imagenes/01-topologia.webp)

| Equipo | Dirección | Router |
|---|---|---|
| PC2 | 192.168.10.10 | Router0 |
| PC0 y PC1 | 192.168.20.10 y 192.168.20.20 | Router0 |
| Servidor Web | 192.168.200.100 | Router1, G0/0/0 |
| Servidor FTP | 192.168.100.100 | Router1, G0/0/1 |

## Configuración

```text
! Router0
ip route 192.168.100.0 255.255.255.0 10.0.0.2
ip route 192.168.200.0 255.255.255.0 10.0.0.2

! Router1
ip route 192.168.10.0 255.255.255.0 s0/1/1
ip route 192.168.20.0 255.255.255.0 s0/1/1
!
ip access-list standard bloqueo_web
 deny host 192.168.10.10
 permit any
ip access-list standard bloqueo_FTP
 deny 192.168.20.0 0.0.0.255
 permit any
!
interface g0/0/0
 ip access-group bloqueo_web out
interface g0/0/1
 ip access-group bloqueo_FTP out
```

`0.0.0.255` es la **máscara comodín**: indica que el último octeto puede ser cualquiera.

Archivo de la práctica: [acl-con-nombre.pkt](acl-con-nombre.pkt).

## Comprobación

Antes de aplicar las listas:

![Tres pruebas hacia los servidores con estado Successful](imagenes/02-antes-de-la-acl.webp)

Después:

![Las mismas tres pruebas con estado Failed](imagenes/03-despues-de-la-acl.webp)

| Origen | Servidor Web | Servidor FTP |
|---|---|---|
| PC2, 192.168.10.10 | Bloqueado | Permitido |
| PC0, 192.168.20.10 | Permitido | Bloqueado |
| PC1, 192.168.20.20 | Permitido | Bloqueado |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las listas del archivo y cálculo del recorrido entre los cinco equipos, de ida y de vuelta.

### Lo que está bien

- Los nombres explican para qué sirve cada lista.
- Una lista bloquea un equipo y la otra una red completa, cada una con la sintaxis adecuada.
- Se probaron las mismas conexiones antes y después.

### Mejoras opcionales

> **Las listas bloquean todo, no solo Web o FTP.** Son listas estándar, como pedía la práctica.
> **Por qué conviene saberlo:** PC2 tampoco puede hacer `ping` al servidor ni usar otro servicio de esa red.
> **Cómo mejorarlo:** para bloquear solo el sitio web se usa una lista extendida: `deny tcp host 192.168.10.10 host 192.168.200.100 eq 80`.

- Probar también lo que debe seguir funcionando, como PC2 hacia FTP, y no solo lo bloqueado.

## Conceptos para repasar

- [ACL con nombre](../../Guia%20de%20estudio%20-%20Teoria.md#6-acl-con-nombre)
- [Máscara comodín](../../Guia%20de%20estudio%20-%20Teoria.md#4-máscara-comodín)

[Volver a los trabajos](../README.md)
