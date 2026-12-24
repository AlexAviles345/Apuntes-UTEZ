# Análisis de una joyería

Análisis de un sistema para vender joyas y administrar su inventario: qué debe hacer, cómo se organiza y cómo se verá. Trabajo en equipo.

El programa en JavaFX está en [Programación orientada a objetos](../../Programación-orientada-a-objetos/Proyecto-integrador/README.md).

| Documento | Contenido |
|---|---|
| [1. Requerimientos](1.%20requerimientos.md) | Problema, objetivos, funciones, calidad y trazabilidad |
| [2. Modelado UML](2.%20modelado-uml.md) | Seis tipos de diagramas |
| [3. Procesos BPMN](3.%20procesos-bpmn.md) | Once procesos y diagrama de contexto |
| [4. Diagramas WAE y pantallas](4.%20diagramas-wae.md) | Páginas, formularios y maquetas |

## Objetivo

Especificar el sistema de un negocio real y modelarlo antes de programarlo.

| Requisito | Estado |
|---|---|
| Documento formal de requerimientos | Cumple parcialmente, no coincide con todo lo que pidió el cliente |
| Diagramas UML | Cumple parcialmente |
| Procesos BPMN | Cumple parcialmente, un proceso se bloquea |
| Diagrama de contexto | Cumple parcialmente |
| Diagramas WAE | Cumple parcialmente |
| Maquetas para teléfono y web | Cumple |
| Elegir arquitectura y metodología | Cumple |

## Resumen

**Problema:** el negocio registra ventas e inventario a mano. Es lento, produce errores y no permite saber qué hay disponible.

**Propuesta:** una tienda para computadora y teléfono, con dos tipos de usuario.

```mermaid
flowchart LR
    C["Cliente"] --> T["Buscar, comprar<br/>y ver su historial"]
    A["Administrador"] --> G["Gestionar artículos,<br/>ofertas y cuentas"]
    T --> S["Servidor"]
    G --> S
    S --> B[("Base de datos")]
```

| Decisión | Elección | Motivo |
|---|---|---|
| Arquitectura | Cliente-servidor | Reúne reglas y datos en un solo lugar y permite varios tipos de cliente |
| Metodología | Scrum | Entrega por partes y permite ajustar con el cliente |

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** comparación entre las respuestas del cliente, los requerimientos y los diagramas, y recorrido de cada proceso.

### Lo que está bien

- Cada requerimiento tiene entradas, salidas, reglas, criterios y prioridad.
- Muchos requisitos de calidad se pueden medir: 1 segundo por búsqueda, 500 usuarios, 1 hora de mantenimiento al mes.
- Las funciones principales se siguen desde el requerimiento hasta la pantalla.
- Los procesos incluyen errores y reintentos.

### Errores y cómo corregirlos

Aquí están los más importantes. Cada documento explica los demás.

> **El sistema incluye funciones que el cliente rechazó y omite otras que pidió.** [Trazabilidad](1.%20requerimientos.md#trazabilidad-con-lo-que-pidió-el-cliente).
> **Por qué está mal:** se invierte trabajo en ofertas, con prioridad muy alta, mientras faltan las alertas de inventario bajo.
> **Cómo mejorarlo:** revisar la tabla con el cliente y cambiar el documento antes de programar.

> **«Gestionar método de pago» nunca termina.** [Procesos BPMN](3.%20procesos-bpmn.md#gestionar-método-de-pago).
> **Por qué está mal:** se elige un solo método, pero después se espera a los tres.
> **Cómo mejorarlo:** unir los caminos con una compuerta exclusiva.

> **Se piden datos que el sistema no debe tener.** [Actividades](2.%20modelado-uml.md#actividades).
> **Por qué está mal:** pedir el NIP de la tarjeta o la contraseña de PayPal pone en riesgo el dinero del cliente.
> **Cómo mejorarlo:** enviar al cliente a la página del proveedor de pagos y guardar solo la confirmación.

> **Las medidas de seguridad del documento no siempre llegan a los diagramas.**
> **Por qué está mal:** se exige bloquear la cuenta tras tres intentos, y ningún diagrama lo muestra. Confirmar cambios con contraseña aparece en las actividades, pero no en los casos de uso ni en BPMN.
> **Cómo mejorarlo:** revisar cada requisito de seguridad y señalar en qué diagrama aparece.

> **La aplicación se conecta directamente a la base de datos.** [Despliegue](2.%20modelado-uml.md#componentes-y-despliegue).
> **Por qué está mal:** la arquitectura elegida concentra las reglas en un servidor, pero ese servidor no aparece.
> **Cómo mejorarlo:** agregar un servidor web entre los clientes y la base.

### Mejoras opcionales

- Definir un primer sprint pequeño: registro, catálogo y compra.
- Escribir los requerimientos también como historias de usuario para el Product Backlog.
- Probar las maquetas con dos o tres clientes antes de programar.

## Conceptos para repasar

- [Requerimientos](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [UML y arquitecturas](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [BPMN y diagrama de contexto](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)
- [Scrum y WAE](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md)

[Volver a la materia](../README.md)
