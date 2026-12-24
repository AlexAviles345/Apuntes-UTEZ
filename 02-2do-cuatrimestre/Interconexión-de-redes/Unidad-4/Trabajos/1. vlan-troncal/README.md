# VLAN y enlace troncal

Un hospital con dos edificios y tres áreas. Cada área se comunica con su par del otro edificio, pero no con las demás. Práctica individual en Cisco Packet Tracer.

## Objetivo

Crear tres VLAN en dos switches y llevarlas por un solo cable entre edificios.

| Requisito | Estado |
|---|---|
| Crear y nombrar las VLAN | Cumple |
| Asignar los puertos de acceso | Cumple |
| Configurar el enlace troncal con VLAN nativa 99 | Cumple |
| Comunicar cada área entre edificios | Cumple |

## Topología

![Dos switches unidos por Fa0/1, cada uno con tres computadoras](imagenes/01-topologia.webp)

| VLAN | Nombre | Puerto en ambos switches | Red |
|---|---|---|---|
| 10 | Medicos | Fa0/8 | 10.1.1.0/24 |
| 20 | Enfermeria | Fa0/2 | 172.10.0.0/24 |
| 30 | RH | Fa0/14 | 192.168.1.0/24 |
| 99 | Nativa | Fa0/1, troncal | — |

## Configuración

La misma en Edificio1 y Edificio2:

```text
vlan 10
 name Medicos
vlan 20
 name Enfermeria
vlan 30
 name RH
!
interface fa0/8
 switchport mode access
 switchport access vlan 10
interface fa0/2
 switchport mode access
 switchport access vlan 20
interface fa0/14
 switchport mode access
 switchport access vlan 30
!
interface fa0/1
 switchport mode trunk
 switchport trunk native vlan 99
 switchport trunk allowed vlan 10,20,30,99
```

Archivo de la práctica: [vlan-troncal.pkt](vlan-troncal.pkt).

## Comprobación

![Pruebas entre computadoras de la misma área con estado Successful](imagenes/02-pruebas.webp)

Mientras solo un switch tenía la VLAN nativa 99, apareció este aviso. Desapareció al configurar el otro:

![Aviso Native VLAN mismatch en la consola del switch](imagenes/03-vlan-nativa-distinta.webp)

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de la configuración y la base de VLAN del archivo, y cálculo del recorrido entre las seis computadoras. Las tres parejas de la misma área se comunican y las demás quedan aisladas.

### Lo que está bien

- El enlace troncal permite solo las VLAN necesarias.
- La VLAN nativa coincide en ambos extremos y no es la 1.

### Errores y cómo corregirlos

> **La VLAN 99 no existe.** Se usa como nativa, pero no está en la base de ninguno de los dos switches.
> **Por qué está mal:** el switch acepta el número, pero no puede transportar tráfico de una VLAN que no se ha creado.
> **Cómo mejorarlo:** agregar en ambos `vlan 99` y `name Nativa`.

### Mejoras opcionales

> **`172.10.0.0` no es una red privada.** VLAN 20.
> **Por qué conviene cambiarlo:** el rango privado que empieza en 172 va de `172.16.0.0` a `172.31.255.255`.
> **Cómo mejorarlo:** usar `172.16.0.0/24`.

- Apagar los puertos sin uso y sacarlos de la VLAN 1.
- Para que un área consulte servicios de otra hace falta un router, como en [InterVLAN](../3.%20intervlan/README.md).

## Conceptos para repasar

- [Enlace troncal](../../Guia%20de%20estudio%20-%20Teoria.md#4-enlace-troncal-y-8021q)
- [VLAN nativa](../../Guia%20de%20estudio%20-%20Teoria.md#5-vlan-nativa)

[Volver a los trabajos](../README.md)
