# Unidad 2 — Transacciones

Una transferencia bancaria resta de una cuenta y suma en otra. Si el sistema se apaga entre los dos pasos, el dinero desaparece. Las transacciones evitan que una operación quede a medias.

## Tabla de Contenidos

1. [Qué es una transacción](#1-qué-es-una-transacción)
2. [Propiedades ACID](#2-propiedades-acid)
3. [Instrucciones](#3-instrucciones)
4. [Transacciones con control de errores](#4-transacciones-con-control-de-errores)
5. [Concurrencia y sus problemas](#5-concurrencia-y-sus-problemas)
6. [Niveles de aislamiento](#6-niveles-de-aislamiento)
7. [Bloqueos](#7-bloqueos)
8. [Preguntas de repaso](#8-preguntas-de-repaso)
9. [Para profundizar](#9-para-profundizar)

Los ejemplos usan la base Sakila con MySQL 8.0 y tablas InnoDB.

---

## 1. Qué es una transacción

Es un conjunto de instrucciones que se tratan como **una sola**: se guardan todas o ninguna.

```mermaid
flowchart LR
    A[START TRANSACTION] --> B[Restar 500 de la cuenta A]
    B --> C[Sumar 500 a la cuenta B]
    C --> D{¿Todo bien?}
    D -->|Sí| E[COMMIT: se guarda]
    D -->|No| F[ROLLBACK: todo queda como antes]
```

---

## 2. Propiedades ACID

| Propiedad | Qué garantiza | En la transferencia |
|---|---|---|
| **Atomicidad** | Todo o nada | No se resta sin sumar |
| **Consistencia** | Se respetan las reglas de la base | No se transfiere a una cuenta que no existe |
| **Aislamiento** | Una transacción no estorba a otra | Nadie ve el dinero a medio camino |
| **Durabilidad** | Lo confirmado permanece aunque falle el sistema | Después de `COMMIT`, el cambio sobrevive a un apagón |

La consistencia depende también de quien diseña la base: solo se revisan las reglas que existen, como llaves foráneas, `NOT NULL`, `UNIQUE` y `CHECK`.

---

## 3. Instrucciones

| Instrucción | Qué hace |
|---|---|
| `START TRANSACTION` | Empieza |
| `COMMIT` | Guarda los cambios |
| `ROLLBACK` | Deshace todo |
| `SAVEPOINT nombre` | Marca un punto |
| `ROLLBACK TO SAVEPOINT nombre` | Deshace hasta ese punto y la transacción sigue abierta |

```sql
START TRANSACTION;
UPDATE film SET rental_rate = 1 WHERE film_id = 1;
SAVEPOINT precio_uno;
UPDATE film SET rental_rate = 9 WHERE film_id = 2;
ROLLBACK TO SAVEPOINT precio_uno;   -- deshace solo el segundo cambio
COMMIT;                             -- guarda el primero
```

**Sin `START TRANSACTION`, cada instrucción se guarda sola.** MySQL trabaja con `autocommit` activo. Un `ROLLBACK` posterior no deshace nada.

**Las instrucciones DDL confirman solas.** `CREATE`, `ALTER`, `DROP` y `TRUNCATE` guardan lo pendiente antes de ejecutarse. Si haces un `UPDATE`, creas una tabla y después `ROLLBACK`, el `UPDATE` ya no se deshace.

**`LAST_INSERT_ID()`** devuelve el último identificador que generó **tu** sesión. No se confunde con los de otras personas.

```sql
START TRANSACTION;
INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id)
VALUES (NOW(), 1, 1, NULL, 1);

INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date)
VALUES (1, 1, LAST_INSERT_ID(), 4.00, NOW());
COMMIT;
```

---

## 4. Transacciones con control de errores

Un error **no** ejecuta `ROLLBACK` por sí solo. En la mayoría de los casos falla esa instrucción y la transacción sigue abierta con los cambios anteriores. Un script que continúa hasta `COMMIT` guarda la mitad.

Un procedimiento puede reaccionar al error:

```sql
DELIMITER //
CREATE PROCEDURE registrar_alquiler (IN p_cliente INT, IN p_inventario INT, IN p_monto DECIMAL(5,2))
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;   -- avisa del error a quien llamó
    END;

    START TRANSACTION;
    INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id)
    VALUES (NOW(), p_inventario, p_cliente, NULL, 1);

    INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date)
    VALUES (p_cliente, 1, LAST_INSERT_ID(), p_monto, NOW());
    COMMIT;
END //
DELIMITER ;
```

Con una copia que no existe, `CALL registrar_alquiler(1, 5000, 4.00)` muestra el error y no guarda ninguna fila.

En una aplicación Java se usa `con.setAutoCommit(false)`, `con.commit()` y `con.rollback()` en el `catch`.

---

## 5. Concurrencia y sus problemas

Ejecutar transacciones una después de otra es seguro, pero lento. La **concurrencia** permite varias a la vez y puede causar tres problemas:

| Problema | Qué pasa | Ejemplo |
|---|---|---|
| **Lectura sucia** | Lees un dato que otra transacción cambió y no ha confirmado | Lees 20.00, la otra hace `ROLLBACK`, y ese valor nunca existió |
| **Lectura no repetible** | Lees la **misma fila** dos veces y cambió | Primero 2.99, después 20.00 |
| **Lectura fantasma** | Repites una consulta y aparecen o desaparecen **filas** | Primero 32 alquileres, después 33 |

```mermaid
sequenceDiagram
    participant A as Sesión A
    participant D as Base de datos
    participant B as Sesión B
    B->>D: UPDATE payment SET amount = 20 (sin confirmar)
    A->>D: SELECT amount
    D-->>A: 20.00, lectura sucia
    B->>D: ROLLBACK
    Note over D: El valor real sigue siendo 2.99
```

---

## 6. Niveles de aislamiento

Cada nivel evita más problemas y permite menos trabajo simultáneo.

| Nivel | Lectura sucia | No repetible | Fantasma |
|---|---|---|---|
| `READ UNCOMMITTED` | Posible | Posible | Posible |
| `READ COMMITTED` | Evitada | Posible | Posible |
| `REPEATABLE READ` | Evitada | Evitada | Posible, según el estándar |
| `SERIALIZABLE` | Evitada | Evitada | Evitada |

**Resultado real en MySQL 8.0**, con dos sesiones al mismo tiempo:

| Nivel | Sucia | No repetible | Fantasma |
|---|---|---|---|
| `READ UNCOMMITTED` | Leyó 20.00 | 2.99 → 20.00 | 32 → 33 |
| `READ COMMITTED` | Leyó 2.99 | 2.99 → 20.00 | 32 → 33 |
| `REPEATABLE READ` | Leyó 2.99 | 2.99 → 2.99 | 32 → 32 |
| `SERIALIZABLE` | Esperó a la otra sesión | La otra sesión esperó | La otra sesión esperó |

MySQL va más allá del estándar: en `REPEATABLE READ` la transacción lee una **foto** tomada en su primera consulta, así que tampoco aparecen filas nuevas. Hay una excepción: `SELECT ... FOR UPDATE` lee los datos actuales, y ahí sí contó 33.

**Nivel predeterminado:** `REPEATABLE READ` en MySQL y `READ COMMITTED` en SQL Server y Oracle.

**Cambiar el nivel**

| Instrucción | A qué afecta |
|---|---|
| `SET TRANSACTION ISOLATION LEVEL ...` | Solo a la **siguiente** transacción |
| `SET SESSION TRANSACTION ISOLATION LEVEL ...` | A toda la sesión actual |
| `SET GLOBAL TRANSACTION ISOLATION LEVEL ...` | A las sesiones **nuevas**. Las abiertas no cambian |

- Se ejecuta **antes** de `START TRANSACTION`. Adentro marca el error 1568.
- Para una lectura sucia importa el nivel de quien **lee**. El de quien escribe no la evita ni la provoca.
- `SELECT @@transaction_isolation;` muestra el nivel actual.

**Snapshot.** SQL Server también ofrece `READ COMMITTED SNAPSHOT` y `SNAPSHOT`, que leen versiones anteriores de las filas en lugar de esperar.

---

## 7. Bloqueos

Cuando una transacción modifica una fila, la bloquea hasta terminar. Otra que quiera modificarla **espera**. Si pasa mucho tiempo, MySQL responde `Lock wait timeout exceeded` (error 1205). El límite normal es de 50 segundos.

**Interbloqueo (*deadlock*).** Dos transacciones se esperan entre sí:

| Paso | Sesión A | Sesión B |
|---|---|---|
| 1 | Bloquea la fila 1 | Bloquea la fila 2 |
| 2 | Pide la fila 2 y espera | Pide la fila 1 y espera |

MySQL lo detecta, cancela una con el error 1213 y la otra continúa. La aplicación debe repetir la cancelada.

**Para tener menos bloqueos**

- Transacciones cortas. No esperar una respuesta del usuario con una abierta.
- Modificar las tablas siempre en el mismo orden.
- Tener un índice en las columnas del `WHERE`. Sin él, `UPDATE` revisa y bloquea más filas.

---

## 8. Preguntas de repaso

<details>
<summary>1. ¿Qué propiedad ACID evita que una transferencia reste sin sumar?</summary>

La atomicidad.

</details>

<details>
<summary>2. ¿Qué diferencia hay entre lectura no repetible y fantasma?</summary>

En la no repetible cambia el **valor** de una fila que ya habías leído. En la fantasma cambia el **conjunto** de filas.

</details>

<details>
<summary>3. Ejecutas un <code>INSERT</code> y luego <code>ROLLBACK</code>, pero la fila sigue ahí. ¿Por qué?</summary>

Faltó `START TRANSACTION`. Con `autocommit`, el `INSERT` se guardó al momento. También pasa si hubo un `CREATE` o `ALTER` en medio.

</details>

<details>
<summary>4. Cambias el nivel con <code>SET GLOBAL</code> y tu sesión sigue igual. ¿Qué hacer?</summary>

Abrir una conexión nueva o usar `SET SESSION`.

</details>

<details>
<summary>5. ¿Por qué no usar siempre <code>SERIALIZABLE</code>?</summary>

Las sesiones se esperan entre sí. Con muchos usuarios, la aplicación se vuelve lenta y aparecen errores por espera.

</details>

<details>
<summary>6. ¿En qué nivel de MySQL se puede ver un dato que nunca se guardó?</summary>

En `READ UNCOMMITTED`, que permite lecturas sucias.

</details>

---

## 9. Para profundizar

- [Niveles de aislamiento en MySQL](https://dev.mysql.com/doc/refman/8.0/en/innodb-transaction-isolation-levels.html)
- [START TRANSACTION, COMMIT y ROLLBACK](https://dev.mysql.com/doc/refman/8.0/en/commit.html)
- [Instrucciones que confirman solas](https://dev.mysql.com/doc/refman/8.0/en/implicit-commit.html)
- [Interbloqueos en InnoDB](https://dev.mysql.com/doc/refman/8.0/en/innodb-deadlocks.html)
- [Niveles de aislamiento en SQL Server](https://learn.microsoft.com/es-es/sql/t-sql/statements/set-transaction-isolation-level-transact-sql)

[Volver a la materia](../README.md)
