# Normalización de una base escolar

Revisión en equipo de una base de datos de una escuela: qué tablas cumplen hasta la tercera forma normal, cuáles no y cómo corregirlas.

## Objetivo

Analizar cada tabla, decir si cumple 1FN, 2FN y 3FN con argumentos y proponer una solución cuando no cumple.

| Tabla | Atributos | Conclusión del equipo | Revisión |
|---|---|---|---|
| `PARENT INFORMATION` | ID, nombre y apellido de `Parent1` y `Parent2` | Cumple | Incorrecta |
| `STUDENT` | ID, nombre, apellido, año, correo, días trabajados, días libres, derecho a examen | No cumple 1FN | Correcta |
| `ACADEMIC SESSION` | ID, nombre | Cumple | Correcta |
| `COURSE` | ID, nombre | Cumple | Correcta |
| `STUDENT COURSE DETAIL` | Calificación por alumno y curso | Cumple | Correcta |
| `EXAM RESULT` | Calificación por alumno, curso y examen | Cumple | Correcta |
| `DEPARTMENT` | ID, nombre, jefe | Cumple | Correcta, con una mejora |
| `FACULTY`, docentes | ID, nombre, correo, fecha y hora de acceso | No cumple 1FN | Correcta |
| `FACULTY COURSE DETAIL` | Horas por docente y curso | Cumple | Correcta |
| `ONLINE` y `SEATED` | Curso en línea o presencial | Cumple | Correcta |
| `EXAM` | ID, tipo, fecha, nombre, descripción | No cumple 3FN | Correcta, con la relación invertida |

## Cómo funciona

El equipo propuso tres cambios.

**`STUDENT`.** Los correos pasan a `STUDENT CONTACT`. Los días y el derecho a examen dependen de cada sesión académica, así que van en una tabla de intersección.

```mermaid
erDiagram
    STUDENT ||--o{ STUDENT_CONTACT : "tiene"
    STUDENT ||--o{ STUDENT_SESSION : "tiene"
    ACADEMIC_SESSION ||--o{ STUDENT_SESSION : "tiene"
    STUDENT {
        int id PK
        string first_name
        string last_name
        int registration_year
    }
    STUDENT_CONTACT {
        int id PK
        string email
    }
    STUDENT_SESSION {
        int working_days
        int days_off
        string exam_eligibility "opcional"
    }
    ACADEMIC_SESSION {
        int id PK
        string name
    }
```

**`FACULTY`.** Cada acceso se guarda en `FACULTY LOGIN`, porque un docente entra varias veces.

**`EXAM`.** El nombre y la descripción dependen del tipo de examen, y pasan a `TYPE EXAM`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Encuentra las tres tablas con problemas más claros. Una tabla se aprobó por error y dos soluciones necesitan ajustes.
**Comprobado con:** búsqueda de las dependencias de cada tabla y lectura de las relaciones propuestas en los dos sentidos.

### Lo que está bien

- Cada conclusión tiene un argumento por forma normal.
- Al mover los días a la sesión académica, también se conserva el historial del alumno.
- En las tablas con clave compuesta revisa que el atributo dependa de toda la clave.

### Errores y cómo corregirlos

> **`PARENT INFORMATION` no cumple 1FN.**
> **Por qué está mal:** `Parent1` y `Parent2` son el mismo dato repetido en columnas. Un alumno con tres tutores no cabe, y buscar a una persona obliga a revisar las dos columnas.
> **Cómo mejorarlo:** una fila por persona, con una tabla que la une con sus alumnos y el parentesco.

> **La relación entre `EXAM` y `TYPE EXAM` está al revés.**
> **Por qué está mal:** el dibujo dice que un examen tiene varios tipos y que el tipo depende del examen. Así, el nombre y la descripción se repetirían en cada examen, que es lo que se quería evitar.
> **Cómo mejorarlo:** un tipo tiene varios exámenes, y `EXAM` guarda la clave del tipo.

> **`FACULTY LOGIN` no admite dos accesos el mismo día.**
> **Por qué está mal:** su clave es el docente y `Login Date`. `Login Time` quedó fuera, y un segundo acceso ese día repite la clave.
> **Cómo mejorarlo:** incluir la hora en la clave o guardar las dos en una sola columna de fecha y hora.

> **«Los atributos no pueden tener valores repetidos» no es lo que dice la 1FN.**
> **Por qué está mal:** un valor sí puede aparecer en muchas filas, como el año de ingreso. Lo que se prohíbe es que **una celda** tenga varios valores.
> **Cómo mejorarlo:** «un alumno puede tener varios correos y la columna solo admite uno».

```mermaid
erDiagram
    TUTOR ||--o{ ALUMNO_TUTOR : "es responsable en"
    STUDENT ||--o{ ALUMNO_TUTOR : "tiene"
    TYPE_EXAM ||--o{ EXAM : "clasifica"
    FACULTY ||--o{ FACULTY_LOGIN : "registra"
    ALUMNO_TUTOR {
        int student_id PK, FK
        int tutor_id PK, FK
        string parentesco
    }
    EXAM {
        int id PK
        date start_date "opcional"
        int type_id FK
    }
    FACULTY_LOGIN {
        int faculty_id PK, FK
        datetime login_at PK
    }
```

### Mejoras opcionales

- La sección de `FACULTY` lleva el título `ACADEMIC SESSION`. Además, *faculty* se tradujo como «facultad», y aquí significa «docentes».
- En `DEPARTMENT`, `Head` puede ser una clave foránea hacia `FACULTY` en lugar de texto.
- Si el derecho a examen se calcula con los días trabajados, no hace falta guardarlo.

## Conceptos para repasar

- [Primera forma normal](../../Guia%20de%20estudio%20-%20Teoria.md#8-primera-forma-normal)
- [Tercera forma normal](../../Guia%20de%20estudio%20-%20Teoria.md#10-tercera-forma-normal)
- [Resolver relaciones de varios a varios](../../Guia%20de%20estudio%20-%20Teoria.md#2-resolver-relaciones-de-varios-a-varios)

[Volver a los trabajos](../README.md)
