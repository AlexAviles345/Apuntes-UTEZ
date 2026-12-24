-- Su usuario
-- Nivel de aislamiento para evitar la lectura fantasma
SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;
START TRANSACTION;
SELECT COUNT(*) FROM rental WHERE inventory_id = 1;

-- 9
