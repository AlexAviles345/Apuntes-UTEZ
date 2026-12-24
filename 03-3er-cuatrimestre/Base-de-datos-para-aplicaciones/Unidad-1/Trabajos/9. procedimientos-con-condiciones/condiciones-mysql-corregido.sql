-- Obtener la cantidad de alquileres y posteriormente le asigno un estatus dependiedo de 
-- los alquileres que tiene el cliente

DELIMITER //
CREATE PROCEDURE GetCustomerStatus(IN id INT, OUT total_rentals INT, OUT customer_status VARCHAR(20))
BEGIN
-- Calcular el total de peliculas alquiladas por el cliente
	SELECT COUNT(rental_id) INTO total_rentals FROM rental WHERE customer_id = id;
-- Determinar el tipo de lciente basado en el total de alquileres
IF total_rentals >= 30 THEN
	SET customer_status = 'VIP';
ELSE
	SET customer_status = 'Regular';
END IF;
END //
DELIMITER ;

CALL GetCustomerStatus(44, @total_rentals, @customer_status);
SELECT @total_rentals, @customer_status;
