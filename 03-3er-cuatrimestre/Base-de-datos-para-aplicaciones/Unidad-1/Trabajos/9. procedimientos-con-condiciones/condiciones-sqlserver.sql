-- Obtener la cantidad de alquileres y posteriormente le asigno un estatus dependiedo de 
-- los alquileres que tiene el cliente
GO
CREATE PROCEDURE GetCustomerStatus
@id INT, @total_rentals INT OUTPUT, @customer_status VARCHAR(20) OUTPUT
AS
BEGIN
-- Calcular el total de peliculas alquiladas por el cliente
SELECT @total_rentals = COUNT(rental_id) FROM rental WHERE customer_id = @id;
-- Determinar el tipo de cliente basado en el total de alquileres
IF @total_rentals >= 30
SET @customer_status = 'VIP';
ELSE
SET @customer_status = 'Regular';
END;
GO

DECLARE @total_rentals INT;
DECLARE @customer_status VARCHAR(20);

EXEC GetCustomerStatus @id = 32, @total_rentals = @total_rentals OUTPUT, @customer_status = @customer_status OUTPUT;
SELECT @total_rentals, @customer_status;




-- Crea un procedimiento en MySQL y SQL Server que reciba un id de cliente y actualice el estado de cliente activo(1) si el 
-- cliente tiene mas de 20 alquileres y a inactivo(0) si tiene menos de esa cantidad

GO
CREATE PROCEDURE updateCustomerStatus
@id INT, @total_rentals INT OUTPUT, @customer_status VARCHAR(20) OUTPUT
AS
BEGIN
-- Calcular el total de peliculas alquiladas por el cliente
SELECT @total_rentals = COUNT(rental_id) FROM rental WHERE customer_id = @id;
-- Determinar el tipo de cliente basado en el total de alquileres
IF @total_rentals > 20
	UPDATE customer SET active = 1 WHERE customer_id = @id;
ELSE
	UPDATE customer SET active = 0 WHERE customer_id = @id;
END;
GO

DECLARE @total_rentals INT;
DECLARE @customer_status VARCHAR(20);

EXEC updateCustomerStatus @id = 464, @total_rentals = @total_rentals OUTPUT, @customer_status = @customer_status OUTPUT;
SELECT @total_rentals, @customer_status;


SELECT customer_id, COUNT(rental_id) FROM rental GROUP BY customer_id;
select * from customer;

DROP PROCEDURE updateCustomerStatus;
