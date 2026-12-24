-- Ejercicio 1
SELECT empleado.* FROM empleado JOIN empleado_proyecto ON empleado.dni = empleado_proyecto.fk_empleado;


--Ejercicio 2
SELECT dependiente.* FROM dependiente JOIN empleado ON dependiente.fk_empleado = empleado.dni WHERE empleado.sexo = 'H';


-- Ejercicio 3
SELECT empleado.dni FROM empleado JOIN departamento ON departamento.fk_administrador = null;


-- Ejercicio 4
SELECT dependiente.nombre1, dependiente.nombre2, dependiente.apellido1, dependiente.apellido2 FROM dependiente
JOIN empleado ON dependiente.fk_empleado = empleado.dni 
JOIN departamento ON empleado.fk_departamento = departamento.num_departamento WHERE departamento.nombre = 'RH';


-- Ejercicio 5 
SELECT empleado.nombre1, empleado.nombre2, empleado.apellido1, empleado.apellido2 FROM empleado JOIN departamento 
ON empleado.dni = departamento.fk_administrador WHERE departamento.nombre = 'RH' OR departamento.nombre = 'Ventas'; 


-- Ejercicio 6
SELECT empleado.* FROM empleado JOIN dependiente ON empleado.dni = dependiente.fk_empleado WHERE 
dependiente.fecha_nacimiento > '31/DIC/2015' AND empleado.sexo = 'M';


SELECT * FROM dependiente;
SELECT * FROM empleado;
SELECT * FROM departamento;
