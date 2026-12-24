CREATE DATABASE MANUFACTURERS_UTEZ;
USE MANUFACTURERS_UTEZ;

CREATE TABLE Manufacturers(
    code INTEGER PRIMARY KEY,
    name VARCHAR(45)
);

CREATE TABLE Products(
    code INTEGER PRIMARY KEY,
    name VARCHAR(25),
    price INT,
    Manufacturer INTEGER,
   CONSTRAINT fk_manufacturer FOREIGN KEY (Manufacturer) REFERENCES Manufacturers(Code)
);

-- Manufacturers
INSERT INTO Manufacturers(Code,Name) VALUES (1,'Sony');
INSERT INTO Manufacturers(Code,Name) VALUES (2,'Creative Labs');
INSERT INTO Manufacturers(Code,Name) VALUES (3,'Hewlett-Packard');
INSERT INTO Manufacturers(Code,Name) VALUES (4,'Iomega');
INSERT INTO Manufacturers(Code,Name) VALUES (5,'Fujitsu');
INSERT INTO Manufacturers(Code,Name) VALUES (6,'Winchester'); 

-- Products
 INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(1,'Hard drive',240,5);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(2,'Memory',120,6); 
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(3,'ZIP drive',150,4);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(4,'Floppy disk',5,6);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(5,'Monitor',240,1);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(6,'DVD drive',180,2);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(7,'CD drive',90,2);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(8,'Printer',270,3);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(9,'Toner cartridge',66,3);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(10,'DVD burner',180,2);


-- Selecciona los nombres y precios de los productos de la tienda
SELECT Name, Price FROM Products;

-- Selecciona todos los productos con un precio entre 80 y 120
SELECT * FROM products WHERE price >= 60 AND price <= 120;
-- Otra forma de hacerlo
SELECT * FROM products WHERE price BETWEEN 60 AND 120;

-- Selecciona el nombre y el precio de todos los productos con un precio mayor o igual a 180 y ordena primero
-- por precio en orden descendente y luego por nombre en orden ascendente
SELECT name, price FROM products WHERE price >= 180 ORDER BY price DESC, name ASC;
-- desc mayor al menor, asc menor al mayor

-- selecciona todos los datos de los productos, incluidos todos los datos del fabricante de cada producto
SELECT p.code, p.name AS ProductName, p.price, m.name AS Manufacturer 
FROM products p INNER JOIN manufacturers m ON p.manufacturer = m.code;

-- Selecciona el precio promedio de los productos de cada fabricante
-- mostrando el nombre del fabricante
SELECT m.name AS manufacturer_name, AVG(p.price) AS avg_product
FROM products p
INNER JOIN Manufacturers m
ON p.Manufacturer = m.code
GROUP BY manufacturer_name;

SELECT * FROM products limit 1;
-- Seleccione el nombre y precio del producto mas barato
SELECT name, price FROM products ORDER BY price ASC LIMIT 1;
