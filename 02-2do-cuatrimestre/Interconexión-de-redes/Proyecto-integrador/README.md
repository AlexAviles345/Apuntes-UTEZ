# Red para un supermercado

Red de nueve departamentos repartidos en cinco routers. Reúne los temas de la materia: configuración básica, VLSM, VLAN, RIPv2, rutas estáticas y ACL. Proyecto realizado en equipo en Cisco Packet Tracer.

## Objetivo

Comunicar los departamentos del supermercado, separar las cajas de la telefonía y restringir el acceso a las áreas sensibles.

| Requisito | Estado |
|---|---|
| Proteger switches y routers con contraseñas y avisos | Cumple |
| Calcular con VLSM las redes de Gerencia y Recursos Humanos | Cumple |
| Separar Cajas y Telefonía con VLAN, y comunicarlas con el router | Cumple |
| Comunicar los departamentos con RIPv2 y rutas estáticas | Cumple |
| Impedir el acceso de Ventas a Seguridad | Cumple |
| Impedir el acceso de Mantenimiento a Finanzas | Cumple |
| Seguir funcionando si falla un enlace del anillo | No cumple |

El último punto no se pedía de forma expresa, pero es la razón de unir los routers en anillo.

## Topología

![Cinco routers en anillo, cada uno con uno o dos departamentos](imagenes/01-topologia.webp)

```mermaid
flowchart LR
    D9["Depto-9"] -- "10.3.1.0/30" --- D12["Depto1-2"]
    D12 -- "10.2.1.0/30" --- D34["Depto3-4"]
    D34 -- "10.1.1.0/30" --- D56["Depto5-6"]
    D56 -- "10.5.1.0/30" --- D78["Depto7-8"]
    D78 -- "10.4.1.0/30" --- D9
```

| Router | Departamento | Red | Puerta de enlace |
|---|---|---|---|
| Depto1-2 | Recursos Humanos | 192.168.10.0/26 | 192.168.10.1 |
| Depto1-2 | Gerencia | 192.168.10.64/27 | 192.168.10.65 |
| Depto3-4 | Ventas y Marketing | 192.168.20.0/24 | 192.168.20.1 |
| Depto3-4 | Finanzas y Contabilidad | 192.168.30.0/24 | 192.168.30.1 |
| Depto5-6 | Seguridad | 192.168.25.0/24 | 192.168.25.1 |
| Depto5-6 | Mantenimiento | 192.168.35.0/24 | 192.168.35.1 |
| Depto7-8 | Cajas, VLAN 100 | 192.168.45.0/24 | 192.168.45.254 |
| Depto7-8 | Telefonía, VLAN 200 | 192.168.50.0/24 | 192.168.50.254 |
| Depto7-8 | Servicio al cliente | 192.168.40.0/24 | 192.168.40.1 |
| Depto-9 | Tecnología de la Información | 192.168.60.0/24 | 192.168.60.1 |

El servidor es `192.168.60.254`.

## Cómo funciona

### VLSM

| Departamento | Hosts | Red | Utilizables | Difusión | Máscara |
|---|---|---|---|---|---|
| Recursos Humanos | 40 | 192.168.10.0/26 | .1 a .62 | .63 | 255.255.255.192 |
| Gerencia | 20 | 192.168.10.64/27 | .65 a .94 | .95 | 255.255.255.224 |

### VLAN de Operaciones

```text
! Switches de Operaciones
vlan 100
 name Cajas
vlan 200
 name Telefonia
interface fa0/1
 switchport mode access
 switchport access vlan 100
interface fa0/2
 switchport mode access
 switchport access vlan 200
interface g0/1
 switchport mode trunk
 switchport trunk allowed vlan 100,200

! Router Depto7-8
interface g0/0/0.100
 encapsulation dot1Q 100
 ip address 192.168.45.254 255.255.255.0
interface g0/0/0.200
 encapsulation dot1Q 200
 ip address 192.168.50.254 255.255.255.0
interface g0/0/0
 no shutdown
```

### Listas de control de acceso

```text
! Depto5-6: Ventas no llega a Seguridad
access-list 10 deny host 192.168.20.2
access-list 10 deny host 192.168.20.3
access-list 10 permit any
interface g0/0/0
 ip access-group 10 out

! Depto3-4: Mantenimiento no llega a Finanzas
access-list 20 deny host 192.168.35.2
access-list 20 deny host 192.168.35.3
access-list 20 permit any
interface g0/0/1
 ip access-group 20 out
```

### Rutas

Los cinco routers usan RIPv2 con `no auto-summary`. Además, Depto1-2 y Depto3-4 tienen rutas estáticas hacia casi todas las redes, y los otros tres, hacia las dos redes de Depto1-2.

