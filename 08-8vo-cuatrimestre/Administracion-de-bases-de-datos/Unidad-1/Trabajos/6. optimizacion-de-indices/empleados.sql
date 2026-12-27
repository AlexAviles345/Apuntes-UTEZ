USE empleados;

-- Indices de todas las tablas de empleados
SELECT
    TABLE_NAME,
    INDEX_NAME,
    COLUMN_NAME,
    NON_UNIQUE,
    SEQ_IN_INDEX,
    CARDINALITY,
    INDEX_TYPE
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'empleados'
ORDER BY TABLE_NAME, INDEX_NAME, SEQ_IN_INDEX;

-- Consulta y verifica la fragmentación y el espacio ocupado por las tablas de la base de datos de empleados
SELECT TABLE_SCHEMA,
TABLE_NAME,
ENGINE,
DATA_LENGTH,
INDEX_LENGTH,
DATA_FREE
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'empleados';

-- Evalúa la cardinalidad de los índices y su efectividad en las consultas (Selecciona una tabla por cada base de datos).
-- (en el caso de que ninguna tabla cuente con un índice diferente a la llave primaria, agregar un índice a una tabla)
SHOW INDEX FROM empleados;
CREATE INDEX idx_nombre_apellidos ON empleados (nombre, apellidos);

-- Crea y elimina índices en las tablas seleccionadas.
CREATE INDEX idx_nombre_email ON empleados (nombre, email);
CREATE INDEX idx_celular ON empleados (celular);
CREATE INDEX idx_fecha_contrato ON empleados (fecha_contrato);
CREATE INDEX idx_salario ON empleados (salario);
DROP INDEX idx_fecha_contrato ON empleados;
DROP INDEX idx_salario ON empleados;

SHOW INDEX FROM empleados;

-- Inserta y elimina registros en las tablas donde hayas identificado índices.
INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) 
VALUES ('Alexandro', 'Ceron Aviles', 'alexandro@example.com', '54465456', '2023-04-12', '2', '60000.00', '20');
INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) 
VALUES ('Mariana', 'Lopez Hernandez', 'mariana@example.com', '5512345678', '2023-06-15', '2', '61000.00', '20');
DELETE FROM empleados WHERE empleado_id = 27;
INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) 
VALUES ('Carlos', 'Ramirez Torres', 'carlos@example.com', '5523456789', '2023-07-20', '2', '59500.00', '20');
DELETE FROM empleados WHERE empleado_id = 28;
INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) 
VALUES ('Daniela', 'Gomez Perez', 'daniela@example.com', '5534567890', '2023-09-05', '2', '60500.00', '20');
INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) 
VALUES ('Jorge', 'Martinez Diaz', 'jorge@example.com', '5545678901', '2023-11-10', '2', '62000.00', '20');
SELECT * FROM empleados.empleados;

SHOW TABLE STATUS LIKE 'empleados';

-- Evalúa nuevamente el estado de los índices.
SHOW INDEX FROM empleados;
ANALYZE TABLE empleados;

-- Reorganiza, reconstruye o elimina índices según la información actualizada.
DROP INDEX idx_nombre_apellidos ON empleados;
DROP INDEX idx_nombre_email ON empleados;
DROP INDEX idx_celular ON empleados;

-- • Crea un evento programado que se ejecute a partir de hoy, cada mes, para optimizar los índices según la información obtenida en los análisis previos.
-- • El evento debe determinar si los índices necesitan ser reorganizados o reconstruidos y aplicar la acción correspondiente.
-- • El evento deberá llevar el nombre optimizacion_indices_nombre_tabla.

DELIMITER $$
CREATE EVENT optimizacion_indices_empleados
ON SCHEDULE EVERY 1 MONTH
STARTS CURRENT_TIMESTAMP
DO
BEGIN
    DECLARE v_data_length BIGINT;
    DECLARE v_index_length BIGINT;
    DECLARE v_data_free BIGINT;
    DECLARE v_total BIGINT;
    DECLARE v_porcentaje DECIMAL(10,2);
    -- Obtener información de la tabla
    SELECT DATA_LENGTH, INDEX_LENGTH, DATA_FREE
    INTO v_data_length, v_index_length, v_data_free
    FROM information_schema.TABLES
    WHERE TABLE_SCHEMA = 'empleados'
      AND TABLE_NAME = 'empleados';
    -- Calcular total
    SET v_total = v_data_length + v_index_length;
    -- Calcular porcentaje de fragmentación
    SET v_porcentaje = (v_data_free / v_total) * 100;
    -- Si es mayor al 15% → reconstruir
    IF v_porcentaje > 15 THEN
        OPTIMIZE TABLE empleados;
    -- Si es mayor al 10% → reorganizar
    ELSEIF v_porcentaje > 10 THEN
        ALTER TABLE empleados ENGINE=INNODB;
    END IF;
END$$
DELIMITER ;
