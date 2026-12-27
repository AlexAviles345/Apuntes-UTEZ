USE empleados;

-- 2. Cuatro registros nuevos (van en la copia incremental)
INSERT INTO empleados (nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) VALUES
('Carla', 'Mendoza', 'carla.mendoza@example.com', '1234567890', '2025-01-14', 3, 55000, 50),
('David', 'Núñez', 'david.nunez@example.com', '9876543210', '2025-01-14', 4, 60000, 40),
('Elena', 'Martínez', 'elena.martinez@example.com', '4567891230', '2025-01-14', 2, 40000, 30),
('Francisco', 'Gómez', 'francisco.gomez@example.com', '7891234560', '2025-01-14', 6, 70000, 20);

-- 4.1 Vista con los empleados que ganan 50000 o menos
CREATE VIEW datos_empleados AS
SELECT DISTINCT e.nombre, e.apellidos, e.salario, d.nombre_departamento
FROM empleados e LEFT JOIN departamentos d
ON e.id_departamento = d.id_departamento
WHERE salario <= 50000;

-- 4.2 Disparador que impide registrar a un segundo rector
DELIMITER //
CREATE TRIGGER validar_rector
BEFORE INSERT ON empleados
FOR EACH ROW
BEGIN
    DECLARE total_rector INT;

    -- Contar cuántos empleados ya tienen el puesto de Rector
    SELECT COUNT(*)
    INTO total_rector
    FROM empleados
    WHERE id_puesto = 1;

    -- Si ya existe un rector y se intenta insertar otro
    IF NEW.id_puesto = 1 AND total_rector > 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Error: Solo puede existir un empleado con el cargo de Rector';
    END IF;
END//
DELIMITER ;

-- 4.3 Cambio de salario
UPDATE empleados SET salario = 60000 WHERE empleado_id = 3;
