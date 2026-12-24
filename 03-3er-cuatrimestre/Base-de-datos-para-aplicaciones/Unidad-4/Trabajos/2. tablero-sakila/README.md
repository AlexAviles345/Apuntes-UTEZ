# Tablero de Sakila en Power BI

Un tablero que resume las ventas, los clientes y las películas de Sakila en una sola página.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Conectar Power BI con MySQL | Cumple |
| Mostrar totales, gráficas, un mapa y tablas | Cumple |
| Filtrar por película y por país | Cumple parcialmente |

## Cómo funciona

![Tablero con tres tarjetas, un mapa, dos tablas, dos filtros, una gráfica de barras y una de línea](capturas/tablero-recreado.webp)

*Recreación con la misma distribución y los datos originales de Sakila. No es una captura de Power BI: los colores y el mapa cambian.*

| Elemento | Qué muestra |
|---|---|
| Tarjetas | Clientes, ingresos y copias de películas |
| Mapa | Clientes por país |
| Barras | Películas por categoría |
| Línea | Ingresos por categoría |
| Tablas | Películas con su descripción, y clientes con su correo |
| Filtros | Película y país |

Las mismas cifras se obtienen con SQL:

```sql
-- Películas por categoría
SELECT c.name, COUNT(*) AS peliculas
FROM category c
INNER JOIN film_category fc ON fc.category_id = c.category_id
GROUP BY c.category_id
ORDER BY peliculas DESC;

-- Clientes por país
SELECT co.country, COUNT(*) AS clientes
FROM customer c
INNER JOIN address a  ON a.address_id = c.address_id
INNER JOIN city ci    ON ci.city_id = a.city_id
INNER JOIN country co ON co.country_id = ci.country_id
GROUP BY co.country_id
ORDER BY clientes DESC;
```

## Ejecución

1. Descarga [tablero-sakila.pbix](tablero-sakila.pbix) y ábrelo con Power BI Desktop. Los datos ya están dentro del archivo.
2. Para actualizarlos hace falta Sakila en `localhost` y el conector de MySQL. Power BI pide el usuario y la contraseña: el archivo no los guarda.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El tablero está completo y ordenado. Una cifra tiene un nombre equivocado y un filtro no afecta a todo.
**Comprobado con:** lectura del modelo, las medidas y la posición de cada elemento dentro del archivo, y comparación de las cifras con SQL en MySQL 8.0.36. No se abrió en Power BI.

### Lo que está bien

- Los totales están arriba, donde se leen primero.
- Combina tarjetas, gráficas y tablas de detalle.

### Errores y cómo corregirlos

> **«Cantidad de películas» cuenta copias.**
> **Por qué está mal:** la tarjeta cuenta las filas de `inventory` y muestra 4581. El catálogo tiene 1000 títulos, y 958 con al menos una copia.
> **Cómo mejorarlo:** cambiar el título a «Copias en inventario», o contar `film_id` de la tabla `film`.

> **Una línea para comparar categorías.**
> **Por qué está mal:** la línea sugiere un cambio de una categoría a la siguiente, como si fueran fechas. Entre *Sports* y *Sci-Fi* no hay nada intermedio.
> **Cómo mejorarlo:** barras horizontales ordenadas de mayor a menor. La línea serviría para los ingresos por mes. El título tampoco dice que se trata de ingresos.

> **El filtro de película no cambia los clientes.**
> **Por qué está mal:** las relaciones filtran en una sola dirección, del catálogo hacia los alquileres. Al elegir una película cambian los ingresos, pero las tarjetas, el mapa y la tabla de clientes siguen iguales.
> **Cómo mejorarlo:** una medida que cuente los clientes **que rentaron**, a partir de `rental`: `DISTINCTCOUNT(rental[customer_id])`.

### Mejoras opcionales

- Las cifras del archivo incluyen filas agregadas durante las prácticas: 600 clientes y 67427.28 de ingresos. Con Sakila recién instalada son 599 y 67416.51.
- Escribir los encabezados en español, como «Nombre» en lugar de `first_name`.
- Separar ingresos y películas en dos páginas dejaría más espacio para cada gráfica.

## Conceptos para repasar

- [Tableros de datos](../../Guia%20de%20estudio%20-%20Teoria.md#6-tableros-de-datos)

[Volver a los trabajos](../README.md)
