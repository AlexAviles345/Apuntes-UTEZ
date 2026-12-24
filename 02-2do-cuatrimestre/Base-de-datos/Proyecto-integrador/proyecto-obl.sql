DROP TABLE CUSTOMERS CASCADE CONSTRAINTS;
DROP TABLE CUSTOMERS_ADDRESSES CASCADE CONSTRAINTS;
DROP TABLE INVENTORY_LIST CASCADE CONSTRAINTS;
DROP TABLE ITEMS CASCADE CONSTRAINTS;
DROP TABLE ORDERED_ITEMS CASCADE CONSTRAINTS;
DROP TABLE ORDERS CASCADE CONSTRAINTS;
DROP TABLE PRICE_HISTORY CASCADE CONSTRAINTS;
DROP TABLE SALES_REPRESENTATIVES CASCADE CONSTRAINTS;
DROP TABLE SALES_REP_ADDRESSES CASCADE CONSTRAINTS;
DROP TABLE TEAMS CASCADE CONSTRAINTS;




CREATE TABLE inventory_list (
    id      VARCHAR2(11) NOT NULL,
    cost    NUMBER(7,2) NOT NULL,
    units   NUMBER(4) NOT NULL,
    CONSTRAINT inventory_list_pk PRIMARY KEY ( id )
);


CREATE TABLE items (
    itm_number    VARCHAR2(10) NOT NULL,
    name          VARCHAR2(20) NOT NULL,
    description   VARCHAR2(50) NOT NULL,
    category      VARCHAR2(25) NOT NULL,
    color         VARCHAR2(15),
    "Size"        CHAR(1),
    ilt_id        VARCHAR2(11) NOT NULL,
    CONSTRAINT item_pk PRIMARY KEY ( itm_number )
);


CREATE TABLE price_history (
    start_date   DATE NOT NULL,
    start_time   DATE NOT NULL,
    price        NUMBER(7,2) NOT NULL,
    end_date     DATE,
    end_time     DATE,
    itm_number   VARCHAR2(10) NOT NULL,
    CONSTRAINT price_history_pk PRIMARY KEY ( itm_number, start_date, start_time ),
    CONSTRAINT price_history_items_fk FOREIGN KEY ( itm_number ) REFERENCES items ( itm_number )

);


CREATE TABLE sales_representatives (
    id               VARCHAR2(4) NOT NULL,
    email            VARCHAR2(50) NOT NULL,
    first_name       VARCHAR2(20) NOT NULL,
    last_name        VARCHAR2(30) NOT NULL,
    phone_number     VARCHAR2(11) NOT NULL,
    commission_rate   NUMBER(2) NOT NULL,
    supervisor_id    VARCHAR2(4) NOT NULL,
    CONSTRAINT sales_representative_pk PRIMARY KEY ( id ),
    CONSTRAINT sre_email_uk UNIQUE (email)
);


CREATE TABLE sales_rep_addresses (
    id               VARCHAR2(4) NOT NULL,
    address_line_1   VARCHAR2(30) NOT NULL,
    address_line_2   VARCHAR2(30),
    city             VARCHAR2(15) NOT NULL,
    zip_code         VARCHAR2(7) NOT NULL,
    CONSTRAINT sales_rep_address_pk PRIMARY KEY ( id )
);


CREATE TABLE teams (
    id                  VARCHAR2(4) NOT NULL,
    name                VARCHAR2(20) NOT NULL,
    number_of_players   NUMBER(2) NOT NULL,
    discount            NUMBER(2),
    CONSTRAINT team_pk PRIMARY KEY ( id )
);


CREATE TABLE customers (
    ctr_number            VARCHAR2(6) NOT NULL,
    email                 VARCHAR2(50) NOT NULL,
    first_name            VARCHAR2(20) NOT NULL,
    last_name             VARCHAR2(30) NOT NULL,
    phone_number          VARCHAR2(11) NOT NULL,
    current_balance       NUMBER(6,2) NOT NULL,
    sre_id                VARCHAR2(4),
    tem_id                VARCHAR2(4),
    loyalty_card_number   VARCHAR2(6),
    CONSTRAINT customer_pk PRIMARY KEY ( ctr_number ),
    CONSTRAINT ctr_email_uk UNIQUE (email),
    CONSTRAINT ctr_lcn_uk UNIQUE (loyalty_card_number)
);



