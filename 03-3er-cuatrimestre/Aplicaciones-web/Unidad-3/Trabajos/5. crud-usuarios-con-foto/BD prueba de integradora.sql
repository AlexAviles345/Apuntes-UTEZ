CREATE DATABASE mi_integradora;

USE mi_integradora;

CREATE TABLE usuario(
	idUsuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    contrasena VARCHAR(50) NOT NULL,
    foto VARCHAR(250) NOT NULL
);

INSERT INTO usuario(nombre, correo, contrasena, foto) VALUES("Ana", "persona1@example.com", "clave-de-ejemplo", "direccion");
INSERT INTO usuario(nombre, correo, contrasena, foto) VALUES("Luis", "persona2@example.com", "clave-de-ejemplo", "direccion");

SELECT * FROM usuario;