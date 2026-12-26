-- Creación de base de datos
CREATE DATABASE biblioteca;
USE biblioteca;

-- Creación de tablas
CREATE TABLE autores (
  id_autor INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(250) NOT NULL,
  nacionalidad VARCHAR(50) NOT NULL,
  fecha_nacimiento DATE NOT NULL
);

CREATE TABLE libros (
  id_libro INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(250) NOT NULL,
  genero VARCHAR(20) NOT NULL,
  fecha_publicacion DATE NOT NULL,
  id_autor INT NOT NULL,
  num_paginas INT,
  estado VARCHAR(20) NOT NULL,
  
  FOREIGN KEY (id_autor) REFERENCES autores (id_autor)
);

CREATE TABLE miembros (
  id_miembro INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(250) NOT NULL,
  direccion VARCHAR(250) NOT NULL,
  telefono VARCHAR(10) NOT NULL,
  email VARCHAR(250) NOT NULL,
  fecha_registro DATE NOT NULL
);

CREATE TABLE prestamos (
  id_prestamo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  id_libro INT NOT NULL,
  id_miembro INT NOT NULL,
  fecha_prestamo DATE NOT NULL,
  fecha_devolucion DATE NOT NULL,
  
  FOREIGN KEY (id_libro) REFERENCES libros (id_libro),
  FOREIGN KEY (id_miembro) REFERENCES miembros (id_miembro)
);

CREATE TABLE alertas (
  id_alerta INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  mensaje VARCHAR(250) NOT NULL,
  fecha DATE NOT NULL
);

-- Registros
INSERT INTO autores(nombre, nacionalidad, fecha_nacimiento) VALUES
('Gabriel García Márquez', 'Colombia', '1927-03-06'),
('Jane Austen', 'Británica', '1775-12-16'),
('George Orwell', 'Mexicano', '1903-06-25'),
('J.K. Rowling', 'Mexicano', '1965-07-31'),
('Isabel Allende', 'Estadounidense', '1942-08-02');

INSERT INTO libros (titulo, genero, fecha_publicacion, id_autor, num_paginas, estado) VALUES
('Cien Años de Soledad', 'Novela', '1967-05-30', 1, NULL, 'actual'),
('Computación', 'Novela', '1813-01-28', 2, NULL, 'actual'),
('MATEMATICAS', 'ciencia', '1949-06-08', 3, NULL, 'actual'),
('Harry Potter y la Piedra Filosofal', 'Fantasia', '1997-06-26', 4, NULL, 'actual'),
('La Casa de los Espíritus', 'Novela', '1982-10-01', 5, NULL, 'actual'),
('Estadistica', 'Novela', '1961-10-01', 1, NULL, 'actual'),
('EL COCHE ROJO', 'Novela', '1815-12-23', 2, NULL, 'actual'),
('Harry Potter y la Cámara Secreta', 'Fantasia', '1998-07-02', 4, NULL, 'actual'),
('nuevo libro', 'Novela', '1998-07-02', 4, 200, 'actual'),
('El gato con botas', 'Fantasia', '1605-01-16', 1, 863, 'actual');


INSERT INTO miembros (nombre, direccion, telefono, email, fecha_registro) VALUES
('Juan Pérez', 'Calle Falsa 123, Ciudad A', '555-1234', 'juan.perez@example.com', '2020-01-15'),
('María Gómez', 'Avenida Siempre Viva 456, Ciudad B', '555-5678', 'maria.gomez@example.com', '2021-03-20'),
('Juan G.', 'Boulevard Central 789, Ciudad C', '555-9101', 'carlos.lopez@example.com', '2019-07-10'),
('Ana Martínez', 'Plaza Mayor 321, Ciudad D', '555-1213', 'ana.martinez@example.com', '2022-05-05'),
('Luis Fernández', 'Callejón del Beso 654, Ciudad E', '555-1415', 'luis.fernandez@example.com', '2023-09-09');

INSERT INTO prestamos (id_libro, id_miembro, fecha_prestamo, fecha_devolucion) VALUES
(1, 1, '2023-01-10', '2023-01-24'),
(2, 1, '2023-02-15', '2023-03-01'),
(3, 3, '2023-03-20', '2023-04-03'),
(4, 4, '2023-04-25', '2023-05-09'),
(5, 4, '2023-05-30', '2023-06-13');
