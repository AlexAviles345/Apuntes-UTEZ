USE biblioteca;

DELIMITER //
CREATE EVENT evento_alertas_prueba
ON SCHEDULE
EVERY 1 MINUTE
STARTS CURRENT_TIMESTAMP
ENDS CURRENT_TIMESTAMP + INTERVAL 5 minute
DO BEGIN
INSERT INTO alertas(mensaje, fecha)VALUES('nueva alerta', NOW());
END;
//

SELECT * FROM alertas;
SHOW VARIABLES LIKE 'event%';
SELECT * FROM information_schema.EVENTS;
