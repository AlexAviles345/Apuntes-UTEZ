# Unidad 3 — Enrutamiento dinámico con RIP

Con **enrutamiento dinámico**, los routers se cuentan entre sí qué redes conocen y se adaptan cuando algo cambia. RIP es el protocolo más sencillo para entender la idea.

## Tabla de Contenidos

1. [Estático o dinámico](#1-estático-o-dinámico)
2. [Tipos de protocolo](#2-tipos-de-protocolo)
3. [Cómo funciona RIP](#3-cómo-funciona-rip)
4. [RIPv1 y RIPv2](#4-ripv1-y-ripv2)
5. [Configurar RIPv2](#5-configurar-ripv2)
6. [Interfaces pasivas](#6-interfaces-pasivas)
7. [VLSM con RIP](#7-vlsm-con-rip)
8. [Evitar bucles](#8-evitar-bucles)
9. [Combinar RIP con rutas estáticas](#9-combinar-rip-con-rutas-estáticas)
10. [Comprobar el funcionamiento](#10-comprobar-el-funcionamiento)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Ejercicios resueltos](#12-ejercicios-resueltos)
13. [Tipo examen](#13-tipo-examen)
14. [Para profundizar](#14-para-profundizar)

## 1. Estático o dinámico

| Aspecto | Estático | Dinámico |
|---|---|---|
| Configuración | Ruta por ruta | Se declaran las redes propias |
| Cambios en la red | Hay que corregir a mano | Se ajusta solo |
| Uso de recursos | Ninguno | Procesador, memoria y ancho de banda |
| Dónde conviene | Redes pequeñas o con una salida | Redes medianas y grandes |

## 2. Tipos de protocolo

| Tipo | Idea | Ejemplos |
|---|---|---|
| Vector distancia | Conoce la distancia y el vecino, no el mapa completo | RIP, EIGRP |
| Estado de enlace | Cada router construye el mapa de la red | OSPF, IS-IS |
| Vector ruta | Comunica redes de distintas organizaciones | BGP |

RIP, EIGRP, OSPF e IS-IS se usan **dentro** de una organización. BGP se usa **entre** organizaciones.

## 3. Cómo funciona RIP

La **métrica** de RIP es el número de saltos, es decir, cuántos routers hay hasta la red.

| Característica | Valor |
|---|---|
| Distancia administrativa en Cisco | 120 |
| Máximo de saltos | 15; con 16 la red se considera inalcanzable |
| Transporte | UDP, puerto 520 |
| Envío de la tabla completa | Cada 30 segundos |
| Destino en RIPv2 | 224.0.0.9 |

RIP elige el camino con menos saltos aunque sea más lento. No distingue un enlace de 1 Gbps de uno serial.

| Temporizador en Cisco | Valor | Función |
|---|---|---|
| Actualización | 30 s | Enviar la tabla |
| Invalidez | 180 s | Marcar como caída una ruta sin noticias |
| Retención | 180 s | No aceptar rutas peores mientras se estabiliza |
| Eliminación | 240 s | Borrar la ruta de la tabla |

La **convergencia** es el momento en que todos los routers coinciden en sus rutas.

## 4. RIPv1 y RIPv2

| Aspecto | RIPv1 | RIPv2 |
|---|---|---|
| Envía la máscara | No | Sí |
| Admite VLSM y subredes separadas | No | Sí |
| Envío | Difusión, 255.255.255.255 | Multidifusión, 224.0.0.9 |
| Autenticación | No | Sí |

Sin la máscara, RIPv1 no puede distinguir `172.16.1.0/24` de `172.16.4.0/30`.

## 5. Configurar RIPv2

```text
router rip
 version 2
 network 172.16.0.0
 network 192.168.1.0
 no auto-summary
 passive-interface g0/0/0
```

| Comando | Qué hace |
|---|---|
| `version 2` | Envía y recibe solo la versión 2 |
| `network` | Activa RIP en las interfaces de esa red y anuncia sus subredes |
| `no auto-summary` | Anuncia las subredes con su máscara real |
| `passive-interface` | Deja de enviar anuncios por esa interfaz |

**`network` declara redes propias**, no las que se quieren alcanzar. Trabaja con la red de clase: si se escribe `192.168.0.129`, IOS guarda `192.168.0.0`.

Sin `no auto-summary`, un router que une `172.16.1.0/24` con `192.168.2.0/30` anuncia `172.16.0.0/16`. Si otro router hace lo mismo, los demás ven dos caminos hacia la misma red y no saben cuál es el correcto.

## 6. Interfaces pasivas

Una interfaz pasiva no envía anuncios, pero su red **se sigue anunciando** por las demás.

Conviene en toda interfaz que lleve solo a computadoras:

- Ahorra tráfico inútil.
- Evita que cualquiera lea las rutas con Wireshark.

No debe usarse en los enlaces entre routers, porque dejarían de informarse. Como el router pasivo aún escucha, para impedir rutas falsas hace falta también autenticación.

## 7. VLSM con RIP

**VLSM** reparte una red en partes de distinto tamaño. El procedimiento está en la [guía de subredes](../../../01-1er-cuatrimestre/Fundamentos-de-redes/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#3-vlsm). Resumido:

1. Ordenar de mayor a menor cantidad de equipos.
2. Buscar el bloque más pequeño donde quepan, contando la puerta de enlace.
3. Empezar cada red donde terminó la anterior.
4. Dejar `/30` para los enlaces entre routers.

| Hosts | Bits | Bloque | Prefijo |
|---|---|---|---|
| Hasta 126 | 7 | 128 | `/25` |
| Hasta 62 | 6 | 64 | `/26` |
| Hasta 30 | 5 | 32 | `/27` |
| Hasta 14 | 4 | 16 | `/28` |
| 2 | 2 | 4 | `/30` |

Para que RIP anuncie estas subredes necesita la versión 2 y `no auto-summary`.

## 8. Evitar bucles

Cuando una red cae, un router podría creer que su vecino todavía sabe llegar. RIP usa varios mecanismos para impedirlo:

| Mecanismo | Idea |
|---|---|
| Límite de 15 saltos | Un bucle no crece para siempre |
| Horizonte dividido | No anunciar una ruta por donde se aprendió |
| Envenenamiento de ruta | Anunciar la red caída con métrica 16 |
| Actualización inmediata | Avisar del cambio sin esperar 30 segundos |

## 9. Combinar RIP con rutas estáticas

Una ruta estática vale 1 y una de RIP vale 120. Si ambas llevan a la misma red, **gana la estática**, aunque RIP conozca un camino mejor.

| Combinación | Resultado |
|---|---|
| RIP en toda la red | Se adapta a los fallos |
| RIP y una ruta predeterminada hacia Internet | Correcto y habitual |
| RIP y rutas estáticas hacia las mismas redes | La red deja de adaptarse y puede formar bucles |

El último caso aparece analizado en el [proyecto integrador](../Proyecto-integrador/README.md).

Para compartir la ruta predeterminada con los demás routers se usa `default-information originate` dentro de `router rip`.

## 10. Comprobar el funcionamiento

| Comando | Muestra |
|---|---|
| `show ip route rip` | Las rutas aprendidas por RIP |
| `show ip protocols` | Versión, redes, temporizadores e interfaces pasivas |
| `debug ip rip` | Los anuncios en tiempo real; se detiene con `undebug all` |

```text
R    192.168.20.0/24 [120/1] via 10.1.1.1, 00:00:19, Serial0/1/1
```

`R` es RIP, `120` la distancia administrativa, `1` los saltos y `00:00:19` el tiempo desde el último anuncio. Si ese tiempo supera con claridad los 30 segundos, faltan anuncios.

## 11. Preguntas de repaso

**¿Qué mide la métrica de RIP?**
Los routers que hay que cruzar.

**¿Por qué RIP no sirve en redes muy grandes?**
Porque admite 15 saltos como máximo, tarda en converger y envía su tabla completa cada 30 segundos.

**¿Una interfaz pasiva deja de anunciar su red?**
No. Deja de enviar anuncios **por** ella; los demás routers siguen recibiendo su red.

**¿Dónde se usa `no auto-summary`?**
En todos los routers cuyas subredes estén separadas por otras redes.

## 12. Ejercicios resueltos

**1. Un router tiene `10.1.1.1/30`, `192.168.10.1/24` y `192.168.11.1/24`. Escribe su configuración de RIP.**

```text
router rip
 version 2
 network 10.0.0.0
 network 192.168.10.0
 network 192.168.11.0
 no auto-summary
 passive-interface g0/0/0
 passive-interface g0/0/1
```

**2. Divide `192.168.0.0/24` para 120 equipos, 20 equipos y un enlace.**
`192.168.0.0/25`, `192.168.0.128/27` y `192.168.0.160/30`.

**3. Una ruta aparece como `[120/3]`. ¿Qué significa?**
La aprendió RIP y hay tres saltos hasta la red.

## 13. Tipo examen

Tres routers usan RIPv2 y todos se comunican. Al desconectar un enlace, la red tarda en recuperarse. En otro caso, con rutas estáticas además de RIP, nunca se recupera.

1. ¿Por qué tarda en el primer caso?
2. ¿Por qué no se recupera en el segundo?
3. ¿Cómo se corrige?

<details>
<summary>Respuesta</summary>

1. RIP depende de anuncios y temporizadores para cambiar de camino.
2. Las rutas estáticas tienen prioridad y siguen apuntando al camino anterior.
3. Eliminar las estáticas que repiten redes de RIP, o darles una distancia mayor que 120 para que solo sean respaldo.

</details>

## 14. Para profundizar

- [RIP versión 2, RFC 2453](https://www.rfc-editor.org/rfc/rfc2453)
- [RIP versión 1, RFC 1058](https://www.rfc-editor.org/rfc/rfc1058)
- [Configurar RIP, Cisco](https://www.cisco.com/c/en/us/td/docs/ios-xml/ios/iproute_rip/configuration/xe-16-12/irr-xe-16-12-book/irr-cfg-info-prot.html)
- [Direcciones privadas, RFC 1918](https://www.rfc-editor.org/rfc/rfc1918)

[Volver a la materia](../README.md)
