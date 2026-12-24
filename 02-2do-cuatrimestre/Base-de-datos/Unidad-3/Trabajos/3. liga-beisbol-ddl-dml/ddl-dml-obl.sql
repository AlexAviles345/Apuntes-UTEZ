-- 1)
INSERT INTO teams(id, name, number_of_players, discount) VALUES ('t004', 'Jets', '10', '5');
SELECT * FROM teams;


-- 2)
INSERT INTO customers(ctr_number, email, first_name, last_name, phone_number, current_balance, loyalty_card_number) 
VALUES('c02001', 'brianrog@hootech.com', 'Brian', 'Rogers', '01654564898', -5, 'lc4587');
SELECT * FROM customers;


-- 3)
UPDATE customers SET current_balance=50 WHERE ctr_number='c02001';
SELECT * FROM customers;


-- 4)
SELECT start_date, TO_CHAR (start_time, 'HH24:MI:SS'), price, end_date, TO_CHAR
(end_time, 'HH24:MI') FROM price_history; 


-- 5)
UPDATE price_history SET end_date=TO_DATE(SYSDATE, 'DD-MM-YYYY'), end_time=SYSDATE
WHERE itm_number = 'im01101048' AND end_date IS NULL;


-- 6)
SELECT * FROM price_history;


-- 7)
INSERT INTO price_history (start_date, start_time, price, itm_number)
VALUES(TO_DATE(SYSDATE, 'DD-MM-YYYY'), SYSDATE, 99.99, 'im01101048');


-- 8)
SELECT * FROM price_history;


-- 9)
DELETE FROM customers_addresses WHERE id='ca0101';


-- 10)
SELECT * FROM customers_addresses;
