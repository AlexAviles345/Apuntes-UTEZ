# Base de datos de una empresa: DDL y DML

Lleva a SQL la empresa que se modeló en la [Unidad 1](../../../Unidad-1/Trabajos/3.%20empresa-modelado/README.md): empleados, departamentos, dependientes, ubicaciones y proyectos.

## Objetivo

Crear las tablas con sus restricciones y llenarlas respetando las relaciones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Practicar `CREATE`, `INSERT` y restricciones | [base-empresa.sql](base-empresa.sql) y [base-empresa-2.sql](base-empresa-2.sql) | Cumple |
| Crear las tablas con claves primarias y foráneas | [ejercicio-dml.sql](ejercicio-dml.sql), líneas 10 a 80 | Cumple |
| Insertar empleados, dependientes, ubicaciones y departamentos | Ejercicios 1 a 4 | Cumple |
| Asignar supervisor, departamento y administrador | Ejercicios 5 a 7 | Cumple parcialmente |
| Guardar el historial de administradores | Ejercicio 8 | No cumple |
| Relacionar departamentos con ubicaciones | Ejercicio 9 | Cumple |
| Crear proyectos y asignar empleados | Ejercicios 10 a 12 | Cumple parcialmente |

## Cómo funciona

```mermaid
erDiagram
    DEPARTAMENTO |o--o{ EMPLEADO : "agrupa"
    EMPLEADO |o--o{ DEPARTAMENTO : "administra"
    EMPLEADO |o--o{ EMPLEADO : "supervisa"
    EMPLEADO |o--o{ DEPENDIENTE : "tiene"
    EMPLEADO ||--o{ ADMIN_HISTORICO : "aparece en"
    DEPARTAMENTO ||--o{ ADMIN_HISTORICO : "registra"
    DEPARTAMENTO ||--o{ DEPARTAMENTO_UBICACION : "opera en"
    UBICACION ||--o{ DEPARTAMENTO_UBICACION : "aloja"
    UBICACION |o--o{ PROYECTO : "se realiza en"
    EMPLEADO ||--o{ EMPLEADO_PROYECTO : "trabaja en"
    PROYECTO ||--o{ EMPLEADO_PROYECTO : "recibe"
```

`empleado` y `departamento` se necesitan entre sí: un empleado pertenece a un departamento y un departamento tiene un administrador. Ninguna puede crearse primero con todas sus claves. El script lo resuelve en tres pasos:

1. Crea `empleado` sin la clave foránea de departamento.
2. Crea `departamento`, que ya puede apuntar a `empleado`.
3. Agrega la clave que faltaba con `ALTER TABLE`, línea 40.

Con los datos pasa lo mismo. Primero se insertan con esas columnas vacías y después se completan con `UPDATE`.

### Una restricción en acción

En `base-empresa.sql`, el tercer `INSERT` usa un sueldo negativo a propósito. `CHECK (sueldo > 0)` lo rechaza y la tabla se queda con dos empleados.

## Ejecución

En Oracle, con la sesión en español:

```sql
ALTER SESSION SET NLS_DATE_FORMAT = 'DD/MON/YYYY' NLS_DATE_LANGUAGE = 'SPANISH';
```

Después ejecuta `ejercicio-dml.sql` completo. La primera vez, los `DROP TABLE` marcan ORA-00942 porque las tablas todavía no existen. Se puede ignorar.

`base-empresa.sql` y `base-empresa-2.sql` son prácticas previas. Usan los mismos nombres de tabla, así que conviene probarlas en otro esquema.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las tablas y sus relaciones están bien construidas. El historial no puede guardar al administrador actual y un empleado quedó como su propio supervisor.
**Comprobado con:** ejecución de los tres archivos en H2 en modo Oracle, antes y después de aplicar las correcciones.

### Lo que está bien

- Resuelve la dependencia circular entre empleado y departamento con `ALTER TABLE`.
- Nombra casi todas las restricciones. Un error con `check_sueldo` se entiende mejor que uno con un nombre automático.
- Usa claves compuestas en las tablas intermedias, así que no se repite la misma asignación.
- Separa nombres y apellidos, lo que facilita buscar y ordenar.

### Errores y cómo corregirlos

> **El empleado `emp002` se supervisa a sí mismo.** [ejercicio-dml.sql](ejercicio-dml.sql), línea 152.
> **Por qué está mal:** el `UPDATE` no tiene `WHERE` y cambia los cinco empleados, incluido el supervisor.
> **Cómo mejorarlo:** excluirlo.
>
> ```sql
> UPDATE empleado SET fk_supervisor = 'emp002' WHERE dni <> 'emp002';
> ```

