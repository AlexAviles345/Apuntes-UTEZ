-- 2.- Ejemplo de lectura sucia
USE sakila;

START TRANSACTION;
SELECT amount FROM payment WHERE payment_id = 1;


ROLLBACK;
