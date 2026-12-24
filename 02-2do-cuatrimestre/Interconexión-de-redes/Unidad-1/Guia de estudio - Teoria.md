# Unidad 1 — Configuración de switches y routers

Un equipo Cisco nuevo no tiene nombre, contraseñas ni direcciones. Esta guía reúne lo necesario para dejarlo listo, protegido y comprobado.

## Tabla de Contenidos

1. [Modos de IOS](#1-modos-de-ios)
2. [Configuración básica](#2-configuración-básica)
3. [Contraseñas](#3-contraseñas)
4. [Interfaces con IPv4 e IPv6](#4-interfaces-con-ipv4-e-ipv6)
5. [Acceso remoto con SSH](#5-acceso-remoto-con-ssh)
6. [Guardar la configuración](#6-guardar-la-configuración)
7. [Comandos show](#7-comandos-show)
8. [Leer el resultado de un ping](#8-leer-el-resultado-de-un-ping)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Ejercicios resueltos](#10-ejercicios-resueltos)
11. [Tipo examen](#11-tipo-examen)
12. [Para profundizar](#12-para-profundizar)

## 1. Modos de IOS

**IOS** es el sistema operativo de los routers y switches Cisco. Cada modo permite ciertos comandos, y el indicador muestra en cuál se está.

```mermaid
flowchart LR
    U["Usuario<br/>Router>"] -->|enable| P["Privilegiado<br/>Router#"]
    P -->|configure terminal| G["Configuración global<br/>Router(config)#"]
    G -->|interface g0/0/0| I["Interfaz<br/>Router(config-if)#"]
    G -->|line vty 0 4| L["Línea<br/>Router(config-line)#"]
    G -->|router rip| R["Enrutamiento<br/>Router(config-router)#"]
```

| Atajo | Efecto |
|---|---|
| `exit` | Sube un nivel |
| `end` o Ctrl+Z | Vuelve al modo privilegiado |
| `?` | Muestra los comandos disponibles |
| Tabulador | Completa el comando |
| `do show …` | Ejecuta un `show` desde un modo de configuración |

IOS acepta abreviaturas si no son ambiguas: `conf t` funciona, pero `ex` falla porque puede ser `exit` o `exception`.

## 2. Configuración básica

```text
hostname R1
no ip domain-lookup
enable secret <contraseña>
service password-encryption
banner motd #Solo personal autorizado#
line console 0
 password <contraseña>
 login
 logging synchronous
 exec-timeout 6 0
```

| Comando | Para qué sirve |
|---|---|
| `no ip domain-lookup` | Evita que un comando mal escrito se busque como nombre de dominio |
| `logging synchronous` | Impide que los avisos del sistema corten lo que se escribe |
| `exec-timeout 6 0` | Cierra la sesión tras 6 minutos sin actividad |
| `banner motd` | Advierte antes de iniciar sesión; no debe dar la bienvenida ni describir el equipo |

## 3. Contraseñas

| Forma de guardarla | Cómo se ve | Seguridad |
|---|---|---|
| Texto plano | `password abc` | Ninguna |
| Tipo 7, con `service password-encryption` | `password 7 08…` | Solo la oculta; se revierte con facilidad |
| Tipo 5, con `enable secret` | `secret 5 $1$…` | Hash MD5 con sal; no se revierte, pero hoy se considera débil |
| Tipos 8 y 9 | `secret 9 $9$…` | Hash PBKDF2 y scrypt; recomendados donde estén disponibles |

Si existen `enable password` y `enable secret`, el router usa `enable secret`.

## 4. Interfaces con IPv4 e IPv6

```text
ipv6 unicast-routing
interface g0/0/0
 description Red de oficinas
 ip address 192.168.10.1 255.255.255.0
 ipv6 address 2001:db8:acad:1::1/64
 ipv6 address fe80::1 link-local
 no shutdown
```

- Las interfaces de un router empiezan apagadas. `no shutdown` las enciende.
- Las de un switch empiezan encendidas.
- `ipv6 unicast-routing` permite que el router reenvíe paquetes IPv6. Sin él, solo se comporta como un equipo más.
- La puerta de enlace de cada computadora es la interfaz del router que está **en su misma red**.

En un enlace serial, un extremo (DCE) marca el ritmo con `clock rate`. El comando `show controllers s0/0/0` indica cuál es.

Un switch de capa 2 reenvía tramas sin tener dirección IP. Solo la necesita para administrarlo a distancia:

```text
interface vlan 1
 ip address 192.168.10.2 255.255.255.0
 no shutdown
ip default-gateway 192.168.10.1
```

## 5. Acceso remoto con SSH

**Telnet** envía todo sin cifrar, incluida la contraseña. **SSH** cifra la sesión completa.

```text
hostname R1
ip domain-name ejemplo.local
crypto key generate rsa modulus 2048
ip ssh version 2
username admin secret <contraseña>
line vty 0 4
 login local
 transport input ssh
```

| Paso | Por qué hace falta |
|---|---|
| Nombre y dominio | Forman el nombre de la clave RSA |
| Generar la clave | Activa el servicio SSH |
| `username … secret` | Crea un usuario con contraseña protegida |
| `login local` | Pide usuario y contraseña de la base del equipo |
| `transport input ssh` | Rechaza las conexiones por Telnet |

Para entrar desde una computadora: `ssh -l admin 192.168.10.1`.

## 6. Guardar la configuración

| Memoria | Contenido | Al apagar |
|---|---|---|
| RAM | Configuración activa (`running-config`) | Se borra |
| NVRAM | Configuración de inicio (`startup-config`) | Se conserva |
| Flash | Imagen de IOS | Se conserva |

```text
copy running-config startup-config
```

El **registro de configuración** decide cómo arranca el router. Con `0x2102`, el valor normal, carga IOS desde la flash y aplica la configuración de la NVRAM. Con `0x2142` ignora la configuración guardada; se usa para recuperar contraseñas.

## 7. Comandos show

| Comando | Responde a la pregunta |
|---|---|
| `show version` | ¿Qué IOS, memoria y registro tiene? |
| `show ip interface brief` | ¿Qué interfaces tienen dirección y están activas? |
| `show ip route` | ¿Hacia qué redes sabe llegar? |
| `show running-config` | ¿Qué está configurado ahora? |
| `show ip ssh` | ¿SSH está activo y en qué versión? |

El estado de una interfaz tiene dos partes: la primera es la capa 1 y la segunda, la capa 2.

| Estado | Significado |
|---|---|
| `up/up` | Funciona |
| `up/down` | Hay señal, pero falla la capa 2: encapsulación o reloj |
| `down/down` | Problema físico: cable o equipo vecino apagado |
| `administratively down/down` | Falta `no shutdown` |

La salida se puede filtrar:

| Filtro | Muestra |
|---|---|
| `\| include texto` | Solo las líneas con ese texto |
| `\| exclude texto` | Todas menos esas |
| `\| begin texto` | Desde la primera coincidencia hasta el final |
| `\| section texto` | Las secciones que coinciden |

En la tabla de rutas, `C` es una red conectada, `L` es la dirección de la propia interfaz, `S` es una ruta estática y `R` es una aprendida por RIP.

## 8. Leer el resultado de un ping

| Mensaje | Causa probable |
|---|---|
| Respuesta con `TTL=127` | Llegó después de cruzar un router, si el origen usa 128 |
| Solo se pierde el primero | ARP estaba averiguando la dirección MAC |
| `Destination host unreachable` | Un router, o la propia computadora, no sabe cómo llegar |
| `Request timed out` | El paquete salió, pero no volvió respuesta |

**Un ping necesita camino de ida y de vuelta.** Si el destino no tiene ruta hacia el origen, la prueba falla aunque el paquete haya llegado.

## 9. Preguntas de repaso

**¿Por qué se usa `enable secret` y no `enable password`?**
Porque guarda un hash. `enable password` queda en texto plano o con el cifrado de tipo 7, que se revierte.

**¿Qué falta si el router pide contraseña por SSH pero siempre rechaza al usuario?**
Revisar `login local` y que exista el `username`. Con `login` a secas, el router busca la contraseña de la línea.

**¿Qué diferencia hay entre `running-config` y `startup-config`?**
La primera está en la RAM y es la que se usa. La segunda está en la NVRAM y se carga al encender.

**¿Un switch necesita dirección IP para conectar computadoras?**
No. Solo para administrarlo a distancia.

## 10. Ejercicios resueltos

**1. Una interfaz aparece como `administratively down`. ¿Qué se hace?**
Entrar en ella y ejecutar `no shutdown`.

**2. PC1 usa `172.16.20.10/25` y PC2 usa `172.16.20.138/25`. ¿Están en la misma red?**
No. `/25` divide la red en `.0` a `.127` y `.128` a `.255`. PC1 está en la primera mitad y PC2 en la segunda, así que necesitan un router.

**3. Escribe la configuración para que un router acepte solo SSH.**

```text
hostname R1
ip domain-name ejemplo.local
crypto key generate rsa modulus 2048
username admin secret <contraseña>
line vty 0 4
 login local
 transport input ssh
```

## 11. Tipo examen

Un router responde a los ping de su propia red, pero al reiniciarlo pierde las direcciones.

1. ¿Qué ocurrió?
2. ¿Qué comando lo evita?
3. ¿Cómo se comprueba?

<details>
<summary>Respuesta</summary>

1. La configuración estaba solo en la RAM.
2. `copy running-config startup-config`.
3. Con `show startup-config`, que debe mostrar las direcciones antes de reiniciar.

</details>

## 12. Para profundizar

- [Configurar SSH en routers, Cisco](https://www.cisco.com/c/en/us/support/docs/security-vpn/secure-shell-ssh/4145-ssh.html)
- [Longitudes de clave recomendadas, NIST SP 800-131A](https://csrc.nist.gov/pubs/sp/800/131/a/r2/final)
- [Descubrimiento de vecinos en IPv6, RFC 4861](https://www.rfc-editor.org/rfc/rfc4861)
- [Cisco Packet Tracer](https://www.netacad.com/cisco-packet-tracer)

[Volver a la materia](../README.md)
