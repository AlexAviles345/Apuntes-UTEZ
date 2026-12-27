# Tablero de la biblioteca en Grafana

Tablero con cinco paneles que muestran información de la base `biblioteca` en tiempo real.

## Objetivo

Conectar Grafana con MySQL y presentar indicadores que se entiendan de un vistazo. El objetivo se deduce del tablero.

| Requisito | Dónde | Estado |
|---|---|---|
| Conectar Grafana a MySQL | Origen de datos | Cumple |
| Mostrar totales | Paneles de libros, miembros y préstamos | Cumple |
| Mostrar gráficas | Libros por género y más prestados | Cumple parcialmente |

## Cómo funciona

![Tablero con cinco paneles: 4 préstamos activos, libros por género, los 5 libros más prestados, 5 miembros y 10 libros](imagenes/tablero.webp)

Cada panel ejecuta una consulta. Estas producen los mismos paneles:

```sql
-- Número de libros por género
SELECT genero, COUNT(*) AS total_libros FROM libros GROUP BY genero;

-- Los 5 libros más prestados
SELECT l.titulo, COUNT(*) AS total_prestamos
FROM prestamos p JOIN libros l ON l.id_libro = p.id_libro
GROUP BY l.id_libro, l.titulo
ORDER BY total_prestamos DESC
LIMIT 5;
```

## Ejecución

1. Carga la [base biblioteca](../1.%20base-de-datos-biblioteca/biblioteca.sql).
2. Instala [Grafana](https://grafana.com/grafana/download) y abre `http://localhost:3000`.
3. Agrega MySQL como origen de datos, con un usuario que solo tenga `SELECT` en `biblioteca`.
4. Crea un tablero y agrega un panel por consulta.

El tablero no se exportó. Aquí están la captura y las consultas para volver a hacerlo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** la captura de la entrega y las dos consultas en MySQL 8.0.36. Grafana no se instaló para esta revisión.

### Lo que está bien

- Usa un número grande para los totales y barras para comparar.
- Cada panel tiene un título claro.

### Errores y cómo corregirlos

> **La gráfica de los más prestados muestra también el `id_libro`.**
> **Por qué está mal:** el identificador aparece como una barra verde, más alta que la de préstamos. Parece que «La Casa de los Espíritus» tiene 5 préstamos, cuando 5 es su número de libro.
> **Cómo mejorarlo:** pedir solo el título y el total, como en la consulta de arriba.

> **«Préstamos activos» no se puede calcular bien con esta base.**
> **Por qué está mal:** `fecha_devolucion` es obligatoria, así que nunca hay un préstamo sin devolución registrada.
> **Cómo mejorarlo:** permitir `NULL` en esa columna, como se explica en la [base biblioteca](../1.%20base-de-datos-biblioteca/README.md#errores-y-cómo-corregirlos), y contar con `WHERE fecha_devolucion IS NULL`.

### Mejoras opcionales

- Usar barras horizontales. Los títulos largos se enciman.
- Exportar el tablero con **Share > Export** y guardar su JSON junto con las consultas.
- Agregar datos del servidor con el [exportador de MySQL](../../Guia%20de%20estudio%20-%20Teoria.md#13-monitoreo-con-prometheus-y-grafana).

## Conceptos para repasar

- [Monitoreo con Prometheus y Grafana](../../Guia%20de%20estudio%20-%20Teoria.md#13-monitoreo-con-prometheus-y-grafana)
- `GROUP BY` y `COUNT`

[Volver a los trabajos](../README.md)
