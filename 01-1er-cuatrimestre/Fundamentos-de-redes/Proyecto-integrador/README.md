# Red para un restaurante

Diseño y configuración de una red con cuatro áreas, dos routers y direcciones calculadas con VLSM. Proyecto realizado en equipo en Cisco Packet Tracer.

## Objetivo

| Requisito | Cómo se resuelve | Estado |
|---|---|---|
| Separar las áreas del restaurante | Una subred para cada una | Cumple |
| Calcular las subredes con VLSM | Dos redes `/24` divididas | Cumple |
| Proteger los switches | Contraseñas, cifrado y aviso | Cumple parcialmente |
| Comunicar las dos redes | Rutas estáticas | Cumple |
| Agregar direcciones IPv6 | Direcciones en las computadoras | Cumple parcialmente |

## Áreas

| Área | Para qué usa la red | Hosts |
|---|---|---|
| Operación | Cocina, pedidos y terminales de servicio | 50 |
| Administración | Inventario, personal y contabilidad | 20 |
| Clientes | Wi-Fi y menú digital | 100 |
| Estacionamiento | Cámaras y pagos | 10 |

## Topología

![Red del restaurante en Packet Tracer, con sus cuatro áreas y dos routers](imagenes/01-topologia.webp)

El diagrama resume las direcciones de cada área:

```mermaid
flowchart LR
    ADM["Administración<br/>192.168.12.64/27"] --- R1["Router 1"]
    OPE["Operación<br/>192.168.12.0/26"] --- R1
    R1 -- "192.168.14.0" --- R2["Router 2"]
    R2 --- CLI["Clientes<br/>192.168.13.0/25"]
    R2 --- EST["Estacionamiento<br/>192.168.13.128/28"]
```

## Archivo de Packet Tracer

