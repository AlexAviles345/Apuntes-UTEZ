# Normalización

Investigación individual sobre qué es normalizar y qué pide cada una de las tres primeras formas normales.

## Objetivo

El objetivo se deduce del contenido: definir la normalización y explicar 1FN, 2FN y 3FN.

| Requisito | Estado |
|---|---|
| Definición y propósito | Cumple |
| Primera forma normal | Cumple |
| Segunda forma normal | Cumple |
| Tercera forma normal | Cumple parcialmente |
| Fuentes consultadas | Cumple parcialmente |

## Contenido

**Normalización.** Proceso de diseño que aplica una serie de reglas a las tablas obtenidas del modelo entidad-relación. Busca reducir la redundancia y facilitar la gestión de los datos.

| Forma normal | Qué pide, según el trabajo | De qué se encarga |
|---|---|---|
| **1FN** | Los valores de las columnas son indivisibles y no hay grupos de valores repetidos | Eliminar duplicados y crear tablas separadas para grupos de datos relacionados |
| **2FN** | Está en 1FN y los atributos que no son clave dependen por completo de la clave principal. No hay dependencias parciales | Quitar los subgrupos que se repiten en varias filas y relacionar las tablas nuevas |
| **3FN** | Los atributos que no son clave no dependen unos de otros. Si ocurre, se crea una tabla secundaria | Eliminar las columnas que no dependen de la clave principal |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las tres definiciones llevan a la idea correcta. A la tercera le falta precisión y ninguna tiene ejemplo.
**Comprobado con:** comparación con la [teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#6-por-qué-normalizar).

### Lo que está bien

- Explica para qué sirve normalizar, no solo cómo se hace.
- Relaciona 2FN con la dependencia funcional completa, que es su base.
- Resume cada forma normal en una acción.

### Errores y cómo corregirlos

> **La 3FN no menciona que primero se debe cumplir la 2FN ni usa el término «dependencia transitiva».**
> **Por qué está mal:** las formas normales se acumulan. Una tabla con dependencias parciales no está en 3FN, aunque sus otros atributos no dependan entre sí.
> **Cómo mejorarlo:** «está en 2FN y ningún atributo que no es clave depende de otro que tampoco lo es».

> **Dice que las tablas nuevas «deben tener clave primaria o externa».**
> **Por qué está mal:** no es una u otra. La tabla nueva necesita su clave **primaria**, y la tabla original guarda la clave **foránea** que la señala.
> **Cómo mejorarlo:** mostrarlo con un ejemplo: `EDITORIAL(id, ciudad)` y `LIBRO(id, titulo, editorial_id)`.

> **Una de las fuentes es la página de resultados de un buscador.**
> **Por qué está mal:** los resultados cambian y no identifican quién escribió la definición.
> **Cómo mejorarlo:** citar la página donde está el texto.

### Mejoras opcionales

- Aplicar las tres formas a una misma tabla. La [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#8-primera-forma-normal) lo hace con los préstamos de una biblioteca.
- Mencionar las anomalías de inserción, actualización y borrado, que son la razón para normalizar.

## Conceptos para repasar

- [Dependencias funcionales](../../Guia%20de%20estudio%20-%20Teoria.md#7-dependencias-funcionales)
- [Segunda forma normal](../../Guia%20de%20estudio%20-%20Teoria.md#9-segunda-forma-normal)
- [Tercera forma normal](../../Guia%20de%20estudio%20-%20Teoria.md#10-tercera-forma-normal)

## Fuentes consultadas

[Normalización de bases de datos](https://es.wikipedia.org/wiki/Normalizaci%C3%B3n_de_bases_de_datos) · [Contenido de la UNAM](https://programas.cuaed.unam.mx/repositorio/moodle/pluginfile.php/872/mod_resource/content/7/Contenido/index.html) · [Conceptos de normalización, Microsoft](https://learn.microsoft.com/es-es/office/troubleshoot/access/database-normalization-description)

[Volver a los trabajos](../README.md)