CREATE TABLE customers_addresses (
    id               VARCHAR2(8) NOT NULL,
    address_line_1   VARCHAR2(30) NOT NULL,
    address_line_2   VARCHAR2(30),
    city             VARCHAR2(15) NOT NULL,
    zip_code         VARCHAR2(7) NOT NULL,
    ctr_number       VARCHAR2(6) NOT NULL,
    CONSTRAINT customer_address_pk PRIMARY KEY ( id )
);


CREATE TABLE orders (
    id                VARCHAR2(9) NOT NULL,
    odr_date          DATE NOT NULL,
    odr_time          DATE NOT NULL,
    number_of_units   NUMBER(2) NOT NULL,
    ctr_number        VARCHAR2(6) NOT NULL,
    CONSTRAINT orders_pk PRIMARY KEY ( id )
);


CREATE TABLE ordered_items (
    quantity_ordered   NUMBER(3) NOT NULL,
    quantity_shipped   NUMBER(3) NOT NULL,
    itm_number         VARCHAR2(10) NOT NULL,
    odr_id             VARCHAR2(9) NOT NULL,
    CONSTRAINT ordered_item_pk PRIMARY KEY ( itm_number,odr_id )
);



ALTER TABLE customers_addresses ADD CONSTRAINT customer_address_customer_fk FOREIGN KEY ( ctr_number )
    REFERENCES customers ( ctr_number );

ALTER TABLE customers ADD CONSTRAINT customer_sales_rep_fk FOREIGN KEY ( sre_id )
    REFERENCES sales_representatives ( id );

ALTER TABLE customers ADD CONSTRAINT customer_team_fk FOREIGN KEY ( tem_id )
    REFERENCES teams ( id );

ALTER TABLE items ADD CONSTRAINT item_inventory_list_fk FOREIGN KEY ( ilt_id )
    REFERENCES inventory_list ( id );

ALTER TABLE orders ADD CONSTRAINT order_customer_fk FOREIGN KEY ( ctr_number )
    REFERENCES customers ( ctr_number );

ALTER TABLE ordered_items ADD CONSTRAINT ordered_item_item_fk FOREIGN KEY ( itm_number )
    REFERENCES items ( itm_number );

ALTER TABLE ordered_items ADD CONSTRAINT ordered_item_order_fk FOREIGN KEY ( odr_id )
    REFERENCES orders ( id );


ALTER TABLE sales_rep_addresses ADD CONSTRAINT sales_rep_add_sales_rep_fk FOREIGN KEY ( id )
    REFERENCES sales_representatives ( id );

ALTER TABLE sales_representatives ADD CONSTRAINT sales_rep_sales_rep_fk FOREIGN KEY ( supervisor_id ) REFERENCES sales_representatives ( id );

CREATE OR REPLACE TRIGGER fkntm_orders BEFORE
    UPDATE OF ctr_number ON orders
BEGIN
    raise_application_error(
        -20225,
        'Non Transferable FK constraint  on table orders is violated'
    );
END;
/



 -- PASO 2, Modificar columnas    a)
ALTER TABLE orders MODIFY odr_date DATE DEFAULT SYSDATE;


-- PASO 2, Modificar columnas     b)
ALTER TABLE customers MODIFY current_balance NUMBER(6,2) CONSTRAINT check_current_balance CHECK (current_balance >= 0);


-- PASO 2, Agregar columnas     a)
DESCRIBE customers;


-- PASO 2, Agregar columnas     b)
ALTER TABLE customers ADD mobile_phone_number NUMBER(11);

DESCRIBE customers;


-- PASO 2, Eliminar columnas     a)
ALTER TABLE customers DROP COLUMN mobile_phone_number;

DESCRIBE customers;




INSERT INTO inventory_list (id, cost, units)
VALUES('il010230124', 2.5, 100);

INSERT INTO inventory_list (id, cost, units)
VALUES('il010230125', 7.99, 250);

