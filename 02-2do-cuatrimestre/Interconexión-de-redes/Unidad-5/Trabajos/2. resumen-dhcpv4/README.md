# Resumen de DHCPv4

Cómo obtiene un equipo su dirección, cómo se configura un router como servidor y qué hacer cuando el servidor está en otra red. Trabajo individual.

## Objetivo

Explicar el funcionamiento de DHCPv4 y los comandos para configurarlo y verificarlo.

| Requisito | Estado |
|---|---|
| Explicar la obtención y la renovación | Cumple |
| Configurar un servidor en un router | Cumple |
| Verificar y desactivar el servicio | Cumple |
| Explicar la retransmisión y el router como cliente | Cumple |

## Resumen

DHCP **arrienda** direcciones: las entrega por un tiempo limitado. Así, las de los equipos que se van vuelven a estar disponibles.

### Obtener una dirección

| Paso | Mensaje | Quién lo envía | Qué dice |
|---|---|---|---|
| 1 | DHCPDISCOVER | Cliente | ¿Hay algún servidor? |
| 2 | DHCPOFFER | Servidor | Te ofrezco esta dirección |
| 3 | DHCPREQUEST | Cliente | La acepto |
| 4 | DHCPACK | Servidor | Confirmado |

### Renovarla

Antes de que venza, el cliente envía un **DHCPREQUEST** al mismo servidor y este responde con un **DHCPACK**. Si no contesta, el cliente lo pide a cualquier otro servidor.

### Configurar el router

```text
ip dhcp excluded-address 192.168.10.1 192.168.10.9
ip dhcp pool RED10
 network 192.168.10.0 255.255.255.0
 default-router 192.168.10.1
 dns-server 192.168.11.5
 domain-name ejemplo.com
 lease 1
```

| Comando | Para qué sirve |
|---|---|
| `show running-config \| section dhcp` | Ver la configuración de DHCP |
| `show ip dhcp binding` | Ver qué dirección tiene cada equipo |
| `show ip dhcp server statistics` | Contar los mensajes enviados y recibidos |
| `no service dhcp` | Desactivar el servicio |
| `ipconfig /release` y `ipconfig /renew` | Liberar y pedir la dirección en Windows |

### Otros casos

| Caso | Comando | Dónde |
|---|---|---|
| El servidor está en otra red | `ip helper-address <servidor>` | Interfaz que recibe a los clientes |
| El router recibe su dirección del proveedor | `ip address dhcp` | Interfaz hacia el proveedor |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación con el estándar RFC 2131 y la documentación de Cisco.

### Lo que está bien

- Cubre el servidor, el cliente y la retransmisión.
- Acompaña cada tarea con su comando.

### Errores y cómo corregirlos

> **Los títulos de la renovación no corresponden.** «Detección DHCP (DHCPREQUEST)» y «Ofrecimiento de DHCP (DHCPACK)».
> **Por qué está mal:** al renovar no hay detección ni ofrecimiento. Solo se usan los dos últimos mensajes.
> **Cómo mejorarlo:** «Solicitud DHCP (DHCPREQUEST)» y «Confirmación DHCP (DHCPACK)».

> **La comprobación con `ping` está en el paso equivocado.** Se describe al recibir el DHCPREQUEST.
> **Por qué está mal:** el servidor verifica que la dirección esté libre **antes de ofrecerla**, en el paso 2.
> **Cómo mejorarlo:** mover esa explicación al DHCPOFFER.

## Conceptos para repasar

- [Teoría completa de DHCPv4](../../../Unidad-6/Guia%20de%20estudio%20-%20Teoria.md)
- [Práctica con routers reales](../../../Unidad-6/Trabajos/1.%20practica-fisica-dhcpv4/README.md)

[Volver a los trabajos](../README.md)
