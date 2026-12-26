# WordPress con RDS

WordPress en un servidor de EC2 y su base de datos en RDS.

```mermaid
flowchart LR
    V(["Visitantes"]) -->|"80"| W["EC2<br/>Apache y WordPress"]
    W -->|"3306"| B[("RDS<br/>MySQL")]
    T(["Tu equipo"]) -->|"SSH"| W
```

## 1. Crear el servidor

1. Lanza una instancia con **Amazon Linux 2023**.
2. Permite el puerto 22 desde tu IP y el 80 desde cualquier lugar.
3. En **Detalles avanzados > Datos de usuario**, pega el contenido de [instalar-wordpress.sh](instalar-wordpress.sh). Se ejecuta una sola vez, al crear el servidor.
4. Espera unos minutos y abre la dirección en el navegador:

   <img src="imagenes/idioma-de-wordpress.webp" alt="Primera pantalla de WordPress para elegir el idioma" width="280">

El guion de clase era para Amazon Linux 2. Este es la versión para Amazon Linux 2023. No se ha ejecutado de nuevo en AWS.

## 2. Crear la base

1. En **RDS**, elige creación estándar, MySQL y la plantilla de capa gratuita.
2. Escribe el usuario y una contraseña larga.
3. Desactiva el crecimiento automático del disco para no pasarte del límite.
4. En **Conectividad**, deja el acceso público en **No** y crea un grupo de seguridad nuevo.

## 3. Conectar los dos

En el grupo de seguridad de la base, agrega una regla para el puerto 3306. Como origen, elige el **grupo de seguridad del servidor**, no una dirección.

Desde DataGrip, activa **SSH/SSL > Use SSH tunnel** con estos datos:

| Campo | Valor |
|---|---|
| Host del túnel | La dirección pública del servidor |
| Usuario | `ec2-user` |
| Clave | Tu archivo `.pem` |
| Host de la base | El *endpoint* de RDS |

Después crea la base y un usuario solo para ella:

```sql
CREATE DATABASE wordpress;
CREATE USER 'blog'@'%' IDENTIFIED BY 'escribe_una_contraseña_larga';
GRANT ALL PRIVILEGES ON wordpress.* TO 'blog'@'%';
```

## 4. Terminar la instalación

En el navegador, escribe el nombre de la base, el usuario, la contraseña y el *endpoint* como servidor. Después, crea la cuenta de administración del sitio.

## Qué observar

- La base no tiene acceso desde internet. Solo la ven el servidor y quien entre por él.
- Con el usuario `blog`, un problema en WordPress no afecta a otras bases.
- Sin HTTPS, la contraseña de administración viaja sin cifrar. Para un sitio real hace falta un certificado.

[Teoría: RDS](../../Guia%20de%20estudio%20-%20Teoria.md#6-rds-bases-de-datos-administradas) · [Volver a los apuntes](../README.md)
