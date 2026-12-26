# API de Spring Boot en Elastic Beanstalk

Publicar una API hecha en Java. Los pasos son casi los mismos que con [Node.js](../4.%20api-nodejs-en-elastic-beanstalk/README.md). Aquí se explica lo que cambia.

## 1. Preparar la configuración

En `application.properties`, cada dato delicado se lee de una variable. Después de los dos puntos va el valor para tu equipo:

```properties
server.port=${PORT:5000}

spring.datasource.url=jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:tienda}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

Elastic Beanstalk envía las visitas al puerto **5000** en las aplicaciones de Java.

## 2. Crear el .jar

```bash
mvn clean package
```

El archivo queda en `target`. Pruébalo antes de subirlo:

```bash
java -jar target/mi-api-0.0.1-SNAPSHOT.jar
```

## 3. Crear el entorno

1. En **Elastic Beanstalk**, crea la aplicación y un entorno de servidor web.
2. Elige la plataforma **Java**, con la misma versión del proyecto.
3. Sube el `.jar`. Aquí no se comprime.
4. Elige los roles, como en Node.js.
5. En **Propiedades del entorno**, agrega `DB_HOST`, `DB_NAME`, `DB_USER` y `DB_PASSWORD`.
6. Envía la configuración y espera a que el estado sea *Ok*.

## 4. Permitir el paso a la base

Agrega una regla en el grupo de seguridad de la base: puerto 3306 desde el grupo que creó Elastic Beanstalk.

## 5. Probar

Abre el dominio del entorno. Si la API usa Spring Security, responde 401 o 403 en el navegador. Es normal: se prueba en Postman, enviando el token.

## Qué cuidar

> **Escribir las contraseñas en `application.properties`.**
> **Por qué está mal:** quedan dentro del `.jar` y en el repositorio. Un `.jar` se puede abrir como un `.zip`.
> **Cómo mejorarlo:** usar variables, como en el paso 1, y escribir los valores en las propiedades del entorno.

[Teoría: Elastic Beanstalk](../../Guia%20de%20estudio%20-%20Teoria.md#8-publicar-la-api-elastic-beanstalk) · [Volver a los apuntes](../README.md)
