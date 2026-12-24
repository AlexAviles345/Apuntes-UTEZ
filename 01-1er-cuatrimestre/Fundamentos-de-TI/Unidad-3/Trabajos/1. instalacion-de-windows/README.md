# Instalación de Windows

Explicar cómo elegir, instalar y arrancar un sistema operativo Windows. Exposición realizada en equipo en diciembre de 2023.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar las funciones y los requisitos de un sistema operativo | Cumple |
| Describir particiones y sistemas de archivos | Cumple parcialmente: NFS se presenta como opción para dar formato |
| Mostrar los pasos de instalación y las cuentas de usuario | Cumple |
| Explicar la secuencia de arranque | Cumple parcialmente: solo se describió BIOS |

## Instalación paso a paso

El procedimiento está actualizado para Windows 11 con una memoria USB. Los nombres de las pantallas pueden cambiar entre versiones.

> La instalación limpia borra la partición elegida. Respalda los archivos en otra unidad y comprueba que se abren.

### Preparar

1. Revisa los [requisitos de Windows 11](../../Guia%20de%20estudio%20-%20Teoria.md#3-elegir-un-sistema-operativo).
2. Descarga del sitio del fabricante el controlador de red, por si el instalador no lo incluye.
3. Conecta una memoria USB de 8 GB o más, sin archivos importantes. Se borrará.
4. Crea el medio con la herramienta oficial de Microsoft.

### Instalar

1. Reinicia y abre el menú de arranque del equipo. La tecla depende del fabricante; suele ser `F12`, `F9` o `Esc`.
2. Elige la memoria USB en modo **UEFI**.
3. Selecciona idioma y teclado.
4. Escribe la clave de producto o indica que no la tienes para activarlo después. En un equipo que ya tuvo esa edición activada, Windows suele reconocer su licencia digital.
5. Acepta los términos y elige **Personalizada**.
6. Identifica el disco por su tamaño. Si hay varios, desconecta los que no vas a usar.
7. Elimina las particiones de la instalación anterior y selecciona el **espacio sin asignar**. Windows crea las que necesita.
8. Espera a que se copien los archivos. Cuando reinicie, no vuelvas a arrancar desde la USB.
9. Configura región, red, cuenta y opciones de privacidad.

### Comprobar

| Revisión | Dónde |
|---|---|
| Windows está activado | Configuración, Sistema, Activación |
| No quedan actualizaciones | Configuración, Windows Update |
| Todos los dispositivos funcionan | Administrador de dispositivos |
| El arranque usa UEFI | `msinfo32`, en **Modo de BIOS** |
| El disco usa GPT | `Get-Disk` en PowerShell, columna **Partition Style** |

## Temas de la exposición

| Tema | Dónde repasarlo |
|---|---|
| Funciones del sistema operativo | [Sección 1](../../Guia%20de%20estudio%20-%20Teoria.md#1-qué-hace-un-sistema-operativo) |
| 32 y 64 bits | [Sección 2](../../Guia%20de%20estudio%20-%20Teoria.md#2-32-y-64-bits) |
| Actualización y migración de datos | [Sección 4](../../Guia%20de%20estudio%20-%20Teoria.md#4-tipos-de-instalación) |
| Particiones y sistemas de archivos | [Sección 5](../../Guia%20de%20estudio%20-%20Teoria.md#5-discos-y-particiones) y [6](../../Guia%20de%20estudio%20-%20Teoria.md#6-sistemas-de-archivos-y-formato) |
| Secuencia de arranque | [Sección 7](../../Guia%20de%20estudio%20-%20Teoria.md#7-secuencia-de-arranque) |
| Clonación e instalación por red | [Sección 9](../../Guia%20de%20estudio%20-%20Teoria.md#9-instalar-en-muchos-equipos) |

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** comparación con la documentación de Microsoft. La exposición no incluye una instalación hecha por el equipo, y los pasos de esta página no se ejecutaron.

### Lo que está bien

- Sigue un orden útil: elegir, preparar el disco, instalar y arrancar.
- Distingue la actualización de la instalación limpia.
- Incluye qué revisar después de instalar.

### Errores y cómo corregirlos

> **La cantidad de memoria está mal calculada.** Se indica que 32 bits direccionan 4,294,967,295 bytes.
> **Por qué está mal:** ese es el número de la última dirección. Como se empieza en 0, hay una más.
> **Cómo mejorarlo:** 2³² = 4,294,967,296 bytes, es decir, 4 GiB. En 64 bits el total es 18,446,744,073,709,551,616.

> **NFS aparece junto a los sistemas para dar formato a un disco.**
> **Por qué está mal:** NFS permite usar por red los archivos de otro equipo. No se puede elegir al formatear la unidad donde se instala Windows.
> **Cómo mejorarlo:** separar los sistemas para discos locales (NTFS, exFAT y FAT32) de los de red.

> **El arranque solo explica BIOS y MBR.**
> **Por qué está mal:** los equipos actuales usan UEFI y GPT, que no leen el MBR para iniciar. Windows 11 requiere UEFI.
> **Cómo mejorarlo:** mostrar los dos caminos, como en el [diagrama de arranque](../../Guia%20de%20estudio%20-%20Teoria.md#7-secuencia-de-arranque).

> **Varias herramientas ya no son la opción actual.** RIS, Windows Easy Transfer y Windows 10.
> **Por qué está mal:** RIS fue sustituido por WDS, que también quedó obsoleto. Easy Transfer no está en Windows 10 ni en 11. El soporte general de Windows 10 terminó en octubre de 2025.
> **Cómo mejorarlo:** tomar Windows 11 como referencia y presentar las anteriores como antecedentes.

### Mejoras opcionales

- Hacer la instalación en una máquina virtual y agregar una captura de cada etapa. Así se practica sin arriesgar un equipo.
- Incluir la comprobación final, no solo los pasos.

## Conceptos para repasar

- [Tipos de instalación](../../Guia%20de%20estudio%20-%20Teoria.md#4-tipos-de-instalación)
- [Si Windows no inicia](../../Guia%20de%20estudio%20-%20Teoria.md#10-si-windows-no-inicia)

## Para profundizar

- [Crear medios de instalación de Windows](https://support.microsoft.com/en-us/windows/deployment/install-upgrade/create-installation-media-for-windows)
- [Opciones de inicio de Windows](https://support.microsoft.com/en-us/windows/experience/startup-boot/windows-startup-settings)

[Volver a la materia](../../../README.md)
