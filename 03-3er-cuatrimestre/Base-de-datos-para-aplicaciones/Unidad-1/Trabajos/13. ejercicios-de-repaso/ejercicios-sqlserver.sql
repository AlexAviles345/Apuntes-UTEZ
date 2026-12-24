
-- Realiza los siguientes procedimientos almacenados en MySQL y SQL Server

-- 1. Crear un procedimiento almacenado llamado TotalRentalsByFilm que acepte un parámetro de entrada film_title y 
-- que calcule el total de alquileres realizados por esa película específica. 
GO
CREATE PROCEDURE TotalRentalsByFilm
	@film_title VARCHAR(255), 
	@total_alquileres INT OUTPUT
AS
BEGIN
	SELECT @total_alquileres = COUNT(*) FROM film f 
	INNER JOIN inventory i ON f.film_id = i.film_id 
	INNER JOIN rental r ON i.inventory_id = r.inventory_id
    WHERE f.title = @film_title;
END;
GO

DECLARE @total_alquileres INT;

EXEC TotalRentalsByFilm @film_title = "ACADEMY DINOSAUR", @total_alquileres = @total_alquileres OUTPUT;
SELECT @total_alquileres;


-- 2. Crear un procedimiento llamado ListFilmsByCategory que acepte un parámetro de entrada llamado category_name 
-- y devuelva una lista de películas dependiendo de la categoria que le envies de entrada.
GO
CREATE PROCEDURE ListFilmsByCategory
	@category_name VARCHAR(25)
AS
BEGIN
	SELECT f.title FROM film f 
	INNER JOIN film_category fc ON f.film_id = fc.film_id 
	INNER JOIN category c ON fc.category_id = c.category_id WHERE c.name = @category_name;
END;
GO

EXEC ListFilmsByCategory @category_name = "Action";


-- 3. Crear un procedimiento llamado ListActorsByFilm que acepte un parámetro de entrada film_title y 
-- devuelva una lista de actores que han participado en la película específica enviada.
GO
CREATE PROCEDURE ListActorsByFilm
	@film_title VARCHAR(255)
AS
BEGIN
	SELECT a.first_name, a.last_name FROM actor a
	INNER JOIN film_actor fa ON a.actor_id = fa.actor_id
	INNER JOIN film f ON fa.film_id = f.film_id 
    WHERE f.title = @film_title;
END;
GO

EXEC ListActorsByFilm @film_title = "ACADEMY DINOSAUR";


-- 4. Crear un procedimiento almacenado llamado CalculateCustomerRevenueStatus que acepte un parámetro de entrada
-- customer_id que determine el estado de ingresos de un cliente como 'Bajo', 'Medio' o 'Alto' basado en el total
-- de ingresos generados (El estado será 'Alto' si el total de ingresos es mayor a 1000, 'Medio' si está entre 
-- 500 y 1000, y 'Bajo' en caso contrario)
GO
CREATE PROCEDURE CalculateCustomerRevenueStatus
	@customer_id SMALLINT, 
	@estado VARCHAR(10) OUTPUT,
	@ingresos DECIMAL(5,2) OUTPUT
AS
BEGIN
	SELECT @ingresos = SUM(p.amount) FROM payment p
    GROUP BY p.customer_id HAVING p.customer_id = @customer_id;
    
    IF @ingresos > 1000
		SET @estado = 'Alto';
	ELSE IF @ingresos BETWEEN 500 AND 1000
		SET @estado = 'Medio';
    ELSE
		SET @estado = 'Bajo';
END;
GO

DECLARE @estado VARCHAR(10);
DECLARE @ingresos DECIMAL(5,2);

EXEC CalculateCustomerRevenueStatus @customer_id = 1, @estado = @estado OUTPUT, @ingresos = @ingresos OUTPUT;
SELECT @estado, @ingresos;


-- 5. Crear un procedimiento llamado UpdateRentalReturnDate que acepte dos parámetros de entrada rental_id y 
-- new_return_date, este debe de actualizar la fecha de devolución del alquiler.
GO
CREATE PROCEDURE UpdateRentalReturnDate
	@rental_id INT, 
	@new_return_date DATETIME
AS
BEGIN
	UPDATE rental SET return_date = @new_return_date WHERE rental_id = @rental_id;
END;
GO

EXEC UpdateRentalReturnDate @rental_id = 100, @new_return_date = '2024/06/12 10:50:59';


-- 6. Crear un procedimiento llamado TotalRevenueByFilmCategory que acepte un parámetro de entrada category_name 
-- y devuelva el ingreso total(pagos) recadaudos de dicha categoria.
GO
CREATE PROCEDURE TotalRevenueByFilmCategory 
	@category_name VARCHAR(25), 
	@ingreso_total INT OUTPUT
AS
BEGIN
	SELECT @ingreso_total = SUM(p.amount) FROM category c 
    INNER JOIN film_category fc ON c.category_id = fc.category_id
	INNER JOIN film f ON fc.film_id = f.film_id
	INNER JOIN inventory i ON f.film_id = i.film_id
	INNER JOIN rental r ON i.inventory_id = r.inventory_id
	INNER JOIN payment p ON r.rental_id = p.rental_id 
	WHERE c.name = @category_name;
END;
GO

DECLARE @ingreso_total INT;

EXEC TotalRevenueByFilmCategory @category_name = 'Action', @ingreso_total = @ingreso_total OUTPUT;
SELECT @ingreso_total;
