CREATE DATABASE IF NOT EXISTS taqueria;
USE taqueria;

CREATE TABLE IF NOT EXISTS tacos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL,
    precio DECIMAL(6, 2) NOT NULL,
    descripcion VARCHAR(30)
);

INSERT INTO tacos (nombre, precio, descripcion) VALUES
    ('Pastor', 18.00, 'Con piña'),
    ('Suadero', 20.00, 'Con cebolla y cilantro');
