USE sakila;

-- Ejercicio 1: Lectura Sucia

-- Instrucciones: En este ejercicio, simula una situación de lectura sucia utilizando las tablas customer y address. 
-- Utiliza tu usuario root 🤖 y tu usuario personal 🙍🏻(el que creamos con solo privilegios de lectura SELECT)

-- 🤖 Transacción 1: Actualiza el campo last_update de un cliente. /
SELECT * FROM customer;
START TRANSACTION;
UPDATE customer SET last_update = NOW() WHERE customer_id = 2;


-- Transacción 1: Realiza un rollback.
ROLLBACK;




-- Ejercicio 2: Lectura No Repetible

-- **Instrucciones:** Simula una situación de lectura no repetible utilizando las tablas 
-- `store` y `address`.
-- Utiliza tu usuario root 🤖 y tu usuario personal 🙍🏻(el que creamos con solo privilegios de lectura SELECT)

-- 🙍🏻 Transacción 1: Lee el campo last_update de una tienda.
START TRANSACTION;
SELECT last_update FROM store WHERE store_id = 1;

-- 🙍🏻Transacción 1: Lee nuevamente el campo last_update.
SELECT last_update FROM store WHERE store_id = 1;




-- ### Ejercicio 3: Lectura Fantasma

-- **Instrucciones:** Simula una situación de lectura fantasma utilizando las tablas `city` y `country`. 
-- Utiliza tu usuario root 🤖 y tu usuario personal 🙍🏻(el que creamos con solo privilegios de lectura SELECT)

-- 🙍🏻Transacción 1: Cuenta el número de ciudades en un país específico.
START TRANSACTION;
SELECT COUNT(*) FROM city ci INNER JOIN country co ON ci.country_id = co.country_id GROUP BY co.country_id HAVING country_id = 1;

-- 🙍🏻Transacción 1: Cuenta nuevamente el número de ciudades.
SELECT COUNT(*) FROM city ci INNER JOIN country co ON ci.country_id = co.country_id GROUP BY co.country_id HAVING country_id = 1;




-- Ejercicio 4: Nivel de Aislamiento - Repeatable Read

-- Instrucciones: Configura el nivel de aislamiento a REPEATABLE READ. Utiliza tu usuario root 🤖 y tu 
-- usuario personal 🙍🏻(el que creamos con solo privilegios de lectura SELECT)

-- 🙍🏻Transacción 1: Cuenta el número de direcciones en una ciudad específica.
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
SELECT COUNT(*) FROM address WHERE city_id = 1;

-- 🙍🏻Transacción 1: Cuenta nuevamente el número de direcciones.
SELECT COUNT(*) FROM address WHERE city_id = 1;



-- ### Ejercicio 5: Nivel de Aislamiento - Serializable

-- **Instrucciones:** Configura el nivel de aislamiento a `SERIALIZABLE` y observa cómo se evitan las lecturas 
-- sucias, no repetibles y fantasmas. Utiliza tu usuario root 🤖 y tu usuario personal 🙍🏻(el que creamos con 
-- solo privilegios de lectura SELECT)

-- 🤖  Transacción 1: Actualiza el campo last_update de una ciudad.
SELECT * FROM city;

SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;
START TRANSACTION;
UPDATE city SET last_update = NOW() WHERE city_id = 1;

-- Hace commit
COMMIT;
