# Copias de seguridad, automatización e índices en MySQL

Qué hace quien administra una base de datos relacional: respaldarla, restaurarla, mover sus datos, automatizar tareas, controlar quién entra, mantener los índices y vigilar que todo siga funcionando.

## Tabla de Contenidos

1. [Copias de seguridad](#1-copias-de-seguridad)
2. [Tipos de copia](#2-tipos-de-copia)
3. [Cada cuánto respaldar: RPO y RTO](#3-cada-cuánto-respaldar-rpo-y-rto)
4. [Dónde guardar las copias](#4-dónde-guardar-las-copias)
5. [Copia completa con mysqldump](#5-copia-completa-con-mysqldump)
6. [Copia incremental y diferencial con el registro binario](#6-copia-incremental-y-diferencial-con-el-registro-binario)
7. [Restaurar](#7-restaurar)
8. [Automatizar dentro de MySQL](#8-automatizar-dentro-de-mysql)
9. [Automatizar desde el sistema operativo](#9-automatizar-desde-el-sistema-operativo)
10. [Exportar e importar datos](#10-exportar-e-importar-datos)
11. [Usuarios y permisos](#11-usuarios-y-permisos)
12. [Índices y su mantenimiento](#12-índices-y-su-mantenimiento)
13. [Monitoreo con Prometheus y Grafana](#13-monitoreo-con-prometheus-y-grafana)
14. [Glosario](#14-glosario)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Copias de seguridad

Una **copia de seguridad** (*backup*) es un duplicado de los datos, guardado en otro lugar, que permite recuperarlos si se pierden.

| Causa de pérdida | Ejemplo |
|---|---|
| Error humano | Un `DELETE` sin `WHERE` |
| Falla del equipo | Se daña el disco |
| Ataque | Un programa cifra los archivos y pide rescate |
| Error del programa | Una actualización guarda datos incorrectos |
| Desastre | Incendio, inundación o robo |

Una copia útil cumple estas condiciones:

- **Completa:** incluye tablas, datos, vistas, disparadores, procedimientos y eventos.
- **Consistente:** todo corresponde al mismo momento.
- **Separada:** no vive en el mismo disco que la base original.
- **Protegida:** contiene los mismos datos privados que la base. Se cifra y se limita quién la lee.
- **Probada:** ya se restauró al menos una vez.

> Una copia que nunca se ha restaurado es solo un archivo. No se sabe si sirve.

Las copias forman parte del **plan de continuidad**: qué hace una organización para seguir trabajando después de un incidente.

---

## 2. Tipos de copia

| Tipo | Qué guarda | Tamaño | Para restaurar necesitas |
|---|---|---|---|
| **Completa** | Todo | Grande | Solo esa copia |
| **Incremental** | Lo que cambió desde la **última copia**, sea cual sea | Pequeño | La completa y **todas** las incrementales, en orden |
| **Diferencial** | Lo que cambió desde la **última completa** | Crece cada día | La completa y **la última** diferencial |
| **Espejo** | Una réplica igual al original, en tiempo real o casi | Grande | La réplica |

Ejemplo con una completa el domingo:

| Día | Cambios | Incremental de ese día | Diferencial de ese día |
|---|---|---|---|
| Lunes | A | A | A |
| Martes | B | B | A + B |
| Miércoles | C | C | A + B + C |

Si la base falla el jueves:

```mermaid
flowchart LR
    F["Completa del domingo"] --> L["Inc. lunes"] --> M["Inc. martes"] --> X["Inc. miércoles"] --> R1["Base recuperada"]
    F --> D["Diferencial del miércoles"] --> R2["Base recuperada"]
```

- Con incrementales, si falta la del martes, ya no puedes aplicar la del miércoles con seguridad.
- Un espejo **no sustituye** a una copia: si borras una tabla, también se borra en el espejo.

---

## 3. Cada cuánto respaldar: RPO y RTO

| Sigla | Pregunta que responde | Ejemplo |
|---|---|---|
| **RPO** (punto objetivo de recuperación) | ¿Cuántos datos puedo perder? | 1 hora: hay una copia cada hora |
| **RTO** (tiempo objetivo de recuperación) | ¿Cuánto puedo tardar en volver a funcionar? | 4 horas |

El RPO decide **cada cuánto** se respalda. El RTO decide **qué tipo de copia** conviene, porque aplicar treinta incrementales tarda más que una diferencial.

Para decidir, clasifica la información por lo que pasaría si la pierdes y por cuánto cambia:

| Clase | Ejemplo en un restaurante | Copia sugerida |
|---|---|---|
| Crítica y cambia todo el día | Órdenes, reservas | Completa diaria e incremental cada hora |
| Cambia de vez en cuando | Menú y precios | Se incluye en la completa diaria |
| Casi no cambia | Mesas, configuración | Se incluye en la completa; conviene otra antes de modificarla |

La clasificación se hace por **tabla** o por conjunto de datos. Clasificar columna por columna no ayuda, porque las copias no se hacen por columnas y una fila incompleta no sirve.

---

## 4. Dónde guardar las copias

**Regla 3-2-1:** tres copias de los datos, en dos tipos de medio y una fuera del lugar.

**Regla 3-2-1-1-0:** agrega una copia **sin conexión** o que no se pueda modificar, y **cero errores** al comprobar la restauración. La copia sin conexión es la que se salva cuando un ataque cifra todo lo que está en la red.

También define cuánto tiempo conservas cada una. Por ejemplo: diarias por 7 días, semanales por 4 semanas y mensuales por 12 meses.

---

## 5. Copia completa con mysqldump

`mysqldump` escribe un archivo `.sql` con las instrucciones que vuelven a crear la base. Es una copia **lógica**: sirve para pasar a otro servidor o a otra versión.

```bash
mysqldump -u root -p --single-transaction --source-data=2 --routines --events --databases biblioteca --result-file=biblioteca_full.sql
```

| Opción | Para qué sirve |
|---|---|
| `--single-transaction` | Copia consistente de tablas InnoDB sin bloquearlas |
| `--source-data=2` | Anota en un comentario el archivo y la posición del registro binario. Es el punto de partida de la incremental |
| `--routines` | Incluye procedimientos y funciones. **No se incluyen por omisión** |
| `--events` | Incluye eventos. **No se incluyen por omisión** |
| `--databases` | Agrega `CREATE DATABASE` y `USE` |
| `--all-databases` | Respalda todas las bases |
| `--no-data` | Solo la estructura |
| `--no-create-info` | Solo los datos |
| `--result-file` | Escribe el archivo sin cambiar la codificación. En PowerShell, `>` puede dañar los acentos |

Los disparadores y las vistas sí se incluyen siempre. `--source-data` se llama `--master-data` antes de MySQL 8.0.26.

Comprobado en MySQL 8.0 con una base que tiene un disparador, un procedimiento y un evento:

| Comando | Disparador | Procedimiento | Evento |
|---|---|---|---|
| `mysqldump restaurante` | Sí | **No** | **No** |
| Con `--routines --events` | Sí | Sí | Sí |

Para bases muy grandes se usan copias **físicas**, que duplican los archivos de datos. Son más rápidas de restaurar, pero dependen de la versión del servidor.

---

## 6. Copia incremental y diferencial con el registro binario

El **registro binario** (*binlog*) guarda todos los cambios que hace el servidor, en orden. En MySQL 8 viene activado.

```sql
SHOW BINARY LOGS;             -- archivos que existen
SHOW MASTER STATUS;           -- archivo y posición actuales, hasta MySQL 8.0
SHOW BINARY LOG STATUS;       -- lo mismo, desde MySQL 8.2
FLUSH BINARY LOGS;            -- cierra el archivo actual y abre otro
```

Se lee con `mysqlbinlog`:

```bash
mysqlbinlog --start-position=1520 --stop-position=9034 --database=biblioteca binlog.000003 > incremental.sql
```

| Opción | Para qué sirve |
|---|---|
| `--start-position`, `--stop-position` | Desde y hasta qué posición. Es exacto |
| `--start-datetime`, `--stop-datetime` | Desde y hasta qué hora. Su precisión es de un segundo |
| `--database` | Solo los cambios de esa base |
| `--base64-output=DECODE-ROWS -vv` | Muestra las filas en texto. **Solo para leer**: ese resultado no se puede restaurar |

La diferencia entre las dos copias es únicamente **desde dónde empiezas a leer**:

| Copia | Empieza en |
|---|---|
| Incremental | La posición donde terminó la copia anterior |
| Diferencial | La posición anotada en la completa |

Tres cuidados que evitan casi todos los problemas:

1. **Usa posiciones, no horas.** Dos cambios en el mismo segundo no se pueden separar por hora.
2. **Filtra la base.** El registro es de todo el servidor. Sin `--database`, la copia trae cambios de otras bases y al restaurar puedes duplicarlos.
3. **Detente antes del accidente.** El registro también guarda el `DROP DATABASE`. Si no pones `--stop-position`, al restaurar lo vuelves a ejecutar.

El registro se borra solo. En MySQL 8 dura 30 días (`binlog_expire_logs_seconds`). Copia los archivos a otro lugar antes de que caduquen.

---

## 7. Restaurar

```bash
mysql -u root -p < biblioteca_full.sql
mysql -u root -p < incremental_lunes.sql
mysql -u root -p < incremental_martes.sql
```

El orden importa: primero la completa y después las incrementales, de la más vieja a la más nueva.

| Si restauras | Qué pasa |
|---|---|
| Solo la incremental, en una base vacía | `ERROR 1146: Table '…' doesn't exist`. La incremental tiene cambios, no la estructura |
| La misma incremental dos veces | `ERROR 1062: Duplicate entry`. Los registros ya existen |
| La completa y la incremental correcta | La base queda como estaba al hacer la incremental |

**Protocolo de restauración.** Se escribe antes de necesitarlo:

1. Identificar qué se perdió y cuándo.
2. Detener la aplicación, para que no lleguen datos nuevos.
3. Guardar una copia del estado actual, aunque esté dañado.
4. Elegir la copia más reciente que esté bien.
5. Restaurarla **en otro servidor** o con otro nombre.
6. Comprobar tablas, cantidad de filas, vistas, disparadores y permisos.
7. Volver a abrir la aplicación.
8. Anotar cuánto tardó y qué falló.

Conviene practicarlo cada mes. Así se conoce el RTO real.

---

## 8. Automatizar dentro de MySQL

### Eventos

Un evento es una tarea que MySQL ejecuta por horario.

```sql
SHOW VARIABLES LIKE 'event_scheduler';   -- debe estar en ON
SET GLOBAL event_scheduler = ON;

USE biblioteca;
DELIMITER //
CREATE EVENT limpiar_alertas
ON SCHEDULE EVERY 1 DAY
STARTS CURRENT_DATE + INTERVAL 1 DAY + INTERVAL 3 HOUR
DO
BEGIN
    DELETE FROM alertas WHERE fecha < CURDATE() - INTERVAL 90 DAY;
END//
DELIMITER ;
```

| Parte | Significado |
|---|---|
| `AT '2026-05-01 03:00:00'` | Una sola vez |
| `EVERY 1 DAY` | Se repite. También `HOUR`, `MINUTE`, `WEEK`, `MONTH` |
| `STARTS`, `ENDS` | Cuándo empieza y cuándo termina |
| `ON COMPLETION PRESERVE` | No borra el evento cuando ya terminó |

```sql
SHOW EVENTS;
ALTER EVENT limpiar_alertas DISABLE;
DROP EVENT IF EXISTS limpiar_alertas;
```

> **Un evento falla en silencio.** MySQL lo crea aunque adentro use una tabla que no existe. El error aparece solo en el registro de errores del servidor. Prueba antes la instrucción a mano y revisa después su resultado.

### Disparadores y procedimientos

- Un **disparador** (*trigger*) se ejecuta solo cuando se inserta, modifica o borra una fila.
- Un **procedimiento** se ejecuta cuando alguien lo llama con `CALL`.

Se explican en [Base de datos para aplicaciones](../../../03-3er-cuatrimestre/Base-de-datos-para-aplicaciones/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md).

Un evento o un disparador **no puede crear un archivo de respaldo completo**. Para eso se programa `mysqldump` desde el sistema operativo.

---

## 9. Automatizar desde el sistema operativo

En Windows se escribe un archivo `.bat` y se programa con el Programador de tareas. En Linux y macOS se usa un script y `cron`.

Primero guarda la contraseña fuera del script. Este comando la pide una vez y la deja en un archivo ofuscado del usuario:

```bash
mysql_config_editor set --login-path=respaldos --host=localhost --user=respaldos --password
```

`respaldo_full.bat`:

```bat
@echo off
setlocal
set "DESTINO=%~dp0respaldos"
if not exist "%DESTINO%" mkdir "%DESTINO%"
for /f %%i in ('powershell -NoProfile -Command "Get-Date -Format yyyy-MM-dd_HH-mm-ss"') do set "FECHA=%%i"
set "ARCHIVO=%DESTINO%\biblioteca_%FECHA%.sql"

mysqldump --login-path=respaldos --single-transaction --source-data=2 ^
  --routines --events --databases biblioteca --result-file="%ARCHIVO%"

if errorlevel 1 (
  echo El respaldo fallo
  del "%ARCHIVO%" 2>nul
  exit /b 1
)
echo Respaldo creado: %ARCHIVO%
```

| Parte | Por qué está |
|---|---|
| `%~dp0` | Carpeta donde está el `.bat`. Funciona en cualquier equipo |
| Fecha con segundos | Cada copia tiene su propio nombre y no borra la anterior |
| `if errorlevel 1` | Avisa si falló. Sin esto queda un archivo vacío que parece un respaldo |
| Sin `pause` | Una tarea programada se quedaría esperando una tecla |

Usa un usuario solo para respaldar, con lo mínimo:

```sql
CREATE USER 'respaldos'@'localhost' IDENTIFIED BY 'una_clave_larga';
GRANT SELECT, SHOW VIEW, TRIGGER, EVENT, LOCK TABLES ON biblioteca.* TO 'respaldos'@'localhost';
GRANT PROCESS, RELOAD, REPLICATION CLIENT ON *.* TO 'respaldos'@'localhost';
```

Para incluir procedimientos con `--routines`, ese usuario también necesita `GRANT SHOW_ROUTINE ON *.* TO 'respaldos'@'localhost';`.

Programarlo todos los días a las 3:00:

```bat
schtasks /create /tn "Respaldo biblioteca" /tr "C:\respaldos\respaldo_full.bat" /sc daily /st 03:00
```

En Linux, con `crontab -e`:

```text
0 3 * * * /opt/respaldos/respaldo_full.sh
```

---

## 10. Exportar e importar datos

Exportar saca datos para usarlos en otro programa. No sustituye a un respaldo: un CSV no guarda llaves, vistas ni permisos.

| Forma | Ventaja | Cuidado |
|---|---|---|
| Asistente de MySQL Workbench | No se escribe código | No se puede automatizar |
| `SELECT … INTO OUTFILE` | Rápido, lo escribe el servidor | Solo en la carpeta permitida |
| `LOAD DATA INFILE` | Importa miles de filas rápido | Las columnas deben coincidir |
| `mysqldump` | Estructura y datos | Solo para MySQL o MariaDB |

```sql
SHOW VARIABLES LIKE 'secure_file_priv';   -- única carpeta donde puede leer y escribir

SELECT * FROM libros
INTO OUTFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/libros.csv'
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
LINES TERMINATED BY '\n';

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/libros.csv'
INTO TABLE libros_copia
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
LINES TERMINATED BY '\n'
IGNORE 1 LINES;
```

- `INTO OUTFILE` **no escribe encabezado**. Usa `IGNORE 1 LINES` solo si el archivo lo tiene.
- Un `NULL` se escribe como `\N`.
- Si el archivo viene de Windows, la línea puede terminar en `\r\n`.
- En otra carpeta aparece `ERROR 1290`, por `secure_file_priv`.

Para obtener un **JSON válido**, junta todas las filas en un arreglo:

```sql
SELECT JSON_ARRAYAGG(JSON_OBJECT('id_libro', id_libro, 'titulo', titulo))
FROM libros
INTO OUTFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/libros.json'
FIELDS ESCAPED BY '';
```

Sin `JSON_ARRAYAGG` se escribe un objeto por línea, un formato llamado *JSON Lines*. Muchos programas lo rechazan.

En **PostgreSQL** las herramientas son `pg_dump` para respaldar, `psql` para restaurar un `.sql` y `pg_restore` para restaurar un archivo comprimido:

```bash
pg_dump -U postgres -Fc -f biblioteca.dump biblioteca
createdb -U postgres biblioteca_nueva
pg_restore -U postgres -d biblioteca_nueva biblioteca.dump
```

---

## 11. Usuarios y permisos

Un usuario de MySQL es un nombre **y** el lugar desde donde se conecta: `'ana'@'localhost'` y `'ana'@'%'` son dos usuarios distintos.

```sql
CREATE USER 'ana'@'localhost' IDENTIFIED BY 'una_clave_larga';
GRANT SELECT, INSERT ON biblioteca.* TO 'ana'@'localhost';
SHOW GRANTS FOR 'ana'@'localhost';
REVOKE INSERT ON biblioteca.* FROM 'ana'@'localhost';
ALTER USER 'ana'@'localhost' IDENTIFIED BY 'otra_clave';
DROP USER 'ana'@'localhost';
```

| Regla | Motivo |
|---|---|
| Da solo los permisos necesarios | Si roban la cuenta, el daño es menor |
| No uses `root` en tus programas | Puede borrar todas las bases |
| Evita `'%'` | Permite conectarse desde cualquier equipo |
| Un usuario por persona o programa | Se sabe quién hizo cada cosa |

Con `SHOW PROCESSLIST` ves quién está conectado y qué ejecuta. Con `KILL <id>` cierras una conexión.

Los permisos se practican en [Base de datos para aplicaciones, Unidad 3](../../../03-3er-cuatrimestre/Base-de-datos-para-aplicaciones/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

---

## 12. Índices y su mantenimiento

Un índice evita leer toda la tabla. Cómo se crean y cómo se lee `EXPLAIN` está en [Base de datos para aplicaciones](../../../03-3er-cuatrimestre/Base-de-datos-para-aplicaciones/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md). Aquí interesa **cuáles conservar**.

### Cardinalidad

Es cuántos valores distintos tiene la columna. **Cuanto más cerca esté del número de filas, mejor filtra el índice.**

Prueba con una tabla de 60 000 filas:

| Consulta | Valores distintos | Filas que lee con índice |
|---|---|---|
| `WHERE correo = '…'` | 60 000 | 1 |
| `WHERE estado = 'activo'` | 2 | Unas 29 500 |
| `WHERE correo = '…'`, sin índice | | Unas 59 000 |

El índice de `correo` es excelente. El de `estado` casi no ayuda.

```sql
SHOW INDEX FROM autores;      -- columna Cardinality
ANALYZE TABLE autores;        -- vuelve a calcular la cardinalidad
```

La cardinalidad de InnoDB es una estimación. Actualízala con `ANALYZE TABLE` antes de decidir.

### Cuándo quitar un índice

- **Nadie lo usa:** `SELECT * FROM sys.schema_unused_indexes;`
- **Está repetido:** `SELECT * FROM sys.schema_redundant_indexes;` Un índice en `(nacionalidad)` sobra si ya existe `(nacionalidad, fecha_nacimiento)`.
- **Empieza con la llave primaria:** un índice `(id_autor, fecha)` no aporta, porque `id_autor` ya identifica la fila.

Cada índice ocupa espacio y hace más lentos los `INSERT`, `UPDATE` y `DELETE`.

### Fragmentación

Al borrar y modificar muchas filas quedan huecos. `DATA_FREE` muestra ese espacio:

```sql
SELECT TABLE_NAME,
       ROUND(DATA_FREE / (DATA_LENGTH + INDEX_LENGTH) * 100, 2) AS porcentaje
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'biblioteca';
```

`OPTIMIZE TABLE` reconstruye la tabla. En InnoDB, MySQL responde `Table does not support optimize, doing recreate + analyze instead`: hace **lo mismo** que `ALTER TABLE … ENGINE=InnoDB`, y después actualiza las estadísticas.

| Porcentaje | Acción común |
|---|---|
| Menos de 10 % | Nada |
| 10 % a 30 % | `ANALYZE TABLE` y vigilar |
| Más de 30 % | `OPTIMIZE TABLE`, en un horario con poco uso |

Son valores de referencia. En tablas de pocos kilobytes el porcentaje no significa nada.

---

## 13. Monitoreo con Prometheus y Grafana

```mermaid
flowchart LR
    A["MySQL<br/>puerto 3306"] --> B["mysqld_exporter<br/>puerto 9104"] --> C["Prometheus<br/>puerto 9090"] --> D["Grafana<br/>puerto 3000"]
```

| Pieza | Qué hace |
|---|---|
| **Exportador** | Pregunta a MySQL su estado y lo publica en una página de texto |
| **Prometheus** | Lee esa página cada pocos segundos y guarda el historial |
| **Grafana** | Dibuja las gráficas y envía alertas |

**1. Usuario del exportador**, solo con permisos de lectura del estado:

```sql
CREATE USER 'exporter'@'localhost' IDENTIFIED BY 'una_clave_larga' WITH MAX_USER_CONNECTIONS 3;
GRANT PROCESS, REPLICATION CLIENT, SELECT ON *.* TO 'exporter'@'localhost';
```

**2. Archivo `my.cnf`** junto al exportador. No se sube a Git:

```ini
[client]
user=exporter
password=una_clave_larga
host=localhost
port=3306
```

**3. Iniciar el exportador:** `mysqld_exporter --config.my-cnf=my.cnf`. Compruébalo en `http://localhost:9104/metrics`.

**4. Agregarlo a `prometheus.yml`** y reiniciar Prometheus:

```yaml
scrape_configs:
  - job_name: mysql
    static_configs:
      - targets: ["localhost:9104"]
```

**5. En Grafana**, agrega Prometheus como origen de datos y crea los paneles.

| Qué vigilar | Métrica |
|---|---|
| ¿Está encendido? | `mysql_up` |
| Conexiones abiertas | `mysql_global_status_threads_connected` |
| Consultas por segundo | `rate(mysql_global_status_queries[5m])` |
| Consultas lentas | `rate(mysql_global_status_slow_queries[5m])` |

Grafana también puede conectarse directo a MySQL y mostrar datos del negocio, como el total de libros. Son dos usos distintos: uno vigila el servidor y el otro presenta información.

---

## 14. Glosario

| Término | Significado |
|---|---|
| **Backup** | Copia de seguridad |
| **Binlog** | Registro binario con todos los cambios del servidor |
| **Copia lógica** | Archivo con instrucciones SQL |
| **Copia física** | Duplicado de los archivos de datos |
| **Cardinalidad** | Cantidad de valores distintos en una columna indexada |
| **Fragmentación** | Espacio desperdiciado dentro de la tabla |
| **RPO** | Cuántos datos se pueden perder |
| **RTO** | Cuánto se puede tardar en recuperar el servicio |
| **Métrica** | Valor que se mide cada cierto tiempo |

---

## 15. Preguntas de repaso

<details>
<summary>Tienes la completa del domingo y las incrementales de lunes a miércoles. Se perdió la del martes. ¿Hasta qué día puedes recuperar?</summary>

Hasta el lunes. Las incrementales dependen de la anterior. Con diferenciales bastaría la del miércoles.
</details>

<details>
<summary>¿Por qué falla restaurar solo una copia incremental?</summary>

Porque contiene cambios, no la estructura. Las tablas se crean con la copia completa.
</details>

<details>
<summary>Respaldaste con <code>mysqldump empresa</code>. Al restaurar faltan los procedimientos. ¿Por qué?</summary>

Porque no se incluyen por omisión. Hace falta <code>--routines</code>, y <code>--events</code> para los eventos.
</details>

<details>
<summary>¿Qué puede salir mal si la copia diferencial llega hasta el final del registro binario?</summary>

Que incluya el borrado que se quiere corregir. Hay que detenerse antes, con <code>--stop-position</code>.
</details>

<details>
<summary>Un índice tiene cardinalidad 9 800 en una tabla de 10 000 filas. ¿Conviene borrarlo?</summary>

No por su cardinalidad: es casi única y filtra muy bien. Solo se borra si nadie lo usa o si está repetido.
</details>

<details>
<summary>¿Por qué un evento puede llevar semanas sin funcionar y nadie lo nota?</summary>

Porque sus errores solo se escriben en el registro de errores del servidor. Hay que revisar el resultado.
</details>

<details>
<summary>Exportaste un CSV con <code>INTO OUTFILE</code> y lo importas con <code>IGNORE 1 LINES</code>. ¿Qué pasa?</summary>

Se pierde el primer registro. <code>INTO OUTFILE</code> no escribe encabezado, así que la primera línea ya es un dato.
</details>

---

## 16. Para profundizar

- [mysqldump](https://dev.mysql.com/doc/refman/8.4/en/mysqldump.html) y [mysqlbinlog](https://dev.mysql.com/doc/refman/8.4/en/mysqlbinlog.html), en inglés.
- [Recuperación a un punto en el tiempo](https://dev.mysql.com/doc/refman/8.4/en/point-in-time-recovery-positions.html), en inglés.
- [Eventos de MySQL](https://dev.mysql.com/doc/refman/8.4/en/event-scheduler.html), en inglés.
- [LOAD DATA](https://dev.mysql.com/doc/refman/8.4/en/load-data.html), en inglés.
- [Exportador de MySQL para Prometheus](https://github.com/prometheus/mysqld_exporter), en inglés.
- [Primeros pasos con Grafana](https://grafana.com/docs/grafana/latest/getting-started/), en inglés.

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
