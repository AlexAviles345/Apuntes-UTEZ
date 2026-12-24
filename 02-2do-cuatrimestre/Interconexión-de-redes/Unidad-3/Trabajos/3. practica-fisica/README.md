# Práctica física de RIPv2

Dos routers reales que intercambian sus rutas con RIPv2. Con Wireshark se observa qué anuncios llegan a las computadoras y cómo detenerlos. Práctica realizada en equipo en el laboratorio.

## Objetivo

Comunicar dos redes calculadas con VLSM y dejar de enviar los anuncios de RIP a las computadoras.

| Requisito | Estado |
|---|---|
| Calcular tres subredes con VLSM | Cumple |
| Configurar RIPv2 en ambos routers | Cumple |
| Capturar los anuncios con Wireshark | Cumple |
| Configurar las interfaces pasivas | Cumple |
| Comunicar las dos computadoras | Cumple |

## Cálculo

Se partió de `192.168.0.0/24`:

| Uso | Hosts | Prefijo | Red | Utilizables | Difusión | Máscara |
|---|---|---|---|---|---|---|
| Red de Router 2 | 120 | `/25` | 192.168.0.0 | .1 a .126 | .127 | 255.255.255.128 |
| Red de Router 1 | 20 | `/27` | 192.168.0.128 | .129 a .158 | .159 | 255.255.255.224 |
| Enlace entre routers | 2 | `/30` | 192.168.0.160 | .161 y .162 | .163 | 255.255.255.252 |

La cantidad de hosts de cada bloque sale de 2ⁿ − 2: con 7 bits caben 126, con 5 bits caben 30 y con 2 bits caben 2.

## Topología

```mermaid
flowchart LR
    PC1["PC de red 1<br/>192.168.0.158/27"] --- R1["Router 1<br/>G0/0: .129"]
    R1 -- "192.168.0.160/30<br/>.161 — .162" --- R2["Router 2<br/>G0/0: .1"]
    R2 --- PC2["PC de red 2<br/>192.168.0.126/25"]
```

## Configuración

```text
router rip
 version 2
 network 192.168.0.0
 no auto-summary
 passive-interface g0/0
```

Los dos routers usan la misma configuración.

## Comprobación

Antes de `passive-interface`, la computadora de la red 1 recibía un anuncio de su router cada 30 segundos, aproximadamente:

![Anuncios RIPv2 de 192.168.0.129 a 224.0.0.9 en Wireshark](imagenes/01-anuncios-ripv2.webp)

| Dato de la captura | Significado |
|---|---|
| Origen 192.168.0.129 | Interfaz G0/0 de Router 1 |
| Destino 224.0.0.9 | Dirección multidifusión de RIPv2 |
| UDP 520 | Puerto de RIP |
| `Response` | Mensaje con la tabla de rutas |

Las computadoras se comunican. `TTL=126` indica que el paquete cruzó dos routers:

![Ping correcto a 192.168.0.158](imagenes/02-ping-entre-redes.webp)

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** cálculo de las subredes y revisión de los comandos y resultados registrados durante la práctica.

### Lo que está bien

- Las tres subredes son del tamaño justo.
- La captura demuestra por qué hace falta una interfaz pasiva.

### Errores y cómo corregirlos

> **En un router se escribieron direcciones de interfaz en `network`.** `network 192.168.0.1` y `network 192.168.0.162`.
> **Por qué está mal:** el comando espera una red. Funcionó porque IOS las convierte en `192.168.0.0`, pero la intención no queda clara.
> **Cómo mejorarlo:** escribir directamente `network 192.168.0.0`.

> **Falta la captura posterior a `passive-interface`.** Solo se muestra el comando.
> **Por qué está mal:** no se demuestra que los anuncios se detuvieron.
> **Cómo mejorarlo:** repetir la captura con el filtro `rip` durante más de 30 segundos y comprobar que no aparece ninguno.

## Conceptos para repasar

- [Interfaces pasivas](../../Guia%20de%20estudio%20-%20Teoria.md#6-interfaces-pasivas)
- [Cómo funciona RIP](../../Guia%20de%20estudio%20-%20Teoria.md#3-cómo-funciona-rip)

[Volver a los trabajos](../README.md)
