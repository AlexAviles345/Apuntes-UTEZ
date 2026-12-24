# Subconsultas

Diez preguntas sobre Sakila. Las tres primeras se resolvieron de dos formas: con `JOIN` y con subconsulta.

## Objetivo

| Requisito | Estado | Resultado |
|---|---|---|
| Títulos disponibles, que no están rentados | No cumple | 1 título. Son 958 |
| Los 10 clientes con más alquileres | Cumple | ELEANOR HUNT, 46 |
| Ingresos por tienda | Cumple parcialmente | 37001.52 y 30414.99 |
| Actores de ACADEMY DINOSAUR | Cumple | 10 actores |
| Películas rentadas por John Smith | Cumple | Vacío: ese cliente no existe en Sakila |
| Clientes con más pagos retrasados | No cumple | Vacío |
| Categorías con más de 50 películas | Cumple | Las 16 |
| Actores de películas de acción | Cumple | 166 actores |
| Tiendas con más de 1000 copias | Cumple | Las 2 |
| Clientes que rentaron comedias | Cumple | 495 clientes |

## Ejecución

Ejecuta [subconsultas.sql](subconsultas.sql) en MySQL con Sakila. Solo consulta datos.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Ocho de diez consultas responden la pregunta. Dos se ejecutan sin error y dan una respuesta equivocada.
**Comprobado con:** ejecución en MySQL 8.0.36 y comparación con las consultas corregidas.

### Lo que está bien

- Resolver lo mismo con `JOIN` y con subconsulta permite comprobar que ambos dan igual.
- `DISTINCT` evita repetir a los actores y a los clientes.

### Errores y cómo corregirlos

> **«Disponible» se tomó como «nunca rentada».** [subconsultas.sql](subconsultas.sql), líneas 5 a 11.
> **Por qué está mal:** busca copias que no aparecen en `rental`. Casi todas se han rentado alguna vez y ya regresaron. El resultado es una sola película.
> **Cómo mejorarlo:** una copia está ocupada si tiene un alquiler **sin fecha de devolución**:
>
> ```sql
> SELECT DISTINCT f.film_id, f.title
> FROM film f
> INNER JOIN inventory i ON i.film_id = f.film_id
> WHERE NOT EXISTS (
>     SELECT 1 FROM rental r
>     WHERE r.inventory_id = i.inventory_id AND r.return_date IS NULL
> );
> ```

> **Los retrasos no salen.** [subconsultas.sql](subconsultas.sql), líneas 57 a 62.
> **Por qué está mal:** son tres problemas.
>
> - Compara el pago con `return_date`, que es la devolución **real**. La esperada se calcula con los días que permite cada película, `film.rental_duration`.
> - En Sakila el pago tiene la misma fecha que el alquiler, así que nunca es posterior.
> - Agrupa también por las fechas. Aunque hubiera filas, cada cliente aparecería muchas veces con un 1.
>
> **Cómo mejorarlo:** con estos datos, lo que sí se puede medir son las **devoluciones** tardías:
>
> ```sql
> SELECT c.customer_id, c.first_name, c.last_name, COUNT(*) AS devoluciones_tardias
> FROM customer c
> INNER JOIN rental r    ON r.customer_id = c.customer_id
> INNER JOIN inventory i ON i.inventory_id = r.inventory_id
> INNER JOIN film f      ON f.film_id = i.film_id
> WHERE r.return_date > r.rental_date + INTERVAL f.rental_duration DAY
> GROUP BY c.customer_id
> ORDER BY devoluciones_tardias DESC
> LIMIT 4;
> ```
>
> DAISY BATES tiene 28, KARL SEAL y RHONDA KENNEDY 27, y ELEANOR HUNT 25.

> **Los ingresos se asignan a la tienda del cliente.** [subconsultas.sql](subconsultas.sql), líneas 29 a 36.
> **Por qué está mal:** usa la tienda donde está inscrito el cliente, no la que cobró. Un cliente puede rentar en las dos.
> **Cómo mejorarlo:** usar la tienda del empleado que recibió el pago. Los totales cambian a 33489.47 y 33927.04.
>
> ```sql
> SELECT s.store_id, SUM(p.amount) AS ingresos
> FROM payment p
> INNER JOIN staff s ON s.staff_id = p.staff_id
> GROUP BY s.store_id;
> ```

### Mejoras opcionales

- Escribir los textos con comillas simples. Las dobles solo funcionan en MySQL.
- La mayoría de las preguntas se resolvió solo con `JOIN`. Para practicar más, la de categorías se puede escribir con una subconsulta en `WHERE`.

## Conceptos para repasar

- [Subconsultas](../../Guia%20de%20estudio%20-%20Teoria.md#6-subconsultas)
- [Unir tablas con JOIN](../../Guia%20de%20estudio%20-%20Teoria.md#2-unir-tablas-con-join)

[Volver a los trabajos](../README.md)
