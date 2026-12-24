CREATE DATABASE Prueba1;

USE Prueba1;

CREATE TABLE usuario(
	idusuario INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    edad INT NOT NULL
);

INSERT INTO usuario( nombre, edad ) VALUES ("Ana", "20");

SELECT * FROM usuario;