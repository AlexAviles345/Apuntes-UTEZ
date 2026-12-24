# Examen: consultas y procedimientos

Examen individual con cuatro ejercicios sobre Sakila: una vista, dos consultas y un procedimiento.

## Objetivo y solución

| Ejercicio | Estado | Resultado |
|---|---|---|
| Vista `available_films` con el título y el número de copias en inventario | Cumple | 958 películas |
| Actor con más películas | Cumple | GINA DEGENERES |
| Ingresos generados en 2006 | Cumple | 514.18 |
| Procedimiento `ListActorsByFilm` con el título como entrada | Cumple | 10 actores en ACADEMY DINOSAUR |

La solución está en [examen.sql](examen.sql), con cada enunciado como comentario.

**Por qué el actor se agrupa por `actor_id`.** En Sakila hay dos actrices llamadas SUSAN DAVIS. Si se agrupa por nombre, se suman las películas de ambas, 54, y parecen ser la respuesta. Al agrupar por la llave primaria sale la correcta: GINA DEGENERES, con 42.

## Ejecución

Selecciona la base con `USE sakila;` y ejecuta el script. `available_films` y `ListActorsByFilm` también se crean en los [ejercicios de repaso](../../Trabajos/13.%20ejercicios-de-repaso/README.md). Si ya existen, hay que borrarlos antes.

## Revisión del examen

**Resultado:** Cumple. Los cuatro ejercicios devuelven lo que se pide.
**Comprobado con:** ejecución en MySQL 8.0.36.

### Lo que está bien

- Agrupa por llaves primarias, lo que evita mezclar a dos actores o dos películas.
- El procedimiento recibe el texto con el mismo tamaño que la columna.

### Mejoras opcionales

> **Suma todos los años y después descarta.** [examen.sql](examen.sql), líneas 24 y 25.
> **Por qué conviene cambiarlo:** `HAVING` filtra cuando ya se calculó cada año. El resultado es correcto, pero hace trabajo de más.
> **Cómo mejorarlo:**
>
> ```sql
> SELECT SUM(amount) AS ingresos_2006
> FROM payment
> WHERE payment_date >= '2006-01-01' AND payment_date < '2007-01-01';
> ```

- Mostrar también cuántas películas tiene el actor, para poder comprobar el resultado.
- Si dos actores empatan, `LIMIT 1` muestra solo uno.

## Conceptos para repasar

- [Funciones de agregación, GROUP BY y HAVING](../../Guia%20de%20estudio%20-%20Teoria.md#3-resumir-datos-funciones-de-agregación-group-by-y-having)
- [Procedimientos almacenados](../../Guia%20de%20estudio%20-%20Teoria.md#7-procedimientos-almacenados)

[Volver a la materia](../../../README.md)
