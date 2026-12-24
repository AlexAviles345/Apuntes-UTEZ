-- DATE YYYY-MM-DD
-- DATETIME YYYY-MM-DD HH:MM:SS
-- '2024-06-03 12:30:00'  -- DATETIME

-- Obtiene solo la fecha en un formato DATETIME
SELECT CAST('2024-06-03 12:30:00' AS DATE);
-- Obtiene la fecha actual
SELECT getdate();

-- Obtiene la diferencia de dias que existen en 2 fechas
SELECT DATEDIFF(day, '2024-06-06', '2024-06-04');
SELECT DATEDIFF(MONTH, '2024-05-06', '2024-06-06');


-- Crea un procedimiento a partir de la consulta anterior donde al llamar al procedimiento solo mande un id 
-- de alquiler (id rental) y me devuelva los dias de alquiler
GO
CREATE PROCEDURE calcular_dias_alquiler
	@id INT, 
	@dias INT OUTPUT
AS
BEGIN
	SELECT dias = DATEDIFF(day, return_date, rental_date) FROM rental WHERE rental_id = @id;
END;
GO

DECLARE @dias INT;
EXEC calcular_dias_alquiler @id = 1, @dias = @dias OUTPUT;
SELECT @dias;

DROP PROCEDURE calcular_dias_alquiler;


-- Crea un procedimiento almacenado que obtenga el promedio de alquiler dependiendo de un id de cliente
SELECT AVG(DATEDIFF(day, return_date, rental_date)) AS dif_days FROM rental WHERE customer_id = 2;

GO
CREATE PROCEDURE promedio_dias_alquiler
	@id_customer SMALLINT, 
	@promedio DECIMAL OUTPUT
AS
BEGIN
	SELECT promedio = AVG(DATEDIFF(day, return_date, rental_date)) FROM rental WHERE customer_id = @id_customer;
END;
GO

DECLARE @promedio DECIMAL;
EXEC promedio_dias_alquiler @id_customer = 1, @promedio = @promedio OUTPUT;
SELECT @promedio;

DROP PROCEDURE promedio_dias_alquiler;
