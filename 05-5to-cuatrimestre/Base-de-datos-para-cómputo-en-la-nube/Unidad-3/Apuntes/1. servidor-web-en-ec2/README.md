# Servidor web en EC2

Crear un servidor Linux, instalar Apache y darle una dirección fija. Al final está cómo conectarse a uno con Windows.

## 1. Crear la instancia

1. En **EC2 > Instancias**, presiona **Lanzar instancias**.
2. Escribe un nombre y elige **Amazon Linux 2023**.
3. Elige un tipo de instancia de la capa gratuita.
4. Crea un par de claves. `.pem` sirve para la terminal y `.ppk` para PuTTY:

   <img src="imagenes/crear-par-de-claves.webp" alt="Ventana para crear un par de claves RSA en formato pem" width="380">

5. En el grupo de seguridad, permite SSH solo desde tu IP.
6. Lanza la instancia.

## 2. Conectarse

```bash
ssh -i mi-clave.pem ec2-user@DIRECCION_DEL_SERVIDOR
```

La primera vez pregunta si confías en el servidor. Escribe `yes`.

En Linux y macOS la clave debe ser privada, o SSH la rechaza:

```bash
chmod 400 mi-clave.pem
```

## 3. Instalar Apache

```bash
sudo dnf upgrade -y
sudo dnf install -y httpd
sudo systemctl enable --now httpd
sudo systemctl status httpd
```

`enable` hace que inicie con el servidor. `--now` lo enciende en este momento.

## 4. Permitir las visitas

1. Abre la instancia y su pestaña **Seguridad**.
2. Entra al grupo de seguridad y elige **Editar reglas de entrada**.
3. Agrega **HTTP**, puerto 80, desde `0.0.0.0/0`.
4. Escribe la dirección del servidor en el navegador:

   <img src="imagenes/pagina-de-prueba-de-apache.webp" alt="Página de prueba de Apache en el navegador" width="640">

Los archivos de la página van en `/var/www/html`.

## 5. Dirección fija

La dirección cambia cada vez que se detiene la instancia.

1. En **Direcciones IP elásticas**, presiona **Asignar dirección IP elástica**.
2. En **Acciones**, elige **Asociar** y selecciona la instancia.

Al terminar, libérala. Se cobra aunque no se use.

## 6. Instancia de Windows

1. Lanza una instancia con **Windows Server** y permite el puerto 3389 solo desde tu IP.
2. En **Conectar > Cliente RDP**, descarga el archivo de escritorio remoto.
3. En **Obtener contraseña**, carga tu archivo `.pem`. AWS lo usa para descifrarla.
4. Abre el archivo descargado con el usuario `Administrator`.

La contraseña da acceso completo. No la guardes en un archivo de texto ni en una captura.

[Teoría: EC2](../../Guia%20de%20estudio%20-%20Teoria.md#4-ec2-servidores-virtuales) · [Volver a los apuntes](../README.md)
