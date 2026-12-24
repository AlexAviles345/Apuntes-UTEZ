# Examen de recuperación: herencia y polimorfismo

Modelo de los tipos de archivo de una computadora con una superclase y tres subclases. Se resolvió con diagramas, sin código.

## Objetivo

Explicar la herencia y el polimorfismo con un ejemplo propio. El objetivo se deduce de las respuestas.

| Requisito | Respuesta | Estado |
|---|---|---|
| Describir la herencia | `Archivo` reúne lo que comparten los archivos y las subclases agregan lo suyo | Cumple |
| Representar la herencia | Diagrama con `Archivo`, `PDF`, `MP3` y `PNG` | Cumple |
| Describir y representar el polimorfismo | Dos objetos por cada clase, con valores distintos | No cumple |

## Cómo se resolvió

```mermaid
classDiagram
    class Archivo {
        -nombre
        -tamaño
        -fechaDeCreacion
        -rutaDeAcceso
        +obtenerInformacion()
        +abrirArchivo()
        +cerrarArchivo()
        +borrarArchivo()
    }
    class PDF {
        -numeroPaginas
        -numeroLetras
        -numeroPalabras
        -permisosDeAcceso
        -codificacionPDF
        +copiarTexto()
        +contarNumPalabras()
        +contarNumLetras()
        +leerTexto()
    }
    class MP3 {
        -artista
        -duración
        -album
        -género
        +reproducirAudio()
        +pausarAudio()
        +analizarEspectrograma()
        +escucharAudio()
    }
    class PNG {
        -resolución
        -contraste
        -transparencia
        -saturación
        +acercarImagen()
        +alejarImagen()
        +recortarImagen()
        +rotarImagen()
        +verImagen()
    }
    Archivo <|-- PDF
    Archivo <|-- MP3
    Archivo <|-- PNG
```

Los tres tipos tienen nombre, tamaño, fecha y ruta, y todos se pueden abrir, cerrar o borrar. Eso va en `Archivo`. El artista solo tiene sentido en una canción y las páginas solo en un documento, por eso quedan en cada subclase.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** revisión de los diagramas. La versión corregida se compiló y ejecutó.

### Lo que está bien

- La superclase tiene solo lo que comparten todos los archivos.
- Cada subclase agrega atributos y métodos propios.
- La frase «un PDF es un archivo» confirma que la herencia es correcta.

### Errores y cómo corregirlos

> **Crear objetos con valores distintos no es polimorfismo.**
> **Por qué está mal:** la respuesta muestra dos canciones, dos documentos y dos imágenes. Cada pareja usa exactamente los mismos métodos. Eso demuestra la relación entre clase y objeto.
> **Cómo mejorarlo:** el modelo ya tiene el método ideal, `abrirArchivo()`. Los tres tipos se abren, pero cada uno de forma distinta: el PDF muestra texto, el MP3 suena y el PNG se ve.

Con ese cambio, la respuesta completa es:

```java
abstract class Archivo {
    private final String nombre;

    Archivo(String nombre) {
        this.nombre = nombre;
    }

    String getNombre() {
        return nombre;
    }

    abstract void abrirArchivo();
}

class PDF extends Archivo {
    PDF(String nombre) {
        super(nombre);
    }

    @Override
    void abrirArchivo() {
        System.out.println("Mostrando el texto de " + getNombre());
    }
}

class MP3 extends Archivo {
    MP3(String nombre) {
        super(nombre);
    }

    @Override
    void abrirArchivo() {
        System.out.println("Reproduciendo " + getNombre());
    }
}

public class Explorador {
    public static void main(String[] args) {
        Archivo[] archivos = {new PDF("apuntes.pdf"), new MP3("cancion.mp3")};
        for (Archivo a : archivos) {
            a.abrirArchivo();
        }
    }
}
```

```text
Mostrando el texto de apuntes.pdf
Reproduciendo cancion.mp3
```

El ciclo llama siempre a `abrirArchivo()`, y el resultado depende del objeto. Eso es polimorfismo.

### Mejoras opcionales

- `numeroPalabras` y `numeroLetras` se pueden calcular con `contarNumPalabras()` y `contarNumLetras()`. Guardarlos aparte puede dejar un dato desactualizado.
- `reproducirAudio()` y `escucharAudio()` hacen lo mismo, basta con uno.

## Conceptos para repasar

- [Herencia](../../Guia%20de%20estudio%20-%20Teoria.md#5-herencia)
- [Polimorfismo](../../Guia%20de%20estudio%20-%20Teoria.md#6-polimorfismo)

[Volver a la materia](../../../README.md)
