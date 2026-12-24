use sakila;

-- Crea un procedimiento almacenado que calcule los ingresos totales a partir de un número de tienda que yo ingrese.
DELIMITER //
CREATE PROCEDURE listStoreTotalProfits(IN id TINYINT)
BEGIN
	SELECT s.store_id AS id_tienda, SUM(p.amount) AS ingreso_total 
	FROM store s INNER JOIN customer c ON s.store_id = c.store_id 
	INNER JOIN payment p ON c.customer_id = p.customer_id GROUP BY s.store_id
    HAVING store_id = id;
END //
DELIMITER ;

CALL listStoreTotalProfits(1);


-- Crea un procedimiento que liste las peliculas lanzadas en un año especifico (IN realease_year YEAR )
DELIMITER //
CREATE PROCEDURE listFilmsReleaseYear(IN realease_year YEAR )
BEGIN
	SELECT f.title AS nombre_pelicula, f.release_year AS año_lanzamiento 
    FROM film f WHERE f.release_year = realease_year;
END //
DELIMITER ;

CALL listFilmsReleaseYear(2006);
