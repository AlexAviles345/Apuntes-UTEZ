CREATE TABLE empleado (
    dni VARCHAR2(30) CONSTRAINT dni_pk PRIMARY KEY,
    nombre VARCHAR2(20) NOT NULL,
    apellido1 VARCHAR2(20) CONSTRAINT apllido1_not_null NOT NULL,
    apellido2 VARCHAR2(20),
    direccion VARCHAR2(40) NOT NULL,
    sueldo NUMBER(8,2) NOT NULL CHECK(sueldo > 0),
    sexo CHAR(1) NOT NULL,
    fecha_nacimiento DATE NOT NULL
);

INSERT INTO empleado (dni, nombre, apellido1, apellido2, direccion, sueldo, sexo, fecha_nacimiento) VALUES 
('d00ab001', 'Bruno', 'Robles', 'Pineda', 'calle Encino numero 1',8000.50, 'H', SYSDATE);

SELECT * FROM empleado;

INSERT INTO empleado (dni, nombre, apellido1, apellido2, direccion, sueldo, sexo, fecha_nacimiento) VALUES 
('d00ab002', 'Elena', 'Campos', 'Rivera', 'privada Laurel 2', 50000.66, 'M', SYSDATE);

INSERT INTO empleado (dni, nombre, apellido1, apellido2, direccion, sueldo, sexo, fecha_nacimiento) VALUES 
('d00ab003', 'Elena', 'Campos', 'Rivera', 'privada Laurel 2', -50000.66, 'M', SYSDATE);
