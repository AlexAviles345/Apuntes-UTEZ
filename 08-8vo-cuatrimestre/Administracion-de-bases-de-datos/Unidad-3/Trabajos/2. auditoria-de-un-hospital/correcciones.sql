-- ERROR 1 (campo de nacionalidad en tabla de medicos):
-- Solución Error 1
SET SQL_SAFE_UPDATES = 0;
UPDATE hospitalsaludvital.medicos SET nacionalidad = 'México' WHERE nacionalidad IN ('Mexcio','Estados Unidoss','Colmbia');
SET SQL_SAFE_UPDATES = 1;


-- Error 2 (Normalización en base a la 3FN de médicos y pacientes):
-- Solución Error 2
-- Crear tabla de nacionalidades
CREATE TABLE nacionalidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) UNIQUE NOT NULL
);
-- Insertar los registros de las nacionalidades existentes en ambas tablas
INSERT INTO nacionalidades (nombre) VALUES
('México'), ('Estados Unidos'), ('Argentina'), ('Colombia'), ('España'),
('Japón'), ('Chile'),('Alemania'), ('Francia'), ('Italia');

-- Agregar columnas en ambas tablas
ALTER TABLE hospitalsaludvital.pacientes ADD id_nacionalidad INT;
ALTER TABLE hospitalsaludvital.medicos ADD id_nacionalidad INT;

-- Hacer match entre campo de nacionalidades y la nueva tabla en ambos campos
SET SQL_SAFE_UPDATES = 0;
UPDATE hospitalsaludvital.pacientes p JOIN hospitalsaludvital.nacionalidades n
ON p.nacionalidad = n.nombre SET p.id_nacionalidad = n.id;
UPDATE hospitalsaludvital.medicos m JOIN hospitalsaludvital.nacionalidades n
ON m.nacionalidad = n.nombre SET m.id_nacionalidad = n.id;
SET SQL_SAFE_UPDATES = 1;

-- Eliminar columnas antiguas de nacionalidad
ALTER TABLE hospitalsaludvital.pacientes DROP COLUMN nacionalidad;
ALTER TABLE hospitalsaludvital.medicos DROP COLUMN nacionalidad;



-- Error 3 (Correos con dominio inválido detectados):
-- Solución Error 3
SET SQL_SAFE_UPDATES = 0;
UPDATE hospitalsaludvital.pacientes
	SET correo_electronico = CONCAT( SUBSTRING_INDEX(correo_electronico, '@', 1), '@hospitalvital.example')
WHERE correo_electronico IS NOT NULL AND correo_electronico != ''AND correo_electronico LIKE '%@%';
SET SQL_SAFE_UPDATES = 1;



-- Error 4 (Correos con espacios):
-- Solución Error 4
SET SQL_SAFE_UPDATES = 0;
UPDATE hospitalsaludvital.pacientes SET correo_electronico = REPLACE(correo_electronico, ' ', '')
WHERE correo_electronico LIKE '% %';
SET SQL_SAFE_UPDATES = 1;

-- Error 5 (Nombres y correos con formato inválido)
-- Solución error 5
-- Actualizar los nombres de los medicos para quitar su cargo
SET SQL_SAFE_UPDATES = 0;
UPDATE hospitalsaludvital.medicos
SET nombre_completo = TRIM(
    REGEXP_REPLACE(nombre_completo, '^(Sr\\(a\\)\\.|Mtro\\.|Ing\\.|Dr\\.|Lic\\.)\\s*','')
);

-- Crear la nueva nomenclatura de correos
UPDATE hospitalsaludvital.medicos
SET correo_electronico = LOWER(
    CONCAT(SUBSTRING_INDEX(nombre_completo, ' ', 1), '.', SUBSTRING_INDEX(nombre_completo, ' ', -1),'@hospitalvital.example')
)
WHERE correo_electronico REGEXP '\\.\\.' OR correo_electronico REGEXP '^(dr|lic|ing|mtro|sr\\(a\\))';
SET SQL_SAFE_UPDATES = 1;



-- Error 6 (Datos de medicamentos incorrectos)
-- Solución error 6
UPDATE hospitalsaludvital.medicamentos
SET descripcion = "Analgésico y antipirético utilizado para aliviar el dolor leve a moderado"
WHERE id_medicamento = 1;

UPDATE hospitalsaludvital.medicamentos
SET descripcion = "Relaja los músculos de las vías respiratorias, facilitando la respiración"
WHERE id_medicamento = 12;
