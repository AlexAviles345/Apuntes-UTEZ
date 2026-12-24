# Direccionamiento IPv6

Configurar direcciones IPv6 en un router, dos servidores y cuatro clientes, y comprobar que todos se comuniquen. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

| Requisito | Estado |
|---|---|
| Habilitar el enrutamiento IPv6 y configurar el router | Cumple |
| Configurar los servidores Contabilidad y CAD | Cumple |
| Configurar los clientes de ambas redes | Cumple |
| Abrir las páginas de los servidores y llegar al proveedor | Cumple |

## Topología y direcciones

```mermaid
flowchart LR
    A["Red 1<br/>Ventas, Facturación, Contabilidad"] --- R1["Router R1"]
    R1 --- B["Red 2<br/>Diseño, Ingeniería, CAD"]
    R1 --- I["Proveedor"]
```

| Dispositivo | Interfaz | Dirección | Puerta de enlace |
|---|---|---|---|
| R1 | G0/0 | 2001:db8:1:1::1/64 | |
| R1 | G0/1 | 2001:db8:1:2::1/64 | |
| R1 | S0/0/0 | 2001:db8:1:a001::2/64 | |
| Ventas | NIC | 2001:db8:1:1::2/64 | fe80::1 |
| Facturación | NIC | 2001:db8:1:1::3/64 | fe80::1 |
| Contabilidad | NIC | 2001:db8:1:1::4/64 | fe80::1 |
| Diseño | NIC | 2001:db8:1:2::2/64 | fe80::1 |
| Ingeniería | NIC | 2001:db8:1:2::3/64 | fe80::1 |
| CAD | NIC | 2001:db8:1:2::4/64 | fe80::1 |

El cuarto grupo distingue las redes: `1`, `2` y `a001`.

## Configuración del router

```text
R1(config)# ipv6 unicast-routing
R1(config)# interface g0/0
R1(config-if)# ipv6 address 2001:db8:1:1::1/64
R1(config-if)# ipv6 address fe80::1 link-local
R1(config-if)# no shutdown
```

Los mismos pasos se repiten en las otras interfaces con su dirección. Para revisar el resultado:

```text
R1# show ipv6 interface brief
```

- **`ipv6 unicast-routing`** permite que el router reenvíe paquetes IPv6. Sin este comando, cada red funciona por separado.
- **`fe80::1`** se repite en las dos redes sin conflicto, porque una dirección de enlace local solo vale dentro de su propio enlace.
- **Una dirección nueva no sustituye a la anterior.** Para corregir una hay que quitarla con `no ipv6 address`. De lo contrario, la interfaz conserva ambas.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión del formato y del prefijo de cada dirección. La simulación no se repitió.

### Lo que está bien

- Se probaron los cuatro clientes con el servidor CAD y con el proveedor.
- El último grupo sigue el mismo orden en ambas redes, lo que facilita reconocer cada equipo.

### Mejoras opcionales

- Con muchos equipos, SLAAC o DHCPv6 asignan las direcciones de forma automática.

## Conceptos para repasar

- [IPv6](../../Guia%20de%20estudio%20-%20Teoria.md#6-ipv6)

[Volver a los trabajos](../README.md)
