# VLSM con RIPv2

Una sola red dividida en cinco partes de distinto tamaño para tres edificios, comunicados con RIPv2. Práctica individual en Cisco Packet Tracer.

## Objetivo

Repartir `220.108.38.0/24` entre Docencia 4, Docencia 1, Rectoría y los dos enlaces, y anunciar las subredes con RIPv2.

| Requisito | Estado |
|---|---|
| Calcular las subredes con VLSM | Cumple |
| Asignar direcciones a routers y computadoras | Cumple |
| Configurar RIPv2 sin resumen automático | Cumple |
| Comunicar las tres redes | Cumple |

## Cálculo

| Uso | Prefijo | Red | Utilizables | Difusión | Máscara |
|---|---|---|---|---|---|
| Docencia 4 | `/25` | 220.108.38.0 | .1 a .126 | .127 | 255.255.255.128 |
| Docencia 1 | `/26` | 220.108.38.128 | .129 a .190 | .191 | 255.255.255.192 |
| Rectoría | `/27` | 220.108.38.192 | .193 a .222 | .223 | 255.255.255.224 |
| Enlace Rectoría – Docencia 1 | `/30` | 220.108.38.224 | .225 y .226 | .227 | 255.255.255.252 |
| Enlace Rectoría – Docencia 4 | `/30` | 220.108.38.228 | .229 y .230 | .231 | 255.255.255.252 |

El router usa la primera dirección de cada red y la computadora, la última. Quedan libres de la `.232` a la `.255`.

## Topología

![Rectoría unida por enlaces seriales a Docencia 4 y Docencia 1](imagenes/01-topologia.webp)

## Configuración

Las cinco subredes pertenecen a la misma red de clase C, así que basta un comando `network` en cada router:

```text
router rip
 version 2
 network 220.108.38.0
 no auto-summary
```

Durante la práctica también se escribieron las subredes, como `network 220.108.38.228`. IOS las convierte en `220.108.38.0`.

Archivo de la práctica: [vlsm-ripv2.pkt](vlsm-ripv2.pkt).

## Comprobación

Desde Docencia 1 hacia las otras dos redes:

![Dos pruebas desde PC1 con estado Successful](imagenes/02-pruebas.webp)

Desde Docencia 4 y Rectoría también se obtuvo respuesta.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** cálculo de cada subred, comparación con las direcciones del archivo y cálculo de las tablas de rutas. Las seis combinaciones entre computadoras se comunican.

### Lo que está bien

- Las redes se asignaron de mayor a menor, sin huecos ni traslapes.
- Los enlaces entre routers usan `/30`.
- La convención de direcciones es la misma en las tres redes.

### Mejoras opcionales

> **La red elegida es pública.** `220.108.38.0/24`.
> **Por qué conviene cambiarlo:** no pertenece a los rangos privados. Sirve para practicar, pero no para una red interna conectada a Internet.
> **Cómo mejorarlo:** usar, por ejemplo, `192.168.38.0/24`. Los cálculos del último octeto son los mismos.

- Agregar `passive-interface g0/0/0` en los tres routers.
- Rectoría es el único punto de unión. Un enlace entre Docencia 1 y Docencia 4 daría un segundo camino.

## Conceptos para repasar

- [VLSM con RIP](../../Guia%20de%20estudio%20-%20Teoria.md#7-vlsm-con-rip)
- [Cálculo de VLSM](../../../../../01-1er-cuatrimestre/Fundamentos-de-redes/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#3-vlsm)

[Volver a los trabajos](../README.md)
