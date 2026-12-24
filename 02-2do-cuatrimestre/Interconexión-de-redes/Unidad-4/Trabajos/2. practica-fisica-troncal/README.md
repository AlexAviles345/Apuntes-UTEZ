# Práctica física de enlace troncal

Dos switches reales con cuatro VLAN, unidos por un enlace troncal. Práctica realizada en equipo en el laboratorio, con acceso por consola desde PuTTY.

## Objetivo

Repartir los puertos de dos switches entre varias VLAN y comprobar el enlace troncal y su VLAN nativa.

| Requisito | Estado |
|---|---|
| Crear y nombrar las VLAN | Cumple |
| Asignar grupos de puertos | Cumple |
| Activar el enlace troncal en Fa0/24 | Cumple |
| Usar la misma VLAN nativa en ambos extremos | Cumple |

## Diseño

| VLAN | Nombre | Puertos | Uso |
|---|---|---|---|
| 10 | Produccion | Fa0/1 a 5 | Computadoras |
| 20 | Bodega | Fa0/6 a 10 | Computadoras |
| 99 | Administracion_TI | Fa0/23 | Administración del switch |
| 1000 | Nativa | Fa0/11 a 22 | Puertos sin uso y VLAN nativa |
| — | — | Fa0/24 | Enlace troncal |

## Configuración

`interface range` configura varios puertos a la vez:

```text
vlan 10
 name Produccion
vlan 20
 name Bodega
vlan 99
 name Administracion_TI
vlan 1000
 name Nativa
!
interface range fa0/1 - 5
 switchport mode access
 switchport access vlan 10
interface range fa0/6 - 10
 switchport mode access
 switchport access vlan 20
interface range fa0/11 - 22
 switchport mode access
 switchport access vlan 1000
interface fa0/23
 switchport mode access
 switchport access vlan 99
!
interface fa0/24
 switchport mode trunk
 switchport trunk native vlan 1000
 switchport trunk allowed vlan 10,20,99,1000
```

## Comprobación

Los puertos quedaron en su VLAN. Fa0/24 no aparece en la lista porque es troncal:

![Salida de show vlan brief con las cuatro VLAN](imagenes/01-show-vlan-brief.webp)

El enlace troncal está activo, con VLAN nativa 1000 y las cuatro VLAN permitidas:

![Salida de show interfaces f0/24 switchport](imagenes/02-puerto-troncal.webp)

## Problemas que aparecieron

| Problema | Causa | Solución |
|---|---|---|
| Los switches ya tenían las VLAN 5 y 25 | Quedaron de una práctica anterior en `vlan.dat` | `delete flash:vlan.dat`, `erase startup-config` y `reload` antes de empezar |
| Aviso de VLAN nativa distinta y puerto bloqueado por STP | Un switch ya usaba la 1000 y el otro, la 1 | Configurar la misma en ambos extremos |
| `% Invalid input` con `interfaces range` | El comando es en singular | `interface range f0/6 - 10` |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación de las salidas de ambos switches con el diseño.

### Lo que está bien

- La VLAN nativa es exclusiva y no se usa para computadoras.
- Los puertos sin uso salieron de la VLAN 1.
- Se verificaron los dos extremos del enlace.

### Errores y cómo corregirlos

> **Falta probar la comunicación.** Solo se muestra la configuración.
> **Por qué está mal:** un enlace puede verse activo y aun así no transportar una VLAN.
> **Cómo mejorarlo:** hacer `ping` entre dos computadoras de la VLAN 10 en switches distintos, y entre VLAN 10 y 20 para confirmar que no se comunican.

### Mejoras opcionales

- Apagar los puertos sin uso con `shutdown`, además de moverlos de VLAN.
- Desactivar la negociación automática en el enlace con `switchport nonegotiate`.
- Los puertos Gi0/1 y Gi0/2 siguen en la VLAN 1.

## Conceptos para repasar

- [Crear y asignar VLAN](../../Guia%20de%20estudio%20-%20Teoria.md#3-crear-y-asignar-vlan)
- [VLAN nativa](../../Guia%20de%20estudio%20-%20Teoria.md#5-vlan-nativa)

[Volver a los trabajos](../README.md)
