# Compresión y scripts

Dos prácticas guiadas individuales: empaquetar y comprimir archivos, y escribir los primeros scripts.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear, listar y extraer con `tar` | Cumple |
| Comprimir con `gzip`, `bzip2` y `zip` | Cumple |
| Crear un script y ejecutarlo de tres formas | Cumple |
| Usar ciclos `for` | Cumple |

## Primera parte: compresión

```bash
mkdir mybackups
tar -cvf mybackups/udev.tar /etc/udev          # crea
tar -tvf mybackups/udev.tar                    # lista
tar -zcvf mybackups/udev.tar.gz /etc/udev      # crea comprimido
ls -lh mybackups
cd mybackups
tar -xvf udev.tar.gz                           # extrae
tar -rvf udev.tar /etc/hosts                   # agrega un archivo

cp /usr/share/dict/words .
gzip words          # crea words.gz y quita words
gunzip words.gz     # lo recupera
bzip2 words
bunzip2 words.bz2
zip words.zip words

zip -r udev.zip /etc/udev
unzip -l udev.zip   # lista
rm -r etc
unzip udev.zip      # extrae
```

`tar` quita la `/` inicial de las rutas. Por eso `/etc/udev` se extrae como `etc/udev` dentro de la carpeta actual y no toca el sistema.

## Segunda parte: scripts

| Forma de ejecutar | Requiere |
|---|---|
| `bash sample.sh` | Nada |
| `./sample.sh` | Permiso de ejecución: `chmod a+x sample.sh` |
| `sample.sh` | Estar en una carpeta de `PATH`, como `~/bin` |

```bash
for name in /etc/passwd /etc/hosts /etc/group; do wc $name; done

for num in `seq 1 12`; do touch test$num; done     # crea test1 … test12
```

## Revisión del trabajo

**Resultado:** Cumple. Completa las dos prácticas.
**Comprobado con:** ejecución en Ubuntu 24.04 de `tar`, `gzip`, los tres modos de ejecutar un script y los dos ciclos. `bzip2` y `zip` se revisaron leyendo los comandos. El contenido de tres scripts no aparece en la evidencia.

### Lo que está bien

- Compara el tamaño antes y después de comprimir.
- Lista cada paquete antes de extraerlo.
- Prueba el script en cada etapa, así se ve qué agrega cada permiso.

### Mejoras opcionales

- Guardar el contenido de `drive.sh`, `check.sh` y `num.sh`. La evidencia solo muestra que se crearon y se ejecutaron.
- Usar `gzip -k` para conservar el original.
- Usar `{1..12}` en lugar de `` `seq 1 12` ``. Bash lo resuelve sin otro programa.
- Escribir `"$name"` entre comillas. Sin ellas, una ruta con espacios se divide.

## Conceptos para repasar

- [Empaquetar y comprimir](../../Guia%20de%20estudio%20-%20Teoria.md#7-empaquetar-y-comprimir)
- [Scripts](../../Guia%20de%20estudio%20-%20Teoria.md#12-scripts)

[Volver a los trabajos](../README.md)
