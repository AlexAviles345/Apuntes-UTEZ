# Procedimientos con condiciones

Dos procedimientos que toman una decisión con `IF` según el número de alquileres de un cliente.

## Objetivo

| Requisito | Estado |
|---|---|
| Clasificar como VIP a quien tiene 30 alquileres o más | Cumple en la versión corregida |
| Activar al cliente con más de 20 alquileres y desactivar al resto | Cumple parcialmente |
| Resolverlos en MySQL y en SQL Server | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart TD
    A[Recibe el id del cliente] --> B[Cuenta sus alquileres]
    B --> C{¿30 o más?}
    C -->|Sí| D[VIP]
    C -->|No| E[Regular]
```

| Archivo | Contenido |
|---|---|
| [condiciones-mysql.sql](condiciones-mysql.sql) | Primera versión, con un error |
| [condiciones-mysql-corregido.sql](condiciones-mysql-corregido.sql) | Segunda versión de `GetCustomerStatus` |
| [condiciones-sqlserver.sql](condiciones-sqlserver.sql) | Los dos ejercicios en SQL Server |

En Sakila hay 178 clientes VIP. Con el segundo procedimiento, 56 quedarían inactivos.

## Ejecución

Ejecuta un solo archivo de MySQL a la vez: los dos crean `GetCustomerStatus`. El segundo no selecciona la base, así que antes hay que escribir `USE sakila;`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La clasificación VIP quedó bien en la segunda versión. El otro procedimiento actualiza al cliente, pero no informa el estado.
**Comprobado con:** ejecución en MySQL 8.0.36 con clientes de los dos lados del límite. SQL Server se revisó leyendo el código.

### Lo que está bien

- Se encontró el error de la primera versión y se corrigió.
- El límite usa `>=` en un caso y `>` en el otro, igual que cada enunciado.

### Errores y cómo corregirlos

> **Los clientes VIP reciben `NULL`.** [condiciones-mysql.sql](condiciones-mysql.sql), línea 12. Corregido en la segunda versión.
> **Por qué está mal:** `SET @customer_status = 'VIP'` cambia una variable de la sesión, no el parámetro. Al terminar, el parámetro vale `NULL`. La llamada de prueba usa al cliente 32, que tiene 29 alquileres y es regular, así que no lo muestra.
> **Cómo mejorarlo:** `SET customer_status = 'VIP'`. Conviene probar un cliente de cada lado: el 1, con 32 alquileres, y el 32, con 29.

> **El segundo procedimiento no informa el estado.** [condiciones-mysql.sql](condiciones-mysql.sql), línea 29, y [condiciones-sqlserver.sql](condiciones-sqlserver.sql), línea 32.
> **Por qué está mal:** declara `customer_status` como salida y nunca le da valor. Siempre es `NULL`.
> **Cómo mejorarlo:** asignarlo en cada rama.
>
> ```sql
> DELIMITER //
> CREATE PROCEDURE actualizar_estado (IN p_cliente INT, OUT p_total INT, OUT p_estado VARCHAR(20))
> BEGIN
>     SELECT COUNT(*) INTO p_total FROM rental WHERE customer_id = p_cliente;
>     IF p_total > 20 THEN
>         SET p_estado = 'Activo';
>     ELSE
>         SET p_estado = 'Inactivo';
>     END IF;
>     UPDATE customer SET active = (p_total > 20) WHERE customer_id = p_cliente;
> END //
> DELIMITER ;
> ```

### Mejoras opcionales

- Un cliente que no existe se clasifica como «Regular» con 0 alquileres. Convendría avisar con `SIGNAL`.
- El enunciado no dice qué hacer con exactamente 20 alquileres. El código los deja inactivos. Es válido, y vale la pena escribirlo en un comentario.

## Conceptos para repasar

- [Procedimientos almacenados](../../Guia%20de%20estudio%20-%20Teoria.md#7-procedimientos-almacenados)

[Volver a los trabajos](../README.md)
