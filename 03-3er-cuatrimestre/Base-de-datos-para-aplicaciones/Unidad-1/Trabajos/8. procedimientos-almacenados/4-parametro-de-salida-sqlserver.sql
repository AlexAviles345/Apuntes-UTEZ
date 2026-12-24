
-- Crea un procedimiento almacenado en MySQL y SQL Server que obtenga el 
-- total de peliculas alquiladas por un cliente en especifico

SELECT c.customer_id, COUNT(*) FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN inventory i ON r.inventory_id = i.inventory_id 
INNER JOIN film f ON i.film_id = f.film_id GROUP BY c.customer_id;

GO
CREATE PROCEDURE total_pelis_cliente 
	@id_cliente SMALLINT,
	@total_pelis INT OUTPUT
AS
BEGIN
	SELECT total_pelis = COUNT(*) FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
	INNER JOIN inventory i ON r.inventory_id = i.inventory_id 
	GROUP BY c.customer_id HAVING c.customer_id = @id_cliente;
END;
GO

DECLARE @total_pelis INT;
EXEC total_pelis_cliente  @id_cliente = 1, @total_pelis = @total_pelis OUTPUT;
