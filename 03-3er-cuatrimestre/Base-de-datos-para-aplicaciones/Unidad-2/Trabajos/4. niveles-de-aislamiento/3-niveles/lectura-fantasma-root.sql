USE sakila;

-- Mientras tanto en otra sesión
-- Transaccion B -- root
START TRANSACTION;
INSERT INTO rental(rental_date, inventory_id, customer_id, return_date, staff_id)
VALUES(NOW(), 1, 1, NULL, 1);
COMMIT;
