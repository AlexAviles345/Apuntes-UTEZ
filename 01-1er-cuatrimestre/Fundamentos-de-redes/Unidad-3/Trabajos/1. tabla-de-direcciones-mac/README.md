# Tabla de direcciones MAC del switch

Observar cómo dos switches aprenden dónde está cada dispositivo a partir del tráfico. Práctica realizada en equipo en Cisco Packet Tracer.

## Objetivo

| Requisito | Cómo se resuelve | Estado |
|---|---|---|
| Configurar nombre, dirección y contraseñas en S1 y S2 | Configuración inicial | Cumple |
| Registrar las direcciones MAC de los equipos | `ipconfig /all` y `show interfaces` | Cumple |
| Ver la tabla antes y después de borrarla | `show` y `clear mac address-table` | Cumple |
| Generar tráfico y comparar | `ping` a todos los dispositivos | Cumple |

## Topología

```mermaid
flowchart LR
    A["PC-A"] --- S1["Switch S1"]
    S1 --- S2["Switch S2"]
    S2 --- B["PC-B"]
```

## Archivo de Packet Tracer

[tabla-de-direcciones-mac.pkt](tabla-de-direcciones-mac.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real.

| Dispositivo | Dirección | Conexión |
|---|---|---|
| PC-A | 192.168.1.1 | S1, F0/6 |
| PC-B | 192.168.1.2 | S2, F0/18 |
| S1 | 192.168.1.11 | S2, F0/1 |
| S2 | 192.168.1.12 | S1, F0/1 |

## Procedimiento

1. Asigna una dirección a cada switch para poder probar la conexión.

   ```text
   S1(config)# interface vlan 1
   S1(config-if)# ip address 192.168.1.11 255.255.255.0
   S1(config-if)# no shutdown
   ```

2. Revisa la tabla. `S2` suele conocer ya la MAC del puerto de `S1`, porque los switches intercambian mensajes entre ellos.

   ```text
   S2# show mac address-table
   ```

3. Borra las entradas aprendidas y vuelve a consultar.

   ```text
   S2# clear mac address-table dynamic
   S2# show mac address-table
   ```

4. Desde PC-B, haz ping a PC-A, S1 y S2. Consulta la caché ARP con `arp -a`.

5. Muestra otra vez la tabla de `S2`.

## Qué se observa

| Momento | Tabla de S2 |
|---|---|
| Al inicio | Aparece S1 |
| Después de borrarla | Vacía por un momento |
| Después de los ping | Aparecen PC-A, PC-B y S1 |

Al inicio:

```text
S2# show mac address-table
Vlan    Mac Address       Type        Ports
----    -----------       --------    -----
   1    0002.1717.4401    DYNAMIC     Fa0/1
```

Después de los ping:

```text
S2# show mac address-table
Vlan    Mac Address       Type        Ports
----    -----------       --------    -----
   1    0001.962a.1bdb    DYNAMIC     Fa0/1
   1    0001.9643.ee50    DYNAMIC     Fa0/18
   1    0002.1717.4401    DYNAMIC     Fa0/1
   1    00d0.97dc.69d9    DYNAMIC     Fa0/1
```

| Dirección MAC | A quién pertenece |
|---|---|
| 0001.962a.1bdb | PC-A |
| 0001.9643.ee50 | PC-B |
| 0002.1717.4401 | S1, puerto F0/1 |
| 00d0.97dc.69d9 | S1, interfaz VLAN 1 |

S1 aparece dos veces porque usa una dirección para el puerto y otra para la interfaz que responde al ping.

El switch no pregunta por las direcciones. Las aprende al leer el **origen** de cada trama. Por eso un equipo que no transmite no aparece.

PC-A y S1 quedan en el **mismo puerto** de S2, porque ambos están del otro lado del enlace. La tabla indica por dónde salir, no dónde está conectado físicamente cada equipo.

En la caché ARP de PC-B aparecen tres pares, uno por cada dispositivo que respondió.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión del procedimiento, de las respuestas de cada paso y de la configuración que contiene el archivo. La simulación no se repitió.

### Lo que está bien

- Se comparó la tabla en tres momentos, y así se ve de dónde salen las entradas.
- Los ping se hicieron a todos los dispositivos.

### Mejoras opcionales

- Guardar la configuración con `copy running-config startup-config`. En el archivo solo está en la memoria de trabajo, así que se pierde si un switch se reinicia.
- Relacionar cada MAC con su equipo en una tabla. `show mac address-table` solo da el puerto, así que hace falta el registro previo para saber a quién pertenece.
- Esperar más de cinco minutos sin tráfico y consultar otra vez, para ver cómo caducan las entradas.

## Conceptos para repasar

- [Cómo aprende un switch](../../Guia%20de%20estudio%20-%20Teoria.md#6-cómo-aprende-un-switch)
- [ARP](../../Guia%20de%20estudio%20-%20Teoria.md#7-arp)

[Volver a la materia](../../../README.md)