INSERT INTO inventory_list (id, cost, units)
VALUES('il010230126', 5.24, 87);

INSERT INTO inventory_list (id, cost, units)
VALUES('il010230127', 18.95, 65);

INSERT INTO inventory_list (id, cost, units)
VALUES('il010230128', 97.46, 8);

INSERT INTO items (itm_number, name, description, category, color, "Size", ilt_id )
VALUES('im01101044', 'gloves', 'catcher mitt', 'clothing', 'brown', 'm', 'il010230124');

INSERT INTO items (itm_number, name, description, category, color, "Size", ilt_id )
VALUES('im01101045', 'under shirt', 'top worn under the game top', 'clothing', 'white', 's', 'il010230125');

INSERT INTO items (itm_number, name, description, category, color, "Size", ilt_id )
VALUES('im01101046', 'socks', 'team socks with emblem', 'clothing', 'range', 'l', 'il010230126');

INSERT INTO items (itm_number, name, description, category, color, "Size", ilt_id )
VALUES('im01101047', 'game top', 'team shirt with emblem', 'clothing', 'range', 'm', 'il010230127');

INSERT INTO items (itm_number, name, description, category, ilt_id )
VALUES('im01101048', 'premium bat', 'high quaity basball bat', 'equipment', 'il010230128');

INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE('17-Jun-2017', 'DD-MM-YYYY'), TO_DATE('17-Jun-2016 09:00:00', 'DD-MM-YYYY hh24:mi:ss'), 4.99, 'im01101044');

INSERT INTO price_history (start_date, start_time, price, end_date, end_time, itm_number)
VALUES(TO_DATE('25-Nov-2016', 'DD-MM-YYYY'), TO_DATE('25-Nov-2016 09:00:00', 'DD-MM-YYYY hh24:mi:ss'), 14.99, TO_DATE('25-Ene-2017', 'DD-MM-YYYY'), TO_DATE('25-Ene-2017 17:00:00', 'DD-MM-YYYY hh24:mi:ss'),'im01101045');

INSERT INTO price_history (start_date, start_time, price, end_date, end_time, itm_number)
VALUES(TO_DATE('25-Ene-2017', 'DD-MM-YYYY'), TO_DATE('25-Ene-2017 17:01:00', 'DD-MM-YYYY hh24:mi:ss'), 8.99, TO_DATE('25-Ene-2017', 'DD-MM-YYYY'), TO_DATE('25-Ene-2017 19:00:00', 'DD-MM-YYYY hh24:mi:ss'),'im01101045');

INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE('26-Ene-2017', 'DD-MM-YYYY'), TO_DATE('26-Ene-2017 09:00:00', 'DD-MM-YYYY hh24:mi:ss'), 15.99, 'im01101045');

INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE('12-Feb-2017', 'DD-MM-YYYY'), TO_DATE('12-Feb-2017 12:30:00', 'DD-MM-YYYY hh24:mi:ss'), 7.99, 'im01101046');

INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE('25-Abr-2017', 'DD-MM-YYYY'), TO_DATE('25-Abr-2017 10:10:10', 'DD-MM-YYYY hh24:mi:ss'), 24.99, 'im01101047');

INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE('31-May-2017', 'DD-MM-YYYY'), TO_DATE('31-May-2017 16:35:30', 'DD-MM-YYYY hh24:mi:ss'), 149.00, 'im01101048');

INSERT INTO sales_representatives (id, email, first_name, last_name, phone_number, commission_rate, supervisor_id)
VALUES('sr01', 'chray@obl.com', 'Charles', 'Raymond', '0134598761', 10, 'sr01');

INSERT INTO sales_representatives (id, email, first_name, last_name, phone_number, commission_rate, supervisor_id)
VALUES('sr02', 'vwright@obl.com', 'Victoria', 'Wright',	'0134598762', 5, 'sr01');

INSERT INTO sales_representatives (id, email, first_name, last_name, phone_number, commission_rate, supervisor_id)
VALUES('sr03', 'bspeed@obl.com', 'Barry', 'Speed', '0134598763', 5, 'sr01');

