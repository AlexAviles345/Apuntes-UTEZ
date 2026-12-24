# Unidad 2 — Rutas estáticas

Un router conoce solo las redes que tiene conectadas. Para llegar a las demás hay que enseñarle el camino. Esta unidad explica cómo hacerlo a mano.

## Tabla de Contenidos

1. [Cómo decide un router](#1-cómo-decide-un-router)
2. [Tipos de ruta estática](#2-tipos-de-ruta-estática)
3. [Ruta de siguiente salto](#3-ruta-de-siguiente-salto)
4. [Ruta conectada directamente](#4-ruta-conectada-directamente)
5. [Ruta totalmente especificada](#5-ruta-totalmente-especificada)
6. [Ruta predeterminada](#6-ruta-predeterminada)
7. [Ruta flotante](#7-ruta-flotante)
8. [Ruta de host](#8-ruta-de-host)
9. [Rutas estáticas con IPv6](#9-rutas-estáticas-con-ipv6)
10. [Camino de ida y de vuelta](#10-camino-de-ida-y-de-vuelta)
11. [Bucles de enrutamiento](#11-bucles-de-enrutamiento)
12. [Encontrar un fallo](#12-encontrar-un-fallo)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Tipo examen](#15-tipo-examen)
16. [Para profundizar](#16-para-profundizar)

## 1. Cómo decide un router

Al recibir un paquete, el router compara la dirección de destino con su **tabla de rutas**.

1. Elige la ruta con el **prefijo más largo** que coincida, es decir, la más específica.
2. Si hay varias formas de aprender esa misma red, instala la de menor **distancia administrativa**.
3. Si empatan, instala la de menor **métrica**.
4. Si no coincide ninguna, usa la ruta predeterminada. Si no existe, descarta el paquete.

| Origen de la ruta | Código | Distancia administrativa |
|---|---|---|
| Red conectada | `C` | 0 |
| Ruta estática | `S` | 1 |
| EIGRP interno | `D` | 90 |
| OSPF | `O` | 110 |
| RIP | `R` | 120 |

La distancia administrativa mide la confianza: cuanto menor, mejor.

**Ejemplo.** La tabla tiene `10.0.0.0/8`, `10.1.0.0/16` y `0.0.0.0/0`. Un paquete para `10.1.5.9` coincide con las tres, pero usa `10.1.0.0/16` por ser la más específica.

## 2. Tipos de ruta estática

| Tipo | Qué se indica | Cuándo conviene |
|---|---|---|
| De siguiente salto | Dirección del vecino | Casi siempre |
| Conectada directamente | Interfaz de salida | Enlaces punto a punto, como los seriales |
| Totalmente especificada | Ambas | Enlaces Ethernet donde se quiere fijar la interfaz |
| Predeterminada | Destino `0.0.0.0/0` | Hacia Internet o cuando hay una sola salida |
| Flotante | Distancia mayor | Como respaldo |
| De host | Prefijo `/32` o `/128` | Hacia un único equipo |

Las tres primeras se distinguen por **cómo se escribe la salida**. Las tres últimas, por **para qué se usan**, y pueden combinarse con cualquiera de las anteriores.

| Ventajas de las rutas estáticas | Desventajas |
|---|---|
| No consumen ancho de banda ni procesador | Hay que escribirlas en cada router |
| El camino es siempre el previsto | No se adaptan si cambia la red |
| No anuncian información a otros equipos | Son difíciles de mantener en redes grandes |

## 3. Ruta de siguiente salto

```text
ip route 192.168.1.0 255.255.255.0 10.10.10.2
```

La dirección debe ser la del **vecino**, no la propia. El router busca en su tabla por qué interfaz se llega a ella.

## 4. Ruta conectada directamente

```text
ip route 192.168.1.0 255.255.255.0 s0/1/0
```

En un enlace serial hay un solo equipo del otro lado, así que basta con la interfaz.

En Ethernet **no conviene**. El router trata el destino como si estuviera en ese cable y pregunta por su dirección MAC con ARP. Solo funciona si el vecino contesta en nombre de otros, y llena la tabla ARP. IOS muestra entonces:

```text
%Default route without gateway, if not a point-to-point interface, may impact performance
```

## 5. Ruta totalmente especificada

```text
ip route 192.168.1.0 255.255.255.0 g0/0/1 10.10.10.2
```

Indica la interfaz y el vecino. Es la forma segura de fijar la interfaz en Ethernet.

## 6. Ruta predeterminada

```text
ip route 0.0.0.0 0.0.0.0 10.2.0.2
```

Coincide con cualquier destino, pero es la menos específica: solo se usa si no hay otra mejor. En la tabla aparece como `S*`.

Un router con una única salida (*red de conexión única*) no necesita más rutas que esta.

## 7. Ruta flotante

```text
ip route 192.168.2.0 255.255.255.0 s0/2/1
ip route 192.168.2.0 255.255.255.0 s0/1/0 5
```

La segunda tiene distancia 5 y queda fuera de la tabla mientras la primera exista. Si cae `s0/2/1`, la ruta principal desaparece y entra la flotante.

- El respaldo debe configurarse **en los dos extremos**. De lo contrario, las respuestas se pierden.
- La ruta principal solo desaparece si cae la interfaz. Si el fallo está más lejos, el router no se entera.
- Para respaldar una ruta de RIP se usa una distancia mayor que 120.

## 8. Ruta de host

```text
ip route 192.168.1.1 255.255.255.255 s0/1/0
```

Lleva a una sola dirección. El router también crea rutas de host locales, con código `L`, para sus propias interfaces.

## 9. Rutas estáticas con IPv6

| IPv4 | IPv6 |
|---|---|
| `ip route` | `ipv6 route` |
| Máscara | Longitud de prefijo |
| `0.0.0.0 0.0.0.0` | `::/0` |
| `/32` | `/128` |
| `show ip route` | `show ipv6 route` |

```text
ipv6 unicast-routing
ipv6 route 2001:db8:acad:1::/64 2001:db8:acad:2::2
ipv6 route ::/0 s0/1/0 fe80::2
```

La dirección de enlace local `fe80::` puede repetirse en varias interfaces. Por eso, si se usa como siguiente salto, hay que indicar también la interfaz.

## 10. Camino de ida y de vuelta

El paquete de ida y la respuesta se deciden por separado, y cada router usa su propia tabla.

```mermaid
sequenceDiagram
    participant A as PC A
    participant R1 as Router 1
    participant R2 as Router 2
    participant B as PC B
    A->>R1: Eco para B
    R1->>R2: Tiene ruta hacia B
    R2->>B: Entrega
    B->>R2: Respuesta para A
    Note over R2: Sin ruta hacia A, la descarta
```

Al terminar una configuración conviene preguntarse, router por router: ¿sabe llegar al destino?, ¿sabe volver al origen?

## 11. Bucles de enrutamiento

Hay un **bucle** cuando dos routers se devuelven el mismo paquete. Cada salto resta 1 al TTL y, al llegar a 0, se descarta.

| Señal | Qué revisar |
|---|---|
| `TTL expired in transit` | Las rutas hacia ese destino en los dos routers que se repiten |
| `tracert` alterna dos direcciones | Lo mismo |
| El ping responde a veces | Dos rutas iguales, una de ellas incorrecta |

Si hay dos rutas con la misma distancia y métrica, el router reparte el tráfico entre ambas. Es útil si las dos llegan al destino y un problema si una regresa.

## 12. Encontrar un fallo

1. `ping` a la puerta de enlace propia.
2. `ping` al otro extremo de cada enlace.
3. `show ip route` en cada router del camino.
4. `traceroute`, o `tracert` en Windows, para ver dónde se detiene.
5. Repetir desde el destino hacia el origen.

## 13. Preguntas de repaso

**¿Por qué una ruta estática se prefiere a una de RIP hacia la misma red?**
Porque su distancia administrativa es 1 y la de RIP es 120.

**¿Una ruta predeterminada reemplaza a las específicas?**
No. Se usa solo cuando ninguna otra coincide.

**¿Qué ocurre si la ruta flotante tiene la misma distancia que la principal?**
Las dos entran en la tabla y el tráfico se reparte. Deja de ser un respaldo.

**¿Por qué dos routers en el mismo enlace deben usar `/30`?**
Porque ofrece justo dos direcciones utilizables. También existe `/31`, que no reserva red ni difusión.

## 14. Ejercicios resueltos

**1. Router1 llega a `192.168.5.0/24` por el vecino `10.0.0.2`. Escribe la ruta.**

```text
ip route 192.168.5.0 255.255.255.0 10.0.0.2
```

**2. Escribe el respaldo de esa ruta por el vecino `10.0.1.2`.**

```text
ip route 192.168.5.0 255.255.255.0 10.0.1.2 5
```

**3. ¿Qué ruta resume `192.168.0.0/24`, `192.168.1.0/24`, `192.168.2.0/24` y `192.168.3.0/24`?**
`192.168.0.0/22`, con máscara `255.255.252.0`. Los cuatro valores comparten los primeros 22 bits.

**4. PC A llega a su router, pero no a PC B. Router 1 tiene ruta hacia B. ¿Qué se revisa?**
La ruta de vuelta: que el router de B conozca la red de A.

## 15. Tipo examen

Tres routers forman un triángulo. R1 tiene la red A y R3 tiene la red B. Existe un enlace directo R1–R3 y otro camino por R2.

1. ¿Qué rutas necesita R1 para usar el enlace directo y tener respaldo?
2. ¿Qué rutas necesita R3?
3. ¿Qué rutas necesita R2?

<details>
<summary>Respuesta</summary>

1. Una ruta hacia B por R3 y otra hacia B por R2 con distancia 5.
2. Una ruta hacia A por R1 y otra hacia A por R2 con distancia 5.
3. Una ruta hacia A por R1 y otra hacia B por R3. Sin ellas, el respaldo se detiene en R2.

</details>

## 16. Para profundizar

- [Enlaces punto a punto con /31, RFC 3021](https://www.rfc-editor.org/rfc/rfc3021)
- [Agrupar redes con CIDR, RFC 4632](https://www.rfc-editor.org/rfc/rfc4632)
- [Direcciones IPv6 para documentación, RFC 3849](https://www.rfc-editor.org/rfc/rfc3849)

[Volver a la materia](../README.md)
