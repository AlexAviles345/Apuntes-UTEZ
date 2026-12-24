# Unidad 4 — Direccionamiento IP, subredes, transporte y aplicación

Las direcciones MAC funcionan dentro de una red local. Para llegar más lejos hacen falta direcciones IP, routers y rutas. Esta guía explica cómo se organizan esas direcciones, qué hacen TCP y UDP, y qué protocolos usan las aplicaciones para abrir una página o enviar un correo.

## Tabla de Contenidos

1. [Partes de una dirección IPv4](#1-partes-de-una-dirección-ipv4)
2. [Subredes del mismo tamaño](#2-subredes-del-mismo-tamaño)
3. [VLSM](#3-vlsm)
4. [Cómo viaja un paquete entre redes](#4-cómo-viaja-un-paquete-entre-redes)
5. [Enrutamiento estático](#5-enrutamiento-estático)
6. [IPv6](#6-ipv6)
7. [TCP y UDP](#7-tcp-y-udp)
8. [Protocolos de aplicación](#8-protocolos-de-aplicación)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Preguntas tipo examen resueltas](#10-preguntas-tipo-examen-resueltas)

## 1. Partes de una dirección IPv4

Una dirección IPv4 tiene 32 bits. La máscara indica cuáles identifican a la red y cuáles al host:

```text
Dirección   192.168.0.10     11000000.10101000.00000000.00001010
Máscara     255.255.255.0    11111111.11111111.11111111.00000000
                             └────────── red ─────────┘└ host ─┘
```

El prefijo `/24` es otra forma de escribir la máscara: indica cuántos bits están en 1.

| Dirección | Bits de host | En 192.168.0.0/24 |
|---|---|---|
| De red | Todos en 0 | 192.168.0.0 |
| Primer host | | 192.168.0.1 |
| Último host | | 192.168.0.254 |
| De difusión | Todos en 1 | 192.168.0.255 |

La dirección de red y la de difusión no se asignan a los equipos. Por eso:

```text
hosts utilizables = 2^(bits de host) - 2
```

## 2. Subredes del mismo tamaño

Dividir una red reduce el tráfico de difusión y permite separar áreas. Para crear subredes, la red toma prestados bits del host:

```text
subredes = 2^(bits prestados)
```

A partir de un `/24`:

| Prefijo | Máscara | Subredes | Hosts por subred | Salto |
|---|---|---|---|---|
| `/25` | 255.255.255.128 | 2 | 126 | 128 |
| `/26` | 255.255.255.192 | 4 | 62 | 64 |
| `/27` | 255.255.255.224 | 8 | 30 | 32 |
| `/28` | 255.255.255.240 | 16 | 14 | 16 |
| `/29` | 255.255.255.248 | 32 | 6 | 8 |
| `/30` | 255.255.255.252 | 64 | 2 | 4 |

El **salto** es la distancia entre una subred y la siguiente. Se obtiene con 256 menos el último valor de la máscara. Con `/26` es `256 - 192 = 64`, así que las subredes empiezan en 0, 64, 128 y 192.

Hay un caso completo en [Subredes de IPv4](Trabajos/2.%20subredes-ipv4/README.md).

## 3. VLSM

Con subredes iguales, un área de 6 equipos ocupa lo mismo que una de 50. **VLSM** permite usar una máscara distinta en cada una.

1. Ordena las áreas de mayor a menor número de hosts.
2. Para cada una, elige el menor bloque donde quepan: `2^n - 2 ≥ hosts`.
3. Asigna los bloques uno después de otro.

| Hosts | Cálculo | Bloque | Prefijo |
|---|---|---|---|
| 50 | 2⁶ − 2 = 62 | 64 | `/26` |
| 20 | 2⁵ − 2 = 30 | 32 | `/27` |
| 10 | 2⁴ − 2 = 14 | 16 | `/28` |

Empezar por la más grande evita que las subredes se encimen. La puerta de enlace también ocupa una dirección, así que conviene contarla y dejar margen para crecer.

Hay ejemplos en [VLSM](Trabajos/3.%20vlsm/README.md) y en el [proyecto integrador](../Proyecto-integrador/README.md).

## 4. Cómo viaja un paquete entre redes

Un equipo compara la IP de destino con su propia red. Si pertenece a ella, entrega la trama directamente. Si no, la envía a su puerta de enlace.

```mermaid
flowchart LR
    A["PC-A<br/>172.16.31.5"] --> S["Switch"] --> R["Router"] --> B["PC-B<br/>10.10.10.2"]
```

| Tramo | MAC de origen | MAC de destino | IP de origen | IP de destino |
|---|---|---|---|---|
| PC-A al router | PC-A | Router, lado A | 172.16.31.5 | 10.10.10.2 |
| Router a PC-B | Router, lado B | PC-B | 172.16.31.5 | 10.10.10.2 |

**Las IP se mantienen de extremo a extremo y las MAC cambian en cada router.** La IP es como el destino de un viaje, y la MAC, la siguiente parada. La excepción es NAT, que sustituye la IP privada al salir a Internet.

La práctica está en [Direcciones MAC e IP](Trabajos/1.%20direcciones-mac-e-ip/README.md).

## 5. Enrutamiento estático

Un router conoce las redes conectadas a sus interfaces. Para las demás necesita una ruta:

```text
Router(config)# ip route <red de destino> <máscara> <siguiente salto>
```

La ruta debe existir en ambos sentidos. Si solo se configura la ida, el destino recibe el paquete, pero su respuesta no encuentra el camino de regreso.

| Tipo | Ventaja | Limitación |
|---|---|---|
| Estático | Sencillo y predecible | Se cambia a mano si algo falla |
| Dinámico | Los routers intercambian rutas y se adaptan | Requiere más configuración y recursos |

`show ip route` muestra la tabla de rutas. `C` significa conectada y `S`, estática.

## 6. IPv6

IPv4 tiene unos 4,300 millones de direcciones y ya no alcanzan. IPv6 usa 128 bits, escritos en ocho grupos hexadecimales:

```text
2001:0db8:0001:0001:0000:0000:0000:0001
```

Se abrevia con dos reglas:

1. Se quitan los ceros a la izquierda de cada grupo.
2. Una sola vez, `::` sustituye una secuencia de grupos en cero.

```text
2001:db8:1:1::1
```

`::` no se repite, porque sería imposible saber cuántos grupos representa cada uno.

| Tipo | Prefijo | Uso |
|---|---|---|
| Global unicast | `2000::/3` | Comunicación en Internet |
| Enlace local | `fe80::/10` | Solo dentro del mismo enlace |
| Documentación | `2001:db8::/32` | Ejemplos y prácticas |
| Multicast | `ff00::/8` | Un grupo de equipos |

Una red local usa normalmente `/64`: la mitad identifica a la red y la otra mitad a la interfaz. IPv6 no tiene direcciones de difusión.

Cada interfaz tiene una dirección de enlace local, que suele usarse como puerta de enlace. La misma, por ejemplo `fe80::1`, puede repetirse en varias interfaces de un router, porque cada una pertenece a un enlace distinto.

La práctica está en [Direccionamiento IPv6](Trabajos/4.%20direccionamiento-ipv6/README.md).

## 7. TCP y UDP

La IP lleva los datos hasta el equipo. El **puerto** indica a qué aplicación entregarlos. Gracias a los puertos, varias aplicaciones usan la red al mismo tiempo. Eso se llama **multiplexación**.

| | TCP | UDP |
|---|---|---|
| Conexión previa | Sí | No |
| Confirma la entrega | Sí, y reenvía lo que se pierde | No |
| Ordena los datos | Sí | No |
| Encabezado | 20 bytes como mínimo | 8 bytes |
| Se usa en | Web, correo, archivos | DNS, videollamadas, juegos |

### Establecer una conexión TCP

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor
    C->>S: SYN
    S->>C: SYN, ACK
    C->>S: ACK
    Note over C,S: Conexión establecida
```

| Indicador | Significado |
|---|---|
| SYN | Iniciar una conexión |
| ACK | Confirmar lo recibido |
| PSH | Entregar los datos sin esperar más |
| FIN | Terminar de forma ordenada |
| RST | Cortar la conexión |

### Puertos conocidos

| Puerto | Protocolo | Transporte | Uso |
|---|---|---|---|
| 21 | FTP | TCP | Control de transferencia de archivos |
| 22 | SSH | TCP | Acceso remoto cifrado |
| 25 | SMTP | TCP | Envío de correo entre servidores |
| 53 | DNS | UDP y TCP | Traducir nombres a direcciones |
| 67 y 68 | DHCP | UDP | Asignar direcciones |
| 80 | HTTP | TCP | Páginas web sin cifrar |
| 110 | POP3 | TCP | Recepción de correo |
| 143 | IMAP | TCP | Lectura y sincronización de correo |
| 443 | HTTPS | TCP y UDP | Páginas web cifradas |

El cliente usa un puerto temporal, elegido por el sistema, y el servidor uno conocido. En la respuesta, origen y destino se intercambian.

La práctica está en [TCP y UDP](Trabajos/5.%20tcp-y-udp/README.md).

## 8. Protocolos de aplicación

Al abrir una página intervienen varios protocolos, uno después de otro:

```mermaid
sequenceDiagram
    participant C as Computadora
    participant H as Servidor DHCP
    participant D as Servidor DNS
    participant W as Servidor web
    C->>H: ¿Qué dirección puedo usar?
    H->>C: IP, máscara, puerta de enlace y DNS
    C->>D: ¿Qué IP tiene example.com?
    D->>C: La dirección del sitio
    C->>W: GET / por HTTPS
    W->>C: 200 OK y la página
```

### DHCP: obtener una dirección

Entrega la configuración de red de forma automática. Usa UDP: el servidor escucha en el puerto 67 y el cliente en el 68.

| Paso | Mensaje | Quién lo envía | Significado |
|---|---|---|---|
| 1 | Discover | Cliente, por difusión | ¿Hay algún servidor? |
| 2 | Offer | Servidor | Te ofrezco esta dirección |
| 3 | Request | Cliente, por difusión | Acepto esa oferta |
| 4 | Acknowledge | Servidor | Confirmada, durante este tiempo |

La dirección es un **préstamo**. El cliente intenta renovarlo a la mitad del plazo.

> Si nadie responde, Windows se asigna una dirección `169.254.x.x`. Permite hablar con equipos de la misma red local, pero no salir a Internet. Verla indica un problema de DHCP o de conexión con el servidor.

Los servidores, impresoras y routers suelen llevar una dirección **fija**, para que los demás siempre los encuentren.

### DNS: traducir nombres

Las personas recuerdan `example.com`; los equipos necesitan una IP. Si la respuesta no está en la memoria del equipo, la consulta avanza por pasos:

1. La computadora pregunta a su servidor DNS.
2. Ese servidor consulta a un servidor **raíz**, que indica quién administra `.com`.
3. El servidor de `.com` indica quién administra `example.com`.
4. El servidor de `example.com`, que es el **autorizado**, da la dirección.
5. La respuesta se guarda un tiempo, llamado **TTL**, para no repetir la búsqueda.

| Registro | Qué contiene |
|---|---|
| A | Dirección IPv4 |
| AAAA | Dirección IPv6 |
| CNAME | Alias de otro nombre |
| MX | Servidor que recibe el correo |
| NS | Servidores autorizados del dominio |

```text
nslookup example.com
nslookup -type=mx gmail.com
```

### HTTP y HTTPS: pedir una página

El cliente envía una **petición** y el servidor devuelve una **respuesta** con un código.

| Método | Uso |
|---|---|
| GET | Obtener un recurso |
| POST | Enviar datos para que se procesen |
| PUT | Crear o sustituir un recurso |
| DELETE | Eliminar un recurso |

| Código | Significado | Ejemplo |
|---|---|---|
| 2xx | Correcto | 200 OK |
| 3xx | Redirección | 301 Movido de forma permanente |
| 4xx | Error en la petición | 403 Prohibido, 404 No encontrado |
| 5xx | Error del servidor | 500 Error interno, 503 No disponible |

`curl -I` muestra solo los encabezados. Dos respuestas reales, resumidas:

```text
$ curl -I http://github.com
HTTP/1.1 301 Moved Permanently
Location: https://github.com/

$ curl -I https://example.com/no-existe
HTTP/1.1 404 Not Found
```

**HTTPS** es HTTP protegido con **TLS**. Cifra los datos y comprueba, con un certificado, que el servidor corresponde al dominio.

> El candado no garantiza que el sitio sea honesto. Una página falsa también puede usar HTTPS. Hay que revisar el dominio.

### Correo y archivos

| Tarea | Protocolo | Diferencia |
|---|---|---|
| Enviar correo | SMTP | También lo usan los servidores entre sí |
| Leer correo | IMAP | Los mensajes quedan en el servidor y se sincronizan |
| Descargar correo | POP3 | Suele guardarlos en un solo equipo |
| Transferir archivos | FTP | Sin cifrar, incluida la contraseña |
| Transferir con cifrado | SFTP | Usa SSH, en el puerto 22 |
| Compartir en red local | SMB | Carpetas e impresoras de Windows |

### ¿Falla la red o el DNS?

1. `ping 127.0.0.1` comprueba el propio equipo.
2. `ping` a la puerta de enlace comprueba la red local.
3. `ping 1.1.1.1` comprueba la salida a Internet.
4. `nslookup example.com` comprueba el DNS.

Si funcionan los tres primeros y falla el cuarto, hay conexión y el problema es el **DNS**. Algunos equipos bloquean `ping`, así que la falta de respuesta no siempre es una falla.

## 9. Preguntas de repaso

**1. ¿Cuántos hosts utilizables tiene un `/27`?**
30. Quedan 5 bits de host: 2⁵ − 2.

**2. ¿`192.168.0.64/26` se puede asignar a una computadora?**
No. Es la dirección de red. La primera utilizable es 192.168.0.65.

**3. ¿Qué dirección cambia al pasar por un router?**
La MAC de origen y la de destino. Las IP se conservan, salvo que haya NAT.

**4. ¿Por qué VLSM empieza por la subred más grande?**
Para que los bloques queden alineados y no se encimen.

**5. ¿Cómo se abrevia `2001:0db8:0000:0000:0000:0000:0000:0010`?**
`2001:db8::10`.

**6. ¿Por qué una videollamada suele usar UDP?**
Porque es preferible perder un instante de imagen que detenerse a esperar un dato atrasado.

## 10. Preguntas tipo examen resueltas

Intenta responder antes de abrir la explicación.

**1. Una computadora tiene la dirección `169.254.18.7` y no abre páginas. ¿Cuál es la causa más probable?**

- a) No recibió respuesta de un servidor DHCP
- b) El DNS está mal escrito
- c) El sitio está fuera de servicio
- d) Su dirección es pública

<details>
<summary>Respuesta y explicación</summary>

**a) No recibió respuesta de un servidor DHCP**

1. `169.254.x.x` es la dirección que el equipo se asigna cuando nadie le da una.
2. Eso ocurre **antes** de usar DNS o abrir un sitio, así que b) y c) se descartan.
3. No es pública: solo funciona en la red local.

Se revisa el cable o el Wi-Fi y después se pide otra dirección con `ipconfig /renew`.

</details>

**2. ¿En qué orden se intercambian los mensajes de DHCP?**

- a) Request, Offer, Discover, Acknowledge
- b) Discover, Request, Offer, Acknowledge
- c) Discover, Offer, Request, Acknowledge
- d) Offer, Discover, Acknowledge, Request

<details>
<summary>Respuesta y explicación</summary>

**c) Discover, Offer, Request, Acknowledge**

1. El cliente no conoce al servidor: primero **busca**.
2. El servidor **ofrece** una dirección.
3. El cliente la **pide**. Lo hace por difusión para que otros servidores sepan cuál eligió.
4. El servidor **confirma**.

Las iniciales forman **DORA**.

</details>

**3. `ping 1.1.1.1` responde, pero ninguna página abre por su nombre. ¿Qué se revisa?**

- a) El cable de red
- b) La puerta de enlace
- c) El servidor DNS configurado
- d) La dirección MAC

<details>
<summary>Respuesta y explicación</summary>

**c) El servidor DNS configurado**

1. Si responde una IP de Internet, funcionan el cable, la dirección y la puerta de enlace.
2. Solo falla cuando se usa un **nombre**.
3. Quien traduce nombres es el DNS. Se confirma con `nslookup`.

</details>

**4. Un sitio devuelve 503. ¿Dónde está el problema?**

- a) En la dirección que escribió la persona
- b) En el servidor
- c) En los permisos de la persona
- d) No hay problema

<details>
<summary>Respuesta y explicación</summary>

**b) En el servidor**

1. Mira la primera cifra: **5** corresponde al servidor.
2. 503 indica que no puede atender por ahora, por saturación o mantenimiento.
3. Una dirección incorrecta daría 404, la falta de permiso 403 y una respuesta correcta 200.

</details>

**5. ¿Qué registro de DNS se consulta para entregar un correo a `ana@example.com`?**

- a) A
- b) CNAME
- c) AAAA
- d) MX

<details>
<summary>Respuesta y explicación</summary>

**d) MX**

1. El servidor de origen toma el dominio, `example.com`.
2. Pregunta por **MX**, que indica qué servidor recibe el correo.
3. Después busca la IP de ese servidor con un registro A o AAAA.
4. Le entrega el mensaje por SMTP.

</details>

**6. Una persona lee su correo en el teléfono y en la computadora, y quiere ver lo mismo en ambos. ¿Qué protocolo configura para recibirlo?**

- a) SMTP
- b) POP3
- c) IMAP
- d) FTP

<details>
<summary>Respuesta y explicación</summary>

**c) IMAP**

1. Se trata de **recibir**, así que SMTP no corresponde.
2. Quiere **sincronizar** dos dispositivos. IMAP conserva los mensajes y su estado en el servidor.
3. POP3 suele descargarlos a un solo equipo. FTP transfiere archivos.

</details>

## Para profundizar

- [RFC 4632: prefijos y CIDR](https://www.rfc-editor.org/rfc/rfc4632)
- [RFC 4291: arquitectura de direcciones IPv6](https://www.rfc-editor.org/rfc/rfc4291)
- [RFC 2131: DHCP](https://www.rfc-editor.org/rfc/rfc2131), [RFC 1034: DNS](https://www.rfc-editor.org/rfc/rfc1034) y [RFC 9110: HTTP](https://www.rfc-editor.org/rfc/rfc9110)
- [RFC 9293: TCP](https://www.rfc-editor.org/rfc/rfc9293) y [RFC 768: UDP](https://www.rfc-editor.org/rfc/rfc768)
