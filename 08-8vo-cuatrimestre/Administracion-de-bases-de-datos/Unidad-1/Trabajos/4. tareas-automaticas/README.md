# Tareas automáticas con archivos por lotes y eventos

Seis archivos `.bat` que ejecutan tareas de MySQL desde Windows y tres eventos que se ejecutan dentro del servidor.

## Objetivo

Automatizar respaldos, inserciones y consultas, para que no dependan de que alguien se acuerde.

| Requisito | Dónde | Estado |
|---|---|---|
| Copia completa con un doble clic | [biblioteca_full.bat](lotes/biblioteca_full.bat), [empleados_full.bat](lotes/empleados_full.bat) | Cumple parcialmente |
| Insertar desde un archivo | [insertar_alerta.bat](lotes/insertar_alerta.bat), [insertar_empleado.bat](lotes/insertar_empleado.bat) | Cumple |
| Consultar y guardar el resultado | [consultar_autores.bat](lotes/consultar_autores.bat), [consultar_empleados.bat](lotes/consultar_empleados.bat) | Cumple |
| Evento que agrega alertas | [1-alerta-cada-minuto.sql](eventos/1-alerta-cada-minuto.sql) | Cumple |
| Evento que copia empleados cada día | [2-respaldo-de-empleados.sql](eventos/2-respaldo-de-empleados.sql) | **No funciona** |
| Evento que cambia un estado cada 5 minutos | [3-cambio-de-estado.sql](eventos/3-cambio-de-estado.sql) | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    P["Programador de tareas<br/>de Windows"] --> B["Archivo .bat"] --> C["mysql o mysqldump"] --> M[("MySQL")]
    E["event_scheduler"] --> V["Evento"] --> M
```

| Usa un `.bat` cuando | Usa un evento cuando |
|---|---|
| Hay que crear archivos, como un respaldo | Solo se cambian datos dentro de la base |
| Intervienen otros programas | Debe funcionar sin depender del sistema operativo |

En los `.bat`, `^` indica que el comando sigue en la siguiente línea. La opción `-e` ejecuta una instrucción y termina.

## Ejecución

1. Carga antes la [base biblioteca](../1.%20base-de-datos-biblioteca/biblioteca.sql) y la [base empleados](../2.%20copias-de-seguridad/empleados.sql).
2. Cambia `TU_CONTRASENA` en cada `.bat`.
3. Crea una carpeta `respaldos` dentro de `lotes`.
4. Agrega la carpeta `bin` de MySQL a la variable `PATH` y haz doble clic en el archivo.

Los eventos se abren y se ejecutan en MySQL Workbench.

### Configuración modificada

La contraseña y las rutas del equipo se cambiaron por `TU_CONTRASENA` y por la carpeta del propio archivo. El correo de ejemplo usa `example.com`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36. Los eventos se ejecutaron con intervalos de segundos.

### Lo que está bien

- La consulta une dos tablas y guarda el resultado en un archivo.
- El primer evento termina solo, con `ENDS`. Así una prueba no se queda activa para siempre.
- Usa `DELIMITER` para escribir varias instrucciones dentro del evento.

### Errores y cómo corregirlos

> **El evento de respaldo falla siempre.** [2-respaldo-de-empleados.sql](eventos/2-respaldo-de-empleados.sql#L32), línea 32.
> **Por qué está mal:** consulta `empleados_respaldo.empleados`, es decir, una **base** llamada `empleados_respaldo`. Lo que existe es una **tabla** con ese nombre dentro de `empleados`. MySQL crea el evento sin avisar y el fallo solo aparece en el registro de errores: `Unknown database 'empleados_respaldo'`. La tabla quedó con 0 filas.
> **Cómo mejorarlo:** cambiar la línea por `FROM empleados_respaldo er`. Con eso copió los 26 empleados.

> **Falla cuando un empleado cambia.** [2-respaldo-de-empleados.sql](eventos/2-respaldo-de-empleados.sql#L24-L39), líneas 24 a 39.
> **Por qué está mal:** aun corregido, si cambia el celular de alguien, el registro ya no coincide y se intenta insertar otra vez con el mismo `empleado_id`. Aparece `ERROR 1062: Duplicate entry '2'`.
> **Cómo mejorarlo:** insertar o actualizar, según el caso:
>
> ```sql
> INSERT INTO empleados_respaldo
>   (empleado_id, nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento)
> SELECT * FROM (
>   SELECT empleado_id, nombre, apellidos, email, celular, fecha_contrato, id_puesto, salario, id_departamento
>   FROM empleados
> ) AS n
> ON DUPLICATE KEY UPDATE
>   nombre = n.nombre, apellidos = n.apellidos, email = n.email, celular = n.celular,
>   fecha_contrato = n.fecha_contrato, id_puesto = n.id_puesto, salario = n.salario,
>   id_departamento = n.id_departamento;
> ```

> **El archivo se detiene en la primera línea.** [2-respaldo-de-empleados.sql](eventos/2-respaldo-de-empleados.sql#L1-L2), líneas 1 y 2.
> **Por qué está mal:** `DROP EVENT` está antes de `USE empleados`. Sin una base elegida aparece `ERROR 1046: No database selected`.
> **Cómo mejorarlo:** invertir las dos líneas.

> **Una tabla en la misma base no es una copia de seguridad.**
> **Por qué está mal:** si se borra la base o falla el disco, la copia se pierde también.
> **Cómo mejorarlo:** programar el `.bat` de `mysqldump` y guardar el archivo en otro equipo.

> **Cada respaldo borra el anterior y no avisa si falla.** [biblioteca_full.bat](lotes/biblioteca_full.bat#L7), línea 7.
> **Por qué está mal:** el nombre del archivo es fijo. Si `mysqldump` falla, el respaldo bueno se reemplaza por uno vacío.
> **Cómo mejorarlo:** poner la fecha en el nombre y revisar `errorlevel`. El archivo completo está en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#9-automatizar-desde-el-sistema-operativo).

> **La contraseña de `root` está escrita en el archivo.** Los seis `.bat`.
> **Por qué está mal:** la puede leer cualquiera que abra el archivo, y con ella controla todo el servidor.
> **Cómo mejorarlo:** crear un usuario solo para respaldos y guardar su contraseña con `mysql_config_editor`.

### Mejoras opcionales

- Quitar `pause` antes de programar la tarea. Sin nadie que presione una tecla, se queda abierta.
- Usar `TINYINT(1)` para `status` en el evento 3. Es texto y se compara con un número.
- Darle otro nombre a ese evento: `evento_alertas_prueba` no describe lo que hace.

## Conceptos para repasar

- [Automatizar dentro de MySQL](../../Guia%20de%20estudio%20-%20Teoria.md#8-automatizar-dentro-de-mysql)
- [Automatizar desde el sistema operativo](../../Guia%20de%20estudio%20-%20Teoria.md#9-automatizar-desde-el-sistema-operativo)

[Volver a los trabajos](../README.md)
