DROP TABLE empleado CASCADE CONSTRAINTS;
DROP TABLE departamento CASCADE CONSTRAINTS;
DROP TABLE ubicacion CASCADE CONSTRAINTS;
DROP TABLE dependiente CASCADE CONSTRAINTS;
DROP TABLE departamento_ubicacion CASCADE CONSTRAINTS;
DROP TABLE admin_historico CASCADE CONSTRAINTS;
DROP TABLE empleado_proyecto CASCADE CONSTRAINTS;
DROP TABLE proyecto CASCADE CONSTRAINTS;

-- DDL --
CREATE TABLE empleado (
    dni VARCHAR2(13) CONSTRAINT dni_pk PRIMARY KEY,
    nombre1 VARCHAR2(15) NOT NULL,
    nombre2 VARCHAR2(15),
    apellido1 VARCHAR2(15) NOT NULL,
    apellido2 VARCHAR2(15),
    direccion VARCHAR2(40) NOT NULL,
    sueldo NUMBER(7,2) CONSTRAINT check_sueldo CHECK(sueldo>1000),
    sexo CHAR(1) NOT NULL,
    fecha_nacimiento DATE NOT NULL,

    fk_departamento VARCHAR2(10),
    fk_supervisor VARCHAR2(13),

    CONSTRAINT fk_supervisor
        FOREIGN KEY (fk_supervisor)
        REFERENCES empleado (dni)
);

CREATE TABLE departamento (
    num_departamento VARCHAR2(10) CONSTRAINT departamento_pk PRIMARY KEY,
    nombre VARCHAR2(15) NOT NULL,
    fk_administrador VARCHAR2(13),
    CONSTRAINT fk_administrador
        FOREIGN KEY (fk_administrador)
        REFERENCES empleado (dni)
);

-- Agregar la llave foranea de departamento al empleado --
ALTER TABLE empleado ADD
CONSTRAINT fk_departamento
        FOREIGN KEY (fk_departamento)
        REFERENCES departamento (num_departamento);

CREATE TABLE ubicacion (
    pais VARCHAR2(30),
    estado VARCHAR2(30),
    municipio VARCHAR2(30) NOT NULL,
    CONSTRAINT ubi_pk PRIMARY KEY (pais, estado, municipio)
);

CREATE TABLE dependiente (
    id_dependiente NUMBER(3) CONSTRAINT dependiente_pk PRIMARY KEY,
    nombre1 VARCHAR2(15) NOT NULL,
    nombre2 VARCHAR2(15),
    apellido1 VARCHAR2(15) NOT NULL,
    apellido2 VARCHAR2(15),
    sexo CHAR(1) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    relacion VARCHAR2(10),
    fk_empleado VARCHAR2(13),
    CONSTRAINT fk_empleado
        FOREIGN KEY (fk_empleado)
        REFERENCES empleado (dni)
);


create table departamento_ubicacion(
    num_departamento VARCHAR2(10),
    pais VARCHAR2(30),
    estado VARCHAR2(30),
    municipio VARCHAR2(30),
    CONSTRAINT pk PRIMARY KEY (num_departamento,pais,estado,municipio),
    CONSTRAINT fk_departamento_ubicacion
        FOREIGN KEY (num_departamento)
        REFERENCES departamento (num_departamento),
    CONSTRAINT fk_ubicacion_departamento
        FOREIGN KEY (pais, estado, municipio)
        REFERENCES ubicacion (pais, estado, municipio)
);

SELECT * FROM empleado;
SELECT * FROM dependiente;
SELECT * FROM ubicacion;
SELECT * FROM departamento;
SELECT * FROM admin_historico;
SELECT * FROM departamento_ubicacion;
SELECT * FROM proyecto;
SELECT * FROM empleado_proyecto;





--1)
INSERT INTO empleado(dni,nombre1,nombre2,apellido1,apellido2,direccion,sueldo,sexo,fecha_nacimiento) 
VALUES('emp001','Laura','','Campos','Rivera','calle Encino #1',10000.50,'M','05/MAR/1995');

