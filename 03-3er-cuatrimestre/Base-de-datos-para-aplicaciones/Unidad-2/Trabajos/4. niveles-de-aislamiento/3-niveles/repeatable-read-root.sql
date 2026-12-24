-- root
-- Nivel de aislamiento lectura no repetible
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;
UPDATE inventory SET last_update = NOW()
WHERE inventory_id = 1;
COMMIT;

SELECT * FROM inventory;
