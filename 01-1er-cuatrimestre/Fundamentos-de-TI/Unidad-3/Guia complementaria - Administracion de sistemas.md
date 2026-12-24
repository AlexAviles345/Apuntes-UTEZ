# Unidad 3 — Administración de Windows, Linux, macOS y móviles

Instalar el sistema es el principio. Esta guía explica cómo configurarlo, diagnosticarlo y repararlo, y qué cambia de un sistema a otro.

## Tabla de Contenidos

1. [Herramientas de Windows](#1-herramientas-de-windows)
2. [Línea de comandos de Windows](#2-línea-de-comandos-de-windows)
3. [Permisos de archivos en Windows](#3-permisos-de-archivos-en-windows)
4. [Grupo de trabajo y dominio](#4-grupo-de-trabajo-y-dominio)
5. [Linux](#5-linux)
6. [macOS](#6-macos)
7. [Android e iOS](#7-android-e-ios)
8. [Preguntas tipo examen resueltas](#8-preguntas-tipo-examen-resueltas)

## 1. Herramientas de Windows

Todas se abren con `Windows + R` y el nombre indicado.

| Necesidad | Herramienta | Abrir con |
|---|---|---|
| Ver qué consume procesador, memoria o disco | Administrador de tareas | `taskmgr` |
| Revisar controladores | Administrador de dispositivos | `devmgmt.msc` |
| Crear o ampliar particiones | Administración de discos | `diskmgmt.msc` |
| Iniciar o detener un servicio | Servicios | `services.msc` |
| Buscar el error que causó una falla | Visor de eventos | `eventvwr.msc` |
| Ejecutar una tarea en un horario | Programador de tareas | `taskschd.msc` |
| Probar un inicio con pocos servicios | Configuración del sistema | `msconfig` |
| Consultar el equipo completo | Información del sistema | `msinfo32` |
| Cambiar un valor interno | Editor del Registro | `regedit` |

Un **servicio** es un programa que trabaja en segundo plano, sin ventana, como la cola de impresión.

> El **Registro** guarda la configuración de Windows y de los programas. Un cambio equivocado puede impedir que el sistema inicie. Antes de editarlo, exporta la clave que vas a modificar.

### Ejemplo: un equipo lento

1. Abre el Administrador de tareas y ordena por **CPU**, después por **Memoria** y por **Disco**.
2. Identifica cuál está cerca del 100 % y qué proceso lo ocupa.
3. Investiga el proceso antes de cerrarlo.
4. En **Aplicaciones de arranque**, desactiva las que no necesitas al encender.
5. Reinicia y compara.

Si la memoria siempre está llena, conviene ampliarla. Si es el disco y se trata de un HDD, el cambio a SSD suele ser el que más se nota.

## 2. Línea de comandos de Windows

Windows incluye dos: **Símbolo del sistema** (CMD), más antiguo, y **PowerShell**, que trabaja con objetos y permite filtrar y ordenar resultados.

| Comando | Para qué sirve |
|---|---|
| `cd`, `dir`, `mkdir` | Cambiar de carpeta, listar y crear |
| `comando /?` | Mostrar la ayuda |
| `tasklist` y `taskkill /PID 1234` | Ver procesos y cerrar uno |
| `chkdsk C:` | Revisar el disco sin corregir. `/f` corrige y `/r` además busca sectores dañados |
| `sfc /scannow` | Revisar y reparar archivos del sistema |
| `gpupdate /force` | Volver a aplicar las directivas |
| `gpresult /r` | Ver qué directivas recibió el equipo |
| `robocopy` | Copiar carpetas completas |
| `diskpart` | Administrar discos. Su orden `clean` borra la tabla de particiones |

Para la red:

| Comando | Qué responde |
|---|---|
| `ipconfig /all` | ¿Qué dirección, puerta de enlace y DNS tengo? |
| `ping` | ¿Responde el otro equipo? |
| `tracert` | ¿Por qué routers pasa? |
| `nslookup` | ¿Qué dirección tiene este nombre? |
| `netstat -ano` | ¿Qué conexiones hay y qué proceso las usa? |

`sfc`, `chkdsk`, `diskpart` y otras órdenes que revisan o modifican el sistema necesitan una terminal abierta **como administrador**.

En PowerShell, los comandos tienen la forma `Verbo-Sustantivo`:

```powershell
# Los cinco procesos que más memoria usan
Get-Process | Sort-Object WorkingSet -Descending | Select-Object -First 5

# Servicios en ejecución
Get-Service | Where-Object Status -eq 'Running'
```

La barra `|` entrega el resultado de un comando al siguiente.

## 3. Permisos de archivos en Windows

En una unidad NTFS, cada archivo tiene una lista de control de acceso (**ACL**) que indica quién puede hacer qué.

| Permiso | Permite |
|---|---|
| Lectura | Abrir y copiar |
| Lectura y ejecución | Lo anterior y ejecutar programas |
| Escritura | Crear y cambiar contenido |
| Modificar | Leer, escribir y eliminar |
| Control total | Lo anterior, cambiar permisos y tomar posesión |

Cuatro reglas resuelven casi cualquier caso:

1. **Se suman.** Si una persona está en dos grupos, recibe los permisos de ambos.
2. **Se heredan.** Una carpeta pasa sus permisos a lo que contiene.
3. **Denegar gana** a permitir cuando ambos están al mismo nivel. Un permiso asignado directamente se evalúa antes que uno heredado.
4. **En una carpeta compartida** se aplican dos listas, la del recurso compartido y la de NTFS. Por la red vale la más restrictiva.

| Permiso compartido | Permiso NTFS | Por la red | En el mismo equipo |
|---|---|---|---|
| Lectura | Modificar | Lectura | Modificar |
| Control total | Lectura | Lectura | Lectura |

## 4. Grupo de trabajo y dominio

| | Grupo de trabajo | Dominio |
|---|---|---|
| Cuentas | En cada equipo | En un servidor central |
| Reglas | Se configuran una por una | Se distribuyen con directivas de grupo |
| Conviene para | Casa o pocos equipos | Escuela o empresa |

Una **directiva de grupo** aplica la misma regla a muchos equipos, por ejemplo la longitud mínima de contraseña o el bloqueo de memorias USB.

## 5. Linux

**Linux** es el núcleo. Una **distribución**, como Ubuntu, Debian o Fedora, lo reúne con herramientas, programas y un instalador. Su código es abierto y es muy común en servidores.

No usa letras de unidad: todo parte de `/`.

| Carpeta | Contenido |
|---|---|
| `/home` | Archivos de cada persona |
| `/etc` | Configuración del sistema |
| `/var/log` | Registros |
| `/usr/bin` | Programas |
| `/tmp` | Archivos temporales |
| `/root` | Carpeta de la cuenta administradora |

| Comando | Para qué sirve |
|---|---|
| `pwd`, `ls -l`, `cd` | Ver dónde estoy, listar y moverme |
| `cp`, `mv`, `mkdir` | Copiar, mover o renombrar, y crear carpetas |
| `rm` | Eliminar. No hay papelera |
| `cat`, `less` | Leer un archivo |
| `grep error registro.txt` | Buscar un texto |
| `ps`, `kill` | Ver procesos y terminar uno |
| `df -h` | Ver el espacio libre |
| `sudo` | Ejecutar una orden como administrador |
| `man ls` | Leer el manual de un comando |

Linux distingue mayúsculas: `Notas.txt` y `notas.txt` son archivos distintos.

Los programas se instalan desde repositorios. En Ubuntu y Debian:

```bash
sudo apt update     # Actualiza la lista de paquetes
sudo apt upgrade    # Instala las versiones nuevas
```

### Permisos

`ls -l` muestra algo como `-rwxr-x---`. Se lee en grupos de tres:

| Tipo | Propietario | Grupo | Otros |
|---|---|---|---|
| `-` archivo, `d` carpeta | `rwx` | `r-x` | `---` |

Cada letra tiene un valor: **r** (leer) 4, **w** (escribir) 2, **x** (ejecutar) 1. Se suman por grupo.

| Permiso | Suma | Valor |
|---|---|---|
| `rwx` | 4 + 2 + 1 | 7 |
| `rw-` | 4 + 2 | 6 |
| `r-x` | 4 + 1 | 5 |
| `r--` | 4 | 4 |
| `---` | 0 | 0 |

`-rwxr-x---` equivale a **750**, y se asigna con `chmod 750 respaldo.sh`.

> Evita `chmod 777`. Permite que cualquier cuenta del equipo modifique y ejecute el archivo.

### Tareas programadas

`cron` ejecuta órdenes en un horario. Sus cinco campos son minuto, hora, día del mes, mes y día de la semana:

```text
0 2 * * 1  /home/ana/respaldo.sh
```

Significa «los lunes a las 2:00». El asterisco quiere decir «cualquiera».

## 6. macOS

Es el sistema de las computadoras Apple. Por dentro pertenece a la familia Unix, así que muchos comandos de Linux también funcionan.

| Necesidad | En macOS | Equivalente en Windows |
|---|---|---|
| Explorar archivos | Finder | Explorador de archivos |
| Buscar | Spotlight, con `Comando + Espacio` | Buscador del menú Inicio |
| Ver procesos | Monitor de Actividad | Administrador de tareas |
| Administrar discos | Utilidad de Discos | Administración de discos |
| Respaldar | Time Machine | Historial de archivos |
| Cifrar el disco | FileVault | BitLocker |
| Forzar el cierre de un programa | `Opción + Comando + Esc` | Administrador de tareas |

Apple controla el equipo y el sistema, por lo que las versiones nuevas solo admiten ciertos modelos.

## 7. Android e iOS

| | Android | iOS |
|---|---|---|
| Fabricantes | Varios | Solo Apple |
| Código | Base abierta, con capas de cada fabricante | Cerrado |
| Aplicaciones | Google Play, otras tiendas o un archivo | App Store y, en algunas regiones, otras tiendas |
| Actualizaciones | Dependen también del fabricante | Las publica Apple para sus modelos |

En ambos, cada aplicación trabaja aislada en un **espacio protegido** (*sandbox*). No puede leer los datos de otra, y debe pedir permiso para usar la cámara, la ubicación o los contactos.

**Rooting**, en Android, y **jailbreak**, en iOS, eliminan restricciones del sistema. También debilitan ese aislamiento, pueden impedir actualizaciones y afectar la garantía.

### Proteger un teléfono

- Bloqueo con código y biometría.
- Actualizaciones automáticas.
- Aplicaciones solo de tiendas oficiales, con los permisos necesarios.
- Respaldo activo.
- Función de localización, para bloquearlo o borrarlo a distancia si se pierde.

Las organizaciones usan un **MDM**, un sistema que configura, bloquea y borra muchos dispositivos desde un solo lugar.

### Resolver problemas

Avanza de lo menos a lo más drástico:

1. Cierra la aplicación y vuelve a abrirla.
2. Reinicia el teléfono.
3. Instala las actualizaciones.
4. Revisa espacio, batería y permisos.
5. Reinstala la aplicación.
6. Restablece de fábrica solo después de respaldar, porque borra todo.

## 8. Preguntas tipo examen resueltas

Intenta responder antes de abrir la explicación.

**1. Windows muestra errores por archivos del sistema dañados. ¿Qué comando los revisa y repara?**

- a) `chkdsk`
- b) `sfc /scannow`
- c) `gpupdate /force`
- d) `ipconfig /all`

<details>
<summary>Respuesta y explicación</summary>

**b) `sfc /scannow`**

1. El problema está en **archivos del sistema**, no en el disco ni en la red.
2. `sfc` compara esos archivos con copias correctas y sustituye los dañados.
3. Las otras opciones atienden algo distinto: `chkdsk` revisa el sistema de archivos del disco, `gpupdate` aplica directivas e `ipconfig` muestra la red.

Si `sfc` no puede reparar todo, se ejecuta `DISM /Online /Cleanup-Image /RestoreHealth` y después se repite.

</details>

**2. Ana tiene permiso NTFS de Modificar en una carpeta. El recurso compartido solo le da Lectura. ¿Qué puede hacer desde otra computadora?**

- a) Leer y modificar
- b) Solo leer
- c) Nada
- d) Control total

