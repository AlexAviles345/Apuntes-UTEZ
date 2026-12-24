# Investigación sobre SQL

Investigación individual con los conceptos necesarios para empezar a escribir SQL.

## Objetivo

Definir los términos básicos de SQL y escribir tres consultas `SELECT` distintas.

| Requisito | Estado |
|---|---|
| SGBD, DDL y DML | Cumple |
| Cláusula y sentencia | Cumple |
| `CREATE`, `DROP` y `ALTER` | Cumple |
| Sintaxis de `SELECT` | Cumple parcialmente |
| Tres ejemplos de `SELECT` | Cumple parcialmente |

## Respuestas

| Concepto | Definición del trabajo |
|---|---|
| **SGBD** | Conjunto de programas que administra la base y sirve de interfaz entre los datos y los usuarios o programas |
| **DDL** | Sentencias que crean la base y sus componentes: tablas, índices, relaciones y disparadores |
| **DML** | Sentencias que insertan, borran, modifican y consultan los datos |
| **Cláusula** | Condición que define qué datos se seleccionan o manipulan: `FROM`, `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY` |
| **Sentencia** | Comando para interactuar con una base de datos relacional |
| **`CREATE`** | Crea objetos, como tablas y vistas |
| **`DROP`** | Elimina una tabla, una vista, un procedimiento o un índice |
| **`ALTER`** | Cambia un objeto que ya existe |

La sintaxis de `SELECT` se explicó con esta consulta:

```sql
SELECT nombre, apellidos FROM Empleados WHERE salario >= 2;
```

| Parte | Qué indica |
|---|---|
| `SELECT nombre, apellidos` | Columnas que se quieren ver |
| `FROM Empleados` | Tabla de la que salen |
| `WHERE salario >= 2` | Condición que deben cumplir las filas |

Los tres ejemplos:

```sql
SELECT nombre FROM Clientes;
SELECT nombre, apellidos FROM Empleados WHERE salario >= 4000;
SELECT * FROM Estudiantes ORDER BY edad ASC;
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son correctas. Un ejemplo no coincide con su enunciado y la sintaxis se muestra solo con un caso.
**Comprobado con:** revisión de cada definición y ejecución de los tres ejemplos con datos de prueba.

### Lo que está bien

- Explica cada parte de la consulta por separado.
- Los tres ejemplos son distintos: sin filtro, con `WHERE` y con `ORDER BY`.

### Errores y cómo corregirlos

> **«Mayor que 4000» se escribió con `>=`.**
> **Por qué está mal:** `>=` también incluye a quien gana exactamente 4000.
> **Cómo mejorarlo:** usar `>`.
>
> ```sql
> SELECT nombre, apellidos FROM Empleados WHERE salario > 4000;
> ```

> **La sintaxis general de `SELECT` no aparece.**
> **Por qué está mal:** un ejemplo no muestra qué partes son opcionales ni en qué orden van.
> **Cómo mejorarlo:** agregar la forma completa. Lo que está entre corchetes es opcional.
>
> ```text
> SELECT columnas
> FROM tabla
> [WHERE condición]
> [GROUP BY columnas]
> [HAVING condición]
> [ORDER BY columnas]
> ```

> **Dice que las sentencias pertenecen a dos categorías, DDL y DML.**
> **Por qué está mal:** faltan las que controlan transacciones, `COMMIT` y `ROLLBACK`, y las que dan permisos, `GRANT` y `REVOKE`.
> **Cómo mejorarlo:** agregar TCL y DCL.

### Mejoras opcionales

- Escribir *Language*, no «Languaje».
- Ordenar por fecha de nacimiento en lugar de `edad`, que cambia cada año.

## Conceptos para repasar

- [Qué es SQL y cómo se divide](../../Guia%20de%20estudio%20-%20Teoria.md#1-qué-es-sql-y-cómo-se-divide)
- [Consultas con SELECT](../../Guia%20de%20estudio%20-%20Teoria.md#8-consultas-con-select)

[Volver a los trabajos](../README.md)
