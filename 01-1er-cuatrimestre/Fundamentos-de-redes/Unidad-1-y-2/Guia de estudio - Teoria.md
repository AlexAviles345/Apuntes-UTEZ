# Unidades 1 y 2 — Conceptos de red y configuración básica

Una red permite que varios dispositivos compartan información. Esta guía presenta sus componentes, las capas que organizan la comunicación y los primeros comandos para configurar un switch.

## Tabla de Contenidos

1. [Componentes de una red](#1-componentes-de-una-red)
2. [Modelos OSI y TCP/IP](#2-modelos-osi-y-tcpip)
3. [Direcciones de un dispositivo](#3-direcciones-de-un-dispositivo)
4. [Modos de Cisco IOS](#4-modos-de-cisco-ios)
5. [Configuración inicial](#5-configuración-inicial)
6. [Comprobar la conexión con ping](#6-comprobar-la-conexión-con-ping)
7. [Preguntas de repaso](#7-preguntas-de-repaso)

## 1. Componentes de una red

| Componente | Función | Ejemplos |
|---|---|---|
| Dispositivo final | Origina o recibe la información | Computadora, teléfono, impresora |
| Dispositivo intermediario | Conecta y dirige la información | Switch, router, punto de acceso |
| Medio | Transporta las señales | Cobre, fibra óptica, aire |

- **LAN.** Red de un área limitada, como una casa o un edificio.
- **WAN.** Une redes separadas por grandes distancias.
- **Switch.** Conecta dispositivos de una misma red.
- **Router.** Comunica redes distintas.

## 2. Modelos OSI y TCP/IP

Dividir la comunicación en capas permite cambiar una parte sin rediseñar el resto. Una página web funciona igual por cable que por Wi-Fi.

| Capa OSI | Qué resuelve | Unidad de datos | Capa TCP/IP |
|---|---|---|---|
| 7. Aplicación | Servicios para los programas: HTTP, DNS | Datos | Aplicación |
| 6. Presentación | Formato y cifrado | Datos | Aplicación |
| 5. Sesión | Diálogo entre aplicaciones | Datos | Aplicación |
| 4. Transporte | Comunicación entre procesos: TCP, UDP | Segmento o datagrama | Transporte |
| 3. Red | Direcciones IP y rutas | Paquete | Internet |
| 2. Enlace de datos | Entrega dentro de una red: Ethernet | Trama | Acceso a la red |
| 1. Física | Señales por el medio | Bits | Acceso a la red |

Al enviar, cada capa agrega su propia información. Eso se llama **encapsulamiento**. El receptor hace el proceso contrario.

## 3. Direcciones de un dispositivo

| Dirección | Formato | Alcance |
|---|---|---|
| MAC | 48 bits en hexadecimal, `00:1A:2B:3C:4D:5E` | Identifica la interfaz dentro de su red local |
| IPv4 | 32 bits en decimal, `192.168.1.10` | Ubica al dispositivo entre distintas redes |
| IPv6 | 128 bits en hexadecimal, `2001:db8::10` | Igual que IPv4, con muchas más direcciones |

Para comunicarse con otras redes, un dispositivo también necesita la **máscara**, que separa la red del host, y la **puerta de enlace**, que es la dirección de su router.

### Direcciones privadas

Estos rangos se reservan para redes internas y no circulan por Internet:

| Rango | Prefijo |
|---|---|
| 10.0.0.0 a 10.255.255.255 | `/8` |
| 172.16.0.0 a 172.31.255.255 | `/12` |
| 192.168.0.0 a 192.168.255.255 | `/16` |

`192.1.0.2` no es privada, aunque se parezca a `192.168.0.2`. En una práctica aislada funciona, pero en una red real podría pertenecer a otra organización.

## 4. Modos de Cisco IOS

IOS es el sistema de los switches y routers de Cisco. Cada modo permite comandos distintos:

| Modo | Indicador | Se entra con | Para qué sirve |
|---|---|---|---|
| Usuario | `Switch>` | Al conectarse | Consultas básicas |
| Privilegiado | `Switch#` | `enable` | Ver y guardar la configuración |
| Configuración global | `Switch(config)#` | `configure terminal` | Cambios de todo el equipo |
| Configuración de línea | `Switch(config-line)#` | `line console 0` | Accesos |
| Configuración de interfaz | `Switch(config-if)#` | `interface vlan 1` | Puertos |

`exit` retrocede un nivel y `end` vuelve al modo privilegiado. El signo `?` muestra los comandos disponibles.

## 5. Configuración inicial

| Tarea | Comando |
|---|---|
| Cambiar el nombre | `hostname S1` |
| Proteger el modo privilegiado | `enable secret <contraseña>` |
| Proteger la consola | `line console 0`, `password <contraseña>`, `login` |
| Proteger el acceso remoto | `line vty 0 15`, `password <contraseña>`, `login` |
| Ocultar contraseñas en la configuración | `service password-encryption` |
| Mostrar un aviso | `banner motd #Solo personal autorizado#` |
| Guardar los cambios | `copy running-config startup-config` |

- **`enable secret` y `enable password`** protegen el mismo modo. El primero guarda un hash y es el que debe usarse.
- **`service password-encryption`** solo evita que se lean de un vistazo. Ese cifrado se revierte con facilidad, así que no es una protección fuerte.
- **`login`** es necesario para que se pida la contraseña de una línea.
- **`running-config`** es la configuración activa y se pierde al apagar. `startup-config` es la que se conserva.

La práctica está en [Configuración básica de un switch](Trabajos/1.%20configuracion-basica-de-switch/README.md).

## 6. Comprobar la conexión con ping

`ping` envía una solicitud ICMP y espera la respuesta.

| Mensaje | Qué suele indicar |
|---|---|
| Respuesta desde *destino* | El destino recibió la solicitud y contestó |
| Tiempo de espera agotado | No llegó respuesta. Puede haber un firewall o un equipo apagado |
| Host de destino inaccesible | No hay ruta o el equipo no aparece en la red |
| TTL expirado en tránsito | El paquete pasó por demasiados routers, a menudo por un ciclo en las rutas |

El **TTL** es un número que cada router reduce en 1. Cuando llega a 0, el paquete se descarta. Así ningún paquete circula para siempre.

El porcentaje de paquetes perdidos no basta para saber si hubo conexión. Hay un ejemplo en [Tráfico con Wireshark](Trabajos/2.%20trafico-con-wireshark/README.md).

## 7. Preguntas de repaso

**1. ¿Qué diferencia hay entre un switch y un router?**
El switch conecta dispositivos de una misma red. El router comunica redes distintas.

**2. ¿En qué capa trabaja IP y en cuál Ethernet?**
IP en la capa 3 y Ethernet en las capas 1 y 2.

**3. ¿Qué ocurre si no se guarda `running-config`?**
Los cambios se pierden al reiniciar el equipo.

**4. ¿Por qué se prefiere `enable secret`?**
Porque guarda un hash en lugar de la contraseña legible.

**5. ¿`172.20.5.1` es una dirección privada?**
Sí. Está entre 172.16.0.0 y 172.31.255.255.

## Para profundizar

- [RFC 1918: direcciones privadas](https://www.rfc-editor.org/rfc/rfc1918)
- [Guía de usuario de Wireshark](https://www.wireshark.org/docs/wsug_html_chunked/)
