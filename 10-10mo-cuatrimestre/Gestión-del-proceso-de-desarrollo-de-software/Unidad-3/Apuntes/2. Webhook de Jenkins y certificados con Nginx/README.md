# Webhook de Jenkins y certificados con Nginx — Unidad 3

Este apunte documenta la asociación de una IP elástica en Amazon EC2, el webhook de GitHub para Jenkins y la configuración de DuckDNS, Certbot y Nginx para servir el formulario del cliente PMNG por HTTPS bajo `/pmng/`.

## Orden de lectura

1. [01 — IP elástica y webhook de GitHub para Jenkins](01%20-%20IP%20el%C3%A1stica%20y%20webhook%20de%20GitHub%20para%20Jenkins.md). Reserva y asociación de la IP, actualización de Jenkins, configuración del webhook y prueba en la rama `test`.
2. [02 — Guía de Nginx y Certbot con DuckDNS](02%20-%20Gu%C3%ADa%20de%20Nginx%20y%20Certbot%20con%20DuckDNS.md). Registro del subdominio, reglas de EC2, arranque de Nginx por HTTP, emisión del certificado e inicio de las comprobaciones de renovación.
3. [03 — Activar HTTPS y publicar el cliente PMNG con Nginx](03%20-%20Activar%20HTTPS%20y%20publicar%20el%20cliente%20PMNG%20con%20Nginx.md). Reinicio del cliente, redirección de HTTP a HTTPS, proxy bajo `/pmng/` y comprobación en el navegador.
4. [04 — Conectar el frontend de PMNG con la API por HTTPS](04%20-%20Conectar%20el%20frontend%20de%20PMNG%20con%20la%20API%20por%20HTTPS.md). Proxy bajo `/pmng-api/`, configuración del cliente, arranque de MySQL y Spring Boot y comprobación de `GET` y `POST`.

## Contexto de las prácticas anteriores

- [Despliegue con Jenkins](../1.%20Despliegue%20con%20Jenkins/README.md). Pipeline de PMNG, credenciales y arranque con Docker Compose.
- [Crear la instancia EC2 y conectarse por SSH](../../../Unidad-2/Apuntes/1.%20ec2-docker-y-nginx-inicial/01%20-%20Crear%20instancia%20EC2%20y%20conectarse%20por%20SSH.md). Instancia Ubuntu y conexión desde AWS.
- [Desplegar sitios web con Docker y Nginx](../../../Unidad-2/Apuntes/2.%20despliegue-de-sitios-web-con-docker-y-nginx/04%20-%20Desplegar%20sitios%20web%20con%20Docker%20y%20Nginx.md). Antecedente del uso de Nginx en Docker.

## Contenido de la carpeta

- [docker-compose.yml](environment/docker-compose.yml) y [default.conf](environment/nginx/default.conf) reproducen la configuración inicial por HTTP.
- [default.https.conf.example](environment/nginx/default.https.conf.example) contiene la configuración HTTPS para el cliente y la API.
- [imagenes/](imagenes/) contiene las 43 capturas WebP del apunte.
