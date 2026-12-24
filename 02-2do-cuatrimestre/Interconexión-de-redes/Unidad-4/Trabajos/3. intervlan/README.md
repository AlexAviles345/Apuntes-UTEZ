# InterVLAN

Dos edificios de docencia con estudiantes, profesores y centros de cómputo. Un router comunica las VLAN de estudiantes y profesores; los centros de cómputo quedan aislados. Práctica individual en Cisco Packet Tracer.

## Objetivo

Comunicar VLAN distintas con un solo cable entre el switch y el router (*router-on-a-stick*).

| Requisito | Estado |
|---|---|
| Crear las VLAN en ambos switches | Cumple |
| Asignar los puertos de acceso | Cumple |
| Configurar los enlaces troncales | Cumple |
| Crear las subinterfaces del router | Cumple |
| Comunicar estudiantes y profesores | Cumple |

## Topología

![Router unido al switch de Docencia 2, y este al de Docencia 5](imagenes/01-topologia.webp)

| VLAN | Uso | Puertos | Red | Puerta de enlace |
|---|---|---|---|---|
| 100 | Centros de cómputo | Fa0/1 a 9 | 192.0.0.0/24 en D2 y 196.0.0.0/24 en D5 | Sin puerta de enlace |
| 200 | Estudiantes | Fa0/10 a 20 | 193.0.0.0/24 | 193.0.0.254 |
| 300 | Profesores | Fa0/21 a 24 | 194.0.0.0/24 | 194.0.0.254 |

## Configuración

Enlaces troncales del switch D2, hacia el router y hacia D5:

```text
interface g0/1
 switchport mode trunk
 switchport trunk allowed vlan 200,300
interface g0/2
 switchport mode trunk
 switchport trunk allowed vlan 200,300
```

En el router, una **subinterfaz** por VLAN:

```text
interface g0/0/0.200
 encapsulation dot1Q 200
 ip address 193.0.0.254 255.255.255.0
interface g0/0/0.300
 encapsulation dot1Q 300
 ip address 194.0.0.254 255.255.255.0
interface g0/0/0
 no shutdown
```

`no shutdown` va en la interfaz física. Al encenderla se activan todas las subinterfaces.

Archivo de la práctica: [intervlan.pkt](intervlan.pkt).

## Comprobación

![Pruebas entre estudiantes y profesores con estado Successful](imagenes/02-pruebas.webp)

| Prueba | Resultado |
|---|---|
| Entre estudiantes y profesores de ambos edificios | 12 de 12 combinaciones |
| Entre equipos del mismo centro de cómputo | Se comunican |
| De un centro de cómputo a cualquier otra red | Aislado, como se buscaba |

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de la configuración y la base de VLAN del archivo, y cálculo del recorrido entre los ocho equipos.

### Lo que está bien

- La VLAN 100 no se permite en los enlaces troncales, así que cada centro de cómputo queda dentro de su switch.
- Cada subinterfaz usa el mismo número que su VLAN, lo que facilita leer la configuración.

### Errores y cómo corregirlos

> **El puerto Fa0/1 de D2 quedó mal configurado.** Tiene `switchport trunk allowed vlan 200,300` y le falta `switchport mode access`.
> **Por qué está mal:** al no fijar el modo, el puerto puede negociar un enlace troncal con quien se conecte y darle acceso a otras VLAN.
> **Cómo mejorarlo:** `interface fa0/1`, `no switchport trunk allowed vlan` y `switchport mode access`.

> **Las direcciones no son privadas.** `193.0.0.0`, `194.0.0.0` y `196.0.0.0` pertenecen a organizaciones reales; `192.0.0.0/24` está reservada para usos especiales.
> **Por qué está mal:** desde esta red no se podría llegar a los equipos de Internet que usan esas direcciones.
> **Cómo mejorarlo:** usar, por ejemplo, `192.168.100.0/24`, `192.168.200.0/24` y `10.0.30.0/24`.

### Mejoras opcionales

- La misma VLAN tiene nombres distintos en cada switch, como `EstD2` y `EstD5`. Funciona, porque se identifica por número, pero un nombre común evita confusiones.
- Algunas etiquetas de equipos no corresponden al switch donde están: `Estudiantes-D5` está conectado a D2.
- La subinterfaz `.100` no tiene dirección y puede eliminarse.
- Cambiar la VLAN nativa de los enlaces a una sin uso.

## Conceptos para repasar

- [Comunicar VLAN con un router](../../Guia%20de%20estudio%20-%20Teoria.md#6-comunicar-vlan-con-un-router)

[Volver a los trabajos](../README.md)
