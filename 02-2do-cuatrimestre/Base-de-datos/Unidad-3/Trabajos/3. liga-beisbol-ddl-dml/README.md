# Tienda de béisbol: DDL y DML

Diez ejercicios sobre la base de datos de OBL, la tienda que se modeló en las unidades anteriores. Es un trabajo en equipo.

## Objetivo

| Ejercicio | Qué pide | Estado |
|---|---|---|
| 1 | Agregar el equipo Jets | Cumple |
| 2 | Agregar un cliente con saldo −5 y explicar qué pasa | Cumple |
| 3 | Cambiar ese saldo a 50 | Cumple |
| 4 | Ver el historial de precios con sus horas | Cumple parcialmente |
| 5 | Cerrar hoy el precio del bate | No cumple |
| 6 | Revisar el cambio | Cumple |
| 7 | Registrar el precio nuevo desde hoy | No cumple |
| 8 | Revisar el cambio | Cumple |
| 9 y 10 | Borrar una dirección y comprobarlo | Cumple |

## Cómo funciona

| Archivo | Contenido |
|---|---|
| [base-obl.sql](base-obl.sql) | Crea diez tablas y las llena con datos de ejemplo |
| [ddl-dml-obl.sql](ddl-dml-obl.sql) | Los diez ejercicios |

### Saldo negativo

Oracle aceptó el cliente con saldo −5:

![Tabla de clientes con un saldo de menos cinco en la última fila](imagenes/01-saldo-negativo.webp)

El equipo explicó bien la razón: la columna solo pide un número, y nada le impide ser negativo. El [proyecto integrador](../../../Proyecto-integrador/README.md) lo resuelve con una restricción.

### Historial de precios

El precio del bate no se sobrescribe. Se cierra el anterior con `end_date` y se inserta una fila nueva, así que se puede saber cuánto costaba en cualquier fecha.

## Ejecución

En Oracle, con la sesión en español, porque los datos usan meses como `Ene` y `Abr`:

```sql
ALTER SESSION SET NLS_DATE_LANGUAGE = 'SPANISH';
```

1. Ejecuta `base-obl.sql`. La primera vez, los `DROP TABLE` marcan ORA-00942 porque no hay nada que borrar.
2. Ejecuta `ddl-dml-obl.sql`, un ejercicio a la vez para ver cada cambio.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Ocho ejercicios hacen lo que se pide. Los dos que registran la fecha de hoy guardaron el año 24 en lugar de 2024.
**Comprobado con:** ejecución en H2 en modo Oracle y revisión de los resultados que se obtuvieron en Oracle.

### Lo que está bien

- Usa `AND end_date IS NULL` para cerrar solo el precio vigente.
- Todos los `UPDATE` y `DELETE` llevan `WHERE`.
- Consulta la tabla después de cada cambio.

### Errores y cómo corregirlos

La captura muestra las filas 7 y 8 con `10/3/24` en la fecha y `12/3/2024` en la hora:

![Historial de precios con el año 24 en dos fechas](imagenes/02-fecha-anio-24.webp)

> **La fecha de hoy se guardó en el año 24.** [ddl-dml-obl.sql](ddl-dml-obl.sql), líneas 23 y 33.
> **Por qué está mal:** `SYSDATE` ya es una fecha y `TO_DATE` espera texto. Oracle la convierte primero a texto con el formato de la sesión, que mostraba el año con dos dígitos, y después lee ese `24` como el año 24 completo. No marca error.
> **Cómo mejorarlo:** usar `TRUNC`, que quita la hora sin pasar por texto.
>
> ```sql
> UPDATE price_history SET end_date = TRUNC(SYSDATE), end_time = SYSDATE
> WHERE itm_number = 'im01101048' AND end_date IS NULL;
>
> INSERT INTO price_history (start_date, start_time, price, itm_number)
> VALUES (TRUNC(SYSDATE), SYSDATE, 99.99, 'im01101048');
> ```

> **La hora final se muestra sin segundos.** [ddl-dml-obl.sql](ddl-dml-obl.sql), línea 19.
> **Por qué está mal:** la inicial usa `HH24:MI:SS` y la final `HH24:MI`. Dos horas del mismo registro no se pueden comparar igual.
> **Cómo mejorarlo:** usar el mismo formato y un alias: `TO_CHAR(end_time, 'HH24:MI:SS') AS hora_final`.

### Mejoras opcionales

- Impedir saldos negativos, después del ejercicio 3:

  ```sql
  ALTER TABLE customers ADD CONSTRAINT saldo_ck CHECK (current_balance >= 0);
  ```

- Escribir los números sin comillas: `10, 5` en lugar de `'10', '5'`.
- Terminar con `COMMIT` para que los cambios queden guardados.

## Conceptos para repasar

- [Fechas](../../Guia%20de%20estudio%20-%20Teoria.md#5-fechas)
- [NULL](../../Guia%20de%20estudio%20-%20Teoria.md#6-null)
- [Transacciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-transacciones)

[Volver a los trabajos](../README.md)
