# Modelado de una empresa

Diseño individual de la base de datos de una empresa con departamentos, proyectos y empleados. Incluye el modelo conceptual y el modelo lógico hecho en MySQL Workbench.

![Modelo lógico con las tablas DEPARTMENT, PROJECT, EMPLOYEE, EMPLOYEE_has_PROJECT y EMPLOYEE_has_EMPLOYEE](imagenes/01-modelo-logico.webp)

## Objetivo

Representar estos requisitos en un modelo conceptual y uno lógico:

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Departamentos con nombre y número únicos | `DEPARTMENT` | Cumple parcialmente |
| Un empleado administra cada departamento, desde una fecha | `Name Administrator` y `Administration Start Date` | No cumple |
| Un departamento puede tener varias ubicaciones | `Location` | No cumple |
| Proyectos con nombre, número y una ubicación, controlados por un departamento | `PROJECT` | Cumple parcialmente |
| Empleados con sus datos y un departamento | `EMPLOYEE` | Cumple |
| Horas semanales de cada empleado en cada proyecto | `EMPLOYEE_has_PROJECT` | Cumple |
| Supervisor directo de cada empleado | No aparece | Pendiente |
| Familiares dependientes, con nombre, sexo, nacimiento y parentesco | `EMPLOYEE_has_EMPLOYEE` | No cumple |

## Modelo conceptual

**Entidades:** Empresa, Empleado y Proyectos de empresa.

**Relaciones:**

- Un departamento puede tener varias ubicaciones.
- Un departamento controla varios proyectos.
- Un empleado pertenece a un departamento, pero puede trabajar en proyectos de otros.
- Un empleado puede tener personas a su cargo. De cada una se guarda nombre, sexo, fecha de nacimiento y parentesco.

## Modelo lógico

El archivo [modelo-empresa.mwb](modelo-empresa.mwb) se abre y se edita con MySQL Workbench.

- `DEPARTMENT` se une a `PROJECT` y a `EMPLOYEE` con relaciones 1:M.
- `EMPLOYEE_has_PROJECT` resuelve la relación de varios a varios y guarda las horas.
- Workbench dibuja en rojo las claves foráneas que forman parte de la clave primaria.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los empleados, los proyectos y las horas quedan bien. Los dependientes, el supervisor, el administrador y las ubicaciones necesitan otro diseño.
**Comprobado con:** revisión del diagrama contra cada requisito. El modelo corregido se convirtió en tablas en el [ejercicio de SQL](../../../Unidad-3/Trabajos/2.%20empresa-ddl-dml/README.md) de la Unidad 3.

### Lo que está bien

- Las horas están en la tabla de intersección, donde deben ir: dependen del empleado y del proyecto.
- Guarda la fecha de nacimiento y no la edad.
- Cada relación tiene un nombre en los dos sentidos.

### Errores y cómo corregirlos

> **Los dependientes se modelaron como una relación entre dos empleados.** `EMPLOYEE_has_EMPLOYEE`.
> **Por qué está mal:** un hijo o un padre no es empleado. Con este diseño, para registrar a un dependiente tendría que existir otro empleado que lo represente.
> **Cómo mejorarlo:** crear la entidad `DEPENDIENTE`, con una relación 1:M desde el empleado.

> **Falta el supervisor.**
> **Por qué está mal:** es un requisito y ninguna columna lo guarda. La relación entre empleados que sí existe se usó para los dependientes.
> **Cómo mejorarlo:** agregar en `EMPLEADO` la columna `supervisor_id`, una clave foránea opcional hacia la misma tabla.

> **El administrador se guarda como texto.** `Name Administrator`.
> **Por qué está mal:** nada garantiza que ese nombre sea de un empleado. Dos personas pueden llamarse igual, y si se corrige el nombre en `EMPLOYEE`, aquí queda el anterior.
> **Cómo mejorarlo:** guardar `administrador_id`, clave foránea hacia `EMPLEADO`.

> **Un departamento solo admite una ubicación.** `Location`.
> **Por qué está mal:** el requisito permite varias. Escribirlas en la misma celda, separadas por comas, incumple la primera forma normal.
> **Cómo mejorarlo:** crear `UBICACION_DEPARTAMENTO`, con una fila por ubicación.

> **El departamento forma parte de la clave de empleados y proyectos.**
> **Por qué está mal:** `idEMPLOYEE` ya identifica al empleado. Al incluir el departamento, la clave se copia en las demás tablas, y `EMPLOYEE_has_PROJECT` termina con cuatro columnas. Además, si alguien cambia de departamento, cambia su clave y hay que actualizar todas sus asignaciones.
> **Cómo mejorarlo:** usar una relación que no identifica, la línea punteada de Workbench. El departamento queda como clave foránea normal.

> **Nada obliga a que los datos existan o no se repitan.**
> **Por qué está mal:** los rombos vacíos indican columnas opcionales. Se podría guardar un empleado sin nombre o dos departamentos con el mismo número.
> **Cómo mejorarlo:** marcar `NOT NULL` en los datos obligatorios y `UNIQUE` en el nombre y el número de departamentos y proyectos, y en el DNI.

### Modelo corregido

```mermaid
erDiagram
    DEPARTAMENTO ||--|{ UBICACION_DEPARTAMENTO : "se ubica en"
    DEPARTAMENTO ||--o{ PROYECTO : "controla"
    DEPARTAMENTO ||--o{ EMPLEADO : "emplea a"
    EMPLEADO ||--o| DEPARTAMENTO : "administra"
    EMPLEADO |o--o{ EMPLEADO : "supervisa a"
    EMPLEADO ||--o{ DEPENDIENTE : "tiene"
    EMPLEADO ||--o{ ASIGNACION : "trabaja en"
    PROYECTO ||--o{ ASIGNACION : "ocupa"
    DEPARTAMENTO {
        int numero PK
        string nombre UK
        int administrador_id FK
        date inicio_administracion
    }
    UBICACION_DEPARTAMENTO {
        int departamento_numero PK, FK
        string ubicacion PK
    }
    EMPLEADO {
        int id PK
        string dni UK
        string nombre
        string direccion
        decimal sueldo
        char sexo
        date fecha_nacimiento
        int departamento_numero FK
        int supervisor_id FK "opcional"
    }
    PROYECTO {
        int numero PK
        string nombre UK
        string ubicacion
        int departamento_numero FK
    }
    ASIGNACION {
        int empleado_id PK, FK
        int proyecto_numero PK, FK
        decimal horas_semanales
    }
    DEPENDIENTE {
        int empleado_id PK, FK
        string nombre PK
        char sexo
        date fecha_nacimiento
        string parentesco
    }
```

Un proyecto puede tener empleados de otros departamentos. Por eso `ASIGNACION` no guarda el departamento.

### Mejoras opcionales

- Cambiar `DOUBLE` por `DECIMAL(10,2)` en el sueldo. `DOUBLE` es aproximado y no conviene para dinero.
- Corregir `Firts Name` y usar nombres sin espacios.
- En el modelo conceptual, listar también `Departamento` y `Dependiente`: las relaciones los mencionan, pero no aparecen como entidades. `Empresa` sobra, porque hay una sola y no se registra en ninguna tabla.

## Conceptos para repasar

- [Entidades y atributos](../../Guia%20de%20estudio%20-%20Teoria.md#7-entidades-y-atributos)
- [Relaciones](../../Guia%20de%20estudio%20-%20Teoria.md#9-relaciones)
- [Relaciones que identifican](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#1-relaciones-que-identifican)

[Volver a los trabajos](../README.md)
