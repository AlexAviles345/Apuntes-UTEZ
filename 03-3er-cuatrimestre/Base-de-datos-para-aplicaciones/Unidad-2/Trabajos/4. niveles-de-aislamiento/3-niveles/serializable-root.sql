-- Root
-- Nivel de aislamiento lectura fantasma
SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;
START TRANSACTION;
INSERT INTO rental(rental_date, inventory_id, customer_id, return_date, staff_id) VALUES(NOW(), 1, 1, NULL, 1);
COMMIT;
