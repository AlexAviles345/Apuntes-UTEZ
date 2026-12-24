# Unidad 4 — Publicar una aplicación web

Una aplicación que funciona en tu computadora solo la puedes usar tú. Publicarla significa ponerla en un servidor encendido todo el tiempo y darle una dirección.

## Tabla de Contenidos

1. [Qué se necesita](#1-qué-se-necesita)
2. [Tipos de hosting](#2-tipos-de-hosting)
3. [Dominio y DNS](#3-dominio-y-dns)
4. [Protocolos para transferir archivos](#4-protocolos-para-transferir-archivos)
5. [Entrar a un servidor con SSH](#5-entrar-a-un-servidor-con-ssh)
6. [Publicar una aplicación Java](#6-publicar-una-aplicación-java)
7. [Preguntas de repaso](#7-preguntas-de-repaso)
8. [Para profundizar](#8-para-profundizar)

---

## 1. Qué se necesita

| Pieza | Para qué sirve |
|---|---|
| Servidor | Ejecuta la aplicación y responde a cualquier hora |
| Dominio | Nombre fácil de recordar, como `ejemplo.com` |
| DNS | Traduce el nombre a la dirección IP del servidor |
| Certificado TLS | Permite usar HTTPS |
| Base de datos | Guarda la información, en el mismo servidor o en otro |

```mermaid
flowchart LR
    N[Navegador] -->|1. ¿Qué IP tiene ejemplo.com?| D[DNS]
    D -->|2. 203.0.113.10| N
    N -->|3. HTTPS| S[Servidor web]
    S --> A[Aplicación]
    A --> B[(Base de datos)]
```

---

## 2. Tipos de hosting

El hosting es el servicio que renta espacio y capacidad en un servidor conectado a internet.

| Tipo | Cómo funciona | Conviene para |
|---|---|---|
| **Compartido** | Muchos sitios usan el mismo servidor y sus recursos | Páginas pequeñas. Es el más barato |
| **VPS** | Un servidor dividido en máquinas virtuales, con recursos propios | Aplicaciones que necesitan instalar programas |
| **Dedicado** | Un servidor completo para un cliente | Mucho tráfico o requisitos especiales. Es el más caro |
| **En la nube** | Recursos que crecen o se reducen, y se paga lo que se usa | Tráfico que cambia |
| **Administrado** | El proveedor instala, actualiza y respalda | Quien no quiere mantener el servidor |

«Administrado» describe quién hace el mantenimiento. Puede combinarse con los demás.

**Hosting para Java.** Un plan compartido suele incluir solo PHP. Para una aplicación con Tomcat hace falta un VPS, una máquina en la nube o un servicio que indique que admite Java.

**Qué comparar**

- Lenguajes y versiones que permite.
- Espacio, memoria y transferencia mensual.
- Respaldos, y si restaurarlos tiene costo.
- Precio de renovación. El del primer año suele ser menor.
- Acceso por SSH.

---

## 3. Dominio y DNS

El dominio se renta por año con un **registrador**. No incluye el servidor: son dos servicios, aunque se compren juntos.

| Registro | Qué indica | Ejemplo |
|---|---|---|
| `A` | La IPv4 del servidor | `ejemplo.com` → `203.0.113.10` |
| `AAAA` | La IPv6 del servidor | `ejemplo.com` → `2001:db8::10` |
| `CNAME` | Que un nombre es alias de otro | `www.ejemplo.com` → `ejemplo.com` |
| `MX` | El servidor que recibe el correo | `ejemplo.com` → `correo.ejemplo.com` |
| `TXT` | Texto, usado para comprobar que el dominio es tuyo | Código de verificación |

Un cambio de DNS puede tardar en verse. Los servidores guardan la respuesta anterior durante el tiempo que indica su **TTL**.

---

## 4. Protocolos para transferir archivos

| Protocolo | Puerto | ¿Cifra? | Descripción |
|---|---|---|---|
| **FTP** | 21 | No | Envía contraseña y archivos a la vista de quien esté en la red |
| **FTPS** | 21 o 990 | Sí, con TLS | FTP con un certificado |
| **SFTP** | 22 | Sí, con SSH | Protocolo distinto a FTP que trabaja dentro de SSH |
| **SCP** | 22 | Sí, con SSH | Copia sencilla por SSH |

- **SFTP no es FTP con seguridad**, aunque el nombre lo parezca. Ese es FTPS.
- Entre todos, SFTP es el más práctico: usa el mismo puerto y la misma cuenta que SSH.
- Programas para usarlos: FileZilla y WinSCP con ventanas, `sftp`, `scp` y `rsync` en la terminal.

```bash
# Copiar un archivo al servidor
scp aplicacion.war usuario@servidor:/tmp/

# Sincronizar una carpeta: solo envía lo que cambió
rsync -av sitio/ usuario@servidor:/var/www/sitio/
```

---

## 5. Entrar a un servidor con SSH

SSH (*Secure Shell*) abre una terminal en otra computadora por una conexión cifrada.

```bash
ssh usuario@servidor
```

Se puede entrar con contraseña o con un **par de llaves**:

| Llave | Dónde está | ¿Se comparte? |
|---|---|---|
| Pública | En el servidor, en `~/.ssh/authorized_keys` | Sí |
| Privada | Solo en tu computadora | **Nunca** |

```bash
# Crear el par de llaves
ssh-keygen -t ed25519

# Instalar la pública en el servidor
ssh-copy-id usuario@servidor
```

La llave privada equivale a la contraseña del servidor. No se sube a un repositorio ni se envía por mensaje. Si se expone, se crea otra y se quita la pública anterior del servidor.

La primera vez, SSH muestra la **huella** del servidor y pregunta si confías en él. Si más adelante avisa que cambió, puede ser que reinstalaron el servidor o que alguien se está haciendo pasar por él.

---

## 6. Publicar una aplicación Java

1. **Preparar el servidor:** Java, Tomcat y MySQL, en versiones compatibles con el proyecto.
2. **Crear la base de datos** y un usuario con permisos solo sobre ella. No se usa `root`.
3. **Generar el WAR** con `./mvnw package`.
4. **Configurar los datos de conexión** en el servidor, fuera del repositorio.
5. **Copiar el WAR** a la carpeta `webapps` de Tomcat.
6. **Revisar** `logs/catalina.out` y abrir la dirección.

| Problema | Causa común |
|---|---|
| Funciona en el servidor, pero no desde fuera | El firewall no permite el puerto |
| 404 en todas las rutas | El nombre del WAR forma parte de la dirección, o la versión de Tomcat no corresponde |
| `Access denied for user` | Usuario, contraseña o equipo de origen incorrectos en MySQL |
| Las tablas no aparecen en Linux, pero sí en Windows | En Linux, MySQL distingue mayúsculas en los nombres de tablas |

**Antes de abrirla al público**

- HTTPS activo. [Let's Encrypt](https://letsencrypt.org/es/) da certificados gratuitos.
- Solo los puertos necesarios abiertos. El 3306 de MySQL no debe aceptar conexiones de cualquier lugar.
- Contraseñas de ejemplo cambiadas y páginas de administración cerradas.
- Respaldos automáticos, y una prueba de que se pueden restaurar.

---

## 7. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre dominio y hosting?</summary>

El dominio es el nombre. El hosting es el servidor donde está la aplicación. El DNS une uno con otro.

</details>

<details>
<summary>2. ¿SFTP y FTPS son lo mismo?</summary>

No. FTPS es FTP cifrado con TLS. SFTP es otro protocolo que funciona dentro de SSH y usa el puerto 22.

</details>

<details>
<summary>3. ¿Qué hosting usarías para una aplicación con Tomcat y MySQL de poco tráfico?</summary>

Un VPS pequeño o una máquina en la nube. El compartido no suele permitir instalar Tomcat y un servidor dedicado sería un gasto innecesario.

</details>

<details>
<summary>4. Compraste un dominio y ya apunta a tu servidor, pero algunas personas ven el sitio anterior. ¿Por qué?</summary>

Sus servidores DNS todavía conservan la respuesta anterior. Se actualizan cuando vence el TTL.

</details>

<details>
<summary>5. Subiste por error tu llave privada a GitHub y borraste el archivo. ¿Ya estás a salvo?</summary>

No. Sigue en el historial y alguien pudo copiarla. Hay que crear otra y quitar la pública anterior del servidor.

</details>

---

## 8. Para profundizar

- [Qué es un servidor web, en MDN](https://developer.mozilla.org/es/docs/Learn_web_development/Howto/Web_mechanics/What_is_a_web_server)
- [Qué es DNS, de Cloudflare](https://www.cloudflare.com/es-es/learning/dns/what-is-dns/)
- [Manual de OpenSSH](https://www.openssh.com/manual.html)
- [Documentación de Tomcat 10.1](https://tomcat.apache.org/tomcat-10.1-doc/)

[Volver a la materia](../README.md)
