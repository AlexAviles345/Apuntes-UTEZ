-- 1. Ejecuta esto antes de iniciar la API
CREATE DATABASE api;
USE api;

-- 2. Inicia la API para que se creen las tablas. Después ejecuta el resto.

INSERT INTO rol(name) VALUES ('Contador');
INSERT INTO rol(name) VALUES ('Analista');
INSERT INTO rol(name) VALUES ('Reclutador');
INSERT INTO rol(name) VALUES ('Diseñador');
INSERT INTO department(name) VALUES ('Recursos humanos');
INSERT INTO department(name) VALUES ('Contabilidad');
INSERT INTO department(name) VALUES ('Publicidad');
INSERT INTO department(name) VALUES ('Relaciones comerciales');
INSERT INTO employee(e_mail, full_name, id_department) VALUES ('ana@example.com', 'Ana López Ruiz', '1');
INSERT INTO employee(e_mail, full_name, id_department) VALUES ('luis@example.com', 'Luis Mora Díaz', '2');
INSERT INTO employee(e_mail, full_name, id_department) VALUES ('sofia@example.com', 'Sofía Peña Gil', '2');
INSERT INTO bill(nip, account_number, card_number, id_employee) VALUES('123-456', '345334575', '86335323', 1);
INSERT INTO bill(nip, account_number, card_number, id_employee) VALUES('789-431', '867867876', '10103435', 3);
INSERT INTO employee_has_roles(id_employee,id_rol) VALUES (1,1),(1,2),(2,3);
