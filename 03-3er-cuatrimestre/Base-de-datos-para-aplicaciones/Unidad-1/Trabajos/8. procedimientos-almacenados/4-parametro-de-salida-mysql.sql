use sakila;

-- Crea un procedimiento almacenado en MySQL y SQL Server que obtenga el 
-- total de peliculas alquiladas por un cliente en especifico

SELECT c.customer_id, COUNT(*) FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN inventory i ON r.inventory_id = i.inventory_id 
INNER JOIN film f ON i.film_id = f.film_id GROUP BY customer_id;

DELIMITER //
CREATE PROCEDURE total_pelis_cliente( IN id_cliente SMALLINT, OUT total_pelis INT)
BEGIN
	SELECT COUNT(*) INTO total_pelis FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
	INNER JOIN inventory i ON r.inventory_id = i.inventory_id 
	GROUP BY c.customer_id HAVING c.customer_id = id_cliente;
END //
DELIMITER ;

CALL total_pelis_cliente(1, @total_pelis );
SELECT @total_pelis;

DROP PROCEDURE total_pelis_cliente;
