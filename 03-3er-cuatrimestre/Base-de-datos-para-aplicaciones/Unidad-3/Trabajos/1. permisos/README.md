# Permisos con GRANT

Investigación individual sobre el comando que da permisos en SQL, con un cuadro sinóptico y un script de práctica.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Explicar `GRANT` y los permisos que otorga | Cumple |
| Sintaxis y ejemplo | Cumple |
| Cuadro sinóptico | Cumple parcialmente, una descripción es incorrecta |
| Crear un usuario y darle permisos | No cumple |

## GRANT

Otorga permisos sobre un objeto de la base a un usuario o a un rol. Pertenece al DCL, el lenguaje de control de datos.

```sql
GRANT permisos ON objeto TO usuario_o_rol;

GRANT SELECT, INSERT ON employees TO user1;
```

| Permiso | Permite |
|---|---|
| `SELECT` | Ver los datos de una tabla o vista |
| `INSERT` | Agregar registros |
| `UPDATE` | Modificar los registros |
| `DELETE` | Eliminar registros |
| `ALTER` | Cambiar la estructura, por ejemplo agregar columnas |
| `CREATE` | Crear tablas, vistas o procedimientos |
| `DROP` | Eliminar objetos |
| `EXECUTE` | Ejecutar procedimientos |

![Cuadro sinóptico de GRANT: función, lenguaje DCL, ocho permisos, sintaxis y ejemplo](capturas/cuadro-sinoptico-grant.webp)

*Cuadro sinóptico del trabajo. La descripción de INSERT tiene un error, explicado abajo.*

## Ejecución

[privilegios.sql](privilegios.sql) crea un usuario. **No ejecutes la línea 3**: abre la cuenta `root` a cualquier equipo. La versión segura está en la revisión.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La investigación es correcta. El script no da permisos al usuario nuevo y deja el servidor menos seguro.
**Comprobado con:** lectura de la investigación, y prueba de `CREATE USER`, `GRANT` y `REVOKE` en MySQL 8.0.36.

### Lo que está bien

- Ubica a `GRANT` dentro del DCL.
- Explica cada permiso y las tres partes de la sintaxis.

### Errores y cómo corregirlos

> **Da todos los permisos a `root` desde cualquier lugar.** [privilegios.sql](privilegios.sql), línea 3.
> **Por qué está mal:** `'root'@'%'` acepta conexiones de cualquier equipo. Con la contraseña, cualquiera controla el servidor completo. En MySQL 8, si esa cuenta no existe, además responde `ERROR 1410`.
> **Cómo mejorarlo:** dar a cada usuario solo lo que necesita. `root` se usa únicamente desde `localhost`.
>
> ```sql
> CREATE USER 'usuario_prueba'@'localhost' IDENTIFIED BY '<escribe-una-contraseña>';
> GRANT SELECT, INSERT ON sakila.rental TO 'usuario_prueba'@'localhost';
> SHOW GRANTS FOR 'usuario_prueba'@'localhost';
> ```

> **El usuario nuevo no puede hacer nada.** [privilegios.sql](privilegios.sql), línea 1.
> **Por qué está mal:** se crea y no recibe ningún permiso. Puede conectarse, pero no ve las tablas.
> **Cómo mejorarlo:** agregar un `GRANT` para él, como arriba.

> **El cuadro describe `INSERT` como `SELECT`.**
> **Por qué está mal:** dice que permite «ver los datos». El texto de la investigación sí lo explica bien, así que parece un descuido al copiar.
> **Cómo mejorarlo:** «Permite agregar nuevos registros a una tabla».

### Mejoras opcionales

- Quitar `FLUSH PRIVILEGES`, que no hace falta después de `GRANT`.
- Agregar `REVOKE`, el comando contrario.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Usuarios](../../Guia%20de%20estudio%20-%20Teoria.md#2-usuarios)
- [Dar permisos con GRANT](../../Guia%20de%20estudio%20-%20Teoria.md#3-dar-permisos-con-grant)
- [Mínimo privilegio](../../Guia%20de%20estudio%20-%20Teoria.md#6-mínimo-privilegio)

[Volver a la materia](../../../README.md)
