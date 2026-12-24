# Procedimientos con fechas

Cálculo de los días que dura un alquiler, con `DATEDIFF`, en MySQL y en SQL Server.

## Objetivo

| Requisito | Estado en MySQL | Estado en SQL Server |
|---|---|---|
| Consultar los días de cada alquiler | Cumple | No aplica |
| Procedimiento con los días de un alquiler | Cumple | No cumple |
| Procedimiento con el promedio de un cliente | Cumple | No cumple |

## Cómo funciona

| Función | MySQL | SQL Server |
|---|---|---|
| Fecha de un `DATETIME` | `DATE(valor)` | `CAST(valor AS DATE)` |
| Fecha y hora actual | `NOW()` | `GETDATE()` |
| Días entre dos fechas | `DATEDIFF(fin, inicio)` | `DATEDIFF(DAY, inicio, fin)` |

En MySQL, el alquiler 4 duró 10 días y el promedio del cliente 44 es de 4.8.

## Ejecución

Ejecuta [fechas-mysql.sql](fechas-mysql.sql) en MySQL con Sakila, o [fechas-sqlserver.sql](fechas-sqlserver.sql) en SQL Server. La línea 19 del primero cambia la fecha de devolución del alquiler 11.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La versión de MySQL es correcta. La de SQL Server no devuelve el resultado y lo calcula al revés.
**Comprobado con:** ejecución en MySQL 8.0.36. SQL Server se revisó leyendo el código.

### Lo que está bien

- El promedio de MySQL usa `DOUBLE`, que conserva los decimales.
- `AVG` ignora los alquileres sin devolver, porque su diferencia es `NULL`.

### Errores y cómo corregirlos

> **La salida queda en `NULL`.** [fechas-sqlserver.sql](fechas-sqlserver.sql), líneas 23 y 43.
> **Por qué está mal:** falta la arroba. `SELECT dias = ...` crea una columna llamada `dias` y no toca `@dias`.
> **Cómo mejorarlo:** `SELECT @dias = ...` y `SELECT @promedio = ...`.

> **Los días salen negativos.** [fechas-sqlserver.sql](fechas-sqlserver.sql), líneas 23, 35 y 43.
> **Por qué está mal:** conserva el orden de MySQL. En SQL Server va primero la fecha inicial.
> **Cómo mejorarlo:** `DATEDIFF(DAY, rental_date, return_date)`.

> **El promedio pierde los decimales.** [fechas-sqlserver.sql](fechas-sqlserver.sql), líneas 40, 43 y 47.
> **Por qué está mal:** `DATEDIFF` devuelve un entero, y el promedio de enteros en SQL Server también es entero. Además, `DECIMAL` sin medida guarda cero decimales.
> **Cómo mejorarlo:** declarar `DECIMAL(10, 2)` y calcular `AVG(CAST(DATEDIFF(DAY, rental_date, return_date) AS DECIMAL(10, 2)))`.

### Mejoras opcionales

- `DATEDIFF` cuenta cambios de día, no periodos de 24 horas. De las 23:00 a la 01:00 da 1. Para mayor precisión, en MySQL se usa `TIMESTAMPDIFF(HOUR, rental_date, return_date)`.

## Conceptos para repasar

- [Diferencias entre MySQL y SQL Server](../../Guia%20de%20estudio%20-%20Teoria.md#9-diferencias-entre-mysql-y-sql-server)

[Volver a los trabajos](../README.md)
