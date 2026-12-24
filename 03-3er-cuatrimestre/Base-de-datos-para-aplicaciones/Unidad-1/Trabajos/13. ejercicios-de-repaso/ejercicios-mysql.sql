use sakila;

-- Ejercicios consultas con funciones de agregación

-- 1. Crear un índice para mejorar la búsqueda de registros por fecha de alquiler, el  índice se debe llamar 
-- idx_rental_date en la columna rental_date de la tabla rental.
CREATE INDEX idx_rental_date ON rental(rental_date);
SELECT rental_date FROM rental;


-- 2. Crear un índice para mejorar la búsqueda de registros por fecha de devolución, el  índice se debe llamar 
-- idx_return_date en la columna return_date de la tabla rental.
CREATE INDEX idx_return_date ON rental(return_date); 


-- 3. Elimina los indices creados anteriormente
DROP INDEX idx_rental_date ON rental;
DROP INDEX idx_return_date ON rental;


-- 4. Crear un índice compuesto llamado idx_rental_return_date en las columnas rental_date y return_date de la
-- tabla rental.
CREATE INDEX idx_rental_return_date ON rental(rental_date,return_date);


-- 5. Crear una vista llamada actor_film_view que incluya el nombre del actor y el título de la película en la que actua.
CREATE VIEW actor_film_view AS 
SELECT a.first_name, f.title FROM actor a INNER JOIN film_actor fa ON a.actor_id = fa.actor_id 
INNER JOIN film f ON fa.film_id = f.film_id;

SELECT * from actor_film_view;


-- 6. Crear una vista llamada customer_revenue que incluya el nombre del cliente y el total de ingresos generados.
CREATE VIEW customer_revenue AS 
SELECT c.first_name, SUM(p.amount) AS ingresos_generados FROM customer c 
INNER JOIN payment p ON c.customer_id = p.customer_id GROUP BY c.customer_id;

SELECT * from customer_revenue;


-- 7. Crear una vista llamada available_films que incluya el título de la película y el número de copias disponibles 
-- (recuerda que las copias disponibles estan en inventario)
CREATE VIEW available_films AS
SELECT f.title, COUNT(*) AS num_copias FROM film f 
INNER JOIN inventory i ON f.film_id = i.film_id GROUP BY f.film_id;

SELECT * FROM available_films;


-- 8. Crea una consulta que me ayude a encontrar la fecha del primer y último alquiler realizado.
SELECT MIN(rental_date) AS primer_alquiler, MAX(rental_date) AS ultimo_alquiler FROM rental;


-- 9. Crea una consulta que me ayude a calcular la duración promedio de las películas.
SELECT AVG(length) AS duracion_promedio FROM film;


-- 10. Crea una consulta que me ayude a contar el número de alquileres realizados por cada tienda.
SELECT s.store_id, COUNT(s.store_id) AS numero_alquileres
FROM store s INNER JOIN inventory i ON s.store_id = i.store_id 
INNER JOIN rental r ON i.inventory_id = r.inventory_id
GROUP BY s.store_id;


-- 11. Crea una consulta que me ayude a calcular el número total de alquileres realizados en cada mes, 
-- agrupalos por año y por mes(usa YEAR(rental_date) y MOTH(rental_date) para extraer el año y mes del campo).
SELECT MONTH(rental_date) AS mes, YEAR(rental_date) AS año, COUNT(*) AS alquileres_por_mes 
FROM rental GROUP BY YEAR(rental_date), MONTH(rental_date);


-- 12. Crea una consulta que me ayude a obtener el ingreso promedio generado por cada cliente.
SELECT c.customer_id, c.first_name, c.last_name, AVG(p.amount) AS ingreso_promedio FROM customer c 
INNER JOIN payment p ON c.customer_id = p.customer_id GROUP BY c.customer_id;


-- 13. Crea una consulta que me ayude a calcular el ingreso total y el ingreso promedio generado por cada 
-- categoría de película.
SELECT f.title, SUM(amount) AS ingreso_total, AVG(amount) AS ingreso_promedio
FROM film f INNER JOIN inventory i ON f.film_id = i.film_id 
INNER JOIN rental r ON i.inventory_id = r.inventory_id
INNER JOIN payment p ON r.rental_id = p.rental_id GROUP BY f.film_id;


-- 14. Calcular el número de películas lanzadas en cada año.
SELECT release_year, COUNT(*) FROM film GROUP BY release_year;


-- 15. Crea una consulta que me ayude a encontrar el actor que ha tenido una mayor partición en peliculas 
-- (Utiliza COUNT para contar el número de películas en las que ha participado cada actor, ordena los resultados 
-- de forma descendente y limita la salida a la primera fila).
SELECT a.actor_id, a.first_name, a.last_name, COUNT(film_id) AS num_peliculas
FROM actor a INNER JOIN film_actor fa ON a.actor_id = fa.actor_id
GROUP BY a.actor_id ORDER BY num_peliculas DESC LIMIT 1;


