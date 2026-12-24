USE sakila;

-- Crea un procedimiento almacenado que obtenga/busque la informacion de un cliente por id
DELIMITER //
CREATE PROCEDURE getCustomer(IN id INT)
BEGIN
	SELECT first_name, last_name FROM customer WHERE customer_id = id;
END //
DELIMITER ;

-- Manda a llamar el procedimiento
CALL getCustomer(34);

-- Borrar el procedimiento
DROP PROCEDURE getCustomer;

-- Crea un procedimiento a partir de esta consulta:
-- Crea una consulta que liste los nombres de las peliculas con su categoria
-- que nos liste las peliculas dependiendo de la categoria que yo le indique

DELIMITER //
CREATE PROCEDURE listFilmsbyCategory(IN category_name VARCHAR(30))
BEGIN
	SELECT f.title, c.name FROM film f INNER JOIN film_category fc ON f.film_id = fc.film_id 
	INNER JOIN category c ON fc.category_id = c.category_id WHERE c.name = category_name;
END //
DELIMITER ;

CALL listFilmsbyCategory('Drama');

-- Crear un procedimiento almacenado que liste todos los clientes que viven en un pais especifico
-- Primer nombre, apellido, nombre pais
DELIMITER //
CREATE PROCEDURE listCustomersbyCountry(IN name_country VARCHAR(50))
BEGIN
	SELECT c.first_name AS nombre, c.last_name AS apellido, co.country AS nombre_pais 
	FROM customer c INNER JOIN address a ON c.address_id = a.address_id
	INNER JOIN city ci ON a.city_id = ci.city_id
	INNER JOIN country co ON ci.country_id = co.country_id
    WHERE co.country = name_country;
END //
DELIMITER ;

CALL listCustomersbyCountry('Canada');
