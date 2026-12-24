
CREATE DATABASE database_pets;
use database_pets;

create table pets(
ID int auto_increment primary key,
Name varchar(20),
Animal varchar(20)
);


create table owners (
ID int auto_increment primary key,
Name varchar(20),
Pet_ID int,
foreign key (Pet_ID) references pets(ID)
);


insert into pets(Name, Animal) values 
('Dr. Harris Bonkers','Rabbit'),
('Moon', 'Dog'),
('Ripley','Cat'),
('Tom','Cat'),
('Maisie','Dog');

insert into owners(Name, Pet_ID) values 
('Aubrey Litle',1),
('Chett Crawfish',3),
('Jules Spinner',4),
('Magnus Burnsides',2),
('Veronica Dunn',null);

select * from pets;
select * from owners;

-- Coincidencias exactas
SELECT p.Name AS PetName, o.Name AS OwnerName FROM pets p 
INNER JOIN owners o 
ON p.ID = o.Pet_ID;

SELECT p.Name AS PetName, o.Name AS OwnerName FROM pets p 
LEFT JOIN owners o 
ON p.ID = o.Pet_ID;

SELECT p.Name AS PetName, o.Name AS OwnerName FROM pets p 
RIGHT JOIN owners o 
ON p.ID = o.Pet_ID;

SELECT p.Name AS PetName, o.Name AS OwnerName FROM pets p 
FULL OUTER JOIN owners o 
ON p.ID = o.Pet_ID; -- Solo en sql server

-- Agregar una nueva columna en pets y owner llamada age tipo int
ALTER TABLE pets ADD age INT;
select * from pets;

ALTER TABLE owners ADD age INT;
select * from owners;

-- Agregar datos a las columnas
UPDATE pets SET age=2 WHERE id=1;
UPDATE pets SET age=4 WHERE id=2;
UPDATE pets SET age=12 WHERE id=3;
UPDATE pets SET age=1 WHERE id=4;
UPDATE pets SET age=3 WHERE id=5;

UPDATE owners SET age=25 WHERE id=1;
UPDATE owners SET age=10 WHERE id=2;
UPDATE owners SET age=67 WHERE id=3;
UPDATE owners SET age=31 WHERE id=4;
UPDATE owners SET age=22 WHERE id=5;

SELECT Name, Age, 'pets' as source FROM pets
UNION
SELECT Name, Age, 'owner' as source FROM owners;

SELECT COUNT(ID) FROM pets;
SELECT COUNT(*) AS total_pets FROM pets;

-- En suma siempre tener una columna nnumerica
SELECT SUM(age) AS suma_edad_pets FROM pets;
-- Promedio de edad de mis pets
SELECT AVG(age) AS promedio_edad FROM pets;
-- Promedio de edad de mis owner
SELECT AVG(age) AS promedio_edad FROM owners;
-- Min, devuelve la edad menor de una tabla
SELECT MIN(age) AS minimo_edad FROM owners;
SELECT MIN(age) AS minimo_edad FROM pets;
-- Max, devuelve el valor mayor de una tabla (el mas alto)
SELECT MAX(age) AS maximo_edad FROM owners;
SELECT MAX(age) AS maximo_edad FROM pets;

-- Contar la cantidad de animales por tipo de animal
SELECT Animal,COUNT(*) AS total_animales FROM pets GROUP BY Animal;



-- Actividad 2. Pets (order by, group by)

-- Consulta el numero de mascotas por tipo y ordenalo de forma desc
SELECT Animal, COUNT(*) AS Numero_mascotas FROM pets GROUP BY Animal ORDER BY Numero_mascotas DESC;

/* Realiza una consulta que muestre el total de mascotas por tipo (Animal),  el promedio de edad para 
cada tipo y ordena los resultados por el total de mascotas en orden descendente. */
SELECT Animal, COUNT(*) AS numero_mascotas, AVG(age) AS promedio_edad FROM pets 
GROUP BY Animal ORDER BY numero_mascotas DESC;

