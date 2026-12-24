# Rutas de siguiente salto

Tres routers en línea que comunican tres redes locales mediante rutas estáticas. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Agregar a cada router las redes que no conoce, indicando la dirección del router vecino.

| Requisito | Estado |
|---|---|
| Asignar direcciones a routers y computadoras | Cumple |
| Crear las rutas de siguiente salto | Cumple |
| Comunicar las tres redes locales | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC1<br/>172.16.3.10"] --- R0["Router0"]
    R0 -- "172.16.2.0/24" --- R2["Router2"]
    R2 -- "192.168.1.0/24" --- R1["Router1"]
    PC2["PC2<br/>172.16.1.10"] --- R2
    R1 --- PC3["PC3<br/>192.168.2.10"]
```

| Router | Red local | Enlaces seriales |
|---|---|---|
| Router0 | 172.16.3.1/24 | 172.16.2.1 |
| Router2 | 172.16.1.1/24 | 172.16.2.2 y 192.168.1.2 |
| Router1 | 192.168.2.1/24 | 192.168.1.1 |

## Configuración

Cada router necesita una ruta por cada red que no tiene conectada:

```text
! Router0
ip route 172.16.1.0 255.255.255.0 172.16.2.2
ip route 192.168.1.0 255.255.255.0 172.16.2.2
ip route 192.168.2.0 255.255.255.0 172.16.2.2

! Router2
ip route 172.16.3.0 255.255.255.0 172.16.2.1
ip route 192.168.2.0 255.255.255.0 192.168.1.1

! Router1
ip route 172.16.1.0 255.255.255.0 192.168.1.2
ip route 172.16.2.0 255.255.255.0 192.168.1.2
ip route 172.16.3.0 255.255.255.0 192.168.1.2
```

Router2 está en medio y ya conoce ambos enlaces, por eso solo necesita dos rutas.

Archivo de la práctica: [siguiente-salto.pkt](siguiente-salto.pkt).

## Comprobación

PC3 se comunica con las otras dos redes:

![Ping desde 192.168.2.10 hacia 172.16.3.10 y 172.16.1.10](imagenes/01-ping-entre-redes.webp)

El TTL confirma el recorrido. Hacia `172.16.3.10` llega con 125 porque cruza tres routers; hacia `172.16.1.10`, con 126, porque cruza dos.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las rutas del archivo y cálculo del recorrido de ida y vuelta. Las seis combinaciones entre computadoras se comunican.

### Lo que está bien

- Todos los routers conocen todas las redes, así que las respuestas también encuentran el camino.
- Cada ruta apunta a la dirección correcta del vecino.

### Mejoras opcionales

> **Los enlaces seriales usan `/24`.** `172.16.2.0` y `192.168.1.0`.
> **Por qué conviene cambiarlo:** un enlace entre dos routers necesita dos direcciones, y cada `/24` reserva 254.
> **Cómo mejorarlo:** usar `/30`, con máscara `255.255.255.252`.

- `ip default-gateway` en los switches solo sirve para administrarlos a distancia. Como no tienen dirección IP propia, aquí no tiene efecto.
- Router0 y Router1 tienen una sola salida. Una [ruta predeterminada](../../Guia%20de%20estudio%20-%20Teoria.md#6-ruta-predeterminada) reemplazaría sus tres rutas.

## Conceptos para repasar

- [Ruta de siguiente salto](../../Guia%20de%20estudio%20-%20Teoria.md#3-ruta-de-siguiente-salto)

[Volver a los trabajos](../README.md)
