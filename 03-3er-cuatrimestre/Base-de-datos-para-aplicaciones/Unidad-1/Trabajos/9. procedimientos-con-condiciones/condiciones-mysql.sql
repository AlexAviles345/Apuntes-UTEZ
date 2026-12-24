USE sakila;

-- Obtener la cantidad de alquileres y posteriormente le asigno un estatus dependiedo de 
-- los alquileres que tiene el cliente
DELIMITER //
CREATE PROCEDURE GetCustomerStatus (IN id INT, OUT total_rentals INT, OUT customer_status VARCHAR(20))
BEGIN
-- Calcular el total de peliculas alquiladas por el cliente
SELECT COUNT(rental_id) INTO total_rentals FROM rental WHERE customer_id = id;
-- Determinar el tipo de cliente basado en el total de alquileres
IF total_rentals >= 30 THEN
	SET @customer_status = 'VIP';
ELSE
	SET customer_status = 'Regular';
END IF;
END //
DELIMITER ;

CALL GetCustomerStatus (32, @total_rentals, @customer_status);
SELECT @total_rentals, @customer_status;

DROP PROCEDURE GetCustomerStatus;


-- Crea un procedimiento en MySQL y SQL Server que reciba un id de cliente y actualice el estado de cliente activo(1) si el 
-- cliente tiene mas de 20 alquileres y a inactivo(0) si tiene menos de esa cantidad

DELIMITER //
CREATE PROCEDURE updateCustomerStatus(IN id INT, OUT total_rentals INT, OUT customer_status VARCHAR(20))
BEGIN
-- Calcular el total de peliculas alquiladas por el cliente
SELECT COUNT(rental_id) INTO total_rentals FROM rental WHERE customer_id = id;
-- Determinar el tipo de cliente basado en el total de alquileres
IF total_rentals > 20 THEN
	UPDATE customer SET active = 1 WHERE customer_id = id;
ELSE
	UPDATE customer SET active = 0 WHERE customer_id = id;
END IF;
END //
DELIMITER ;

CALL updateCustomerStatus(16, @total_rentals, @customer_status);
SELECT @total_rentals, @customer_status;


SELECT customer_id, COUNT(rental_id) FROM rental GROUP BY customer_id;
select * from customer;

DROP PROCEDURE updateCustomerStatus;
