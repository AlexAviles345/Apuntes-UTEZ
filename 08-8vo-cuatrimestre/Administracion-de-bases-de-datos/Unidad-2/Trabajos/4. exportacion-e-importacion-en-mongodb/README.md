# Exportación e importación en MongoDB

Saca y mete colecciones con MongoDB Compass y con comandos, en JSON y CSV.

## Objetivo

Practicar los dos métodos y comparar qué pasa al importar con y sin borrar antes la colección.

| Requisito | Dónde | Estado |
|---|---|---|
| Exportar autores, libros y miembros con Compass, en JSON y CSV | Compass | Cumple |
| Importarlos con y sin borrar la colección | Compass | Cumple parcialmente: no se describe la diferencia |
| Exportar `alumnos` con comandos, en JSON y CSV | [comandos.txt](comandos.txt#L1-L3), líneas 1 a 3 | Cumple parcialmente: el CSV quedó vacío |
| Importarlos con y sin borrar la colección | [comandos.txt](comandos.txt#L9-L16), líneas 9 a 16 | Cumple |

## Cómo funciona

| Se importa | Resultado |
|---|---|
| Sin borrar la colección | `E11000 duplicate key error`. Ningún documento entra, porque los `_id` ya existen |
| Después de borrarla | Entran todos |

Cada documento exportado conserva su `_id`. Por eso al importarlo otra vez se considera el mismo.

## Ejecución

Usa los [datos de alumnos](../3.%20tareas-automaticas-en-mongodb/datos/alumnos.js) y los comandos de [comandos.txt](comandos.txt). En Compass, los botones son **Export data** y **Add data > Import JSON or CSV file**.

### Configuración modificada

La contraseña se cambió por `TU_CONTRASENA` y se quitaron las rutas del equipo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MongoDB 8.0 y las herramientas 100.13.

### Lo que está bien

- Usa `--jsonArray` al exportar y al importar.
- Muestra el error de llaves repetidas y explica su causa.

### Errores y cómo corregirlos

> **El CSV se exportó vacío.** [comandos.txt](comandos.txt#L3), línea 3.
> **Por qué está mal:** tiene tres problemas. El guion de `-–fields` es un guion largo y el comando responde `unknown option "–fields"`. La base dice `empleados8D`, pero los alumnos están en `escuela`. Los campos `puesto` y `salario` son de empleados, no de alumnos.
> **Cómo mejorarlo:**
>
> ```bash
> mongoexport --db escuela --collection alumnos --type=csv --fields nombre,carrera,semestre,promedio,estatus --out alumnos.csv
> ```

> **Se borró toda la base para poder importar.**
> **Por qué está mal:** `dropDatabase()` elimina también las otras colecciones.
> **Cómo mejorarlo:** `mongoimport --drop` reemplaza solo esa colección. Con `--mode=upsert` se actualizan los que existen y se agregan los nuevos, sin borrar nada.

### Mejoras opcionales

- Contar los documentos antes y después con `countDocuments()`.
- Abrir el CSV y revisar que los números y las fechas sigan siendo correctos: el formato no guarda tipos.

## Conceptos para repasar

- [Exportar e importar](../../Guia%20de%20estudio%20-%20Teoria.md#9-exportar-e-importar)
- Diferencia entre `mongodump` y `mongoexport`

[Volver a los trabajos](../README.md)
