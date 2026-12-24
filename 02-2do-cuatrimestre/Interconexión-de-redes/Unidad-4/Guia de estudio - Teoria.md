# Unidad 4 — VLAN y seguridad de la LAN

Un switch reenvía las difusiones a todos sus puertos. Las **VLAN** lo dividen en redes separadas sin comprar más equipos. Esta unidad explica cómo crearlas, comunicarlas y protegerlas.

## Tabla de Contenidos

1. [Para qué sirve una VLAN](#1-para-qué-sirve-una-vlan)
2. [Números y tipos de VLAN](#2-números-y-tipos-de-vlan)
3. [Crear y asignar VLAN](#3-crear-y-asignar-vlan)
4. [Enlace troncal y 802.1Q](#4-enlace-troncal-y-8021q)
5. [VLAN nativa](#5-vlan-nativa)
6. [Comunicar VLAN con un router](#6-comunicar-vlan-con-un-router)
7. [VLAN de voz](#7-vlan-de-voz)
8. [Ataques de capa 2](#8-ataques-de-capa-2)
9. [Seguridad de puertos](#9-seguridad-de-puertos)
10. [Otras defensas del switch](#10-otras-defensas-del-switch)
11. [AAA y 802.1X](#11-aaa-y-8021x)
12. [Comprobar y encontrar fallos](#12-comprobar-y-encontrar-fallos)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Tipo examen](#15-tipo-examen)
16. [Para profundizar](#16-para-profundizar)

## 1. Para qué sirve una VLAN

Una VLAN agrupa puertos como si fueran un switch aparte. Los equipos de una VLAN no ven las difusiones de otra ni pueden comunicarse con ella sin un router.

| Ventaja | Ejemplo |
|---|---|
| Seguridad | Los visitantes no llegan a los equipos de Finanzas |
| Menos difusión | Cada área recibe solo la suya |
| Flexibilidad | Un área puede ocupar varios pisos |
| Ahorro | Un switch atiende a varias áreas |

La regla general es **una VLAN, una red IP**.

## 2. Números y tipos de VLAN

| Rango | Uso |
|---|---|
| 1 | Predeterminada; no se puede borrar |
| 2 a 1001 | Rango normal |
| 1002 a 1005 | Reservadas para tecnologías antiguas |
| 1006 a 4094 | Rango extendido |

| Tipo | Función |
|---|---|
| De datos | Tráfico de las computadoras |
| De voz | Llamadas de teléfonos IP |
| De administración | Acceso remoto al switch |
| Nativa | Tramas sin etiqueta en un enlace troncal |

## 3. Crear y asignar VLAN

```text
vlan 10
 name Ventas
!
interface range fa0/1 - 5
 switchport mode access
 switchport access vlan 10
```

Son **dos comandos distintos**: `switchport mode access` fija el tipo de puerto y `switchport access vlan 10` elige la VLAN.

Las VLAN de rango normal se guardan en el archivo `vlan.dat`, aparte de la configuración. Para limpiar un switch usado hay que borrar ambos:

```text
delete flash:vlan.dat
erase startup-config
reload
```

## 4. Enlace troncal y 802.1Q

Un **enlace troncal** transporta varias VLAN por un solo cable. Para distinguirlas, **802.1Q** agrega a cada trama una etiqueta de 4 bytes con el número de VLAN.

```mermaid
flowchart LR
    A["PC Ventas<br/>VLAN 10"] -->|sin etiqueta| S1["Switch 1"]
    S1 ==>|"troncal: etiqueta 10"| S2["Switch 2"]
    S2 -->|sin etiqueta| B["PC Ventas<br/>VLAN 10"]
```

```text
interface g0/1
 switchport mode trunk
 switchport trunk native vlan 99
 switchport trunk allowed vlan 10,20,99
 switchport nonegotiate
```

| Puerto | VLAN que transporta | Se conecta a |
|---|---|---|
| De acceso | Una | Computadoras, impresoras |
| Troncal | Varias | Otro switch, router |

`allowed vlan` **reemplaza** la lista. Para agregar una sin perder las demás: `switchport trunk allowed vlan add 30`.

## 5. VLAN nativa

Las tramas de la VLAN nativa cruzan el enlace **sin etiqueta**. De fábrica es la 1.

- Debe ser la misma en ambos extremos. Si no, el tráfico puede cambiar de VLAN y el switch avisa con `Native VLAN mismatch`.
- Conviene usar una exclusiva, sin computadoras, para impedir el ataque de doble etiquetado.
- Hay que crearla con `vlan 99` antes de usarla.

## 6. Comunicar VLAN con un router

En **router-on-a-stick**, un router atiende varias VLAN por un solo cable. Cada VLAN tiene una subinterfaz que funciona como puerta de enlace.

```mermaid
flowchart LR
    A["VLAN 10<br/>192.168.10.0/24"] --- S["Switch"]
    B["VLAN 20<br/>192.168.20.0/24"] --- S
    S == "troncal 10,20" === R["Router<br/>g0/0/0.10: 192.168.10.1<br/>g0/0/0.20: 192.168.20.1"]
```

```text
interface g0/0/0
 no shutdown
interface g0/0/0.10
 encapsulation dot1Q 10
 ip address 192.168.10.1 255.255.255.0
interface g0/0/0.20
 encapsulation dot1Q 20
 ip address 192.168.20.1 255.255.255.0
```

| Lista de revisión | Dónde |
|---|---|
| El puerto hacia el router es troncal | Switch |
| Las VLAN están permitidas en ese enlace | Switch |
| `encapsulation` va antes de `ip address` | Router |
| La interfaz física está encendida | Router |
| Cada equipo usa la puerta de enlace de su VLAN | Computadoras |

El cable se comparte, así que puede saturarse. Un **switch de capa 3** resuelve lo mismo con interfaces `interface vlan 10` y mayor velocidad.

## 7. VLAN de voz

Un teléfono IP suele estar entre el switch y la computadora. El puerto lleva dos VLAN: la de datos sin etiqueta y la de voz con etiqueta.

```text
interface fa0/7
 switchport mode access
 switchport access vlan 40
 switchport voice vlan 45
 mls qos trust cos
```

Separarlas permite dar prioridad a las llamadas, que no toleran retrasos.

## 8. Ataques de capa 2

Si la capa 2 falla, las superiores también quedan expuestas.

| Ataque | Cómo funciona | Defensa |
|---|---|---|
| Saturación de tabla MAC | Miles de direcciones falsas llenan la tabla y el switch reenvía por todos los puertos | Seguridad de puertos |
| Salto de VLAN | El atacante negocia un enlace troncal | `switchport mode access` y `nonegotiate` |
| Doble etiquetado | Dos etiquetas; la primera se quita y la segunda lleva a otra VLAN | VLAN nativa sin uso |
| Agotamiento de DHCP | Se piden todas las direcciones | Seguridad de puertos, DHCP snooping |
| Servidor DHCP falso | Entrega una puerta de enlace del atacante | DHCP snooping |
| Suplantación ARP | Responde en nombre de la puerta de enlace | Inspección dinámica de ARP |
| Manipulación de STP | Se anuncia como puente raíz | BPDU Guard |
| Reconocimiento CDP | Escucha datos del equipo | `no cdp enable` hacia los usuarios |

## 9. Seguridad de puertos

Limita cuántas y cuáles direcciones MAC puede usar un puerto. Solo funciona en puertos con modo fijo, no en los que negocian.

```text
interface fa0/8
 switchport mode access
 switchport port-security
 switchport port-security maximum 1
 switchport port-security mac-address sticky
 switchport port-security violation restrict
```

| Forma de registrar la MAC | Se conserva al reiniciar |
|---|---|
| Dinámica | No |
| Escrita a mano | Sí, si se guarda la configuración |
| `sticky` | Sí, si se guarda la configuración |

| Modo de violación | Descarta | Registra y cuenta | Apaga el puerto |
|---|---|---|---|
| `protect` | Sí | No | No |
| `restrict` | Sí | Sí | No |
| `shutdown`, inicial | Sí | Sí | Sí |

Un puerto apagado por violación queda en `err-disabled`. Se recupera quitando el equipo ajeno y ejecutando `shutdown` y `no shutdown`.

## 10. Otras defensas del switch

```text
ip dhcp snooping
ip dhcp snooping vlan 10,20
interface g0/1
 ip dhcp snooping trust
!
ip arp inspection vlan 10,20
!
interface range fa0/1 - 20
 spanning-tree portfast
 spanning-tree bpduguard enable
```

- **DHCP snooping** solo acepta ofertas de DHCP por los puertos de confianza.
- **Inspección dinámica de ARP** compara cada respuesta con la tabla que creó DHCP snooping. En el enlace entre switches también se marca la confianza, con `ip arp inspection trust`.
- **PortFast** activa el puerto de inmediato y **BPDU Guard** lo apaga si alguien conecta un switch.

**Puertos sin uso:** apagarlos y moverlos a una VLAN sin salida.

## 11. AAA y 802.1X

| Letra | Significado | Pregunta |
|---|---|---|
| A | Autenticación | ¿Quién eres? |
| A | Autorización | ¿Qué puedes hacer? |
| A | Registro (*accounting*) | ¿Qué hiciste? |

| Protocolo | Transporte | Cifra |
|---|---|---|
| RADIUS | UDP | Solo la contraseña |
| TACACS+ | TCP | Todo el contenido |

**802.1X** aplica AAA a cada puerto: hasta que el equipo se autentica, el switch solo acepta tráfico de autenticación.

| Papel | Quién lo cumple |
|---|---|
| Suplicante | La computadora |
| Autenticador | El switch |
| Servidor de autenticación | RADIUS |

## 12. Comprobar y encontrar fallos

| Comando | Responde a la pregunta |
|---|---|
| `show vlan brief` | ¿Existe la VLAN y qué puertos tiene? |
| `show interfaces trunk` | ¿Qué enlaces son troncales y qué VLAN permiten? |
| `show interfaces fa0/1 switchport` | ¿En qué modo trabaja un puerto? |
| `show port-security interface fa0/1` | ¿Hubo violaciones? |
| `show interfaces status err-disabled` | ¿Hay puertos apagados por seguridad? |

Si dos equipos de la misma VLAN no se comunican, revisar en este orden: red IP, puerto de acceso, existencia de la VLAN en **ambos** switches y lista de VLAN permitidas.

## 13. Preguntas de repaso

**¿Por qué un puerto troncal no aparece en `show vlan brief`?**
Porque no pertenece a una sola VLAN. Se consulta con `show interfaces trunk`.

**¿Dos equipos de VLAN distintas pueden comunicarse si están en el mismo switch?**
No, salvo que un router o un switch de capa 3 las comunique.

**¿Qué diferencia hay entre `protect` y `restrict`?**
Ambos descartan, pero `restrict` deja registro y aumenta el contador.

**¿Se debe usar la VLAN 1 para las computadoras?**
No conviene. Es la predeterminada de todos los puertos y la usan protocolos de control.

## 14. Ejercicios resueltos

**1. Configura Fa0/1 a Fa0/10 en la VLAN 30, llamada Ventas.**

```text
vlan 30
 name Ventas
interface range fa0/1 - 10
 switchport mode access
 switchport access vlan 30
```

**2. Agrega la VLAN 30 a un enlace troncal que ya permite 10 y 20.**
`switchport trunk allowed vlan add 30`.

**3. Escribe la puerta de enlace de la VLAN 30 en un router, con la red `192.168.30.0/24`.**

```text
interface g0/0/0.30
 encapsulation dot1Q 30
 ip address 192.168.30.1 255.255.255.0
```

**4. Un puerto muestra `Secure-shutdown`. ¿Qué pasó?**
Se conectó un equipo no autorizado en un puerto con modo `shutdown`.

## 15. Tipo examen

Dos switches tienen la VLAN 10. Las computadoras de cada switch se comunican entre sí, pero no con las del otro.

1. ¿Qué dos comandos ayudan a encontrar la causa?
2. Menciona tres causas posibles.
3. Aparece el aviso `Native VLAN mismatch`. ¿Es la causa?

<details>
<summary>Respuesta</summary>

1. `show interfaces trunk` y `show vlan brief`, en ambos switches.
2. El enlace no es troncal, la VLAN 10 no está permitida o no existe en uno de los switches.
3. No necesariamente. Afecta al tráfico sin etiqueta y la VLAN 10 viaja etiquetada. Aun así debe corregirse, porque el switch puede bloquear el puerto.

</details>

## 16. Para profundizar

- [Configurar VLAN en Catalyst 2960, Cisco](https://www.cisco.com/c/en/us/td/docs/switches/lan/catalyst2960/software/release/15-0_2_se/configuration/guide/scg2960/swvlan.html)
- [Comunicar VLAN con un router externo, Cisco](https://www.cisco.com/c/en/us/support/docs/lan-switching/inter-vlan-routing/14976-50.html)
- [Seguridad de puertos en Catalyst 2960, Cisco](https://www.cisco.com/c/en/us/td/docs/switches/lan/catalyst2960/software/release/15-0_2_ez/configuration/guide/scg_2960/swtrafc.html)

[Volver a la materia](../README.md)
