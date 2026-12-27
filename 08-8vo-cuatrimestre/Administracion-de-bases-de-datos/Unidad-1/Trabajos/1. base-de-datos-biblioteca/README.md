# Base de datos de una biblioteca

Crea la base `biblioteca` con cinco tablas y sus registros. Se usa en casi todas las prácticas de la materia.

## Objetivo

Tener una base relacional propia para practicar respaldos, eventos, índices y migración.

| Requisito | Dónde | Estado |
|---|---|---|
| Tablas de autores, libros, miembros, préstamos y alertas | [biblioteca.sql](biblioteca.sql) | Cumple |
| Relaciones con llaves foráneas | `libros` y `prestamos` | Cumple |
| Registros de ejemplo | Final del archivo | Cumple parcialmente: hay datos incorrectos |

## Cómo funciona

```mermaid
erDiagram
    autores ||--o{ libros : escribe
    libros ||--o{ prestamos : "se presta en"
    miembros ||--o{ prestamos : pide
    alertas {
        int id_alerta PK
        varchar mensaje
        date fecha
    }
    autores {
        int id_autor PK
        varchar nombre
        varchar nacionalidad
        date fecha_nacimiento
    }
    libros {
        int id_libro PK
        varchar titulo
        varchar genero
        date fecha_publicacion
        int id_autor FK
        int num_paginas
        varchar estado
    }
    miembros {
        int id_miembro PK
        varchar nombre
        varchar direccion
        varchar telefono
        varchar email
        date fecha_registro
    }
    prestamos {
        int id_prestamo PK
        int id_libro FK
        int id_miembro FK
        date fecha_prestamo
        date fecha_devolucion
    }
```

`alertas` no se relaciona con otras tablas. Guarda los mensajes que escriben los [eventos](../4.%20tareas-automaticas/README.md).

## Ejecución

Necesitas MySQL 8.0 o posterior.

```bash
mysql -u root -p --default-character-set=utf8mb4 < biblioteca.sql
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36; el archivo crea las cinco tablas y los 25 registros sin errores.

### Lo que está bien

- Cada tabla tiene llave primaria y las relaciones usan `FOREIGN KEY`.
- Crea primero las tablas que no dependen de otras.
- Los nombres son claros y consistentes.

### Errores y cómo corregirlos

> **No se puede registrar un préstamo que sigue abierto.** [biblioteca.sql](biblioteca.sql#L39), línea 39.
> **Por qué está mal:** `fecha_devolucion` es `NOT NULL`. Al prestar un libro todavía no se sabe cuándo regresa, así que habría que inventar la fecha. Tampoco se puede consultar qué libros están prestados.
> **Cómo mejorarlo:** guardar por separado la fecha límite y la devolución real:
>
> ```sql
> fecha_limite DATE NOT NULL,
> fecha_devolucion DATE NULL
> ```

> **Datos incorrectos.** [biblioteca.sql](biblioteca.sql#L53-L69), líneas 53 a 69.
> **Por qué está mal:** George Orwell y J. K. Rowling aparecen como mexicanos, y son británicos. Isabel Allende es chilena. En un registro dice «Colombia», que es un país, y en los demás hay gentilicios. También hay títulos como «Computación» asignados a Jane Austen.
> **Cómo mejorarlo:** corregir los registros y guardar siempre el mismo tipo de dato: país o gentilicio, pero no los dos.

> **Las alertas pierden la hora.** [biblioteca.sql](biblioteca.sql#L48), línea 48.
> **Por qué está mal:** la columna es `DATE` y los eventos escriben cada minuto con `NOW()`. Todas quedan con el mismo valor.
> **Cómo mejorarlo:** `fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP`.

### Mejoras opcionales

- Hacer único el `email` de los miembros.
- Permitir más de 10 caracteres en `telefono`: con lada y guiones no cabe.
- Mover `genero` a su propia tabla. Hoy se repite como texto, con y sin mayúscula.

## Conceptos para repasar

- [Copia completa con mysqldump](../../Guia%20de%20estudio%20-%20Teoria.md#5-copia-completa-con-mysqldump)
- Llaves foráneas y valores nulos

[Volver a los trabajos](../README.md)
