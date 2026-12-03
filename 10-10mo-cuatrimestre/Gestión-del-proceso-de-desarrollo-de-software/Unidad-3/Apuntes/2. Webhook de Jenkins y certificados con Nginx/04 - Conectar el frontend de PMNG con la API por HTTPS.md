# 04 — Conectar el frontend de PMNG con la API por HTTPS

El navegador usa el mismo dominio HTTPS para cargar el cliente y consultar la API. Nginx envía cada ruta al puerto publicado en EC2 que corresponde al servicio. Antes de empezar, comprueba que el dominio, el certificado y la ruta del cliente estén configurados. [Guía de HTTPS y PMNG](03%20-%20Activar%20HTTPS%20y%20publicar%20el%20cliente%20PMNG%20con%20Nginx.md).

| Ruta pública | Destino de Nginx | Servicio |
|---|---|---|
| `/pmng/` | EC2 `5173` → contenedor `80` | Cliente `pmng-cliente` |
| `/pmng-api/people` | EC2 `8089` → contenedor `8080` | API `pmng-servicios`, ruta `/people` |

## 1. Configurar el proxy para la API

En EC2, edita `~/environment/nginx/default.conf`. Dentro del bloque `server` que escucha en `443 ssl`, agrega `location /pmng-api/` junto al bloque de `/pmng/`.

```nginx
location /pmng-api/ {
    proxy_pass http://host.docker.internal:8089/;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    proxy_set_header X-Forwarded-Proto $scheme;
}
```

La barra final de `proxy_pass` hace que Nginx sustituya `/pmng-api/` por `/` antes de reenviar la petición. Un `GET` o `POST` a `/pmng-api/people` llega al backend como `/people`. El puerto `8089` pertenece al host EC2. El navegador entra por HTTPS en `443`. La [plantilla HTTPS completa](environment/nginx/default.https.conf.example) incluye las dos rutas y conserva la validación de Certbot por HTTP. Sustituye el dominio de ejemplo y sus rutas de certificado al copiarla.

```bash
cd ~/environment
docker compose exec nginx nginx -t &&
  docker compose exec nginx nginx -s reload
```

## 2. Configurar el frontend

En `pmng/client/index.html`, el script se carga junto a la página:

```html
<script src="./main.js"></script>
```

En `pmng/client/main.js`, `findAll()` y `savePerson()` agregan `/people` a `URL`. Si tu copia se va a servir exclusivamente bajo `/pmng/`, basta con esta base:

```js
const URL = '/pmng-api';
```

La [copia de PMNG incluida en el apunte de Jenkins](../1.%20Despliegue%20con%20Jenkins/pmng/client/main.js) selecciona `/pmng-api` cuando la página está bajo `/pmng/` y usa el puerto `8089` del mismo host cuando abres directamente el cliente de la práctica de Compose. Desde el dominio HTTPS, los dos métodos consultan `/pmng-api/people` por el mismo origen.

## 3. Levantar MySQL y el backend

Las capturas muestran el arranque de `pmng-persistance` seguido de `pmng-servicios`. MySQL está fuera del Compose de PMNG y el backend usa la red externa `pmng-net` para conectarse. Comprueba primero que MySQL responde:

```bash
docker start pmng-persistance
docker exec pmng-persistance mysqladmin ping --silent
```

Si también existe `pmng-servicios` y solo necesitas iniciarlo, espera a que MySQL responda `mysqld is alive` y ejecuta:

```bash
docker start pmng-servicios
docker ps
```

En la comprobación quedaron activos `pmng-persistance`, `pmng-servicios`, `pmng-cliente`, `nginx` y `certbot`. El cliente publicó `5173:80` y el backend publicó `8089:8080`.

## 4. Volver a desplegar el frontend

El Dockerfile copia el HTML y el JavaScript dentro de la imagen. Después de editar esos archivos, vuelve a construir y desplegar el cliente.

- **Con Jenkins.** Sube los cambios a la rama configurada en el job `pmng` (`test` en la práctica). El webhook dispara el pipeline al recibir el cambio. También puedes pulsar **Construir ahora**. El pipeline vuelve a crear el cliente y el backend. Mantén MySQL activo para ese despliegue. [Apunte de Jenkins](../1.%20Despliegue%20con%20Jenkins/README.md).
- **Con Compose en EC2.** Desde la carpeta que contiene el `docker-compose.yml` de PMNG y su `.env`, construye solo el servicio del cliente:

```bash
docker compose -p pmng up -d --build pmng-front
```

## 5. Comprobar el flujo

Prueba la consulta de personas desde el dominio. Sustituye el subdominio de ejemplo por el tuyo:

```bash
curl -i https://mi-subdominio.duckdns.org/pmng-api/people
```

Abre `https://mi-subdominio.duckdns.org/pmng/` y entra en **Network** de las herramientas del navegador. Al cargar, el formulario debe enviar `GET /pmng-api/people`. Al pulsar **Enviar**, debe verse un `POST` a la misma ruta y después otro `GET` para actualizar la lista. La salida de Docker comprueba que los contenedores están activos. Estas peticiones sirven para verificar el recorrido completo hasta la base de datos.

[Volver al índice](README.md) · [Configuración HTTPS del cliente](03%20-%20Activar%20HTTPS%20y%20publicar%20el%20cliente%20PMNG%20con%20Nginx.md)
