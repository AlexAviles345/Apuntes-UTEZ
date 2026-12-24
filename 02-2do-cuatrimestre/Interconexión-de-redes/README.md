# Interconexión de redes

Cómo unir redes distintas y controlar lo que pasa entre ellas: configuración de switches y routers, rutas estáticas, RIP, VLAN, listas de control de acceso y DHCP. Las prácticas se hicieron en Cisco Packet Tracer y con equipo físico de laboratorio.

**Cuatrimestre:** 2do
**Tecnologías:** Cisco Packet Tracer, Cisco IOS, PuTTY, Wireshark

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Configuración de switches y routers, y SSH | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Rutas estáticas | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Enrutamiento dinámico con RIP y VLSM | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 4 | VLAN, enlaces troncales y seguridad de la LAN | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-4/Trabajos/README.md) |
| 5 | Listas de control de acceso | [Teoría](Unidad-5/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-5/Trabajos/README.md) |
| 6 | DHCPv4 | [Teoría](Unidad-6/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajo](Unidad-6/Trabajos/1.%20practica-fisica-dhcpv4/README.md) |
| Integrador | Red para un supermercado | [Proyecto](Proyecto-integrador/README.md) |

Los conceptos previos, como modelo OSI, direcciones MAC y subredes, están en [Fundamentos de redes](../../01-1er-cuatrimestre/Fundamentos-de-redes/README.md).

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [CLI de switches y routers](Unidad-1/Trabajos/1.%20cli-switches-y-routers/README.md) | Contraseñas, nombre y aviso de acceso | Cumple |
| 1 | [Revisión del router](Unidad-1/Trabajos/2.%20revision-del-router/README.md) | IPv4, IPv6, SSH y comandos `show` | Cumple |
| 1 | [Configuración de routers](Unidad-1/Trabajos/3.%20configuracion-de-routers/README.md) | Interfaces y puertas de enlace | Cumple |
| 2 | [Rutas de siguiente salto](Unidad-2/Trabajos/1.%20siguiente-salto/README.md) | Rutas con la dirección del vecino | Cumple |
| 2 | [Rutas conectadas con IPv6](Unidad-2/Trabajos/2.%20conectadas-ipv6/README.md) | Rutas con la interfaz de salida | Cumple |
| 2 | [Rutas predeterminadas](Unidad-2/Trabajos/3.%20predeterminadas/README.md) | Salida hacia Internet | Cumple parcialmente |
| 2 | [Rutas flotantes](Unidad-2/Trabajos/4.%20flotante/README.md) | Camino de respaldo | Cumple parcialmente |
| 2 | [Rutas combinadas](Unidad-2/Trabajos/5.%20combinadas/README.md) | Predeterminadas y flotantes | Cumple parcialmente |
| 2 | [Resumen de rutas](Unidad-2/Trabajos/6.%20resumen-rutas/README.md) | Los cinco tipos de ruta estática | Cumple |
| 2 | [Práctica física](Unidad-2/Trabajos/7.%20practica-fisica/README.md) | Rutas en routers reales | Cumple |
| 3 | [RIPv2](Unidad-3/Trabajos/1.%20ripv2/README.md) | Enrutamiento dinámico | Cumple |
| 3 | [VLSM con RIPv2](Unidad-3/Trabajos/2.%20vlsm-ripv2/README.md) | Subredes de distinto tamaño | Cumple |
| 3 | [Práctica física](Unidad-3/Trabajos/3.%20practica-fisica/README.md) | Interfaces pasivas y Wireshark | Cumple |
| 4 | [VLAN y enlace troncal](Unidad-4/Trabajos/1.%20vlan-troncal/README.md) | Separar áreas entre dos switches | Cumple |
| 4 | [Práctica física de enlace troncal](Unidad-4/Trabajos/2.%20practica-fisica-troncal/README.md) | VLAN nativa en switches reales | Cumple |
| 4 | [InterVLAN](Unidad-4/Trabajos/3.%20intervlan/README.md) | Comunicar VLAN con un router | Cumple |
| 4 | [Seguridad de la LAN](Unidad-4/Trabajos/4.%20seguridad-lan/README.md) | Ataques de capa 2 y defensas | Cumple |
| 4 | [Seguridad de puertos](Unidad-4/Trabajos/5.%20seguridad-de-puertos/README.md) | Limitar equipos por puerto | Cumple parcialmente |
| 4 | [Práctica física de VLAN](Unidad-4/Trabajos/6.%20practica-fisica-vlan/README.md) | VLAN en un switch real | Cumple |
| 5 | [ACL numerada](Unidad-5/Trabajos/1.%20acl-numerada/README.md) | Bloquear equipos por su origen | Cumple |
| 5 | [Resumen de DHCPv4](Unidad-5/Trabajos/2.%20resumen-dhcpv4/README.md) | Proceso, servidor y retransmisión | Cumple |
| 5 | [ACL con nombre](Unidad-5/Trabajos/3.%20acl-con-nombre/README.md) | Proteger servidores Web y FTP | Cumple |
| 6 | [Práctica física de DHCPv4](Unidad-6/Trabajos/1.%20practica-fisica-dhcpv4/README.md) | Router como servidor DHCP | Cumple |
| Integrador | [Red para un supermercado](Proyecto-integrador/README.md) | Todos los temas en una sola red | Cumple parcialmente |

Trece trabajos y el proyecto incluyen su archivo `.pkt`, creado con Packet Tracer 8.2.1. En los comandos, `<contraseña>` indica un valor que cada persona debe elegir.

> Los archivos `.pkt` son copias con contraseñas de ejemplo y no se han vuelto a abrir en Packet Tracer. Si alguno falla, la práctica se puede rehacer con los datos de su README.

## Cómo abrir las prácticas

1. Instalar [Cisco Packet Tracer](https://www.netacad.com/cisco-packet-tracer) 8.2.1 o posterior.
2. Abrir el archivo `.pkt` de la práctica.
3. Esperar a que los indicadores de los enlaces cambien a verde.
4. Repetir las pruebas de la sección «Comprobación» de cada README.

Las comprobaciones de cada README se hicieron revisando la configuración guardada en el `.pkt` y calculando el recorrido de los paquetes, no volviendo a ejecutar la simulación.
