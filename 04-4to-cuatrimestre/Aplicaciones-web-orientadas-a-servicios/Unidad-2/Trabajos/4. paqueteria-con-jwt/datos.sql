-- 1. Ejecuta esto antes de iniciar la API
CREATE DATABASE paqueteria;
USE paqueteria;

-- 2. Inicia la API para que se creen las tablas. Después ejecuta el resto.

INSERT INTO rol(name) VALUES ('ROLE_ADMIN');
INSERT INTO rol(name) VALUES ('ROLE_EMPLOYEE');
INSERT INTO rol(name) VALUES ('ROLE_CUSTOMER');
INSERT INTO user(email, lastname, name, password, surname, username, id_rol) VALUES ('admin@example.com', 'Ruiz', 'Ana', '1234', 'López', 'ana', '1');
INSERT INTO user(email, lastname, name, password, surname, username, id_rol) VALUES ('empleado@example.com', 'Díaz', 'Luis', '1234', 'Mora', 'luis', '2');
INSERT INTO user(email, lastname, name, password, surname, username, id_rol) VALUES ('cliente@example.com', 'Gil', 'Sofía', '1234', 'Peña', 'sofia', '3');
INSERT INTO user(email, lastname, name, password, surname, username, id_rol) VALUES ('otro@example.com', 'Vega', 'Eva', '1234', 'Ríos', 'eva', '3');
