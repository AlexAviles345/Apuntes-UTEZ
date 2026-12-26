# Petición HTTP POST

Una placa ESP8266 envía un usuario y una contraseña a un servidor PHP, y muestra la respuesta.

## Objetivo

| Requisito | Estado |
|---|---|
| Conectar la placa al Wi-Fi | Cumple |
| Enviar datos con el método POST | Cumple parcialmente: falla con algunos caracteres |
| Mostrar el código y la respuesta del servidor | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant E as ESP8266
    participant P as index.php
    E->>P: POST con user=alumno&pass=...
    P-->>E: 200 y un saludo
    Note over E: Lo muestra y espera 3 segundos
```

Con GET, los datos viajan en la dirección. Con POST van en el cuerpo de la petición, y el encabezado `Content-Type` dice en qué formato están.

- [ESP8266_HTTP_POST.ino](ESP8266_HTTP_POST/ESP8266_HTTP_POST.ino) envía los datos.
- [index.php](5DHTTP/index.php) los recibe con `$_POST` y contesta.

## Ejecución

1. Instala [XAMPP](https://www.apachefriends.org/es/index.html), inicia **Apache** y copia la carpeta `5DHTTP` en `C:\xampp\htdocs\`.
2. En la carpeta `ESP8266_HTTP_POST`, copia `credenciales.example.h` con el nombre `credenciales.h`. Escribe tu red y la dirección IP de tu computadora.
3. Sube el programa a una placa ESP8266 y abre el monitor serie a 9600 baudios.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** simulación del programa de la placa y pruebas reales de `index.php` con PHP 7.3.

### Lo que está bien

- Comprueba que haya Wi-Fi antes de cada envío.
- Distingue entre un error de conexión (código negativo) y una respuesta del servidor.
- Cierra la conexión con `http.end()`.

### Errores y cómo corregirlos

> **Los datos no se codifican.** [ESP8266_HTTP_POST.ino](ESP8266_HTTP_POST/ESP8266_HTTP_POST.ino#L31), línea 31.
> **Por qué está mal:** `&` separa los campos. Si el usuario es `a&b`, al servidor solo llega `a`.
> **Cómo mejorarlo:** convertir los símbolos especiales antes de enviar: `&` se escribe `%26` y el espacio, `%20`. También se puede enviar JSON, que no tiene ese problema.

> **La contraseña viaja sin protección y regresa en la respuesta.** [ESP8266_HTTP_POST.ino](ESP8266_HTTP_POST/ESP8266_HTTP_POST.ino#L31-L36) e [index.php](5DHTTP/index.php#L6), línea 6.
> **Por qué está mal:** con HTTP, cualquiera en la misma red puede leerla. El servidor además la muestra en pantalla.
> **Cómo mejorarlo:** usar HTTPS y no devolver nunca una contraseña. Para dispositivos es mejor un token que se pueda cancelar.

> **La página acepta código HTML.** [index.php](5DHTTP/index.php#L3-L6), líneas 3 a 6.
> **Por qué está mal:** el nombre se muestra tal como llega. Al enviar `<b>hola</b>`, el navegador lo interpreta como formato. De la misma forma se podría insertar un script.
> **Cómo mejorarlo:** convertir el texto antes de mostrarlo:
>
> ```php
> $user = $_POST['user'] ?? '';
> echo 'Hola ' . htmlspecialchars($user);
> ```

### Mejoras opcionales

- Mostrar la respuesta también cuando el código no es 200, porque ahí suele venir la explicación.

### Configuración modificada

- La red, la contraseña, la dirección del servidor y los datos de ejemplo pasaron a `credenciales.h`, que no se sube.

## Conceptos para repasar

- Métodos GET y POST
- Códigos de respuesta
- Codificar datos de un formulario
- Ataques XSS

[Volver a los trabajos](../README.md)