## Archivo de Packet Tracer

[red-para-supermercado.pkt](red-para-supermercado.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real.

## Comprobación

Comunicación entre Cajas y Telefonía, y entre departamentos con RIPv2, antes de aplicar las ACL:

![Seis pruebas con estado Successful](imagenes/02-pruebas-de-comunicacion.webp)

Bloqueo de Ventas hacia Seguridad y de Mantenimiento hacia Finanzas:

![Cuatro pruebas con estado Failed](imagenes/03-bloqueos-de-las-acl.webp)

La red tiene 20 equipos, es decir, 380 combinaciones de origen y destino. Las ACL bloquean 16, así que deben comunicarse 364:

| Situación | Original | Con la corrección |
|---|---|---|
| Todos los enlaces activos | 364 | 364 |
| Sin Depto1-2 – Depto3-4 | 300 | 364 |
| Sin Depto1-2 – Depto-9 | 300 | 364 |
| Sin Depto3-4 – Depto5-6 | 332 | 364 |
| Sin Depto5-6 – Depto7-8 | 204 | 364 |
| Sin Depto7-8 – Depto-9 | 228 | 364 |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Con todos los enlaces activos funciona lo pedido, pero la red no se recupera si cae uno.
**Comprobado con:** revisión de la configuración del archivo y cálculo del recorrido entre los 20 equipos, con todos los enlaces y sin cada uno de ellos, antes y después de corregir.

### Lo que está bien

- Cada departamento tiene su propia red y los enlaces usan `/30`.
- Las ACL están en el router cercano al destino, como corresponde a las estándar.
- El anillo ofrece dos caminos entre cualquier par de routers.
- Todos los equipos de red tienen nombre, contraseñas y aviso de acceso.

### Errores y cómo corregirlos

> **Las rutas estáticas anulan a RIP.** Routers Depto1-2 y Depto3-4, y las rutas hacia `192.168.10.0` en los otros tres.
> **Por qué está mal:** una ruta estática tiene prioridad sobre RIP. Cuando cae un enlace, siguen apuntando al camino roto y aparecen bucles o destinos sin ruta, aunque el anillo tenga otro camino.
> **Cómo mejorarlo:** borrar las rutas estáticas y dejar que RIP elija el camino.

> **Depto1-2 no anuncia sus redes.** En su RIP solo está `network 10.0.0.0`.
> **Por qué está mal:** los demás no aprenden las redes de Gerencia y Recursos Humanos. Por eso se necesitaron rutas estáticas en toda la red.
> **Cómo mejorarlo:** agregar `network 192.168.10.0`.

Con esos dos cambios, las 364 combinaciones funcionan con cualquier enlace caído:

```text
! Depto1-2
router rip
 version 2
 network 10.0.0.0
 network 192.168.10.0
 no auto-summary

! En los cinco routers, por cada ruta estática existente
no ip route <red> <máscara> <salida>
```

> **Las ACL bloquean solo dos equipos.** `192.168.20.2` y `.3`, y `192.168.35.2` y `.3`.
> **Por qué está mal:** una tercera computadora en Ventas, o cambiar la dirección de una existente, evita la restricción.
> **Cómo mejorarlo:** bloquear la red completa: `access-list 10 deny 192.168.20.0 0.0.0.255` y `access-list 20 deny 192.168.35.0 0.0.0.255`.

> **Depto1-2 muestra sus contraseñas en texto plano.** Falta `service password-encryption`; los demás equipos sí lo tienen.
> **Por qué está mal:** se leen a simple vista en `show running-config`.
> **Cómo mejorarlo:** agregar el comando y, mejor aún, usar usuarios con `secret`.

### Mejoras opcionales

- Usar SSH en lugar de Telnet y contraseñas que no sigan un patrón por departamento.
- Agregar `passive-interface` en las interfaces que llevan a computadoras.
- Entregar las direcciones con DHCP, tema de la [Unidad 6](../Unidad-6/Guia%20de%20estudio%20-%20Teoria.md).
- Cambiar la VLAN nativa de los enlaces troncales y apagar los puertos sin uso.
- Unificar los nombres de las VLAN: en un switch son `Cajas` y `Telefonia`, y en el otro, `Cajas-1` y `Telefonia-2`.

## Conceptos para repasar

- [Combinar RIP con rutas estáticas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#9-combinar-rip-con-rutas-estáticas)
- [Comunicar VLAN con un router](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-comunicar-vlan-con-un-router)
- [Dónde colocar una ACL](../Unidad-5/Guia%20de%20estudio%20-%20Teoria.md#7-dónde-colocar-una-acl)

[Volver a la materia](../README.md)
