# Investigación: índices y vistas

Investigación individual sobre dos objetos que se crean encima de las tablas.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Definir qué es un índice y sus tipos | Cumple |
| Definir qué es una vista y para qué sirve | Cumple |

## Índices

Es una estructura en disco asociada con una tabla o una vista que acelera la búsqueda de filas. Contiene **claves** formadas con una o varias columnas, guardadas en un **árbol B**. Ese árbol permite llegar a una fila en pocos pasos, sin revisar toda la tabla.

```mermaid
flowchart TD
    R["Raíz: 1 a 1000"] --> A["1 a 500"]
    R --> B["501 a 1000"]
    A --> C["1 a 250"]
    A --> D["251 a 500"]
    B --> E["501 a 750"]
    B --> F["751 a 1000"]
```

| Tipo | Cómo guarda los datos | Cuántos puede haber |
|---|---|---|
| **Agrupado** (*clustered*) | Ordena y guarda las filas de la tabla según la clave | Uno, porque las filas solo tienen un orden |
| **No agrupado** | Estructura separada. Cada clave apunta a su fila | Varios |

## Vistas

Es una **tabla virtual** definida por una consulta. Tiene columnas y filas, pero no guarda los datos: se obtienen de las tablas cada vez que se usa. La excepción son las vistas indexadas de SQL Server, que sí se guardan.

| Uso | Descripción |
|---|---|
| Simplificar | Cada usuario ve solo lo que necesita |
| Seguridad | Se da acceso a la vista y no a las tablas |
| Compatibilidad | Imita una tabla cuya estructura ya cambió |

## Revisión del trabajo

**Resultado:** Cumple. Los conceptos son correctos.
**Comprobado con:** lectura del contenido y comparación con la documentación oficial de SQL Server.

### Lo que está bien

- Explica **cómo** acelera un índice, no solo que lo hace.
- Incluye el uso de las vistas como medida de seguridad.

### Mejoras opcionales

- Dice que las claves se forman con «varias columnas». También puede ser una sola, que es el caso más común.
- Describe SQL Server. En MySQL la llave primaria siempre es el índice agrupado y no existen las vistas indexadas.
- Falta el costo de los índices: ocupan espacio y se actualizan en cada cambio.
- Un ejemplo de cada objeto ayudaría. Hay varios en [Índices](../5.%20indices/README.md) y [Vistas](../6.%20vistas/README.md).
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Índices](../../Guia%20de%20estudio%20-%20Teoria.md#4-índices)
- [Vistas](../../Guia%20de%20estudio%20-%20Teoria.md#5-vistas)

[Volver a los trabajos](../README.md)
