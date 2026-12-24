USE sakila;

-- Ejercicio 1: Lectura Sucia

-- 🙍🏻Transacción 2: Lee el campo last_update del mismo cliente antes de que la Transacción 1 haga commit.
START TRANSACTION;
SELECT last_update FROM customer WHERE customer_id = 2;




-- Ejercicio 2: Lectura No Repetible

-- 🤖 Transacción 2: Actualiza el campo last_update de la misma tienda.
START TRANSACTION;
UPDATE store SET last_update = NOW() WHERE store_id = 1;
COMMIT;



-- Ejercicio 3: Lectura Fantasma

-- Transacción 2: Inserta una nueva ciudad en el mismo país.
START TRANSACTION;
INSERT INTO city(city, country_id, last_update) VALUES('hola', 1, NOW());
COMMIT;



-- Ejercicio 4: Nivel de Aislamiento - Repeatable Read

-- 🤖 Transacción 2: Inserta una nueva dirección en la misma ciudad.
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
INSERT INTO address (address, district, city_id, phone, last_update) 
VALUES('Calle Ejemplo 10', 'Distrito', 1, 5550000000, NOW());
COMMIT;



-- Ejercicio 5: Nivel de Aislamiento - Serializable

-- 🙍🏻 Transacción 2: Intenta leer el campo last_update de la misma ciudad antes de que la Transacción 1 
-- haga commit.
SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;
START TRANSACTION;
SELECT last_update FROM city WHERE city_id = 1;
