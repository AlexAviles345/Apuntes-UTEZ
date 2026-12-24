# Consultas de repaso

Tres scripts para recordar `SELECT`, `JOIN`, funciones de agregación y vistas.

## Objetivo

| Requisito | Estado |
|---|---|
| Contar, sumar y promediar los salarios de una tabla de empleados | Cumple |
| Consultar productos y fabricantes con filtros, orden y `JOIN` | Cumple parcialmente |
| Crear una vista con los clientes de más de 20 alquileres y su gasto total | Cumple |

## Cómo funciona

| Archivo | Base | Qué practica |
|---|---|---|
| [empleados.sql](empleados.sql) | La crea | `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`, `GROUP BY` |
| [fabricantes.sql](fabricantes.sql) | La crea | `BETWEEN`, `ORDER BY`, `INNER JOIN`, `LIMIT` |
| [vista-clientes-frecuentes.sql](vista-clientes-frecuentes.sql) | Sakila | `CREATE VIEW`, `HAVING` |

La consulta por departamento reúne todas las funciones de agregación:

| dep_id | conteo | suma | promedio | mínimo | máximo |
|---|---|---|---|---|---|
| 1 | 3 | 180000 | 60000 | 50000 | 70000 |
| 2 | 3 | 250000 | 83333.33 | 45000 | 150000 |

La vista de clientes frecuentes devuelve 543 filas.

## Ejecución

Abre cada archivo en MySQL Workbench y ejecútalo completo. El tercero necesita [Sakila](../../../README.md#cómo-ejecutar-los-scripts).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Todo se ejecuta, pero un filtro no usa los valores pedidos y un agrupamiento separa a la misma persona.
**Comprobado con:** ejecución de los tres scripts en MySQL 8.0.36.

### Lo que está bien

- Muestra dos formas de escribir un rango: con `AND` y con `BETWEEN`.
- El filtro de la vista está en `HAVING`, que es lo correcto porque depende de un conteo.

### Errores y cómo corregirlos

> **El rango de precios no es el pedido.** [fabricantes.sql](fabricantes.sql), líneas 41 a 44.
> **Por qué está mal:** el comentario pide de 80 a 120 y la consulta usa 60. Devuelve tres productos en lugar de dos: se agrega *Toner cartridge*, de 66.
> **Cómo mejorarlo:** `WHERE price BETWEEN 80 AND 120`.

> **El total por nombre no suma.** [empleados.sql](empleados.sql), línea 37.
> **Por qué está mal:** agrupa por `name, salary`. Alice aparece dos veces, con 70000 y con 150000, en vez de una con 220000.
> **Cómo mejorarlo:** `GROUP BY name ORDER BY total_salario`.

> **El nombre de las tablas cambia de mayúsculas.** [fabricantes.sql](fabricantes.sql), líneas 42 a 65.
> **Por qué está mal:** la tabla es `Products` y se consulta `products`. Funciona en Windows. En un servidor Linux responde que la tabla no existe.
> **Cómo mejorarlo:** usar siempre el mismo nombre, de preferencia en minúsculas.

### Mejoras opcionales

- La vista agrupa por nombre y apellido. Es más seguro `GROUP BY c.customer_id`, porque dos clientes pueden llamarse igual.

## Conceptos para repasar

- [Funciones de agregación, GROUP BY y HAVING](../../Guia%20de%20estudio%20-%20Teoria.md#3-resumir-datos-funciones-de-agregación-group-by-y-having)
- [Vistas](../../Guia%20de%20estudio%20-%20Teoria.md#5-vistas)

[Volver a los trabajos](../README.md)
