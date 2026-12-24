CREATE DATABASE database_employees;
USE database_employees;
CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY,
    name VARCHAR(100),
    department_id INT,
    salary DECIMAL(10, 2)
);

INSERT INTO employees (employee_id, name, department_id, salary)
VALUES
    (1, 'Alice', 1, 70000.00),
    (2, 'Bob', 2, 55000.00),
    (3, 'Carol', 1, 50000.00),
    (4, 'Dave', 2, 45000.00),
    (5, 'Eve', 1, 60000.00);

INSERT INTO employees (employee_id, name, department_id, salary) VALUES (6, 'Alice', 2, 150000.00);   
SELECT * FROM employees;

-- Total de empleados de la base de datos (employees)
SELECT COUNT(*) AS total_empleados FROM employees;
-- Total del salario de todos los empleados
SELECT SUM(salary) AS suma_salario FROM employees;
-- Salrio minimo de la tabla employees
SELECT MIN(salary) AS salario_minimo FROM employees;

-- Total del salario por departamente
SELECT department_id, SUM(salary) as total_salario FROM employees GROUP BY department_id;

SELECT department_id, name, SUM(salary) as total_salario FROM employees 
GROUP BY department_id,name -- 1
ORDER BY name; 				-- 2

-- Total de salario por nombre empleado
SELECT name, SUM(salary) AS total_salario FROM employees
GROUP BY name,salary
ORDER BY salary ASC; -- desc ordenar de mayor a menor, asc ordena de de menor a mayor

-- Combinacion de funciones de agregacion
-- Informacion por departamento
SELECT department_id AS dep_id, COUNT(*) AS conteo_empleados, SUM(salary) AS sum_salario, 
AVG(salary) AS promedio_salario, MIN(salary) AS salario_minimo, MAX(salary) AS salario_maximo
FROM employees GROUP BY department_id;
