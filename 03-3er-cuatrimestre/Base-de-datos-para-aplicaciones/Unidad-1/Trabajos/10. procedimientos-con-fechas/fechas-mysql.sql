USE sakila;
-- '2024-06-03 12:30:00'  -- DATETIME

-- Obtiene la fecha de un formato DATETIME
SELECT DATE('2024-06-03 12:30:00');
-- Obtiene la fecha actual
SELECT curdate();    
-- Obtiene la fecha y hora actual
SELECT now();    

-- Obtiene la diferencia de dias que existen en 2 fechas
SELECT DATEDIFF('2024-06-04', '2024-06-05');

-- DATE YYYY-MM-DD
-- DATETIME YYYY-MM-DD HH:MM:SS

SELECT * FROM sakila.rental;

UPDATE rental SET return_date = '2024-06-04 08:10:00' WHERE rental_id = 11;



-- Calcular el numero de dias de diferencia por cada alquiler cuando fue rentada y cuando se devolvio
-- idrental, fecha_rentada, fecha_devuelta, diferencia_dias
SELECT rental_id, rental_date AS fecha_rentada, return_date AS fecha_devuelta, 
DATEDIFF(return_date,rental_date) AS diferencia_dias FROM rental;

-- Crea un procedimiento a partir de la consulta anterior donde al llamar al procedimiento solo mande un id 
-- de alquiler (id rental) y me devuelva los dias de alquiler
DELIMITER //
CREATE PROCEDURE calcular_dias_alquiler(IN id INT, OUT dias INT)
BEGIN
	SELECT DATEDIFF(return_date, rental_date) INTO dias FROM rental WHERE rental_id = id;
END //
DELIMITER ;

CALL calcular_dias_alquiler(4, @dias);
SELECT @dias;

DROP PROCEDURE calcular_dias_alquiler;


-- Crea un procedimiento almacenado que obtenga el promedio de alquiler dependiendo de un id de cliente
SELECT AVG(DATEDIFF(return_date, rental_date)) AS dif_days FROM rental WHERE customer_id = 2;

DELIMITER //
CREATE PROCEDURE promedio_dias_alquiler(IN id_customer SMALLINT, OUT promedio DOUBLE)
BEGIN
	SELECT AVG(DATEDIFF(return_date, rental_date)) INTO promedio FROM rental WHERE customer_id = id_customer;
END //
DELIMITER ;

CALL promedio_dias_alquiler(44, @promedio_dias);
SELECT @promedio_dias;
