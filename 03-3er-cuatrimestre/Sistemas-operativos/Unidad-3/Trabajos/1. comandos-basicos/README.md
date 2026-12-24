# Comandos básicos

Práctica individual: crear cinco carpetas con archivos y consultarlas desde la terminal.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear una carpeta principal con cinco dentro | Cumple |
| Dos archivos en cada una | Cumple |
| Listar una carpeta, y varias a la vez | Cumple |
| Mostrar el historial | Cumple |

## Comandos

```bash
mkdir Actividad1_Alexandro
cd Actividad1_Alexandro
mkdir Descargas Escritorio Musica Videos Imagenes

cd Descargas
touch Minecraft.txt
touch Valorant.jpg
cd ..

cd Escritorio
touch Notas.txt
touch Horarios.txt
cd ..

cd Musica
touch Vaca_Lola.mp3 Yellow.mp3
cd ..

cd Videos
cat > Mensaje.mp4          # escribe texto y termina con Ctrl+D
cat > Instrucciones.mp4
cd ..

cd Imagenes
touch Bacalao.jpg Transformer.png
cd ..

ls Descargas
ls Musica
ls Descargas Musica
history
```

Con dos carpetas, `ls` muestra el nombre de cada una:

```text
Descargas:
Minecraft.txt  Valorant.jpg

Musica:
Vaca_Lola.mp3  Yellow.mp3
```

## Revisión del trabajo

**Resultado:** Cumple. Las carpetas y los archivos quedan creados.
**Comprobado con:** ejecución de los comandos en Ubuntu 24.04.

### Lo que está bien

- Usa un solo `mkdir` para cinco carpetas y un solo `touch` para dos archivos.
- Muestra tres formas de crear un archivo: `touch` con uno, `touch` con varios y `cat >`.
- Revisa cada paso con `ls`.

### Mejoras opcionales

- Evitar entrar y salir de cada carpeta. Una ruta relativa basta:

  ```bash
  touch Descargas/{Minecraft.txt,Valorant.jpg} Musica/{Vaca_Lola,Yellow}.mp3
  ```

- Usar extensiones que correspondan. Los `.mp4` contienen texto, y `file Mensaje.mp4` responde `ASCII text`. La extensión no cambia el contenido.

## Conceptos para repasar

- [Partes de un comando](../../Guia%20de%20estudio%20-%20Teoria.md#2-partes-de-un-comando)
- [Crear, copiar, mover y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#5-crear-copiar-mover-y-borrar)

[Volver a los trabajos](../README.md)
