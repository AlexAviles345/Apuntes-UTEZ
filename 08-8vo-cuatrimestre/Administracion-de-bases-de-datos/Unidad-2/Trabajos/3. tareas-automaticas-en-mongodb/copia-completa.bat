@echo off

echo Haciendo respaldo...

mongodump --db empleados8D --out "%~dp0respaldos" --username root --password TU_CONTRASENA --authenticationDatabase admin

pause
