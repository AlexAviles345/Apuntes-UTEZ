# Práctica física de rutas estáticas

Dos routers Cisco reales unidos por un cable serial, cada uno con una computadora. Práctica realizada en equipo en el laboratorio, con acceso por consola desde PuTTY.

## Objetivo

Configurar los routers desde cero y comunicar las dos computadoras con rutas estáticas.

| Requisito | Estado |
|---|---|
| Configuración básica de ambos routers | Cumple |
| Activar el enlace serial | Cumple |
| Asignar direcciones a interfaces y computadoras | Cumple |
| Crear una ruta en cada router | Cumple |
| Comunicar las dos computadoras | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC 1<br/>192.168.0.0/24"] --- R1["Router 1<br/>192.168.0.1"]
    R1 -- "10.0.0.1 — 10.0.0.2<br/>10.0.0.0/30" --- R2["Router 2<br/>192.168.1.1"]
    R2 --- PC2["PC 2<br/>192.168.1.0/24"]
```

## Procedimiento

1. Conectar el cable de consola y abrir PuTTY en modo serial, a 9600 baudios.
2. Configurar nombre, contraseñas y aviso en cada router.
3. Averiguar qué extremo del cable es DCE con `show controllers s0/0/1`.
4. En el extremo DCE, fijar el reloj con `clock rate`.
5. Asignar direcciones y encender las interfaces.
6. Crear una ruta en cada router y probar con `ping`.

```text
! Router 1
interface s0/0/1
 ip address 10.0.0.1 255.255.255.252
 no shutdown
interface f0/1
 ip address 192.168.0.1 255.255.255.0
 no shutdown
ip route 192.168.1.0 255.255.255.0 10.0.0.2

! Router 2
interface s0/0/1
 ip address 10.0.0.2 255.255.255.252
 no shutdown
interface f0/1
 ip address 192.168.1.1 255.255.255.0
 no shutdown
ip route 192.168.0.0 255.255.255.0 s0/0/1
```

Se usó una ruta de siguiente salto en un router y una conectada directamente en el otro. Ambas funcionan porque el enlace es serial.

## Comprobación

Router 2 llega al otro extremo del enlace y después recibe su ruta:

![Ping correcto de Router 2 a 10.0.0.1 y comando ip route](imagenes/01-ping-y-ruta.webp)

La computadora llega al router. `TTL=255` indica que respondió su propio router, sin otro de por medio:

![Ping de la computadora a 10.0.0.1 con TTL 255](imagenes/02-ping-desde-la-pc.webp)

Entre las dos computadoras el ping respondió 4 de 4 en ambos sentidos, con `TTL=126`: el paquete cruzó dos routers.

## Mensajes que aparecieron

| Mensaje | Causa | Solución |
|---|---|---|
| `% Invalid input detected` con `interface fe0/1` | El nombre de la interfaz está mal escrito | `interface f0/1` |
| `% Incomplete command` con `ip address 192.168.0.1` | Falta la máscara | Agregar `255.255.255.0` |
| `% Ambiguous command: "ex"` | Hay varios comandos que empiezan así | `exit` |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las direcciones, las rutas y los resultados registrados durante la práctica.

### Lo que está bien

- El enlace se probó antes de crear las rutas, lo que permite aislar cualquier fallo.
- Se practicaron dos tipos de ruta en la misma red.

### Mejoras opcionales

- Guardar con `copy running-config startup-config` si el equipo se va a seguir usando. Si es compartido, borrar la configuración al terminar con `erase startup-config` y `reload`.
- Anotar la salida de `show ip route` de ambos routers como evidencia de las rutas.

## Conceptos para repasar

- [Tipos de ruta estática](../../Guia%20de%20estudio%20-%20Teoria.md#2-tipos-de-ruta-estática)
- [Interfaces y enlace serial](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#4-interfaces-con-ipv4-e-ipv6)

[Volver a los trabajos](../README.md)
