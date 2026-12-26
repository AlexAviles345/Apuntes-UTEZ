@echo off

set MYSQL_PASSWORD=TU_CONTRASENA

mysql -u root -p%MYSQL_PASSWORD% ^
-e "use empleados;" ^
-e "INSERT INTO empleados(nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento) VALUES('ALexandro', 'Ceron', 'alexandro@example.com', '777123456', '2023-01-12', 3, 65000.00, 10);" 


pause
