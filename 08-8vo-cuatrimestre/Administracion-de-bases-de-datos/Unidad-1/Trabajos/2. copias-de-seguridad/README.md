# Copias de seguridad de la base empleados

Práctica con los tres tipos de copia: se respalda la base, se modifica, se borra y se recupera.

## Objetivo

Hacer una copia completa, una incremental y una diferencial de `empleados`, y ver qué se recupera con cada una.

| Requisito | Dónde | Estado |
|---|---|---|
| Copia completa y sus preguntas | `mysqldump` | Cumple parcialmente |
| Agregar cuatro empleados | [cambios.sql](cambios.sql) | Cumple |
| Copia incremental y restaurarla sola | `mysqlbinlog` | Cumple parcialmente |
| Vista, disparador y cambio de salario | [cambios.sql](cambios.sql) | Cumple parcialmente |
| Copia diferencial y sus preguntas | `mysqlbinlog` | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    A["Base inicial<br/>26 empleados"] -->|"mysqldump"| F[("Completa")]
    A --> B["+ 4 empleados"] -->|"mysqlbinlog"| I[("Incremental")]
    B --> C["Se borra y se<br/>restaura la completa"] --> D["Vista, disparador<br/>y salario"] -->|"mysqlbinlog"| X[("Diferencial")]
```

Comandos de la práctica:

```bash
mysqldump -u root -p empleados > empleados_backup_full.sql

mysqlbinlog --start-datetime="2026-01-13 14:53:22" "…/Data/binlog.000003" > empleados_backup_incremental.sql

mysqlbinlog --start-datetime="2026-01-13 14:39:43" "…/Data/binlog.000003" > empleados_backup_diferencial.sql
```

### Preguntas de la práctica

| Pregunta | Respuesta |
|---|---|
| ¿Qué incluye la copia completa? | La estructura y los datos de ese momento. También la vista y los disparadores. No incluye procedimientos ni eventos si no se piden |
| ¿Qué pasa si es la única copia y después hay cambios? | Se recupera hasta el momento de la copia. Lo posterior se pierde |
| ¿Qué diferencia hay con la incremental? | La completa crea todo. La incremental solo tiene los cambios, en formato binario |
| ¿Qué ocurre al restaurar solo la incremental? | `ERROR 1146: Table 'empleados.empleados' doesn't exist` |
| ¿Cómo queda con la completa y la diferencial? | Con los datos iniciales y todos los cambios posteriores, incluidos los cuatro empleados |
| ¿Y si no se respalda `validar_rector`? | La base restaurada permitiría registrar a varios rectores |

## Ejecución

Necesitas MySQL 8.0 con el registro binario activo, que es la configuración inicial.

```bash
mysql -u root -p --default-character-set=utf8mb4 < empleados.sql
mysql -u root -p --default-character-set=utf8mb4 < cambios.sql
```

Las copias que se generaron en la práctica no están aquí: son archivos que cualquiera puede volver a crear.

### Configuración modificada

Los cambios se hicieron en Workbench y se reunieron en `cambios.sql`. En los comandos se quitaron las rutas del equipo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36 en un servidor temporal. Se repitió toda la práctica.

### Lo que está bien

- Restaura la incremental sola y explica por qué falla. Es la mejor forma de entenderla.
- El disparador detiene la operación con un mensaje claro.
- Consulta el registro binario antes de copiar, para saber desde dónde empezar.

### Errores y cómo corregirlos

> **La copia diferencial incluye el borrado de la base.**
> **Por qué está mal:** se leyó el registro desde la completa hasta el final. En medio se había borrado `empleados`, así que el archivo contiene dos `DROP DATABASE`. Al restaurarlo, la base se vuelve a borrar.
> **Cómo mejorarlo:** detenerse antes del borrado con `--stop-position`.

> **La copia trae cambios de otras bases.**
> **Por qué está mal:** el registro binario es de todo el servidor. En la prueba, un registro de `biblioteca` hecho al mismo tiempo también entró. Al restaurar apareció `ERROR 1062: Duplicate entry '1' for key 'alertas.PRIMARY'` y el proceso se detuvo a la mitad: quedaron 26 empleados en lugar de 30.
> **Cómo mejorarlo:** filtrar con `--database` y usar posiciones en lugar de horas:
>
> ```bash
> mysqldump -u root -p --single-transaction --source-data=2 --routines --events --databases empleados --result-file=full.sql
> mysqlbinlog --start-position=POSICION_DE_LA_COMPLETA --stop-position=ANTES_DEL_BORRADO --database=empleados binlog.000003 > diferencial.sql
> ```
>
> Con estos comandos se recuperaron los 30 empleados, la vista, el disparador y el salario.

> **El disparador se puede evitar.** [cambios.sql](cambios.sql#L19-L36), líneas 19 a 36.
> **Por qué está mal:** solo revisa los `INSERT`. Con `UPDATE empleados SET id_puesto = 1 WHERE empleado_id = 3` la base quedó con dos rectores.
> **Cómo mejorarlo:** agregar otro disparador `BEFORE UPDATE` con la misma regla, que ignore a la propia persona: `WHERE id_puesto = 1 AND empleado_id <> NEW.empleado_id`.

> **«Los datos binarios no se pueden leer».**
> **Por qué está mal:** sí se pueden leer con `mysqlbinlog --base64-output=DECODE-ROWS -vv`. En la misma práctica se usó ese comando.
> **Cómo mejorarlo:** aclarar que ese formato sirve para revisar, no para restaurar.

### Mejoras opcionales

- Quitar `DISTINCT` de la vista. Si dos empleados tienen el mismo nombre, salario y departamento, la vista mostraría solo uno.
- Cifrar las copias: contienen salarios y datos de contacto.
- Escribir la contraseña cuando el comando la pida, no en la misma línea.

## Conceptos para repasar

- [Tipos de copia](../../Guia%20de%20estudio%20-%20Teoria.md#2-tipos-de-copia)
- [El registro binario](../../Guia%20de%20estudio%20-%20Teoria.md#6-copia-incremental-y-diferencial-con-el-registro-binario)
- [Restaurar](../../Guia%20de%20estudio%20-%20Teoria.md#7-restaurar)

[Volver a los trabajos](../README.md)
