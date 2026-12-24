# Cursos: del modelo a las tablas

Un modelo en MySQL Workbench y el script que lo convierte en tablas con datos.

## Objetivo

| Requisito | Estado |
|---|---|
| Modelar alumnos, cursos y su asistencia | Cumple |
| Crear las tablas con sus llaves foráneas | Cumple parcialmente |
| Insertar datos y contar a los alumnos | Cumple |

## Cómo funciona

Un alumno asiste a varios cursos y un curso tiene varios alumnos. Una relación de muchos a muchos necesita una tabla intermedia, `Asiste`.

```mermaid
erDiagram
    Alumno ||--o{ Asiste : tiene
    Curso ||--o{ Asiste : recibe
    Alumno {
        int dni PK
        varchar nombre
        varchar domicilio
    }
    Curso {
        int idCurso PK
        varchar nombreCurso
    }
    Asiste {
        int alumno_dni FK
        int curso_id FK
        varchar nota
    }
```

| Archivo | Contenido |
|---|---|
| [modelo-cursos.mwb](modelo-cursos.mwb) | Modelo. Se abre con MySQL Workbench |
| [cursos.sql](cursos.sql) | Base de datos, tablas y datos inventados |

## Ejecución

En MySQL Workbench, ejecuta `cursos.sql`. La primera vez hay que omitir la línea 4, por el error que se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El modelo es correcto, pero el script se detiene la primera vez y perdió una llave del modelo.
**Comprobado con:** ejecución en MySQL 8.0.36 y revisión del modelo.

### Lo que está bien

- La relación de muchos a muchos se resolvió con una tabla intermedia y dos llaves foráneas.
- Las restricciones tienen nombre, y eso facilita leer los errores.

### Errores y cómo corregirlos

> **El script falla la primera vez.** [cursos.sql](cursos.sql), línea 4.
> **Por qué está mal:** `DROP TABLE Alumno` se ejecuta cuando la tabla todavía no existe. Responde `ERROR 1051: Unknown table`.
> **Cómo mejorarlo:** `DROP TABLE IF EXISTS Alumno;`

> **`Asiste` no tiene llave primaria.** [cursos.sql](cursos.sql), líneas 16 a 23.
> **Por qué está mal:** se puede registrar al mismo alumno dos veces en el mismo curso. En el modelo sí existe una llave formada por las dos columnas.
> **Cómo mejorarlo:** agregar `PRIMARY KEY (alumno_dni, curso_id)`.

> **La columna `nota` guarda la asistencia.** [cursos.sql](cursos.sql), líneas 40 a 44.
> **Por qué está mal:** contiene «Asistio» y «No Asistio». El nombre hace pensar en una calificación, y como es texto acepta cualquier cosa.
> **Cómo mejorarlo:** `asistio BOOLEAN NOT NULL`. Si también hay calificación, otra columna `DECIMAL(4,2)`.

## Conceptos para repasar

- [Modelos y tipos de instrucciones](../../Guia%20de%20estudio%20-%20Teoria.md#1-antes-de-empezar-modelos-y-tipos-de-instrucciones)

[Volver a los trabajos](../README.md)
