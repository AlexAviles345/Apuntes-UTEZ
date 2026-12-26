CREATE DATABASE empleados;
USE empleados;

CREATE TABLE departamentos (
    id_departamento INT PRIMARY KEY,
    nombre_departamento VARCHAR(100)
);

INSERT INTO departamentos (id_departamento, nombre_departamento) VALUES
(10, 'Recursos Humanos'),
(20, 'Dirección General o Rectoría'),
(30, 'Finanzas y Contabilidad'),
(40, 'Desarrollo Institucional o Relaciones con Externos'),
(50, 'Servicios Estudiantiles o Bienestar Estudiantil'),
(60, 'Tecnologías de la Información y Comunicación'),
(70, 'Mercadotecnia y Comunicación Institucional'),
(80, 'Servicios Generales o Administración de Instalaciones'),
(90, 'Planificación Estratégica y Evaluación Institucional'),
(100, 'Legal y Asuntos Regulatorios'),
(110, 'Facultad o Departamento de Ciencias de la Salud'),
(120, 'Facultad o Departamento de Negocios y Administración'),
(130, 'Facultad o Departamento de Derecho'),
(140, 'Facultad o Departamento de Ciencias de la Computación e Informática'),
(150, 'Facultad o Departamento de Ciencias de la Comunicación y Medios');

CREATE TABLE puestos (
    id_puesto INT PRIMARY KEY,
    nombre_puesto VARCHAR(100),
    salario_minimo DECIMAL(10, 2),
    salario_maximo DECIMAL(10, 2)
);



INSERT INTO puestos (id_puesto, nombre_puesto, salario_minimo, salario_maximo) VALUES
(1, 'Rector', 80000, 150000),
(2, 'Apoyo de Recursos Humanos', 25000, 40000),
(3, 'Profesor de Asignatura', 35000, 60000),
(4, 'Contador Público', 45000, 80000),
(5, 'Apoyo de Medios y Comunicación', 28000, 45000),
(6, 'Jefe de Departamento', 60000, 100000),
(7, 'Profesor de Tiempo Completo', 50000, 90000),
(8, 'Secretario', 20000, 35000),
(9, 'Programador', 40000, 70000),
(10, 'Apoyo Infraestructura', 30000, 50000),
(11, 'Empleado General', 18000, 30000);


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
    FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto),
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento)
);


INSERT INTO empleados (nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento)
VALUES
('Ana', 'López', 'ana@example.com', '0098776656', '2024-05-14', 4, 50000, 20),
('Eduardo', 'Gil', 'eduardo@example.com', '345694677', '2024-05-14', 3, 50000, 80),
('Ana', 'Contreras', 'ana2@example.com', '886543367890', '2024-05-14', 3, 50000, 20),
('Mercedes', 'Antonio', 'mercedes@example.com', '9865433', '2024-05-14', 1, 150000, 20),
('Miriam', 'Perez', 'miriam@example.com', '5544322', '2024-05-14', 3, 50000, 70),
('Veronica', 'Carrillo', 'veronica@example.com', '393937466', '2024-05-14', 2, 30000, 30),
('Alejandra', 'Perez', 'alejandra@example.com', '4444403939', '2024-05-14', 3, 50000, 70),
('Ana', 'Garay', 'analo@example.com', '2039393847463', '2024-05-14', 2, 30000, 60),
('Alfredo', 'López', 'alfredo@example.com', '373737373', '2024-05-14', 4, 50000, 40),
('Julia', 'Baena', 'julia@example.com', '88939383', '2024-05-14', 4, 50000, 50),
('Ximena', 'Diaz', 'xime@example.com', '7373736463', '2024-05-14', 3, 50000, 20),
('Ivanova', 'Diaz', 'iva@example.com', '28383747473', '2024-05-14', 4, 50000, 20),
('Gustavo', 'Santana', 'gustavo@example.com', '47473029283', '2024-05-14', 4, 50000, 40),
('Hector', 'Torres', 'hector@example.com', '8483722', '2024-05-14', 4, 50000, 20),
('Emilio', 'Rios', 'emilio@example.com', '443233444', '2024-05-14', 3, 30000, 120),
('Michel', 'Trejo', 'michel@example.com', '049383737', '2024-05-14', 3, 45000, 50),
('Keyla', 'Quintana', 'keyla@example.com', '287273737373', '2024-05-14', 3, 45000, 10),
('Ana', 'López', 'ana@example.com', '8887272', '2024-05-14', 3, 45000, 40),
('Claudia', 'Yara', 'yara@example.com', '9884646', '2024-05-14', 11, 50000, 20),
('Sandra', 'Villa', 'Sandra@example.com', '5568943', '2024-05-14', 5, 30000, 20),
('Anahi', 'López', 'anahi@example.com', '112344666', '2024-05-14', 4, 50000, 20),
('Josue', 'Carmona', 'jouse@example.com', '998876543', '2024-05-14', 6, 60000, 20),
('Carmela', 'López', 'carmela@example.com', '2222876t6', '2024-05-14', 4, 50000, 50),
('Luis', 'Verde', 'luis@example.com', '009872252', '2024-05-14', 4, 50000, 20),
('Ricardo', 'Tello', 'tello@example.com', '09272524', '2024-05-14', 6, 60000, 20),
('Yozimar', 'López', 'yozimar@example.com', '009988782', '2024-05-14', 4, 50000, 20);
