# Instalación de CentOS 8

Manual individual para crear una máquina virtual en VirtualBox e instalar CentOS 8 sin escritorio.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Configurar la máquina virtual | Cumple |
| Particiones personalizadas | Cumple |
| Contraseña de `root` y usuario administrador | Cumple |
| Iniciar sesión en el sistema instalado | Cumple |

## Máquina virtual

| Ajuste | Valor |
|---|---|
| Imagen | CentOS 8.3.2011 *minimal*, de 64 bits |
| Instalación desatendida | Omitida |
| RAM | 4096 MB |
| Procesadores | 2 |
| Disco | 30 GB, en el puerto SATA 1 y marcado como unidad de estado sólido |
| Red | Adaptador puente, con modo promiscuo en «Permitir todo» |

## Instalación

1. Arrancar e iniciar la instalación.
2. Elegir **Español (México)**.
3. En **Destino de la instalación**, elegir **Personalizada**.
4. Pulsar **crearlas automáticamente** y ajustar los tamaños.
5. Agregar `/home` con el espacio restante.
6. Aceptar el resumen de cambios.
7. Definir la contraseña de `root` y crear un usuario administrador.
8. Instalar, reiniciar e iniciar sesión.

| Punto de montaje | Tamaño | Tipo | Formato |
|---|---|---|---|
| `/boot` | 300 MiB | Partición estándar `sda1` | XFS |
| Intercambio | 2 GiB | LVM, `cl-swap` | swap |
| `/` | 10 GiB | LVM, `cl-root` | XFS |
| `/home` | 17.7 GiB | LVM, `cl-home` | XFS |

![Particionado manual de CentOS con los cuatro puntos de montaje](capturas/puntos-de-montaje.webp)

![Resumen de los cambios que se aplicarán al disco](capturas/resumen-de-cambios.webp)

## Revisión del trabajo

**Resultado:** Cumple. El sistema queda instalado y se inicia sesión con el usuario creado.
**Comprobado con:** las pantallas del instalador y el aviso oficial del fin de CentOS Linux. No se repitió la instalación.

### Lo que está bien

- Cubre todo el proceso: máquina virtual, particiones, usuarios y primer inicio.
- Crea un usuario administrador para no trabajar siempre como `root`.
- Explica el motivo de cada partición.

### Errores y cómo corregirlos

> **Usa un sistema sin soporte.**
> **Por qué está mal:** CentOS 8 dejó de recibir correcciones el 31 de diciembre de 2021. Sus repositorios normales ya no funcionan, así que tampoco se pueden instalar programas sin cambiarlos.
> **Cómo mejorarlo:** instalar AlmaLinux o Rocky Linux. El instalador es casi idéntico y los pasos son los mismos.

> **Activa el modo promiscuo en «Permitir todo».**
> **Por qué está mal:** deja que la máquina vea tráfico de otros equipos de la red. La instalación no lo necesita.
> **Cómo mejorarlo:** dejar **Denegar**. Para instalar basta con la red NAT.

### Mejoras opcionales

- Conservar el tamaño de `/boot` que propone el instalador, cerca de 1 GiB. El manual lo baja a 300 MiB, y se llenaría con varios kernels.
- Dejar espacio libre en el grupo LVM. Al asignar todo a `/home` se pierde su ventaja, y XFS no se puede reducir.
- Cambiar la zona horaria. Quedó en Nueva York.
- Explicar que el intercambio está en el disco y no aumenta la RAM.
- Usar el mismo nombre de usuario en todas las pantallas. Una muestra `alex` y las demás `alexandro`.

## Conceptos para repasar

- [Modos de red en VirtualBox](../../Guia%20de%20estudio%20-%20Teoria.md#2-modos-de-red-en-virtualbox)
- [LVM](../../Guia%20de%20estudio%20-%20Teoria.md#8-lvm)
- [Pasos de una instalación](../../Guia%20de%20estudio%20-%20Teoria.md#9-pasos-de-una-instalación)

[Volver a los trabajos](../README.md)
