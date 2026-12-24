# Unidad 3 — Capa física, Ethernet y switches

Antes de llegar a otra red, los datos deben cruzar el cable o el aire hasta el siguiente dispositivo. Eso es trabajo de las capas 1 y 2.

## Tabla de Contenidos

1. [Medios de transmisión](#1-medios-de-transmisión)
2. [Cómo se mide una red](#2-cómo-se-mide-una-red)
3. [Capa de enlace de datos](#3-capa-de-enlace-de-datos)
4. [La trama Ethernet](#4-la-trama-ethernet)
5. [Hub, switch y router](#5-hub-switch-y-router)
6. [Cómo aprende un switch](#6-cómo-aprende-un-switch)
7. [ARP](#7-arp)
8. [Dúplex y acceso al medio](#8-dúplex-y-acceso-al-medio)
9. [Conversión entre binario y decimal](#9-conversión-entre-binario-y-decimal)
10. [Preguntas de repaso](#10-preguntas-de-repaso)

## 1. Medios de transmisión

La **capa física** convierte los bits de una trama en señales y las lleva por un medio. No interpreta su contenido.

| Medio | Señal | Ventajas | Limitaciones |
|---|---|---|---|
| Cobre UTP | Eléctrica | Económico y fácil de instalar | Unos 100 m por tramo y sensible a interferencias |
| Fibra óptica | Luz | Grandes distancias y sin interferencia eléctrica | Mayor costo e instalación más delicada |
| Inalámbrico | Ondas de radio | Movilidad | Medio compartido e interferencia de otros equipos |

- **Atenuación.** La señal pierde fuerza con la distancia.
- **EMI y RFI.** Interferencia de motores, luces o señales de radio.
- **Diafonía.** La señal de un par de hilos afecta a otro cercano. El trenzado la reduce.

Para unir edificios se prefiere la fibra: alcanza más distancia y no conduce electricidad, así que evita problemas entre instalaciones eléctricas distintas.

## 2. Cómo se mide una red

| Medida | Significado |
|---|---|
| Ancho de banda | Capacidad máxima del medio |
| Rendimiento | Bits que realmente se transfieren en un periodo |
| Goodput | Datos útiles, sin contar encabezados ni retransmisiones |
| Latencia | Tiempo que tardan los datos en llegar |

En una carretera, el ancho de banda sería el número de carriles y la latencia, el tiempo del viaje. Agregar carriles no acorta la distancia.

## 3. Capa de enlace de datos

| Subcapa | Función |
|---|---|
| LLC | Indica qué protocolo de red viaja en la trama, como IPv4 o IPv6 |
| MAC | Arma la trama, coloca las direcciones físicas y controla el acceso al medio |

En una **topología en estrella**, todos los equipos se conectan a un switch central. En una **estrella extendida**, varios switches se conectan entre sí.

## 4. La trama Ethernet

| Campo | Tamaño | Función |
|---|---|---|
| MAC de destino | 6 bytes | Quién debe recibir la trama |
| MAC de origen | 6 bytes | Quién la envía |
| Tipo | 2 bytes | Protocolo que transporta, `0x0800` para IPv4 |
| Datos | 46 a 1500 bytes | El paquete |
| FCS | 4 bytes | Detectar errores |

**Encapsular** es colocar el paquete dentro de la trama. La capa de enlace agrega un encabezado, con las direcciones MAC y el tipo, y un tráiler, con el FCS.

Antes de la trama se envía un preámbulo de 8 bytes para sincronizar a los equipos.

El emisor calcula un valor **CRC** con el contenido y lo guarda en **FCS**. El receptor repite el cálculo. Si no coincide, descarta la trama. Ethernet detecta el error, pero no pide que se envíe de nuevo.

`FF:FF:FF:FF:FF:FF` es la dirección de **difusión**: la trama es para todos los equipos de la red local.

## 5. Hub, switch y router

| Dispositivo | Capa | Qué hace con lo que recibe |
|---|---|---|
| Hub | 1 | Repite la señal por todos los demás puertos |
| Switch | 2 | Consulta la MAC de destino y la envía por el puerto correcto |
| Punto de acceso | 2 | Pasa las tramas entre Wi-Fi y Ethernet |
| Router | 3 | Consulta la IP de destino y elige la ruta |

## 6. Cómo aprende un switch

El switch llena su tabla de direcciones MAC observando el tráfico:

1. Lee la **MAC de origen** y la relaciona con el puerto por donde llegó.
2. Busca la **MAC de destino** en su tabla.
3. Si la encuentra, envía la trama solo por ese puerto.
4. Si no la encuentra, o es de difusión, la envía por todos los puertos menos el de llegada.

Las entradas dinámicas caducan si no hay tráfico. En los switches Cisco, el tiempo predeterminado es de 300 segundos.

### Métodos de reenvío

| Método | Cómo funciona | Característica |
|---|---|---|
| Almacenamiento y reenvío | Recibe la trama completa y revisa el FCS | Descarta tramas dañadas |
| Corte: reenvío rápido | Envía en cuanto lee la MAC de destino | Menor latencia, sin revisar errores |
| Corte: libre de fragmentos | Revisa los primeros 64 bytes | Punto intermedio |

Si el puerto de salida está ocupado, el switch guarda las tramas en memoria mientras espera:

| Memoria | Cómo funciona | Consecuencia |
|---|---|---|
| Por puerto | Las tramas esperan en la cola de cada puerto de entrada | Una trama detenida retrasa a las que están detrás |
| Compartida | Todos los puertos usan el mismo espacio | Se aprovecha mejor, porque cada puerto toma lo que necesita |

**Auto-MDIX** detecta si el cable es directo o cruzado y ajusta el puerto.

La práctica está en [Tabla de direcciones MAC](Trabajos/1.%20tabla-de-direcciones-mac/README.md).

## 7. ARP

Una computadora conoce la IP de destino, pero necesita su MAC para armar la trama. **ARP** la averigua:

```mermaid
sequenceDiagram
    participant A as PC-A
    participant B as PC-B
    A->>B: Difusión: ¿quién tiene 192.168.1.2?
    B->>A: Directo: 192.168.1.2 está en mi MAC
    Note over A: Guarda la respuesta en su caché ARP
```

| Tabla | Dónde está | Qué relaciona |
|---|---|---|
| Caché ARP | Computadora o router | IP con MAC |
| Tabla MAC | Switch | MAC con puerto |

Si el destino está en otra red, la computadora pregunta por la MAC de su puerta de enlace.

## 8. Dúplex y acceso al medio

- **Half-duplex.** Se transmite o se recibe, pero no ambas cosas a la vez.
- **Full-duplex.** Se transmite y se recibe al mismo tiempo. No hay colisiones.

| Método | Dónde se usa | Idea principal |
|---|---|---|
| CSMA/CD | Ethernet en half-duplex | Escuchar, transmitir y, si hay colisión, detenerse y esperar un tiempo aleatorio |
| CSMA/CA | Wi-Fi | Esperar antes de transmitir para evitar la colisión |

Las redes actuales con switches trabajan en full-duplex, por lo que CSMA/CD ya casi no interviene.

## 9. Conversión entre binario y decimal

Cada octeto de una dirección IPv4 tiene ocho bits con estos valores:

| 128 | 64 | 32 | 16 | 8 | 4 | 2 | 1 |
|---|---|---|---|---|---|---|---|

**De binario a decimal.** Suma los valores donde hay un 1:

```text
10010010 = 128 + 16 + 2 = 146
```

Si hay más unos que ceros, es más rápido restar a 255 los valores donde hay un 0:

```text
01110111 = 255 - 128 - 8 = 119
```

**De decimal a binario.** Resta los valores posibles de izquierda a derecha:

```text
238 - 128 = 110     1
110 -  64 =  46     1
 46 -  32 =  14     1
 14 <  16           0
 14 -   8 =   6     1
  6 -   4 =   2     1
  2 -   2 =   0     1
  0                 0     238 = 11101110
```

### Ejercicios resueltos

| Binario | Decimal |
|---|---|
| `10010010.01110111.11111111.11000101` | 146.119.255.197 |
| `11110110.00010011.10000001.00110001` | 246.19.129.49 |
| `01111000.11110000.00111011.00000111` | 120.240.59.7 |

| Decimal | Binario |
|---|---|
| 238 | `11101110` |
| 34 | `00100010` |
| 123 | `01111011` |
| 50 | `00110010` |

Un octeto siempre se escribe con ocho cifras. Contarlas al final ayuda a detectar errores.

## 10. Preguntas de repaso

**1. ¿Qué hace un switch si no conoce la MAC de destino?**
Envía la trama por todos los puertos, excepto por el que llegó.

**2. ¿Para qué sirve el campo FCS?**
Para detectar si la trama se dañó durante el envío.

**3. ¿Qué método de reenvío tiene menor latencia?**
El de reenvío rápido, porque solo lee la MAC de destino.

**4. ¿Qué diferencia hay entre la caché ARP y la tabla MAC?**
La primera relaciona IP con MAC y está en los equipos. La segunda relaciona MAC con puertos y está en el switch.

**5. ¿Por qué el rendimiento es menor que el ancho de banda?**
Porque influyen el tráfico, los errores, la latencia y los dispositivos del camino.

## Para profundizar

- [RFC 826: ARP](https://www.rfc-editor.org/rfc/rfc826)
