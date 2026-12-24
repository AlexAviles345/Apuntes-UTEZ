USE sakila;

-- El gerente de la tienda de sakila nos esta pidiendo generar una transaccion que nos ayude a insertar un nuevo
-- registro en latabla de rental con la fecha y hora actual, el id de inventario = 1, el cliente con id 1, 
-- sin fecha de devolucion y el staff = 1
-- Se va a tener que tomar el id generado para dicho rental para que se pueda insertar tambien un registro en la tabla de payment
-- con un pago de 4.00
START TRANSACTION; -- Primero ejecutar esto

INSERT INTO rental(rental_date, inventory_id, customer_id, return_date, staff_id) 
VALUES(NOW(), 1, 1, null, 1);

SET @rental_id = LAST_INSERT_ID(); -- Obtengo el id que se genero en mi insert anterior

INSERT INTO payment(customer_id, staff_id, rental_id, amount, payment_date) 
VALUES(999,1,@rental_id,5.99,NOW());

ROLLBACK;
COMMIT;





DROP TRIGGER after_rental_intsert;

SELECT * FROM payment;

SELECT * FROM rental;
SELECT * FROM customer;
SELECT * FROM inventory;
SELECT * FROM staff;



-- Realizar una transaccion que incluya la creacion de un cliente nuevo y el registro de su primer alquiler. En caso de error,
-- revertir los cambios
	-- Insertar un registro en la tabla customer, (Asume que el store_id es 1 y el address_id es 1) 
    -- Pon el nombre que mas te agrade
    -- Insertar un alquiler con un inventory_id inexistente para provocar un error y revertir la transaccion
    -- Despues agrega un inventory id existente y has un commit

SELECT * FROM customer;

START TRANSACTION;

INSERT INTO customer(store_id, first_name, last_name, email, address_id, active, create_date, last_update) 
VALUES(1, 'Ana', 'Torres', null, 1, 1, NOW(), NOW());

SET @id_customer = LAST_INSERT_ID();

INSERT INTO rental(rental_date, inventory_id, customer_id, return_date, staff_id) 
VALUES(NOW(), 5000, @id_customer, null, 1);

ROLLBACK;

INSERT INTO customer(store_id, first_name, last_name, email, address_id, active, create_date, last_update) 
VALUES(1, 'Ana', 'Torres', null, 1, 1, NOW(), NOW());

SET @id_customer = LAST_INSERT_ID();

INSERT INTO rental(rental_date, inventory_id, customer_id, return_date, staff_id) 
VALUES(NOW(), 2, @id_customer, null, 1);

COMMIT;