<details>
<summary>Respuesta y explicación</summary>

**b) Solo leer**

1. Entra **por la red**, así que se aplican las dos listas.
2. Compartido: Lectura. NTFS: Modificar.
3. Se toma la más restrictiva: Lectura.

Si Ana iniciara sesión en el equipo donde está la carpeta, solo contaría NTFS y podría modificar.

</details>

**3. ¿Qué valor de `chmod` permite al propietario leer y escribir, al grupo solo leer y a los demás nada?**

- a) 755
- b) 644
- c) 640
- d) 460

<details>
<summary>Respuesta y explicación</summary>

**c) 640**

1. Propietario: leer (4) + escribir (2) = **6**.
2. Grupo: leer = **4**.
3. Otros: nada = **0**.

Se escribe `-rw-r-----`. Con 644, los demás también podrían leer. Con 460, el orden está invertido: el grupo tendría más permisos que el propietario.

</details>

**4. ¿Cuándo se ejecuta la tarea `30 8 * * 5`?**

- a) A las 5:30 todos los días 8
- b) Los viernes a las 8:30
- c) Cada 30 minutos, 8 horas al día
- d) El 5 de agosto a las 0:30

<details>
<summary>Respuesta y explicación</summary>

**b) Los viernes a las 8:30**

1. Los campos van en orden: minuto `30`, hora `8`, día del mes `*`, mes `*`, día de la semana `5`.
2. La semana se cuenta desde el domingo, que es 0. El 5 es viernes.
3. Los asteriscos indican que no importa el día del mes ni el mes.

