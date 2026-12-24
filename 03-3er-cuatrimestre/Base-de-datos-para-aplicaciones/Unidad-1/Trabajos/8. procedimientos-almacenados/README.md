# Procedimientos almacenados

Procedimientos para consultar, insertar, actualizar y borrar en Sakila, con parámetros de entrada y de salida, en MySQL y en SQL Server.

## Objetivo

| Requisito | Estado |
|---|---|
| Buscar un cliente por su número | Cumple |
| Listar películas de una categoría y clientes de un país | Cumple |
| Insertar un actor y actualizar una tarifa y un correo | Cumple |
| Borrar los alquileres de un cliente | Cumple parcialmente |
| Total pagado por un cliente, con parámetro `OUT` | Cumple |
| Ingresos de una tienda | Cumple |
| Películas de un año | No cumple |
| Películas rentadas por un cliente, en MySQL | Cumple |
| Lo mismo, en SQL Server | No cumple |
| Pagos desde una fecha, en MySQL | Cumple |
| Lo mismo, en SQL Server | No cumple |

## Cómo funciona

| Archivo | Contenido |
|---|---|
| [1-consultar.sql](1-consultar.sql) | `getCustomer`, `listFilmsbyCategory`, `listCustomersbyCountry` |
| [2-insertar-actualizar-borrar.sql](2-insertar-actualizar-borrar.sql) | `INSERT`, `UPDATE`, `DELETE` y los primeros `OUT` |
| [3-parametros-de-entrada.sql](3-parametros-de-entrada.sql) | Ingresos por tienda y películas por año |
| [4-parametro-de-salida-mysql.sql](4-parametro-de-salida-mysql.sql) · [SQL Server](4-parametro-de-salida-sqlserver.sql) | El mismo ejercicio en ambos gestores |
| [5-ejercicios-sqlserver.sql](5-ejercicios-sqlserver.sql) | Los ejercicios anteriores en SQL Server |

| Llamada | Resultado |
|---|---|
| `total_ventas_cliente(1, @total_sales)` | 118.68 |
| `pago_total_fecha(1, '2005-08-18', @pago_total)` | 16.93 |
| `total_pelis_cliente(1, @total_pelis)` | 32 |

## Ejecución

Ejecuta los archivos de MySQL sobre una copia nueva de Sakila. El segundo **borra los alquileres del cliente 1**, así que los resultados de la tabla se obtienen antes de ejecutarlo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Casi todo funciona en MySQL. Dos procedimientos de SQL Server no devuelven lo que se pide.
**Comprobado con:** ejecución en MySQL 8.0.36. Los archivos de SQL Server se revisaron leyendo el código, sin ejecutarlos.

### Lo que está bien

- Cada procedimiento tiene un ejemplo de llamada.
- El tipo de cada parámetro coincide con el de su columna en casi todos los casos.
- Primero escribe la consulta suelta y después la convierte en procedimiento. Así es más fácil encontrar un error.

### Errores y cómo corregirlos

> **Las películas de 2006 no aparecen.** [3-parametros-de-entrada.sql](3-parametros-de-entrada.sql), línea 19.
> **Por qué está mal:** devuelve cero filas, aunque las 1000 películas son de ese año. La lógica es correcta y el enunciado pide el tipo `YEAR`. En MySQL 8.0.36, comparar la columna `YEAR` con un parámetro `YEAR` no encontró coincidencias.
> **Cómo mejorarlo:** declarar el parámetro como `IN p_anio INT`. Con ese cambio devuelve las 1000.

> **El parámetro de salida queda vacío.** [4-parametro-de-salida-sqlserver.sql](4-parametro-de-salida-sqlserver.sql), línea 15.
> **Por qué está mal:** `SELECT total_pelis = COUNT(*)` no asigna nada: en SQL Server crea una columna con ese nombre. El número se ve en pantalla, pero `@total_pelis` sigue en `NULL`. Tampoco hay un `SELECT` final que lo muestre.
> **Cómo mejorarlo:** `SELECT @total_pelis = COUNT(*)`, y agregar `SELECT @total_pelis;` después de `EXEC`.

> **«A partir de una fecha» suma un solo día.** [5-ejercicios-sqlserver.sql](5-ejercicios-sqlserver.sql), líneas 91 y 112.
> **Por qué está mal:** usa `=`. La versión de MySQL usa `>=`, que es lo que pide el enunciado.
> **Cómo mejorarlo:** `CAST(p.payment_date AS DATE) >= @fecha`.

> **Borrar alquileres deja pagos sin origen.** [2-insertar-actualizar-borrar.sql](2-insertar-actualizar-borrar.sql), líneas 44 a 50.
> **Por qué está mal:** se borran 32 alquileres. Sus pagos se quedan con `rental_id` en `NULL` y ya no se sabe a qué película corresponden.
> **Cómo mejorarlo:** en un negocio no se borra el historial. Se agrega una columna de estado, o se borran los pagos y los alquileres dentro de una [transacción](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#3-instrucciones).

> **Un tipo demasiado pequeño.** [5-ejercicios-sqlserver.sql](5-ejercicios-sqlserver.sql), línea 86.
> **Por qué está mal:** `DECIMAL(5, 2)` llega a 999.99. Un cliente con más pagos provoca un error.
> **Cómo mejorarlo:** `DECIMAL(10, 2)`, como en los demás.

### Mejoras opcionales

- En la línea 10 de `3-parametros-de-entrada.sql`, `HAVING store_id = id` funciona, pero calcula las dos tiendas y descarta una. `WHERE s.store_id = id` calcula solo la pedida.
- Escribir los textos con comillas simples, que funcionan en ambos gestores.
- Empezar cada archivo con `DROP PROCEDURE IF EXISTS`, para poder ejecutarlo otra vez.

## Conceptos para repasar

- [Procedimientos almacenados](../../Guia%20de%20estudio%20-%20Teoria.md#7-procedimientos-almacenados)
- [Diferencias entre MySQL y SQL Server](../../Guia%20de%20estudio%20-%20Teoria.md#9-diferencias-entre-mysql-y-sql-server)

[Volver a los trabajos](../README.md)