INSERT INTO sales_rep_addresses (id, address_line_1, address_line_2, city, zip_code )
VALUES('sr01', '12 Cherry Lane', 'Denton', 'Detroit', 'DT48211');

INSERT INTO sales_rep_addresses (id, address_line_1, address_line_2, city, zip_code )
VALUES('sr02', '87 Blossom Hill', 'Uptown', 'Detroit', 'DT52314');

INSERT INTO sales_rep_addresses (id, address_line_1, address_line_2, city, zip_code )
VALUES('sr03', '12 Junction Row', 'Skinflats', 'Detroit', 'DT52564');

INSERT INTO teams (id, name, number_of_players, discount)
VALUES('t001', 'Rockets', 25, 10);

INSERT INTO teams (id, name, number_of_players, discount)
VALUES('t002', 'Celtics', 42, 20);

INSERT INTO teams (id, name, number_of_players, discount)
VALUES('t003', 'Rovers', 8, null);

INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number,    current_balance, sre_id, tem_id, loyalty_card_number)
VALUES('c00001', 'bob.thornberry@heatmail.com', 'Robert', 'Thornberry', '01234567898', 150.00, 'sr01', 't001', null);

INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, loyalty_card_number)
VALUES('c00012', 'Jjones@freemail.com', 'Jennifer', 'Jones', '01505214598', 0.00, 'lc1015');

INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, sre_id, tem_id)
VALUES('c00101', 'unknown@here.com', 'John', 'Doe', '03216547808', 987.50, 'sr01', 't002');

INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, loyalty_card_number)
VALUES('c00103', 'MurciaA@globaltech.com', 'Andrew', 'Murcia', '07715246890', 85.00, 'lc2341');

INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, sre_id, tem_id)
VALUES('c01986', 'margal87@delphiview.com', 'Maria', 'Galant', '01442736589', 125.65
, 'sr03', 't003');

INSERT INTO customers_addresses (id, address_line_1, address_line_2, city, zip_code, ctr_number)
VALUES('ca0101', '83 Barrhill Drive', null, 'Liverpool', 'LP79HJK', 'c00001');

INSERT INTO customers_addresses (id, address_line_1, address_line_2, city, zip_code, ctr_number)
VALUES('ca0102', '17 Gartsquare Road', 'Starford', 'Liverpool', 'LP89JHK', 'c00001');

INSERT INTO customers_addresses (id, address_line_1, address_line_2, city, zip_code, ctr_number)
VALUES('ca0103', '54 Ropehill Crescent', 'Georgetown', 'Star', 'ST45AGV', 'c00101');

INSERT INTO customers_addresses (id, address_line_1, address_line_2, city, zip_code, ctr_number)
VALUES('ca0104', '36 Watercress Lane', null, 'Jump', 'JP23YTH', 'c01986');

INSERT INTO customers_addresses (id, address_line_1, address_line_2, city, zip_code, ctr_number)
VALUES('ca0105', '63 Acacia Drive', 'Skins', 'Liverpool', 'LP83JHR', 'c00001');

INSERT INTO orders (id, odr_date, odr_time, number_of_units, ctr_number)
VALUES('or0101250', TO_DATE('17-Abr-2017', 'DD-MM-YYYY'), TO_DATE('17-Abr-2017 08:32:30', 'DD-MM-YYYY hh24:mi:ss'), 10, 'c00001');

