@echo off

echo Consultando empleados...

mongosh --username root --password TU_CONTRASENA --authenticationDatabase admin escuela --quiet --eval "db.alumnos.find({promedio: {$lte: 7}, estatus: 'Activo'})" > "%~dp0promedios_bajos.txt"

pause
