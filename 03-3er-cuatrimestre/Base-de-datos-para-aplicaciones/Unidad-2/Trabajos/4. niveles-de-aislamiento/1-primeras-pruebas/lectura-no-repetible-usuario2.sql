-- 1. Ejemplo de lectura no repetible
USE sakila;

START TRANSACTION;
SELECT last_update FROM inventory WHERE inventory_id = 2;