INSERT INTO orders (id, odr_date, odr_time, number_of_units, ctr_number)
VALUES('or0101350', TO_DATE('24-May-2017', 'DD-MM-YYYY'), TO_DATE('24-May-2017 10:30:35
', 'DD-MM-YYYY hh24:mi:ss'), 5, 'c00001');

INSERT INTO orders (id, odr_date, odr_time, number_of_units, ctr_number)
VALUES('or0101425', TO_DATE('28-May-2017', 'DD-MM-YYYY'), TO_DATE('28-May-2017 12:30:00
', 'DD-MM-YYYY hh24:mi:ss'), 18, 'c00103');

INSERT INTO orders (id, odr_date, odr_time, number_of_units, ctr_number)
VALUES('or0101681', TO_DATE('02-Jun-2017', 'DD-MM-YYYY'), TO_DATE('02-Jun-2017 14:55:30
', 'DD-MM-YYYY hh24:mi:ss'), 10, 'c00001');

INSERT INTO orders (id, odr_date, odr_time, number_of_units, ctr_number)
VALUES('or0101750', TO_DATE('18-Jun-2017', 'DD-MM-YYYY'), TO_DATE('18-Jun-2017 09:05:00
', 'DD-MM-YYYY hh24:mi:ss'), 1, 'c01986');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(5, 5, 'or0101250', 'im01101044');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(5, 5, 'or0101250', 'im01101046');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(5, 5, 'or0101350', 'im01101044');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(18, 18, 'or0101425', 'im01101047');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(10, 10, 'or0101681', 'im01101047');

INSERT INTO ordered_items (quantity_ordered, quantity_shipped, odr_id, itm_number)
VALUES(1, 1, 'or0101750', 'im01101048');



-- PASO 4, DML     a)
SELECT * FROM teams;


-- PASO 4, DML     b)
INSERT INTO teams (id, name, number_of_players, discount) VALUES('t004', 'Jets', 10, 5);


-- PASO 4, DML     c)
SELECT * FROM teams ORDER BY ID ASC;


-- PASO 4, DML     D)
SELECT * FROM customers;


-- PASO 4, DML     e)
INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, loyalty_card_number)
VALUES('c02001', 'brianrog@hootech.com', 'Brian', 'Rogers', '01654564898', -5, 'Ic4587');


-- PASO 4, DML     f)
INSERT INTO customers (ctr_number, email, first_name, last_name, phone_number, current_balance, loyalty_card_number)
VALUES('c02001', 'brianrog@hootech.com', 'Brian', 'Rogers', '01654564898', 50, 'Ic4587');


-- PASO 4, DML     g)
SELECT * FROM customers;


-- PASO 4, DML     h)
SELECT * FROM price_history;


-- PASO 4, DML     i)
UPDATE price_history SET end_date = TRUNC(SYSDATE), end_time = SYSDATE 
WHERE itm_number = 'im01101048' AND end_date IS NULL;


-- PASO 4, DML     j)
INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES( TRUNC(SYSDATE), SYSDATE, 99.99, 'im01101048');


-- PASO 4, DML     k)
SELECT * FROM price_history;


-- PASO 4, DML     l)
SELECT * FROM customers_addresses;


-- PASO 4, DML     m)
DELETE FROM customers_addresses WHERE id = 'ca0101';


-- PASO 4, DML     n)
SELECT * FROM customers_addresses;



-- PASO 5, DQL     a)
SELECT * FROM customers;


-- PASO 5, DQL     b)
SELECT * FROM teams;


-- PASO 5, DQL     c)
SELECT * FROM items;


-- PASO 5, DQL     d)
SELECT ctr_number, first_name, last_name, email, phone_number FROM customers;


-- PASO 5, DQL     e)
SELECT name, number_of_players FROM teams;


-- PASO 5, DQL     f)
SELECT name, description, category FROM items;


-- PASO 5, DQL     g)
SELECT first_name, last_name, current_balance, current_balance/12 AS monthly_payment FROM customers;


-- PASO 5, DQL     h)
SELECT first_name, last_name, ctr_number, current_balance, current_balance-5 FROM customers;


-- PASO 5, DQL     i)
SELECT first_name AS "Primer Nombre", last_name AS "Apellido", current_balance AS "Deuda", 
current_balance/12 AS "Pagos Mensuales" FROM customers;


-- PASO 5, DQL     j)
SELECT * FROM customers WHERE ctr_number = 'c01986';


-- PASO 5, DQL     k)
SELECT first_name, last_name, ctr_number FROM customers WHERE current_balance > 100;


-- PASO 5, DQL     l)
SELECT id, odr_date, odr_time FROM orders WHERE odr_date < '28/May/2019';


-- PASO 5, DQL     m)
SELECT * FROM inventory_list WHERE cost BETWEEN 3000 AND 15000;


