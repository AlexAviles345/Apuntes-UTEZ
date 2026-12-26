# MySQL en EC2

Práctica para instalar una base de datos dentro de un servidor de EC2 y conectarse desde otro equipo. Se entregó dos veces: la primera con MySQL y la corregida con MariaDB, que usa los mismos comandos.

## Objetivo

| Requisito | Estado |
|---|---|
| Crear la instancia y sus reglas | Cumple |
| Instalar el servidor de base de datos | Cumple |
| Proteger la instalación | Cumple parcialmente |
| Conectarse desde DataGrip | Cumple |

## Cómo se hace

Estos pasos son para **Amazon Linux 2023**. La práctica usó Amazon Linux 2, donde el paquete se llama `mariadb-server`.

1. Crea la instancia. Permite los puertos 22 y 3306 **solo desde tu IP**.
2. Conéctate:

   ```bash
   ssh -i mi-clave.pem ec2-user@DIRECCION_DEL_SERVIDOR
   ```

3. Instala e inicia el servidor:

   ```bash
   sudo dnf install -y mariadb105-server
   sudo systemctl enable --now mariadb
   sudo systemctl status mariadb
   ```

4. Protege la instalación:

   ```bash
   sudo mysql_secure_installation
   ```

   | Pregunta | Respuesta |
   |---|---|
   | ¿Definir contraseña de root? | Sí |
   | ¿Quitar usuarios anónimos? | Sí |
   | ¿Impedir que root entre desde otro equipo? | **Sí** |
   | ¿Borrar la base de prueba? | Sí |
   | ¿Recargar los permisos? | Sí |

5. Crea una base y un usuario solo para la aplicación:

   ```sql
   CREATE DATABASE tienda;
   CREATE USER 'app'@'%' IDENTIFIED BY 'escribe_una_contraseña_larga';
   GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, DROP, INDEX, REFERENCES ON tienda.* TO 'app'@'%';
   ```

6. En DataGrip, usa la dirección del servidor, el puerto 3306 y ese usuario.

`'app'@'%'` permite entrar desde cualquier equipo que deje pasar el grupo de seguridad. Por eso es importante que la regla tenga solo tu IP.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. En las dos versiones se logra la conexión. La corregida es más sencilla, pero menos segura que la primera.
**Comprobado con:** lectura del procedimiento. No se volvió a ejecutar en AWS.

| | Primera versión | Versión corregida |
|---|---|---|
| Gestor | MySQL 8.4 | MariaDB |
| Usuario remoto | `admin`, creado aparte | `root` |
| Puertos 22 y 3306 | Solo tu IP | Cualquier dirección |

### Lo que está bien

- Revisa el estado del servicio antes y después de iniciarlo.
- La primera versión crea un usuario distinto de `root`.
- Anota qué paso no funcionó y por qué.

### Errores y cómo corregirlos

> **Permite que root entre desde cualquier equipo.**
> **Por qué está mal:** la versión corregida cambia la tabla `mysql.user` para que `root` se conecte desde fuera, y abre el puerto 3306 a todas las direcciones. Cualquiera puede intentar adivinar la contraseña de la cuenta con todos los permisos.
> **Cómo mejorarlo:** crear un usuario con permisos sobre una sola base, como en el paso 5, y limitar el puerto a tu IP.

> **Modifica una tabla interna del sistema.**
> **Por qué está mal:** `UPDATE mysql.user` funcionaba en la versión de esa práctica. En MariaDB 10.4 o posterior es una vista y no se puede cambiar así.
> **Cómo mejorarlo:** usar `CREATE USER`, `ALTER USER` y `GRANT`.

> **El usuario `admin` tiene permisos sobre todo.**
> **Por qué está mal:** `GRANT ALL PRIVILEGES ON *.*` lo convierte casi en otro `root`.
> **Cómo mejorarlo:** dar permisos solo sobre la base que usa la aplicación.

### Mejoras opcionales

- Ejecutar `systemctl enable`. Sin él, la base no inicia sola al reiniciar el servidor.
- No abrir el 3306 y conectarse con un [túnel SSH](../../Guia%20de%20estudio%20-%20Teoria.md#6-rds-bases-de-datos-administradas).
- Programar respaldos con `mysqldump`. En un servidor propio nadie los hace por ti.

## Conceptos para repasar

- [EC2](../../Guia%20de%20estudio%20-%20Teoria.md#4-ec2-servidores-virtuales)
- [Seguridad](../../Guia%20de%20estudio%20-%20Teoria.md#12-seguridad)

[Volver a los trabajos](../README.md)
