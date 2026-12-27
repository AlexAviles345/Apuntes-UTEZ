@echo off

echo Consultando empleados...

mongosh --username root --password TU_CONTRASENA --authenticationDatabase admin clinica_jueves --quiet --eval "db.citas.aggregate([{ $match: { estatus: \"Cancelada\" } }, { $group: { _id: \"$medico\", totalCanceladas: { $sum: 1 } } }, { $match: { totalCanceladas: { $gt: 1 } } }])"

pause
