USE sakila;

DELIMITER //
CREATE PROCEDURE insertar_actor (IN nombre VARCHAR(45), IN apellido VARCHAR(45))
BEGIN 
	INSERT INTO actor (first_name, last_name) VALUES (nombre, apellido);
END // 
DELIMITER ;

CALL insertar_actor('Tom', 'Hanks');

-- UPDATE
SELECT * FROM film;
UPDATE film SET rental_rate = 6.0 WHERE film_id = 2;

DELIMITER //
CREATE PROCEDURE UpdateFilmRate(IN id INT, IN rate DECIMAL(4,2))
BEGIN
	UPDATE film SET rental_rate = rate WHERE film_id = id;
END //
DELIMITER ;

CALL UpdateFilmRate(3, 4.5);


-- Crea un procedimiento para actualizar el correo de los clientes
-- y actualiza el correo del cliente con id 50 a diane_test@example.com

SELECT * FROM customer WHERE customer_id = 50;
UPDATE customer SET email = "diane_test@example.com" WHERE customer_id = 50;

DELIMITER // 
CREATE PROCEDURE UpdateEmailCustomer(IN id SMALLINT, IN correo VARCHAR(50))
BEGIN
	UPDATE customer SET email = correo WHERE customer_id = id;
END //
DELIMITER ;

CALL UpdateEmailCustomer(50, "diane_test@example.com");


-- DELETE
DELIMITER //
CREATE PROCEDURE DeleteRentalsByCustomer(IN p_customer_id INT)
BEGIN
	DELETE FROM rental WHERE customer_id = p_customer_id;
END //
DELIMITER ;

CALL DeleteRentalsByCustomer(1);



-- PARAMETROS (IN OUT)
DELIMITER //
CREATE PROCEDURE total_ventas_cliente(IN id INT, OUT total_sales DECIMAL(10,2))
BEGIN 
	SELECT SUM(p.amount) INTO total_sales
    FROM payment p 
    WHERE p.customer_id = id;
END //
DELIMITER ;

CALL total_ventas_cliente(1, @total_sales);
SELECT @total_sales;

DROP PROCEDURE  total_ventas_cliente;


-- Crea un procedimiento que calcule los pagos totales a partir de una fecha especifica

SELECT SUM(p.amount) AS pagos_totales,'2005-08-19' AS Fecha
FROM payment P WHERE p.customer_id = 1 AND DATE(p.payment_date) >= '2005-08-19';

DELIMITER // 
CREATE PROCEDURE pago_total_fecha (IN id SMALLINT, IN fecha DATE, OUT pago_total DECIMAL(10,2))
BEGIN 
	SELECT SUM(p.amount) INTO pago_total
	FROM payment P WHERE p.customer_id = id AND DATE(p.payment_date) >= fecha;
END //
DELIMITER ;

CALL pago_total_fecha(1, '2005-08-18', @pago_total);
SELECT @pago_total;

DROP PROCEDURE pago_total_fecha;
