# Unidad 3 — Sistemas operativos e instalación de Windows

Qué hace un sistema operativo, cómo se organiza el disco donde vive y qué ocurre desde que se presiona el botón de encendido hasta que aparece la pantalla de inicio de sesión.

La unidad continúa en dos guías, ambas con preguntas tipo examen resueltas:

- [Administración de Windows, Linux, macOS y móviles](Guia%20complementaria%20-%20Administracion%20de%20sistemas.md)
- [Virtualización, nube y seguridad](Guia%20complementaria%20-%20Virtualizacion,%20nube%20y%20seguridad.md)

## Tabla de Contenidos

1. [Qué hace un sistema operativo](#1-qué-hace-un-sistema-operativo)
2. [32 y 64 bits](#2-32-y-64-bits)
3. [Elegir un sistema operativo](#3-elegir-un-sistema-operativo)
4. [Tipos de instalación](#4-tipos-de-instalación)
5. [Discos y particiones](#5-discos-y-particiones)
6. [Sistemas de archivos y formato](#6-sistemas-de-archivos-y-formato)
7. [Secuencia de arranque](#7-secuencia-de-arranque)
8. [Después de instalar](#8-después-de-instalar)
9. [Instalar en muchos equipos](#9-instalar-en-muchos-equipos)
10. [Si Windows no inicia](#10-si-windows-no-inicia)
11. [Preguntas de repaso](#11-preguntas-de-repaso)

## 1. Qué hace un sistema operativo

Es el programa que administra el equipo y permite que los demás programas funcionen. Cumple cuatro funciones:

| Función | Ejemplo |
|---|---|
| Controlar el hardware | Usa un **controlador** (*driver*) para comunicarse con la impresora |
| Administrar archivos | Crea, mueve y protege carpetas |
| Ofrecer una interfaz | Ventanas (**GUI**) o comandos (**CLI**) |
| Administrar aplicaciones | Las carga en memoria y les reparte recursos |

Las aplicaciones no controlan el hardware directamente. Piden el servicio por medio de una **API**, un conjunto de funciones que ofrece el sistema. Gracias a eso, un programa puede imprimir sin conocer cada modelo de impresora.

| Característica | Significado |
|---|---|
| Multiusuario | Cada persona tiene su cuenta, archivos y permisos |
| Multitarea | Varias aplicaciones funcionan a la vez |
| Multiprocesamiento | Aprovecha varios procesadores o núcleos |
| Multihilo | Un programa divide su trabajo en partes que avanzan a la vez |

## 2. 32 y 64 bits

Indica el tamaño de los datos y de las direcciones de memoria que maneja el procesador.

| | 32 bits | 64 bits |
|---|---|---|
| Direcciones posibles | 2³² = 4,294,967,296 | 2⁶⁴ = 18,446,744,073,709,551,616 |
| Memoria que se puede direccionar | 4 GiB | 16 EiB en teoría; el límite real lo fijan el procesador y el sistema |
| Programas que ejecuta Windows | De 32 bits | De 64 y de 32 bits |

La primera dirección es 0, así que la última de 32 bits es 4,294,967,**295**, aunque el total sea 4,294,967,**296**.

- Un sistema de 64 bits requiere un procesador de 64 bits.
- No se puede pasar de Windows de 32 a 64 bits con una actualización. Se necesita una instalación limpia.
- Windows 11 solo existe para procesadores de 64 bits.

## 3. Elegir un sistema operativo

1. **Uso.** Qué programas se necesitan y en qué sistemas funcionan.
2. **Equipo.** Si cumple los requisitos y si hay controladores para sus periféricos.
3. **Presupuesto.** Licencia, posibles mejoras y tiempo de instalación.
4. **Soporte.** Hasta cuándo recibirá actualizaciones de seguridad.

Requisitos mínimos de Windows 11:

| Componente | Mínimo |
|---|---|
| Procesador | 64 bits compatible, 1 GHz y 2 núcleos |
| RAM | 4 GB |
| Almacenamiento | 64 GB |
| Firmware | UEFI compatible con arranque seguro |
| Seguridad | TPM 2.0 |
| Gráficos | DirectX 12 con controlador WDDM 2.0 |

El **TPM** es un componente que guarda claves de cifrado. El **arranque seguro** impide que se cargue un programa de inicio sin una firma válida.

> El soporte general de Windows 10 terminó el **14 de octubre de 2025**. Sigue funcionando, pero no conviene elegirlo para un equipo nuevo.

Cumplir el mínimo permite instalar, no garantiza un buen rendimiento.

## 4. Tipos de instalación

| Tipo | Conserva archivos | Cuándo usarlo |
|---|---|---|
| Actualización | Sí, junto con las aplicaciones | El sistema actual funciona bien |
| Instalación limpia | No, si se borra la partición | Disco nuevo, sistema dañado o cambio de dueño |
| Restablecer el equipo | Se elige si conservarlos. Quita las aplicaciones | Windows funciona mal, pero todavía permite recuperarlo |

Antes de cualquiera, respalda en otra unidad y **abre algunos archivos del respaldo** para comprobar que sirven.

Para pasar datos a otro equipo se puede copiar desde una unidad externa o la nube. Las empresas usan **USMT**, una herramienta de comandos de Microsoft que transfiere cuentas, archivos y configuraciones de muchos equipos.

## 5. Discos y particiones

Una **partición** es una sección del disco. Al darle formato y una letra, se usa como un **volumen**, por ejemplo `C:`.

| | MBR | GPT |
|---|---|---|
| Particiones | 4 primarias, o 3 primarias y una extendida con unidades lógicas | Hasta 128 en Windows |
| Tamaño del disco | Hasta 2 TB | Mayor a 2 TB |
| Firmware para arrancar Windows | BIOS | UEFI |
| Copia de la tabla de particiones | No | Sí, al final del disco |

Para una instalación actual se usa **GPT con UEFI**. Windows crea estas particiones:

| Partición | Para qué sirve |
|---|---|
| Sistema EFI | Contiene los archivos de arranque |
| Reservada de Microsoft (MSR) | Ayuda a administrar las particiones. Mide 16 MB |
| Windows | Sistema, programas y archivos |
| Recuperación | Herramientas para reparar el equipo |

> Administración de discos solo cambia entre MBR y GPT si el disco no tiene particiones. La herramienta `mbr2gpt` convierte un disco de sistema sin borrar los datos, pero hay que respaldar antes.

## 6. Sistemas de archivos y formato

El sistema de archivos define cómo se guardan los nombres, las ubicaciones y los permisos.

| Sistema | Uso | Punto importante |
|---|---|---|
| NTFS | Disco de Windows | Permisos, cifrado y registro de cambios |
| exFAT | Memorias USB y tarjetas grandes | Compatible con Windows y macOS |
| FAT32 | Máxima compatibilidad | Cada archivo puede medir menos de 4 GiB |
| CDFS | Discos ópticos | Solo lectura |
| NFS | Carpetas compartidas en red | No sirve para dar formato a un disco local |

| Formato | Qué hace | Cuándo usarlo |
|---|---|---|
| Rápido | Crea una estructura nueva sin revisar la superficie | Disco en buen estado |
| Completo | Escribe ceros y busca sectores dañados | Disco usado o con dudas |

Después de un formato rápido, los datos anteriores todavía se pueden recuperar hasta que se escriba encima.

## 7. Secuencia de arranque

```mermaid
flowchart TD
    A["Encendido y prueba POST"] --> B{"¿Firmware?"}
    B -- BIOS --> C["Lee el MBR y el sector<br/>de arranque de la partición"]
    B -- UEFI --> D["Abre la partición<br/>de sistema EFI"]
    C --> E["bootmgr"]
    D --> F["bootmgfw.efi"]
    E --> G["winload.exe"]
    F --> H["winload.efi"]
    G --> I["Núcleo: ntoskrnl.exe"]
    H --> I
    I --> J["Controladores y servicios"]
    J --> K["Inicio de sesión"]
```

| Fase | BIOS | UEFI |
|---|---|---|
| Antes de Windows | MBR y sector de arranque | Firmware UEFI |
| Administrador de arranque | `bootmgr` | `bootmgfw.efi` |
| Cargador | `winload.exe` | `winload.efi` |
| Núcleo | `ntoskrnl.exe` | `ntoskrnl.exe` |

El administrador de arranque consulta la **BCD**, una base de datos con los sistemas instalados y sus opciones.

La fase donde se detiene orienta la reparación. Si ni siquiera aparece el logotipo del fabricante, el problema está en el hardware o el firmware. Si aparece el logotipo de Windows y luego falla, conviene revisar controladores y servicios.

## 8. Después de instalar

Los pasos completos están en [Instalación de Windows](Trabajos/1.%20instalacion-de-windows/README.md). Al terminar:

1. Ejecuta **Windows Update** hasta que no queden actualizaciones.
2. Abre el **Administrador de dispositivos** y busca iconos de advertencia. Instala los controladores que falten desde el sitio del fabricante.
3. Revisa que el antivirus y el firewall estén activos.
4. Crea las cuentas y configura el respaldo.

| Cuenta | Permisos | Uso |
|---|---|---|
| Administrador | Instala programas y cambia todo el sistema | Solo para tareas que lo pidan |
| Estándar | Usa programas y cambia su propia configuración | Uso diario |

Trabajar con una cuenta estándar limita el daño si se abre un archivo malicioso.

## 9. Instalar en muchos equipos

| Método | Cómo funciona |
|---|---|
| Clonación | Copia un disco completo a otro |
| Imagen con Sysprep | Prepara una instalación modelo para repetirla en otros equipos |
| Desatendida | Un archivo contiene las respuestas del instalador |
| Red con PXE | El equipo arranca desde un servidor, sin memoria USB |

**Sysprep** elimina del modelo los datos propios del equipo, como los controladores instalados y su identificador de seguridad (SID). Sin ese paso, los equipos clonados quedan con la misma identidad.

> **RIS** fue sustituido por **WDS**, que también quedó obsoleto. Microsoft recomienda pasar a alternativas como Configuration Manager.

## 10. Si Windows no inicia

Desde Windows, mantén presionada `Shift` y elige **Reiniciar**. Si no abre, inicia desde la memoria de instalación y elige **Reparar el equipo**.

| Opción | Cuándo usarla |
|---|---|
| Reparación de inicio | Faltan archivos de arranque o están dañados |
| Modo seguro | Se sospecha de un controlador o programa. Carga solo lo indispensable |
| Desinstalar actualizaciones | El problema empezó después de una actualización |
| Restaurar sistema | Volver a un punto anterior. No borra documentos |
| Símbolo del sistema | Reparar con comandos |
| Restablecer este equipo | Las demás opciones no funcionaron |

Empieza por la opción que menos cambia el equipo.

> Si la unidad está cifrada con BitLocker, Windows puede pedir la **clave de recuperación**. Localízala antes de cambiar el firmware o reparar el arranque.

## 11. Preguntas de repaso

1. ¿Qué función cumple un controlador?
2. ¿Por qué Windows de 32 bits no aprovecha 8 GB de RAM?
3. Un disco mide 4 TB. ¿MBR o GPT?
4. Una película de 6 GB no se copia a una USB con espacio libre. ¿Cuál es la causa probable?
5. ¿Qué diferencia hay entre una actualización y una instalación limpia?
6. ¿Qué archivo carga el núcleo de Windows en un equipo con UEFI?
7. ¿Por qué se usa Sysprep antes de copiar una instalación?
8. ¿Qué opción usarías si el equipo falla desde que instalaste un controlador?

<details>
<summary>Respuestas</summary>

1. Traduce las peticiones del sistema para que un dispositivo las entienda.
2. Con 32 bits se direccionan hasta 4 GiB, y las ediciones de escritorio respetan ese límite.
3. GPT, porque MBR llega a 2 TB.
4. La unidad usa FAT32, que no admite archivos de 4 GiB o más. Se resuelve con exFAT, después de respaldar.
5. La actualización conserva archivos y aplicaciones. La limpia empieza desde cero.
6. `winload.efi`.
7. Para quitar los datos propios del equipo, como el SID.
8. Modo seguro, para desinstalarlo o volver a la versión anterior.

</details>

## Para profundizar

En Microsoft Learn:

- [Requisitos de Windows 11](https://learn.microsoft.com/en-us/windows/whats-new/windows-11-requirements)
- [Ciclo de vida de Windows 10](https://learn.microsoft.com/en-us/lifecycle/products/windows-10-home-and-pro)
- [Particiones en equipos con UEFI y GPT](https://learn.microsoft.com/en-us/windows-hardware/manufacture/desktop/configure-uefigpt-based-hard-drive-partitions)
- [Conversión con MBR2GPT](https://learn.microsoft.com/en-us/windows/deployment/mbr-to-gpt)
- [Comparación de sistemas de archivos](https://learn.microsoft.com/en-us/windows/win32/fileio/filesystem-functionality-comparison)
- [Problemas de arranque de Windows](https://learn.microsoft.com/en-us/troubleshoot/windows-client/performance/windows-boot-issues-troubleshooting)

[Volver a la materia](../README.md)
