# Unidad 1 — Consultas avanzadas, índices, vistas, procedimientos y triggers

Guardar datos es la parte fácil. Esta guía explica cómo resumirlos, cómo encontrarlos rápido y cómo dejar parte del trabajo dentro de la propia base de datos.

## Tabla de Contenidos

1. [Antes de empezar: modelos y tipos de instrucciones](#1-antes-de-empezar-modelos-y-tipos-de-instrucciones)
2. [Unir tablas con JOIN](#2-unir-tablas-con-join)
3. [Resumir datos: funciones de agregación, GROUP BY y HAVING](#3-resumir-datos-funciones-de-agregación-group-by-y-having)
4. [Índices](#4-índices)
5. [Vistas](#5-vistas)
6. [Subconsultas](#6-subconsultas)
7. [Procedimientos almacenados](#7-procedimientos-almacenados)
8. [Triggers](#8-triggers)
9. [Diferencias entre MySQL y SQL Server](#9-diferencias-entre-mysql-y-sql-server)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Para profundizar](#11-para-profundizar)

Los ejemplos usan **Sakila**, la base de ejemplo de MySQL sobre una tienda de renta de películas. Los resultados se obtuvieron con MySQL 8.0. Se descarga de la [página oficial](https://dev.mysql.com/doc/sakila/en/).

```mermaid
erDiagram
    customer ||--o{ rental : hace
    inventory ||--o{ rental : "se renta en"
    film ||--o{ inventory : "tiene copias en"
    rental ||--o{ payment : genera
    customer ||--o{ payment : paga
    film ||--o{ film_category : ""
    category ||--o{ film_category : ""
    film ||--o{ film_actor : ""
    actor ||--o{ film_actor : ""
```

`film` es el título y `inventory` cada copia física. Una película puede tener varias copias, o ninguna.

---

## 1. Antes de empezar: modelos y tipos de instrucciones

**Dato** es un hecho sin contexto, como `2.99`. **Información** es el dato procesado: «la renta de esa película cuesta 2.99».

| Modelo | Qué describe | Ejemplo |
|---|---|---|
| Lógico | Entidades y relaciones, sin pensar en un programa | «Un alumno asiste a varios cursos» |
| Físico | Tablas, tipos, llaves primarias y foráneas en un SGBD concreto | `alumno_dni INT` |

Un **SGBD** es el programa que administra la base: MySQL, SQL Server, Oracle.

| Grupo | Para qué sirve | Instrucciones |
|---|---|---|
| DDL | Definir la estructura | `CREATE`, `ALTER`, `DROP`, `RENAME`, `TRUNCATE` |
| DML | Trabajar con las filas | `INSERT`, `UPDATE`, `DELETE`, `SELECT` |
| DCL | Dar y quitar permisos | `GRANT`, `REVOKE` |
| TCL | Controlar transacciones | `COMMIT`, `ROLLBACK`, `SAVEPOINT` |

El modelado y la normalización están en [Base de datos](../../../02-2do-cuatrimestre/Base-de-datos/README.md).

---

## 2. Unir tablas con JOIN

`JOIN` combina filas de dos tablas que comparten un valor. Con dueños y mascotas:

| owners | Pet_ID | | pets | ID |
|---|---|---|---|---|
| Aubrey | 1 | | Dr. Harris | 1 |
| Magnus | 2 | | Moon | 2 |
| Veronica | `NULL` | | Maisie | 5 |

| Tipo | Qué devuelve | Con esas tablas |
|---|---|---|
| `INNER JOIN` | Solo las coincidencias | Aubrey y Magnus |
| `LEFT JOIN` | Todo lo de la izquierda, coincida o no | Aubrey, Magnus y Veronica |
| `RIGHT JOIN` | Todo lo de la derecha | Aubrey, Magnus y Maisie sin dueño |
| `FULL OUTER JOIN` | Todo lo de ambas | Los cuatro |

```sql
SELECT p.Name AS mascota, o.Name AS dueño
FROM pets p
INNER JOIN owners o ON o.Pet_ID = p.ID;
```

- La condición une la **llave foránea con la primaria**: `o.Pet_ID = p.ID`. Escribir `o.ID = p.ID` también da filas, pero compara dos números que no tienen relación.
- MySQL no tiene `FULL OUTER JOIN`. Se consigue con un `LEFT JOIN`, `UNION` y un `RIGHT JOIN`.
- `JOIN` agrega columnas y `UNION` agrega filas. `UNION` quita repetidos y `UNION ALL` los conserva.

**Contar lo que no tiene coincidencia.** Con `LEFT JOIN`, `COUNT(*)` cuenta 1 aunque no haya dueño, porque la fila existe. `COUNT(o.ID)` cuenta 0, porque no cuenta los `NULL`.

---

## 3. Resumir datos: funciones de agregación, GROUP BY y HAVING

| Función | Qué hace |
|---|---|
| `COUNT(*)` | Cuenta filas |
| `COUNT(columna)` | Cuenta las que no son `NULL` |
| `COUNT(DISTINCT columna)` | Cuenta valores distintos |
| `SUM`, `AVG` | Suma y promedio. Ignoran los `NULL` |
| `MIN`, `MAX` | El menor y el mayor. También sirven con fechas y texto |

`GROUP BY` calcula un resultado **por cada grupo**:

```sql
SELECT customer_id, COUNT(*) AS alquileres
FROM rental
WHERE rental_date >= '2005-07-01'
GROUP BY customer_id
HAVING alquileres > 30
ORDER BY alquileres DESC;
```

| Cláusula | Cuándo actúa | Qué filtra |
|---|---|---|
| `WHERE` | Antes de agrupar | Filas |
| `HAVING` | Después de agrupar | Grupos, con `SUM`, `COUNT` y las demás |

Si una condición se puede escribir en `WHERE`, va ahí: la base agrupa menos filas.

**Orden en que se ejecuta una consulta**

```mermaid
flowchart LR
    F[FROM y JOIN] --> W[WHERE] --> G[GROUP BY] --> H[HAVING] --> S[SELECT] --> O[ORDER BY] --> L[LIMIT]
```

**Errores frecuentes**

- **Agrupar por nombre.** Dos personas pueden llamarse igual. En Sakila hay dos actrices SUSAN DAVIS: agrupando por nombre parecen una sola con 54 películas, y sale como la más activa. Se agrupa por la llave primaria.
- **Agrupar por una columna de más.** `GROUP BY cliente, fecha` da un grupo por cada fecha, no por cliente.
- **Fechas con hora.** `rental_date > '2005-05-26'` incluye el día 26, porque compara con las 00:00. Para excluirlo: `rental_date >= '2005-05-27'`.

---

## 4. Índices

Un índice es una estructura aparte, ordenada, que apunta a las filas. Funciona como el índice de un libro: evita leer todas las páginas.

```sql
CREATE INDEX idx_film_title ON film (title);                          -- simple
CREATE INDEX idx_payment_customer_date ON payment (customer_id, payment_date);  -- compuesto
SHOW INDEX FROM payment;
DROP INDEX idx_film_title ON film;
```

**Comprobar si se usa.** `EXPLAIN` muestra el plan sin ejecutar la consulta:

| Consulta | Índice | `type` | Filas que revisa |
|---|---|---|---|
| `WHERE title = 'ACADEMY DINOSAUR'` | Ninguno | `ALL` | 1000 |
| `WHERE title = 'ACADEMY DINOSAUR'` | `(title)` | `ref` | 1 |
| `WHERE customer_id = 5 AND payment_date >= '2005-08-01'` | Solo `customer_id` | `ref` | 38 |
| `WHERE customer_id = 5 AND payment_date >= '2005-08-01'` | `(customer_id, payment_date)` | `range` | 14 |

`ALL` significa que lee la tabla completa. Sakila ya trae un índice en `title`. Para ver el primer caso se escribe `FROM film IGNORE INDEX (idx_title)`.

**Cuándo un índice no sirve**

| Caso | Por qué |
|---|---|
| Índice `(customer_id, payment_date)` y filtro solo por fecha | El orden importa. Se aprovecha desde la primera columna |
| `LIKE '%DINO%'` | No se conoce el inicio. `LIKE 'DINO%'` sí lo aprovecha |
| `WHERE DATE(payment_date) = '2005-08-01'` | La función oculta la columna. Es mejor un rango: `>= '2005-08-01' AND < '2005-08-02'` |
| Tablas muy pequeñas | Leerlas completas es igual de rápido |

**Tipos**

| Tipo | Descripción |
|---|---|
| Agrupado (*clustered*) | Las filas se guardan ordenadas por él. Solo puede haber uno. En MySQL es la llave primaria |
| No agrupado | Estructura separada que apunta a la fila. Puede haber varios |
| Único | Además impide valores repetidos |

**Costo.** Cada índice ocupa espacio y se actualiza en cada `INSERT`, `UPDATE` y `DELETE`. Conviene en columnas que se usan para filtrar, unir u ordenar.

---

## 5. Vistas

Una vista es una consulta guardada con nombre. Se usa como tabla, pero **no guarda datos**: cada vez que se consulta, ejecuta su `SELECT`.

```sql
CREATE OR REPLACE VIEW ingresos_por_cliente AS
SELECT c.customer_id, c.first_name, c.last_name, SUM(p.amount) AS total
FROM customer c
INNER JOIN payment p ON p.customer_id = c.customer_id
GROUP BY c.customer_id;

SELECT * FROM ingresos_por_cliente WHERE total > 200;
```

| Beneficio | Ejemplo |
|---|---|
| Simplifica | Una consulta larga queda en `SELECT * FROM vista` |
| Protege | Se da permiso sobre la vista y no sobre la tabla con datos privados |
| Centraliza | Si cambia el cálculo, se corrige en un solo lugar |

**Modificar datos desde una vista.** Se puede si cada fila viene de una sola fila de la tabla. Con `GROUP BY`, `DISTINCT` o funciones de agregación no: MySQL responde `The target table ... is not updatable`.

`WITH CHECK OPTION` impide que un cambio deje la fila fuera de la vista:

```sql
CREATE VIEW clientes_activos AS
SELECT customer_id, store_id, first_name, last_name, address_id, active
FROM customer WHERE active = 1
WITH CHECK OPTION;

UPDATE clientes_activos SET active = 0 WHERE customer_id = 1;
-- ERROR 1369: CHECK OPTION failed 'sakila.clientes_activos'
```

SQL Server puede guardar el resultado en una **vista indexada**. MySQL no tiene esa opción.

---

## 6. Subconsultas

Es una consulta dentro de otra.

| Dónde | Para qué | Ejemplo |
|---|---|---|
| `SELECT` | Calcular un valor por fila | Alquileres de cada cliente |
| `FROM` | Usar un resultado como tabla. Necesita alias | Agrupar y después filtrar |
| `WHERE` | Filtrar con el resultado de otra consulta | Películas más largas que el promedio |
| `HAVING` | Comparar grupos | Clasificaciones con duración mayor al promedio |

```sql
-- Películas más largas que el promedio: 489 de 1000
SELECT title, length
FROM film
WHERE length > (SELECT AVG(length) FROM film);

-- Clientes que no rentaron en 2006
SELECT first_name, last_name
FROM customer c
WHERE NOT EXISTS (
    SELECT 1 FROM rental r
    WHERE r.customer_id = c.customer_id AND r.rental_date >= '2006-01-01'
);
```

La segunda es **correlacionada**: usa una columna de la consulta de afuera.

**Cuidado con `NOT IN`.** Si la subconsulta devuelve un `NULL`, el resultado queda vacío, porque `1 NOT IN (2, NULL)` no es verdadero ni falso. `NOT EXISTS` no tiene ese problema.

**¿Subconsulta o `JOIN`?** Si necesitas columnas de ambas tablas, `JOIN`. Si solo quieres saber si existe algo, `EXISTS`: no repite filas.

---

## 7. Procedimientos almacenados

Son instrucciones SQL guardadas en la base con un nombre. Se ejecutan con `CALL`.

```sql
DELIMITER //
CREATE PROCEDURE total_ventas_cliente (IN p_cliente INT, OUT p_total DECIMAL(10,2))
BEGIN
    SELECT SUM(amount) INTO p_total
    FROM payment
    WHERE customer_id = p_cliente;
END //
DELIMITER ;

CALL total_ventas_cliente(1, @total);
SELECT @total;   -- 118.68
```

`DELIMITER` cambia el símbolo que termina una instrucción. Sin eso, el cliente cortaría el procedimiento en el primer `;`. Es una orden del cliente, no de MySQL.

| Parámetro | Dirección | Uso |
|---|---|---|
| `IN` | Entra. Es el valor por defecto | Un dato para buscar |
| `OUT` | Sale | Un resultado |
| `INOUT` | Entra y sale modificado | Un valor que se transforma |

```sql
CREATE PROCEDURE precio_con_descuento (INOUT precio DECIMAL(10,2), IN porcentaje INT)
    SET precio = precio - precio * porcentaje / 100;

SET @precio = 200;
CALL precio_con_descuento(@precio, 15);
SELECT @precio;   -- 170.00
```

**Condiciones**

```sql
IF total >= 30 THEN
    SET estado = 'VIP';
ELSEIF total >= 15 THEN
    SET estado = 'Frecuente';
ELSE
    SET estado = 'Regular';
END IF;
```

**`estado` y `@estado` son variables distintas.** La primera es el parámetro. La segunda pertenece a la sesión y existe fuera del procedimiento. Confundirlas no marca error: el parámetro sale en `NULL`.

| Ventajas | Desventajas |
|---|---|
| Menos viajes entre la aplicación y la base | Son difíciles de depurar |
| La misma regla para todas las aplicaciones | La lógica queda repartida entre dos lugares |
| Se da permiso para ejecutar, sin abrir las tablas | Cambian de un gestor a otro |

**Recomendaciones**

- Nombrar los parámetros con un prefijo, como `p_cliente`. Si se llaman igual que una columna, MySQL usa el parámetro y `WHERE customer_id = customer_id` deja pasar todas las filas.
- Elegir un tipo donde quepa el resultado. `DECIMAL(5,2)` llega a 999.99 e `INT` pierde los centavos.
- Usar `INT` y no `YEAR` para recibir un año. En MySQL 8.0.36, comparar una columna `YEAR` con un parámetro `YEAR` no encontró ninguna fila.
- Empezar el script con `DROP PROCEDURE IF EXISTS`. Los nombres no distinguen mayúsculas.

---

## 8. Triggers

Un trigger, o disparador, se ejecuta solo cuando cambia una tabla.

```sql
DELIMITER //
CREATE TRIGGER after_rental_update
AFTER UPDATE ON rental
FOR EACH ROW
BEGIN
    INSERT INTO rental_audit (rental_id, old_customer_id, new_customer_id, action, action_date)
    VALUES (NEW.rental_id, OLD.customer_id, NEW.customer_id, 'UPDATE', NOW());
END //
DELIMITER ;
```

| Evento | `OLD` | `NEW` |
|---|---|---|
| `INSERT` | No existe | Fila nueva |
| `UPDATE` | Antes del cambio | Después del cambio |
| `DELETE` | Fila borrada | No existe |

| Momento | Para qué |
|---|---|
| `BEFORE` | Validar o cambiar los valores antes de guardarlos |
| `AFTER` | Registrar lo que ocurrió, como en una auditoría |

**Validar con un trigger**

```sql
CREATE TRIGGER validar_pago BEFORE INSERT ON payment
FOR EACH ROW
BEGIN
    IF NEW.amount < 0 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El pago no puede ser negativo';
    END IF;
END
```

`SIGNAL` provoca un error y la fila no se guarda. Para una regla tan simple, desde MySQL 8.0.16 también sirve `CHECK (amount >= 0)`.

**Tipos.** Los de DML responden a `INSERT`, `UPDATE` y `DELETE`. Los de DDL responden a `CREATE`, `ALTER` y `DROP`, y existen en SQL Server pero no en MySQL.

**El riesgo: no se ven.** Sakila trae un trigger que pone `NOW()` en `rental_date` al insertar. Si insertas un alquiler con otra fecha, se guarda la de hoy y no hay ningún aviso. Antes de buscar un error raro conviene ejecutar `SHOW TRIGGERS`.

---

## 9. Diferencias entre MySQL y SQL Server

| Tema | MySQL | SQL Server |
|---|---|---|
| Primeras filas | `LIMIT 10` | `TOP 10` |
| Separar instrucciones | `DELIMITER //` | `GO` |
| Parámetros | `IN id INT, OUT total INT` | `@id INT, @total INT OUTPUT` |
| Guardar un resultado | `SELECT COUNT(*) INTO total` | `SELECT @total = COUNT(*)` |
| Ejecutar | `CALL proc(1, @total)` | `EXEC proc 1, @total = @total OUTPUT` |
| Condición | `IF ... THEN ... END IF;` | `IF ... ELSE ...`, con `BEGIN` y `END` si hay varias instrucciones |
| Fecha actual | `NOW()` | `GETDATE()` |
| Solo la fecha | `DATE(columna)` | `CAST(columna AS DATE)` |
| Días entre dos fechas | `DATEDIFF(fin, inicio)` | `DATEDIFF(DAY, inicio, fin)` |
| Ver índices | `SHOW INDEX FROM tabla` | `EXEC sp_helpindex 'tabla'` |
| Texto | `'texto'` o `"texto"` | Solo `'texto'` |

Dos diferencias causan errores difíciles de ver:

- **`DATEDIFF` tiene las fechas al revés.** Al copiar una consulta de un gestor a otro, los días salen negativos.
- **En SQL Server, `SELECT total = COUNT(*)` crea un alias.** Para asignar hace falta la arroba: `SELECT @total = COUNT(*)`.

---

## 10. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre <code>WHERE</code> y <code>HAVING</code>?</summary>

`WHERE` filtra filas antes de agrupar. `HAVING` filtra grupos después, y puede usar `SUM` o `COUNT`.

</details>

<details>
<summary>2. Tienes un índice en <code>(customer_id, payment_date)</code>. ¿Ayuda a buscar solo por fecha?</summary>

No. Está ordenado primero por cliente. Haría falta otro índice que empiece por la fecha.

</details>

<details>
<summary>3. ¿Por qué no se crea un índice en cada columna?</summary>

Ocupan espacio y cada cambio en la tabla debe actualizarlos todos.

</details>

<details>
<summary>4. ¿Una vista hace más rápida una consulta?</summary>

No por sí sola. Ejecuta la misma consulta cada vez. Lo que mejora es la claridad y el control de acceso.

</details>

<details>
<summary>5. Un procedimiento devuelve <code>NULL</code> en un parámetro <code>OUT</code>. ¿Qué revisas?</summary>

- Que se asigne `parametro` y no `@parametro`.
- Que se asigne en todos los caminos del `IF`.
- Que la consulta encuentre filas: `SUM` sin filas da `NULL`.

</details>

<details>
<summary>6. ¿Cuándo usar <code>BEFORE</code> y cuándo <code>AFTER</code>?</summary>

`BEFORE` para validar o cambiar el valor. `AFTER` para registrar algo que ya ocurrió.

</details>

<details>
<summary>7. Escribe una consulta con las películas que tienen al menos una copia disponible.</summary>

Una copia está disponible si no tiene un alquiler sin devolver:

```sql
SELECT DISTINCT f.title
FROM film f
INNER JOIN inventory i ON i.film_id = f.film_id
WHERE NOT EXISTS (
    SELECT 1 FROM rental r
    WHERE r.inventory_id = i.inventory_id AND r.return_date IS NULL
);
```

Son 958 películas, con 4398 copias.

</details>

---

## 11. Para profundizar

- [Base de datos Sakila](https://dev.mysql.com/doc/sakila/en/)
- [Cómo usa MySQL los índices](https://dev.mysql.com/doc/refman/8.0/en/mysql-indexes.html)
- [Leer el resultado de EXPLAIN](https://dev.mysql.com/doc/refman/8.0/en/explain-output.html)
- [Procedimientos almacenados en MySQL](https://dev.mysql.com/doc/refman/8.0/en/create-procedure.html)
- [Triggers en MySQL](https://dev.mysql.com/doc/refman/8.0/en/triggers.html)
- [CREATE PROCEDURE en SQL Server](https://learn.microsoft.com/es-es/sql/t-sql/statements/create-procedure-transact-sql)

[Volver a la materia](../README.md)
