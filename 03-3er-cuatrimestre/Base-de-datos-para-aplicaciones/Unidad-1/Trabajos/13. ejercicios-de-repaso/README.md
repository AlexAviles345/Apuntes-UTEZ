# Ejercicios de repaso

Dieciocho consultas, seis procedimientos y tres triggers sobre Sakila. Reúne todo lo de la unidad.

## Objetivo

Los enunciados completos están como comentarios en [ejercicios-mysql.sql](ejercicios-mysql.sql).

| Ejercicios | Tema | Estado |
|---|---|---|
| 1 a 4 | Índices sobre fechas | Cumplen |
| 5 a 7 | Vistas de actores, ingresos y copias | Cumplen |
| 8 a 12 | Fechas, promedios y conteos | Cumplen |
| 13 | Ingreso total y promedio **por categoría** | No cumple |
| 14 a 17 | Películas por año, actor más activo, `HAVING` e ingresos de 2006 | Cumplen |
| 18 | Clientes que rentaron en un rango de fechas | Cumple parcialmente |
| Procedimientos 1, 2, 3 y 5 | Alquileres, listas y cambio de fecha | Cumplen |
| Procedimientos 4 y 6 | Estado del cliente e ingreso por categoría | Cumplen parcialmente |
| Trigger 1 | Registrar los cambios de `payment` | Cumple parcialmente |
| Triggers 2 y 3 | Registrar borrados de inventario y clientes | Cumplen |

Los procedimientos también están en [ejercicios-sqlserver.sql](ejercicios-sqlserver.sql).

| Resultado comprobado | Valor |
|---|---|
| Duración promedio de una película | 115.27 minutos |
| Actor con más películas | GINA DEGENERES, 42 |
| Ingresos de 2006 | 514.18 |
| Ingreso de la categoría Action | 4375.85 |

## Ejecución

Usa una copia nueva de Sakila. El script borra al cliente 9 y una copia del inventario para probar los triggers. `ListFilmsByCategory` ya existe si antes se ejecutó [Procedimientos almacenados](../8.%20procedimientos-almacenados/README.md): MySQL no distingue mayúsculas en ese nombre y responde `ERROR 1304`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La mayoría es correcta. Una consulta agrupa por algo distinto de lo pedido y varias tienen detalles que solo se notan con otros datos.
**Comprobado con:** ejecución completa en MySQL 8.0.36. SQL Server se revisó leyendo el código.

### Lo que está bien

- Agrupa por `customer_id`, `film_id` y `actor_id`, no por el nombre. Es una mejora respecto a los trabajos anteriores.
- El trigger de clientes usa `BEFORE DELETE` y los demás `AFTER`, como pide cada enunciado.
- Borra primero pagos y alquileres, y después al cliente. Así respeta las llaves foráneas.

### Errores y cómo corregirlos

> **Calcula por película y no por categoría.** [ejercicios-mysql.sql](ejercicios-mysql.sql), líneas 79 a 82.
> **Por qué está mal:** devuelve 958 filas, una por título. Se pedían 16, una por categoría.
> **Cómo mejorarlo:**
>
> ```sql
> SELECT c.name AS categoria, SUM(p.amount) AS total, AVG(p.amount) AS promedio
> FROM category c
> INNER JOIN film_category fc ON fc.category_id = c.category_id
> INNER JOIN inventory i      ON i.film_id = fc.film_id
> INNER JOIN rental r         ON r.inventory_id = i.inventory_id
> INNER JOIN payment p        ON p.rental_id = r.rental_id
> GROUP BY c.category_id
> ORDER BY total DESC;
> ```
>
> La primera es Sports, con 5314.21 en total y 4.51 en promedio.

> **Los clientes salen repetidos.** [ejercicios-mysql.sql](ejercicios-mysql.sql), líneas 109 a 115.
> **Por qué está mal:** aparece una fila por cada alquiler. Son 15181 en lugar de 599 clientes.
> **Cómo mejorarlo:** `SELECT DISTINCT`.

> **El estado «Alto» no se puede alcanzar.** [ejercicios-mysql.sql](ejercicios-mysql.sql), línea 173, y [ejercicios-sqlserver.sql](ejercicios-sqlserver.sql), líneas 66 y 82.
> **Por qué está mal:** «Alto» requiere más de 1000 y `DECIMAL(5,2)` llega a 999.99. Un cliente con ese total provoca `ERROR 1264: Out of range`. En Sakila no se nota, porque el máximo es 221.55 y todos resultan «Bajo».
> **Cómo mejorarlo:** `OUT ingresos DECIMAL(10,2)`.

> **El ingreso por categoría pierde los centavos.** [ejercicios-mysql.sql](ejercicios-mysql.sql), línea 207, y [ejercicios-sqlserver.sql](ejercicios-sqlserver.sql), líneas 108 y 121.
> **Por qué está mal:** la salida es `INT`. Devuelve 4376 en vez de 4375.85.
> **Cómo mejorarlo:** `DECIMAL(10,2)`.

> **La auditoría de pagos no guarda el monto.** [ejercicios-mysql.sql](ejercicios-mysql.sql), líneas 228 a 251.
> **Por qué está mal:** si alguien cambia la cantidad, queda una fila donde todos los valores anteriores y nuevos son iguales. Es el dato más importante de un pago.
> **Cómo mejorarlo:** agregar `old_amount` y `new_amount`, y también las fechas.

> **Consulta una tabla que no existe.** [ejercicios-mysql.sql](ejercicios-mysql.sql), línea 318.
> **Por qué está mal:** `customer_id` es una columna. Responde `ERROR 1146` y el script se detiene ahí.
> **Cómo mejorarlo:** borrar la línea. La siguiente ya consulta `customer`.

> **Textos con comillas dobles en SQL Server.** [ejercicios-sqlserver.sql](ejercicios-sqlserver.sql), líneas 21, 38 y 55.
> **Por qué está mal:** con la configuración normal, lo que va entre comillas dobles es el nombre de un objeto. En `EXEC` se tolera, en una consulta falla.
> **Cómo mejorarlo:** comillas simples: `'ACADEMY DINOSAUR'`.

### Mejoras opcionales

- Las vistas de los ejercicios 5 y 6 muestran solo el nombre. Con el apellido se distingue a quienes se llaman igual.
- El ejercicio 7 cuenta todas las copias, como dice el enunciado. Las que de verdad están libres son menos: ACADEMY DINOSAUR tiene 8 y una está rentada.
- `WHERE YEAR(payment_date) = '2006'` no aprovecha un índice. Un rango sí: `payment_date >= '2006-01-01' AND payment_date < '2007-01-01'`.
- Los parámetros `rental_id` y `customer_id` se llaman igual que las columnas. Funciona gracias al alias de la tabla. Con un prefijo, como `p_rental_id`, no hay riesgo.
- `'2024/06/12 10:50:59'` produce una advertencia. El formato recomendado lleva guiones.

## Conceptos para repasar

- [Teoría completa de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md)

[Volver a los trabajos](../README.md)
