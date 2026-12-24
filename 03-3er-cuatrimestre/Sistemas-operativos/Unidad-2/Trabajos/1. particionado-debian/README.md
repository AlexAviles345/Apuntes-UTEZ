# Particionado de disco en Debian 12

Manual individual que divide el disco a mano durante la instalación de Debian 12.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear la tabla de particiones a mano | Cumple |
| Particiones `/boot`, intercambio, `/` y `/home` | Cumple |
| Documentar cada paso | Cumple |

## Particiones

El disco es de 21.5 GB y usa tabla MBR.

| N.º | Uso | Tamaño | Tipo | Formato | Para qué |
|---|---|---|---|---|---|
| 1 | `/boot` | 300 MB | Primaria | ext4 | Kernel y arranque |
| 2 | Intercambio | 2 GB | Primaria | swap | Memoria auxiliar en disco |
| 3 | `/` | 10 GB | Primaria | ext4 | Sistema y programas |
| 4 | `/home` | 9.2 GB | Primaria | ext4 | Archivos de los usuarios |

![Resumen del instalador de Debian con cuatro particiones primarias](capturas/tabla-de-particiones.webp)

## Pasos

1. Elegir **Manual** y seleccionar el disco `sda`.
2. Aceptar la creación de una tabla de particiones vacía.
3. Para cada partición, seleccionar el espacio libre y luego:
   - **Crear una partición nueva** y escribir el tamaño.
   - Tipo **Primaria**, al **Principio** del espacio disponible.
   - Definir el punto de montaje. Para el intercambio, cambiar **Utilizar como** a **área de intercambio**.
   - **Se ha terminado de definir la partición**.
4. Elegir **Finalizar el particionado y escribir los cambios en el disco**.
5. Responder **Sí** en la confirmación. A partir de aquí ya no se puede deshacer.
6. No analizar otros medios de instalación.
7. Elegir la réplica `deb.debian.org` y dejar vacío el proxy.

![Pantalla que confirma el formato de las cuatro particiones](capturas/confirmar-cambios.webp)

## Revisión del trabajo

**Resultado:** Cumple. Las cuatro particiones se crean y la instalación continúa.
**Comprobado con:** las pantallas del instalador y la guía oficial de Debian 12. No se repitió la instalación.

### Lo que está bien

- Explica para qué sirve cada partición, no solo cómo crearla.
- Separa `/home`, así se puede reinstalar sin perder los archivos.
- El orden de los pasos es correcto y fácil de seguir.

### Errores y cómo corregirlos

> **Dice que el intercambio «proporciona más RAM».**
> **Por qué está mal:** es espacio en el disco, mucho más lento. Evita que falte memoria, pero no la aumenta.
> **Cómo mejorarlo:** «Guarda en disco lo que no cabe en la RAM».

### Mejoras opcionales

- Dar cerca de 1 GB a `/boot`. Guarda varios kernels, y con 300 MB se llena después de algunas actualizaciones.
- Crear alguna partición **lógica**. Las cuatro primarias agotan el límite de MBR: ya no se podría crear otra.
- Dar más espacio a `/` si se usará escritorio. 10 GB es justo el mínimo.
- El paso 34 aparece dos veces en la numeración original.

## Conceptos para repasar

- [Discos y tablas de particiones](../../Guia%20de%20estudio%20-%20Teoria.md#3-discos-y-tablas-de-particiones)
- [Qué guarda cada partición](../../Guia%20de%20estudio%20-%20Teoria.md#4-qué-guarda-cada-partición)
- [Memoria de intercambio](../../Guia%20de%20estudio%20-%20Teoria.md#6-memoria-de-intercambio)

[Volver a los trabajos](../README.md)