-- 16. Encontrar los clientes que han realizado más de 10 alquileres. (has uso de having)
SELECT c.first_name, c.last_name, COUNT(*) AS num_alquileres FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id 
GROUP BY c.customer_id HAVING num_alquileres > 10;


-- 17. Crea una consulta que calcule el total de ingresos generados en el año 2006.
SELECT SUM(amount) AS ingresos_2006 FROM payment WHERE YEAR(payment_date) = '2006';


-- 18. Escribir una consulta que encuentre todos los clientes(nombre, apellido, email) que realizaron alquileres 
-- en el rango de fechas '2005-05-29' y '2006-01-26'.
SELECT c.first_name, c.last_name, c.email FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id 
WHERE DATE(r.rental_date) >= '2005-05-29' AND DATE(r.rental_date) <= '2006-01-26';

SELECT c.first_name, c.last_name, c.email FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id 
WHERE DATE(r.rental_date) BETWEEN '2005-05-29' AND '2006-01-26';




-- Realiza los siguientes procedimientos almacenados en MySQL y SQL Server

-- 1. Crear un procedimiento almacenado llamado TotalRentalsByFilm que acepte un parámetro de entrada film_title y 
-- que calcule el total de alquileres realizados por esa película específica. 
DELIMITER //
CREATE PROCEDURE TotalRentalsByFilm(IN film_title VARCHAR(255), OUT total_alquileres INT)
BEGIN
	SELECT COUNT(*) INTO total_alquileres FROM film f 
	INNER JOIN inventory i ON f.film_id = i.film_id 
	INNER JOIN rental r ON i.inventory_id = r.inventory_id
    WHERE f.title = film_title;
END //
DELIMITER ;

CALL TotalRentalsByFilm("ACADEMY DINOSAUR", @total_alquileres);
SELECT @total_alquileres;


-- 2. Crear un procedimiento llamado ListFilmsByCategory que acepte un parámetro de entrada llamado category_name 
-- y devuelva una lista de películas dependiendo de la categoria que le envies de entrada.
DELIMITER //
CREATE PROCEDURE ListFilmsByCategory( IN category_name VARCHAR(25))
BEGIN
	SELECT f.title FROM film f 
	INNER JOIN film_category fc ON f.film_id = fc.film_id 
	INNER JOIN category c ON fc.category_id = c.category_id WHERE c.name = category_name;
END //
DELIMITER ;

CALL ListFilmsByCategory("Action");


-- 3. Crear un procedimiento llamado ListActorsByFilm que acepte un parámetro de entrada film_title y 
-- devuelva una lista de actores que han participado en la película específica enviada.
DELIMITER //
CREATE PROCEDURE ListActorsByFilm( IN film_title VARCHAR(255) )
BEGIN
	SELECT a.first_name, a.last_name FROM actor a
	INNER JOIN film_actor fa ON a.actor_id = fa.actor_id
	INNER JOIN film f ON fa.film_id = f.film_id 
    WHERE f.title = film_title;
END //
DELIMITER ;

CALL ListActorsByFilm("ACADEMY DINOSAUR");


-- 4. Crear un procedimiento almacenado llamado CalculateCustomerRevenueStatus que acepte un parámetro de entrada
-- customer_id que determine el estado de ingresos de un cliente como 'Bajo', 'Medio' o 'Alto' basado en el total
-- de ingresos generados (El estado será 'Alto' si el total de ingresos es mayor a 1000, 'Medio' si está entre 
-- 500 y 1000, y 'Bajo' en caso contrario)
DELIMITER //
CREATE PROCEDURE CalculateCustomerRevenueStatus( IN customer_id SMALLINT, 
OUT estado VARCHAR(10), OUt ingresos DECIMAL(5,2))
BEGIN
	SELECT SUM(p.amount) INTO ingresos FROM payment p
    GROUP BY p.customer_id HAVING p.customer_id = customer_id;
    
    IF ingresos > 1000 THEN 
		SET estado = "Alto";
	ELSEIF ingresos BETWEEN 500 AND 1000 THEN
		SET estado = "Medio";
    ELSE
		SET estado = "Bajo";
    END IF;
END //
DELIMITER ;

CALL CalculateCustomerRevenueStatus(1, @estado, @ingresos);
SELECT @estado, @ingresos;


-- 5. Crear un procedimiento llamado UpdateRentalReturnDate que acepte dos parámetros de entrada rental_id y 
-- new_return_date, este debe de actualizar la fecha de devolución del alquiler.
DELIMITER //
CREATE PROCEDURE UpdateRentalReturnDate(IN rental_id INT, IN new_return_date DATETIME)
BEGIN
	UPDATE rental r SET return_date = new_return_date WHERE r.rental_id = rental_id;
END //
DELIMITER ;

CALL UpdateRentalReturnDate(100, '2024/06/12 10:50:59');


