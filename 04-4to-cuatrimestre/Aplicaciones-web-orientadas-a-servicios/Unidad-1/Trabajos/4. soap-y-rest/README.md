# Comparación de SOAP y REST

Cuadro comparativo de las dos formas más conocidas de construir un servicio web.

## Objetivo

| Requisito | Estado |
|---|---|
| Definir SOAP y REST | Cumple |
| Comparar funcionamiento, seguridad, escalabilidad y dificultad | Cumple parcialmente |

## Contenido

| | SOAP | REST |
|---|---|---|
| **Qué es** | Un protocolo para intercambiar mensajes con estructura fija | Un estilo de arquitectura; no es un estándar |
| **Funcionamiento** | Mensajes XML con un sobre, un encabezado opcional y un cuerpo | Peticiones HTTP a direcciones que representan recursos |
| **Formato** | XML | Normalmente JSON; también XML, HTML u otros |
| **Transporte** | HTTP, SMTP y otros | HTTP |
| **Seguridad** | HTTPS y WS-Security, que puede firmar o cifrar partes del mensaje | HTTPS, y autenticación con OAuth 2.0 o tokens JWT |
| **Escalabilidad** | Más trabajo por mensaje, por el tamaño del XML | Fácil: cada petición lleva todo lo necesario |
| **Dificultad** | Mayor: requiere WSDL y herramientas que generan código | Menor: basta un cliente HTTP |
| **Conviene cuando** | Se necesita un contrato estricto o integrarse con sistemas empresariales | Se construye una API para web o móvil |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La comparación es clara, pero tiene un error en la escalabilidad.
**Comprobado con:** la especificación de SOAP 1.2 del W3C.

### Lo que está bien

- Aclara que REST no es un estándar.
- Organiza la información por criterios, así que es fácil de comparar.

### Errores y cómo corregirlos

> **SOAP no guarda los mensajes anteriores.**
> **Por qué está mal:** el cuadro decía que "el servidor mantiene el estado al almacenar todos los mensajes anteriores intercambiados con un cliente". La especificación describe a SOAP como un intercambio de mensajes en un solo sentido y **sin estado**. Un servicio puede guardar el estado de una sesión, pero eso lo decide quien lo programa.
> **Cómo mejorarlo:** explicar que SOAP suele costar más de escalar porque sus mensajes son más grandes y procesar XML requiere más trabajo.

> **Falta decir cuándo conviene cada uno.**
> **Por qué está mal:** un cuadro comparativo ayuda a decidir, y con cinco criterios separados no queda claro cuál elegir.
> **Cómo mejorarlo:** agregar una conclusión, como la última fila de la tabla.

## Conceptos para repasar

- [SOAP](../../Guia%20de%20estudio%20-%20Teoria.md#5-soap)
- [REST](../../Guia%20de%20estudio%20-%20Teoria.md#6-rest)

[Volver a los trabajos](../README.md)
