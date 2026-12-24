# Unidad 1 — Sistemas operativos y licencias

Qué distingue a Linux, Windows, macOS y BSD, qué permite cada licencia y cómo leer los requisitos de instalación.

## Tabla de Contenidos

1. [Qué hace un sistema operativo](#1-qué-hace-un-sistema-operativo)
2. [De Unix a Linux](#2-de-unix-a-linux)
3. [Distribuciones de Linux](#3-distribuciones-de-linux)
4. [Comparar sistemas operativos](#4-comparar-sistemas-operativos)
5. [Software libre y código abierto](#5-software-libre-y-código-abierto)
6. [Copyleft y tipos de licencia](#6-copyleft-y-tipos-de-licencia)
7. [Licencias Creative Commons](#7-licencias-creative-commons)
8. [Ganar dinero con código abierto](#8-ganar-dinero-con-código-abierto)
9. [Requisitos de instalación](#9-requisitos-de-instalación)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Para profundizar](#11-para-profundizar)

---

## 1. Qué hace un sistema operativo

Es el programa que administra el equipo y permite que los demás programas funcionen.

| Parte | Función |
|---|---|
| **Kernel** (núcleo) | Reparte el procesador, la memoria y los dispositivos |
| **Shell** (intérprete) | Recibe los comandos y los ejecuta |
| **Entorno gráfico** | Ventanas, iconos y menús |
| **Aplicaciones** | Lo que usa la persona |

```mermaid
flowchart TD
    A["Persona"] --> B["Aplicaciones, shell y entorno gráfico"]
    B --> C["Kernel"]
    C --> D["Procesador, memoria, discos y red"]
```

Los conceptos generales están en la [guía de Fundamentos de TI](../../../01-1er-cuatrimestre/Fundamentos-de-TI/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

---

## 2. De Unix a Linux

| Sistema | Origen | Relación con Unix |
|---|---|---|
| **Unix** | Laboratorios Bell, 1969 | Es el original |
| **BSD** | Universidad de California en Berkeley | Desciende del código de Unix |
| **macOS** | Apple | Parte de su base viene de BSD. Está certificado como UNIX |
| **Linux** | Linus Torvalds, 1991 | **Tipo Unix**: se comporta igual, pero su código se escribió desde cero |
| **Windows** | Microsoft | Ninguna. Desde Windows XP, todas las versiones usan el núcleo NT |

> Linux es solo el **kernel**. El sistema completo combina ese kernel con herramientas de otros proyectos, sobre todo de GNU.

---

## 3. Distribuciones de Linux

Una **distribución** reúne el kernel, las herramientas, un instalador y un gestor de paquetes.

| Familia | Ejemplos | Paquetes | Instalar con |
|---|---|---|---|
| **Debian** | Debian, Ubuntu, Linux Mint | `.deb` | `apt` |
| **Red Hat** | RHEL, Fedora, AlmaLinux, Rocky Linux | `.rpm` | `dnf` (antes `yum`) |

CentOS Linux era la copia gratuita de RHEL. CentOS 8 terminó el **31 de diciembre de 2021** y ya no recibe correcciones de seguridad. Hoy ocupan su lugar AlmaLinux y Rocky Linux. CentOS Stream sigue activo, pero recibe los cambios antes que RHEL.

---

## 4. Comparar sistemas operativos

| | Linux | Windows | macOS | BSD |
|---|---|---|---|---|
| Código | Abierto | Cerrado | Cerrado, con base abierta | Abierto |
| Costo | Normalmente gratis | De pago | Incluido con el equipo | Gratis |
| Equipos | Casi cualquiera | PC | Solo Apple | PC y servidores |
| Fuerte en | Servidores, nube, supercomputadoras | Oficina y videojuegos | Diseño y desarrollo para Apple | Redes y servidores |
| Límite principal | Algunos programas comerciales no existen | Es el más atacado | Precio y poca libertad de equipo | Menos compatibilidad |

Para comparar sin caer en opiniones:

- Usa datos que se puedan comprobar: licencia, equipos compatibles, tiempo de soporte.
- Evita «el mejor» o «el preferido». Di **para qué** es mejor.
- Indica la **versión** y la **fecha**. Lo que hoy es cierto puede cambiar.

---

## 5. Software libre y código abierto

| | Software libre | Código abierto |
|---|---|---|
| Organización | **FSF**, fundada en 1985 por Richard Stallman | **OSI**, fundada en 1998 por Bruce Perens y Eric Raymond |
| Idea central | La **libertad** del usuario: usar, estudiar, compartir y modificar | Un **método** práctico para crear mejor software |
| Licencias | Creó las suyas: GPL y LGPL | No escribe licencias. Aprueba las que cumplen su definición |

En la práctica, casi todas las licencias aprobadas por una también las acepta la otra. Por eso se usa **FLOSS** (*Free/Libre and Open Source Software*) para nombrar ambas.

> **Libre no significa gratis.** *Free* en inglés tiene los dos sentidos. El software libre se puede vender. Lo que no se puede es quitarle esas libertades a quien lo recibe.

---

## 6. Copyleft y tipos de licencia

**Copyleft** es la condición de que, si distribuyes el programa o una versión modificada, debes hacerlo **con la misma licencia**. Así los cambios también quedan libres.

| Tipo | Ejemplo | Si distribuyes una versión modificada |
|---|---|---|
| **Con copyleft** | GPL | Debes entregar el código con la misma licencia |
| **Copyleft débil** | LGPL | Solo aplica a la biblioteca, no al programa que la usa |
| **Permisiva** | MIT, BSD, Apache 2.0 | Puedes cerrarlo. Debes conservar el aviso de autoría |
| **Propietaria** | Windows, con su contrato **EULA** | No puedes: ni ver el código ni redistribuirlo |

El kernel de Linux usa la **GPL versión 2**. Quien lo distribuye modificado debe ofrecer su código. Si solo lo modifica para uso propio, no está obligado.

La licencia no quita la autoría. Quien creó el programa sigue siendo dueño de sus derechos.

---

## 7. Licencias Creative Commons

Sirven para textos, imágenes, música y otros contenidos. No se recomiendan para programas.

| Licencia | Usarlo | Modificarlo | Uso comercial | Condición extra |
|---|---|---|---|---|
| **CC0** | Sí | Sí | Sí | Ninguna |
| **BY** | Sí | Sí | Sí | Dar crédito |
| **BY-SA** | Sí | Sí | Sí | Crédito y misma licencia |
| **BY-ND** | Sí | No | Sí | Crédito |
| **BY-NC** | Sí | Sí | No | Crédito |
| **BY-NC-SA** | Sí | Sí | No | Crédito y misma licencia |
| **BY-NC-ND** | Sí | No | No | Crédito |

Las letras se leen por separado: **BY** crédito, **SA** misma licencia, **NC** no comercial, **ND** sin modificar.

---

## 8. Ganar dinero con código abierto

- Vender **soporte**, capacitación o garantía.
- Ofrecer el programa como **servicio** por suscripción.
- Vender una versión con **funciones adicionales**.
- Vender **equipos** que lo incluyen.
- Mostrar tu trabajo: un proyecto público demuestra lo que sabes hacer.

---

## 9. Requisitos de instalación

| Tipo | Significado |
|---|---|
| **Mínimos** | Con menos, no instala o es casi inutilizable |
| **Recomendados** | Funciona bien en el uso normal |

Dependen de si se instala con entorno gráfico. Ejemplo de la guía oficial de Debian 12:

| Instalación | RAM mínima | RAM recomendada | Disco |
|---|---|---|---|
| Sin escritorio | 256 MB | 512 MB | 4 GB |
| Con escritorio | 1 GB | 2 GB | 10 GB |

Antes de instalar revisa cuatro cosas:

1. **Arquitectura:** hoy casi siempre `x86_64`, también llamada `amd64`.
2. **Memoria y disco**, contando los programas que vas a agregar.
3. **Fecha de fin de soporte** de esa versión.
4. **La fuente:** usa la página del fabricante. Los requisitos de Docker o de un panel de control no son los del sistema.

---

## 10. Preguntas de repaso

<details>
<summary>1. ¿Linux es Unix?</summary>

No. Es un sistema tipo Unix: funciona de forma parecida, pero su código es propio.

</details>

<details>
<summary>2. ¿Se puede vender un programa con licencia GPL?</summary>

Sí. Debes entregar también el código, y quien lo compra puede compartirlo.

</details>

<details>
<summary>3. Usas una biblioteca MIT en un programa cerrado. ¿Es válido?</summary>

Sí. Solo debes conservar su aviso de autoría y licencia.

</details>

<details>
<summary>4. Quieres que otros usen y mejoren tus apuntes, sin venderlos y con la misma licencia. ¿Cuál eliges?</summary>

CC BY-NC-SA.

</details>

<details>
<summary>5. ¿Por qué no instalar hoy CentOS 8 en un servidor?</summary>

No recibe correcciones de seguridad desde el 31 de diciembre de 2021. Una falla nueva quedaría abierta para siempre.

</details>

---

## 11. Para profundizar

- [Definición de software libre](https://www.gnu.org/philosophy/free-sw.es.html)
- [Qué es el copyleft](https://www.gnu.org/licenses/copyleft.es.html)
- [Definición de código abierto, de la OSI](https://opensource.org/osd)
- [Elegir una licencia](https://choosealicense.com/)
- [Licencias Creative Commons](https://creativecommons.org/share-your-work/cclicenses/)
- [Requisitos de Debian 12](https://www.debian.org/releases/bookworm/amd64/ch03s04.es.html)
- [Fin de CentOS Linux](https://www.centos.org/centos-linux-eol/)

[Volver a la materia](../README.md)
