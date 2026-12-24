-- •       Crear una vista llamada available_films que incluya el título de la película y el número de
-- copias disponibles (recuerda que las copias disponibles estan en inventario)

CREATE VIEW available_films AS 
SELECT f.title AS titulo_pelicula, COUNT(*) AS copias_disponibles FROM film f 
INNER JOIN inventory i ON f.film_id = i.film_id 
GROUP BY f.film_id;

SELECT * FROM available_films;


-- •       Crea una consulta que me ayude a encontrar el actor que ha tenido una mayor partición en películas,
-- ordena los resultados de forma descendente y limita la salida a la primera fila).

SELECT a.first_name, a.last_name FROM actor a 
INNER JOIN film_actor fa ON a.actor_id = fa.actor_id 
GROUP BY a.actor_id ORDER BY COUNT(*) DESC LIMIT 1;




-- •       Crea una consulta que calcule el total de ingresos generados en el año 2006 

SELECT YEAR(payment_date) AS año, SUM(amount) AS ingresos_generados FROM payment 
GROUP BY año HAVING año = '2006';




-- •       Crear un procedimiento llamado ListActorsByFilm que acepte un parámetro de entrada film_title y
-- devuelva una lista de actores que han participado en la película específica enviada. 

DELIMITER //
CREATE PROCEDURE ListActorsByFilm ( IN film_title VARCHAR(255) )
BEGIN
	SELECT a.first_name, a.last_name FROM actor a
	INNER JOIN film_actor fa ON a.actor_id = fa.actor_id 
	INNER JOIN film f ON fa.film_id = f.film_id WHERE f.title = film_title;
END //
DELIMITER ;

CALL ListActorsByFilm ('ACADEMY DINOSAUR');
