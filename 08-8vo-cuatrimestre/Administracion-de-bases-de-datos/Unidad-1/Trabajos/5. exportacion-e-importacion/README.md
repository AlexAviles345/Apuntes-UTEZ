# Exportación e importación de datos en MySQL

Mueve tablas entre bases con el asistente de Workbench y con comandos, en formatos SQL, CSV, texto y JSON.

## Objetivo

Exportar e importar bases y tablas completas con las dos formas de trabajo.

| Requisito | Dónde | Estado |
|---|---|---|
| Exportar las dos bases, borrarlas e importarlas con el asistente | Workbench | Cumple |
| Exportar `empleados` a CSV e importarla en otra base | [comandos.sql](comandos.sql#L1-L34), líneas 1 a 34 | Cumple parcialmente |
| Importar el historial de salarios a la base `empleados` | [comandos.sql](comandos.sql#L36-L53), líneas 36 a 53 | Cumple parcialmente: quedó en otra base |
| Importar las asistencias a la base `empleados` | [comandos.sql](comandos.sql#L55-L72), líneas 55 a 72 | Cumple parcialmente: quedó en otra base |
| Exportar `libros` a JSON | [comandos.sql](comandos.sql#L76-L90), líneas 76 a 90 | Cumple con el asistente |

## Cómo funciona

```mermaid
flowchart LR
    A[("empleados")] -->|"SELECT … INTO OUTFILE"| C["empleados.csv"] -->|"LOAD DATA INFILE"| B[("empleados_importados")]
    X["historial.xlsx"] -->|"Guardar como CSV"| Y["historial.csv"] -->|"LOAD DATA INFILE"| B
```

MySQL no lee archivos de Excel. Por eso el historial se guardó antes como CSV.

El asistente está en **Server > Data Export** y **Server > Data Import**. Para importar se elige **Import from Self-Contained File** y una base de destino.

## Ejecución

1. Carga la [base biblioteca](../1.%20base-de-datos-biblioteca/biblioteca.sql) y la [base empleados](../2.%20copias-de-seguridad/empleados.sql).
2. Consulta `SHOW VARIABLES LIKE 'secure_file_priv';` y cambia la ruta de los archivos si es distinta.
3. Ejecuta `comandos.sql` por partes.

Los archivos del historial y de las asistencias no están incluidos. Para probar esa parte, crea un CSV con las mismas columnas que las tablas.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36; se repitieron la exportación, la importación y el JSON.

### Lo que está bien

- Indica separador, comillas y fin de línea al exportar y al importar. Así coinciden.
- Resolvió el problema del archivo de Excel convirtiéndolo a CSV.
- Al ver que el JSON no era válido, buscó otra forma de obtenerlo.

### Errores y cómo corregirlos

> **La tabla nueva no se puede crear.** [comandos.sql](comandos.sql#L14-L27), líneas 14 a 27.
> **Por qué está mal:** tiene llaves foráneas hacia `puestos` y `departamentos`, que no existen en `empleados_importados`. MySQL responde `ERROR 1824: Failed to open the referenced table 'puestos'`.
> **Cómo mejorarlo:** crear e importar primero esas dos tablas, o quitar las llaves de la copia.

> **El encabezado entró como un registro.** [comandos.sql](comandos.sql#L49-L51) y [comandos.sql](comandos.sql#L68-L70), líneas 49 a 51 y 68 a 70.
> **Por qué está mal:** la primera línea del archivo trae los nombres de las columnas. En la entrega quedó como una fila con id 0 y fecha `0000-00-00`. Con el modo estricto, que es el normal, la importación se detiene con `ERROR 1366`.
> **Cómo mejorarlo:** agregar `IGNORE 1 LINES` al final de `LOAD DATA`.

> **Dos tablas quedaron en la base equivocada.** Líneas 38 y 57.
> **Por qué está mal:** se pidió importarlas en `empleados`, pero la base activa seguía siendo `empleados_importados`.
> **Cómo mejorarlo:** escribir `USE empleados;` antes, o el nombre completo: `CREATE TABLE empleados.asistencias`.

> **El archivo `.json` no es JSON válido.** [comandos.sql](comandos.sql#L79-L90), líneas 79 a 90.
> **Por qué está mal:** escribe un objeto por línea, sin corchetes ni comas. Un lector de JSON se detiene en la segunda línea.
> **Cómo mejorarlo:** usar `JSON_ARRAYAGG` para juntar todo en un arreglo. Así se leyeron los 10 libros. El comando está en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#10-exportar-e-importar-datos).

### Mejoras opcionales

- Contar las filas antes y después: `SELECT COUNT(*)` en las dos tablas.
- Escribir las columnas en la importación, para no depender de su orden.

## Conceptos para repasar

- [Exportar e importar datos](../../Guia%20de%20estudio%20-%20Teoria.md#10-exportar-e-importar-datos)
- Diferencia entre exportar y respaldar

[Volver a los trabajos](../README.md)
