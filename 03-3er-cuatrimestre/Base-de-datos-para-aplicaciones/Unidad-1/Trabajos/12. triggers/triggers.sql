USE sakila;

SELECT * FROM rental;

-- Tabla donde se va a guardar el historico de cada registro nuevo insertado
CREATE TABLE rental_audit(
	audit_id INT AUTO_INCREMENT PRIMARY KEY,
    rental_id INT,
    customer_id INT,
    rental_date DATETIME,
    action VARCHAR(10),
    action_date DATETIME
);

-- Trigger que va a guardar el historico cada vez que se haga una nueva insercion en la tabla de rental
DELIMITER //
CREATE TRIGGER after_rental_insert
AFTER INSERT ON rental
FOR EACH ROW
BEGIN
	INSERT INTO rental_audit(rental_id, customer_id, rental_date, action, action_date)
    VALUES (NEW.rental_id, NEW.customer_id, NEW.rental_date, 'INSERT', NOW());
END //
DELIMITER ;

INSERT INTO rental(rental_date, inventory_id, customer_id, return_date,staff_id) 
VALUES('2024-06-06 11:19:00', 23, 4, '2024-06-06 11:19:00', 2);

SELECT * FROM rental WHERE DATE(rental_date) = '2024-06-06';
SELECT * FROM rental_audit;


-- Crear un trigger que se ejecute al momento de yo hacer una actualizacion en la tabla rental, se deberá 
-- almacenar el dato antiguo del customer_id y el dato antiguo de rental_date y los nuevos datos de customer_id 
-- y rental_date de momento solo actualizaremos el campo customer_id

ALTER TABLE rental_audit ADD old_customer_id INT;
ALTER TABLE rental_audit ADD old_rental_date DATETIME;

ALTER TABLE rental_audit CHANGE customer_id new_customer_id INT;
ALTER TABLE rental_audit CHANGE rental_date new_rental_date DATETIME; -- Se agregan las nuevas columnas

DROP TRIGGER rental_date;

SELECT * FROM rental_audit;

DELIMITER //
CREATE TRIGGER after_update_rental 
AFTER UPDATE ON rental
FOR EACH ROW
BEGIN
	INSERT INTO rental_audit(rental_id, new_customer_id, new_rental_date, action, action_date, old_customer_id, old_rental_date) 
	VALUES(NEW.rental_id, NEW.customer_id, NEW.rental_date, 'UPDATE', NOW(), OLD.customer_id, OLD.rental_date);
END //
DELIMITER ;

UPDATE rental SET customer_id = 23 WHERE rental_id = 5;
SELECT * FROM rental;
SELECT * FROM rental_audit;


-- Actualizacion de rental_id 8 el id de cliente a 57 y rental date a '2024-06-10 12:23:00'
-- Verifica los datos anteriores en tu tabla de rental_audit
UPDATE rental SET customer_id = 57, rental_date = '2024-06-10 12:23:00' WHERE rental_id = 8;
SELECT * FROM rental_audit;




-- Crear un trigger para la tabla de inventory que se ejecute despues de una actualización	
-- Crear un tabla de auditoria llamada inventory_audit, donde se debe almacenar el audit_id, inventory_id, 
-- old_film_id, new_film_id, old_store_id, new_store_id, action, action_date

CREATE TABLE inventory_audit(
	audit_id INT AUTO_INCREMENT PRIMARY KEY,
    inventory_id MEDIUMINT,
    old_film_id SMALLINT,
    new_film_id SMALLINT,
    old_store_id TINYINT,
	new_store_id TINYINT,
    action VARCHAR(10),
    action_date DATETIME
);

DELIMITER //
CREATE TRIGGER update_after_inventory
AFTER UPDATE ON inventory
FOR EACH ROW 
BEGIN
	INSERT INTO inventory_audit(inventory_id, old_film_id, new_film_id, old_store_id, new_store_id, action, action_date)
    VALUES(NEW.inventory_id, OLD.film_id, NEW.film_id, OLD.store_id, NEW.store_id, 'UPDATE', NOW());
END //
DELIMITER ;

-- Realiza la siguiente actualización: UPDATE inventory set film_id = 2, store_id=2 where inventory_id = 3
UPDATE inventory set film_id = 2, store_id=2 where inventory_id = 3;

-- En tu tabla de auditoria se debe reflejar los cambios realizados
SELECT * FROM inventory_audit;
SELECT * FROM inventory;
