-- 1. Ejecuta esto antes de iniciar la API
CREATE DATABASE sistema_cds;
USE sistema_cds;

-- 2. Inicia la API para que se creen las tablas. Después ejecuta el resto.

INSERT INTO phase(name) VALUES('Inicio');
INSERT INTO phase(name) VALUES('Planeacion');
INSERT INTO phase(name) VALUES('Ejecucion');
INSERT INTO phase(name) VALUES('Control');
INSERT INTO phase(name) VALUES('Cierre');

INSERT INTO rol(name) VALUES('ROLE_MASTER'); -- MASTER
INSERT INTO rol(name) VALUES('ROLE_RAPE'); -- Responsables de proyectos
INSERT INTO rol(name) VALUES('ROLE_RD'); -- Responsables de desarrollo
INSERT INTO rol(name) VALUES('ROLE_AP'); -- Analistas programadores

INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Ana', 'López', 'Ruiz', 'ana@example.com', 'hola123', 'ana', 1, 1);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Luis', 'Mora', 'Díaz', 'luis@example.com', 'hola123', 'luis', 1, 2);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Sofía', 'Peña', 'Gil', 'sofia@example.com', 'hola123', 'sofia', 1, 3);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Eva', 'Ríos', 'Vega', 'eva@example.com', 'hola123', 'eva', 1, 4);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Hugo', 'Soto', 'Lara', 'hugo@example.com', 'hola123', 'hugo', 1, 4);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Marta', 'Nava', 'Cruz', 'marta@example.com', 'hola123', 'marta', 1, 4);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Iván', 'Reyes', '', 'ivan@example.com', 'hola123', 'ivan', 1, 4);
INSERT INTO employee(name, surname, lastname, email, password, username, status, id_rol) VALUES('Rosa', 'Campos', 'Luna', 'rosa@example.com', 'hola123', 'rosa', 1, 4);
