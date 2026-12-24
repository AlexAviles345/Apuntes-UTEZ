# Mascotas y dueños

Práctica de los tipos de `JOIN` y de consultas agrupadas con tres tablas pequeñas.

## Objetivo

| Requisito | Estado |
|---|---|
| Comparar `INNER`, `LEFT`, `RIGHT` y `FULL OUTER JOIN` | Cumple parcialmente |
| Agregar una columna y llenarla | Cumple |
| Contar mascotas y promediar su edad por tipo | Cumple |
| Contar dueños por tipo de mascota | No cumple |
| Promediar la edad de los dueños por tipo de mascota | Cumple |
| Listar a los dueños con más de una mascota | No cumple |
| Mostrar la última visita al veterinario | Cumple |

## Cómo funciona

```mermaid
erDiagram
    pets ||--o{ owners : "pertenece a"
    pets ||--o{ vet_visits : recibe
    pets {
        int ID PK
        varchar Name
        varchar Animal
        int age
    }
    owners {
        int ID PK
        varchar Name
        int Pet_ID FK
        int age
    }
    vet_visits {
        int visit_id PK
        int pet_id FK
        date visit_date
        varchar description
    }
```

| Consulta | Resultado |
|---|---|
| `INNER JOIN` | 4 parejas de mascota y dueño |
| `LEFT JOIN` | Las 4 y Maisie, que no tiene dueño |
| `RIGHT JOIN` | Las 4 y Veronica, que no tiene mascota |

## Ejecución

Ejecuta [mascotas.sql](mascotas.sql) en MySQL. Se detiene en la línea 50: hay que omitir esa consulta y seguir desde la 54.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las consultas sobre una tabla son correctas. Tres con dueños dan un resultado equivocado sin marcar error.
**Comprobado con:** ejecución en MySQL 8.0.36, con las consultas corregidas al lado.

### Lo que está bien

- Los comentarios explican qué hace cada función.
- `HAVING` y `ORDER BY` están bien aplicados en los conteos por tipo.

### Errores y cómo corregirlos

> **Une las tablas por columnas que no tienen relación.** [mascotas.sql](mascotas.sql), línea 117.
> **Por qué está mal:** `p.id = o.id` compara el número de la mascota con el número del dueño. La relación está en `o.Pet_ID`. El resultado se ve razonable, y por eso es difícil notarlo.
>
> | Animal | Resultado | Correcto |
> |---|---|---|
> | Cat | 2 | 2 |
> | Dog | 2 | 1 |
> | Rabbit | 1 | 1 |
>
> **Cómo mejorarlo:** `INNER JOIN owners o ON o.Pet_ID = p.ID`.

> **No incluye los tipos sin dueño.** [mascotas.sql](mascotas.sql), línea 121.
> **Por qué está mal:** además de la condición anterior, `RIGHT JOIN owners` conserva a los dueños, no a las mascotas. Y `COUNT(*)` contaría 1 para una mascota sin dueño.
> **Cómo mejorarlo:**
>
> ```sql
> SELECT p.Animal, COUNT(o.ID) AS total_dueños
> FROM pets p
> LEFT JOIN owners o ON o.Pet_ID = p.ID
> GROUP BY p.Animal
> ORDER BY p.Animal;
> ```

> **La lista de dueños con varias mascotas sale vacía.** [mascotas.sql](mascotas.sql), líneas 28 y 158.
> **Por qué está mal:** la misma persona se escribió como `Aubrey Litle` y como `Aubrey  Little`, con dos espacios. Para la base son dos personas.
> **Cómo mejorarlo:** corregir el nombre resuelve este caso. La causa es el diseño: `owners` guarda una sola mascota por fila y obliga a repetir al dueño. La llave debe estar del otro lado:
>
> ```sql
> CREATE TABLE owners (
>     id   INT AUTO_INCREMENT PRIMARY KEY,
>     name VARCHAR(20) NOT NULL
> );
> CREATE TABLE pets (
>     id       INT AUTO_INCREMENT PRIMARY KEY,
>     name     VARCHAR(20) NOT NULL,
>     owner_id INT,
>     FOREIGN KEY (owner_id) REFERENCES owners(id)
> );
> ```

> **`FULL OUTER JOIN` detiene el script.** [mascotas.sql](mascotas.sql), líneas 50 a 52.
> **Por qué está mal:** MySQL no lo tiene y responde `ERROR 1064`. Hay un comentario que lo advierte, pero la instrucción sigue activa.
> **Cómo mejorarlo:** unir un `LEFT JOIN` y un `RIGHT JOIN` con `UNION`.

### Mejoras opcionales

- La línea 165 declara el alias `P` y después usa `p`. En Linux falla.
- Guardar la fecha de nacimiento en lugar de la edad evita actualizarla cada año.

## Conceptos para repasar

- [Unir tablas con JOIN](../../Guia%20de%20estudio%20-%20Teoria.md#2-unir-tablas-con-join)

[Volver a los trabajos](../README.md)
