@echo off

echo Consultando empleados...

mongosh --username root --password TU_CONTRASENA --authenticationDatabase admin empleados8D --quiet --eval "db.empleados.find().pretty()" > empleados.txt

pause
