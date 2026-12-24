# Rutas combinadas

Dos redes locales deben llegar a un servidor remoto por un enlace directo o, si falla, por un router intermedio que también conecta con el proveedor de Internet. Práctica individual en Cisco Packet Tracer.

## Objetivo

Usar en una misma red rutas de siguiente salto, conectadas directamente, predeterminadas y flotantes.

| Requisito | Estado |
|---|---|
| Rutas de siguiente salto en R1 y R3 | Cumple |
| Rutas conectadas directamente en R2 | Cumple |
| Ruta predeterminada de R2 hacia el ISP | Cumple |
| Ruta flotante de R1 hacia `198.0.0.0` | Cumple |
| Mantener la comunicación al caer el enlace directo | No cumple |

## Topología

| Router | Redes locales | Enlaces |
|---|---|---|
| R1 | 192.168.10.1/24 y 192.168.11.1/24 | 10.10.10.1/30 hacia R3 y 10.10.4.1/30 hacia R2 |
| R2 | — | 10.10.4.2/30, 10.10.3.2/30 y 200.33.100.1/30 hacia el ISP |
| R3 | 198.0.0.1/24 | 10.10.10.2/30 hacia R1 y 10.10.3.1/30 hacia R2 |

Camino principal, de R1 directo a R3:

![El paquete sale de R1 por el enlace directo hacia R3](imagenes/01-enlace-principal.webp)

Camino de respaldo, de R1 a R2 y después a R3:

![Sin el enlace directo, el paquete sale de R1 hacia R2](imagenes/02-enlace-caido.webp)

## Configuración

```text
! R1
ip route 198.0.0.0 255.255.255.0 10.10.10.2
ip route 198.0.0.0 255.255.255.0 10.10.4.2 5
ip route 200.33.100.0 255.255.255.252 10.10.4.2
ip route 10.10.3.0 255.255.255.252 10.10.4.2

! R2
ip route 192.168.10.0 255.255.255.0 s0/1/1
ip route 192.168.11.0 255.255.255.0 s0/1/1
ip route 10.10.10.0 255.255.255.252 s0/1/1
ip route 198.0.0.0 255.255.255.0 s0/2/0
ip route 0.0.0.0 0.0.0.0 s0/1/0

! R3
ip route 192.168.10.0 255.255.255.0 10.10.10.1
ip route 192.168.11.0 255.255.255.0 10.10.10.1
ip route 10.10.4.0 255.255.255.252 10.10.3.2
ip route 200.33.100.0 255.255.255.252 10.10.3.2
```

Archivo de la práctica: [combinadas.pkt](combinadas.pkt).

## Comprobación

| Prueba | Original | Con las correcciones |
|---|---|---|
| Entre las tres computadoras, enlaces activos | 6 de 6 | 6 de 6 |
| Entre las tres computadoras, sin R1–R3 | 2 de 6 | 6 de 6 |
| De cada computadora al ISP, 200.33.100.2 | 0 de 3 | 3 de 3 |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La ruta flotante lleva el paquete hasta su destino, pero la respuesta se pierde.
**Comprobado con:** revisión de las rutas del archivo y cálculo del recorrido de ida y vuelta, antes y después de corregir.

### Lo que está bien

- La ruta flotante de R1 tiene la distancia correcta y entra solo cuando hace falta.
- R2 usa la ruta predeterminada únicamente hacia el proveedor.

### Errores y cómo corregirlos

> **R3 no tiene ruta de respaldo hacia las redes de R1.** Solo conoce el camino por `10.10.10.1`.
> **Por qué está mal:** al caer el enlace directo, R3 pierde esa ruta y descarta las respuestas. La prueba mostró el paquete de ida, no el de vuelta, y por eso el fallo no se notó.
> **Cómo mejorarlo:** `ip route 192.168.10.0 255.255.255.0 10.10.3.2 5` e `ip route 192.168.11.0 255.255.255.0 10.10.3.2 5` en R3.

> **El ISP no sabe cómo responder.** Su router no tiene ninguna ruta.
> **Por qué está mal:** las redes locales no reciben respuesta de `200.33.100.2`.
> **Cómo mejorarlo:** en el simulador bastan `ip route 192.168.10.0 255.255.254.0 200.33.100.1` e `ip route 198.0.0.0 255.255.255.0 200.33.100.1`. Un proveedor real no enruta direcciones privadas: el router de salida las traduce con NAT.

### Mejoras opcionales

- Agregar en R1 y R3 una ruta predeterminada hacia R2 para poder salir a cualquier red de Internet: `ip route 0.0.0.0 0.0.0.0 10.10.4.2` en R1 y `ip route 0.0.0.0 0.0.0.0 10.10.3.2` en R3.
- Al probar un respaldo, revisar que el ping termine y no solo hacia dónde sale el primer paquete.

## Conceptos para repasar

- [Ruta flotante](../../Guia%20de%20estudio%20-%20Teoria.md#7-ruta-flotante)
- [Camino de ida y de vuelta](../../Guia%20de%20estudio%20-%20Teoria.md#10-camino-de-ida-y-de-vuelta)

[Volver a los trabajos](../README.md)
