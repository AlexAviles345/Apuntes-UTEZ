# Sistemas operativos

Instalar y administrar Linux desde la terminal: particiones, comandos, usuarios, permisos, scripts y servicios. Termina publicando una aplicación web en Amazon Web Services.

**Cuatrimestre:** 3ro
**Tecnologías:** Ubuntu 24.04, Debian 12, CentOS 8, Bash, VirtualBox, Apache Tomcat y AWS

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Sistemas operativos y licencias | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Instalación de Linux | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Línea de comandos | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 4 | Administración de Linux | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-4/Trabajos/README.md) |
| 5 | Servicios para aplicaciones web | [Teoría](Unidad-5/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-5/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Comparativa de sistemas operativos](Unidad-1/Trabajos/1.%20comparativa/README.md) | Linux, Windows, macOS y BSD | Cumple parcialmente |
| 1 | [Código abierto y licencias](Unidad-1/Trabajos/2.%20codigo-abierto-y-licencias/README.md) | FSF, OSI, copyleft y Creative Commons | Cumple parcialmente |
| 1 | [Requisitos de instalación](Unidad-1/Trabajos/3.%20requisitos-de-instalacion/README.md) | CentOS 8 y Debian 11 | Cumple parcialmente |
| 2 | [Particionado en Debian 12](Unidad-2/Trabajos/1.%20particionado-debian/README.md) | Dividir el disco a mano | Cumple |
| 2 | [Instalación de CentOS 8](Unidad-2/Trabajos/2.%20instalacion-centos/README.md) | Máquina virtual, LVM y usuarios | Cumple |
| 3 | [Comandos básicos](Unidad-3/Trabajos/1.%20comandos-basicos/README.md) | `mkdir`, `cd`, `touch` y `ls` | Cumple |
| 3 | [Editores nano y vi](Unidad-3/Trabajos/2.%20nano-y-vi/README.md) | Cambiar un archivo de configuración | Cumple |
| 3 | [Directorios y ficheros](Unidad-3/Trabajos/3.%20directorios-y-ficheros/README.md) | Rutas, copiar, mover y borrar | Cumple parcialmente |
| 3 | [Ayuda, comodines y filtros](Unidad-3/Trabajos/4.%20ayuda-y-filtros/README.md) | `man`, tuberías, `find` y `grep` | Cumple |
| 4 | [Gestión de grupos](Unidad-4/Trabajos/1.%20grupos/README.md) | `groupadd` y `groupdel` | Cumple |
| 4 | [Usuarios y permisos](Unidad-4/Trabajos/2.%20usuarios-y-permisos/README.md) | `useradd`, `userdel` y `chmod` | Cumple |
| 4 | [Compresión y scripts](Unidad-4/Trabajos/3.%20compresion-y-scripts/README.md) | `tar`, `gzip`, `zip` y ciclos | Cumple |
| 4 | [Cuentas, dueños y permisos](Unidad-4/Trabajos/4.%20cuentas-y-permisos/README.md) | `getent`, `usermod`, `chown` y `stat` | Cumple |
| 4 | [Script de respaldo](Unidad-4/Trabajos/5.%20script-de-respaldo/README.md) | Automatizar un respaldo | Cumple parcialmente |
| 5 | [WAR en EC2](Unidad-5/Trabajos/1.%20war-en-ec2/README.md) | Publicar una aplicación en Tomcat | Cumple |
| 5 | [Base de datos en RDS](Unidad-5/Trabajos/2.%20rds-con-workbench/README.md) | Crear las tablas en la nube | Cumple parcialmente |
| 5 | [FTP y FileZilla](Unidad-5/Trabajos/3.%20ftp-y-filezilla/README.md) | Transferir archivos y revisar el hardware | Cumple parcialmente |

## Cómo practicar

Los comandos funcionan en Ubuntu y Debian. Hay dos formas de tener uno sin cambiar tu equipo:

| Opción | Cómo | Sirve para |
|---|---|---|
| **WSL** en Windows | `wsl --install` en PowerShell | Unidades 3 y 4 |
| **Máquina virtual** | VirtualBox y una imagen de Debian o Ubuntu | Todas, incluida la instalación |

Practica los comandos de usuarios, permisos y borrado en una máquina virtual. Un error ahí no afecta tu equipo.
