USE biblioteca;

-- Indices de todas las tablas de biblioteca
SELECT
    TABLE_NAME,
    INDEX_NAME,
    COLUMN_NAME,
    NON_UNIQUE,
    SEQ_IN_INDEX,
    CARDINALITY,
    INDEX_TYPE
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'biblioteca'
ORDER BY TABLE_NAME, INDEX_NAME, SEQ_IN_INDEX;

-- Consulta y verifica la fragmentación y el espacio ocupado por las tablas de la base de datos de biblioteca
SELECT TABLE_SCHEMA,
TABLE_NAME,
ENGINE,
DATA_LENGTH,
INDEX_LENGTH,
DATA_FREE
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'biblioteca';

-- Evalúa la cardinalidad de los índices y su efectividad en las consultas (Selecciona una tabla por cada base de datos).
-- (en el caso de que ninguna tabla cuente con un índice diferente a la llave primaria, agregar un índice a una tabla)
SHOW INDEX FROM autores;
CREATE INDEX idx_nombre_nacionalidad ON autores (nombre, nacionalidad);

-- Crea y elimina índices en las tablas seleccionadas.
CREATE INDEX idx_nacionalidad ON autores (nacionalidad);
CREATE INDEX idx_nacionalidad_nacimiento ON autores (nacionalidad, fecha_nacimiento);
CREATE INDEX idx_nacimiento ON autores (fecha_nacimiento);
CREATE INDEX idx_autor_nacimiento ON autores (id_autor, fecha_nacimiento);
DROP INDEX idx_autor_nacimiento ON autores;
DROP INDEX idx_nacionalidad_nacimiento ON autores;

SHOW INDEX FROM autores;

-- Inserta y elimina registros en las tablas donde hayas identificado índices.
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES ('Alexandro', 'Mexicano', '2002-01-01');
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES ('Lourdes', 'Chilena', '2004-05-29');
DELETE FROM autores WHERE id_autor = 6;
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES ('Alan', 'Portugues', '2004-05-23');
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES ('Juan', 'Ingles', '2004-05-23');
DELETE FROM autores WHERE id_autor = 8;
DELETE FROM autores WHERE id_autor = 9;
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES ('Christopher', 'Ingles', '2004-05-24');
SELECT * FROM biblioteca.autores;

SHOW TABLE STATUS LIKE 'autores';

-- Evalúa nuevamente el estado de los índices.
SHOW INDEX FROM autores;
ANALYZE TABLE autores;

-- Reorganiza, reconstruye o elimina índices según la información actualizada.
DROP INDEX idx_nombre_nacionalidad ON autores;
DROP INDEX idx_nacionalidad ON autores;
DROP INDEX idx_nacimiento ON autores;



-- • Crea un evento programado que se ejecute a partir de hoy, cada mes, para optimizar los índices según la información obtenida en los análisis previos.
-- • El evento debe determinar si los índices necesitan ser reorganizados o reconstruidos y aplicar la acción correspondiente.
-- • El evento deberá llevar el nombre optimizacion_indices_nombre_tabla.

DELIMITER $$
CREATE EVENT optimizacion_indices_autores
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
    WHERE TABLE_SCHEMA = 'autores'
      AND TABLE_NAME = 'autores';
    -- Calcular total
    SET v_total = v_data_length + v_index_length;
    -- Calcular porcentaje de fragmentación
    SET v_porcentaje = (v_data_free / v_total) * 100;
    -- Si es mayor al 15% → reconstruir
    IF v_porcentaje > 15 THEN
        OPTIMIZE TABLE autores;
    -- Si es mayor al 10% → reorganizar
    ELSEIF v_porcentaje > 10 THEN
        ALTER TABLE autores ENGINE=INNODB;
    END IF;
END$$
DELIMITER ;
