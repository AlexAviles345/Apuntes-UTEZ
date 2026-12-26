USE empleados;

-- Actualizar tabla empleados para añadir columna de status
ALTER TABLE empleados
ADD status VARCHAR(50) DEFAULT 0;

-- Ponerle al empleado de id 1 el status 1
UPDATE empleados
SET status = 1
WHERE empleado_id = 1;

-- Creación del evento
DELIMITER //
CREATE EVENT evento_alertas_prueba
ON SCHEDULE
EVERY 5 MINUTE
STARTS CURRENT_TIMESTAMP
ENDS CURRENT_TIMESTAMP + INTERVAL 30 MINUTE
DO
BEGIN
    IF (SELECT status FROM empleados WHERE empleado_id = 1) = 1 THEN
        UPDATE empleados
        SET status = 0
        WHERE empleado_id = 1;
    ELSE
        UPDATE empleados
        SET status = 1
        WHERE empleado_id = 1;
    END IF;
END//
DELIMITER ;
