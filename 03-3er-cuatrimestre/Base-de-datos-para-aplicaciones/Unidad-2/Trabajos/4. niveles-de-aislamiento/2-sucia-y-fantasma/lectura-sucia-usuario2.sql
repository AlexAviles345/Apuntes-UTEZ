USE sakila;
-- LECTURA SUCIA --usuario nuevo
START TRANSACTION;
SELECT amount FROM payment WHERE payment_id = 1;