-- 6. Crear un procedimiento llamado TotalRevenueByFilmCategory que acepte un parámetro de entrada category_name 
-- y devuelva el ingreso total(pagos) recadaudos de dicha categoria.
DELIMITER //
CREATE PROCEDURE TotalRevenueByFilmCategory( IN category_name VARCHAR(25), OUT ingreso_total INT)
BEGIN
	SELECT SUM(p.amount) INTO ingreso_total FROM category c 
    INNER JOIN film_category fc ON c.category_id = fc.category_id
	INNER JOIN film f ON fc.film_id = f.film_id
	INNER JOIN inventory i ON f.film_id = i.film_id
	INNER JOIN rental r ON i.inventory_id = r.inventory_id
	INNER JOIN payment p ON r.rental_id = p.rental_id 
	WHERE c.name = category_name;
END //
DELIMITER ;

CALL TotalRevenueByFilmCategory("Action", @ingreso_total);
SELECT @ingreso_total;


-- Realiza los siguientes disparadores en MySQL 

-- 1. Crear un trigger que se active después de actualizar un registro en la tabla payment y registre los cambios 
-- en una tabla llamada auditoría payment_audit.
	-- Crear la tabla payment_audit para registrar los cambios.
    CREATE TABLE payment_audit (
		audit_id INT AUTO_INCREMENT PRIMARY KEY,
        payment_id SMALLINT,
        old_customer_id SMALLINT,
        new_customer_id SMALLINT,
        old_staff_id TINYINT,
        new_staff_id TINYINT,
        old_rental_id INT,
        new_rental_id INT,
        action VARCHAR(10),
		action_date DATETIME
    );
    
	-- Crear un trigger llamado after_payment_update que registre los cambios en la tabla payment_audit.
    DELIMITER //
    CREATE TRIGGER after_payment_update
    AFTER UPDATE ON payment
    FOR EACH ROW
    BEGIN
		INSERT INTO payment_audit(payment_id, old_customer_id, new_customer_id, old_staff_id, new_staff_id, 
        old_rental_id, new_rental_id, action, action_date)
        VALUES(new.payment_id,OLD.customer_id, NEW.customer_id,OLD.staff_id, NEW.staff_id, OLD.rental_id, NEW.rental_id,
        'UPDATE', NOW());
    END //
    DELIMITER ;
    
    UPDATE payment SET customer_id = 3, staff_id = 2 WHERE payment_id = 100;
    select * from payment;
    select * from payment_audit;
    
    
-- 2. Crear un trigger que se active después de eliminar un registro en la tabla inventory y registre la eliminación 
-- en una tabla de auditoría inventory_delete_audit.
	-- Crear la tabla inventory_delete_audit para registrar las eliminaciones.
    CREATE TABLE inventory_delete_audit(
		audit_id INT AUTO_INCREMENT PRIMARY KEY,
        old_inventory_id MEDIUMINT,
        old_film_id SMALLINT,
        old_store_id TINYINT,
        action VARCHAR(10),
        action_date DATETIME
    );
    
	-- Crear un trigger llamado after_inventory_delete que registre las eliminaciones en la tabla 
    -- inventory_delete_audit.
    DELIMITER //
    CREATE TRIGGER after_inventory_delete
    AFTER DELETE ON inventory
    FOR EACH ROW
    BEGIN
		INSERT INTO inventory_delete_audit(old_inventory_id, old_film_id, old_store_id, action, action_date) 
        VALUES( OLD.inventory_id, OLD.film_id, OLD.store_id, 'DELETE', NOW() );
    END //
    DELIMITER ;
    
    DELETE FROM rental WHERE inventory_id = 9;
    DELETE FROM inventory WHERE inventory_id = 9;
    
    SELECT * FROM inventory_delete_audit;
    SELECT * FROM inventory;
    
    
-- 3. Crear un trigger que se active antes de eliminar un registro en la tabla customer y 
-- registre la eliminación en una tabla de auditoría customer_audit.
	-- Crear la tabla customer_audit para registrar las eliminaciones.
    CREATE TABLE customer_audit(
		audit_id INT AUTO_INCREMENT PRIMARY KEY,
        old_customer_id SMALLINT,
        old_store_id TINYINT,
        old_address_id SMALLINT,
        action VARCHAR(10),
        action_date DATETIME
    );
    
	-- Crear un trigger llamado before_customer_delete que registre las eliminaciones en la tabla customer_audit.
    DELIMITER //
    CREATE TRIGGER before_customer_delete
    BEFORE DELETE ON customer
    FOR EACH ROW
    BEGIN
		INSERT INTO customer_audit(old_customer_id, old_store_id, old_address_id, action, action_date) 
        VALUES(OLD.customer_id, OLD.store_id, OLD.address_id, 'DELETE', NOW());
	END //
    DELIMITER ;
    
    DELETE FROM payment WHERE customer_id = 9;
    DELETE FROM rental WHERE customer_id = 9;
    DELETE FROM customer WHERE customer_id = 9;
    
    SELECT * FROM payment;
    SELECT * FROM customer_id;
    SELECT * FROM customer;
    SELECT * FROM customer_audit;
