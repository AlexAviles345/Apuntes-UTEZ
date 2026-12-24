-- 5)

DROP TABLE price_history;

CREATE TABLE price_history (
    price        NUMBER(2) PRIMARY KEY,
    price2        NUMBER(7,2)
);

SELECT * FROM price_history;

INSERT INTO price_history(price) VALUES(99); -- No genera error
INSERT INTO price_history(price) VALUES(100); -- Genera genera error
INSERT INTO price_history(price) VALUES(9.9); -- No genera error pero redondea el numero


--6)

DROP TABLE price_history;

CREATE TABLE price_history (
    price        NUMBER(3,2) PRIMARY KEY,
    price2        NUMBER(7,2)
);

SELECT * FROM price_history;

INSERT INTO price_history(price) VALUES(9); -- No genera error
INSERT INTO price_history(price) VALUES(10); -- Genera genera error por que debe tener 1 numero entero y 2 decimales
