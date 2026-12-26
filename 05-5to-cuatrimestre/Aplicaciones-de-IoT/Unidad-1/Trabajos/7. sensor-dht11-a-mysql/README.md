# Sensor DHT11 a una base de datos MySQL

Una placa ESP8266 mide la temperatura y la humedad, y las envía por Wi-Fi a un servidor. El servidor, hecho en PHP, las guarda en MySQL.

## Objetivo

| Requisito | Estado |
|---|---|
| Leer el sensor DHT11 | Cumple |
| Enviar los datos por Wi-Fi | Cumple parcialmente: la ruta no coincide con la carpeta |
| Guardar cada lectura con su fecha | Cumple |
| Obtener los datos en un archivo | Cumple: [datos.csv](datos.csv) tiene 105 lecturas |

## Cómo funciona

```mermaid
sequenceDiagram
    participant S as DHT11
    participant E as ESP8266
    participant P as index.php
    participant M as MySQL
    E->>S: Leer temperatura y humedad
    S-->>E: 25.5 °C y 60 %
    E->>P: GET /quintod/index.php?temp=25.5&hum=60
    P->>M: INSERT INTO datos
```

- [ESP8266_MYSQL.ino](ESP8266_MYSQL/ESP8266_MYSQL.ino) se conecta al Wi-Fi y manda una lectura cada 5 segundos.
- [index.php](quintod/index.php) recibe los dos valores en la dirección y los inserta en la tabla `datos`.
- [datos.sql](datos.sql) crea la base y la tabla.
- [datos.csv](datos.csv) contiene 105 lecturas tomadas el 31 de enero de 2025. Se usan en el [análisis con Python](../8.%20analisis-de-datos-con-python/README.md).

## Ejecución

1. Instala [XAMPP](https://www.apachefriends.org/es/index.html) e inicia **Apache** y **MySQL**.
2. Copia la carpeta `quintod` dentro de `C:\xampp\htdocs\`.
3. Importa `datos.sql` desde phpMyAdmin.
4. En `quintod/index.php`, línea 10, escribe el puerto de tu MySQL. El habitual es `localhost:3306`.
5. En la carpeta `ESP8266_MYSQL`, copia `credenciales.example.h` con el nombre `credenciales.h` y escribe tu red y la dirección IP de tu computadora.
6. En `ESP8266_MYSQL.ino`, línea 59, cambia `quintob` por `quintod`.
7. En Arduino IDE instala **DHT sensor library** y el soporte para placas ESP8266. Conecta el sensor en D3 y sube el programa.

Para revisar el servidor sin la placa, abre `http://localhost/quintod/index.php?temp=25.5&hum=60` y consulta la tabla.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación del programa de la placa, y pruebas reales de `index.php` con PHP 7.3 y MySQL 8. No se probó con una placa ni un sensor.

### Lo que está bien

- El envío usa `millis`, así que no depende de cuánto tarde cada vuelta: en un minuto mandó 10 lecturas.
- Hay un límite de 5 segundos para esperar la respuesta.
- La fecha la pone el servidor, porque la placa no tiene reloj.

### Errores y cómo corregirlos

> **La placa busca una carpeta que no existe.** [ESP8266_MYSQL.ino](ESP8266_MYSQL/ESP8266_MYSQL.ino#L59), línea 59.
> **Por qué está mal:** pide `/quintob/index.php`, pero la carpeta se llama `quintod`. El servidor contesta 404 y no guarda nada.
> **Cómo mejorarlo:** usar la misma ruta en los dos lados: `String url = "/quintod/index.php?temp=";`.

> **La placa no se entera si algo falló.** [ESP8266_MYSQL.ino](ESP8266_MYSQL/ESP8266_MYSQL.ino#L64-L75), líneas 64 a 75.
> **Por qué está mal:** espera la respuesta, pero nunca la lee. Un 404 o un error de MySQL se ven igual que un envío correcto.
> **Cómo mejorarlo:** leer la primera línea, que trae el código:
>
> ```cpp
> String estado = client.readStringUntil('\n');
> Serial.println(estado);          // HTTP/1.1 200 OK
> ```
>
> La biblioteca `ESP8266HTTPClient` lo hace más fácil. Hay un ejemplo en [petición HTTP POST](../../../Unidad-2/Trabajos/6.%20peticion-http-post/README.md).

> **Se puede inyectar SQL desde la dirección.** [index.php](quintod/index.php#L17), línea 17.
> **Por qué está mal:** los valores se unen directamente a la consulta. Al enviar `temp=0,0),(CURRENT_TIMESTAMP,99` y `hum=99` se guardaron dos filas falsas con una sola petición.
> **Cómo mejorarlo:** validar los datos y usar una consulta preparada:
>
> ```php
> $temperatura = filter_input(INPUT_GET, 'temp', FILTER_VALIDATE_FLOAT);
> $humedad = filter_input(INPUT_GET, 'hum', FILTER_VALIDATE_FLOAT);
>
> if (!is_float($temperatura) || !is_float($humedad)) {
>     http_response_code(400);
>     exit('Datos no válidos');
> }
>
> $consulta = $conexion->prepare(
>     'INSERT INTO datos (fecha, temperatura, humedad) VALUES (NOW(), ?, ?)'
> );
> $consulta->bind_param('dd', $temperatura, $humedad);
> $consulta->execute();
> ```
>
> Con este cambio, la misma petición recibió un 400 y no guardó nada.

> **Las lecturas fallidas se envían.** [ESP8266_MYSQL.ino](ESP8266_MYSQL/ESP8266_MYSQL.ino#L38-L39), líneas 38 y 39.
> **Por qué está mal:** si el sensor se desconecta, `readTemperature` devuelve `nan`. La placa manda `temp=nan`, MySQL lo rechaza y `index.php` no avisa del error.
> **Cómo mejorarlo:** revisar antes de enviar:
>
> ```cpp
> if (isnan(h) || isnan(t)) {
>   Serial.println("No se pudo leer el sensor");
>   delay(2000);
>   return;
> }
> ```

> **Se usa el usuario root sin contraseña.** [index.php](quintod/index.php#L8-L13), líneas 8 a 13.
> **Por qué está mal:** quien logre usar esta página tiene permiso para borrar todas las bases. Además, `$contrasena` se declara y no se usa.
> **Cómo mejorarlo:** crear un usuario que solo pueda insertar en `datos`, y guardar su contraseña en un archivo fuera del repositorio.

### Mejoras opcionales

- Mandar los datos con POST: una petición GET no debería cambiar información.
- El DHT11 entrega una lectura nueva cada segundo como máximo. Basta con leerlo justo antes de enviar.

### Configuración modificada

- La red, la contraseña y la dirección IP pasaron a `credenciales.h`, que no se sube. `credenciales.example.h` muestra qué escribir.
- Se agregó `datos.sql`, porque el trabajo no incluía la creación de la tabla.
- Había dos copias de `index.php` que solo cambiaban en el nombre de la base. Se conservó la de `dhtquintod`.

## Conceptos para repasar

- Peticiones HTTP
- Inyección SQL y consultas preparadas
- Código de respuesta HTTP
- `millis` para repetir tareas

[Volver a los trabajos](../README.md)
