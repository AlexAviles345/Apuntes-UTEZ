# Investigación de SELECT

Investigación individual sobre las palabras que acompañan a `SELECT`, cada una con un ejemplo.

## Objetivo

Explicar para qué sirve cada palabra y mostrar cómo se usa.

| Requisito | Estado |
|---|---|
| Filtrar y ordenar: `FROM`, `WHERE`, `ORDER BY`, `DISTINCT`, `AS` | Cumple |
| Agrupar: `GROUP BY` y `HAVING` | Cumple parcialmente |
| Unir tablas: `JOIN` y sus variantes | Cumple parcialmente |
| Combinar consultas: `UNION`, `INTERSECT`, `MINUS` | Cumple parcialmente |

## Resumen y ejemplos

| Palabra | Qué hace | Ejemplo del trabajo |
|---|---|---|
| `FROM` | Indica las tablas | `SELECT * FROM Empleados;` |
| `WHERE` | Filtra filas | `SELECT * FROM Empleados WHERE edad > 30;` |
| `GROUP BY` | Agrupa filas | `SELECT producto, total_ventas FROM ventas GROUP BY producto;` |
| `HAVING` | Filtra grupos | `SELECT ciudad, SUM(alumnos) FROM colegios GROUP BY ciudad HAVING SUM(alumnos) > 5000;` |
| `ORDER BY` | Ordena | `SELECT Store_Name, Sales, Txn_Date FROM Store_Information ORDER BY Sales DESC;` |
| `DISTINCT` | Quita filas repetidas | `SELECT DISTINCT autor FROM libros;` |
| `JOIN` | Combina columnas de varias tablas | `SELECT * FROM Empleados E JOIN Departamentos D ON E.DepartamentoId = D.Id;` |
| `INNER JOIN` | Solo filas con pareja | `SELECT Clientes.NombreCliente, Pedidos.PedidoID FROM Clientes INNER JOIN Pedidos ON Clientes.ClienteID = Pedidos.ClienteID;` |
| `LEFT JOIN` | Conserva todas las filas de la izquierda | `SELECT E.Nombre, D.Nombre FROM Empleados E LEFT JOIN Departamentos D ON E.DepartamentoId = D.Id;` |
| `RIGHT JOIN` | Conserva todas las filas de la derecha | `SELECT E.Nombre, D.Nombre FROM Empleados E RIGTH JOIN Departamentos D ON E.DepartamentoId = D.Id;` |
| `FULL JOIN` | Conserva todas las filas de ambas | `SELECT E.Nombre, D.Nombre FROM Empleados E FULL JOIN Departamentos D ON E.DepartamentoId = D.Id;` |
| `UNION` | Junta dos resultados sin repetir | `SELECT CustomerKey FROM FactInternetSales UNION SELECT CustomerKey FROM DimCustomer;` |
| `INTERSECT` | Filas que están en los dos resultados | `SELECT employee_id, first_name, last_name FROM employees INTERSECT SELECT employee_id, first_name, last_name FROM planning_committee;` |
| `MINUS` | Filas del primero que no están en el segundo | `SELECT country FROM customers MINUS SELECT country FROM suppliers;` |
| `AS` | Cambia el nombre en el resultado | `SELECT nombre AS cliente_nombre, direccion AS cliente_direccion FROM clientes;` |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son correctas y 13 de los 15 ejemplos funcionan. Dos no se ejecutan y dos explicaciones describen otra cosa.
**Comprobado con:** ejecución de los ejemplos con tablas de prueba, antes y después de corregirlos.

### Lo que está bien

- Cubre 15 palabras, cada una con definición, ejemplo y explicación.
- Distingue bien `WHERE`, que filtra filas, de `HAVING`, que filtra grupos.
- Incluye las fuentes consultadas.

### Errores y cómo corregirlos

> **El ejemplo de `GROUP BY` da error.**
> **Por qué está mal:** `total_ventas` no está en `GROUP BY` ni dentro de una función. Cada producto tiene varias ventas y Oracle no sabe cuál mostrar: ORA-00979.
> **Cómo mejorarlo:** sumar las ventas de cada producto.
>
> ```sql
> SELECT producto, SUM(total_ventas) AS total FROM ventas GROUP BY producto;
> ```

> **`RIGTH JOIN` está mal escrito y la consulta no se ejecuta.**
> **Por qué está mal:** la palabra es `RIGHT`. SQL no reconoce la otra y marca un error de sintaxis.
> **Cómo mejorarlo:**
>
> ```sql
> SELECT E.Nombre, D.Nombre FROM Empleados E RIGHT JOIN Departamentos D ON E.DepartamentoId = D.Id;
> ```

> **La explicación de `MINUS` está invertida.**
> **Por qué está mal:** dice que muestra los países de `suppliers` que no están en `customers`. La consulta hace lo contrario.
> **Cómo mejorarlo:** «muestra los países donde hay clientes y ningún proveedor». En una resta, el orden importa.

> **La explicación de `INNER JOIN` compara columnas equivocadas.**
> **Por qué está mal:** dice que une cuando el id del cliente es igual al id del **pedido**. Son números sin relación.
> **Cómo mejorarlo:** une cuando `ClienteID` tiene el mismo valor en las dos tablas: la clave primaria de `Clientes` y la foránea de `Pedidos`.

> **`JOIN` e `INNER JOIN` se presentan como dos cosas.**
> **Por qué está mal:** son la misma operación. `INNER` se puede omitir.
> **Cómo mejorarlo:** explicarlas juntas y agregar `CROSS JOIN`, que falta.

### Mejoras opcionales

- Usar las mismas dos tablas en todos los `JOIN` y mostrar el resultado. Así se ve qué fila aparece o desaparece en cada uno, como en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#10-join).
- Indicar que MySQL no tiene `FULL JOIN` y que Oracle no acepta `AS` en el alias de una tabla.

## Conceptos para repasar

- [Funciones de agregación, GROUP BY y HAVING](../../Guia%20de%20estudio%20-%20Teoria.md#9-funciones-de-agregación-group-by-y-having)
- [JOIN](../../Guia%20de%20estudio%20-%20Teoria.md#10-join)
- [Álgebra relacional](../../Guia%20de%20estudio%20-%20Teoria.md#11-álgebra-relacional)

## Fuentes consultadas

[SQL JOIN](https://www.aluracursos.com/blog/sql-join-aprenda-inner-left-right-full-e-cross) · [Consultas básicas en SQL](https://conocimiento.blob.core.windows.net/conocimiento/2020/Nube/CP_Reportes_Decide/consultas_basicas_en_sql.html) · [Cláusula HAVING](https://www.ibm.com/docs/es/i/7.5?topic=statement-having-clause) · [Sentencias SELECT](https://www.ibm.com/docs/es/rational-soft-arch/9.6.1?topic=statements-select) · [UNION](https://www.sqlshack.com/es/revision-ejemplos-y-uso-de-sql-union/) · [Ejemplos de JOIN](https://www.laescueladelsql.com/sql-ejemplos-de-uso-del-join/) · [Cómo funciona cada JOIN](https://programacionymas.com/blog/como-funciona-inner-left-right-full-join)

[Volver a los trabajos](../README.md)
