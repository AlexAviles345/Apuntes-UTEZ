USE empleados;

-- Exportar la tabla empleados a un archivo csv
SELECT * FROM empleados INTO OUTFILE 'C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Uploads\\empleados_respaldo_csv.csv'
FIELDS TERMINATED BY ','
ENCLOSED BY '"'
LINES TERMINATED BY '\n';

-- Crear nueva base de datos
CREATE DATABASE empleados_importados;
USE empleados_importados;

-- Crear tabla de empleados para importar los datos
CREATE TABLE empleados (
    empleado_id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellidos VARCHAR(100),
    email VARCHAR(100),
    celular VARCHAR(15),
    fecha_contrato DATE,
    id_puesto INT,
    salario DECIMAL(10, 2),
    id_departamento INT,
    status tinyint(1),
    FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto),
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento)
);

-- Importar la tabla desde el archivo csv
LOAD DATA INFILE 'C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Uploads\\empleados_respaldo_csv.csv' INTO TABLE empleados
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
LINES TERMINATED BY '\n';

SELECT * FROM empleados;


-- CREAR TABLA "Historial_salarios"
CREATE TABLE Historial_salarios (
    id_historial INT AUTO_INCREMENT PRIMARY KEY,
    id_empleado INT,
    salario_anterior DECIMAL(10, 2),
    salario_nuevo DECIMAL(10, 2),
    fecha_cambio DATE,
    motivo VARCHAR(100),
    FOREIGN KEY (id_empleado) REFERENCES empleados(empleado_id)
);

-- IMPORTAR DATOS DESDE ARCHIVO CSV
LOAD DATA INFILE 'C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Uploads\\historiales-de-salarios.csv' INTO TABLE Historial_salarios
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
LINES TERMINATED BY '\n';

SELECT * FROM historial_salarios;


-- CREAR TABLA "asistencias"
CREATE TABLE asistencias (
    id_asistencia INT AUTO_INCREMENT PRIMARY KEY,
    id_empleado INT,
    fecha DATE,
    hora_entrada TIME,
    hora_salida TIME,
    estado VARCHAR(30),
    FOREIGN KEY (id_empleado) REFERENCES empleados(empleado_id)
);

-- IMPORTAR DATOS DESDE ARCHIVO CSV
LOAD DATA INFILE 'C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Uploads\\asistencias de empleados.txt' INTO TABLE asistencias
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
LINES TERMINATED BY '\n';

SELECT * FROM asistencias;



USE biblioteca;

-- Exportar la tabla empleados a un archivo csv
SELECT JSON_OBJECT(
        'id_libro', id_libro,
        'titulo', titulo,
        'genero', genero,
        'fecha_publicacion', fecha_publicacion,
        'id_autor', id_autor,
        'num_paginas', num_paginas,
        'estado', estado
    )
FROM libros
INTO OUTFILE 'C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Uploads\\libros_respaldo.json'
LINES TERMINATED BY '\n';

SELECT * FROM libros;
