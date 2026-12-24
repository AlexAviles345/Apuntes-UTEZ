CREATE DATABASE CursosUtez;
USE CursosUtez;

DROP TABLE Alumno;
CREATE TABLE Alumno(
	dni INT PRIMARY KEY NOT NULL,
    nombre VARCHAR(30) NOT NULL,
    domicilio VARCHAR(45) NOT NULL 
);

CREATE TABLE Curso(
	idCurso INT PRIMARY KEY NOT NULL,
    nombreCurso VARCHAR(45) NOT NULL
);

CREATE TABLE Asiste(
	alumno_dni INT,
    curso_id INT,
    nota VARCHAR(45),
    
    CONSTRAINT fk_alumno FOREIGN KEY(alumno_dni) REFERENCES Alumno(dni),
    CONSTRAINT fk_curso FOREIGN KEY(curso_id) REFERENCES Curso(idCurso)
);

SELECT * FROM Alumno;

INSERT INTO Alumno(dni,nombre, domicilio) VALUES(1, 'Ana Torres', 'Calle Uno 10');
INSERT INTO Alumno(dni,nombre, domicilio) 
VALUES(2, 'Luis Rivera', 'Calle Dos 20'),
(3, 'Marta Solis', 'Calle Tres 30'), 
(4, 'Pablo Nieto', 'Calle Cuatro 40');

INSERT INTO Curso(idCurso, nombreCurso) VALUES 
(1, 'Java'),
(2, 'Python'),
(3, 'Calculo Integral'),
(4, 'Expresion Oral y Escrita');

SELECT * FROM Asiste;
INSERT INTO Asiste(alumno_dni, curso_id, nota) VALUES
(1,2, 'Asistio'),
(2,1, 'No Asistio'),
(3,3, 'Asistio'),
(4,1, 'Asistio');

/* Cantidad de alumnos que hay en la base de datos */
SELECT COUNT(dni) FROM Alumno;
