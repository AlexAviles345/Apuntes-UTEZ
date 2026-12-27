-- Datos inventados para probar correcciones.sql
CREATE DATABASE hospitalsaludvital;
USE hospitalsaludvital;

CREATE TABLE pacientes (
    id_paciente INT AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(100),
    nacionalidad VARCHAR(60),
    correo_electronico VARCHAR(100)
);

CREATE TABLE medicos (
    id_medico INT AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(100),
    nacionalidad VARCHAR(60),
    correo_electronico VARCHAR(100)
);

CREATE TABLE medicamentos (
    id_medicamento INT PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion VARCHAR(255)
);

INSERT INTO pacientes (nombre_completo, nacionalidad, correo_electronico) VALUES
('Luis Manuel del Río', 'México', 'luis manuel.del río@correo.example'),
('Rosa Peña', 'Chile', ''),
('Kim Soto', 'Corea', 'kim.soto@correo.example');

INSERT INTO medicos (nombre_completo, nacionalidad, correo_electronico) VALUES
('Dr. Ana Ruiz Mora', 'Estados Unidoss', 'dr..mora@hospitalvital.example'),
('Mtro. Luis Vega Soto', 'Colmbia', 'mtro.soto@hospitalvital.example'),
('Sr(a). Iván Gil Peña', 'Mexcio', 'sr(a).pena@hospitalvital.example'),
('Eva Luna Díaz', 'Perú', 'eva.diaz@hospitalvital.example');

INSERT INTO medicamentos VALUES
(1, 'Paracetamol', 'Alivia la diarrea'),
(12, 'Salbutamol', 'Reduce la respiración');
