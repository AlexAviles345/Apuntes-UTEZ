# VLSM

Repartir una red entre cuatro áreas de distinto tamaño sin desperdiciar direcciones. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Dividir `222.10.150.0/24` para áreas de 37, 24, 12 y 6 hosts, y configurar dos switches con acceso protegido.

| Requisito | Estado |
|---|---|
| Calcular una subred para cada área | Cumple |
| Asignar direcciones a los ocho equipos | Cumple |
| Proteger ambos switches y mostrar un aviso | Cumple |
| Comprobar la conexión dentro de cada área | Cumple |

## Cálculo

| Hosts | Bloque | Prefijo | Red | Utilizables | Difusión | Máscara |
|---|---|---|---|---|---|---|
| 37 | 64 | `/26` | 222.10.150.0 | .1 a .62 | .63 | 255.255.255.192 |
| 24 | 32 | `/27` | 222.10.150.64 | .65 a .94 | .95 | 255.255.255.224 |
| 12 | 16 | `/28` | 222.10.150.96 | .97 a .110 | .111 | 255.255.255.240 |
| 6 | 8 | `/29` | 222.10.150.112 | .113 a .118 | .119 | 255.255.255.248 |

Cada red empieza justo después de la difusión anterior. En total se usan 120 direcciones y quedan libres desde la 120 hasta la 255.

Con subredes iguales harían falta cuatro `/26`, es decir, las 256 direcciones.

## Topología

![Red en Packet Tracer con dos switches y las cuatro áreas](imagenes/01-topologia.webp)

El diagrama agrega las direcciones de cada computadora:

```mermaid
flowchart LR
    E["PC E y F<br/>222.10.150.97 y .98"] --- S0["Switch 0"]
    G["PC G y H<br/>222.10.150.113 y .114"] --- S0
    S0 --- S1["Switch 1"]
    S1 --- A["PC A y B<br/>222.10.150.1 y .2"]
    S1 --- C["PC C y D<br/>222.10.150.65 y .66"]
```

La protección de los switches sigue los pasos de [Configuración básica de un switch](../../../Unidad-1-y-2/Trabajos/1.%20configuracion-basica-de-switch/README.md).

## Archivo de Packet Tracer

[vlsm.pkt](vlsm.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real.

El nombre configurado en Switch 0 es `S1` y en Switch 1 es `S2`.

## Comprobación

| Área | Prueba | Respuestas |
|---|---|---|
| 37 hosts | PC A a 222.10.150.2 | 4 de 4 |
| 24 hosts | PC C a 222.10.150.66 | 4 de 4 |
| 12 hosts | PC E a 222.10.150.98 | 4 de 4 |
| 6 hosts | PC G a 222.10.150.114 | 4 de 4 |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** cálculo de cada subred y comparación con las direcciones y máscaras del archivo. La simulación no se repitió.

### Lo que está bien

- Las áreas se ordenaron de mayor a menor.
- Los bloques son consecutivos y no se enciman.

### Errores y cómo corregirlos

> **La red elegida es pública.** `222.10.150.0/24`.
> **Por qué está mal:** no pertenece a los rangos privados. Sirve para practicar el cálculo, pero no para una red interna conectada a Internet.
> **Cómo mejorarlo:** usar, por ejemplo, `192.168.150.0/24`. Los cálculos del último octeto son los mismos.

### Mejoras opcionales

> **Las áreas no se comunican entre sí.** Topología sin router.
> **Por qué conviene cambiarlo:** cada área está en una red distinta, y un switch de capa 2 no pasa paquetes de una red a otra. Además, todas comparten la VLAN 1, así que reciben las difusiones de las demás.
> **Cómo mejorarlo:** crear una VLAN por área y agregar un router que las comunique.

- La configuración de los switches no está guardada en el archivo. Conviene ejecutar `copy running-config startup-config` para no perderla al reiniciar.
- El área de 6 hosts ocupa por completo su bloque `/29`. Si se agrega la puerta de enlace, ya no alcanza y debe pasar a `/28`.

## Conceptos para repasar

- [VLSM](../../Guia%20de%20estudio%20-%20Teoria.md#3-vlsm)

[Volver a los trabajos](../README.md)
