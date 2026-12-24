SELECT * FROM customer;
SELECT * FROM payment;
SELECT * FROM rental;
SELECT * FROM inventory;
SELECT * FROM film;
SELECT * FROM store;

SELECT COUNT(customer_id) AS cantidad_clientes FROM customer;
SELECT COUNT(film_id) AS cantidad_peliculas FROM film;

-- La cantidad de dinero generada por cada cliente
SELECT c.first_name nombre, c.last_name apellido, SUM(amount) AS ingresos
FROM customer c INNER JOIN payment p
ON c.customer_id = p.customer_id
GROUP BY nombre, apellido;

-- Primer nombre, apellido de cada cliente con el titulo de las peliculas que ha rentado
SELECT c.first_name nombre, c.last_name apellido, f.title
FROM customer c 
INNER JOIN rental r ON c.customer_id = r.customer_id
INNER JOIN inventory i ON r.inventory_id = i.inventory_id
INNER JOIN film f ON i.film_id = f.film_id;

-- Devolver la cantidad de peliculas disponibles por cada tienda
SELECT s.store_id AS id_tienda, COUNT(*) AS peliculas_disponibles FROM film f 
INNER JOIN inventory i ON f.film_id = i.film_id 
INNER JOIN store s ON i.store_id = s.store_id
GROUP BY s.store_id;

-- Contar el numero de alquileres realizados por cada cliente
SELECT c.first_name nombre, c.last_name apellido, COUNT(*) AS numero_alquileres
FROM customer c INNER JOIN rental r ON c.customer_id = r.customer_id GROUP BY nombre, apellido;

-- INDICES
show index from customer;

select first_name, last_name FROM customer ORDER BY last_name;

SET profiling = 1;
show profiles; -- Ve el tiempo de ejecucion

-- Indices simples (tienen 1 columna)
CREATE INDEX idx_customer_firts_name ON customer(first_name);

-- Indice compuesto (tienen 2 columnas)
CREATE INDEX idx_customer_first_name_last ON customer(first_name, last_name);

-- Eliminar un indice
DROP INDEX idx_customer_firts_name ON customer;

SHOW INDEX FROM customer;
select first_name, last_name FROM customer ORDER BY first_name;


-- ACTIVIDAD INDICES --
-- Crea un índice en la columna title de la tabla film para optimizar las consultas que buscan películas por su título.
CREATE INDEX idx_film_title ON film(title);

-- Crea un indice compuesto llamado idx_payment_customer_date de las columnas customer_id, payment_date
CREATE INDEX idx_payment_customer_date ON payment(customer_id, payment_date);

-- Crea un índice compuesto en las columnas store_id y film_id de la tabla inventory para optimizar las consultas que gestionan el inventario por tienda y película.
CREATE INDEX idx_inventory_store_film ON inventory(store_id, film_id);

-- Verifica todos los índices existentes en la tabla payment.
SHOW INDEX FROM payment;

-- Elimina el índice del titulo de la pelicula creado en el primer punto
DROP INDEX idx_film_title ON film;
