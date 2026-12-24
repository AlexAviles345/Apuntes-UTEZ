use sakila;

-- Crear una vista donde se muestren los clientes que han tenido mas de 20 rentas/alquileres
-- y tambien mostrar su gasto total de rentas/alquileres
-- || first_name || last_name || rental || payment
-- || Johan      || Smith     ||   30   || 2345

CREATE VIEW alquileres_clientes AS
SELECT c.first_name, c.last_name, COUNT(*) AS rental, SUM(p.amount) AS payment 
FROM customer c INNER JOIN payment p ON c.customer_id = p.customer_id 
INNER JOIN rental r ON p.rental_id = r.rental_id GROUP BY c.first_name, c.last_name
HAVING rental > 20;

SELECT * FROM alquileres_clientes;

DROP VIEW alquileres_clientes;
