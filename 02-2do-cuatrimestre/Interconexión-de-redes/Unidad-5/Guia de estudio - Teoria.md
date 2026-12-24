# Unidad 5 — Listas de control de acceso

Una **ACL** es una lista de reglas que decide qué paquetes pasan por un router y cuáles se descartan.

## Tabla de Contenidos

1. [Para qué sirve una ACL](#1-para-qué-sirve-una-acl)
2. [Cómo se procesa](#2-cómo-se-procesa)
3. [Estándar y extendida](#3-estándar-y-extendida)
4. [Máscara comodín](#4-máscara-comodín)
5. [ACL numerada](#5-acl-numerada)
6. [ACL con nombre](#6-acl-con-nombre)
7. [Dónde colocar una ACL](#7-dónde-colocar-una-acl)
8. [Las respuestas también cuentan](#8-las-respuestas-también-cuentan)
9. [ACL extendida](#9-acl-extendida)
10. [Proteger el acceso remoto](#10-proteger-el-acceso-remoto)
11. [Modificar y borrar](#11-modificar-y-borrar)
12. [Comprobar el funcionamiento](#12-comprobar-el-funcionamiento)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Tipo examen](#15-tipo-examen)
16. [Para profundizar](#16-para-profundizar)

## 1. Para qué sirve una ACL

- Impedir que ciertos equipos lleguen a un servidor.
- Limitar quién puede administrar un router.
- Seleccionar tráfico para otras funciones, como NAT o calidad de servicio.

Crear la lista no basta: hay que **aplicarla** a una interfaz.

## 2. Cómo se procesa

```mermaid
flowchart TD
    P["Llega un paquete"] --> A{"¿Coincide con<br/>la regla 1?"}
    A -->|Sí| X["Aplica permit o deny<br/>y termina"]
    A -->|No| B{"¿Coincide con<br/>la regla 2?"}
    B -->|Sí| X
    B -->|No| C["Denegación implícita:<br/>se descarta"]
```

1. Las reglas se leen **de arriba abajo**.
2. La primera que coincide decide. Las siguientes ya no se revisan.
3. Al final hay un `deny any` **invisible**.

Una lista que solo tiene reglas `deny` bloquea todo. Hace falta al menos un `permit`.

El orden importa: lo específico va antes que lo general.

| Incorrecto | Correcto |
|---|---|
| `permit any` y después `deny host 10.0.0.5` | `deny host 10.0.0.5` y después `permit any` |

## 3. Estándar y extendida

| Aspecto | Estándar | Extendida |
|---|---|---|
| Revisa | Solo la dirección de origen | Origen, destino, protocolo y puertos |
| Números | 1 a 99 y 1300 a 1999 | 100 a 199 y 2000 a 2699 |
| Colocación | Cerca del destino | Cerca del origen |
| Ejemplo | Bloquear a un equipo | Bloquear solo su acceso web |

## 4. Máscara comodín

Indica qué bits deben coincidir: **0** se revisa y **1** se ignora. Es la máscara de red al revés.

Para calcularla se resta la máscara a `255.255.255.255`:

```text
  255.255.255.255
- 255.255.255.224
-----------------
    0.  0.  0. 31
```

| Se quiere | Comodín | Forma corta |
|---|---|---|
| Un equipo | 0.0.0.0 | `host 192.168.10.10` |
| Una red `/24` | 0.0.0.255 | — |
| Una red `/26` | 0.0.0.63 | — |
| Una red `/30` | 0.0.0.3 | — |
| Cualquiera | 255.255.255.255 | `any` |

## 5. ACL numerada

```text
access-list 10 remark Bloquea a PC1
access-list 10 deny host 192.168.11.10
access-list 10 permit any
!
interface g0/0/0
 ip access-group 10 out
```

Si se omite el comodín, se toma `0.0.0.0`, es decir, un solo equipo.

## 6. ACL con nombre

```text
ip access-list standard bloqueo_FTP
 remark La red de ventas no usa FTP
 deny 192.168.20.0 0.0.0.255
 permit any
!
interface g0/0/1
 ip access-group bloqueo_FTP out
```

Se crea en un modo propio y permite editar regla por regla. Los nombres distinguen mayúsculas: `Bloqueo_ftp` y `bloqueo_FTP` son listas diferentes.

## 7. Dónde colocar una ACL

| Sentido | Se revisa |
|---|---|
| `in` | Al entrar al router, antes de buscar la ruta |
| `out` | Al salir, después de decidir la ruta |

**El sentido se mira desde el router**, no desde la computadora.

```mermaid
flowchart LR
    A["PC1"] --- R1["R1"] --- R2["R2"] --- S["Servidor"]
    R1 -.- E["Extendida:<br/>aquí, cerca del origen"]
    R2 -.- T["Estándar:<br/>aquí, cerca del destino"]
```

- La **estándar** no conoce el destino. Junto al origen, bloquearía al equipo hacia todas partes.
- La **extendida** sí lo conoce. Junto al origen, evita que el paquete cruce la red para nada.

Solo se admite una ACL IPv4 por interfaz y sentido.

Un router no filtra con sus listas de salida los paquetes que él mismo genera. Un `ping` desde el router puede funcionar aunque el de la computadora falle.

## 8. Las respuestas también cuentan

Una ACL no recuerda conexiones: revisa cada paquete por separado.

Ejemplo: se bloquea el origen `192.168.20.254`, un servidor, hacia `192.168.30.0`.

| Conexión | Qué pasa |
|---|---|
| El servidor inicia hacia la red 30 | Bloqueada, como se quería |
| Un equipo de la red 30 consulta al servidor | La pregunta llega, pero la respuesta se bloquea |

Para permitir solo respuestas de conexiones TCP ya iniciadas existe `established` en las listas extendidas. Un firewall con estado lo resuelve de forma completa.

## 9. ACL extendida

```text
ip access-list extended solo_web
 permit tcp 192.168.20.0 0.0.0.255 host 192.168.200.100 eq 80
 permit tcp 192.168.20.0 0.0.0.255 host 192.168.200.100 eq 443
 deny ip any host 192.168.200.100
 permit ip any any
```

El orden de cada regla es: acción, protocolo, origen, destino y puerto.

| Servicio | Protocolo y puerto |
|---|---|
| FTP | TCP 20 y 21 |
| SSH | TCP 22 |
| Telnet | TCP 23 |
| DNS | UDP y TCP 53 |
| HTTP y HTTPS | TCP 80 y 443 |

## 10. Proteger el acceso remoto

```text
ip access-list standard administradores
 permit 192.168.99.0 0.0.0.255
line vty 0 4
 access-class administradores in
 transport input ssh
```

En las líneas VTY se usa `access-class`, no `ip access-group`.

## 11. Modificar y borrar

Las reglas se numeran de 10 en 10 para poder insertar otras en medio:

```text
ip access-list standard bloqueo_web
 no 10
 15 deny host 192.168.10.20
```

| Tarea | Comando |
|---|---|
| Quitar la ACL de la interfaz | `no ip access-group 10 out` |
| Borrar la lista | `no access-list 10` |

Primero se quita de la interfaz y después se borra. En una lista numerada, `no access-list 10 deny …` **borra la lista entera**, no solo esa regla.

## 12. Comprobar el funcionamiento

| Comando | Muestra |
|---|---|
| `show access-lists` | Las reglas y cuántos paquetes coincidieron |
| `show ip interface g0/0/0` | Qué lista está aplicada y en qué sentido |
| `clear access-list counters` | Pone los contadores en cero |

Una buena prueba revisa **lo que debe fallar y lo que debe seguir funcionando**.

## 13. Preguntas de repaso

**¿Qué pasa con un paquete que no coincide con ninguna regla?**
Se descarta por la denegación implícita.

**¿Por qué una ACL estándar se coloca cerca del destino?**
Porque solo revisa el origen y, en otro lugar, bloquearía demasiado.

**¿Qué ocurre si se crea la lista y no se aplica?**
Nada. No filtra hasta usar `ip access-group` o `access-class`.

**¿Cuál es el comodín de `255.255.255.240`?**
`0.0.0.15`.

## 14. Ejercicios resueltos

**1. Bloquea la red `192.168.35.0/24` hacia Finanzas, en la interfaz G0/0/1.**

```text
access-list 20 deny 192.168.35.0 0.0.0.255
access-list 20 permit any
interface g0/0/1
 ip access-group 20 out
```

**2. Una lista tiene solo `deny host 10.0.0.5`. ¿Qué bloquea?**
Todo. Al no haber ningún `permit`, los demás paquetes caen en la denegación implícita.

**3. Permite solo a `192.168.10.0/26`.**

```text
access-list 5 permit 192.168.10.0 0.0.0.63
```

No hace falta escribir `deny any`.

## 15. Tipo examen

La red `192.168.20.0/24` no debe usar el servidor FTP `192.168.100.100`, pero sí el resto de los servicios de ese servidor.

1. ¿Sirve una lista estándar? ¿Por qué?
2. Escribe la lista adecuada.
3. ¿En qué router y sentido se aplica?

<details>
<summary>Respuesta</summary>

1. No. Bloquearía todos los servicios, porque no distingue puertos.
2. La lista:

```text
ip access-list extended sin_ftp
 deny tcp 192.168.20.0 0.0.0.255 host 192.168.100.100 range 20 21
 permit ip any any
```

3. En el router de la red `192.168.20.0`, en la interfaz de esa red y con sentido `in`, porque es una lista extendida.

</details>

## 16. Para profundizar

- [Configurar listas de acceso, Cisco](https://www.cisco.com/c/en/us/support/docs/security/ios-firewall/23602-confaccesslists.html)
- [Ejemplos de ACL de uso común, Cisco](https://www.cisco.com/c/en/us/support/docs/ip/access-lists/26448-ACLsamples.html)

[Volver a la materia](../README.md)
