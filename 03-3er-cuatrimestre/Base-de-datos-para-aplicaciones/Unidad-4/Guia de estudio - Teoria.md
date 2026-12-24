# Unidad 4 — Administración de servidores de bases de datos

Una base de datos necesita cuidado después de instalarla: respaldos, revisiones y ajustes. Esta guía explica ese trabajo y cómo convertir los datos en un tablero.

## Tabla de Contenidos

1. [Qué hace un DBA](#1-qué-hace-un-dba)
2. [Configurar el servidor](#2-configurar-el-servidor)
3. [Respaldar y restaurar](#3-respaldar-y-restaurar)
4. [Monitorear y ajustar](#4-monitorear-y-ajustar)
5. [Mantenimiento](#5-mantenimiento)
6. [Tableros de datos](#6-tableros-de-datos)
7. [Preguntas de repaso](#7-preguntas-de-repaso)
8. [Para profundizar](#8-para-profundizar)

Los comandos se probaron en MySQL 8.0.

---

## 1. Qué hace un DBA

Un **DBA** (*Database Administrator*) mantiene la base disponible, segura y rápida.

| Tarea | Pregunta que responde |
|---|---|
| Diseño | ¿Qué datos se guardan y cómo se organizan? |
| Seguridad | ¿Quién puede entrar y qué puede hacer? |
| Respaldo y recuperación | ¿Qué pasa si se pierden los datos? |
| Rendimiento | ¿Por qué esta consulta tarda tanto? |
| Actualizaciones | ¿El servidor tiene fallas conocidas? |
| Apoyo | ¿Cómo conviene escribir esta consulta? |

---

## 2. Configurar el servidor

MySQL lee su configuración al iniciar: `my.ini` en Windows y `my.cnf` en Linux.

| Variable | Para qué | Valor de fábrica |
|---|---|---|
| `port` | Puerto de conexión | 3306 |
| `bind_address` | Desde qué direcciones acepta conexiones. `127.0.0.1` es solo el mismo equipo | Todas |
| `max_connections` | Conexiones al mismo tiempo | 151 |
| `innodb_buffer_pool_size` | Memoria para datos e índices. Es la que más influye en la velocidad | 128 MB |
| `slow_query_log` | Registrar las consultas lentas | Apagado |

```sql
SHOW VARIABLES LIKE 'max_connections';
SET GLOBAL max_connections = 200;    -- hasta reiniciar
SET PERSIST max_connections = 200;   -- permanente
```

Si la aplicación está en el mismo equipo, `bind_address = 127.0.0.1` cierra la base al exterior.

---

## 3. Respaldar y restaurar

| Tipo | Qué copia | Ventaja |
|---|---|---|
| Completo | Todo | Es el más fácil de restaurar |
| Incremental | Lo que cambió desde el último respaldo, de cualquier tipo | Es rápido y ocupa poco |
| Diferencial | Lo que cambió desde el último **completo** | Solo se necesitan dos archivos para restaurar |

| Forma | Cómo | Cuándo |
|---|---|---|
| Lógica | Genera un archivo SQL | Bases pequeñas o para cambiar de versión |
| Física | Copia los archivos del servidor | Bases grandes |

```bash
# Respaldar, con procedimientos y triggers
mysqldump -u respaldo -p --single-transaction --routines --triggers sakila > sakila.sql

# Restaurar en una base vacía
mysqladmin -u root -p create sakila_copia
mysql -u root -p sakila_copia < sakila.sql
```

- `--single-transaction` copia los datos de un mismo momento sin detener a los usuarios.
- `--routines` es necesario para los procedimientos. No se incluyen solos.
- `-p` sin contraseña hace que la pida. Escribirla en el comando la deja en el historial.

**Regla 3-2-1:** tres copias, en dos medios distintos y una fuera del lugar.

**Un respaldo que nunca se ha restaurado no es confiable.** Conviene probarlo con frecuencia y comparar el número de filas.

| Medida | Significado |
|---|---|
| RPO | Cuántos datos se pueden perder. Con un respaldo diario, hasta un día |
| RTO | Cuánto tiempo puede tardar la recuperación |

---

## 4. Monitorear y ajustar

```sql
SHOW PROCESSLIST;                    -- quién está conectado y qué ejecuta
SET GLOBAL slow_query_log = ON;
SET GLOBAL long_query_time = 1;      -- registra las que tardan más de 1 segundo

-- Tablas más grandes
SELECT table_name, table_rows,
       ROUND((data_length + index_length) / 1024) AS kb
FROM information_schema.tables
WHERE table_schema = 'sakila'
ORDER BY kb DESC
LIMIT 3;
```

| Síntoma | Qué revisar |
|---|---|
| Una consulta es lenta | `EXPLAIN` y los [índices](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#4-índices) |
| Todo está lento | Memoria, disco y consultas lentas |
| `Too many connections` | Conexiones sin cerrar en la aplicación, antes de subir el límite |
| Una sesión no avanza | [Bloqueos](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#7-bloqueos) |

---

## 5. Mantenimiento

| Instrucción | Para qué |
|---|---|
| `ANALYZE TABLE film;` | Actualiza las estadísticas con las que MySQL elige un índice |
| `OPTIMIZE TABLE film;` | Recupera espacio después de borrar muchas filas |
| `CHECK TABLE film;` | Busca daños |

`table_rows` es una estimación. Para el número exacto se usa `COUNT(*)`.

---

## 6. Tableros de datos

Un tablero responde preguntas de un vistazo. Herramientas como Power BI se conectan a la base y dibujan los resultados.

| Quiero mostrar | Gráfica |
|---|---|
| Un total | Tarjeta |
| Comparar categorías | Barras |
| Cambios en el tiempo | Líneas |
| Ubicación | Mapa |
| Detalle | Tabla |

- Una línea sugiere continuidad. Para categorías sin orden, como géneros de película, son mejores las barras.
- El título de cada cifra debe decir **exactamente** qué cuenta.
- Las relaciones entre tablas deciden qué cambia al usar un filtro.

---

## 7. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre un respaldo incremental y uno diferencial?</summary>

El incremental guarda los cambios desde el último respaldo de cualquier tipo. El diferencial, desde el último completo.

</details>

<details>
<summary>2. Restauras un respaldo y faltan los procedimientos. ¿Por qué?</summary>

El `mysqldump` se hizo sin `--routines`.

</details>

<details>
<summary>3. Aparece <code>Too many connections</code>. ¿Basta con subir <code>max_connections</code>?</summary>

No siempre. Primero hay que ver si la aplicación deja conexiones abiertas. Un [pool](../../Aplicaciones-web/Unidad-3/Trabajos/6.%20singleton-y-pool/README.md#pool-de-conexiones) las reutiliza.

</details>

<details>
<summary>4. Tu respaldo se hace cada noche a las 2:00 y el servidor falla a las 18:00. ¿Cuánto se pierde?</summary>

Hasta 16 horas de datos. Si es demasiado, hacen falta respaldos más frecuentes o el registro binario, que guarda cada cambio.

</details>

---

## 8. Para profundizar

- [mysqldump](https://dev.mysql.com/doc/refman/8.0/en/mysqldump.html)
- [Variables del servidor MySQL](https://dev.mysql.com/doc/refman/8.0/en/server-system-variables.html)
- [Registro de consultas lentas](https://dev.mysql.com/doc/refman/8.0/en/slow-query-log.html)
- [Relaciones en Power BI](https://learn.microsoft.com/es-es/power-bi/transform-model/desktop-relationships-understand)

[Volver a la materia](../README.md)