/*Calcula la edad promedio de las mascotas por tipo (Animal), mostrando también el total de 
mascotas para cada tipo y ordenando el resultado por el promedio de edad en orden descendente.*/
SELECT Animal, AVG(age) AS promedio_edad, COUNT(*) AS numero_mascotas FROM pets
GROUP BY Animal ORDER BY promedio_edad DESC;

/*Realiza una consulta que muestre el total de dueños (owners) por tipo de mascota (Animal), 
agrupando y ordenando por Animal en orden ascendente.*/
SELECT p.Animal, COUNT(*) AS total_dueños_mascota FROM pets p 
INNER JOIN owners o ON p.id = o.id GROUP BY p.Animal ORDER BY p.Animal ASC;

/*Muestra el número de dueños para cada tipo de mascota, incluyendo aquellos tipos que no 
tienen dueños. Ordena los resultados alfabéticamente por Animal.*/
SELECT p.Animal, COUNT(*) AS total_dueños_mascota FROM pets p RIGHT JOIN owners o ON p.id = o.id 
GROUP BY p.Animal ORDER BY p.Animal ASC;



/********NUEVA TABLA ********/
CREATE TABLE vet_visits (
    visit_id INT AUTO_INCREMENT PRIMARY KEY,
    pet_id INT,
    visit_date DATE,
    description VARCHAR(100),
    FOREIGN KEY (pet_id) REFERENCES pets(ID)
);

INSERT INTO vet_visits (pet_id, visit_date, description)
VALUES
    (1, '2024-05-05', 'General checkup'),
    (2, '2024-04-15', 'Vaccination'),
    (3, '2024-03-30', 'Dental cleaning'),
    (2, '2024-05-01', 'Annual exam'),
    (4, '2024-05-02', 'Surgery');


SELECT * FROM vet_visits;

SELECT MAX(visit_date) AS date_recent FROM vet_visits;
SELECT MIN(visit_date) AS date_recent FROM vet_visits;

-- Contar el total de mascotas y filtrar para que solo nos muestre las que sean mayor a 1
SELECT Animal, COUNT(id) AS total_mascotas FROM pets GROUP BY Animal 
HAVING total_mascotas > 1 AND total_mascotas < 5
ORDER BY Animal ASC;

-- Promedio de edad por Animal y solo muestre aquellos que tengan un promedio mayor a 4
SELECT Animal, AVG(age) AS promedio_edad FROM pets GROUP BY Animal HAVING promedio_edad > 4;


INSERT INTO owners(Name, Pet_ID) VALUES('Aubrey  Little', 2);
INSERT INTO pets(Name, Animal) VALUES ('Goliat', 'Hamster');

-- PRACTICA
/* Calcula la edad promedio de los dueños para cada tipo de mascota, mostrando también el 
total de dueños para cada tipo y ordenando el resultado por la edad promedio en orden descendente.*/
SELECT p.Animal, AVG(o.age) AS promedio_edad, COUNT(*) AS num_dueños 
FROM pets P INNER JOIN owners o ON o.Pet_ID = p.ID
GROUP BY p.Animal ORDER BY promedio_edad DESC;

/* Muestra una lista de dueños que tienen más de una mascota, ordenando 
el resultado por la cantidad de mascotas en orden descendente. */
SELECT o.Name, COUNT(*) AS numero_mascotas FROM owners o INNER JOIN pets p ON p.ID = o.Pet_ID
GROUP BY o.Name HAVING numero_mascotas > 1 ORDER BY numero_mascotas DESC;

-- Muestra una lista de mascotas junto con la fecha de su última visita al veterinario.
SELECT p.Name, MAX(v.visit_date) AS last_visit_name FROM pets p INNER JOIN vet_visits v ON v.pet_id = p.ID
GROUP BY p.Name ORDER BY p.Name DESC;