INSERT INTO empleado(dni,nombre1,nombre2,apellido1,apellido2,direccion,sueldo,sexo,fecha_nacimiento) 
VALUES('emp002','Bruno','Ivan','Robles','Pineda','calle Laurel #2',5000.00,'H','14/AGO/1990');

INSERT INTO empleado(dni,nombre1,nombre2,apellido1,apellido2,direccion,sueldo,sexo,fecha_nacimiento) 
VALUES('emp003','Hugo','Ernesto','Salas','Medina','calle Cedro #3',7000.00,'H','22/ENE/1988');

INSERT INTO empleado(dni,nombre1,nombre2,apellido1,apellido2,direccion,sueldo,sexo,fecha_nacimiento) 
VALUES('emp004','Raul','','Fuentes','Ibarra','calle Fresno #4',4000.00,'H','09/AGO/1993');

INSERT INTO empleado(dni,nombre1,nombre2,apellido1,apellido2,direccion,sueldo,sexo,fecha_nacimiento) 
VALUES('emp005','Oscar','','Trejo','Zamora','calle Fresno #4',2001.00,'H','17/OCT/1997');



--2)
INSERT INTO dependiente(id_dependiente, nombre1, nombre2, apellido1, apellido2, sexo, fecha_nacimiento, relacion, FK_EMPLEADO) 
VALUES('1', 'Mateo', 'Isaac', 'Campos', 'Rivera', 'H', '11/SEP/2009', 'hermano', 'emp001');

INSERT INTO dependiente(id_dependiente, nombre1, nombre2, apellido1, apellido2, sexo, fecha_nacimiento, relacion, FK_EMPLEADO) 
VALUES('2', 'Teresa', '', 'Robles', 'Luna', 'M', '03/ENE/1965', 'tia', 'emp002');

INSERT INTO dependiente(id_dependiente, nombre1, nombre2, apellido1, apellido2, sexo, fecha_nacimiento, relacion, FK_EMPLEADO) 
VALUES('3', 'Irene', 'Sofia', 'Salas', 'Ponce', 'M', '27/DIC/2003', 'prima', 'emp003');

INSERT INTO dependiente(id_dependiente, nombre1, nombre2, apellido1, apellido2, sexo, fecha_nacimiento, relacion, FK_EMPLEADO) 
VALUES('4', 'Pablo', 'Esteban', 'Fuentes', 'Ibarra', 'H', '19/ABR/2007', 'hermano', 'emp004');

INSERT INTO dependiente(id_dependiente, nombre1, nombre2, apellido1, apellido2, sexo, fecha_nacimiento, relacion, FK_EMPLEADO) 
VALUES('5', 'Jaime', 'Andres', 'Trejo', 'Luna', 'H', '06/ENE/1960', 'tio', 'emp005');



--3)
INSERT INTO ubicacion(pais, estado, municipio) VALUES('Mexico', 'Morelos', 'Emiliano Zapata');

INSERT INTO ubicacion(pais, estado, municipio) VALUES('Mexico', 'Morelos', 'Xochitepec');

INSERT INTO ubicacion(pais, estado, municipio) VALUES('Mexico', 'Morelos', 'Jiutepec');

INSERT INTO ubicacion(pais, estado, municipio) VALUES('Mexico', 'Morelos', 'Tepoztlan');



-- 4)
INSERT INTO departamento(num_departamento, nombre) VALUES('1', 'RH');

INSERT INTO departamento(num_departamento, nombre) VALUES('2', 'Administracion');

INSERT INTO departamento(num_departamento, nombre) VALUES('3', 'Quejas');



-- 5)
UPDATE empleado SET fk_supervisor='emp002';



-- 6)
UPDATE empleado SET fk_departamento='1' WHERE dni='emp001';
UPDATE empleado SET fk_departamento='2' WHERE dni='emp003';
UPDATE empleado SET fk_departamento='3' WHERE dni='emp002';
UPDATE empleado SET fk_departamento='1' WHERE dni='emp004';
UPDATE empleado SET fk_departamento='2' WHERE dni='emp005';



