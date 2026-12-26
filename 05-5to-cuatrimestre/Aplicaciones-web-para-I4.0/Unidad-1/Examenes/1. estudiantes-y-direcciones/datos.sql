-- Usuario de prueba: admin, con contraseña admin.
-- La contraseña se guarda con BCrypt. Ejecuta el archivo después de iniciar la API,
-- que es la que crea la tabla.
INSERT INTO user_entity (username, password)
VALUES ('admin', '$2a$10$fVRELsziUzYe1GJZJeqrSOeYiNXb.oMrAvur1JxWPPxYkRBWIezWu');
