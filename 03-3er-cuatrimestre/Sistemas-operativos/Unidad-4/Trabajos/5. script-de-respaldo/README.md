# Script de respaldo

Script individual de Bash que empaqueta una carpeta, la comprime y la guarda en otra.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Empaquetar y comprimir una carpeta | Cumple |
| Mover el resultado a la carpeta de respaldos | Cumple |
| Avisar si funcionó o falló | No cumple, siempre dice que funcionó |

## Cómo funciona

```mermaid
flowchart LR
    A["proyecto/"] -->|tar| B["paquete.tar"]
    B -->|gzip| C["paquete.tar.gz"]
    C -->|mv| D["respaldo/"]
    B -->|rm| E["Se borra"]
```

[prueba.sh](prueba.sh) espera esta estructura:

```text
├── proyecto/     # lo que se respalda
├── respaldo/     # donde se guarda
└── scripts/
    └── prueba.sh
```

## Ejecución

```bash
mkdir proyecto respaldo
cd scripts
chmod +x prueba.sh
./prueba.sh
```

```text
Creando empaquetado
tar: Removing leading `../' from member names
../proyecto/proyecto1.pdf
../proyecto/proyecto2.pdf
Creando comprimido
paquete.tar:     98.8% -- created paquete.tar.gz
Respaldo realizado exitosamente
```

El aviso `Removing leading` no es un error. `tar` guarda las rutas sin `../` para que se puedan extraer en cualquier lugar.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Respalda bien si todo está en su lugar. Si algo falla, informa éxito y puede reemplazar un respaldo bueno por uno vacío.
**Comprobado con:** ejecución en Ubuntu 24.04 con cuatro casos: normal, sin la carpeta `proyecto`, sin la carpeta `respaldo` y desde otra ubicación.

### Lo que está bien

- Ordena los pasos con claridad y muestra un mensaje en cada uno.
- Borra el archivo intermedio.
- Intenta comprobar el resultado, algo que muchos scripts omiten.

### Errores y cómo corregirlos

> **Dice «exitosamente» aunque el respaldo falle.** [prueba.sh](prueba.sh), línea 11.
> **Por qué está mal:** `$?` guarda el resultado del **último** comando, que es `rm paquete.tar`. No revisa `tar`, `gzip` ni `mv`. Sin la carpeta `proyecto`, `tar` crea un paquete vacío y el script informa éxito.
> **Cómo mejorarlo:** preguntar por el comando que importa: `if tar …; then`.

> **Cada respaldo reemplaza al anterior.** [prueba.sh](prueba.sh), línea 8.
> **Por qué está mal:** el nombre siempre es `paquete.tar.gz`. Junto con el error anterior, un paquete vacío borra el único respaldo bueno.
> **Cómo mejorarlo:** agregar la fecha al nombre.

> **Omite los archivos ocultos.** [prueba.sh](prueba.sh), línea 4.
> **Por qué está mal:** `*` no incluye los nombres que empiezan con punto. Se pierden `.env` o la carpeta `.git`.
> **Cómo mejorarlo:** respaldar la carpeta completa, no su contenido.

> **Solo funciona desde la carpeta `scripts`.** [prueba.sh](prueba.sh), líneas 4 y 8.
> **Por qué está mal:** `../proyecto` depende de dónde se ejecuta. Una tarea programada empezaría en otra carpeta.
> **Cómo mejorarlo:** calcular la ruta a partir de la ubicación del script.

Versión corregida:

```bash
#!/bin/bash
# Respalda la carpeta proyecto en respaldo/, con la fecha en el nombre.
# Uso: ./respaldo.sh   (se puede ejecutar desde cualquier carpeta)
set -euo pipefail

base="$(cd "$(dirname "$0")/.." && pwd)"
origen="$base/proyecto"
destino="$base/respaldo"
archivo="$destino/proyecto_$(date +%Y-%m-%d_%H%M%S).tar.gz"
parcial="$archivo.parcial"

if [ ! -d "$origen" ]; then
    echo "Error: no existe la carpeta $origen" >&2
    exit 1
fi

mkdir -p "$destino"
trap 'rm -f "$parcial"' EXIT

# El archivo solo recibe su nombre final si se creó completo y se puede leer.
if tar -czf "$parcial" -C "$base" proyecto && tar -tzf "$parcial" > /dev/null; then
    mv "$parcial" "$archivo"
    echo "Respaldo realizado: $archivo"
else
    echo "Error al crear el respaldo" >&2
    exit 1
fi
```

Se probó con el caso normal, sin la carpeta de origen, con un archivo sin permiso de lectura y con el destino protegido. En los tres últimos termina con código 1 y conserva los respaldos anteriores. El paquete se extrajo y su contenido es idéntico al original.

### Mejoras opcionales

- Programarlo cada noche con `crontab -e`:

  ```text
  0 2 * * * /home/usuario/scripts/respaldo.sh
  ```

- Borrar los respaldos con más de 30 días, agregando esta línea al final del script:

  ```bash
  find "$destino" -name 'proyecto_*.tar.gz' -mtime +30 -delete
  ```

- Guardar una copia en otro equipo. Si el disco falla, se pierden los dos.
- Quitar `-r` de `gzip`. Solo sirve para carpetas.

## Conceptos para repasar

- [Empaquetar y comprimir](../../Guia%20de%20estudio%20-%20Teoria.md#7-empaquetar-y-comprimir)
- [Scripts que manejan errores](../../Guia%20de%20estudio%20-%20Teoria.md#13-scripts-que-manejan-errores)

[Volver a los trabajos](../README.md)
