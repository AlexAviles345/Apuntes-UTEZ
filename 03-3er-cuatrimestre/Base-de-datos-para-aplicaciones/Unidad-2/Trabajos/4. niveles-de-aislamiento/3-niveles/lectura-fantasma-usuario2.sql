USE sakila;

-- Transaccion A -- Tu usuario
START TRANSACTION;
SELECT COUNT(*) FROM rental WHERE customer_id = 1; -- 37

-- Devuelta en la primera sesion:
SELECT COUNT(*) FROM rental WHERE customer_id = 1;
COMMIT;
