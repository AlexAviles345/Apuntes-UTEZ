-- Root
-- Nivel de aislamiento para evitar la lectura sucia
SET TRANSACTION ISOLATION LEVEL READ COMMITTED;
START TRANSACTION;
UPDATE payment SET amount = 10.99 WHERE payment_id = 1;
COMMIT;
ROLLBACK;

-- 1. Estandarizar el dato amount
UPDATE payment SET amount = 2.99 WHERE payment_id = 1;
SELECT * FROM payment;
