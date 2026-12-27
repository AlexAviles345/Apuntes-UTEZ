-- PASO 1: DETECTAR INFORMACIÓN INCOMPLETA O REGISTROS QUE PRESENTEN INCONSISTENCIAS
-- Reparar tabla de ventas
SET SQL_SAFE_UPDATES = 0;
DELETE FROM empresa.ventas WHERE monto IS NULL; -- Eliminar todos los registros que tengan monto como null
UPDATE empresa.ventas SET monto = ABS(monto) WHERE monto < 0; -- Convertir todos los montos a positivo
SET SQL_SAFE_UPDATES = 1;


-- PASO 2: IDENTIFICAR Y ELIMINAR DUPLICADOS
-- Tabla: departamentos
DELETE FROM empresa.departamentos WHERE id_departamento = 4; -- Eliminar registro duplicado

-- Tabla: empleados
UPDATE empresa.ventas SET id_empleado = 5 WHERE id_venta = 1;
DELETE FROM empresa.empleados WHERE id_empleado = 1; -- Eliminar registro duplicado



-- PASO 3: CORREGIR ERRORES ORTIGRAFICOS PRESENTES EN LA BASE DE DATOS
-- Tabla: departamentos
UPDATE empresa.departamentos SET nombre = "Ventas" WHERE id_departamento = 1; -- Actualizacion de nombre incorrecto
UPDATE empresa.departamentos SET ubicacion = "Guadalajara" WHERE id_departamento = 2; -- Actualizacion de ubicacion incorrecta

-- Tabla: empleados
-- Corregir los puestos escritos mal
UPDATE empresa.empleados SET puesto = "Vendedor" WHERE id_empleado IN (2, 4);
UPDATE empresa.empleados SET puesto = "Secretaria" WHERE id_empleado = 7;
-- Actualizar los demas datos
UPDATE empresa.empleados SET correo = "marialopez@softwaresys.example" WHERE id_empleado = 2;
UPDATE empresa.empleados SET nombre = "Luis Gracía", correo = "luisgarcia@softwaresys.example" WHERE id_empleado = 3;
UPDATE empresa.empleados SET nombre = "Pedro Hernández", correo = "pedrohernandez@softwaresys.example" WHERE id_empleado = 4;
UPDATE empresa.empleados SET nombre = "Juan Pérez" WHERE id_empleado = 5;
UPDATE empresa.empleados SET nombre = "Ana Martínez", correo = "anamartinez@softwaresys.example" WHERE id_empleado = 6;
UPDATE empresa.empleados SET nombre = "Carlos Ramírez", correo = "carlosramirez@softwaresys.example" WHERE id_empleado = 7;
-- Actualizar los salarios segun su puesto
UPDATE empresa.empleados SET salario = 0.00 WHERE id_empleado = 3; -- Lo actualcé a 0 ya que no especifica su puesto
UPDATE empresa.empleados SET salario = 50000.00 WHERE id_empleado = 4;
UPDATE empresa.empleados SET salario = 70000.00 WHERE id_empleado = 5;
UPDATE empresa.empleados SET salario = 90000.00 WHERE id_empleado = 6;
UPDATE empresa.empleados SET salario = 40000.00 WHERE id_empleado = 7;


-- PASO 4: APLICAR TÉCNICAS DE NORMALIZACIÓN PARA ESTRUCTURAR ADECUADAMENTE LA INFORMACIÓN
-- PRIMER CAMBIO: columna viola la 3FN pq tiene dependencia transitiva y se crean los nuevos registros
CREATE TABLE empresa.puestos (
    id_puesto INT PRIMARY KEY AUTO_INCREMENT,
    nombre_puesto VARCHAR(50),
    salario_min DECIMAL(10,2),
    salario_max DECIMAL(10,2)
);

INSERT INTO empresa.puestos VALUES
(1, 'Gerente', 70000, 90000),
(2, 'Vendedor', 30000, 50000),
(3, 'Secretaria', 25000, 40000);

-- Agregar la llave foránea en empleados
ALTER TABLE empresa.empleados
ADD COLUMN id_puesto INT,
ADD FOREIGN KEY (id_puesto) REFERENCES empresa.puestos(id_puesto);

-- 1. Primero asignar el id_puesto a cada empleado
SET SQL_SAFE_UPDATES = 0;
UPDATE empresa.empleados SET id_puesto = 1 WHERE puesto = 'Gerente';
UPDATE empresa.empleados SET id_puesto = 2 WHERE puesto = 'Vendedor';
UPDATE empresa.empleados SET id_puesto = 3 WHERE puesto = 'Secretaria';
SET SQL_SAFE_UPDATES = 1;

-- 3. Solo entonces eliminar la columna
ALTER TABLE empresa.empleados DROP COLUMN puesto;


-- SEGUNDO CAMBIO: Eliminar la columna de direccion y dividirlo en mas campos, ya que viola la primera forma normal
-- Crear columnas de calle, numero y colonia
ALTER TABLE empresa.empleados
ADD COLUMN calle VARCHAR(100),
ADD COLUMN numero VARCHAR(10),
ADD COLUMN colonia VARCHAR(100);

-- Actualizar las nuevas columnas creadas para cada registro
UPDATE empresa.empleados SET calle = 'Av. Insurgentes', numero = '#456', colonia = 'Col. Roma' WHERE id_empleado = 2;
UPDATE empresa.empleados SET calle = 'Calle Juárez', numero = '#78', colonia = 'Col. Del Valle' WHERE id_empleado = 3;
UPDATE empresa.empleados SET calle = 'Blvd. Hidalgo', numero = '#100', colonia = 'Col. Morelos' WHERE id_empleado = 4;
UPDATE empresa.empleados SET calle = 'Calle Reforma', numero = '#123', colonia = 'Col. Centro' WHERE id_empleado = 5;
UPDATE empresa.empleados SET calle = 'Av. Universidad', numero = '#999', colonia = 'Col. Polanco' WHERE id_empleado = 6;
UPDATE empresa.empleados SET calle = 'Calle Madero', numero = '#50', colonia = 'Col. Centro' WHERE id_empleado = 7;

-- Eliminar la antigua columna de direccion
ALTER TABLE empresa.empleados DROP COLUMN direccion;