-- PASO 5, DQL     n)
SELECT * FROM inventory_list WHERE units = 50 OR units = 100 OR units = 150 OR units = 200;


-- PASO 5, DQL     o)
SELECT * FROM inventory_list WHERE units != 50 AND units != 100 AND units != 150 AND units != 200;


-- PASO 5, DQL     p)
SELECT itm_number, name FROM items WHERE name LIKE 'g%';


-- PASO 5, DQL     q)
SELECT itm_number, name FROM items WHERE name LIKE '%o%';


-- PASO 5, DQL     r)
SELECT name FROM teams WHERE discount IS NULL;


-- PASO 5, DQL     s)
SELECT name FROM teams WHERE discount IS NOT NULL;


-- PASO 5, DQL     t)
SELECT ctr_number, address_line_1, zip_code FROM customers_addresses WHERE address_line_2 = 'Starford' AND city = 'Liverpool';

-- PASO 5, DQL     u)
SELECT ctr_number, address_line_1, zip_code FROM customers_addresses 
WHERE address_line_2 = 'Starford' OR city = 'Liverpool';


-- PASO 5, DQL     v)
SELECT ctr_number, address_line_1, zip_code FROM customers_addresses 
WHERE city != 'Liverpool';


-- PASO 5, DQL     w)
SELECT name, number_of_players FROM teams ORDER BY name ASC;


-- PASO 5, DQL      x)
SELECT name, number_of_players FROM teams ORDER BY number_of_players DESC;


-- PASO 5, DQL      y)
SELECT * FROM sales_representatives NATURAL JOIN sales_rep_addresses;


-- PASO 5, DQL      Z)
SELECT id, first_name, last_name, address_line_1, address_line_2, city, email, phone_number
FROM sales_representatives NATURAL JOIN sales_rep_addresses;


-- PASO 5, DQL      aa)
SELECT items.*, start_date, start_time, price, end_date, end_time
FROM items INNER JOIN price_history ON items.itm_number = price_history.itm_number;


-- PASO 5, DQL      bb)
SELECT c.ctr_number, c.first_name, c.last_name, c.phone_number, c.email, 
s.id AS id_sre, s.first_name AS first_name_sre, s.last_name AS last_name_sre, s.email AS email_sre 
FROM customers c INNER JOIN sales_representatives s ON c.sre_id = s.id;


-- PASO 5, DQL      cc)
SELECT c.ctr_number, c.first_name, c.last_name, c.phone_number, c.email, 
s.id AS id_sre, s.first_name AS first_name_sre, s.last_name AS last_name_sre, s.email AS email_sre, t.name AS name_team
FROM customers c INNER JOIN sales_representatives s ON c.sre_id = s.id 
INNER JOIN teams t ON t.id = c.tem_id;


-- PASO 5, DQL      dd)
SELECT c.ctr_number, c.first_name, c.last_name, c.phone_number, c.email, 
s.id AS id_sre, s.first_name AS first_name_sre, s.last_name AS last_name_sre, s.email AS email_sre, c.tem_id
FROM customers c INNER JOIN sales_representatives s ON c.sre_id = s.id 
INNER JOIN teams t ON t.id = c.tem_id WHERE c.ctr_number = 'c00001';


-- PASO 5, DQL      ee)
SELECT i.name, p.price FROM items i INNER JOIN price_history p ON i.itm_number = p.itm_number WHERE
p.itm_number = 'im01101045' AND p.start_date = '12/Dic/2016';


-- PASO 5, DQL      ff)
SELECT CONCAT(s.first_name, s.last_name) AS Rep,  CONCAT(r.first_name, r.last_name) AS Supervisor 
FROM sales_representatives s INNER JOIN sales_representatives r ON s.supervisor_id = r.id;


-- PASO 5, DQL      gg)
SELECT * FROM customers c RIGHT OUTER JOIN teams t ON c.tem_id = t.id;


-- PASO 5, DQL      hh)
SELECT c.*, s.id, s.email AS email_sre, s.first_name AS first_name_sre, s.last_name AS last_name_sre, 
s.phone_number AS phone_number_sre, s.commission_rate, s.supervisor_id
FROM customers c CROSS JOIN sales_representatives s;
