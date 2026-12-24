# Unidad 4 — Administración de Linux

Usuarios, permisos, compresión, paquetes, procesos, servicios y scripts.

## Tabla de Contenidos

1. [Usuarios y grupos](#1-usuarios-y-grupos)
2. [Administrar grupos](#2-administrar-grupos)
3. [Administrar usuarios](#3-administrar-usuarios)
4. [Privilegios con sudo](#4-privilegios-con-sudo)
5. [Permisos de archivos](#5-permisos-de-archivos)
6. [Permisos especiales](#6-permisos-especiales)
7. [Empaquetar y comprimir](#7-empaquetar-y-comprimir)
8. [Paquetes de software](#8-paquetes-de-software)
9. [Procesos y memoria](#9-procesos-y-memoria)
10. [Servicios](#10-servicios)
11. [Instalar MySQL en un servidor](#11-instalar-mysql-en-un-servidor)
12. [Scripts](#12-scripts)
13. [Scripts que manejan errores](#13-scripts-que-manejan-errores)
14. [Preguntas de repaso](#14-preguntas-de-repaso)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Usuarios y grupos

Linux es multiusuario. Cada archivo y cada proceso pertenece a alguien.

| Tipo de cuenta | UID habitual | Uso |
|---|---|---|
| `root` | 0 | Puede hacer todo |
| De sistema | 1 a 999 | Servicios, como un servidor web |
| Normal | 1000 en adelante | Personas |

| Grupo | Qué es |
|---|---|
| **Primario** | Uno por usuario. Es el grupo de los archivos que crea |
| **Secundario** | Los demás a los que pertenece. Dan acceso adicional |

| Archivo | Formato de cada línea |
|---|---|
| `/etc/passwd` | `usuario:x:UID:GID:comentario:carpeta:shell` |
| `/etc/group` | `grupo:x:GID:miembros` |
| `/etc/shadow` | `usuario:contraseña cifrada:fechas…` Solo lo lee `root` |

```bash
id                      # tu UID y tus grupos
groups                  # solo los nombres
getent passwd alex      # la línea de un usuario
who                     # quién está conectado
last                    # últimos inicios de sesión
```

---

## 2. Administrar grupos

```bash
sudo groupadd desarrollo            # crea con el siguiente GID libre
sudo groupadd -g 1500 soporte       # crea con un GID específico
sudo groupmod -n ayuda soporte      # cambia el nombre
sudo groupdel ayuda                 # elimina
getent group desarrollo             # comprueba
```

No se puede eliminar un grupo mientras sea el primario de un usuario.

---

## 3. Administrar usuarios

| | `useradd` | `adduser` |
|---|---|---|
| Disponible en | Todas las distribuciones | Debian y Ubuntu. En Red Hat es otro nombre de `useradd` |
| Carpeta personal | Solo con `-m` en Debian y Ubuntu | La crea |
| Contraseña | No la pide | La pide |

```bash
sudo useradd -m -s /bin/bash -c "Ana Ruiz" ana    # con carpeta y Bash
sudo passwd ana                                    # contraseña
sudo usermod -aG desarrollo ana                    # agrega a un grupo
sudo userdel -r ana                                # elimina con su carpeta
```

| Opción | Hace |
|---|---|
| `-m` | Crea la carpeta personal |
| `-s` | Define el shell |
| `-u` | UID específico |
| `-g` / `-G` | Grupo primario / secundarios |
| `-c` | Comentario, normalmente el nombre |

> **`usermod -G` sin `-a` reemplaza todos los grupos.** Si con eso te quitas de `sudo`, pierdes los permisos de administrador. Usa siempre `-aG`.

El cambio de grupo aplica la próxima vez que esa persona inicie sesión.

---

## 4. Privilegios con sudo

`sudo` ejecuta **un** comando como `root` y lo registra. Es más seguro que trabajar siempre como `root`.

| Distribución | Grupo que da permiso |
|---|---|
| Debian y Ubuntu | `sudo` |
| Red Hat y derivadas | `wheel` |

```bash
sudo usermod -aG sudo ana
```

Las reglas detalladas están en `/etc/sudoers`. Se edita **solo con `visudo`**, que revisa la sintaxis antes de guardar. Un error ahí deja a todos sin `sudo`.

`su -` cambia a la cuenta de `root`. Pide la contraseña de `root`, no la tuya.

---

## 5. Permisos de archivos

```text
-rwxr-x--- 1 ana desarrollo 120 jun 25 21:54 script.sh
│└┬┘└┬┘└┬┘    │      │
│ │  │  │     │      └─ grupo
│ │  │  │     └──────── dueño
│ │  │  └── otros
│ │  └───── grupo
│ └──────── dueño
└────────── tipo
```

| Permiso | Valor | En un archivo | En una carpeta |
|---|---|---|---|
| `r` | 4 | Leerlo | Listar los nombres |
| `w` | 2 | Modificarlo | Crear y borrar dentro |
| `x` | 1 | Ejecutarlo | Entrar |

**Forma numérica.** Se suman los valores de cada grupo:

| Número | Permisos | Uso común |
|---|---|---|
| `755` | `rwxr-xr-x` | Programas y carpetas |
| `644` | `rw-r--r--` | Archivos normales |
| `600` | `rw-------` | Llaves privadas |
| `750` | `rwxr-x---` | Carpeta de un equipo |

**Forma simbólica.** Se indica a quién, qué operación y qué permiso:

| A quién | Operación |
|---|---|
| `u` dueño, `g` grupo, `o` otros, `a` todos | `+` agrega, `-` quita, `=` deja exactamente ese |

```bash
chmod u+x script.sh         # el dueño puede ejecutar
chmod g=r,o= notas.txt      # grupo solo lee, otros nada
chmod 750 carpeta
sudo chown ana:desarrollo notas.txt    # dueño y grupo
sudo chgrp -R desarrollo carpeta       # solo el grupo, con todo su contenido
```

- Para borrar un archivo importa el permiso `w` de la **carpeta**, no el del archivo.
- `chmod 777` permite que cualquiera lo modifique. Casi nunca es la solución.
- Solo `root` puede cambiar el dueño.

---

## 6. Permisos especiales

| Permiso | Se ve como | Efecto |
|---|---|---|
| **Sticky bit** | `drwxrwxrwt` | Cada quien borra solo sus archivos. Lo usa `/tmp` |
| **setgid** en carpeta | `drwxrws---` | Lo nuevo hereda el grupo de la carpeta |
| **setuid** | `-rwsr-xr-x` | El programa se ejecuta como su dueño. Lo usa `passwd` |

```bash
sudo chmod 2770 /srv/equipo     # carpeta compartida por un grupo
sudo chmod 1777 /srv/publica    # todos escriben, nadie borra lo ajeno
```

`umask` define los permisos que se **quitan** al crear. Con `022`, un archivo nace con `644` y una carpeta con `755`.

---

## 7. Empaquetar y comprimir

**Empaquetar** junta varios archivos en uno. **Comprimir** reduce su tamaño. `tar` empaqueta y puede comprimir en el mismo paso.

| Letra de `tar` | Hace |
|---|---|
| `c` / `x` / `t` | Crear / extraer / listar |
| `f` | El nombre del archivo. Va al final del grupo |
| `v` | Muestra cada archivo |
| `z` / `j` / `J` | Comprime con gzip / bzip2 / xz |
| `r` | Agrega archivos. No funciona si está comprimido |
| `-C` | Carpeta de trabajo |

```bash
tar -czf proyecto.tar.gz proyecto/       # crear y comprimir
tar -tzf proyecto.tar.gz                 # listar, sin extraer
tar -xzf proyecto.tar.gz -C /tmp         # extraer en otra carpeta
```

| Herramienta | Extensión | Característica |
|---|---|---|
| `gzip` | `.gz` | Rápido y universal |
| `bzip2` | `.bz2` | Comprime más, más lento |
| `xz` | `.xz` | El que más comprime de los tres |
| `zip` | `.zip` | Empaqueta y comprime. Compatible con Windows |

- `gzip archivo` **reemplaza** el original. Con `-k` lo conserva.
- `gzip -r carpeta` comprime cada archivo por separado. No crea un solo paquete.
- Lista el contenido antes de extraer. Puede traer muchos archivos sueltos.

---

## 8. Paquetes de software

Un gestor descarga programas, comprueba su firma, instala lo que necesitan y los actualiza.

| Tarea | Debian y Ubuntu | Red Hat y derivadas |
|---|---|---|
| Actualizar la lista | `sudo apt update` | Automático |
| Actualizar programas | `sudo apt upgrade` | `sudo dnf upgrade` |
| Instalar | `sudo apt install vlc` | `sudo dnf install vlc` |
| Quitar | `sudo apt remove vlc` | `sudo dnf remove vlc` |
| Quitar con su configuración | `sudo apt purge vlc` | — |
| Quitar lo que ya no se usa | `sudo apt autoremove` | `sudo dnf autoremove` |
| Buscar | `apt search vlc` | `dnf search vlc` |
| Instalar un archivo local | `sudo apt install ./vlc.deb` | `sudo dnf install ./vlc.rpm` |

`dpkg` y `rpm` trabajan a un nivel más bajo y no resuelven dependencias. Si `dpkg -i` deja algo a medias, se arregla con `sudo apt --fix-broken install`.

---

## 9. Procesos y memoria

Un **proceso** es un programa en ejecución. Tiene un número, el **PID**, y un padre, el **PPID**.

```bash
ps aux                    # todos los procesos
ps aux | grep java        # filtrar
top                       # en vivo
free -h                   # memoria
kill 1993                 # pide al proceso que termine
kill -9 1993              # lo termina a la fuerza
pkill -f mi-programa      # por nombre
```

| Tecla en `top` | Hace |
|---|---|
| `P` / `M` | Ordena por procesador / memoria |
| `k` | Termina un proceso |
| `r` | Cambia su prioridad |
| `q` | Sale |

Prueba primero `kill` normal. Con `-9` el programa no puede guardar ni cerrar sus archivos.

En `free -h` mira la columna **available**. La memoria en `buff/cache` se libera cuando hace falta.

---

## 10. Servicios

Un **servicio** o *demonio* es un programa que trabaja en segundo plano. Los administra **systemd** con `systemctl`.

| Comando | Hace |
|---|---|
| `systemctl status nginx` | Estado y últimos mensajes |
| `sudo systemctl start nginx` | Inicia ahora |
| `sudo systemctl stop nginx` | Detiene ahora |
| `sudo systemctl restart nginx` | Reinicia |
| `sudo systemctl reload nginx` | Vuelve a leer la configuración sin cortar conexiones |
| `sudo systemctl enable --now nginx` | Lo inicia con el sistema, y también en este momento |
| `systemctl list-units --type=service` | Lista los activos |
| `journalctl -u nginx -e` | Registro completo |

`start` y `enable` son distintos. Un servicio puede estar iniciado y no arrancar al reiniciar el equipo.

---

## 11. Instalar MySQL en un servidor

```bash
sudo apt update
sudo apt install mysql-server
sudo systemctl enable --now mysql
sudo mysql_secure_installation     # quita cuentas y bases de prueba
sudo mysql
```

```sql
CREATE DATABASE escuela;
CREATE USER 'app'@'localhost' IDENTIFIED BY '<escribe-una-contraseña>';
GRANT SELECT, INSERT, UPDATE, DELETE ON escuela.* TO 'app'@'localhost';
```

**Para conectarse desde otro equipo** hay que cambiar tres cosas:

1. `bind-address = 0.0.0.0` en `/etc/mysql/mysql.conf.d/mysqld.cnf`, y reiniciar.
2. Un usuario con el origen permitido: `'app'@'192.168.1.%'`.
3. El cortafuegos, **solo para la red que lo necesita**:

```bash
sudo ufw allow from 192.168.1.0/24 to any port 3306 proto tcp
sudo ss -tlnp | grep 3306      # comprueba en qué dirección escucha
```

Un puerto 3306 abierto a todo Internet recibe ataques en minutos. Desde fuera es mejor un túnel SSH:

```bash
ssh -L 3307:localhost:3306 usuario@servidor
```

Usuarios y permisos se explican en [Base de datos para aplicaciones](../../Base-de-datos-para-aplicaciones/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

---

## 12. Scripts

Un archivo de texto con comandos. La primera línea, el **shebang**, indica quién lo interpreta.

```bash
#!/bin/bash
nombre="Ana"                 # sin espacios alrededor de =
echo "Hola, $nombre"
echo "Primer argumento: $1"
echo "Hoy es $(date +%Y-%m-%d)"
```

```bash
chmod +x saludo.sh
./saludo.sh prueba
```

El `./` es necesario porque la carpeta actual no está en `PATH`. Si mueves el script a una carpeta que sí lo esté, como `~/bin`, se ejecuta solo por su nombre.

**Condicional**

```bash
if [ -f "$1" ]; then
    echo "Existe"
elif [ -d "$1" ]; then
    echo "Es una carpeta"
else
    echo "No se encontró"
fi
```

| Prueba | Verdadera si |
|---|---|
| `-f` / `-d` / `-e` | Es archivo / es carpeta / existe |
| `-z "$x"` | El texto está vacío |
| `"$a" = "$b"` | Los textos son iguales |
| `-eq` `-ne` `-lt` `-gt` `-le` `-ge` | Comparan números |

Los espacios dentro de `[ ]` son obligatorios.

**Ciclos**

```bash
for archivo in *.txt; do
    echo "$archivo"
done

for n in {1..3}; do
    touch "prueba$n"
done

contador=0
while [ "$contador" -lt 3 ]; do
    contador=$((contador + 1))
    echo "$contador"
done
```

Escribe las variables entre comillas dobles. Sin ellas, un nombre con espacios se divide en dos.

---

## 13. Scripts que manejan errores

Cada comando termina con un código: **0** si funcionó, otro número si falló. `$?` guarda solo el del **último**.

```bash
cp datos.txt respaldo/
rm datos.txt
if [ $? -eq 0 ]; then        # revisa rm, no cp
    echo "Listo"
fi
```

Lo correcto es preguntar por el comando que importa:

```bash
if cp datos.txt respaldo/; then
    echo "Copiado"
else
    echo "No se pudo copiar" >&2
    exit 1
fi
```

| Herramienta | Efecto |
|---|---|
| `set -e` | Termina el script si un comando falla |
| `set -u` | Marca error si se usa una variable sin definir |
| `set -o pipefail` | Una tubería falla si falla cualquiera de sus partes |
| `exit 1` | Avisa a quien ejecutó el script que hubo un error |
| `>&2` | Envía el mensaje al canal de errores |

`set -euo pipefail` al inicio activa las tres.

---

## 14. Preguntas de repaso

<details>
<summary>1. ¿Qué permisos da <code>chmod 640</code>?</summary>

`rw-r-----`. El dueño lee y escribe, el grupo lee y los demás nada.

</details>

<details>
<summary>2. Creas un usuario con <code>useradd luis</code> en Ubuntu y no puede entrar. ¿Qué falta?</summary>

La contraseña, con `sudo passwd luis`. Tampoco tiene carpeta personal, porque faltó `-m`.

</details>

<details>
<summary>3. Un archivo es de <code>root</code> y no puedes modificarlo, pero está en tu carpeta. ¿Puedes borrarlo?</summary>

Sí. Borrar depende del permiso de escritura en la carpeta. En `/tmp` no podrías, por el sticky bit.

</details>

<details>
<summary>4. ¿Por qué <code>tar -rf</code> falla con un <code>.tar.gz</code>?</summary>

No se puede agregar a un paquete comprimido. Hay que descomprimirlo, agregar y volver a comprimir.

</details>

<details>
<summary>5. Reinicias el servidor y MySQL no arranca, aunque ayer funcionaba. ¿Qué revisas?</summary>

`systemctl is-enabled mysql`. Si dice `disabled`, falta `enable`. Si dice `enabled`, el motivo está en `journalctl -u mysql`.

</details>

<details>
<summary>6. Un script hace tres pasos y revisa <code>$?</code> al final. ¿Qué sabe con eso?</summary>

Solo si funcionó el tercer paso.

</details>

---

## 15. Para profundizar

- [useradd en Debian](https://manpages.debian.org/bookworm/passwd/useradd.8.en.html)
- [Manual de GNU tar](https://www.gnu.org/software/tar/manual/tar.html)
- [systemctl](https://manpages.debian.org/bookworm/systemd/systemctl.1.en.html)
- [Manual de Bash](https://www.gnu.org/software/bash/manual/bash.html)
- [ShellCheck, revisor de scripts](https://www.shellcheck.net/)

[Volver a la materia](../README.md)
