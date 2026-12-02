# 03 — Activar HTTPS y publicar el cliente PMNG con Nginx

**2 de diciembre de 2026.** Esta guía explica cómo configurar Nginx para servir el cliente PMNG por HTTPS bajo `/pmng/`. Para aplicar los pasos, necesitas Nginx y Certbot en EC2 y un certificado de Let's Encrypt para tu subdominio de DuckDNS.

## 1. Revisar el punto de partida

Conéctate a EC2 por SSH desde CloudShell y revisa el contenido de `~/environment`. La configuración inicial de ejemplo escucha en el puerto `80` y devuelve `Servidor HTTP funcionando`. Los pasos para obtener el certificado están en la [guía de Nginx y Certbot](02%20-%20Gu%C3%ADa%20de%20Nginx%20y%20Certbot%20con%20DuckDNS.md#5-emitir-el-certificado-de-lets-encrypt).

```bash
cd ~/environment
ls
cat nginx/default.conf
```

![Configuración HTTP con la ruta ACME y el mensaje de prueba](imagenes/35-nginx-configuracion-http-previa.webp)

## 2. Volver a iniciar el cliente PMNG

Se usó `docker ps -a` para incluir los contenedores detenidos. `nginx` y `certbot` ya estaban arriba y `pmng-cliente` estaba detenido. Se inició solo el cliente. La terminal de la clase usó el ID del contenedor. Si el nombre sigue siendo `pmng-cliente`, estos comandos son equivalentes:

```bash
docker ps -a
docker start pmng-cliente
docker ps
```

La última salida muestra `5173:80` para el cliente. `5173` es el puerto publicado en EC2 y `80` es el puerto dentro de `pmng-cliente`. El Nginx que recibe el tráfico del dominio usa ese puerto del host como destino del proxy.

![docker ps -a muestra pmng-cliente detenido y la terminal lo reinicia por ID](imagenes/37-docker-ps-a-e-inicio-pmng-cliente.webp)

![El cliente PMNG aparece activo con el puerto 5173 publicado](imagenes/38-pmng-cliente-publicado-5173.webp)

## 3. Sustituir el archivo de prueba por la configuración HTTPS

La [plantilla HTTPS](environment/nginx/default.https.conf.example) reproduce los dos bloques de la clase con un dominio de ejemplo. El Compose sigue montando `./nginx/default.conf`, así que copia el contenido de la plantilla a ese archivo en EC2. Sustituye las cuatro apariciones de `mi-subdominio.duckdns.org` por tu dominio, incluidas las dos rutas del certificado. En la captura se usó `alex-aws.duckdns.org`.

```bash
cd ~/environment
cp nginx/default.conf "nginx/default.conf.http.$(date +%Y%m%d-%H%M%S).bak"
nano nginx/default.conf
cat nginx/default.conf
```

En la sesión se reemplazó el contenido con `nano`. El comando `cp` conserva una copia de la configuración HTTP por si necesitas recuperarla.

![Configuración preparada con los bloques HTTP y HTTPS y la ruta del proxy](imagenes/36-propuesta-nginx-https-proxy.webp)

![Apertura de nginx/default.conf en el servidor](imagenes/39-abrir-default-conf.webp)

![Configuración HTTPS editada en nano desde la sesión SSH](imagenes/40-editar-proxy-https-en-nano.webp)

![Comprobación en terminal del contenido guardado](imagenes/41-comprobar-configuracion-guardada.webp)

### Qué hace cada ruta

| Petición que llega a Nginx | Acción |
|---|---|
| HTTP `/.well-known/acme-challenge/...` en `80` | Sirve el archivo desde `/var/www/certbot` para las comprobaciones de Certbot. |
| Otras peticiones HTTP en `80` | Responde `301` hacia `https://$host$request_uri`. Se conservan la ruta y los parámetros. |
| HTTPS `/pmng/...` en `443` | Usa el certificado de Let's Encrypt y pasa la petición al puerto `5173` del host. |

`ssl_certificate` apunta a `fullchain.pem` y `ssl_certificate_key` a `privkey.pem`. Nginx lee ambos archivos desde el directorio de Certbot que el Compose monta en modo de solo lectura.

La barra final en `proxy_pass http://host.docker.internal:5173/;` hace que Nginx sustituya el prefijo `/pmng/` por `/` al reenviar. Así, `/pmng/` llega al cliente como `/` y `/pmng/main.js` llegaría como `/main.js`. `host.docker.internal` funciona en EC2 por la entrada `host-gateway` del [Compose](environment/docker-compose.yml). Las cabeceras `Host`, `X-Real-IP` y `X-Forwarded-*` trasladan información de la petición original al servicio. [Reglas de proxy_pass en Nginx](https://nginx.org/en/docs/http/ngx_http_proxy_module.html#proxy_pass) · [Redes de Docker Compose](https://docs.docker.com/compose/how-tos/networking/).

## 4. Aplicar el cambio y comprobar el acceso

La captura registra `docker compose restart nginx` y después `docker ps`. Al reproducir el paso, ejecuta `nginx -t` antes de reiniciar para comprobar la sintaxis y que Nginx pueda abrir los archivos del certificado. [Opciones de Nginx](https://nginx.org/en/docs/switches.html).

```bash
docker compose exec nginx nginx -t &&
  docker compose restart nginx
docker ps
```

![Reinicio de Nginx y revisión de Nginx, Certbot y pmng-cliente activos](imagenes/42-reinicio-nginx-y-contenedores-activos.webp)

Abre `https://mi-subdominio.duckdns.org/pmng/` con la barra final. En la sesión, el navegador mostró el formulario con el botón **Enviar** y el encabezado **Nombre**. Para comprobar la redirección y HTTPS por separado, puedes consultar las cabeceras desde otra máquina:

```bash
curl -sSI http://mi-subdominio.duckdns.org/pmng/
curl -sSI https://mi-subdominio.duckdns.org/pmng/
```

La primera petición debe mostrar `301` y una cabecera `Location` con HTTPS. La segunda comprueba la respuesta del cliente y valida el certificado usando las reglas habituales de curl.

![Formulario de PMNG visible en el navegador bajo el subdominio DuckDNS y la ruta /pmng/](imagenes/43-formulario-pmng-en-duckdns.webp)

## 5. Alcance de la comprobación

La sesión comprobó la carga de la interfaz del cliente. En los contenedores activos de la captura aparecen `nginx`, `certbot` y `pmng-cliente`. `pmng-servicios` y `pmng-persistance` figuraban detenidos en la lista anterior. La evidencia termina con el formulario visible. Verificar que carga y guarda nombres requiere comprobar el frontend, la API y MySQL juntos.

En la copia de PMNG del apunte de Jenkins, el HTML carga `/main.js` desde la raíz y el JavaScript usa una API por HTTP en el puerto `8089`. Para probar el CRUD bajo `/pmng/` con ese código hay que servir el script dentro del prefijo, por ejemplo con `src="./main.js"` desde `/pmng/`, y dirigir las peticiones a una ruta HTTPS que llegue al backend. La configuración de clase deja `/pmng/` como proxy del cliente. [HTML del cliente](../1.%20Despliegue%20con%20Jenkins/pmng/client/index.html) · [JavaScript del cliente](../1.%20Despliegue%20con%20Jenkins/pmng/client/main.js).

El bucle de Certbot sigue comprobando renovaciones. Nginx debe recargar la configuración después de una renovación para usar el certificado nuevo. Las capturas de esta sesión muestran el reinicio de Nginx al activar HTTPS.

[Volver al índice](README.md) · [Volver a la emisión del certificado](02%20-%20Gu%C3%ADa%20de%20Nginx%20y%20Certbot%20con%20DuckDNS.md)
