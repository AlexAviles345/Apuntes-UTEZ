# Directorios y ficheros

Dos prácticas individuales con rutas absolutas y relativas, copias, cambios de nombre y borrado.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear una estructura de carpetas con un solo comando | Cumple |
| Crear archivos en cada nivel | Cumple |
| Copiar, mover y cambiar nombres | Cumple |
| Borrar una carpeta con contenido | Cumple |
| Borrar el archivo original de `/tmp` | No cumple |

## Primera práctica

```bash
mkdir -p Documents/Materias/SisOp/Unidad3/Actividades
tree

cd Documents/Materias
touch Quimica.txt Matematicas.txt Historia.txt
cd SisOp
touch Ubuntu.txt Arch.txt Kali.txt
cd Unidad3
touch tema1.txt tema2.txt tema3.txt
cd Actividades
touch actividad.txt actividad2.txt actividad3.txt
cd ..

mv Actividades Trabajos     # cambia el nombre
rm Trabajos                 # falla: es una carpeta
sudo rm Trabajos            # falla por lo mismo
rm -r Trabajos              # funciona
```

## Segunda práctica

```bash
mkdir -p Documentos/3ercuatri/Clases/Linux/Actividades/Semana6
cd /tmp
sudo vi filecopy.txt
cp filecopy.txt /home/alex/Documentos/3ercuatri/Clases/Linux/Actividades/Semana6
cd /home/alex/Documentos/3ercuatri/Clases/Linux/Actividades/Semana6

mv filecopy.txt filetmp.txt
touch ../ManualISO.docx       # un nivel arriba
vi ../../../fileVI.txt        # tres niveles arriba
rm /tmp/filecopy.txt          # pregunta y queda sin confirmar
cd
tree Documentos
history > historial.txt
```

```text
Documentos
└── 3ercuatri
    └── Clases
        ├── fileVI.txt
        └── Linux
            └── Actividades
                ├── ManualISO.docx
                └── Semana6
                    └── filetmp.txt

5 directories, 3 files
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las dos estructuras son correctas. El archivo de `/tmp` no se borró.
**Comprobado con:** ejecución de los comandos en Ubuntu 24.04. El caso de `/tmp` se revisó en la captura.

### Lo que está bien

- `mkdir -p` crea cinco niveles de una vez.
- Combina rutas absolutas y relativas, y las usa bien en `../../../fileVI.txt`.
- Guarda el historial en un archivo con `>`.

### Errores y cómo corregirlos

> **El archivo de `/tmp` no se borra.**
> **Por qué está mal:** se creó con `sudo vi`, así que pertenece a `root`. Al borrarlo, `rm` pregunta «remove write-protected regular file» y no se contesta. Tampoco funcionaría respondiendo que sí: en `/tmp` cada usuario solo puede borrar sus propios archivos.
> **Cómo mejorarlo:** crearlo sin `sudo`, porque cualquiera puede escribir en `/tmp`. Para borrar el que ya existe se usa `sudo rm /tmp/filecopy.txt`.

> **Agrega `sudo` cuando `rm` falla.**
> **Por qué está mal:** el mensaje era «Is a directory». No faltaban permisos, faltaba `-r`. Usar `sudo` sin leer el error puede borrar algo importante.
> **Cómo mejorarlo:** leer el mensaje primero. `rmdir` borra carpetas vacías y `rm -r` las que tienen contenido.

> **Busca en `/temp` tres veces.**
> **Por qué está mal:** la carpeta se llama `/tmp`. El sistema respondió «No such file or directory» en cada intento.
> **Cómo mejorarlo:** completar con <kbd>Tab</kbd>. Si no completa, la ruta no existe.

### Mejoras opcionales

- Usar `actividad1.txt` en lugar de `actividad.txt`, para que la serie sea 1, 2 y 3.
- Crear series con llaves: `touch tema{1..3}.txt`.
- Usar `~` en lugar de `/home/alex`. Así sirve para cualquier usuario.

## Conceptos para repasar

- [Rutas](../../Guia%20de%20estudio%20-%20Teoria.md#4-rutas)
- [Crear, copiar, mover y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#5-crear-copiar-mover-y-borrar)
- [Sticky bit y carpetas compartidas](../../../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-permisos-especiales)

[Volver a los trabajos](../README.md)
