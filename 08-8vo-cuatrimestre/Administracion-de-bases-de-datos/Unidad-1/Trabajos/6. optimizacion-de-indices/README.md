# Optimización de índices

Revisa los índices de dos bases, crea y borra algunos, y programa un evento mensual que les da mantenimiento.

## Objetivo

Identificar el estado de los índices de `empleados` y `biblioteca`, y automatizar su mantenimiento.

| Requisito | Dónde | Estado |
|---|---|---|
| Listar índices, fragmentación y espacio | Inicio de los dos archivos | Cumple |
| Evaluar la cardinalidad | `SHOW INDEX` | Cumple parcialmente: la conclusión es la contraria |
| Crear y borrar índices, insertar y borrar filas | Mitad de los archivos | Cumple |
| Evento mensual para `empleados` | [empleados.sql](empleados.sql#L67-L100) | Cumple parcialmente |
| Evento mensual para `autores` | [biblioteca.sql](biblioteca.sql#L63-L98) | **No funciona** |

## Cómo funciona

```mermaid
flowchart TD
    A["Evento mensual"] --> B["Lee DATA_FREE, DATA_LENGTH<br/>e INDEX_LENGTH"]
    B --> C["Calcula el porcentaje libre"]
    C -->|"Más de 15 %"| D["OPTIMIZE TABLE"]
    C -->|"Entre 10 y 15 %"| E["ALTER TABLE … ENGINE=InnoDB"]
    C -->|"Menos"| F["No hace nada"]
```

## Ejecución

Carga la [base biblioteca](../1.%20base-de-datos-biblioteca/biblioteca.sql) y la [base empleados](../2.%20copias-de-seguridad/empleados.sql). Después ejecuta cada archivo en Workbench, por partes.

### Configuración modificada

Los correos de ejemplo usan `example.com` y se cambió una fecha.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36, las dos bases y una tabla de prueba de 60 000 filas.

### Lo que está bien

- Consulta `information_schema` para revisar todas las tablas a la vez.
- El evento toma una decisión según el porcentaje, en lugar de reconstruir siempre.
- Actualiza las estadísticas con `ANALYZE TABLE` antes de concluir.

### Errores y cómo corregirlos

> **El evento de `autores` nunca hace nada.** [biblioteca.sql](biblioteca.sql#L84), línea 84.
> **Por qué está mal:** busca la base `autores`, que no existe. La consulta no encuentra filas, las variables quedan en `NULL` y ninguna condición se cumple. No aparece ningún error.
> **Cómo mejorarlo:** `WHERE TABLE_SCHEMA = 'biblioteca'`.

> **Se borraron los índices por tener buena cardinalidad.** [biblioteca.sql](biblioteca.sql#L59-L61), líneas 59 a 61, y [empleados.sql](empleados.sql#L63-L65), líneas 63 a 65.
> **Por qué está mal:** la razón fue que «la cardinalidad estaba muy cercana al número de registros». Eso es lo mejor que le puede pasar a un índice: casi cada valor es distinto y encuentra la fila de inmediato. En la prueba, buscar por un correo único leyó 1 fila con índice y unas 59 000 sin él.
> **Cómo mejorarlo:** borrar un índice solo si nadie lo usa o si está repetido. Se consulta en `sys.schema_unused_indexes` y `sys.schema_redundant_indexes`.

> **«Reorganizar» y «reconstruir» hacen lo mismo.** [biblioteca.sql](biblioteca.sql#L91-L96), líneas 91 a 96.
> **Por qué está mal:** en InnoDB, `OPTIMIZE TABLE` responde `Table does not support optimize, doing recreate + analyze instead`. Reconstruye la tabla, igual que `ALTER TABLE … ENGINE=InnoDB`.
> **Cómo mejorarlo:** usar `ANALYZE TABLE` para el caso leve y `OPTIMIZE TABLE` para el grave.

> **Se creó un índice que no aporta.** [biblioteca.sql](biblioteca.sql#L35), línea 35.
> **Por qué está mal:** empieza con `id_autor`, que ya es la llave primaria. En la siguiente línea se borra, pero no se explica por qué.
> **Cómo mejorarlo:** anotar el motivo.

### Mejoras opcionales

- Probar con miles de filas. Con siete autores la tabla ocupa una sola página y el porcentaje no significa nada.
- Comparar la misma consulta con `EXPLAIN` antes y después de crear el índice.
- Ejecutar el mantenimiento en un horario con poco uso: el evento empieza a la hora en que se crea.

## Conceptos para repasar

- [Índices y su mantenimiento](../../Guia%20de%20estudio%20-%20Teoria.md#12-índices-y-su-mantenimiento)
- [Automatizar dentro de MySQL](../../Guia%20de%20estudio%20-%20Teoria.md#8-automatizar-dentro-de-mysql)

[Volver a los trabajos](../README.md)
