# Unidad 5 — Servicios para aplicaciones web

Publicar una aplicación Java en la nube: servidor, base de datos y transferencia de archivos.

## Tabla de Contenidos

1. [Las tres piezas](#1-las-tres-piezas)
2. [Crear un servidor en EC2](#2-crear-un-servidor-en-ec2)
3. [Conectarse por SSH](#3-conectarse-por-ssh)
4. [Instalar Java y Tomcat](#4-instalar-java-y-tomcat)
5. [Tomcat como servicio](#5-tomcat-como-servicio)
6. [Administrador de Tomcat](#6-administrador-de-tomcat)
7. [Base de datos en RDS](#7-base-de-datos-en-rds)
8. [Triggers y procedimientos en RDS](#8-triggers-y-procedimientos-en-rds)
9. [Desplegar un WAR](#9-desplegar-un-war)
10. [Transferir archivos](#10-transferir-archivos)
11. [Revisar el hardware](#11-revisar-el-hardware)
12. [Antes de publicar](#12-antes-de-publicar)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Las tres piezas

```mermaid
flowchart LR
    U["Navegador"] -->|HTTP o HTTPS| T["EC2<br>Tomcat + WAR"]
    T -->|puerto 3306| R[("RDS<br>MySQL")]
    D["Tu equipo"] -->|SSH y SFTP, puerto 22| T
```

| Pieza | Qué es |
|---|---|
| **EC2** | Servidor virtual de Amazon Web Services. Tú administras el sistema |
| **RDS** | Base de datos administrada. Amazon se encarga del sistema, los respaldos y las actualizaciones |
| **Tomcat** | Programa que ejecuta aplicaciones Java web |
| **WAR** | Archivo único que contiene la aplicación |

---

## 2. Crear un servidor en EC2

| Opción | Qué elegir |
|---|---|
| **AMI** | La imagen del sistema. Por ejemplo, Ubuntu Server LTS |
| **Tipo de instancia** | Procesador y memoria. Para practicar basta una pequeña |
| **Par de claves** | Sustituye a la contraseña. Se descarga **una sola vez** |
| **Almacenamiento** | De 8 a 20 GB |
| **Grupo de seguridad** | Cortafuegos que decide qué puertos se abren |

| Puerto | Uso | Origen recomendado |
|---|---|---|
| 22 | SSH y SFTP | Solo tu IP |
| 80 y 443 | Página web | Todos |
| 8080 | Tomcat, durante las pruebas | Solo tu IP |

- La clave privada (`.pem` o `.ppk`) da acceso total. **Nunca se sube a un repositorio ni se comparte.**
- La IP pública cambia si detienes y vuelves a iniciar la instancia. Una **IP elástica** es fija.
- Una instancia encendida se cobra aunque no la uses.

---

## 3. Conectarse por SSH

```bash
chmod 400 mi-clave.pem                    # solo tú puedes leerla
ssh -i mi-clave.pem ubuntu@<ip-del-servidor>
```

En Windows se puede usar lo mismo desde PowerShell, o **PuTTY** con una clave `.ppk`. El usuario depende de la imagen: `ubuntu` en Ubuntu, `ec2-user` en Amazon Linux.

La primera vez pregunta si confías en el servidor. Si el aviso reaparece en un equipo que ya conocías, averigua por qué antes de aceptar.

---

## 4. Instalar Java y Tomcat

```bash
sudo apt update
sudo apt install default-jdk
java --version
```

Descarga la versión actual de Tomcat 10.1 desde su [página oficial](https://tomcat.apache.org/download-10.cgi). Después:

```bash
sudo mkdir -p /opt/tomcat
sudo tar -xzf apache-tomcat-10.1.*.tar.gz -C /opt/tomcat --strip-components=1
```

`--strip-components=1` quita la primera carpeta del paquete. Así todo queda directo en `/opt/tomcat`.

**Usuario propio, sin acceso.** Si alguien encuentra una falla en la aplicación, no obtiene el control del servidor.

```bash
sudo useradd -r -d /opt/tomcat -s /usr/sbin/nologin tomcat
sudo chown -R root:tomcat /opt/tomcat
sudo chmod -R g+rX /opt/tomcat
cd /opt/tomcat
sudo chown -R tomcat webapps work temp logs
```

| Versión | Paquetes de Java |
|---|---|
| Tomcat 9 y anteriores | `javax.servlet` |
| Tomcat 10 y posteriores | `jakarta.servlet` |

Una aplicación hecha para una no funciona en la otra sin cambios.

---

## 5. Tomcat como servicio

Crea `/etc/systemd/system/tomcat.service`:

```ini
[Unit]
Description=Apache Tomcat
After=network.target

[Service]
User=tomcat
Group=tomcat
Environment=JAVA_HOME=/usr/lib/jvm/default-java
Environment=CATALINA_HOME=/opt/tomcat
ExecStart=/opt/tomcat/bin/catalina.sh run
SuccessExitStatus=143
Restart=on-failure

[Install]
WantedBy=multi-user.target
```

```bash
sudo systemctl daemon-reload            # lee el archivo nuevo
sudo systemctl enable --now tomcat
systemctl status tomcat
```

Los errores de la aplicación están en `/opt/tomcat/logs/` y en `journalctl -u tomcat`.

---

## 6. Administrador de Tomcat

Permite subir aplicaciones desde el navegador. Necesita un usuario en `/opt/tomcat/conf/tomcat-users.xml`:

```xml
<user username="<tu-usuario>" password="<contraseña-larga>" roles="manager-gui"/>
```

Por seguridad solo acepta conexiones **desde el mismo servidor**. La regla está en `webapps/manager/META-INF/context.xml`.

| Forma de entrar | Riesgo |
|---|---|
| Quitar la regla | Cualquiera puede intentar entrar. Quien lo logre ejecuta código en tu servidor |
| Permitir solo tu IP en esa regla | Bajo, si tu IP no cambia |
| **Túnel SSH**, sin tocar la regla | El más seguro |

```bash
ssh -i mi-clave.pem -L 8080:localhost:8080 ubuntu@<ip-del-servidor>
```

Con el túnel abierto, entra a `http://localhost:8080/manager/html` en tu propio navegador.

---

## 7. Base de datos en RDS

1. Crear una base con motor MySQL y la plantilla de nivel gratuito.
2. Elegir el usuario maestro y una contraseña larga.
3. Definir el acceso.
4. Copiar el **punto de enlace**, que es la dirección del servidor.
5. Conectarse desde MySQL Workbench con ese punto de enlace.

| Acceso | Cuándo |
|---|---|
| Solo desde el grupo de seguridad del EC2 | En producción. La base no se ve desde Internet |
| Solo desde tu IP | Para practicar con Workbench |
| `0.0.0.0/0`, cualquier lugar | **Nunca.** Queda expuesta a ataques constantes |

La aplicación solo cambia sus datos de conexión. Van en variables de entorno, nunca en el código:

```java
String url = System.getenv("DB_URL");
String usuario = System.getenv("DB_USER");
String clave = System.getenv("DB_PASSWORD");
```

---

## 8. Triggers y procedimientos en RDS

El usuario maestro no tiene el permiso `SUPER`. Si los respaldos automáticos están activos, crear un trigger falla:

```text
Error Code: 1419. You do not have the SUPER privilege and binary logging is enabled
```

**Solución:**

1. Crear un **grupo de parámetros** en RDS.
2. Cambiar `log_bin_trust_function_creators` a `1`.
3. Asignar ese grupo a la base.
4. Reiniciar la base si la consola lo pide, y volver a crear el trigger.

Otro error común es el `1046`, *No database selected*. Se resuelve con `USE nombre_de_la_base;` antes del script.

---

## 9. Desplegar un WAR

1. Comprobar que la aplicación funciona en tu equipo con la base de RDS.
2. Generar el WAR, desde el IDE o con `mvn clean package`.
3. Subirlo desde el administrador, en **Archivo WAR a desplegar**. También se puede copiar a `webapps/`.
4. Abrir `http://<servidor>:8080/<nombre-del-war>/`.

| Archivo | Dirección |
|---|---|
| `citas.war` | `/citas` |
| `ROOT.war` | `/` |

La ruta cambia con el nombre del archivo. Por eso los enlaces de un JSP deben usar `${pageContext.request.contextPath}` y no una ruta fija.

---

## 10. Transferir archivos

| Protocolo | Puerto | Cifrado | Uso |
|---|---|---|---|
| **FTP** | 21 | **No.** La contraseña viaja como texto | Solo redes internas de práctica |
| **FTPS** | 21 o 990 | Sí, con certificado TLS | Cuando el proveedor solo ofrece FTP |
| **SFTP** | 22 | Sí, por SSH | La opción recomendada. No instala nada adicional |

SFTP y FTPS son distintos, aunque el nombre se parezca. SFTP no usa FTP.

**Cliente y servidor.** FileZilla es un cliente: se instala en tu equipo. El servidor necesita un programa que atienda, como `vsftpd` o el propio SSH.

```bash
# Servidor FTP en Ubuntu, para una red local
sudo apt install vsftpd
sudo nano /etc/vsftpd.conf       # activar write_enable=YES
sudo systemctl restart vsftpd
```

```bash
# Copiar archivos por SSH, sin FTP
scp -i mi-clave.pem citas.war ubuntu@<ip-del-servidor>:~/
sftp -i mi-clave.pem ubuntu@<ip-del-servidor>
```

---

## 11. Revisar el hardware

| Comando | Muestra |
|---|---|
| `lscpu` | Procesador, núcleos y virtualización |
| `free -h` | Memoria |
| `lsblk` | Discos y particiones |
| `sudo fdisk -l` | Particiones con detalle |
| `lspci -k` | Tarjetas y su controlador |
| `lsusb` | Dispositivos USB |
| `lsmod` | Módulos cargados en el kernel |
| `df -h` | Espacio disponible |

---

## 12. Antes de publicar

- [ ] HTTPS activo. Por ejemplo, Nginx delante de Tomcat con un certificado de Let's Encrypt.
- [ ] SSH y base de datos abiertos solo a las direcciones necesarias.
- [ ] Administrador de Tomcat inaccesible desde Internet.
- [ ] Aplicaciones de ejemplo eliminadas: `examples`, `docs` y `host-manager`.
- [ ] Contraseñas fuera del código y del repositorio.
- [ ] Respaldos activos y probados.
- [ ] Alerta de gasto configurada en AWS.

---

## 13. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre EC2 y RDS?</summary>

EC2 es un servidor que administras tú. RDS es una base de datos lista para usarse, y Amazon administra el servidor.

</details>

<details>
<summary>2. La página no carga, pero Tomcat está activo. ¿Qué revisas primero?</summary>

El grupo de seguridad: el puerto 8080 debe estar abierto para tu IP.

</details>

<details>
<summary>3. ¿Por qué Tomcat no debe ejecutarse como <code>root</code>?</summary>

Una falla en la aplicación daría el control de todo el servidor.

</details>

<details>
<summary>4. Usas FileZilla con el puerto 22. ¿Es FTP?</summary>

No. Es SFTP, que funciona sobre SSH y va cifrado.

</details>

<details>
<summary>5. Las tablas se crean en RDS, pero el trigger da el error 1419. ¿Qué cambias?</summary>

`log_bin_trust_function_creators` a `1`, en un grupo de parámetros propio.

</details>

---

## 14. Para profundizar

- [Instalar y configurar Tomcat 10.1](https://tomcat.apache.org/tomcat-10.1-doc/setup.html)
- [Administrador de Tomcat](https://tomcat.apache.org/tomcat-10.1-doc/manager-howto.html)
- [Activar triggers en RDS](https://repost.aws/knowledge-center/rds-mysql-functions)
- [Grupos de seguridad de EC2](https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/ec2-security-groups.html)
- [Certbot, certificados HTTPS gratuitos](https://certbot.eff.org/)

[Volver a la materia](../README.md)
