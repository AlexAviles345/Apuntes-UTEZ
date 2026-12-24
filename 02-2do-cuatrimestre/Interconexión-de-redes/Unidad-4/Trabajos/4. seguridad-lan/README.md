# Seguridad de la LAN

Cuadro sinóptico sobre las amenazas a una red local y las formas de proteger cada parte. Trabajo realizado en equipo.

## Objetivo

Clasificar los conceptos de seguridad de una LAN: equipos finales, control de acceso, amenazas de capa 2 y ataques comunes.

| Requisito | Estado |
|---|---|
| Organizar los conceptos por tema | Cumple |
| Definir cada concepto | Cumple |
| Incluir ataques y técnicas de protección | Cumple |

## Cuadro sinóptico

Seguridad de equipos finales y control de acceso:

![Primera parte: seguridad de punto terminal y control de acceso](imagenes/01-punto-terminal-y-acceso.webp)

Amenazas y ataques de capa 2:

![Segunda parte: amenazas de capa 2, tablas MAC y ataques a la LAN](imagenes/02-ataques-de-capa-2.webp)

## Contenido en texto

### Equipos finales

| Concepto | Definición |
|---|---|
| DDoS | Ataque coordinado desde muchos equipos para dejar un servicio sin acceso |
| Filtración de datos | Robo de información de los servidores o equipos de una organización |
| Malware | Programa malicioso que infecta los equipos |
| Router con VPN | Conexión segura para usuarios remotos a través de una red pública |
| NGFW | Firewall que inspecciona paquetes y controla aplicaciones |
| NAC | Control de quién y qué equipo puede entrar a la red |
| ESA | Filtra correo: bloquea amenazas, enlaces peligrosos y fuga de datos |
| WSA | Filtra el tráfico web |

### Control de acceso

| Concepto | Definición |
|---|---|
| Contraseña local | La forma más simple: usuario y contraseña guardados en el equipo |
| Autenticación | Comprobar quién es el usuario |
| Autorización | Decidir qué puede hacer |
| Registro | Anotar qué hizo y cuándo |
| AAA local | Los usuarios se guardan en el router |
| AAA en servidor | Los usuarios se consultan con RADIUS o TACACS+ |
| 802.1X | El puerto del switch no da acceso hasta que el equipo se autentica |

### Ataques de capa 2 y defensas

| Ataque | Qué hace | Defensa |
|---|---|---|
| Saturación de la tabla MAC | Llena la tabla con direcciones falsas para que el switch reenvíe por todos los puertos | Seguridad de puertos |
| Salto de VLAN | Lee tráfico de otra VLAN sin pasar por el router | Desactivar la negociación de troncales |
| Doble etiquetado | Envía tramas a una VLAN bloqueada | VLAN nativa exclusiva y sin uso |
| Agotamiento de DHCP | Pide todas las direcciones disponibles | Seguridad de puertos y DHCP snooping |
| Suplantación de DHCP | Un servidor falso entrega datos incorrectos | DHCP snooping |
| Ataque ARP | Asocia la MAC del atacante con la puerta de enlace | Inspección dinámica de ARP |
| Suplantación de dirección | Usa la IP de otro equipo | IP Source Guard |
| Ataque STP | Se hace pasar por el puente raíz | BPDU Guard y Root Guard |
| Reconocimiento CDP | Lee modelo, versión y dirección de los equipos | Desactivar CDP hacia los usuarios |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de cada definición y comparación con la documentación de Cisco.

### Lo que está bien

- Va de lo general a lo particular y mantiene un orden claro.
- Relaciona técnicas concretas con varios ataques de capa 2.

### Errores y cómo corregirlos

> **Un ataque aparece dos veces con el mismo nombre.** «Ataque por agotamiento DHCP», dentro de suplantación DHCP.
> **Por qué está mal:** la segunda definición describe un servidor falso, que es otro ataque.
> **Cómo mejorarlo:** cambiar ese título por «Ataque por suplantación DHCP».

> **La última rama no indica cómo defenderse.** Ataques a la LAN.
> **Por qué está mal:** el lector conoce el riesgo, pero no la solución de cada uno.
> **Cómo mejorarlo:** agregar una columna de defensas, como en la tabla anterior.

> **Hay errores de escritura.** «sitio wed».
> **Por qué está mal:** resta claridad al material.
> **Cómo mejorarlo:** «sitio web», y pasar el corrector antes de entregar.

## Conceptos para repasar

- [Ataques de capa 2](../../Guia%20de%20estudio%20-%20Teoria.md#8-ataques-de-capa-2)
- [AAA y 802.1X](../../Guia%20de%20estudio%20-%20Teoria.md#11-aaa-y-8021x)

[Volver a los trabajos](../README.md)
