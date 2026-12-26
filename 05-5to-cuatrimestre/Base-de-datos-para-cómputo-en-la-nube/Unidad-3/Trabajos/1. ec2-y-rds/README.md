# EC2 y RDS

Práctica para crear un servidor virtual con dirección fija y una base de datos administrada.

## Objetivo

| Requisito | Estado |
|---|---|
| Crear una instancia `t2.micro` con Amazon Linux 2 | Cumple |
| Crear un par de claves | Cumple |
| Permitir solo los puertos 80 y 22 desde cualquier dirección | Cumple |
| Disco de 10 GB | Cumple |
| Asignar una IP elástica y comprobar que no cambia | Cumple |
| Crear una base MySQL **privada** | No cumple |
| Conectarse desde DataGrip | Cumple |

## Cómo se hace

### Servidor

1. En **EC2 > Lanzar instancias**, escribe un nombre y elige Amazon Linux y el tipo de instancia.
2. Crea un par de claves y guarda el archivo `.pem`. Solo se puede descargar una vez.
3. Crea el grupo de seguridad con los puertos 80 y 22:

   <img src="imagenes/reglas-de-entrada.webp" alt="Reglas de entrada para los puertos 80 y 22 desde cualquier lugar" width="560">

4. Indica 10 GB de almacenamiento y lanza la instancia.

### Dirección fija

1. En **Red y seguridad > Direcciones IP elásticas**, asigna una dirección.
2. Con **Acciones > Asociar**, elige la instancia.
3. Detén e inicia la instancia. La dirección debe ser la misma.

### Base de datos

1. En **RDS**, elige creación estándar, MySQL y la plantilla de capa gratuita.
2. Escribe el usuario y la contraseña.
3. En **Conectividad**, desactiva el acceso público:

   <img src="imagenes/acceso-publico-desactivado.webp" alt="Opción Not publicly accessible seleccionada y puerto 3306" width="640">

4. En su grupo de seguridad, permite el puerto 3306 desde el grupo del servidor.
5. En DataGrip, usa el *endpoint* como `Host` y activa **SSH/SSL > Use SSH tunnel**, con la IP elástica, el usuario `ec2-user` y el archivo `.pem`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El servidor está bien configurado. La base quedó con acceso público, aunque se pidió privada.
**Comprobado con:** lectura del procedimiento y de sus capturas. No se volvió a ejecutar en AWS.

### Lo que está bien

- Comprueba la IP elástica reiniciando el servidor, que es la prueba correcta.
- Limita la base a una sola dirección con el grupo de seguridad.
- Desactiva los respaldos automáticos solo por ser una práctica.

### Errores y cómo corregirlos

> **La base tiene acceso público.**
> **Por qué está mal:** se activó para poder conectarse directo desde DataGrip. Así la base tiene una dirección visible en internet y solo la protege una regla.
> **Cómo mejorarlo:** elegir acceso privado y conectarse por un túnel SSH a través del servidor. Los pasos están arriba.

> **El archivo de la clave privada forma parte de la entrega.**
> **Por qué está mal:** lo pedía la práctica, pero quien tenga ese archivo puede entrar al servidor.
> **Cómo mejorarlo:** entregar solo el **nombre** del par de claves. Si ya se compartió, eliminar la instancia o cambiar la clave.

### Mejoras opcionales

- Permitir SSH solo desde tu IP. Abrirlo a todos lo pedía la práctica, pero en un proyecto real recibe intentos de entrada en minutos.
- Usar Amazon Linux 2023. Amazon Linux 2 ya no tiene soporte.
- Eliminar la base, la instancia y la IP elástica al terminar.

## Conceptos para repasar

- [Grupos de seguridad](../../Guia%20de%20estudio%20-%20Teoria.md#5-grupos-de-seguridad)
- [RDS](../../Guia%20de%20estudio%20-%20Teoria.md#6-rds-bases-de-datos-administradas)
- [Costos](../../Guia%20de%20estudio%20-%20Teoria.md#11-costos)

[Volver a los trabajos](../README.md)
