# Flujos de trabajo

Cuatro procesos de una joyería representados con diagramas de flujo. Trabajo en equipo.

## Objetivo

Representar los flujos de trabajo principales del negocio antes de modelar el sistema.

| Requisito | Estado |
|---|---|
| Inicio de sesión | Cumple |
| Control de inventario | Cumple parcialmente, falta una conexión |
| Registro de una joya | Cumple parcialmente, hay casos sin salida |
| Compra | Cumple parcialmente, faltan etiquetas y una decisión |

## Diagramas

### Inicio de sesión

![Diagrama de flujo que valida usuario, contraseña y tipo de cuenta](imagenes/01-inicio-de-sesion.webp)

### Inventario

![Diagrama de flujo que compara las existencias físicas con las del sistema](imagenes/02-inventario.webp)

### Registro de una joya

![Diagrama de flujo que clasifica una joya por material y tipo de accesorio](imagenes/03-registro-de-joyas.webp)

### Compra

![Diagrama de flujo de una compra con carrito y dos métodos de pago](imagenes/04-compra.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** recorrido de cada camino, desde el inicio hasta el final.

### Lo que está bien

- Cada proceso tiene un inicio y un final claros.
- Los errores regresan a un paso anterior en lugar de terminar el proceso.
- El inventario vuelve a contar antes de ajustar las cantidades.

### Errores y cómo corregirlos

> **El inventario se interrumpe.** No hay flecha entre «Usuario ingresa datos nuevamente» y la segunda comparación.
> **Por qué está mal:** según el diagrama, el proceso se detiene ahí y nunca se ajusta el sistema.
> **Cómo mejorarlo:** agregar la flecha hacia la segunda comparación.

> **Un reloj nunca se puede registrar.** El registro solo acepta aretes, anillos, collares y pulseras. Con otro accesorio, regresa a «Identificar el tipo» sin fin.
> **Por qué está mal:** el inventario sí incluye relojes. Lo mismo ocurre con un material distinto de plata o acero.
> **Cómo mejorarlo:** elegir el tipo y el material de una lista, con la opción «Otro». Una sola decisión reemplaza a las seis.

> **Las decisiones de la compra no tienen etiquetas.** Ningún camino dice «Sí», «No» u otra condición.
> **Por qué está mal:** no se sabe cuándo se sigue cada flecha.
> **Cómo mejorarlo:** escribir la condición en cada salida: «Efectivo», «Tarjeta», «Seguir comprando».

> **Se comprueban los fondos, pero no se decide nada.** De la comprobación se pasa directamente a «Pagar».
> **Por qué está mal:** una tarjeta sin saldo termina igual que una con saldo.
> **Cómo mejorarlo:** agregar la decisión «¿Tiene fondos?» y, si no, volver a elegir el método de pago.

```mermaid
flowchart TD
    A["Ingresar datos de la tarjeta"] --> B["Solicitar el cobro"]
    B --> C{"¿Fue aprobado?"}
    C -->|Sí| D["Generar recibo"] --> F(["Fin"])
    C -->|No| E["Informar el rechazo"] --> G{"¿Usar otro método?"}
    G -->|Sí| A
    G -->|No| F
```

### Mejoras opcionales

> **El inicio de sesión distingue «el usuario no existe» de «la contraseña es incorrecta».**
> **Por qué conviene cambiarlo:** permite averiguar qué correos tienen cuenta.
> **Cómo mejorarlo:** un solo mensaje para ambos casos: «Usuario o contraseña incorrectos». También conviene limitar los intentos.

- Quien paga en efectivo recoge en la tienda, así que no hace falta pedirle una dirección de entrega.
- Usar los mismos nombres en todos los diagramas: «pendientes» y «aretes» son lo mismo.

## Conceptos para repasar

- [Diagrama de actividades](../../Guia%20de%20estudio%20-%20Teoria.md#5-diagrama-de-actividades)
- [BPMN](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#2-qué-es-bpmn)

[Volver a los trabajos](../README.md)
