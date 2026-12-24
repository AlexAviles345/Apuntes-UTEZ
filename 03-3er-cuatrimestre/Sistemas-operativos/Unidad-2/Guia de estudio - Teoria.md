# Unidad 2 — Instalación de Linux

Preparar una máquina virtual, dividir el disco y dejar el sistema listo para usarse.

## Tabla de Contenidos

1. [Máquina virtual](#1-máquina-virtual)
2. [Modos de red en VirtualBox](#2-modos-de-red-en-virtualbox)
3. [Discos y tablas de particiones](#3-discos-y-tablas-de-particiones)
4. [Qué guarda cada partición](#4-qué-guarda-cada-partición)
5. [Cuánto espacio dar](#5-cuánto-espacio-dar)
6. [Memoria de intercambio](#6-memoria-de-intercambio)
7. [Sistemas de archivos](#7-sistemas-de-archivos)
8. [LVM](#8-lvm)
9. [Pasos de una instalación](#9-pasos-de-una-instalación)
10. [Revisar el resultado](#10-revisar-el-resultado)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Máquina virtual

Es un equipo simulado dentro de otro. Permite probar un sistema sin tocar el disco real.

| Elemento | Recomendación para practicar |
|---|---|
| RAM | 2 a 4 GB, sin pasar de la mitad de la que tiene el equipo |
| Procesadores | 2 |
| Disco | De tamaño dinámico: ocupa espacio conforme se usa |
| Imagen ISO | Descargada de la página oficial, con su suma verificada |

```bash
# Comparar la suma con la que publica la página de descarga
sha256sum imagen.iso
```

**Omitir la instalación desatendida** en VirtualBox permite hacer la instalación paso a paso.

Los tipos de virtualización están en la [guía de Fundamentos de TI](../../../01-1er-cuatrimestre/Fundamentos-de-TI/Unidad-3/Guia%20complementaria%20-%20Virtualizacion%2C%20nube%20y%20seguridad.md#1-máquinas-virtuales).

---

## 2. Modos de red en VirtualBox

| Modo | Internet | Visible desde la red local | Úsalo para |
|---|---|---|---|
| **NAT** | Sí | No | Instalar y actualizar. Es el más seguro |
| **Adaptador puente** | Sí | Sí, recibe su propia IP | Probar un servidor desde otro equipo |
| **Solo anfitrión** | No | Solo desde tu equipo | Prácticas aisladas |
| **Red interna** | No | Solo entre máquinas virtuales | Laboratorios |

El **modo promiscuo** permite que la máquina virtual vea el tráfico dirigido a otros equipos. Solo sirve para analizar redes. Lo normal es dejarlo en **Denegar**.

---

## 3. Discos y tablas de particiones

Una **partición** es una división del disco que se maneja por separado. La **tabla de particiones** guarda dónde empieza y termina cada una.

| | MBR (`msdos`) | GPT |
|---|---|---|
| Arranque | BIOS | UEFI |
| Tamaño máximo del disco | 2 TB | Mucho mayor |
| Particiones | 4 primarias | 128 |
| Para tener más | Una extendida con particiones lógicas | No hace falta |

En MBR conviene dejar libre al menos una de las cuatro. Si las cuatro son primarias, ya no se puede crear otra, aunque sobre espacio.

```mermaid
flowchart LR
    D["Disco MBR"] --> P1["Primaria 1<br>/boot"]
    D --> P2["Primaria 2<br>/"]
    D --> E["Extendida"]
    E --> L1["Lógica 5<br>swap"]
    E --> L2["Lógica 6<br>/home"]
```

Los nombres en Linux siguen un orden: `sda` es el primer disco, y `sda1` su primera partición. Las lógicas empiezan en el número 5.

---

## 4. Qué guarda cada partición

En Linux no hay letras como `C:`. Cada partición se conecta a una carpeta, llamada **punto de montaje**.

| Punto de montaje | Contiene | ¿Separarla? |
|---|---|---|
| `/` | Sistema y programas | Obligatoria |
| `/boot` | Kernel y archivos de arranque | Necesaria si el disco usa cifrado o ciertas combinaciones de LVM |
| `/home` | Archivos de los usuarios | Útil: permite reinstalar sin perderlos |
| `/var` | Registros, bases de datos, páginas | Útil en servidores: evita que un registro llene el sistema |
| Intercambio (*swap*) | Memoria auxiliar | Recomendable. También puede ser un archivo |

---

## 5. Cuánto espacio dar

| Partición | Punto de partida |
|---|---|
| `/boot` | 1 GB |
| `/` | De 15 a 30 GB |
| Intercambio | De 2 GB a la cantidad de RAM |
| `/home` | El resto |

`/boot` guarda **varios kernels**: el actual y los anteriores, por si uno falla. Con unos 300 MB se llena después de algunas actualizaciones, y las siguientes fallan a la mitad.

> **GB y GiB no son iguales.** 1 GB son 1000 millones de bytes. 1 GiB son 1 073 741 824. Por eso un disco de «20 GiB» aparece como 21.5 GB.

---

## 6. Memoria de intercambio

Es espacio en el disco donde el sistema mueve datos que casi no se usan, para liberar RAM.

- **No agrega RAM.** El disco es mucho más lento.
- Evita que el sistema cierre programas de golpe cuando la memoria se termina.
- Si se usa todo el tiempo, la solución es agregar RAM.

```bash
free -h          # memoria e intercambio en uso
swapon --show    # qué intercambio está activo
```

---

## 7. Sistemas de archivos

| Sistema | Lo usan por defecto | Característica |
|---|---|---|
| **ext4** | Debian y Ubuntu | Estable. Se puede ampliar y reducir |
| **XFS** | RHEL y derivados | Rápido con archivos grandes. **No se puede reducir** |
| **btrfs** | Fedora Workstation | Permite copias instantáneas |
| **FAT32** | Partición de arranque UEFI | Compatible con casi todo. Archivos de hasta 4 GB |

ext4 y XFS son **transaccionales** (*journaling*): anotan los cambios antes de hacerlos. Si se va la luz, se recuperan sin revisar todo el disco.

---

## 8. LVM

Agrega una capa entre el disco y las particiones. Permite cambiar tamaños después de instalar.

```mermaid
flowchart LR
    A["Partición sda2"] --> B["Volumen físico (PV)"]
    B --> C["Grupo de volúmenes (VG)<br>cl"]
    C --> D["cl-root → /"]
    C --> E["cl-swap → intercambio"]
    C --> F["cl-home → /home"]
```

| Sigla | Qué es |
|---|---|
| **PV** | Un disco o partición entregado a LVM |
| **VG** | La suma de uno o varios PV |
| **LV** | Una parte del VG. Funciona como una partición flexible |

Si se deja espacio libre en el grupo, se puede ampliar cualquier volumen más adelante.

---

## 9. Pasos de una instalación

1. Arrancar desde la imagen ISO.
2. Elegir idioma, teclado y **zona horaria**.
3. Configurar la red y el nombre del equipo.
4. Definir la contraseña de `root` o dejar la cuenta desactivada.
5. Crear un usuario normal. Si es administrador, usará `sudo`.
6. Dividir el disco.
7. Elegir la réplica de donde se bajan los paquetes.
8. Elegir programas y terminar.
9. Quitar la ISO, reiniciar y **actualizar**.

```bash
sudo apt update && sudo apt upgrade    # Debian y Ubuntu
sudo dnf upgrade                       # RHEL, AlmaLinux y Rocky
```

- **Hasta escribir los cambios en el disco se puede dar marcha atrás.** Después, lo que había se pierde.
- Una **réplica** es una copia del servidor de paquetes. `deb.debian.org` elige una cercana.
- El **proxy** solo se llena si la red lo exige, por ejemplo en una empresa.

---

## 10. Revisar el resultado

```bash
lsblk -f              # discos, particiones y puntos de montaje
df -h                 # espacio usado
cat /etc/os-release   # distribución y versión
timedatectl           # hora y zona horaria
```

---

## 11. Preguntas de repaso

<details>
<summary>1. Tienes cuatro particiones primarias en MBR y 50 GB libres. ¿Puedes crear otra?</summary>

No. MBR admite cuatro entradas. Habría que borrar una y crear una extendida, o usar GPT.

</details>

<details>
<summary>2. ¿Para qué separar <code>/home</code>?</summary>

Para reinstalar el sistema sin tocar los archivos de los usuarios.

</details>

<details>
<summary>3. Un equipo tiene 2 GB de RAM y 8 GB de intercambio. ¿Equivale a tener 10 GB?</summary>

No. El intercambio está en el disco y es mucho más lento. El equipo no se detiene, pero se vuelve lento.

</details>

<details>
<summary>4. ¿Qué red eliges para que otra computadora de la casa abra tu servidor virtual?</summary>

Adaptador puente.

</details>

<details>
<summary>5. ¿Qué ventaja da LVM frente a las particiones normales?</summary>

Los volúmenes cambian de tamaño después de instalar, y pueden ocupar varios discos.

</details>

---

## 12. Para profundizar

- [Particionado en la guía de Debian 12](https://www.debian.org/releases/bookworm/amd64/apc.es.html)
- [Esquemas recomendados por Debian](https://www.debian.org/releases/bookworm/amd64/apcs03.es.html)
- [Modos de red de VirtualBox](https://www.virtualbox.org/manual/ch06.html)
- [AlmaLinux, sucesor de CentOS](https://almalinux.org/es/)

[Volver a la materia](../README.md)