</details>

**5. Una aplicación del teléfono se cierra sola desde ayer. ¿Qué conviene hacer primero?**

- a) Reiniciar y buscar actualizaciones
- b) Restablecer de fábrica
- c) Hacer *rooting*
- d) Cambiar la batería

<details>
<summary>Respuesta y explicación</summary>

**a) Reiniciar y buscar actualizaciones**

1. Falla **una** aplicación, no todo el teléfono. Eso descarta en principio la batería.
2. Se empieza por lo que no borra datos y toma menos tiempo.
3. Restablecer de fábrica elimina todo y es el último paso. El *rooting* no repara y reduce la seguridad.

</details>

**6. Un programa que inicia con Windows impide usar el equipo. ¿Cómo se confirma que es la causa?**

- a) Con formato al disco
- b) Actualizando el BIOS
- c) Cambiando la memoria
- d) Iniciando en modo seguro

<details>
<summary>Respuesta y explicación</summary>

**d) Iniciando en modo seguro**

1. El modo seguro carga solo lo indispensable, sin los programas de inicio.
2. Si ahí el equipo funciona bien, el problema está en un programa o controlador adicional.
3. Se desactiva el sospechoso, se reinicia normalmente y se comprueba.

Las otras opciones hacen cambios importantes sin haber confirmado la causa.

</details>

## Para profundizar

- [Comandos de Windows, en Microsoft Learn](https://learn.microsoft.com/en-us/windows-server/administration/windows-commands/windows-commands)
- [Control de acceso en Windows, en Microsoft Learn](https://learn.microsoft.com/en-us/windows/security/identity-protection/access-control/access-control)
- [Manual de chmod](https://man7.org/linux/man-pages/man1/chmod.1.html) y [de crontab](https://man7.org/linux/man-pages/man5/crontab.5.html)
- [Carpetas de Linux](https://man7.org/linux/man-pages/man7/hier.7.html)
- [Aislamiento de aplicaciones en Android](https://source.android.com/docs/security/app-sandbox)

[Volver a la guía de la unidad](Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
