# Álgebra relacional

Seis consultas con `JOIN` sobre la [base de datos de la empresa](../2.%20empresa-ddl-dml/README.md).

## Objetivo

Escribir cada consulta como expresión de álgebra relacional y como sentencia SQL.

| Ejercicio | Qué pide | Filas | Estado |
|---|---|---:|---|
| 1 | Empleados asignados a proyectos | 8 | Cumple parcialmente |
| 2 | Dependientes de empleados hombres | 4 | Cumple |
| 3 | `dni` de los empleados sin departamento | 0 | No cumple |
| 4 | Nombre completo de los dependientes de quienes trabajan en Recursos Humanos | 2 | Cumple |
| 5 | Administradores de Recursos Humanos y de Ventas | 1 | Cumple |
| 6 | Empleadas con dependientes nacidos después de 2015 | 0 | Cumple parcialmente |
| 1 a 6 | Expresión de álgebra relacional | | No cumple |

## Cómo funciona

Cada consulta combina las mismas tres ideas:

| Operación | Símbolo | En SQL |
|---|---|---|
| Elegir columnas | π | `SELECT columnas` |
| Elegir filas | σ | `WHERE condición` |
| Unir tablas | ⋈ | `JOIN … ON …` |

El ejercicio 4 une tres tablas para llegar del dependiente al nombre del departamento:

```mermaid
flowchart LR
    A[dependiente] -->|fk_empleado = dni| B[empleado]
    B -->|fk_departamento = num_departamento| C[departamento]
    C --> D[nombre = 'RH']
```

## Ejecución

1. Prepara la base con [ejercicio-dml.sql](../2.%20empresa-ddl-dml/ejercicio-dml.sql).
2. Ejecuta [ejercicios.sql](ejercicios.sql) en la misma sesión.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Tres consultas son correctas, dos se pueden equivocar con otros datos y una nunca devuelve filas. Faltan las expresiones de álgebra relacional.
**Comprobado con:** ejecución en H2 en modo Oracle, con los datos originales y con filas agregadas para poner a prueba cada condición.

### Lo que está bien

- Los `JOIN` usan las claves correctas.
- Escribe el nombre de la tabla antes de cada columna, así que no hay ambigüedad entre `nombre1` de empleado y de dependiente.
- El ejercicio 5 funciona aunque Ventas no exista en los datos.

### Errores y cómo corregirlos

> **El ejercicio 3 nunca devuelve filas.** [ejercicios.sql](ejercicios.sql), línea 10.
> **Por qué está mal:** comparar con `= null` nunca es verdadero, ni siquiera cuando la columna está vacía. Además revisa quién administra un departamento, y se pide quién no pertenece a ninguno. El resultado parece correcto porque los cinco empleados tienen departamento.
> **Cómo mejorarlo:** no hace falta unir tablas. El dato está en `empleado`.
>
> ```sql
> SELECT dni FROM empleado WHERE fk_departamento IS NULL;
> ```
>
> Al agregar un empleado sin departamento, esta consulta lo encuentra y la original no.

> **El ejercicio 1 repite empleados.** [ejercicios.sql](ejercicios.sql), línea 2.
> **Por qué está mal:** `JOIN` devuelve una fila por asignación. Quien está en dos proyectos sale dos veces: 8 filas para 5 empleados.
> **Cómo mejorarlo:** preguntar si existe al menos una asignación.
>
> ```sql
> SELECT e.* FROM empleado e
> WHERE EXISTS (SELECT 1 FROM empleado_proyecto ep WHERE ep.fk_empleado = e.dni);
> ```

> **El ejercicio 6 repite empleadas y depende del idioma.** [ejercicios.sql](ejercicios.sql), líneas 25 y 26.
> **Por qué está mal:** una empleada con dos hijos nacidos después de 2015 saldría dos veces. La fecha `'31/DIC/2015'` es texto y solo funciona en una sesión en español.
> **Cómo mejorarlo:**
>
> ```sql
> SELECT e.* FROM empleado e
> WHERE e.sexo = 'M'
>   AND EXISTS (SELECT 1 FROM dependiente d
>               WHERE d.fk_empleado = e.dni AND d.fecha_nacimiento >= DATE '2016-01-01');
> ```

> **Faltan las expresiones de álgebra relacional.**
> **Por qué está mal:** era la mitad del ejercicio.
> **Cómo mejorarlo:** agregarlas como en la tabla siguiente.

### Expresiones de álgebra relacional

| Ejercicio | Expresión |
|---|---|
| 1 | π <sub>empleado.*</sub> (empleado ⋈ <sub>dni = fk_empleado</sub> empleado_proyecto) |
| 2 | π <sub>dependiente.*</sub> (dependiente ⋈ <sub>fk_empleado = dni</sub> σ <sub>sexo = 'H'</sub> (empleado)) |
| 3 | π <sub>dni</sub> (σ <sub>fk_departamento IS NULL</sub> (empleado)) |
| 4 | π <sub>nombre1, nombre2, apellido1, apellido2</sub> (dependiente ⋈ <sub>fk_empleado = dni</sub> (empleado ⋈ <sub>fk_departamento = num_departamento</sub> σ <sub>nombre = 'RH'</sub> (departamento))) |
| 5 | π <sub>nombre1, nombre2, apellido1, apellido2</sub> (empleado ⋈ <sub>dni = fk_administrador</sub> σ <sub>nombre = 'RH' ∨ nombre = 'Ventas'</sub> (departamento)) |
| 6 | π <sub>empleado.*</sub> (σ <sub>sexo = 'M'</sub> (empleado) ⋈ <sub>dni = fk_empleado</sub> σ <sub>fecha_nacimiento > 31/12/2015</sub> (dependiente)) |

En la 4, los nombres son los del dependiente. En álgebra relacional no hay filas repetidas, así que las expresiones 1 y 6 no necesitan nada parecido a `EXISTS`.

### Ejercicio adicional

Se pide la fecha de nacimiento de los empleados que están en un proyecto y también administran un departamento, con el nombre «Cumpleaños de los jefes». No se entregó. Esta solución devuelve tres empleados: `emp001`, `emp003` y `emp004`.

```sql
SELECT fecha_nacimiento AS "Cumpleaños de los jefes"
FROM empleado
WHERE dni IN (SELECT fk_empleado FROM empleado_proyecto)
  AND dni IN (SELECT fk_administrador FROM departamento);
```

En álgebra relacional es una intersección (∩) de los `dni` que cumplen cada condición, unida con `empleado`.

### Mejoras opcionales

- Usar alias cortos: `e` para empleado y `d` para dependiente.
- Escribir `IN ('RH', 'Ventas')` en lugar de repetir la columna con `OR`.

## Conceptos para repasar

- [NULL](../../Guia%20de%20estudio%20-%20Teoria.md#6-null)
- [JOIN](../../Guia%20de%20estudio%20-%20Teoria.md#10-join)
- [Álgebra relacional](../../Guia%20de%20estudio%20-%20Teoria.md#11-álgebra-relacional)

[Volver a los trabajos](../README.md)
