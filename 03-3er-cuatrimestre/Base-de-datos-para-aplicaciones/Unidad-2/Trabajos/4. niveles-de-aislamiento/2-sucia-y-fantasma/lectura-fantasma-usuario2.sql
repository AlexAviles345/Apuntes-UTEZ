USE sakila;
-- LECTURA FANTASMA --usuario nuevo
START TRANSACTION;
SELECT COUNT(*) FROM rental WHERE customer_id = 1;
