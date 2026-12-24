# Unidad 3 — Seguridad en bases de datos

Proteger una base de datos es decidir quién entra, qué puede hacer y qué pasa si alguien obtiene los archivos. Esta guía cubre usuarios, permisos y cifrado.

## Tabla de Contenidos

1. [Qué se protege](#1-qué-se-protege)
2. [Usuarios](#2-usuarios)
3. [Dar permisos con GRANT](#3-dar-permisos-con-grant)
4. [Quitar permisos con REVOKE](#4-quitar-permisos-con-revoke)
5. [Roles](#5-roles)
6. [Mínimo privilegio](#6-mínimo-privilegio)
7. [Cifrado](#7-cifrado)
8. [Preguntas de repaso](#8-preguntas-de-repaso)
9. [Para profundizar](#9-para-profundizar)

Los ejemplos se probaron en MySQL 8.0 con la base Sakila.

---

## 1. Qué se protege

| Principio | Significado | Se cuida con |
|---|---|---|
| Confidencialidad | Solo la ve quien debe | Usuarios, permisos, cifrado |
| Integridad | Nadie la altera sin permiso | Permisos, restricciones, transacciones |
| Disponibilidad | Está cuando se necesita | Respaldos y monitoreo |

---

## 2. Usuarios

En MySQL un usuario es un **nombre y un equipo de origen**. `'ana'@'localhost'` y `'ana'@'%'` son cuentas distintas.

```sql
CREATE USER 'ana'@'localhost' IDENTIFIED BY 'una-clave-larga-de-ejemplo';
```

| Origen | Desde dónde puede entrar |
|---|---|
| `'localhost'` | El mismo servidor |
| `'192.168.1.%'` | Esa red |
| `'%'` | Cualquier lugar. Conviene evitarlo |

```sql
-- Cambiar la contraseña, con vencimiento y bloqueo tras cinco intentos
ALTER USER 'ana'@'localhost' IDENTIFIED BY 'otra-clave-larga'
    PASSWORD EXPIRE INTERVAL 90 DAY
    FAILED_LOGIN_ATTEMPTS 5 PASSWORD_LOCK_TIME 1;

ALTER USER 'ana'@'localhost' ACCOUNT LOCK;   -- bloquear sin borrar
DROP USER 'ana'@'localhost';                 -- borrar
```

Un usuario nuevo puede conectarse, pero no ve ninguna tabla hasta recibir permisos.

---

## 3. Dar permisos con GRANT

`GRANT` pertenece al **DCL** (*Data Control Language*), el grupo de SQL que controla el acceso.

```sql
GRANT permisos ON objeto TO usuario;
```

| Permiso | Permite |
|---|---|
| `SELECT` | Leer datos |
| `INSERT` | Agregar filas |
| `UPDATE` | Modificar filas |
| `DELETE` | Borrar filas |
| `CREATE`, `ALTER`, `DROP` | Crear, cambiar y eliminar tablas |
| `EXECUTE` | Ejecutar procedimientos |
| `ALL PRIVILEGES` | Todos los anteriores y otros más |

| Alcance | Se escribe |
|---|---|
| Todo el servidor | `ON *.*` |
| Una base | `ON sakila.*` |
| Una tabla | `ON sakila.film` |
| Una columna | `UPDATE (rental_rate) ON sakila.film` |

```sql
GRANT SELECT, INSERT ON sakila.rental TO 'ana'@'localhost';
SHOW GRANTS FOR 'ana'@'localhost';
```

- `WITH GRANT OPTION` permite que el usuario reparta sus permisos a otros. Casi nunca hace falta.
- `FLUSH PRIVILEGES` **no** se necesita después de `GRANT` ni de `CREATE USER`. Solo si se modifican a mano las tablas de `mysql`.
- Desde MySQL 8.0, `GRANT` ya no crea al usuario. Si no existe, marca el error 1410.

**Proteger columnas con una vista.** Se da permiso sobre la vista y no sobre la tabla:

```sql
CREATE VIEW clientes_publico AS SELECT customer_id, first_name FROM customer;
GRANT SELECT ON sakila.clientes_publico TO 'ana'@'localhost';
```

Ana puede leer los nombres. Si intenta leer el correo en la tabla, recibe `SELECT command denied to user`.

---

## 4. Quitar permisos con REVOKE

```sql
REVOKE INSERT ON sakila.rental FROM 'ana'@'localhost';
```

`REVOKE` quita exactamente lo que se dio con `GRANT`, en el mismo alcance. Si el permiso se dio sobre `sakila.*`, no se puede quitar solo para una tabla.

SQL Server tiene además `DENY`, que prohíbe algo aunque otro permiso lo conceda.

---

## 5. Roles

Un rol es un grupo de permisos con nombre. Evita repetir los mismos `GRANT` con cada persona.

```sql
CREATE ROLE 'consulta';
GRANT SELECT ON sakila.* TO 'consulta';

GRANT 'consulta' TO 'ana'@'localhost';
SET DEFAULT ROLE 'consulta' TO 'ana'@'localhost';
```

Sin `SET DEFAULT ROLE`, el usuario tiene el rol pero no está activo al conectarse.

---

## 6. Mínimo privilegio

Cada cuenta debe tener solo los permisos que necesita.

| Cuenta | Permisos |
|---|---|
| Aplicación web | `SELECT`, `INSERT`, `UPDATE`, `DELETE` sobre su base |
| Reportes | `SELECT` |
| Respaldos | `SELECT`, `SHOW VIEW`, `TRIGGER` |
| Administración | Todos, solo para tareas de mantenimiento |

**Errores comunes**

- Conectar la aplicación con `root`. Un solo descuido en el código da acceso a todo el servidor.
- Compartir una cuenta entre varias personas. No se sabe quién hizo cada cambio.
- Escribir la contraseña en el código o en un script que se sube a un repositorio.
- Permitir `root` desde `'%'`.

---

## 7. Cifrado

| Qué se cifra | Protege contra | Cómo |
|---|---|---|
| La conexión | Quien escucha la red | TLS. `REQUIRE SSL` al crear el usuario |
| Los archivos | Quien roba el disco o un respaldo | Cifrado de tablas o del disco |
| Una columna | Quien puede leer la tabla | `AES_ENCRYPT` o cifrado en la aplicación |

```sql
SELECT CAST(AES_DECRYPT(AES_ENCRYPT('dato', 'llave'), 'llave') AS CHAR);   -- dato
```

La llave no debe guardarse en la misma base: quien obtenga la base tendría las dos cosas.

**Las contraseñas no se cifran, se les aplica un hash lento con sal.** El cifrado se puede revertir. `MD5`, `SHA1` y `SHA2` son demasiado rápidos: permiten probar millones de contraseñas por segundo. Se calcula en la aplicación con PBKDF2, bcrypt o Argon2. Hay un ejemplo en [Cifrado y encriptación](../../Aplicaciones-web/Unidad-1/Trabajos/2.%20cifrado-y-encriptacion/README.md#guardar-una-contraseña).

---

## 8. Preguntas de repaso

<details>
<summary>1. ¿Qué permisos darías a un usuario que solo hace reportes?</summary>

`SELECT`, y solo sobre las tablas o vistas que necesita.

</details>

<details>
<summary>2. ¿<code>'ana'@'localhost'</code> y <code>'ana'@'%'</code> son el mismo usuario?</summary>

No. Son cuentas separadas, con contraseña y permisos propios.

</details>

<details>
<summary>3. ¿Cómo permites ver los nombres de los clientes sin mostrar sus correos?</summary>

Con una vista que no incluya el correo y permiso solo sobre ella. También se puede dar `SELECT (first_name)` sobre esa columna.

</details>

<details>
<summary>4. Asignas un rol y el usuario sigue sin acceso. ¿Qué falta?</summary>

Activarlo con `SET DEFAULT ROLE`, y que el usuario vuelva a conectarse.

</details>

<details>
<summary>5. ¿Por qué no guardar contraseñas con <code>AES_ENCRYPT</code>?</summary>

Quien consiga la llave las recupera todas. Con un hash no se pueden revertir.

</details>

---

## 9. Para profundizar

- [GRANT en MySQL](https://dev.mysql.com/doc/refman/8.0/en/grant.html)
- [Roles en MySQL](https://dev.mysql.com/doc/refman/8.0/en/roles.html)
- [Administrar contraseñas en MySQL](https://dev.mysql.com/doc/refman/8.0/en/password-management.html)
- [Seguridad en bases de datos, de OWASP](https://cheatsheetseries.owasp.org/cheatsheets/Database_Security_Cheat_Sheet.html)

[Volver a la materia](../README.md)
