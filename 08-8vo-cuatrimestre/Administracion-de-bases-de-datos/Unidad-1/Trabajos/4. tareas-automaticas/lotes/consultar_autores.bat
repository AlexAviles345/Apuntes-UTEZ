@echo off
set MYSQL_PASSWORD=TU_CONTRASENA

MySQL -u root -p%MYSQL_PASSWORD% biblioteca ^
-e "SELECT * FROM autores;"

pause
