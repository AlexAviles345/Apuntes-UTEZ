# Unidad 3 — SQL

SQL es el lenguaje con el que se crean las tablas, se llenan y se consultan. Los ejemplos usan Oracle Database, con notas donde MySQL cambia.

## Tabla de Contenidos

1. [Qué es SQL y cómo se divide](#1-qué-es-sql-y-cómo-se-divide)
2. [Tipos de dato en Oracle](#2-tipos-de-dato-en-oracle)
3. [Crear y modificar tablas](#3-crear-y-modificar-tablas)
4. [Insertar, actualizar y borrar](#4-insertar-actualizar-y-borrar)
5. [Fechas](#5-fechas)
6. [NULL](#6-null)
7. [Transacciones](#7-transacciones)
8. [Consultas con SELECT](#8-consultas-con-select)
9. [Funciones de agregación, GROUP BY y HAVING](#9-funciones-de-agregación-group-by-y-having)
10. [JOIN](#10-join)
11. [Álgebra relacional](#11-álgebra-relacional)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Ejercicios resueltos](#13-ejercicios-resueltos)
14. [Preguntas tipo examen resueltas](#14-preguntas-tipo-examen-resueltas)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Qué es SQL y cómo se divide

**SQL** (*Structured Query Language*) es declarativo: se describe el resultado y el SGBD decide cómo obtenerlo.

| Grupo | Para qué sirve | Sentencias |
|---|---|---|
| **DDL**, definición | Crear y cambiar la estructura | `CREATE`, `ALTER`, `DROP`, `TRUNCATE` |
| **DML**, manipulación | Cambiar los datos | `INSERT`, `UPDATE`, `DELETE` |
| **DQL**, consulta | Leer los datos | `SELECT` |
| **TCL**, transacciones | Confirmar o deshacer cambios | `COMMIT`, `ROLLBACK`, `SAVEPOINT` |
| **DCL**, control | Dar y quitar permisos | `GRANT`, `REVOKE` |

Algunos libros incluyen `SELECT` dentro de DML. Las dos clasificaciones son válidas.

- Una **sentencia** es la instrucción completa y termina en `;`.
- Una **cláusula** es una parte de la sentencia, como `FROM` o `WHERE`.

## 2. Tipos de dato en Oracle

| Tipo | Guarda | Ejemplo |
|---|---|---|
| `VARCHAR2(n)` | Texto de hasta `n`, ocupa solo lo usado | Nombre, correo |
| `CHAR(n)` | Texto de tamaño fijo, completa con espacios | Sexo, código de país |
| `NUMBER(p,s)` | Número con `p` dígitos en total y `s` decimales | Precio |
| `INTEGER` | Número entero | Identificador |
| `DATE` | Fecha **y hora**, hasta segundos | Fecha de pedido |
| `TIMESTAMP` | Fecha y hora con fracciones de segundo | Bitácora |

Límites de `NUMBER`:

| Definición | Mínimo y máximo | Qué pasa con otros valores |
|---|---|---|
| `NUMBER(2)` | -99 a 99 | `9.9` se redondea a `10`; `100` da error |
| `NUMBER(3,2)` | -9.99 a 9.99 | `10` da error: solo queda un dígito entero |
| `NUMBER(7,2)` | -99999.99 a 99999.99 | `5.555` se redondea a `5.56` |

> Un teléfono, un código postal o una matrícula se guardan como texto. No se suman, y un tipo numérico les quita el cero inicial: `07715246890` se convierte en `7715246890`.

En MySQL se usan `VARCHAR` y `DECIMAL`, y `DATE` no guarda la hora: para eso existe `DATETIME`.

## 3. Crear y modificar tablas

Estas tablas se usan en los ejemplos de toda la guía:

```sql
CREATE TABLE departamento (
    id_departamento NUMBER(3) CONSTRAINT departamento_pk PRIMARY KEY,
    nombre          VARCHAR2(30) NOT NULL CONSTRAINT departamento_nombre_uk UNIQUE
);

CREATE TABLE empleado (
    id_empleado     NUMBER(5) CONSTRAINT empleado_pk PRIMARY KEY,
    nombre          VARCHAR2(30) NOT NULL,
    apellido        VARCHAR2(30) NOT NULL,
    sueldo          NUMBER(8,2) NOT NULL CONSTRAINT empleado_sueldo_ck CHECK (sueldo > 0),
    id_departamento NUMBER(3),
    id_supervisor   NUMBER(5),
    CONSTRAINT empleado_departamento_fk FOREIGN KEY (id_departamento)
        REFERENCES departamento (id_departamento),
    CONSTRAINT empleado_supervisor_fk FOREIGN KEY (id_supervisor)
        REFERENCES empleado (id_empleado)
);

CREATE TABLE proyecto (
    id_proyecto     NUMBER(5) CONSTRAINT proyecto_pk PRIMARY KEY,
    nombre_proyecto VARCHAR2(40) NOT NULL,
    id_departamento NUMBER(3) NOT NULL,
    CONSTRAINT proyecto_departamento_fk FOREIGN KEY (id_departamento)
        REFERENCES departamento (id_departamento)
);

CREATE TABLE asignacion (
    id_empleado     NUMBER(5),
    id_proyecto     NUMBER(5),
    horas_semanales NUMBER(2) NOT NULL,
    CONSTRAINT asignacion_pk PRIMARY KEY (id_empleado, id_proyecto),
    CONSTRAINT asignacion_empleado_fk FOREIGN KEY (id_empleado)
        REFERENCES empleado (id_empleado),
    CONSTRAINT asignacion_proyecto_fk FOREIGN KEY (id_proyecto)
        REFERENCES proyecto (id_proyecto)
);
```

### Restricciones

| Restricción | Qué exige | Error en Oracle si se incumple |
|---|---|---|
| `PRIMARY KEY` | Único y con valor | ORA-00001 u ORA-01400 |
| `FOREIGN KEY` | El valor existe en la otra tabla | ORA-02291 al insertar, ORA-02292 al borrar |
| `UNIQUE` | No se repite | ORA-00001 |
| `NOT NULL` | Tiene valor | ORA-01400 |
| `CHECK` | Cumple una condición | ORA-02290 |

Conviene nombrarlas. El mensaje «restricción `EMPLEADO_SUELDO_CK` violada» se entiende mejor que «`SYS_C008321` violada».

### ALTER y DROP

```sql
ALTER TABLE empleado ADD correo VARCHAR2(60);
ALTER TABLE empleado MODIFY correo VARCHAR2(80);
ALTER TABLE empleado ADD CONSTRAINT empleado_correo_uk UNIQUE (correo);
ALTER TABLE empleado DROP COLUMN correo;
```

| Sentencia | Qué borra | ¿Se puede deshacer? |
|---|---|---|
| `DELETE FROM t WHERE ...` | Las filas que cumplen la condición | Sí, con `ROLLBACK` |
| `TRUNCATE TABLE t` | Todas las filas | No |
| `DROP TABLE t` | Las filas y la tabla | No con `ROLLBACK` |

`DROP TABLE t CASCADE CONSTRAINTS` también elimina las claves foráneas que apuntan a esa tabla. Si la tabla no existe, da ORA-00942, algo normal la primera vez que se ejecuta un script.

Dos tablas que se señalan entre sí no se pueden crear completas de una vez. Primero se crean y luego se agrega una de las claves foráneas con `ALTER TABLE`.

## 4. Insertar, actualizar y borrar

```sql
INSERT INTO departamento (id_departamento, nombre) VALUES (10, 'Sistemas');
INSERT INTO departamento (id_departamento, nombre) VALUES (20, 'Ventas');
INSERT INTO departamento (id_departamento, nombre) VALUES (30, 'Compras');

INSERT INTO empleado VALUES (1, 'Ana',  'Ruiz', 18000, 10,   NULL);
INSERT INTO empleado VALUES (2, 'Luis', 'Mora', 12000, 10,   1);
INSERT INTO empleado VALUES (3, 'Eva',  'Soto', 9500,  20,   1);
INSERT INTO empleado VALUES (4, 'Joel', 'Luna', 15000, 20,   3);
INSERT INTO empleado VALUES (5, 'Sara', 'Paz',  8000,  NULL, 1);

INSERT INTO proyecto VALUES (100, 'Portal web', 10);
INSERT INTO proyecto VALUES (200, 'Software de ventas', 20);
INSERT INTO proyecto VALUES (300, 'Auditoria', 30);

INSERT INTO asignacion VALUES (1, 100, 20);
INSERT INTO asignacion VALUES (2, 100, 30);
INSERT INTO asignacion VALUES (2, 200, 10);
INSERT INTO asignacion VALUES (3, 200, 25);

COMMIT;
```

- El orden importa: primero la tabla señalada, después la que la señala.
- Indicar las columnas, como en `departamento`, es más seguro. El `INSERT` sigue funcionando si se agrega una columna opcional.
- Los números van sin comillas. Con comillas, Oracle los convierte, pero un texto como `'10a'` falla.
- `COMMIT` confirma los datos. Sin él, el `ROLLBACK` del siguiente ejemplo también borraría estas filas.

```sql
UPDATE empleado SET sueldo = sueldo * 1.05 WHERE id_departamento = 20;
DELETE FROM asignacion WHERE id_empleado = 3 AND id_proyecto = 200;
ROLLBACK;
```

> Sin `WHERE`, `UPDATE` y `DELETE` afectan **todas** las filas. Antes de ejecutarlos, prueba la misma condición con `SELECT`.

## 5. Fechas

En Oracle, `DATE` siempre incluye la hora. Así se escribe y se lee una fecha:

| Necesidad | Expresión |
|---|---|
| Fecha fija | `DATE '2024-05-03'` |
| Texto a fecha | `TO_DATE('03/05/2024 16:30', 'DD/MM/YYYY HH24:MI')` |
| Fecha a texto | `TO_CHAR(fecha, 'DD/MM/YYYY HH24:MI')` |
| Ahora | `SYSDATE` |
| Hoy, a las 00:00 | `TRUNC(SYSDATE)` |

Tres errores frecuentes:

**1. Depender del formato de la sesión.** `'10/MAR/2004'` funciona en una computadora con idioma español y falla en otra que espera `10-MAR-04`. `DATE '2004-03-10'` funciona en todas.

**2. Usar `TO_DATE` con algo que ya es fecha.** En `TO_DATE(SYSDATE, 'DD-MM-YYYY')`, Oracle primero convierte `SYSDATE` a texto con el formato de la sesión, por ejemplo `12-MAR-24`, y luego lee ese texto con `YYYY`. El resultado es el **año 24**, no 2024. Para quitar la hora se usa `TRUNC(SYSDATE)`.

**3. Buscar un día con `=`.** Si la columna guarda la hora, `fecha = DATE '2024-05-03'` solo encuentra las 00:00. Se usa un rango:

```text
WHERE fecha >= DATE '2024-05-03'
  AND fecha <  DATE '2024-05-04'
```

## 6. NULL

`NULL` significa «sin valor». No es cero ni un espacio, y nada es igual a `NULL`, ni siquiera otro `NULL`.

| Condición | Resultado |
|---|---|
| `columna = NULL` | Nunca se cumple |
| `columna <> NULL` | Nunca se cumple |
| `columna IS NULL` | Encuentra las filas sin valor |
| `columna IS NOT NULL` | Encuentra las filas con valor |

```sql
SELECT nombre FROM empleado WHERE id_departamento IS NULL;
```

| NOMBRE |
|---|
| Sara |

- Una operación con `NULL` da `NULL`: `100 + NULL` es `NULL`. `NVL(columna, 0)` lo reemplaza por cero.
- En Oracle, un texto vacío `''` se guarda como `NULL`. En MySQL son distintos.
- `id_departamento <> 10` tampoco devuelve a quienes no tienen departamento. Hay que agregar `OR id_departamento IS NULL`.

## 7. Transacciones

Una **transacción** es un grupo de cambios que se aplican todos o ninguno. En una transferencia, restar de una cuenta y sumar en la otra deben ocurrir juntos.

| Propiedad ACID | Qué garantiza |
|---|---|
| **Atomicidad** | Todo o nada |
| **Consistencia** | Las restricciones se cumplen al terminar |
| **Aislamiento** | Los demás usuarios no ven cambios sin confirmar |
| **Durabilidad** | Lo confirmado permanece aunque se apague el servidor |

| Sentencia | Efecto |
|---|---|
| `COMMIT` | Confirma todos los cambios |
| `ROLLBACK` | Deshace hasta el último `COMMIT` |
| `SAVEPOINT nombre` | Marca un punto intermedio |
| `ROLLBACK TO nombre` | Deshace solo hasta esa marca |

```sql
COMMIT;
INSERT INTO departamento VALUES (40, 'Almacen');
SAVEPOINT con_almacen;
INSERT INTO departamento VALUES (50, 'Legal');
ROLLBACK TO con_almacen;
SELECT nombre FROM departamento WHERE id_departamento >= 40;
ROLLBACK;
```

El `SELECT` devuelve solo `Almacen`: la inserción de `Legal` se deshizo. El último `ROLLBACK` también quita `Almacen`.

```mermaid
flowchart LR
    A[Primer INSERT, UPDATE o DELETE] --> B[Transacción abierta]
    B --> C[SAVEPOINT]
    C --> B
    B -->|COMMIT| D[Cambios guardados]
    B -->|ROLLBACK| E[Cambios deshechos]
    B -->|CREATE, ALTER o DROP| D
```

- En Oracle, cualquier sentencia DDL hace un `COMMIT` automático. Un `CREATE TABLE` a mitad del trabajo confirma lo anterior.
- Algunas herramientas web y MySQL confirman cada sentencia por separado. En ese modo, `ROLLBACK` no deshace nada.

## 8. Consultas con SELECT

```text
SELECT   columnas
FROM     tablas
WHERE    condición sobre filas
GROUP BY columnas para agrupar
HAVING   condición sobre grupos
ORDER BY columnas para ordenar
```

Se escribe en ese orden, pero se evalúa en otro: `FROM`, `WHERE`, `GROUP BY`, `HAVING`, `SELECT` y `ORDER BY`. Por eso un alias creado en `SELECT` se puede usar en `ORDER BY`, pero no en `WHERE`.

### Condiciones

| Operador | Significado | Ejemplo |
|---|---|---|
| `=`, `<>`, `<`, `<=`, `>`, `>=` | Comparación | `sueldo >= 10000` |
| `BETWEEN a AND b` | Rango, incluye los extremos | `sueldo BETWEEN 9000 AND 12000` |
| `IN (...)` | Está en la lista | `id_departamento IN (10, 20)` |
| `LIKE` | Patrón de texto | `apellido LIKE 'S%'` |
| `AND`, `OR`, `NOT` | Combinan condiciones | `NOT sueldo > 10000` |

En `LIKE`, `%` representa cualquier cantidad de caracteres, incluso ninguno, y `_` exactamente uno. `'_o__'` encuentra «José» y «Joel»: cuatro letras, con «o» en la segunda posición. Oracle distingue mayúsculas; para ignorarlas se usa `UPPER(apellido) LIKE 'S%'`.

`AND` se evalúa antes que `OR`. Usa paréntesis si combinas los dos:

```sql
SELECT nombre, sueldo
FROM empleado
WHERE (id_departamento = 10 OR id_departamento = 20)
  AND sueldo > 10000
ORDER BY sueldo DESC;
```

| NOMBRE | SUELDO |
|---|---|
| Ana | 18000 |
| Joel | 15000 |
| Luis | 12000 |

Sin los paréntesis, la condición del sueldo solo se aplicaría al departamento 20.

### Alias, DISTINCT y límite de filas

```sql
SELECT nombre || ' ' || apellido AS "Nombre completo",
       ROUND(sueldo / 30, 2) AS por_dia
FROM empleado
ORDER BY sueldo DESC
FETCH FIRST 2 ROWS ONLY;

SELECT DISTINCT id_departamento FROM empleado WHERE id_departamento IS NOT NULL;
```

- `||` une textos en Oracle. En MySQL se usa `CONCAT(nombre, ' ', apellido)`.
- Las comillas dobles permiten espacios en un alias. Las simples son para valores de texto.
- `DISTINCT` quita filas repetidas del resultado completo, no de una sola columna.
- En Oracle, el alias de una tabla se escribe sin `AS`: `FROM empleado e`.

## 9. Funciones de agregación, GROUP BY y HAVING

| Función | Devuelve |
|---|---|
| `COUNT(*)` | Número de filas |
| `COUNT(columna)` | Filas donde la columna tiene valor |
| `SUM`, `AVG` | Suma y promedio, sin contar los `NULL` |
| `MIN`, `MAX` | Menor y mayor |
| `STDDEV`, `VARIANCE` | Desviación estándar y varianza |

`GROUP BY` junta las filas con el mismo valor y calcula un resultado por grupo:

```sql
SELECT id_departamento, COUNT(*) AS empleados, SUM(sueldo) AS nomina
FROM empleado
GROUP BY id_departamento
ORDER BY id_departamento;
```

| ID_DEPARTAMENTO | EMPLEADOS | NOMINA |
|---|---|---|
| 10 | 2 | 30000 |
| 20 | 2 | 24500 |
| *(null)* | 1 | 8000 |

**Regla principal:** toda columna del `SELECT` que no esté dentro de una función de agregación debe aparecer en `GROUP BY`. Si falta, Oracle responde ORA-00979.

### WHERE o HAVING

| | `WHERE` | `HAVING` |
|---|---|---|
| Filtra | Filas, antes de agrupar | Grupos, después de agrupar |
| Puede usar `COUNT`, `SUM`... | No | Sí |
| Se escribe | Antes de `GROUP BY` | Después de `GROUP BY` |

Se pueden usar juntos:

```sql
SELECT id_departamento, AVG(sueldo) AS promedio
FROM empleado
WHERE id_departamento IS NOT NULL
GROUP BY id_departamento
HAVING AVG(sueldo) > 13000;
```

| ID_DEPARTAMENTO | PROMEDIO |
|---|---|
| 10 | 15000 |

Si una condición no usa funciones de agregación, va en `WHERE`: descarta filas antes y trabaja menos.

## 10. JOIN

Un `JOIN` une filas de dos tablas según una condición.

| Tipo | Qué devuelve |
|---|---|
| `INNER JOIN` o `JOIN` | Solo las filas con pareja |
| `LEFT JOIN` | Todas las de la izquierda, con `NULL` si no hay pareja |
| `RIGHT JOIN` | Todas las de la derecha, con `NULL` si no hay pareja |
| `FULL JOIN` | Todas las de ambos lados |
| `CROSS JOIN` | Todas las combinaciones posibles |
| `NATURAL JOIN` | Une por las columnas que se llaman igual |

`OUTER` es opcional: `LEFT OUTER JOIN` y `LEFT JOIN` son lo mismo.

```sql
SELECT e.nombre, d.nombre AS departamento
FROM empleado e
LEFT JOIN departamento d ON d.id_departamento = e.id_departamento
ORDER BY e.id_empleado;
```

| NOMBRE | DEPARTAMENTO |
|---|---|
| Ana | Sistemas |
| Luis | Sistemas |
| Eva | Ventas |
| Joel | Ventas |
| Sara | *(null)* |

Qué cambia al sustituir `LEFT` en la misma consulta:

| Unión | Filas | Diferencia |
|---|---|---|
| `INNER JOIN` | 4 | Falta Sara, que no tiene departamento |
| `LEFT JOIN` | 5 | Aparece Sara |
| `RIGHT JOIN` | 5 | Aparece Compras, que no tiene empleados, y no Sara |
| `FULL JOIN` | 6 | Aparecen Sara y Compras |
| `CROSS JOIN`, sin `ON` | 15 | 5 empleados por 3 departamentos |

### Unir una tabla consigo misma

No existe la palabra `SELF JOIN`. Se usa la tabla dos veces con distinto alias:

```sql
SELECT e.nombre AS empleado, s.nombre AS supervisor
FROM empleado e
JOIN empleado s ON s.id_empleado = e.id_supervisor
ORDER BY e.id_empleado;
```

| EMPLEADO | SUPERVISOR |
|---|---|
| Luis | Ana |
| Eva | Ana |
| Joel | Eva |
| Sara | Ana |

### Cuidados

- **`NATURAL JOIN` une por todas las columnas con el mismo nombre.** `empleado NATURAL JOIN departamento` compara `id_departamento` y también `nombre`, y no devuelve nada. Es más seguro `JOIN ... ON`.
- **Un `JOIN` puede repetir filas.** Si un empleado tiene dos proyectos, aparece dos veces. Cuando solo interesa saber si existe la pareja, se usa `EXISTS`.
- **Un filtro en `WHERE` puede anular el `LEFT JOIN`.** `WHERE d.nombre = 'Ventas'` descarta las filas con `NULL`. Para conservarlas, la condición va en `ON`.
- **MySQL no tiene `FULL JOIN`.** Se obtiene con un `LEFT JOIN`, `UNION` y un `RIGHT JOIN`.

## 11. Álgebra relacional

Es la base matemática de SQL. Cada operación recibe tablas y devuelve otra tabla, así que se pueden encadenar.

| Operación | Símbolo | Qué hace | En SQL |
|---|---|---|---|
| Selección | σ | Elige filas | `WHERE` |
| Proyección | π | Elige columnas y quita repetidos | `SELECT DISTINCT` |
| Renombrar | ρ | Cambia el nombre en el resultado | `AS` |
| Unión | ∪ | Filas de A o de B, sin repetir | `UNION` |
| Intersección | ∩ | Filas en A y en B | `INTERSECT` |
| Diferencia | − | Filas de A que no están en B | `MINUS` |
| Producto cartesiano | × | Todas las combinaciones | `CROSS JOIN` |
| Reunión | ⨝ | Combinaciones que cumplen una condición | `JOIN ... ON` |
| División | ÷ | Los que se relacionan con **todos** los de otra tabla | `NOT EXISTS` o conteo |

> No confundas los nombres: la **selección** σ corresponde a `WHERE`, y la **proyección** π a la lista de columnas del `SELECT`.

**Se lee de adentro hacia afuera.** «Nombre de quienes ganan más de 10,000»:

```text
π nombre ( σ sueldo > 10000 ( empleado ) )
```

```sql
SELECT DISTINCT nombre FROM empleado WHERE sueldo > 10000;
```

### Conjuntos

Las dos consultas deben tener el mismo número de columnas y tipos compatibles.

```sql
SELECT id_empleado FROM empleado
MINUS
SELECT id_empleado FROM asignacion;
```

Devuelve 4 y 5, los empleados sin proyecto. El orden importa: A − B no es igual a B − A.

`UNION` quita repetidos y `UNION ALL` los conserva. `MINUS` se llama `EXCEPT` en el estándar. MySQL tiene `INTERSECT` y `EXCEPT` desde la versión 8.0.31.

### Reunión

«Nombre de los empleados de Ventas»:

```text
π e.nombre ( σ d.nombre = 'Ventas' ( e ⨝ e.id_departamento = d.id_departamento d ) )
```

```sql
SELECT e.nombre
FROM empleado e
JOIN departamento d ON d.id_departamento = e.id_departamento
WHERE d.nombre = 'Ventas';
```

### División

Responde preguntas con la palabra «todos». «Empleados asignados a los proyectos 100 **y** 200»:

```text
π id_empleado, id_proyecto ( asignacion ) ÷ π id_proyecto ( σ id_proyecto IN (100, 200) ( proyecto ) )
```

```sql
SELECT id_empleado
FROM asignacion
WHERE id_proyecto IN (100, 200)
GROUP BY id_empleado
HAVING COUNT(DISTINCT id_proyecto) = 2;
```

Solo devuelve al empleado 2, Luis. `WHERE id_proyecto = 100 AND id_proyecto = 200` no serviría: ninguna fila tiene dos valores en la misma columna.

## 12. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre DELETE, TRUNCATE y DROP?</summary>

`DELETE` borra filas y se puede deshacer. `TRUNCATE` vacía la tabla sin poder deshacerlo. `DROP` elimina la tabla completa.

</details>

<details>
<summary>¿Por qué <code>WHERE columna = NULL</code> no encuentra nada?</summary>

Porque `NULL` no es un valor que se pueda comparar. La condición nunca es verdadera. Se usa `IS NULL`.

</details>

<details>
<summary>¿JOIN e INNER JOIN son distintos?</summary>

No. `JOIN` sin otra palabra es un `INNER JOIN`.

</details>

<details>
<summary>¿Cuándo se usa HAVING en lugar de WHERE?</summary>

Cuando la condición usa una función de agregación, como `COUNT(*) >= 3`.

</details>

<details>
<summary>¿Qué hace una sentencia CREATE TABLE con los cambios pendientes en Oracle?</summary>

Los confirma. Toda sentencia DDL hace un `COMMIT` automático.

</details>

## 13. Ejercicios resueltos

Usan las tablas de esta guía. Intenta resolver cada uno antes de abrir la respuesta.

**1.** Departamentos que tienen proyectos, sin repetir.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT DISTINCT d.nombre
FROM departamento d
JOIN proyecto p ON p.id_departamento = d.id_departamento;
```

Compras, Sistemas y Ventas.

</details>

**2.** Proyectos cuyo nombre contiene la palabra «software», sin importar las mayúsculas.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT nombre_proyecto FROM proyecto WHERE UPPER(nombre_proyecto) LIKE '%SOFTWARE%';
```

Software de ventas.

</details>

**3.** Cantidad de empleados por departamento, incluidos los departamentos vacíos.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT d.nombre, COUNT(e.id_empleado) AS empleados
FROM departamento d
LEFT JOIN empleado e ON e.id_departamento = d.id_departamento
GROUP BY d.nombre
ORDER BY d.nombre;
```

Compras 0, Sistemas 2 y Ventas 2. Con `COUNT(*)`, Compras mostraría 1, porque el `LEFT JOIN` genera una fila con `NULL`.

</details>

**4.** Proyectos con al menos 50 horas semanales en total.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT p.nombre_proyecto, SUM(a.horas_semanales) AS horas
FROM proyecto p
JOIN asignacion a ON a.id_proyecto = p.id_proyecto
GROUP BY p.nombre_proyecto
HAVING SUM(a.horas_semanales) >= 50;
```

Portal web, con 50 horas.

</details>

**5.** Empleados y sus proyectos, incluidos los empleados sin proyecto.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT e.nombre, p.nombre_proyecto
FROM empleado e
LEFT JOIN asignacion a ON a.id_empleado = e.id_empleado
LEFT JOIN proyecto p ON p.id_proyecto = a.id_proyecto
ORDER BY e.id_empleado, p.id_proyecto;
```

Seis filas. Luis aparece dos veces, y Joel y Sara con `NULL`. El segundo también debe ser `LEFT JOIN`; con `JOIN` se volverían a perder.

</details>

**6.** Proyectos y sus empleados, incluidos los proyectos sin asignaciones.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT p.nombre_proyecto, e.nombre
FROM proyecto p
LEFT JOIN asignacion a ON a.id_proyecto = p.id_proyecto
LEFT JOIN empleado e ON e.id_empleado = a.id_empleado
ORDER BY p.id_proyecto, e.id_empleado;
```

Cinco filas. Auditoria aparece con `NULL`.

</details>

**7.** Empleados que no están asignados a ningún proyecto.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT e.nombre
FROM empleado e
WHERE NOT EXISTS (
    SELECT 1 FROM asignacion a WHERE a.id_empleado = e.id_empleado
);
```

Joel y Sara. También sirve `LEFT JOIN` con `WHERE a.id_empleado IS NULL`. `NOT IN` da problemas si la subconsulta contiene un `NULL`: no devuelve ninguna fila.

</details>

**8.** Empleados y departamentos, incluidos los empleados sin departamento y los departamentos sin empleados.

<details>
<summary>Ver respuesta</summary>

```sql
SELECT e.nombre AS empleado, d.nombre AS departamento
FROM empleado e
FULL OUTER JOIN departamento d ON d.id_departamento = e.id_departamento;
```

Seis filas: las cuatro parejas, Sara sin departamento y Compras sin empleados.

</details>

**9.** Escribe en álgebra relacional y en SQL: identificador y sueldo de los empleados que ganan menos de 12,000, con el identificador renombrado como `matricula`.

<details>
<summary>Ver respuesta</summary>

```text
ρ matricula / id_empleado ( π id_empleado, sueldo ( σ sueldo < 12000 ( empleado ) ) )
```

```sql
SELECT id_empleado AS matricula, sueldo FROM empleado WHERE sueldo < 12000;
```

Empleados 3 y 5. Luis gana exactamente 12,000 y no cumple `<`.

</details>

## 14. Preguntas tipo examen resueltas

**1.** ¿Qué valores acepta una columna `NUMBER(4,1)`?

- a) -9999.9 a 9999.9
- b) -999.9 a 999.9
- c) -99.99 a 99.99
- d) 0 a 9999

<details>
<summary>Ver respuesta</summary>

**b)** Cuatro dígitos en total y uno decimal dejan tres enteros.

</details>

**2.** ¿Qué error tiene `SELECT id_departamento, nombre, COUNT(*) FROM empleado GROUP BY id_departamento;`?

<details>
<summary>Ver respuesta</summary>

`nombre` no está en `GROUP BY` ni dentro de una función de agregación. En un departamento hay varios nombres y Oracle no sabe cuál mostrar: ORA-00979. Se quita `nombre` o se agrega al `GROUP BY`, según lo que se busque.

</details>

**3.** Se ejecuta lo siguiente. ¿Cuántas filas quedan en `t` si antes estaba vacía?

```text
INSERT INTO t VALUES (1);
SAVEPOINT a;
INSERT INTO t VALUES (2);
CREATE TABLE otra (id NUMBER);
INSERT INTO t VALUES (3);
ROLLBACK;
```

- a) 0
- b) 1
- c) 2
- d) 3

<details>
<summary>Ver respuesta</summary>

**c)** `CREATE TABLE` confirma las filas 1 y 2. `ROLLBACK` solo deshace la 3.

</details>

**4.** El precio de un producto se guarda en `historial(producto_id, inicio, fin, precio)`, y `fin` está vacío en el vigente. ¿Cómo se obtiene el precio que tenía el 12 de diciembre de 2016?

<details>
<summary>Ver respuesta</summary>

```text
SELECT precio
FROM historial
WHERE producto_id = 7
  AND inicio <= DATE '2016-12-12'
  AND (fin IS NULL OR fin >= DATE '2016-12-12');
```

`inicio = DATE '2016-12-12'` solo funcionaría si el precio hubiera cambiado justo ese día.

</details>

**5.** `empleado` tiene 5 filas y `proyecto` tiene 3. ¿Cuántas devuelve `SELECT * FROM empleado, proyecto;`?

<details>
<summary>Ver respuesta</summary>

**15.** Sin condición, la coma produce el producto cartesiano: 5 × 3. Es la señal de que falta un `JOIN ... ON`.

</details>

## 15. Para profundizar

Documentación oficial de Oracle Database 19c:

- [Tipos de dato](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/Data-Types.html)
- [Restricciones](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/constraint.html)
- [SELECT](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/SELECT.html) y [JOIN](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/Joins.html)
- [Funciones de agregación](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/Aggregate-Functions.html)
- [Formatos de fecha](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/Format-Models.html)
- [Transacciones](https://docs.oracle.com/en/database/oracle/oracle-database/19/cncpt/transactions.html)

[Unidad 2: normalización](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