> **`admin_historico` no puede guardar al administrador actual.** [ejercicio-dml.sql](ejercicio-dml.sql), líneas 173 a 190.
> **Por qué está mal:** `fecha_fin` es obligatoria y quien sigue en el puesto no la tiene. Además, la clave primaria une administrador y departamento, así que nadie puede volver a un cargo que ya tuvo. La tabla quedó vacía y el problema no se notó.
> **Cómo mejorarlo:** permitir `fecha_fin` vacía y usar la fecha de inicio en la clave.
>
> ```sql
> CREATE TABLE admin_historico (
>     fecha_inicio     DATE NOT NULL,
>     fecha_fin        DATE,
>     fk_administrador VARCHAR2(13) NOT NULL,
>     fk_departamento  VARCHAR2(10),
>     CONSTRAINT historico_pk PRIMARY KEY (fk_departamento, fecha_inicio),
>     CONSTRAINT historico_fechas_ck CHECK (fecha_fin IS NULL OR fecha_fin >= fecha_inicio),
>     CONSTRAINT historico_administrador_fk FOREIGN KEY (fk_administrador) REFERENCES empleado (dni),
>     CONSTRAINT historico_departamento_fk FOREIGN KEY (fk_departamento) REFERENCES departamento (num_departamento)
> );
> INSERT INTO admin_historico VALUES (DATE '2020-01-08', DATE '2021-01-08', 'emp001', '1');
> INSERT INTO admin_historico VALUES (DATE '2024-01-08', NULL, 'emp001', '1');
> ```

> **Quejas tiene un administrador de otro departamento.** [ejercicio-dml.sql](ejercicio-dml.sql), líneas 160 y 168.
> **Por qué está mal:** `emp004` trabaja en RH, pero administra Quejas. Las claves foráneas solo comprueban que el empleado exista.
> **Cómo mejorarlo:** asignar a `emp002`, que sí trabaja ahí. Esta consulta encuentra casos así:
>
> ```sql
> SELECT d.nombre, e.dni, e.fk_departamento
> FROM departamento d
> JOIN empleado e ON e.dni = d.fk_administrador
> WHERE e.fk_departamento <> d.num_departamento;
> ```

> **Se consultan tablas que todavía no existen.** [ejercicio-dml.sql](ejercicio-dml.sql), líneas 86, 88 y 89.
> **Por qué está mal:** `admin_historico`, `proyecto` y `empleado_proyecto` se crean más abajo. Al ejecutar el archivo completo, las tres consultas fallan con ORA-00942.
> **Cómo mejorarlo:** mover los `SELECT` al final.

> **Las fechas dependen del idioma de la sesión.** [ejercicio-dml.sql](ejercicio-dml.sql), líneas 97 a 127.
> **Por qué está mal:** `'14/AGO/1990'` es texto y Oracle lo convierte con la configuración de cada equipo. En una sesión en inglés, `AGO` no es un mes.
> **Cómo mejorarlo:** usar el literal de fecha, que siempre significa lo mismo: `DATE '1990-08-14'`.

> **Un proyecto no indica a qué departamento pertenece.** [ejercicio-dml.sql](ejercicio-dml.sql), líneas 204 a 214.
> **Por qué está mal:** el modelo de la Unidad 1 sí tenía esa relación y se perdió al pasar a tablas.
> **Cómo mejorarlo:**
>
> ```sql
> ALTER TABLE proyecto ADD fk_departamento VARCHAR2(10);
> ALTER TABLE proyecto ADD CONSTRAINT proyecto_departamento_fk
>     FOREIGN KEY (fk_departamento) REFERENCES departamento (num_departamento);
> ```

### Mejoras opcionales

- Limitar los valores de `sexo` con `CHECK (sexo IN ('H', 'M'))`. Ahora acepta cualquier letra.
- Hacer obligatorio `fk_empleado` en `dependiente`. Un dependiente sin empleado no tiene sentido.
- Escribir los números sin comillas: `1` en lugar de `'1'` para `id_dependiente`.
- Dejar `nombre2` fuera del `INSERT` cuando no hay. En Oracle, `''` se guarda como `NULL`.
- Terminar con `COMMIT`. Sin él, los datos se pierden si la sesión se cierra mal.
- Corregir el nombre `apllido1_not_null` en `base-empresa.sql`, línea 4.

## Conceptos para repasar

- [Crear y modificar tablas](../../Guia%20de%20estudio%20-%20Teoria.md#3-crear-y-modificar-tablas)
- [Insertar, actualizar y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#4-insertar-actualizar-y-borrar)
- [Fechas](../../Guia%20de%20estudio%20-%20Teoria.md#5-fechas)

[Volver a los trabajos](../README.md)
