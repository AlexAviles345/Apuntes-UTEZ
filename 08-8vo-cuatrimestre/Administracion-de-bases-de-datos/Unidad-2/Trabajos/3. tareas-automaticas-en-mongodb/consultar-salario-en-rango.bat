@echo off

echo Consultando empleados...

mongosh --username root --password TU_CONTRASENA --authenticationDatabase admin empleados8D --quiet --eval "db.empleados.find({salario: {$gt: 5000, $lt: 100000}}, {nombre:1, salario:1})"

pause
