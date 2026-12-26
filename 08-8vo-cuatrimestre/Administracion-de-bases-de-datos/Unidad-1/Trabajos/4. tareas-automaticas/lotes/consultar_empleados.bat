@echo off
set MYSQL_PASSWORD=TU_CONTRASENA

MySQL -u root -p%MYSQL_PASSWORD% empleados ^
-e "SELECT e.nombre, p.nombre_puesto, e.salario FROM empleados e INNER JOIN puestos p ON e.id_puesto = p.id_puesto WHERE e.id_puesto = 3 AND salario BETWEEN 50000 AND 70000;" > "%~dp0respaldos\consulta.txt"

pause
