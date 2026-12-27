# Atínale al precio

Seis arquitecturas típicas con su presupuesto mensual, para descubrir en qué se va el dinero.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Diseñar seis arquitecturas distintas | Un diagrama por caso | Cumple parcialmente |
| Calcular cuánto cuesta cada una al mes | Una captura de presupuesto por caso | Cumple parcialmente |

No se conserva el enunciado. Los casos se conocen por el nombre de cada archivo.

## Resultados

Precios en dólares al mes, bajo demanda en `us-east-1`, tal como se calcularon al hacer el trabajo.

| Caso | Cómputo | Red | Archivos | Datos | **Total** | En qué se va |
|---|---|---|---|---|---|---|
| [Landing y contacto](#1-landing-y-contacto) | 30.94 | — | 0.99 | 3.75 | **35.68** | Lambda, 87 % |
| [E-commerce](#2-e-commerce) | 67.60 | 15.33 | — | 111.40 | **194.33** | Datos, 57 % |
| [CRUD web escolar](#3-crud-web-escolar) | 140.16 | 33.95 | 1.32 | 99.28 | **274.71** | Servidores, 51 % |
| [Streaming de video](#4-streaming-de-video) | 524.20 | 53.29 | 0.54 | 8.58 | **586.61** | Servidores, 89 % |
| [Microservicios](#5-microservicios) | 655.25 | 44.53 | 3.96 | 49.64 | **753.37** | Servidores, 87 % |
| [Evento masivo](#6-evento-masivo) | 280.32 | — | 1.76 | 482.53 | **764.61** | Datos, 63 % |

La cuenta de Lambda está explicada paso a paso en [Calcular un presupuesto](../../Guia%20de%20estudio%20-%20Teoria.md#15-calcular-un-presupuesto).

## 1. Landing y contacto

| Arquitectura | Presupuesto |
|---|---|
| ![CloudFront, S3, Lambda y DynamoDB en línea](imagenes/landing-y-contacto.webp) | ![Presupuesto de 35.68 dólares](imagenes/landing-y-contacto-precio.webp) |

Sin servidores encendidos: es la opción correcta para una página con un formulario.

## 2. E-commerce

| Arquitectura | Presupuesto |
|---|---|
| ![CloudFront, balanceador, dos servidores, Redis y RDS](imagenes/e-commerce.webp) | ![Presupuesto de 194.33 dólares](imagenes/e-commerce-precio.webp) |

## 3. CRUD web escolar

| Arquitectura | Presupuesto |
|---|---|
| ![Balanceador, dos servidores M5, RDS y S3](imagenes/crud-web-escolar.webp) | ![Presupuesto de 274.71 dólares](imagenes/crud-web-escolar-precio.webp) |

## 4. Streaming de video

| Arquitectura | Presupuesto |
|---|---|
| ![CloudFront hacia S3 y hacia un balanceador con dos servidores y DynamoDB](imagenes/streaming-vod.webp) | ![Presupuesto de 586.61 dólares](imagenes/streaming-vod-precio.webp) |

El diagrama mejor conectado: el video sale de S3 y los servidores solo atienden la API.

## 5. Microservicios

| Arquitectura | Presupuesto |
|---|---|
| ![Balanceador, tres servidores, RDS y S3](imagenes/microservicios.webp) | ![Presupuesto de 753.37 dólares](imagenes/microservicios-precio.webp) |

## 6. Evento masivo

| Arquitectura | Presupuesto |
|---|---|
| ![CloudFront, un servidor grande, Redis, RDS y S3 en línea](imagenes/evento-masivo.webp) | ![Presupuesto de 764.61 dólares](imagenes/evento-masivo-precio.webp) |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los servicios elegidos corresponden a cada caso, pero el más caro es también el más frágil, y falta el costo que domina en dos de ellos.
**Comprobado con:** se repitieron las cuentas de servidores, Lambda, S3 y totales con los precios por hora; todas coinciden, salvo un centavo de redondeo en microservicios.

### Lo que está bien

- Cada caso usa piezas distintas y con sentido: Lambda para lo esporádico, Redis para lo que se lee mucho y CloudFront para archivos.
- Las sumas son correctas.
- Comparar los seis deja ver que el cómputo no siempre es lo más caro.

### Errores y cómo corregirlos

> **El evento masivo depende de un solo servidor.** [Caso 6](#6-evento-masivo).
> **Por qué está mal:** si ese M6i 2xlarge se reinicia, no hay sitio, y es justo el caso con más visitas de golpe. Es un punto único de falla de 280 dólares al mes.
> **Cómo mejorarlo:** cuatro M6i large cuestan lo mismo (4 × $70.08 = $280.32). Con un balanceador y Auto Scaling, si uno falla quedan tres, y se agregan más solo durante el evento.

> **Falta el costo de la descarga.** Casos con CloudFront: [1](#1-landing-y-contacto), [2](#2-e-commerce), [4](#4-streaming-de-video) y [6](#6-evento-masivo).
> **Por qué está mal:** en una plataforma de video, lo caro es entregar los datos. Los $0.54 de S3 equivalen a unos 23 GB guardados, pocas horas de video, y no aparece nada por descargarlos.
> **Cómo mejorarlo:** estimar personas × GB. Diez mil personas que ven 2 GB son 20 TB. Con un precio de ejemplo de $0.05 por GB y el primer TB gratis, serían $950: más que todo lo demás junto.

> **El CRUD escolar está sobrado.** [Caso 3](#3-crud-web-escolar).
> **Por qué está mal:** dos M5 large, con 8 GB cada uno, son demasiado para altas y bajas de una escuela. Cuestan la mitad del presupuesto.
> **Cómo mejorarlo:** dos T4g small ($0.0168 por hora) son $24.53 al mes en lugar de $140.16. Si se quedan cortos, se cambia el tamaño.

> **Balanceador de red para una página web.** [Caso 3](#3-crud-web-escolar), captura de presupuesto.
> **Por qué está mal:** el tipo `Network` reparte conexiones sin mirar su contenido. No puede enviar `/api` a un grupo y `/` a otro.
> **Cómo mejorarlo:** usar el tipo `Application`, que es el pensado para HTTP.

> **Servidores Intel y ARM en el mismo grupo.** [Caso 2](#2-e-commerce).
> **Por qué está mal:** T3 es Intel y A1 es ARM. El mismo programa compilado no corre en los dos sin preparar dos versiones. Además, A1 es la primera generación: cuesta más que una T4g medium y rinde menos.
> **Cómo mejorarlo:** dos T4g medium ($24.53 cada una) o dos T3 medium.

> **Flechas que dicen algo que no ocurre.** Casos [1](#1-landing-y-contacto), [2](#2-e-commerce), [3](#3-crud-web-escolar), [5](#5-microservicios) y [6](#6-evento-masivo).
> **Por qué está mal:** S3 no llama a Lambda cuando alguien envía un formulario, Redis no consulta a RDS, y RDS no guarda las fotos en S3.
> **Cómo mejorarlo:** la flecha sale de quien hace la llamada:
>
> | Dice | Debe decir |
> |---|---|
> | S3 → Lambda | Navegador → Lambda |
> | Redis → RDS | Aplicación → Redis y aplicación → RDS |
> | RDS → S3 | Aplicación → S3 |

> **Microservicios que comparten todo.** [Caso 5](#5-microservicios).
> **Por qué está mal:** tres servidores con una sola base no son independientes: un cambio en una tabla puede romper a los tres.
> **Cómo mejorarlo:** una base o un esquema por servicio, y contenedores en ECS Fargate para no pagar tres servidores completos.

### Mejoras opcionales

- Indicar los supuestos junto a cada precio: visitas, GB y horas encendido.
- Revisar los 10 millones de llamadas de la landing. Con 10 mil al mes, Lambda entra completa en la capa gratuita y el caso baja de $35.68 a menos de $5.
- Calcular también con *Savings Plans* de un año para los servidores que nunca se apagan.

## Conceptos para repasar

- [De qué se compone el costo](../../Guia%20de%20estudio%20-%20Teoria.md#14-de-qué-se-compone-el-costo)
- [Arquitecturas que se repiten](../../Guia%20de%20estudio%20-%20Teoria.md#13-cuatro-arquitecturas-que-se-repiten)
- [Leer el nombre de un servidor](../../Guia%20de%20estudio%20-%20Teoria.md#leer-el-nombre-de-un-servidor)

[Volver a los trabajos](../README.md)
