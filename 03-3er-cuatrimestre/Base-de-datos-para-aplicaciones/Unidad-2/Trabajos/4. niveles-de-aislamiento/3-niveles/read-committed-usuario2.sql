-- Su usuario
-- Nivel de aislamient lectura sucia
SET TRANSACTION ISOLATION LEVEL READ COMMITTED;
START TRANSACTION;
SELECT amount FROM payment WHERE payment_id = 1;
