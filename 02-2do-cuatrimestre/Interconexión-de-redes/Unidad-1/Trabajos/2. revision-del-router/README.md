# Revisión del router

Configurar un router con IPv4, IPv6 y SSH, y después obtener información de él con comandos `show`. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Dejar en funcionamiento el router R2 a partir de una tabla de direcciones y responder preguntas sobre su hardware, su configuración y sus rutas.

| Requisito | Estado |
|---|---|
| Configurar PC3 y PC4 con IPv4 e IPv6 | Cumple |
| Configurar las cuatro interfaces de R2 | Cumple |
| Permitir el acceso solo por SSH | Cumple |
| Comprobar la conexión | Cumple |
| Responder las preguntas | Cumple, con dos respuestas por precisar |

## Topología

```mermaid
flowchart LR
    PC1["PC1<br/>10.0.1.10"] --- R1["R1"]
    PC2["PC2<br/>10.0.2.10"] --- R1
    R1 -- "10.0.3.0/24" --- R2["R2"]
    R2 --- PC3["PC3<br/>10.0.4.10"]
    R2 --- PC4["PC4<br/>10.0.5.10"]
    R2 -- "209.165.200.224/30" --- ISP["ISP<br/>209.165.200.226"]
```

| Interfaz de R2 | IPv4 | IPv6 | Enlace local |
|---|---|---|---|
| G0/0/0 | 10.0.4.1/24 | 2001:db8:acad:4::1/64 | fe80::2:a |
| G0/0/1 | 10.0.5.1/24 | 2001:db8:acad:5::1/64 | fe80::2:b |
| S0/1/0 | 10.0.3.2/24 | 2001:db8:acad:3::2/64 | fe80::1:c |
| S0/1/1 | 209.165.200.225/30 | 2001:db8:feed:224::1/64 | fe80::1:d |

## Configuración

```text
hostname R2
no ip domain-lookup
enable secret <contraseña>
ip domain-name CCNA-lab.com
username SSHAdmin secret <contraseña>
crypto key generate rsa
ipv6 unicast-routing
!
line console 0
 password <contraseña>
 login
 logging synchronous
 exec-timeout 6 0
line vty 0 4
 login local
 transport input ssh
 exec-timeout 6 0
!
interface g0/0/0
 description Red de PC3
 ip address 10.0.4.1 255.255.255.0
 ipv6 address 2001:db8:acad:4::1/64
 ipv6 address fe80::2:a link-local
 no shutdown
```

Las otras tres interfaces siguen el mismo patrón con los datos de la tabla.

## Comprobación

| Prueba | Resultado | Explicación |
|---|---|---|
| PC3 a PC4, IPv4 e IPv6 | Responde | El primer paquete puede perderse mientras ARP averigua la dirección MAC |
| R2 a R1, IPv4 e IPv6 | Responde | Es un enlace conectado directamente |
| PC3 a 209.165.200.226 | Responde | El ISP está en una red conectada a R2 |
| PC3 a 64.100.1.1 | No responde | R2 no tiene ruta hacia esa red ni ruta predeterminada |
| SSH desde PC3, IPv4 e IPv6 | Entra | Las líneas VTY aceptan SSH y usan la base local |

## Respuestas

| Pregunta | Respuesta |
|---|---|
| Versión de IOS | 03.16.05.S, imagen `isr4300-universalk9` |
| NVRAM | 32768K bytes |
| Memoria flash | 3223551K bytes |
| Código de una red conectada | `C`; hay cuatro entradas |
| Comando que activó los puertos Gigabit | `no shutdown` |
| Mostrar solo interfaces con dirección | `show ip interface brief \| exclude unassigned` |
| Significado de `[up/up]` | Capa 1 y capa 2 activas, en ese orden |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de cada respuesta frente a la tabla de direcciones y la documentación de Cisco.

### Lo que está bien

- R2 quedó con las dos versiones de IP en sus cuatro interfaces.
- El acceso remoto acepta solo SSH con usuario propio.

### Errores y cómo corregirlos

> **La respuesta sobre el arranque quedó incompleta.** Pregunta del registro de configuración: solo se anotó `0x2102`.
> **Por qué está mal:** el valor por sí solo no explica qué hará el router al reiniciar.
> **Cómo mejorarlo:** agregar su significado: carga IOS desde la memoria flash y aplica la configuración guardada en la NVRAM.

> **El resultado de `show running-config | begin vty` se describió de forma imprecisa.** Se respondió «configuración de inicio de la línea vty».
> **Por qué está mal:** el filtro no selecciona una sección. Muestra todo lo que hay desde la primera línea que contiene `vty` hasta el final.
> **Cómo mejorarlo:** para ver solo esa parte se usa `show running-config | section vty`, si la versión de IOS lo permite.

### Mejoras opcionales

> **La clave RSA es de 1024 bits.** Era el valor pedido en la práctica.
> **Por qué conviene cambiarlo:** es corta para el uso actual. Cisco recomienda 2048 bits o más.
> **Cómo mejorarlo:** `crypto key generate rsa modulus 2048` e `ip ssh version 2`.

- Para llegar a cualquier red externa falta una ruta predeterminada: `ip route 0.0.0.0 0.0.0.0 209.165.200.226`.

## Conceptos para repasar

- [Acceso remoto con SSH](../../Guia%20de%20estudio%20-%20Teoria.md#5-acceso-remoto-con-ssh)
- [Comandos show](../../Guia%20de%20estudio%20-%20Teoria.md#7-comandos-show)

[Volver a los trabajos](../README.md)
