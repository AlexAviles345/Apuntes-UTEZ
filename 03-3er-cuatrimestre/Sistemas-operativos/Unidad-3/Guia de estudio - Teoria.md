# Unidad 3 — Línea de comandos

Moverse por el sistema, manejar archivos, combinar comandos y configurar la red desde la terminal.

## Tabla de Contenidos

1. [Terminal y shell](#1-terminal-y-shell)
2. [Partes de un comando](#2-partes-de-un-comando)
3. [Árbol de directorios](#3-árbol-de-directorios)
4. [Rutas](#4-rutas)
5. [Crear, copiar, mover y borrar](#5-crear-copiar-mover-y-borrar)
6. [Comodines](#6-comodines)
7. [Comillas y sustitución](#7-comillas-y-sustitución)
8. [Encadenar comandos e historial](#8-encadenar-comandos-e-historial)
9. [Editor nano](#9-editor-nano)
10. [Editor vi](#10-editor-vi)
11. [Obtener ayuda](#11-obtener-ayuda)
12. [Redirecciones](#12-redirecciones)
13. [Tuberías y filtros](#13-tuberías-y-filtros)
14. [Buscar texto con grep](#14-buscar-texto-con-grep)
15. [Buscar archivos](#15-buscar-archivos)
16. [Configurar la red](#16-configurar-la-red)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

Los ejemplos se probaron en Ubuntu 24.04 con Bash 5.2.

Algunos programas de esta guía no vienen instalados:

```bash
sudo apt install tree plocate traceroute
```

---

## 1. Terminal y shell

| Término | Qué es |
|---|---|
| **CLI** | Interfaz de texto. Se maneja con comandos |
| **GUI** | Interfaz gráfica, con ventanas e iconos |
| **Terminal** | Programa que muestra el texto y recibe el teclado |
| **Shell** | Programa que interpreta los comandos. El más común es **Bash** |
| **Prompt** | Texto que indica que puedes escribir |

```text
alex@servidor:~/tareas$
 │      │        │    └─ $ usuario normal, # administrador
 │      │        └────── carpeta actual
 │      └─────────────── nombre del equipo
 └────────────────────── usuario
```

**Ventajas de la CLI:** repite tareas en segundos, funciona a distancia, usa pocos recursos y guarda un historial de lo que hiciste.

---

## 2. Partes de un comando

```text
ls   -l --all   /etc
│    │          └─ argumento: sobre qué actúa
│    └──────────── opciones: cómo lo hace (-corta o --larga)
└───────────────── comando: qué hace
```

- Linux **distingue mayúsculas**: `Notas.txt` y `notas.txt` son archivos distintos.
- <kbd>Tab</kbd> completa nombres. <kbd>↑</kbd> repite comandos. <kbd>Ctrl</kbd>+<kbd>C</kbd> cancela.
- Las opciones cortas se pueden juntar: `ls -l -a` es igual a `ls -la`.

| Comando | Hace |
|---|---|
| `pwd` | Muestra la carpeta actual |
| `ls` | Lista el contenido. `-l` con detalle, `-a` con los ocultos |
| `cd` | Cambia de carpeta. Sin nada, va a tu carpeta personal |
| `cat` | Muestra un archivo |
| `echo` | Escribe un texto |
| `whoami` | Muestra tu usuario |
| `uname -r` | Versión del kernel |
| `which` | Dónde está un programa |
| `history` | Comandos anteriores |
| `sudo` | Ejecuta con permisos de administrador |

---

## 3. Árbol de directorios

Todo parte de la **raíz**, `/`. El estándar que lo organiza se llama **FHS**.

| Carpeta | Contiene |
|---|---|
| `/home` | Una carpeta por usuario |
| `/root` | Carpeta personal del administrador |
| `/etc` | Configuración del sistema |
| `/bin`, `/usr/bin` | Programas |
| `/var` | Datos que cambian: registros, bases de datos |
| `/tmp` | Archivos temporales. Se borran solos |
| `/dev` | Dispositivos, como discos |
| `/proc`, `/sys` | Información del kernel. No ocupan disco |

`ls -l` indica el tipo con el primer carácter: `d` carpeta, `-` archivo, `l` enlace.

---

## 4. Rutas

| Tipo | Empieza en | Ejemplo |
|---|---|---|
| **Absoluta** | `/` | `/home/alex/tareas/uno.txt` |
| **Relativa** | La carpeta actual | `tareas/uno.txt` |

| Atajo | Significa |
|---|---|
| `.` | Carpeta actual |
| `..` | Carpeta superior |
| `~` | Tu carpeta personal |
| `-` | En `cd -`, la carpeta anterior |

La absoluta funciona desde cualquier lugar. La relativa es más corta, pero depende de dónde estés.

---

## 5. Crear, copiar, mover y borrar

```bash
mkdir -p curso/unidad3/tareas     # crea también las carpetas intermedias
touch uno.txt dos.txt             # crea archivos vacíos
cp uno.txt copia.txt              # copia un archivo
cp -r curso respaldo              # copia una carpeta
mv uno.txt primero.txt            # cambia el nombre
mv primero.txt curso/             # mueve
rm dos.txt                        # borra un archivo
rm -r respaldo                    # borra una carpeta con todo
tree curso                        # muestra el árbol
```

| Opción | En `cp`, `mv` y `rm` |
|---|---|
| `-i` | Pregunta antes de reemplazar o borrar |
| `-v` | Muestra lo que va haciendo |
| `-f` | No pregunta |
| `-n` | En `cp` y `mv`, no reemplaza |

- `cp` y `mv` **reemplazan sin avisar** si el destino existe.
- `rm` **no usa papelera**. Antes de borrar con un comodín, prueba el mismo patrón con `ls`.
- `rm` sin `-r` no borra carpetas. Agregar `sudo` no cambia eso.
- La extensión no define el tipo de archivo. `file nombre` revisa el contenido.

---

## 6. Comodines

El shell los sustituye por los nombres que coinciden **antes** de ejecutar el comando.

| Patrón | Coincide con |
|---|---|
| `*` | Cualquier cantidad de caracteres, incluso ninguno |
| `?` | Exactamente un carácter |
| `[DP]` | Una D o una P |
| `[a-f]` | Una letra de ese rango |
| `[!DP]` | Un carácter que no sea D ni P |

| Ejemplo | Muestra |
|---|---|
| `echo D*` | Lo que empieza con D |
| `echo ??????` | Nombres de seis caracteres |
| `echo D*n*s` | Empieza con D, contiene una n y termina en s |
| `echo [!DP]*` | Lo que no empieza con D ni P |

Si nada coincide, el patrón queda tal cual: `echo Z*` escribe `Z*`.

---

## 7. Comillas y sustitución

| Forma | Efecto | `echo` muestra |
|---|---|---|
| `"Hoy: $(date +%Y)"` | Sustituye variables y comandos. No aplica comodines | `Hoy: 2026` |
| `'Hoy: $(date +%Y)'` | Todo es texto | `Hoy: $(date +%Y)` |
| `"Cuesta \$5"` | `\` quita el significado especial al siguiente carácter | `Cuesta $5` |

`$(comando)` pone el resultado de un comando dentro de otro. La forma antigua usa comillas invertidas: `` `comando` ``. Es mejor `$( )`, porque se lee bien y se puede anidar.

Pon comillas a los nombres con espacios: `cd "Mis documentos"`.

---

## 8. Encadenar comandos e historial

| Símbolo | El segundo comando se ejecuta |
|---|---|
| `a ; b` | Siempre |
| `a && b` | Solo si el primero **funcionó** |
| `a \|\| b` | Solo si el primero **falló** |

```bash
mkdir datos && cd datos
ls /no-existe || echo "No se encontró"
```

| Historial | Hace |
|---|---|
| `history 5` | Muestra los últimos cinco |
| `!!` | Repite el último |
| `!42` | Repite el número 42 |
| <kbd>Ctrl</kbd>+<kbd>R</kbd> | Busca mientras escribes |

El historial se guarda en un archivo de texto. **No escribas contraseñas dentro de un comando.**

---

## 9. Editor nano

Muestra los atajos en la parte inferior. `^` significa <kbd>Ctrl</kbd>.

| Tecla | Acción |
|---|---|
| <kbd>Ctrl</kbd>+<kbd>S</kbd> | Guardar |
| <kbd>Ctrl</kbd>+<kbd>O</kbd> | Guardar con otro nombre |
| <kbd>Ctrl</kbd>+<kbd>X</kbd> | Salir |
| <kbd>Ctrl</kbd>+<kbd>K</kbd> | Cortar la línea |
| <kbd>Ctrl</kbd>+<kbd>U</kbd> | Pegar |
| <kbd>Ctrl</kbd>+<kbd>W</kbd> | Buscar |

```bash
nano notas.txt
```

---

## 10. Editor vi

Está en casi todos los sistemas. Trabaja con **modos**.

```mermaid
stateDiagram-v2
    [*] --> Comando
    Comando --> Insertar: i, a, o
    Insertar --> Comando: Esc
    Comando --> Órdenes: dos puntos
    Órdenes --> Comando: Enter
```

| Insertar texto | |
|---|---|
| `i` / `a` | Antes / después del cursor |
| `I` / `A` | Al inicio / al final de la línea |
| `o` / `O` | En una línea nueva debajo / arriba |

| Modo comando | | Órdenes | |
|---|---|---|---|
| `h` `j` `k` `l` | Izquierda, abajo, arriba, derecha | `:w` | Guardar |
| `x` | Borrar un carácter | `:q` | Salir |
| `dw` | Borrar una palabra | `:wq` o `:x` | Guardar y salir |
| `dd` | Cortar la línea | `:q!` | Salir sin guardar |
| `yy` / `p` | Copiar la línea / pegar | `:n` | Siguiente archivo |
| `u` | Deshacer | `:N` | Archivo anterior |
| `r` | Reemplazar un carácter | `/palabra` | Buscar |

Si no sabes en qué modo estás, pulsa <kbd>Esc</kbd>.

---

## 11. Obtener ayuda

| Comando | Muestra |
|---|---|
| `ls --help` | Resumen de opciones |
| `man ls` | Manual completo. Se sale con `q` |
| `info ls` | Documentación por capítulos |
| `help cd` | Ayuda de los comandos internos de Bash |
| `man -k copiar` o `apropos` | Busca una palabra en los manuales |
| `man -f passwd` o `whatis` | Descripción de una línea |

El manual se divide en **secciones**. `man passwd` abre el comando, y `man 5 passwd` explica el archivo `/etc/passwd`.

---

## 12. Redirecciones

Cada programa tiene tres canales:

| Canal | N.º | Normalmente |
|---|---|---|
| Entrada (`stdin`) | 0 | Teclado |
| Salida (`stdout`) | 1 | Pantalla |
| Error (`stderr`) | 2 | Pantalla |

| Símbolo | Hace |
|---|---|
| `>` | Guarda la salida. **Borra lo que había** |
| `>>` | Agrega al final |
| `2>` | Guarda solo los errores |
| `> todo.txt 2>&1` | Guarda ambos en el mismo archivo |
| `&> todo.txt` | Lo mismo, solo en Bash |
| `<` | Lee la entrada de un archivo |

```bash
echo "línea 1" > notas.txt
echo "línea 2" >> notas.txt
ls /no-existe 2> errores.txt
tr 'a-z' 'A-Z' < notas.txt      # convierte a mayúsculas
```

El orden importa. En `2>&1 > archivo` los errores siguen saliendo en pantalla.

---

## 13. Tuberías y filtros

`|` envía la salida de un comando a la entrada del siguiente.

| Comando | Hace |
|---|---|
| `head -n 5` / `tail -n 5` | Primeras / últimas cinco líneas |
| `head -n -20` | Todas menos las últimas veinte |
| `tail -n +25` | Desde la línea 25 |
| `tail -f` | Sigue un archivo mientras crece |
| `less` | Muestra por páginas, con búsqueda. `more` es más limitado |
| `sort` / `uniq` | Ordena / quita repetidos seguidos |
| `cut -d: -f1` | Primera columna, separada por `:` |
| `wc -l` | Cuenta líneas |
| `nl` | Numera las líneas |

```bash
# Usuarios del sistema en orden alfabético
cut -d: -f1 /etc/passwd | sort | less
```

---

## 14. Buscar texto con grep

```bash
grep root /etc/passwd
```

| Opción | Hace |
|---|---|
| `-i` | Ignora mayúsculas |
| `-n` | Muestra el número de línea |
| `-v` | Muestra lo que **no** coincide |
| `-r` | Busca en todas las carpetas |
| `-E` | Activa las expresiones extendidas |

| Expresión | Coincide con |
|---|---|
| `^root` | Líneas que empiezan con root |
| `sync$` | Líneas que terminan en sync |
| `.y` | Cualquier carácter seguido de y |
| `[0-9]` | Un dígito |
| `[0-9]{3}` con `-E` | Tres dígitos seguidos |
| `sshd\|root` con `-E` | sshd o root |

Sin `-E`, los símbolos `|`, `{}`, `+` y `()` son texto normal. `egrep` hace lo mismo que `grep -E`, pero está en desuso.

---

## 15. Buscar archivos

| Comando | Cómo busca | Ventaja |
|---|---|---|
| `find` | Recorre las carpetas en ese momento | Siempre actualizado, con muchos filtros |
| `locate` | Consulta una lista guardada | Muy rápido, pero puede estar atrasado. Se actualiza con `sudo updatedb` |
| `whereis` | Rutas de programas y manuales | Directo para comandos |

```bash
find /etc -name "*.conf"        # por nombre
find . -mmin -5                 # modificados hace menos de 5 minutos
find /var -size +2M             # mayores de 2 MB
find . -type d                  # solo carpetas
```

Pon el patrón de `-name` entre comillas. Si no, el shell lo sustituye antes que `find`.

---

## 16. Configurar la red

| Término | Significado |
|---|---|
| **IP** | Número que identifica a un equipo en la red |
| **Máscara** | Indica qué direcciones pertenecen a la misma red |
| **Puerta de enlace** | Router que lleva a otras redes |
| **DNS** | Traduce nombres a direcciones IP |
| **DHCP** | Asigna esos datos automáticamente |

| Comando | Muestra o hace |
|---|---|
| `ip a` | Direcciones de cada adaptador. Sustituye a `ifconfig` |
| `ip route` | Puerta de enlace |
| `hostname -I` | Solo las direcciones |
| `ping -c 4 debian.org` | Si otro equipo responde |
| `traceroute debian.org` | Los routers del camino |
| `ssh usuario@equipo` | Abre una terminal en otro equipo |

**Para asignar una IP fija** hay tres formas:

| Herramienta | Dónde | Cómo |
|---|---|---|
| `nmtui` | Sistemas con NetworkManager | Menús en la terminal |
| `nmcli` | Sistemas con NetworkManager | `nmcli device` muestra los adaptadores |
| Netplan | Ubuntu Server | Archivo YAML en `/etc/netplan/` |

```yaml
network:
  version: 2
  ethernets:
    enp0s3:
      dhcp4: false
      addresses: [192.168.1.50/24]
      routes:
        - to: default
          via: 192.168.1.1
      nameservers:
        addresses: [1.1.1.1, 8.8.8.8]
```

```bash
sudo netplan try      # aplica y regresa a lo anterior si no confirmas
sudo netplan apply    # aplica de forma definitiva
```

En YAML la sangría se hace con **espacios**, nunca con tabuladores.

Los conceptos de direcciones IP están en [Fundamentos de redes](../../../01-1er-cuatrimestre/Fundamentos-de-redes/README.md).

---

## 17. Preguntas de repaso

<details>
<summary>1. Estás en <code>/home/alex/a/b</code>. ¿Qué carpeta es <code>../../c</code>?</summary>

`/home/alex/c`.

</details>

<details>
<summary>2. <code>rm Trabajos</code> responde «Is a directory». ¿Ayuda agregar <code>sudo</code>?</summary>

No. No es un problema de permisos. Falta `-r`.

</details>

<details>
<summary>3. ¿Qué diferencia hay entre <code>&gt;</code> y <code>&gt;&gt;</code>?</summary>

`>` reemplaza el contenido. `>>` agrega al final.

</details>

<details>
<summary>4. ¿Por qué <code>grep 'sshd|root' /etc/passwd</code> no encuentra nada?</summary>

Sin `-E` busca el texto literal `sshd|root`.

</details>

<details>
<summary>5. ¿Qué comando muestra las cinco líneas más recientes de un registro y sigue mostrando las nuevas?</summary>

`tail -n 5 -f archivo.log`

</details>

<details>
<summary>6. Cambias la red de un servidor remoto. ¿Por qué usar <code>netplan try</code>?</summary>

Si te equivocas y pierdes la conexión, regresa solo a la configuración anterior.

</details>

---

## 18. Para profundizar

- [Manual de Bash](https://www.gnu.org/software/bash/manual/bash.html)
- [Jerarquía de directorios, FHS](https://refspecs.linuxfoundation.org/FHS_3.0/fhs/index.html)
- [Manuales de Debian en línea](https://manpages.debian.org/)
- [Netplan](https://netplan.readthedocs.io/en/stable/)
- [ShellCheck, revisor de scripts](https://www.shellcheck.net/)

[Volver a la materia](../README.md)
