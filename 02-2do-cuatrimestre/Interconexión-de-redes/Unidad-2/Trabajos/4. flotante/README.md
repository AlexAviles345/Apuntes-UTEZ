# Rutas flotantes

Tres routers en triángulo. Si falla el enlace principal, los paquetes deben tomar un camino de respaldo. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Configurar rutas flotantes entre `172.16.3.0` y `192.168.2.0` y comprobar que funcionan al quitar el enlace directo.

| Requisito | Estado |
|---|---|
| Crear la ruta principal entre Router1 y Router3 | Cumple |
| Crear la ruta flotante a través de Router2 | Cumple |
| Comprobar el cambio de camino | Cumple |
| Comunicar siempre las tres redes locales | No cumple |

## Topología

| Router | Red local | Enlaces |
|---|---|---|
| Router1 | 172.16.3.1/24 | 172.16.2.1 hacia Router2 y 10.10.10.1 hacia Router3 |
| Router2 | 172.16.1.1/24 | 172.16.2.2 hacia Router1 y 192.168.1.1 hacia Router3 |
| Router3 | 192.168.2.1/24 | 10.10.10.2 hacia Router1 y 192.168.1.2 hacia Router2 |

Con todos los enlaces activos, el paquete va directo de Router1 a Router3:

![El paquete cruza el enlace directo entre Router1 y Router3](imagenes/01-enlace-principal.webp)

Al quitar ese enlace, sale por Router2:

![Sin el enlace directo, el paquete sale hacia Router2](imagenes/02-enlace-caido.webp)

## Configuración

```text
! Router1
ip route 192.168.2.0 255.255.255.0 s0/2/1
ip route 192.168.2.0 255.255.255.0 s0/1/0 5
ip route 192.168.1.0 255.255.255.0 s0/2/1
ip route 172.16.1.0 255.255.255.0 s0/2/1

! Router3
ip route 172.16.3.0 255.255.255.0 10.10.10.1
ip route 172.16.3.0 255.255.255.0 192.168.1.1 5
ip route 172.16.2.0 255.255.255.0 10.10.10.1
ip route 172.16.1.0 255.255.255.0 10.10.10.1
ip route 172.16.1.0 255.255.255.0 192.168.1.1

! Router2
ip route 172.16.3.0 255.255.255.0 s0/1/1
ip route 192.168.2.0 255.255.255.0 s0/2/0
ip route 10.10.10.0 255.255.255.252 s0/1/1
ip route 10.10.10.0 255.255.255.252 s0/2/0
```

El `5` final es la distancia administrativa. La ruta principal vale 1, así que la de 5 solo entra en la tabla cuando la otra desaparece.

Archivo de la práctica: [flotante.pkt](flotante.pkt).

## Comprobación

Combinaciones entre computadoras que siempre se comunican, de un total de 6:

| Situación | Original | Con la corrección |
|---|---|---|
| Todos los enlaces activos | 2 | 6 |
| Sin el enlace Router1–Router2 | 2 | 6 |
| Sin el enlace Router1–Router3 | 4 | 6 |
| Sin el enlace Router2–Router3 | 2 | 6 |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El respaldo entre `172.16.3.0` y `192.168.2.0` funciona, pero la red `172.16.1.0` tiene un bucle.
**Comprobado con:** revisión de las rutas del archivo y cálculo del recorrido con cada enlace caído, antes y después de corregir.

### Lo que está bien

- La distancia administrativa está bien aplicada en ambos extremos.
- La prueba demuestra el cambio de camino, no solo que el ping responde.

### Errores y cómo corregirlos

> **Router1 y Router3 se devuelven los paquetes para `172.16.1.0`.** Router1 los envía a Router3, y Router3 tiene dos rutas iguales: una hacia Router2 y otra de vuelta a Router1.
> **Por qué está mal:** es un bucle. Los paquetes que toman la segunda ruta van y vienen hasta agotar su TTL.
> **Cómo mejorarlo:** que cada router use su enlace directo con Router2 y deje el otro como respaldo.

> **Router2 no tiene rutas flotantes.** Solo conoce un camino hacia cada red local.
> **Por qué está mal:** si cae uno de sus enlaces, pierde la mitad de las redes aunque exista otro camino.
> **Cómo mejorarlo:** agregar una ruta con distancia 5 para cada red.

Configuración corregida:

```text
! Router1
ip route 192.168.2.0 255.255.255.0 s0/2/1
ip route 192.168.2.0 255.255.255.0 s0/1/0 5
ip route 172.16.1.0 255.255.255.0 s0/1/0
ip route 172.16.1.0 255.255.255.0 s0/2/1 5

! Router2
ip route 172.16.3.0 255.255.255.0 s0/1/1
ip route 172.16.3.0 255.255.255.0 s0/2/0 5
ip route 192.168.2.0 255.255.255.0 s0/2/0
ip route 192.168.2.0 255.255.255.0 s0/1/1 5

! Router3
ip route 172.16.3.0 255.255.255.0 10.10.10.1
ip route 172.16.3.0 255.255.255.0 192.168.1.1 5
ip route 172.16.1.0 255.255.255.0 192.168.1.1
ip route 172.16.1.0 255.255.255.0 10.10.10.1 5
```

Antes de escribirla hay que borrar las rutas anteriores con `no ip route …`.

### Mejoras opcionales

- Usar `/30` en los enlaces `172.16.2.0` y `192.168.1.0`, como ya se hizo en `10.10.10.0`.
- Probar también las otras parejas de redes. El bucle no aparece en la única prueba realizada.

## Conceptos para repasar

- [Ruta flotante](../../Guia%20de%20estudio%20-%20Teoria.md#7-ruta-flotante)
- [Bucles de enrutamiento](../../Guia%20de%20estudio%20-%20Teoria.md#11-bucles-de-enrutamiento)

[Volver a los trabajos](../README.md)
