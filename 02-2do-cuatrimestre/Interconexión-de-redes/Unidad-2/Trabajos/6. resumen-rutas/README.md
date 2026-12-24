# Resumen de rutas

Los cinco tipos de ruta estática vistos en la unidad, con su sintaxis en IPv4 e IPv6. Trabajo individual.

## Objetivo

Definir cada tipo de ruta, mostrar cómo se escribe y dar un ejemplo.

| Requisito | Estado |
|---|---|
| Explicar los cinco tipos | Cumple |
| Mostrar la sintaxis de cada uno | Cumple |
| Dar ejemplos en IPv4 e IPv6 | Cumple |

## Resumen

| Tipo | Idea principal | IPv4 | IPv6 |
|---|---|---|---|
| Conectada directamente | Indica la interfaz por la que sale | `ip route 192.168.1.0 255.255.255.0 s0/1/0` | `ipv6 route 2001:db8:acad:1::/64 s0/1/0` |
| De siguiente salto | Indica la dirección del vecino | `ip route 192.168.1.0 255.255.255.0 10.10.10.2` | `ipv6 route 2001:db8:acad:1::/64 2001:db8:acad:2::2` |
| Predeterminada | Se usa si ninguna otra coincide | `ip route 0.0.0.0 0.0.0.0 s0/1/0` | `ipv6 route ::/0 s0/1/0` |
| Flotante | Respaldo con mayor distancia administrativa | `ip route 192.168.1.0 255.255.255.0 s0/1/0 5` | `ipv6 route ::/0 2001:db8:feed:10::2 5` |
| De host | Lleva a un solo equipo | `ip route 192.168.1.1 255.255.255.255 s0/1/0` | `ipv6 route 2001:db8:acad:1::10/128 s0/1/0` |

Las partes del comando siempre van en el mismo orden:

```text
ip route  192.168.1.0  255.255.255.0  10.10.10.2  5
          red destino  máscara        salida      distancia (opcional)
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación de la sintaxis con las rutas usadas en las otras prácticas de la unidad.

### Lo que está bien

- Cada tipo incluye concepto, sintaxis y ejemplo.
- Compara IPv4 con IPv6 en todos los casos.

### Errores y cómo corregirlos

> **El primer concepto no tiene título y mezcla dos ideas.** Dice que la interfaz de salida sirve «para especificar la dirección del siguiente salto».
> **Por qué está mal:** son dos formas distintas de escribir una ruta. Con la interfaz de salida no se indica ninguna dirección.
> **Cómo mejorarlo:** «La ruta estática conectada directamente indica la interfaz por la que sale el paquete, sin mencionar la dirección del vecino».

> **Falta la ruta totalmente especificada.** Es la que indica interfaz y dirección a la vez.
> **Por qué está mal:** es la forma segura de fijar la interfaz en enlaces Ethernet, donde puede haber varios vecinos.
> **Cómo mejorarlo:** agregar `ip route 192.168.1.0 255.255.255.0 g0/0/1 10.10.10.2`.

## Conceptos para repasar

- [Tipos de ruta estática](../../Guia%20de%20estudio%20-%20Teoria.md#2-tipos-de-ruta-estática)

[Volver a los trabajos](../README.md)
