CREATE DATABASE bdescuela;
USE bdescuela;

CREATE TABLE Alumnos(
	id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombres NVARCHAR(50),
    apellidos NVARCHAR(50)
);

/*Insertar*/
INSERT INTO Alumnos (nombres, apellidos) VALUES('Ana','Lopez');

/*Mostrar*/
SELECT * FROM Alumnos;

/*Actualizar*/
UPDATE Alumnos SET alumnos.nombres = 'Luis', alumnos.apellidos = 'Ramirez' WHERE alumnos.id = 1;

/*Eliminar*/
DELETE FROM Alumnos WHERE alumnos.id = 2;

