@echo off

set MYSQL_PASSWORD=TU_CONTRASENA

mysql -u root -p%MYSQL_PASSWORD% ^
-e "use biblioteca;" ^
-e "INSERT INTO alertas (mensaje, fecha) VALUES ('respaldo completo', NOW());" 


pause