--7)
UPDATE departamento SET fk_administrador='emp001' WHERE num_departamento='1';
UPDATE departamento SET fk_administrador='emp003' WHERE num_departamento='2';
UPDATE departamento SET fk_administrador='emp004' WHERE num_departamento='3';



--8)
CREATE TABLE admin_historico (

    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    fk_administrador VARCHAR2(13),
    fk_departamento VARCHAR2(10),

    CONSTRAINT historico_pk 
        PRIMARY KEY (fk_administrador,fk_departamento),

    CONSTRAINT fk_administrador_historico 
        FOREIGN KEY (fk_administrador)
        REFERENCES empleado(dni),

    CONSTRAINT fk_departamento_historico 
        FOREIGN KEY (fk_departamento)
        REFERENCES departamento(num_departamento)
);



--9)
INSERT INTO departamento_ubicacion(num_departamento, pais, estado, municipio) VALUES('1', 'Mexico', 'Morelos', 'Emiliano Zapata');
INSERT INTO departamento_ubicacion(num_departamento, pais, estado, municipio) VALUES('2', 'Mexico', 'Morelos', 'Xochitepec');
INSERT INTO departamento_ubicacion(num_departamento, pais, estado, municipio) VALUES('3', 'Mexico', 'Morelos', 'Jiutepec');
INSERT INTO departamento_ubicacion(num_departamento, pais, estado, municipio) VALUES('1', 'Mexico', 'Morelos', 'Tepoztlan');
INSERT INTO departamento_ubicacion(num_departamento, pais, estado, municipio) VALUES('2', 'Mexico', 'Morelos', 'Emiliano Zapata');



-- 10)
CREATE TABLE proyecto (
    id_proyecto NUMBER(3) CONSTRAINT proyecto_pk PRIMARY KEY,
    nombre VARCHAR2(30) NOT NULL,
    pais VARCHAR2(30),
    estado VARCHAR2(30),
    municipio VARCHAR2(30),

    CONSTRAINT fk_proyecto_ubicacion
        FOREIGN KEY (pais, estado, municipio)
        REFERENCES ubicacion (pais, estado, municipio)
);



-- 11)
CREATE TABLE empleado_proyecto (
    fk_empleado VARCHAR2(13),
    fk_proyecto NUMBER(3),
    horas_por_semana NUMBER(2),

    CONSTRAINT empleado_proyecto_pk 
        PRIMARY KEY (fk_empleado,fk_proyecto),

    CONSTRAINT fk_empleado_proyecto1
        FOREIGN KEY (fk_empleado)
        REFERENCES empleado(dni),

    CONSTRAINT fk_empleado_proyecto2
        FOREIGN KEY (fk_proyecto)
        REFERENCES proyecto(id_proyecto)
);



-- 12)
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(1, 'Oasis factory', 'Mexico', 'Morelos', 'Xochitepec');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(2, 'Nexus Ventures', 'Mexico', 'Morelos', 'Jiutepec');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(3, 'Apex Enterprise', 'Mexico', 'Morelos', 'Emiliano Zapata');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(4, 'Synergy Solution', 'Mexico', 'Morelos', 'Jiutepec');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(5, 'Evolver Enterprise', 'Mexico', 'Morelos', 'Tepoztlan');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(6, 'Energy Systems', 'Mexico', 'Morelos', 'Emiliano Zapata');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(7, 'Create Programs' ,'Mexico', 'Morelos', 'Xochitepec');
INSERT INTO proyecto(id_proyecto, nombre, pais, estado, municipio) VALUES(8, 'Genesis Innovation' ,'Mexico', 'Morelos', 'Tepoztlan');

INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp001', 1, 17);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp004', 2, 18);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp003', 3, 19);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp002', 4, 20);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp005', 5, 21);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp001', 6, 22);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp004', 7, 23);
INSERT INTO empleado_proyecto(fk_empleado, fk_proyecto, horas_por_semana) VALUES('emp003', 8, 24);
