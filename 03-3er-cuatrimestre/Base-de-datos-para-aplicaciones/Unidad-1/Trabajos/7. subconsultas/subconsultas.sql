use sakila;

-- Lista los títulos de todas las películas disponibles en el inventario, es decir, que no están actualmente alquiladas.

SELECT f.film_id AS id_pelicula, f.title AS peliculas_disponibles FROM film f 
INNER JOIN inventory i ON f.film_id = i.film_id 
LEFT OUTER JOIN rental r ON i.inventory_id = r.inventory_id 
WHERE r.inventory_id IS NULL;

SELECT f.film_id AS id_pelicula, f.title AS peliculas_disponibles FROM film f WHERE f.film_id IN 
(SELECT film_id FROM inventory WHERE inventory_id NOT IN (SELECT inventory_id FROM rental));



-- Encuentra los 10 clientes que han realizado más alquileres.

SELECT c.first_name AS nombre, c.last_name AS apellidos, COUNT(*) AS numero_alquileres
FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id 
GROUP BY c.first_name, c.last_name ORDER BY numero_alquileres DESC LIMIT 10;

SELECT c.first_name AS nombre, c.last_name AS apellidos, 
(SELECT COUNT(*) FROM rental r WHERE r.customer_id = c.customer_id) AS numero_alquileres FROM customer c
ORDER BY numero_alquileres DESC LIMIT 10;



-- Calcula los ingresos totales generados por cada tienda.

SELECT s.store_id AS id_tienda, SUM(p.amount) AS ingresos_totales 
FROM store s INNER JOIN customer c ON s.store_id = c.store_id 
INNER JOIN payment p ON c.customer_id = p.customer_id GROUP BY s.store_id;

SELECT s.store_id AS id_tienda, 
	(SELECT SUM(p.amount) FROM customer c INNER JOIN payment p 
	ON c.customer_id = p.customer_id WHERE s.store_id = c.store_id GROUP BY s.store_id) 
AS ingresos_totales FROM store s;



-- Lista los nombres de los actores que han actuado en la película "ACADEMY DINOSAUR".

SELECT a.first_name AS nombre, a.last_name AS apellido, f.film_id AS id_pelicula, f.title AS titulo_pelicula FROM actor a 
INNER JOIN film_actor fm ON a.actor_id = fm.actor_id 
INNER JOIN film f ON fm.film_id = f.film_id WHERE f.title = "ACADEMY DINOSAUR";



-- Encuentra los títulos de las películas alquiladas por el cliente con el nombre "John Smith".
SELECT f.title AS titulo_pelicula_John_Smith FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN inventory i ON r.inventory_id = i.inventory_id 
INNER JOIN film f ON i.film_id = f.film_id WHERE c.first_name = "John" AND c.last_name = "Smith";



-- Encuentra los clientes que tienen la mayor cantidad de pagos retrasados (asumiendo que un pago retrasado es uno que se realizó después de la fecha de devolución esperada).
SELECT c.customer_id, c.first_name AS nombre, c.last_name AS apellido, COUNT(*) AS pagos_atrasados
FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN payment p ON r.rental_id = p.rental_id
WHERE p.payment_date > r.return_date 
GROUP BY c.customer_id, c.first_name, c.last_name, p.payment_date, r.return_date
ORDER BY pagos_atrasados DESC; 



-- Encuentra las categorías que tienen más de 50 películas.
SELECT c.name AS categorias, count(f.film_id) as total_peliculas from category c
INNER JOIN film_category fi ON fi.category_id=c.category_id
INNER JOIN film f ON fi.film_id=f.film_id
GROUP BY c.name HAVING total_peliculas > 50;



-- Encuentra los nombres de los actores que han actuado en películas de la categoría 'Action'.
SELECT DISTINCT a.actor_id AS id_actor ,a.first_name AS nombre, a.last_name AS apellido FROM actor a
INNER JOIN film_actor fa ON a.actor_id = fa.actor_id
INNER JOIN film f ON fa.film_id = f.film_id
INNER JOIN film_category fc ON f.film_id = fc.film_id
INNER JOIN category c ON fc.category_id = c.category_id
WHERE c.name = 'Action';



-- Encuentra las tiendas que tienen más de 1000 películas en inventario.
SELECT s.store_id AS num_tienda, COUNT(i.inventory_id) AS total_peliculas FROM store s
INNER JOIN inventory i ON s.store_id = i.store_id
GROUP BY s.store_id HAVING total_peliculas > 1000;



-- Encuentra los nombres de los clientes que han alquilado películas de la categoría 'Comedy'.
SELECT DISTINCT c.first_name AS nombre, c.last_name AS apellido FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN inventory i ON r.inventory_id = i.inventory_id
INNER JOIN film f ON i.film_id = f.film_id
INNER JOIN film_category fc ON f.film_id = fc.film_id
INNER JOIN category ca ON fc.category_id = ca.category_id
WHERE ca.name = 'Comedy';
