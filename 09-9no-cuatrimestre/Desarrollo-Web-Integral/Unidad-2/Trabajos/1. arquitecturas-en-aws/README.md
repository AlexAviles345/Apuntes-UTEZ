# Arquitecturas en AWS

Diagramas de tres sistemas en la región de México: una aplicación escolar de concursos, una empresa de servicios financieros y un portal para una maestría en línea.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Diseñar la arquitectura de una app escolar de concursos y retos | [Diagrama 1](#1-app-escolar-de-concursos-y-retos) | Cumple parcialmente |
| Diseñar la de una fintech que no puede caerse | [Diagrama 2](#2-fintech-que-no-puede-caerse) | Cumple parcialmente |
| Diseñar la de un portal de maestría en línea | [Diagrama 3](#3-portal-de-maestría-en-línea) | Cumple parcialmente |

No se conserva el enunciado. Los casos se conocen por el título de cada diagrama, así que no se sabe si pedían un número de usuarios, un presupuesto o servicios obligatorios.

## Cómo leer los diagramas

| Símbolo | Servicio |
|---|---|
| Flama | WAF, filtro de peticiones maliciosas |
| Octágono bajo con ramas | Balanceador de carga (ALB) |
| Caja T4g sobre flecha naranja | Servidores EC2 en Auto Scaling |
| Octágono en capas | DynamoDB |
| **P** y **R** | RDS principal y réplica |
| Cubeta azul | S3 |
| Torre con globo | CloudFront |

## 1. App escolar de concursos y retos

![WAF, dos balanceadores con dos servidores cada uno y dos tablas de DynamoDB](imagenes/app-de-concursos.webp)

La gente entra por el WAF y un balanceador reparte entre dos servidores web. Ellos llaman a un segundo balanceador con otros dos servidores, que son los que consultan los datos.

## 2. Fintech que no puede caerse

![CloudFront con S3, WAF, dos balanceadores con tres servidores cada uno y RDS con réplica](imagenes/fintech.webp)

La página se descarga desde CloudFront y S3. Las operaciones entran por el WAF y pasan por dos grupos de tres servidores hasta RDS, que tiene una réplica.

## 3. Portal de maestría en línea

![WAF, balanceadores con dos y tres servidores, RDS con réplica y CloudFront con dos cubetas de S3](imagenes/portal-de-maestria.webp)

Repite el esquema de dos grupos y agrega CloudFront con dos cubetas para los materiales.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La base es buena: ningún diagrama depende de un solo servidor. Fallan algunas conexiones y la parte de datos.
**Comprobado con:** la documentación de cada servicio. No se crearon los recursos en AWS.

### Lo que está bien

- Los servidores web y los de reglas están separados, así que cada grupo crece por su cuenta.
- Hay WAF en los tres casos y Auto Scaling en los dos niveles.
- La región de México reduce la espera para usuarios del país.
- T4g es una familia económica, adecuada para cargas que no son constantes.

### Errores y cómo corregirlos

> **La fintech sí se puede caer.** [Diagrama 2](#2-fintech-que-no-puede-caerse).
> **Por qué está mal:** la base tiene una réplica de lectura. Si la principal falla, la réplica no toma su lugar sola: alguien debe promoverla y cambiar la conexión.
> **Cómo mejorarlo:** activar **Multi-AZ**, que mantiene una copia al día en otra zona y cambia sola en uno o dos minutos. La réplica puede quedarse para los reportes.

> **CloudFront está conectado a los servidores, no al estudiante.** [Diagrama 3](#3-portal-de-maestría-en-línea).
> **Por qué está mal:** la red de entrega existe para que el navegador descargue de un lugar cercano. Si el servidor baja el archivo y lo reenvía, se pierde esa ventaja y se ocupa el servidor.
> **Cómo mejorarlo:** la flecha debe ir del usuario a CloudFront. El servidor solo entrega un enlace firmado que vence en unos minutos.

> **Una tabla de DynamoDB apunta a otra.** [Diagrama 1](#1-app-escolar-de-concursos-y-retos).
> **Por qué está mal:** DynamoDB ya guarda cada dato en tres zonas; no necesita una copia dibujada. Y si es otra tabla, quien la consulta es la aplicación, no la primera tabla.
> **Cómo mejorarlo:** dejar un solo símbolo con los nombres de las tablas, por ejemplo `Concursos` y `Participaciones`.

> **No se ven las zonas de disponibilidad.** Los tres diagramas.
> **Por qué está mal:** tres servidores en la misma zona se apagan juntos.
> **Cómo mejorarlo:** dibujar dos zonas y repartir en ellas servidores y base de datos.

> **Faltan etiquetas.** Los tres diagramas.
> **Por qué está mal:** dos muestran un rombo azul sin nombre, que parece una caché en memoria, y las cubetas de S3 no dicen qué guardan. Quien no hizo el diagrama tiene que adivinar.
> **Cómo mejorarlo:** nombrar cada pieza por su función: "materiales", "entregas", "sesiones".

### Así quedaría la fintech

```mermaid
flowchart TB
    U["Cliente"] --> CF["CloudFront + WAF"]
    CF --> S["S3<br>página"]
    CF --> A1["ALB público"]
    subgraph Region["mx-central-1"]
        subgraph ZA["Zona A"]
            W1["Web"]
            P1["Reglas"]
            DB[("RDS principal")]
        end
        subgraph ZB["Zona B"]
            W2["Web"]
            P2["Reglas"]
            SB[("RDS en espera")]
        end
        A1 --> W1 & W2
        W1 & W2 --> A2["ALB interno"]
        A2 --> P1 & P2
        P1 & P2 --> DB
        DB -. "copia al momento" .-> SB
    end
```

### Mejoras opcionales

- Preguntar qué significa "no puede caerse": ¿cuántos minutos al mes se aceptan? Con 99.9 % son 43 minutos; con 99.99 %, cuatro.
- En la fintech, agregar registro de auditoría con CloudTrail y cifrado con KMS.
- En la app de concursos, S3 si los participantes suben fotos o archivos.
- Una arquitectura más simple para la app escolar: si solo la usa una escuela, un grupo de servidores basta.

## Conceptos para repasar

- [Leer un diagrama de AWS](../../Guia%20de%20estudio%20-%20Teoria.md#12-leer-un-diagrama-de-aws)
- [Réplica y Multi-AZ](../../Guia%20de%20estudio%20-%20Teoria.md#réplica-y-multi-az-no-son-lo-mismo)
- [Arquitecturas que se repiten](../../Guia%20de%20estudio%20-%20Teoria.md#13-cuatro-arquitecturas-que-se-repiten)

[Volver a los trabajos](../README.md)
