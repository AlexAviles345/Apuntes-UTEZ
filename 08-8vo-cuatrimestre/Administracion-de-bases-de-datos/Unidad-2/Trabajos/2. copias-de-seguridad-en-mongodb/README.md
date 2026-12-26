# Copias de seguridad en MongoDB

Copia completa, copia con oplog e incrementales de la base `biblioteca`, y su restauración.

## Objetivo

Hacer y analizar copias completas, incrementales y diferenciales en MongoDB.

| Requisito | Dónde | Estado |
|---|---|---|
| Migrar la base desde MySQL | [Migración](../1.%20migracion-a-mongodb/README.md) | Cumple parcialmente |
| Copia completa sin oplog, borrar y restaurar | [comandos.txt](comandos.txt#L1-L14), líneas 1 a 14 | Cumple |
| Iniciar un conjunto de réplicas | [comandos.txt](comandos.txt#L16-L31), líneas 16 a 31 | Cumple |
| Copia completa con oplog | [comandos.txt](comandos.txt#L34-L35), líneas 34 y 35 | Cumple |
| Agregar 3 libros y 4 autores, y copiar los cambios | [comandos.txt](comandos.txt#L37-L92), líneas 37 a 92 | Cumple parcialmente: faltan los libros |
| Agregar 4 miembros y copiar los cambios | [comandos.txt](comandos.txt#L94-L128), líneas 94 a 128 | Cumple |
| Copia diferencial | | Falta |
| Restaurar y contestar | [comandos.txt](comandos.txt#L130-L133), líneas 130 a 133 | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    A["Base migrada"] -->|"mongodump --oplog"| F[("Completa")]
    A --> B["+ 3 libros<br/>+ 4 autores"] -->|"oplog.rs"| I1[("Incremental 1")]
    B --> C["+ 4 miembros"] -->|"oplog.rs"| I2[("Incremental 2")]
```

Los cambios se leen de la colección `local.oplog.rs`. Solo existe cuando MongoDB inicia con `--replSet`.

### Preguntas de la práctica

| Pregunta | Respuesta |
|---|---|
| ¿Qué sucede al restaurar solo la incremental? | Falla con `NamespaceNotFound`: las colecciones no existen |
| ¿Y al restaurar la completa y después la incremental? | Quedan los datos originales y los cambios. En la prueba, el oplog se aplicó y aparecieron los documentos nuevos |

## Ejecución

Necesitas MongoDB, `mongosh` y las herramientas de línea de comandos. Los pasos están en orden en [comandos.txt](comandos.txt). Los que empiezan con `mongod`, `mongodump` y `mongorestore` van en la terminal; los demás, en `mongosh`.

Cambia las fechas de las consultas por las de tu equipo.

### Configuración modificada

La contraseña se cambió por `TU_CONTRASENA` y las rutas del equipo por carpetas relativas.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MongoDB 8.0 en un conjunto de réplicas temporal, con las herramientas 100.13.

### Lo que está bien

- Guarda en la incremental los tres tipos de cambio: insertar, actualizar y borrar.
- Comprueba con `rs.status()` que el servidor sea primario antes de seguir.
- El comando `mongorestore --oplogReplay` es correcto y encuentra el oplog dentro de la carpeta `local`.

### Errores y cómo corregirlos

> **Los tres libros nuevos no están en ninguna copia.** [comandos.txt](comandos.txt#L92), línea 92.
> **Por qué está mal:** la consulta solo pide `"ns": "biblioteca.autores"`. Al restaurar, los libros se pierden sin ningún aviso.
> **Cómo mejorarlo:** pedir toda la base con `"ns": { "$regex": "^biblioteca\\." }`. Con eso una sola copia guarda los cambios de todas las colecciones.

> **Falta la copia diferencial.**
> **Por qué está mal:** es el paso 9 de la práctica.
> **Cómo mejorarlo:** usar la misma consulta con la fecha de la copia **completa**, en lugar de la fecha de la última incremental.

> **La restauración final quedó «en teoría».** [comandos.txt](comandos.txt#L130-L133), líneas 130 a 133.
> **Por qué está mal:** los comandos están al revés: primero la incremental y después la completa. Por eso no se vio el resultado.
> **Cómo mejorarlo:** este orden sí funcionó:
>
> ```bash
> mongorestore --drop Respaldos/full
> mongorestore --oplogReplay Respaldos/autores-incremental
> mongorestore --oplogReplay Respaldos/miembros-incremental
> ```

> **Los libros nuevos repiten identificadores.** [comandos.txt](comandos.txt#L38-L62), líneas 38 a 62.
> **Por qué está mal:** los libros 7, 8 y 9 ya existían en la base migrada. MongoDB solo exige que `_id` sea único, así que acepta dos libros con `id_libro: 7`.
> **Cómo mejorarlo:** crear un índice único: `db.libros.createIndex({ id_libro: 1 }, { unique: true })`.

### Mejoras opcionales

- Guardar las fechas con `new Date("2005-03-15")` en lugar de texto.
- En un autor, la nacionalidad dice «Verne». Es el apellido.
- Escribir la consulta en un archivo y usar `--queryFile`, para no escapar las comillas.

## Conceptos para repasar

- [Conjunto de réplicas y oplog](../../Guia%20de%20estudio%20-%20Teoria.md#4-conjunto-de-réplicas-y-oplog)
- [Copia incremental y diferencial](../../Guia%20de%20estudio%20-%20Teoria.md#5-copia-incremental-y-diferencial)
- [Restaurar](../../Guia%20de%20estudio%20-%20Teoria.md#6-restaurar)

[Volver a los trabajos](../README.md)
