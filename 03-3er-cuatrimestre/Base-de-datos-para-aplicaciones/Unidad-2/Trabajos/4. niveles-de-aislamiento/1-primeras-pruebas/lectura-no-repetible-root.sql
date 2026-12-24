-- 1. Ejemplo de lectura no repetible
USE sakila;

START TRANSACTION;
UPDATE inventory SET last_update = NOW() WHERE inventory_id = 2;

COMMIT;

SELECT * FROM inventory;
