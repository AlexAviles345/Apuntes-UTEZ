# BPMN: comprar un artículo

Proceso de compra de una tienda en línea, con una primera versión y otra corregida. Trabajo individual.

## Objetivo

Representar un proceso con BPMN y separar lo que hace el usuario de lo que hace el sistema.

| Requisito | Estado |
|---|---|
| Un carril por participante | Cumple |
| Tareas de usuario y de servicio | Cumple |
| Compuertas para las decisiones | Cumple |
| Inicio y fin del proceso | Cumple |

## Primera versión

![Proceso de compra desde el carrito](imagenes/01-primera-version.webp)

## Versión corregida

![Proceso de compra desde el menú de artículos hasta el pago](imagenes/02-version-corregida.webp)

La corrección agrega el menú, la vista previa y el número de unidades. También reúne los caminos en un solo final.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** recorrido de los cuatro caminos posibles y comparación con las reglas de BPMN 2.0.

| Camino | Termina en |
|---|---|
| Confirma los datos y tiene fondos | Pago correcto |
| No confirma los datos | Regresa a la vista previa |
| Sin fondos y elige otro método | Regresa a la selección del pago |
| Sin fondos y no elige otro | Fin sin compra |

### Lo que está bien

- Todos los caminos continúan o llegan al final.
- Los iconos distinguen las tareas del usuario y las del sistema.
- Si el pago se rechaza, se puede usar otro método.

### Errores y cómo corregirlos

No hay errores que impidan entender o recorrer el proceso.

### Mejoras opcionales

> **Ninguna tarea procesa el pago.** Después de «Confirma pago» sigue la compuerta.
> **Por qué conviene cambiarlo:** una compuerta solo elige un camino. No consulta ni cobra.
> **Cómo mejorarlo:** agregar la tarea de servicio «Solicitar el cobro» y la pregunta «¿Pago aprobado?».

> **Los dos resultados llegan al mismo final.**
> **Por qué conviene cambiarlo:** no se distingue una compra terminada de una cancelada.
> **Cómo mejorarlo:** usar dos eventos: «Compra realizada» y «Compra cancelada».

```mermaid
flowchart LR
    subgraph U["Usuario"]
        A["Confirmar pago"]
        G{"¿Usar otro método?"}
        M["Elegir método de pago"]
    end
    subgraph S["Sistema"]
        B["Solicitar el cobro"]
        C{"¿Pago aprobado?"}
        D["Registrar la compra"]
        E["Mostrar el rechazo"]
    end
    A --> B --> C
    C -->|Sí| D --> F1(("Compra realizada"))
    C -->|No| E --> G
    G -->|Sí| M --> A
    G -->|No| F2(("Compra cancelada"))
```

- Agregar una tarea de usuario «Revisar los datos» antes de «¿Confirma los datos de la compra?».
- Usar un evento de fin simple. El círculo relleno significa **terminar todo de inmediato** y solo hace falta cuando hay caminos paralelos.

## Conceptos para repasar

- [Compuertas](../../Guia%20de%20estudio%20-%20Teoria.md#5-compuertas)
- [Eventos](../../Guia%20de%20estudio%20-%20Teoria.md#3-eventos)

[Volver a la materia](../../../README.md)
