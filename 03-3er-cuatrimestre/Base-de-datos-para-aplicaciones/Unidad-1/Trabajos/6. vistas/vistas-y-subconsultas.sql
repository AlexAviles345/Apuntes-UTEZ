USE sakila;
SELECT * FROM customer;

-- Se crea una vista
CREATE VIEW lista_clientes AS 
SELECT first_name, last_name FROM customer;

-- Se muestra la vista
SELECT * FROM lista_clientes;

CREATE VIEW ingresos_cliente AS
SELECT c.first_name nombre, c.last_name apellido, SUM(amount) AS ingresos
FROM customer c INNER JOIN payment p
ON c.customer_id = p.customer_id
GROUP BY nombre, apellido;

SELECT * FROM lista_clientes;

-- Actualizar una vista
CREATE OR REPLACE VIEW lista_clientes AS 
SELECT first_name, last_name, email FROM customer;

SELECT * FROM lista_clientes;

-- Eliminar vista
DROP VIEW lista_clientes;


-- Actividad vista
-- crear una vista que incluya una consulta más compleja. Por ejemplo, una vista que muestre el 
-- número de alquileres por cliente.
CREATE VIEW alquileres_clientes AS
SELECT c.first_name AS nombre, c.last_name AS apellido, COUNT(*) AS numero_alquileres FROM customer c INNER JOIN rental r 
ON c.customer_id = r.customer_id
GROUP BY nombre, apellido;

SELECT * FROM alquileres_clientes;

-- Actualiza la vista agregando tambien el email del cliente
CREATE OR REPLACE VIEW alquileres_clientes AS
SELECT c.first_name AS nombre, c.last_name AS apellido, COUNT(*) AS numero_alquileres, c.email FROM customer c INNER JOIN rental r 
ON c.customer_id = r.customer_id
GROUP BY nombre, apellido, email;

-- Elimina la vista creada
DROP VIEW alquileres_clientes;


-- SUBCONSULTAS

-- Total de rentas por cliente
SELECT c.customer_id id_cliente, c.first_name AS nombre, c.last_name AS apellido, COUNT(rental_id) cantidad 
FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
GROUP BY id_cliente, nombre, apellido;

-- Subconsulta usando FROM
SELECT rentas.id_cliente, rentas.cantidad_rentas
FROM(SELECT c.customer_id id_cliente, c.first_name AS nombre, c.last_name AS apellido, COUNT(rental_id) cantidad_rentas
	FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
	GROUP BY id_cliente, nombre, apellido) AS rentas 
    WHERE cantidad_rentas > 30;
    
-- Subconsulta usando SELECT  (para no usar JOIN)
SELECT first_name, last_name,
	(SELECT COUNT(rental_id) AS cantidad FROM rental r
	WHERE c.customer_id = r.customer_id) AS rentas
FROM customer c;

SELECT * FROM rental;  -- 2005-05-26
-- Primer nombre, apellido de los clientes que rentaron despues del 2005-05-26
-- Subconsulta con un WHERE
SELECT first_name, last_name FROM customer
WHERE customer_id IN 
				(SELECT customer_id FROM rental 
                WHERE rental_date > '2005-05-26');
