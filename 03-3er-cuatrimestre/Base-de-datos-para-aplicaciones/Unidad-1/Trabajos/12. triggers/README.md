# Triggers de auditoría

Tres triggers que guardan en otra tabla cada alta o cambio de alquileres e inventario.

## Objetivo

| Requisito | Estado |
|---|---|
| Registrar cada alquiler nuevo en `rental_audit` | Cumple parcialmente, deja de funcionar a mitad del script |
| Registrar el cliente y la fecha anteriores y nuevos al actualizar un alquiler | Cumple |
| Crear `inventory_audit` con las ocho columnas pedidas | Cumple |
| Registrar cada actualización de `inventory` | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant U as Usuario
    participant R as rental
    participant A as rental_audit
    U->>R: UPDATE rental SET customer_id = 23
    R->>R: Cambia la fila
    R->>A: Trigger: guarda OLD y NEW
```

| Trigger de [triggers.sql](triggers.sql) | Cuándo se ejecuta |
|---|---|
| `after_rental_insert` | Después de insertar en `rental` |
| `after_update_rental` | Después de actualizar `rental` |
| `update_after_inventory` | Después de actualizar `inventory` |

## Ejecución

Ejecuta el script en MySQL sobre una copia de Sakila. Modifica las tablas y elimina un trigger de la base original, como se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Cada trigger funciona al probarlo, pero al terminar el script ya no se pueden registrar alquileres nuevos.
**Comprobado con:** ejecución completa en MySQL 8.0.36, revisión de las tablas de auditoría y un alquiler nuevo al final.

### Lo que está bien

- Usa `AFTER`, lo indicado para una auditoría: solo registra cambios que sí se guardaron.
- La tabla guarda el valor anterior y el nuevo, además del momento del cambio.

### Errores y cómo corregirlos

> **El primer trigger deja de funcionar.** [triggers.sql](triggers.sql), líneas 40 y 41.
> **Por qué está mal:** `after_rental_insert` escribe en `customer_id` y `rental_date`, dos columnas a las que después se les cambia el nombre. A partir de ahí, **cualquier alquiler nuevo falla** con `ERROR 1054: Unknown column 'customer_id'`, en `rental` y no solo en la auditoría.
> **Cómo mejorarlo:** diseñar la tabla con los nombres finales desde el inicio. Si ya se cambió, volver a crear el trigger:
>
> ```sql
> DROP TRIGGER after_rental_insert;
>
> DELIMITER //
> CREATE TRIGGER after_rental_insert
> AFTER INSERT ON rental
> FOR EACH ROW
> BEGIN
>     INSERT INTO rental_audit (rental_id, new_customer_id, new_rental_date, action, action_date)
>     VALUES (NEW.rental_id, NEW.customer_id, NEW.rental_date, 'INSERT', NOW());
> END //
> DELIMITER ;
> ```

> **El alquiler de prueba no conserva su fecha.** [triggers.sql](triggers.sql), líneas 26 a 29.
> **Por qué está mal:** se inserta con fecha `2024-06-06` y la búsqueda por ese día sale vacía. Sakila trae un trigger, llamado `rental_date`, que reemplaza la fecha por la actual antes de insertar.
> **Cómo mejorarlo:** revisar `SHOW TRIGGERS` antes de probar y buscar la fila por su identificador: `WHERE rental_id = LAST_INSERT_ID()`.

> **Se elimina un trigger que no es del ejercicio.** [triggers.sql](triggers.sql), línea 43.
> **Por qué está mal:** `DROP TRIGGER rental_date` borra el de Sakila. Desde ese momento, los alquileres nuevos dejan de recibir la fecha automática.
> **Cómo mejorarlo:** no hace falta borrarlo. Actúa al insertar y los ejercicios que siguen son de actualización.

### Mejoras opcionales

- Guardar también quién hizo el cambio, con `CURRENT_USER()`.
- Usar un mismo orden en los nombres: `after_rental_insert`, `after_rental_update`, `after_inventory_update`.
- Declarar `action` como `ENUM('INSERT', 'UPDATE', 'DELETE')`.

## Conceptos para repasar

- [Triggers](../../Guia%20de%20estudio%20-%20Teoria.md#8-triggers)

[Volver a los trabajos](../README.md)
