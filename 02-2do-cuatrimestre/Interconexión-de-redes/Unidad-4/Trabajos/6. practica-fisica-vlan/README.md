# Práctica física de VLAN

Un switch real dividido en cuatro redes independientes, una de ellas preparada para telefonía. Práctica realizada en equipo en el laboratorio.

## Objetivo

Crear cuatro VLAN en un switch, asignar dos puertos a cada una y comprobar la comunicación.

| Requisito | Estado |
|---|---|
| Crear y nombrar las cuatro VLAN | Cumple |
| Asignar dos puertos a cada una | Cumple |
| Preparar la VLAN 400 para voz | Cumple |
| Comunicar los dos equipos de cada VLAN | Cumple |

## Diseño

| VLAN | Nombre | Puertos | Red |
|---|---|---|---|
| 100 | Recursos_Humanos | Fa0/1 y 2 | 192.0.0.0/24 |
| 200 | Ventas | Fa0/3 y 4 | 193.0.0.0/24 |
| 300 | Almacen | Fa0/5 y 6 | 194.0.0.0/24 |
| 400 | Direccion | Fa0/7 y 8 | 195.0.0.0/24 |

## Configuración

```text
vlan 100
 name Recursos_Humanos
interface fa0/1
 switchport mode access
 switchport access vlan 100
interface fa0/2
 switchport mode access
 switchport access vlan 100
```

Ventas y Almacén siguen el mismo patrón. Dirección agrega los comandos de voz:

```text
vlan 400
 name Direccion
interface fa0/7
 switchport mode access
 switchport access vlan 400
 mls qos trust cos
 switchport voice vlan 400
```

`mls qos trust cos` hace que el switch respete la prioridad que marca el teléfono.

## Comprobación

Dentro de cada VLAN, el ping respondió 4 de 4 en ambos sentidos. Por ejemplo, en Almacén:

![Ping correcto a 194.0.0.1](imagenes/01-ping-en-la-misma-vlan.webp)

`TTL=128` confirma que ambos equipos están en la misma red: ningún router restó saltos.

## Mensajes que aparecieron

| Mensaje | Causa | Solución |
|---|---|---|
| `% Invalid input` con `switchport mode access vlan 100` | Son dos comandos distintos | `switchport mode access` y después `switchport access vlan 100` |
| `% Invalid input` con `interface fa9/6` | Ese puerto no existe | `interface fa0/6` |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de los comandos y los ocho resultados registrados durante la práctica.

### Lo que está bien

- Cada VLAN se probó en los dos sentidos.
- Se usó la ayuda `?` para encontrar la sintaxis correcta.

### Errores y cómo corregirlos

> **Falta probar que las VLAN están aisladas.** Solo se hicieron pruebas dentro de cada una.
> **Por qué está mal:** separar las áreas es el propósito de las VLAN, y no quedó demostrado.
> **Cómo mejorarlo:** poner dos equipos de VLAN distintas en la misma red IP y comprobar que el `ping` falla. Si las redes IP son diferentes, fallaría aunque no hubiera VLAN.

> **La voz y los datos comparten la VLAN 400.** `switchport access vlan 400` y `switchport voice vlan 400`.
> **Por qué está mal:** la VLAN de voz existe para separar las llamadas del resto del tráfico.
> **Cómo mejorarlo:** crear otra, por ejemplo la 450, y usarla en `switchport voice vlan 450`.

> **Las redes no son privadas.** De `192.0.0.0` a `195.0.0.0`.
> **Por qué está mal:** son direcciones públicas o reservadas para usos especiales.
> **Cómo mejorarlo:** usar `192.168.100.0/24`, `192.168.200.0/24` y similares.

## Conceptos para repasar

- [Crear y asignar VLAN](../../Guia%20de%20estudio%20-%20Teoria.md#3-crear-y-asignar-vlan)
- [VLAN de voz](../../Guia%20de%20estudio%20-%20Teoria.md#7-vlan-de-voz)

[Volver a los trabajos](../README.md)
