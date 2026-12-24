SELECT * FROM payment;

-- Mostrar el total de pagos del id 316
SELECT SUM(amount) AS total_pagos FROM payment WHERE customer_id = 316;

-- Mostrar la suma total de cada cliente por su id
SELECT customer_id, SUM(amount) AS total_pagos FROM payment GROUP BY customer_id;


SELECT * FROM customer;

-- Obtener el primer nombre, apellido, ciudad y pais de los clientes
SELECT c.first_name, c.last_name, c.email, ci.city, co.country FROM customer c 
INNER JOIN address a ON c.address_id = a.address_id
INNER JOIN city ci ON a.city_id = ci.city_id
INNER JOIN country co ON ci.country_id = co.country_id;



-- PROCEDIMIENTO ALMACENADO EN SQL SERVER
USE sakila;
GO

CREATE PROCEDURE getCustomer @id INT
AS
BEGIN 
	SELECT first_name, last_name, email
	FROM customer
	WHERE customer_id = @id;
END;
GO

EXEC getCustomer @id = 2; -- Forma 1 de llamar al procedimiento
EXEC getCustomer 2; -- Forma 2


-- Insertar un actor
GO
CREATE PROCEDURE insertar_actor
	@nombre VARCHAR(45),
	@apellido VARCHAR(45)
AS
BEGIN 
	INSERT INTO actor(first_name, last_name)
	VALUES (@nombre, @apellido);
END;
GO

EXEC insertar_actor 'Tom', 'Hanks';




-- PARAMETROS (IN OUT)
GO
CREATE PROCEDURE total_ventas_cliente
	@id INT,
	@total_sales DECIMAL (10, 2) OUTPUT
AS
BEGIN
	SELECT @total_sales = SUM(p.amount)
	FROM payment p 
	WHERE p.customer_id = @id;
END;
GO

DECLARE @total_sales DECIMAL(10,2);
EXEC total_ventas_cliente @id = 1, @total_sales = @total_sales OUTPUT;
SELECT @total_sales;


-- CONSULTAR SOLO FECHAS DE TIPO DE DATO DATETIME A DATE
SELECT * FROM payment WHERE payment_date = '2005-06-15 18:02:53';

SELECT * FROM payment WHERE CAST(payment_date AS DATE) = '2005-06-15';


SELECT CAST('2005-06-15 18:02:53' AS DATE);


-- Crea un procedimiento que calcule los pagos totales a partir de una fecha especifica por persona
GO
CREATE PROCEDURE pagos_totales_persona
	@id INT,
	@fecha DATE,
	@pagos_totales DECIMAL (5, 2) OUTPUT
AS
BEGIN
	SELECT @pagos_totales = SUM(p.amount) 
	FROM payment p 
	WHERE p.customer_id = @id AND CAST(p.payment_date AS DATE) = @fecha;
END;
GO

DECLARE @pagos_totales DECIMAL(5, 2);
EXEC pagos_totales_persona @id = 1, @fecha = '2005-08-18', @pagos_totales = @pagos_totales OUTPUT;
SELECT @pagos_totales;

DROP PROCEDURE pagos_totales_persona;



-- Crea un procedimiento que calcule los pagos totales a partir de una fecha especifica
GO
CREATE PROCEDURE total_ventas
	@fecha DATE,
	@pagos_totales DECIMAL (10, 2) OUTPUT
AS
BEGIN
	SELECT @pagos_totales = SUM(p.amount) 
	FROM payment p 
	WHERE CAST(p.payment_date AS DATE) = @fecha;
END;
GO

DECLARE @pagos_totales DECIMAL(10, 2);
EXEC total_ventas @fecha = '2005-08-18', @pagos_totales = @pagos_totales OUTPUT
SELECT @pagos_totales;
