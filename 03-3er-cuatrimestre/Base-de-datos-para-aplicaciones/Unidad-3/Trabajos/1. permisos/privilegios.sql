CREATE USER 'usuario_prueba'@'%' IDENTIFIED BY '<escribe-una-contraseña>';

GRANT ALL PRIVILEGES ON *.* TO 'root'@'%' WITH GRANT OPTION;
FLUSH PRIVILEGES;
