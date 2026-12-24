# Seguridad de puertos

Tres áreas comunicadas con InterVLAN. Además, los puertos de Ventas y Almacén solo aceptan los equipos autorizados. Práctica individual en Cisco Packet Tracer.

## Objetivo

Limitar qué equipo puede usar cada puerto y qué hace el switch cuando se conecta otro.

| Requisito | Estado |
|---|---|
| Crear VLAN 5, 20 y 25, y comunicarlas | Cumple |
| Apagar los puertos sin uso | Cumple solo en Switch0 |
| Almacén: apagar el puerto ante una violación y guardar la MAC | Cumple solo en Switch0 |
| Ventas: modo `protect` y aprendizaje `sticky` | Cumple |

## Topología

![Router, dos switches y seis equipos de tres áreas](imagenes/01-topologia.webp)

| VLAN | Área | Puerto | Red | Puerta de enlace |
|---|---|---|---|---|
| 5 | Ventas | Fa0/8 | 10.1.1.0/24 | 10.1.1.1 |
| 20 | Almacen | Fa0/3 | 192.168.3.0/24 | 192.168.3.1 |
| 25 | RH | Fa0/14 | 192.168.2.0/24 | 192.168.2.1 |

## Configuración

```text
! Almacén: una dirección fija; el puerto se apaga si llega otra
interface fa0/3
 switchport mode access
 switchport access vlan 20
 switchport port-security
 switchport port-security violation shutdown
 switchport port-security mac-address <MAC del equipo>

! Ventas: aprende la dirección y descarta las demás
interface fa0/8
 switchport mode access
 switchport access vlan 5
 switchport port-security
 switchport port-security violation protect
 switchport port-security mac-address sticky

! Puertos sin uso
interface range fa0/2, fa0/4 - 7, fa0/9 - 13, fa0/15 - 24
 shutdown
```

`port-security` a secas activa la protección con los valores iniciales: una sola dirección y modo `shutdown`.

Archivo de la práctica: [seguridad-de-puertos.pkt](seguridad-de-puertos.pkt).

## Comprobación

Almacén, con una dirección configurada a mano y modo `Shutdown`:

![Estado de seguridad del puerto Fa0/3](imagenes/02-puerto-almacen.webp)

Ventas, con una dirección aprendida (`Sticky MAC Addresses: 1`) y modo `Protect`:

![Estado de seguridad del puerto Fa0/8](imagenes/03-puerto-ventas.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Switch0 está protegido, pero a Switch1 le faltan dos medidas.
**Comprobado con:** revisión de la configuración del archivo y cálculo del recorrido entre los seis equipos. Las 30 combinaciones se comunican.

### Lo que está bien

- Las tres VLAN se comunican por el router.
- Switch0 cumple todo lo pedido, incluidos los 20 puertos FastEthernet sin uso apagados.
- Se practicaron las dos formas de registrar una dirección: fija y aprendida.

### Errores y cómo corregirlos

> **Switch1 no guarda la dirección del equipo de Almacén.** En Fa0/3 solo está `switchport port-security`.
> **Por qué está mal:** el switch aprende la primera MAC que aparece y la olvida al reiniciarse. Después aceptaría cualquier otro equipo.
> **Cómo mejorarlo:** agregar `switchport port-security mac-address sticky` o la dirección del equipo.

> **Los puertos sin uso de Switch1 siguen encendidos.** Ninguno tiene `shutdown`.
> **Por qué está mal:** cualquiera puede conectar un equipo en ellos y entrar a la red.
> **Cómo mejorarlo:** repetir en Switch1 el bloque `interface range` de la configuración anterior. En ambos switches falta también el puerto Gigabit libre.

> **No se probó una violación.** El contador siempre está en 0.
> **Por qué está mal:** no se demuestra qué ocurre al conectar un equipo ajeno.
> **Cómo mejorarlo:** conectar otra computadora en Fa0/3, enviar un `ping` y revisar `show port-security interface fa0/3`. El estado debe ser `Secure-shutdown`.

### Mejoras opcionales

> **El modo `protect` no avisa.** Puerto de Ventas; era el modo pedido.
> **Por qué conviene cambiarlo:** descarta las tramas sin registrar nada ni aumentar el contador, así que nadie se entera.
> **Cómo mejorarlo:** `switchport port-security violation restrict`, que también descarta, pero deja registro.

- Guardar con `copy running-config startup-config`. Las direcciones `sticky` están en la configuración activa y se pierden si no se guardan.

## Conceptos para repasar

- [Seguridad de puertos](../../Guia%20de%20estudio%20-%20Teoria.md#9-seguridad-de-puertos)

[Volver a los trabajos](../README.md)
