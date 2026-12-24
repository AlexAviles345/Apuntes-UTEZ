# Unidad 6 — DHCPv4

**DHCP** entrega de forma automática la dirección IP, la máscara, la puerta de enlace y el DNS. Sin él habría que configurar cada equipo a mano.

## Tabla de Contenidos

1. [Estático o automático](#1-estático-o-automático)
2. [Los cuatro mensajes](#2-los-cuatro-mensajes)
3. [Arrendamiento y renovación](#3-arrendamiento-y-renovación)
4. [Configurar el servidor en un router](#4-configurar-el-servidor-en-un-router)
5. [Servidor en otra red](#5-servidor-en-otra-red)
6. [El router como cliente](#6-el-router-como-cliente)
7. [DHCP con varias VLAN](#7-dhcp-con-varias-vlan)
8. [Comprobar el funcionamiento](#8-comprobar-el-funcionamiento)
9. [Problemas frecuentes](#9-problemas-frecuentes)
10. [Seguridad](#10-seguridad)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Ejercicios resueltos](#12-ejercicios-resueltos)
13. [Tipo examen](#13-tipo-examen)
14. [Para profundizar](#14-para-profundizar)

## 1. Estático o automático

| Equipo | Forma recomendada |
|---|---|
| Computadoras y teléfonos | DHCP |
| Routers, switches y servidores | Dirección fija |
| Impresoras | Fija o reservada en DHCP |

| Tipo de asignación | Descripción |
|---|---|
| Dinámica | Se entrega por un tiempo limitado |
| Automática | Se entrega de forma permanente |
| Manual o reserva | Siempre la misma para una MAC determinada |

## 2. Los cuatro mensajes

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor DHCP
    C->>S: 1. DISCOVER: ¿hay algún servidor?
    Note over S: Busca una dirección libre<br/>y la prueba con ping
    S->>C: 2. OFFER: te ofrezco 192.168.30.2
    C->>S: 3. REQUEST: la acepto
    S->>C: 4. ACK: confirmada, por 1 día
```

Se recuerdan con la sigla **DORA**: *Discover, Offer, Request, Acknowledge*.

| Detalle | Valor |
|---|---|
| Transporte | UDP |
| Puerto del servidor | 67 |
| Puerto del cliente | 68 |
| Origen del DISCOVER | 0.0.0.0, porque aún no tiene dirección |
| Destino del DISCOVER | 255.255.255.255, difusión |

El REQUEST también se envía por difusión. Así, si varios servidores hicieron una oferta, todos saben cuál fue elegida.

## 3. Arrendamiento y renovación

La dirección se **arrienda** por un tiempo. En Cisco IOS, el valor inicial es de un día.

| Momento | Qué hace el cliente |
|---|---|
| 50 % del tiempo | Pide renovar al mismo servidor, con un REQUEST directo |
| 87.5 % | Si no hubo respuesta, lo pide a cualquier servidor, por difusión |
| 100 % | Deja de usar la dirección y empieza de nuevo |

La renovación usa solo dos mensajes: REQUEST y ACK.

## 4. Configurar el servidor en un router

```text
ip dhcp excluded-address 192.168.30.1 192.168.30.9
!
ip dhcp pool RED30
 network 192.168.30.0 255.255.255.0
 default-router 192.168.30.1
 dns-server 192.168.30.5
 domain-name ejemplo.local
 lease 2
```

| Comando | Función |
|---|---|
| `excluded-address` | Direcciones que no se entregan |
| `network` | Red del conjunto; el router la relaciona con su interfaz |
| `default-router` | Puerta de enlace |
| `dns-server` | Servidor de nombres |
| `lease días horas minutos` | Duración; también admite `infinite` |

El router excluye su propia dirección. Las demás fijas hay que excluirlas a mano, y conviene hacerlo **antes** de crear el conjunto.

`no service dhcp` desactiva el servicio, que viene activado.

## 5. Servidor en otra red

El DISCOVER es una difusión y los routers no las reenvían. Con `ip helper-address`, el router lo recibe y lo envía directamente al servidor:

```mermaid
flowchart LR
    C["Cliente<br/>192.168.10.0/24"] -->|difusión| R["Router<br/>ip helper-address"]
    R -->|envío directo| S["Servidor DHCP<br/>192.168.11.6"]
```

```text
interface g0/0/0
 ip helper-address 192.168.11.6
```

Se configura en la interfaz **que recibe a los clientes**, no en la que lleva al servidor. El servidor sabe qué conjunto usar porque el router le indica desde qué red llegó la petición.

## 6. El router como cliente

Muchos proveedores entregan la dirección por DHCP:

```text
interface g0/0/1
 ip address dhcp
 no shutdown
```

## 7. DHCP con varias VLAN

Hace falta un conjunto por VLAN. El router elige según la subinterfaz por la que llegó la petición:

```text
ip dhcp pool VLAN10
 network 192.168.10.0 255.255.255.0
 default-router 192.168.10.1
ip dhcp pool VLAN20
 network 192.168.20.0 255.255.255.0
 default-router 192.168.20.1
```

Las subinterfaces se explican en [Comunicar VLAN con un router](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-comunicar-vlan-con-un-router).

## 8. Comprobar el funcionamiento

| En el router | Muestra |
|---|---|
| `show ip dhcp binding` | Dirección, equipo y vencimiento |
| `show ip dhcp pool` | Direcciones totales y usadas |
| `show ip dhcp conflict` | Direcciones que ya estaban en uso |
| `show ip dhcp server statistics` | Mensajes enviados y recibidos |

| En Windows | Función |
|---|---|
| `ipconfig /all` | Ver los datos recibidos |
| `ipconfig /release` | Liberar la dirección |
| `ipconfig /renew` | Pedir una |

## 9. Problemas frecuentes

| Síntoma | Causa probable |
|---|---|
| La dirección empieza con `169.254` | No respondió ningún servidor |
| Recibe dirección, pero no sale de su red | Falta `default-router` o es incorrecto |
| Llega por IP, pero no por nombre | Falta `dns-server` |
| Dos equipos con la misma dirección | Una fija no se excluyó |
| Solo falla una red | Falta `ip helper-address` en su interfaz |
| Nadie nuevo recibe dirección | Se agotó el conjunto |

## 10. Seguridad

| Ataque | Defensa |
|---|---|
| Un equipo pide todas las direcciones | Seguridad de puertos |
| Un servidor falso entrega datos incorrectos | DHCP snooping |

Ambas se configuran en el switch. Están en la [guía de seguridad de la LAN](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#10-otras-defensas-del-switch).

## 11. Preguntas de repaso

**¿Por qué el DISCOVER se envía por difusión?**
Porque el cliente no conoce la dirección del servidor.

**¿Qué mensajes intervienen en una renovación?**
REQUEST y ACK.

**¿Dónde se escribe `ip helper-address`?**
En la interfaz del router que está en la red de los clientes.

**¿Qué indica una dirección `169.254.x.x`?**
Que el equipo se la asignó solo, porque no obtuvo respuesta de DHCP.

## 12. Ejercicios resueltos

**1. Configura DHCP para `192.168.50.0/24`, con el router en `.1` y las diez primeras reservadas.**

```text
ip dhcp excluded-address 192.168.50.1 192.168.50.10
ip dhcp pool RED50
 network 192.168.50.0 255.255.255.0
 default-router 192.168.50.1
```

**2. ¿Cuál será la primera dirección entregada?**
`192.168.50.11`, si está libre.

**3. Un arrendamiento dura 8 días. ¿Cuándo se renueva?**
A los 4 días. Si el servidor no responde, el cliente pide a cualquier otro a los 7 días.

## 13. Tipo examen

El servidor DHCP está en `192.168.11.0`. Los equipos de esa red reciben dirección, pero los de `192.168.10.0` muestran `169.254.x.x`.

1. ¿Por qué ocurre?
2. ¿Qué comando lo corrige y dónde?
3. ¿Qué más necesita el servidor?

<details>
<summary>Respuesta</summary>

1. El router no reenvía la difusión del DISCOVER hacia la otra red.
2. `ip helper-address` con la dirección del servidor, en la interfaz de `192.168.10.0`.
3. Un conjunto para `192.168.10.0` y una ruta de regreso hacia esa red.

</details>

## 14. Para profundizar

- [DHCP, RFC 2131](https://www.rfc-editor.org/rfc/rfc2131)
- [Configurar el servidor DHCP, Cisco](https://www.cisco.com/c/en/us/td/docs/routers/ios/config/17-x/ip-addressing/b-ip-addressing/m_config-dhcp-server-xe.html)
- [Reenvío de difusiones con ip helper-address, Cisco](https://www.cisco.com/c/en/us/td/docs/ios-xml/ios/ipapp/configuration/15-mt/iap-15-mt-book/iap-bph.html)

[Volver a la materia](../README.md)
