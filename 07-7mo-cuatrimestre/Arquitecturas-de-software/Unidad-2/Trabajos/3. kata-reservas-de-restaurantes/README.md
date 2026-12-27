# Kata: reservas de restaurantes

Servicio en línea para reservar mesas en varios restaurantes, diseñado con microservicios.

## Objetivo

Hacer el diagrama de contexto y el de contenedores con el estilo de **microservicios**.

**Lo que pide el cliente**

| Tema | Necesidad |
|---|---|
| Clientes | Buscar restaurantes, reservar, recibir confirmación por correo y SMS, y dejar reseñas |
| Restaurantes | Administrar sus mesas, recibir avisos de reservas nuevas, definir cancelaciones y tarifas, y publicar promociones |
| Soporte | Ayudar a los clientes con sus reservas |
| Contexto | Miles de clientes y decenas de restaurantes, en varias ciudades |

| Requisito | Estado |
|---|---|
| Diagrama de contexto | Cumple parcialmente: dos relaciones están intercambiadas |
| Microservicios con su propia base de datos | Cumple |
| Cubrir todas las necesidades | Cumple parcialmente: faltan reseñas, promociones y políticas |

## Resultado

### Contexto

![Diagrama de contexto: soporte, restaurante y cliente usan el sistema de reservas, que envía avisos por un sistema de mensajería](imagenes/contexto.webp)

### Contenedores

![Diagrama de contenedores: una SPA llama a una API, que reparte el trabajo entre los microservicios de mesas, reservas y notificaciones, cada uno con su base de datos](imagenes/contenedores-microservicios.webp)

La API funciona como **puerta de entrada** (*API Gateway*): la página solo conoce una dirección y no necesita saber cuántos microservicios hay.

Archivos editables: [contexto](diagramas/contexto.drawio) · [microservicios](diagramas/contenedores-microservicios.drawio)

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación de los diagramas con cada necesidad del cliente.

### Lo que está bien

- Cada microservicio tiene su propia base de datos y ninguno lee la de otro.
- Todas las relaciones entre contenedores indican qué se envía y con qué protocolo.
- Usa protocolos adecuados para los avisos: SMTP para correo y SMPP para mensajes de texto.

### Errores y cómo corregirlos

> **Las acciones de soporte y cliente están intercambiadas.** Los dos diagramas.
> **Por qué está mal:** según las flechas, soporte «busca restaurantes y realiza reservas» y el cliente «ayuda a los clientes».
> **Cómo mejorarlo:** cambiar los dos textos de lugar. Leer cada flecha como una oración ayuda a detectarlo: «*Cliente* busca restaurantes en el *sistema*».

> **Reservar una mesa no comprueba si está libre.** Diagrama de contenedores.
> **Por qué está mal:** las mesas están en un microservicio y las reservas en otro, y no se comunican. Dos clientes podrían reservar la misma mesa.
> **Cómo mejorarlo:** que el servicio de reservas consulte y aparte la mesa antes de confirmar. Otra opción es unirlos: si dos servicios siempre se necesitan, quizá son uno solo.

> **Faltan funciones.** Diagrama de contenedores.
> **Por qué está mal:** no se ve dónde se guardan los restaurantes, las reseñas, las promociones ni las políticas de cancelación. Tampoco dónde se buscan.
> **Cómo mejorarlo:** agregar un microservicio de restaurantes, con políticas y promociones, y otro de reseñas.

> **La API tiene que recordar enviar el aviso.** Relación entre la API y el servicio de notificaciones.
> **Por qué está mal:** si la reserva se guarda y la API falla después, el cliente no recibe su confirmación.
> **Cómo mejorarlo:** que el servicio de reservas publique el evento «reserva creada» en una cola, y el de notificaciones lo reciba cuando esté disponible:
>
> ```mermaid
> flowchart LR
>     A[API] --> R[Reservas]
>     R -- reserva creada --> Q[[Cola de mensajes]]
>     Q --> N[Notificaciones]
>     N --> M[Sistema de mensajería]
>     M --> C([Cliente])
>     M --> E([Restaurante])
> ```

### Mejoras opcionales

- Corregir «PosgreSQL» por **PostgreSQL** y la frase repetida en la descripción de soporte.
- Empezar con menos piezas. Para decenas de restaurantes, una arquitectura basada en servicios da resultados parecidos y es más fácil de operar.

## Conceptos para repasar

- Microservicio y base de datos privada
- API Gateway
- Eventos y colas de mensajes

[Volver a los trabajos](../README.md)
