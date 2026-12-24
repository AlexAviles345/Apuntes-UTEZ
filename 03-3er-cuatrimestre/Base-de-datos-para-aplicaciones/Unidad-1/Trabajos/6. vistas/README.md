# Vistas y primeras subconsultas

Crear, actualizar y borrar vistas, y tres lugares donde se puede escribir una subconsulta.

## Objetivo

| Requisito | Estado |
|---|---|
| Crear una vista con el número de alquileres por cliente | Cumple |
| Actualizarla para agregar el correo | Cumple |
| Eliminarla | Cumple |
| Subconsulta en `FROM`: clientes con más de 30 alquileres | Cumple |
| Subconsulta en `SELECT`: alquileres sin usar `JOIN` | Cumple |
| Subconsulta en `WHERE`: clientes que rentaron después del 26 de mayo de 2005 | Cumple parcialmente |

## Cómo funciona

| Instrucción de [vistas-y-subconsultas.sql](vistas-y-subconsultas.sql) | Qué hace |
|---|---|
| `CREATE VIEW` | Guarda la consulta con un nombre |
| `CREATE OR REPLACE VIEW` | La cambia sin borrarla |
| `DROP VIEW` | La elimina. Los datos de las tablas no se tocan |

La subconsulta en `FROM` devuelve 134 clientes. Agrupa primero y filtra después, igual que `HAVING`.

## Ejecución

Ejecuta el script en MySQL con Sakila. Al terminar queda creada la vista `ingresos_cliente`. Se borra con `DROP VIEW ingresos_cliente;`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las vistas y dos subconsultas son correctas. La última toma en cuenta un día de más.
**Comprobado con:** ejecución completa en MySQL 8.0.36.

### Lo que está bien

- Usa `CREATE OR REPLACE` en lugar de borrar y volver a crear.
- Muestra la misma cuenta con `JOIN` y con subconsulta.

### Errores y cómo corregirlos

> **Incluye el mismo 26 de mayo.** [vistas-y-subconsultas.sql](vistas-y-subconsultas.sql), línea 75.
> **Por qué está mal:** `rental_date` tiene hora. `> '2005-05-26'` significa después de las 00:00 de ese día, y entran sus 174 alquileres. Con estos datos la lista final no cambia, porque los 599 clientes también rentaron después. Con otros datos sí habría clientes de más.
> **Cómo mejorarlo:** `WHERE rental_date >= '2005-05-27'`.

> **Crea una vista y consulta otra.** [vistas-y-subconsultas.sql](vistas-y-subconsultas.sql), línea 17.
> **Por qué está mal:** después de crear `ingresos_cliente` se ejecuta `SELECT * FROM lista_clientes`. La vista nueva nunca se revisa ni se borra.
> **Cómo mejorarlo:** `SELECT * FROM ingresos_cliente;`

### Mejoras opcionales

- Las vistas agrupan por nombre y apellido. Incluir `customer_id` evita juntar a dos personas con el mismo nombre.

## Conceptos para repasar

- [Vistas](../../Guia%20de%20estudio%20-%20Teoria.md#5-vistas)
- [Subconsultas](../../Guia%20de%20estudio%20-%20Teoria.md#6-subconsultas)

[Volver a los trabajos](../README.md)
