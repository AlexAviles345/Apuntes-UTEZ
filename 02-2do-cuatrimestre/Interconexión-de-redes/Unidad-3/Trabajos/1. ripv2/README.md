# RIPv2

Tres routers en triángulo que aprenden las redes de los demás sin escribir rutas a mano. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Configurar RIP versión 2 en tres routers y comunicar sus redes locales.

| Requisito | Estado |
|---|---|
| Asignar direcciones a routers y computadoras | Cumple |
| Anunciar las redes con RIP | Cumple |
| Usar la versión 2 sin resumen automático | Cumple |
| Comunicar las tres redes locales | Cumple |

## Topología

![Tres routers en triángulo, cada uno con una computadora](imagenes/01-topologia.webp)

| Router | Red local | Enlaces |
|---|---|---|
| Router1 | 172.16.1.254/24 | 192.168.2.1/30 y 172.16.4.1/30 |
| Router2 | 172.16.2.254/24 | 192.168.1.5/30 y 192.168.2.2 |
| Router0 | 172.16.3.254/24 | 172.16.4.2/30 y 192.168.1.6/30 |

## Configuración

```text
! Router1
router rip
 version 2
 network 172.16.0.0
 network 192.168.2.0
 no auto-summary

! Router2
router rip
 version 2
 network 172.16.0.0
 network 192.168.1.0
 network 192.168.2.0
 no auto-summary

! Router0
router rip
 version 2
 network 172.16.0.0
 network 192.168.1.0
 no auto-summary
```

Aunque se escriba `network 172.16.4.0`, IOS guarda `172.16.0.0`: el comando trabaja con la red de clase completa.

Archivo de la práctica: [ripv2.pkt](ripv2.pkt). Contiene dos copias de la red. La de la izquierda conserva la configuración inicial, sin `version 2`. La de la derecha, con `(1)` en los nombres, es la terminada.

## Comprobación

![Tres pruebas entre computadoras con estado Successful](imagenes/02-pruebas.webp)

También se probó en sentido contrario, con el mismo resultado.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de la configuración del archivo y cálculo de las tablas de rutas que genera RIP. Las seis combinaciones entre computadoras se comunican.

### Lo que está bien

- `version 2` y `no auto-summary` están en los tres routers. Son indispensables: las subredes de `172.16.0.0` están separadas por enlaces `192.168.x.x`.
- El triángulo ofrece un segundo camino si cae un enlace.

### Errores y cómo corregirlos

> **Una máscara no coincide.** Router2 usa `192.168.2.2/24` en S0/1/1 y Router1 usa `192.168.2.1/30` en el otro extremo.
> **Por qué está mal:** los dos extremos de un enlace deben estar en la misma red. Aquí se comunican por casualidad, pero RIP anuncia dos redes distintas para el mismo cable.
> **Cómo mejorarlo:** en Router2, `interface s0/1/1` e `ip address 192.168.2.2 255.255.255.252`.

> **La copia de la izquierda quedó en la versión 1.** Solo tiene los comandos `network`.
> **Por qué está mal:** RIPv1 no envía la máscara. Con subredes `/24` y `/30` de la misma red `172.16.0.0`, no puede anunciarlas bien.
> **Cómo mejorarlo:** borrar esa copia o identificarla como «antes de configurar la versión 2».

### Mejoras opcionales

- Agregar `passive-interface g0/0/0` en cada router. Las computadoras no necesitan recibir los anuncios de RIP.
- Desconectar un enlace y revisar `show ip route` para observar cómo cambia el camino.

## Conceptos para repasar

- [RIPv1 y RIPv2](../../Guia%20de%20estudio%20-%20Teoria.md#4-ripv1-y-ripv2)
- [Configurar RIPv2](../../Guia%20de%20estudio%20-%20Teoria.md#5-configurar-ripv2)

[Volver a los trabajos](../README.md)
