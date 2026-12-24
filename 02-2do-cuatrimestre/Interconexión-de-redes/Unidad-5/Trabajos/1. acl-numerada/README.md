# ACL numerada

Tres routers con RIPv2 y dos listas que impiden a ciertos equipos llegar a un servidor o a una red. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

Comunicar toda la red y después bloquear solo lo indicado con ACL estándar numeradas.

| Requisito | Estado |
|---|---|
| Comunicar las cuatro redes con RIPv2 | Cumple |
| Impedir que `192.168.11.10` llegue al servidor | Cumple |
| Impedir que `192.168.10.10` y `192.168.20.254` lleguen a `192.168.30.0` | Cumple |
| Mantener el resto de la comunicación | Cumple |

## Topología

![Tres routers en triángulo con tres computadoras y un servidor](imagenes/01-topologia.webp)

| Router | Redes locales | Enlaces |
|---|---|---|
| Router1 | 192.168.10.1/24 y 192.168.11.1/24 | 10.1.1.2/30 y 10.3.3.1/30 |
| Router2 | 192.168.20.1/24, red del servidor | 10.1.1.1/30 y 10.2.2.1/30 |
| Router3 | 192.168.30.1/24 | 10.2.2.2/30 y 10.3.3.2/30 |

## Configuración

```text
! Router2: protege el servidor
access-list 10 deny host 192.168.11.10
access-list 10 permit any
interface g0/0/0
 ip access-group 10 out

! Router3: protege la red 192.168.30.0
access-list 20 deny host 192.168.10.10
access-list 20 deny host 192.168.20.254
access-list 20 permit any
interface g0/0/0
 ip access-group 20 out
```

Las listas estándar solo miran el origen. Por eso se colocan en el router más cercano al **destino**: si estuvieran junto al origen, bloquearían al equipo hacia todas las redes.

Archivo de la práctica: [acl-numerada.pkt](acl-numerada.pkt).

## Comprobación

Antes de aplicar las listas:

![Tres pruebas con estado Successful](imagenes/02-antes-de-la-acl.webp)

Después:

![Tres pruebas con estado Failed](imagenes/03-despues-de-la-acl.webp)

`show access-lists` cuenta los paquetes que coincidieron con cada regla:

```text
Standard IP access list 20
    10 deny host 192.168.10.10 (2 match(es))
    20 deny host 192.168.20.254 (1 match(es))
    30 permit any
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de las listas del archivo y cálculo del recorrido entre los cuatro equipos, de ida y de vuelta.

### Lo que está bien

- Cada lista está en la interfaz y el sentido correctos.
- Se comprobó la comunicación antes y después, lo que demuestra que el bloqueo se debe a la lista.
- `permit any` al final evita bloquear todo lo demás.

### Mejoras opcionales

> **El bloqueo también afecta al sentido contrario.** El servidor no puede enviar nada a `192.168.30.0`, ni siquiera respuestas.
> **Por qué conviene saberlo:** PC2, que está en esa red, pierde el acceso al servidor, porque las respuestas llevan el origen bloqueado `192.168.20.254`.
> **Cómo mejorarlo:** si solo se quiere impedir que el servidor inicie conexiones, se necesita una lista extendida que distinga las respuestas.

- Agregar una descripción con `access-list 10 remark Bloquea PC1 hacia el servidor`.
- Agregar `passive-interface g0/0/0` en RIP para no enviar rutas a las computadoras.

## Conceptos para repasar

- [Dónde colocar una ACL](../../Guia%20de%20estudio%20-%20Teoria.md#7-dónde-colocar-una-acl)
- [Las respuestas también cuentan](../../Guia%20de%20estudio%20-%20Teoria.md#8-las-respuestas-también-cuentan)

[Volver a los trabajos](../README.md)
