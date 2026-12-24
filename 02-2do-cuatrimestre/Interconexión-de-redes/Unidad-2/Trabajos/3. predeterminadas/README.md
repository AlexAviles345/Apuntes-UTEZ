# Rutas predeterminadas

Tres redes locales, un router central y un router de salida hacia Internet. Cada router usa un tipo de ruta distinto. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Combinar rutas de siguiente salto, conectadas directamente y predeterminadas.

| Requisito | Estado |
|---|---|
| Rutas de siguiente salto en Router1 | Cumple |
| Rutas conectadas directamente en Router3 | Cumple |
| Rutas predeterminadas en Router2 y Router4 | Cumple |
| Comunicar las tres redes locales | Cumple |
| Llegar desde las redes locales hasta Router4 | No cumple |

## Topología

![Router2 en el centro, unido a Router1, Router3 y Router4](imagenes/01-topologia.webp)

| Router | Red local | Enlaces |
|---|---|---|
| Router1 | 192.168.0.1/24 | 10.0.0.1/30 |
| Router2 | 192.168.1.1/24 | 10.0.0.2/30, 10.1.0.2/30 y 10.2.0.1/30 |
| Router3 | 192.168.3.1/24 | 10.1.0.1/30 |
| Router4 | — | 10.2.0.2/30 y 200.133.35.1/30 hacia Internet |

## Configuración

```text
! Router1: siguiente salto
ip route 192.168.1.0 255.255.255.0 10.0.0.2
ip route 192.168.3.0 255.255.255.0 10.0.0.2
ip route 10.1.0.0 255.255.255.252 10.0.0.2
ip route 10.2.0.0 255.255.255.252 10.0.0.2
ip route 200.133.35.0 255.255.255.252 10.0.0.2

! Router3: conectadas directamente
ip route 192.168.0.0 255.255.255.0 s0/1/1
ip route 192.168.1.0 255.255.255.0 s0/1/1
ip route 10.0.0.0 255.255.255.252 s0/1/1
ip route 10.2.0.0 255.255.255.252 s0/1/1
ip route 200.133.35.0 255.255.255.252 s0/1/1

! Router2: predeterminada hacia Router4
ip route 192.168.0.0 255.255.255.0 10.0.0.1
ip route 192.168.3.0 255.255.255.0 10.1.0.1
ip route 200.133.35.0 255.255.255.252 10.2.0.2
ip route 0.0.0.0 0.0.0.0 10.2.0.2

! Router4: predeterminada hacia Internet
ip route 0.0.0.0 0.0.0.0 g0/0/1
```

Archivo de la práctica: [predeterminadas.pkt](predeterminadas.pkt).

## Comprobación

| Prueba | Original | Con las correcciones |
|---|---|---|
| Entre las tres redes locales, 6 combinaciones | 6 de 6 | 6 de 6 |
| De cada red local a Router4, 10.2.0.2 | 0 de 3 | 3 de 3 |
| De cada red local a 200.133.35.1 | 0 de 3 | 3 de 3 |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las redes locales se comunican, pero ninguna puede salir a Internet.
**Comprobado con:** revisión de las rutas del archivo y cálculo del recorrido de ida y vuelta, antes y después de corregir.

### Lo que está bien

- Cada router aplica el tipo de ruta que se pidió.
- Se detectó y corrigió una dirección repetida entre Router2 y Router4.

### Errores y cómo corregirlos

> **Router4 no sabe cómo volver a las redes locales.** Solo tiene la ruta predeterminada hacia Internet.
> **Por qué está mal:** el paquete llega a Router4, pero la respuesta para `192.168.x.x` sale hacia Internet en lugar de regresar.
> **Cómo mejorarlo:** una sola ruta cubre las tres redes, porque de `192.168.0.0` a `192.168.3.255` es un bloque `/22`: `ip route 192.168.0.0 255.255.252.0 10.2.0.1`.

> **La ruta predeterminada de Router4 usa solo la interfaz.** `ip route 0.0.0.0 0.0.0.0 g0/0/1`.
> **Por qué está mal:** `g0/0/1` es Ethernet. Sin la dirección del siguiente equipo, el router pregunta por ARP cada destino de Internet. IOS lo advierte: «may impact performance».
> **Cómo mejorarlo:** indicar la dirección del proveedor, que en este `/30` es la otra disponible: `ip route 0.0.0.0 0.0.0.0 200.133.35.2`.

### Mejoras opcionales

- Router1 y Router3 tienen una sola salida. Una ruta predeterminada en cada uno reemplazaría sus cinco rutas.
- La ruta de Router2 hacia `200.133.35.0` sobra: la predeterminada ya usa el mismo camino.

## Conceptos para repasar

- [Ruta predeterminada](../../Guia%20de%20estudio%20-%20Teoria.md#6-ruta-predeterminada)
- [Camino de ida y de vuelta](../../Guia%20de%20estudio%20-%20Teoria.md#10-camino-de-ida-y-de-vuelta)

[Volver a los trabajos](../README.md)