[red-para-un-restaurante.pkt](red-para-un-restaurante.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real. En el archivo, los cuatro switches comparten las mismas.

En Packet Tracer, Router 1 aparece como `Router2` y Router 2 como `Router3`.

## Cálculo con VLSM

| Área | Hosts | Cálculo | Red | Utilizables | Difusión | Máscara |
|---|---|---|---|---|---|---|
| Operación | 50 | 2⁶ − 2 = 62 | 192.168.12.0/26 | .1 a .62 | .63 | 255.255.255.192 |
| Administración | 20 | 2⁵ − 2 = 30 | 192.168.12.64/27 | .65 a .94 | .95 | 255.255.255.224 |
| Clientes | 100 | 2⁷ − 2 = 126 | 192.168.13.0/25 | .1 a .126 | .127 | 255.255.255.128 |
| Estacionamiento | 10 | 2⁴ − 2 = 14 | 192.168.13.128/28 | .129 a .142 | .143 | 255.255.255.240 |

La primera dirección utilizable de cada subred es la puerta de enlace.

## Configuración

### Routers

```text
Router1(config)# interface g0/0/0
Router1(config-if)# ip address 192.168.12.65 255.255.255.224
Router1(config-if)# no shutdown
Router1(config-if)# interface g0/0/1
Router1(config-if)# ip address 192.168.12.1 255.255.255.192
Router1(config-if)# no shutdown
Router1(config-if)# interface s0/2/0
Router1(config-if)# ip address 192.168.14.1 255.255.255.0
Router1(config-if)# no shutdown
Router1(config-if)# exit
Router1(config)# ip route 192.168.13.0 255.255.255.0 192.168.14.2
```

```text
Router2(config)# interface g0/0/0
Router2(config-if)# ip address 192.168.13.1 255.255.255.128
Router2(config-if)# no shutdown
Router2(config-if)# interface g0/0/1
Router2(config-if)# ip address 192.168.13.129 255.255.255.240
Router2(config-if)# no shutdown
Router2(config-if)# interface s0/2/0
Router2(config-if)# ip address 192.168.14.2 255.255.255.0
Router2(config-if)# no shutdown
Router2(config-if)# exit
Router2(config)# ip route 192.168.12.0 255.255.255.0 192.168.14.1
```

Cada ruta apunta a la red `/24` completa del otro router. Así una sola línea cubre sus dos subredes.

> Si aparece `Bad mask /27 for address 192.168.12.64`, se está intentando asignar la dirección de red. La primera utilizable es la `.65`.

### Switches

Cada uno lleva nombre, contraseñas, cifrado, aviso y puerta de enlace, como en [Configuración básica de un switch](../Unidad-1-y-2/Trabajos/1.%20configuracion-basica-de-switch/README.md).

## Comprobación

| Prueba | Qué demuestra |
|---|---|
| Administración a Estacionamiento | Funciona la ruta entre ambos routers |
| Operación a Clientes | Funciona entre las otras dos áreas |

Desde PC4, en Administración, hacia PC3, en Estacionamiento:

```text
C:\> ping 192.168.13.142
Reply from 192.168.13.142: bytes=32 time=1ms TTL=126

Packets: Sent = 4, Received = 4, Lost = 0 (0% loss)
```

El TTL confirma el recorrido. Sale con 128 y llega con 126, porque cada uno de los dos routers resta 1.

Para que un ping entre áreas responda deben existir las dos rutas, la de ida y la de regreso.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** cálculo de cada subred y comparación con la configuración que contiene el archivo. La simulación no se repitió.

### Lo que está bien

- Las subredes no se enciman y tienen espacio para crecer.
- Cada router tiene una ruta resumida que cubre las dos subredes del otro.
- La configuración de los switches se guardó en la memoria no volátil.

### Errores y cómo corregirlos

> **Los switches no se pueden administrar a distancia.** Interfaz `VLAN 1`.
> **Por qué está mal:** las líneas `vty` tienen contraseña y hay una puerta de enlace, pero la VLAN 1 no tiene dirección IP y está apagada. Sin dirección, nadie puede conectarse.
> **Cómo mejorarlo:** asignar una dirección de cada subred, por ejemplo en Clientes:
>
> ```text
> Clientes(config)# interface vlan 1
> Clientes(config-if)# ip address 192.168.13.2 255.255.255.128
> Clientes(config-if)# no shutdown
> ```

> **Router 1 tiene dos rutas de más.** Rutas hacia `192.168.13.0` con máscaras `/25` y `/28`.
> **Por qué está mal:** la ruta `/24` ya cubre ambas subredes. Además, la de `/28` apunta a `192.168.13.0`, cuando Estacionamiento empieza en `192.168.13.128`. La red funciona porque las tres llevan al mismo router.
> **Cómo mejorarlo:** dejar solo la ruta `/24`.
>
> ```text
> Router1(config)# no ip route 192.168.13.0 255.255.255.128 192.168.14.2
> Router1(config)# no ip route 192.168.13.0 255.255.255.240 192.168.14.2
> ```

> **La configuración de los routers no está guardada.** Ambos routers.
> **Por qué está mal:** si se reinician, pierden sus direcciones y rutas, y las áreas dejan de comunicarse.
> **Cómo mejorarlo:** ejecutar `copy running-config startup-config` en cada uno, como se hizo en los switches.

> **IPv6 solo funciona dentro de cada área.** Computadoras de las cuatro áreas.
> **Por qué está mal:** comparten el prefijo `/64`, aunque están en redes separadas por routers. Tampoco tienen puerta de enlace IPv6. Cada computadora cree que las de otras áreas están en su propia red y nunca las encuentra.
> **Cómo mejorarlo:** usar un `/64` distinto por área, habilitar `ipv6 unicast-routing` y agregar rutas IPv6.
>
> | Área | Prefijo sugerido |
> |---|---|
> | Operación | 2001:db8:12:1::/64 |
> | Administración | 2001:db8:12:2::/64 |
> | Clientes | 2001:db8:13:1::/64 |
> | Estacionamiento | 2001:db8:13:2::/64 |

> **El prefijo IPv6 no es el de documentación.** `2001:db:0:1111::/64`.
> **Por qué está mal:** falta un 8. El rango reservado para ejemplos es `2001:db8::/32`. Además, una computadora usó la dirección con el identificador en ceros, que está reservada para los routers de la subred.
> **Cómo mejorarlo:** usar `2001:db8:` y empezar los equipos en `::2`.

### Mejoras opcionales

> **La red de clientes puede llegar a Administración.** Sin restricciones entre áreas.
> **Por qué conviene cambiarlo:** cualquier visitante conectado al Wi-Fi podría intentar abrir los sistemas de inventario o contabilidad.
> **Cómo mejorarlo:** crear listas de control de acceso, o ACL, que solo permitan el tráfico necesario.

- El enlace entre routers usa un `/24` para dos direcciones. Un `/30` es suficiente.
- Las contraseñas no deben formarse con el nombre del área, porque conocer una permite deducir las demás.
- SSH debe sustituir a Telnet para la administración remota.
- Con una sola conexión entre routers, una falla separa las dos mitades del restaurante.

## Conceptos para repasar

- [VLSM](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#3-vlsm)
- [Enrutamiento estático](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#5-enrutamiento-estático)
- [IPv6](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-ipv6)

[Volver a la materia](../README.md)
