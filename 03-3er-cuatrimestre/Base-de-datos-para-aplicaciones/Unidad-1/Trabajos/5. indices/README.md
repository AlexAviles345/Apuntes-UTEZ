# Índices

Creación, consulta y eliminación de índices simples y compuestos en Sakila.

## Objetivo

| Requisito | Estado |
|---|---|
| Índice en `title` de la tabla `film` | Cumple |
| Índice compuesto `idx_payment_customer_date` en `customer_id` y `payment_date` | Cumple |
| Índice compuesto en `store_id` y `film_id` de `inventory` | Cumple |
| Ver los índices de `payment` | Cumple |
| Eliminar el índice del título | Cumple |

## Cómo funciona

La primera parte de [indices.sql](indices.sql) son consultas con `JOIN`. La segunda, desde la línea 34, crea los índices. `EXPLAIN` permite ver qué cambia:

| Consulta | Sin índice | Con índice |
|---|---|---|
| `WHERE title = 'ACADEMY DINOSAUR'` | Revisa 1000 filas | Revisa 1 |
| `WHERE customer_id = 5 AND payment_date >= '2005-08-01'` | Revisa 38 | Revisa 14 |

Sakila ya trae algunos índices. Para repetir la primera fila hay que ignorar el suyo:

```sql
EXPLAIN SELECT * FROM film IGNORE INDEX (idx_title) WHERE title = 'ACADEMY DINOSAUR';
EXPLAIN SELECT * FROM film WHERE title = 'ACADEMY DINOSAUR';
```

En la segunda fila, «sin índice» significa solo con el de `customer_id`.

## Ejecución

Selecciona la base con `USE sakila;` y ejecuta el script.

## Revisión del trabajo

**Resultado:** Cumple. Los cinco puntos se ejecutan y crean lo que se pidió.
**Comprobado con:** ejecución en MySQL 8.0.36 y `EXPLAIN` antes y después de cada índice.

### Lo que está bien

- El orden del índice compuesto es el adecuado: primero la columna que se busca con `=` y después la de rango.
- Los nombres indican la tabla y las columnas.

### Errores y cómo corregirlos

> **La medición de tiempo no muestra nada.** [indices.sql](indices.sql), líneas 39 y 40.
> **Por qué está mal:** `SHOW PROFILES` se ejecuta justo después de activarlo, antes de cualquier consulta. Además, MySQL lo tiene marcado como obsoleto.
> **Cómo mejorarlo:** escribir `EXPLAIN` antes de la consulta. No depende de qué tan ocupado esté el equipo.

> **«Películas disponibles» cuenta todas las copias.** [indices.sql](indices.sql), líneas 24 a 28.
> **Por qué está mal:** devuelve 2270 y 2311, que incluyen las que están rentadas.
> **Cómo mejorarlo:** descontar las que no se han devuelto. En [Subconsultas](../7.%20subconsultas/README.md) está la condición.

### Mejoras opcionales

- Los ingresos por cliente se agrupan por nombre y apellido. Es más seguro agrupar por `customer_id`.
- `idx_customer_firts_name` tiene una errata. No afecta porque se borra con el mismo nombre.
- Sakila ya tiene un índice en `title` (`idx_title`) y otro en `store_id` y `film_id` (`idx_store_id_film_id`). Dos de los que pide el ejercicio quedan repetidos y MySQL solo muestra una advertencia. Conviene revisar antes con `SHOW INDEX`: uno repetido ocupa espacio sin dar ventaja.

## Conceptos para repasar

- [Índices](../../Guia%20de%20estudio%20-%20Teoria.md#4-índices)

[Volver a los trabajos](../README.md)
