DROP EVENT IF EXISTS respaldo_empleados_diario;
USE empleados;

CREATE TABLE empleados_respaldo (
    empleado_id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellidos VARCHAR(100),
    email VARCHAR(100),
    celular VARCHAR(15),
    fecha_contrato DATE,
    id_puesto INT,
    salario DECIMAL(10, 2),
    id_departamento INT,
    FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto),
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento)
);


DELIMITER //
CREATE EVENT IF NOT EXISTS respaldo_empleados_diario
ON SCHEDULE EVERY 1 DAY
STARTS CURRENT_DATE + INTERVAL '05:50' HOUR_MINUTE
DO
BEGIN
INSERT INTO empleados_respaldo (empleado_id, nombre, apellidos, email, celular,
fecha_contrato, id_puesto, salario, id_departamento)
SELECT empleado_id, nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario,
id_departamento
FROM empleados.empleados
WHERE NOT EXISTS (
SELECT *
FROM empleados_respaldo.empleados er
WHERE er.empleado_id = empleados.empleado_id
AND er.nombre = empleados.nombre
AND er.apellidos = empleados.apellidos
AND er.email = empleados.email
AND er.celular = empleados.celular
AND er.fecha_contrato = empleados.fecha_contrato
);
END
//


SELECT * FROM empleados_respaldo;
SHOW VARIABLES LIKE 'event%';
SELECT * FROM information_schema.EVENTS;
