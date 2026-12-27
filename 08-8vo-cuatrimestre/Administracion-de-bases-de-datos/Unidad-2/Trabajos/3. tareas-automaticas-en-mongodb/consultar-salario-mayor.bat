@echo off

mongosh --username root --password TU_CONTRASENA --authenticationDatabase admin empleados8D --quiet --eval "db.empleados.find({salario: {$gt: 50000}}, {nombre:1, salario:1})"

pause
