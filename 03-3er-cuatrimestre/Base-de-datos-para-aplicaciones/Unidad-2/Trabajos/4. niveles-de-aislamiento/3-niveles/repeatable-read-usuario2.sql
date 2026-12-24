-- Su usuario
-- Nivel de aislamiento para la lectura no repetible
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
SELECT last_update FROM inventory WHERE inventory_id = 1;


-- 2024-06-28 11:07:56
