# Requerimientos funcionales y no funcionales

Investigación que compara varias definiciones de cada tipo de requerimiento. Trabajo individual.

## Objetivo

Explicar qué son los requerimientos funcionales y los no funcionales, y en qué se diferencian, con al menos tres fuentes.

| Requisito | Estado |
|---|---|
| Definir los requerimientos funcionales | Cumple parcialmente |
| Definir los requerimientos no funcionales | Cumple |
| Explicar la diferencia | Cumple |
| Usar tres fuentes o más | Cumple, usa cuatro |

## Resumen

Un requerimiento **funcional** dice qué hace el sistema. Uno **no funcional** dice con qué calidad lo hace o bajo qué límites.

| Aspecto | Funcional | No funcional |
|---|---|---|
| Responde a | ¿Qué debe hacer? | ¿Cómo debe comportarse? |
| Se centra en | Funciones y resultados | Rendimiento, seguridad, usabilidad, disponibilidad |
| Se comprueba con | Escenarios de uso | Mediciones |
| Ejemplo | Calcular el impuesto de una venta | Calcularlo en menos de un segundo |

Los no funcionales suelen agruparse en tres:

- **Rendimiento:** tiempo de respuesta y solicitudes que se atienden a la vez.
- **Seguridad:** medidas contra el acceso no autorizado.
- **Calidad:** usabilidad, confiabilidad y mantenibilidad.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** comparación entre las definiciones del propio trabajo y con la teoría de la materia.

### Lo que está bien

- Reúne varias definiciones en lugar de quedarse con una.
- La tabla comparativa resume bien la diferencia.
- Menciona las dificultades de los no funcionales, como su costo de prueba.

### Errores y cómo corregirlos

> **Una definición habla del ingeniero, no del sistema.** «Acciones específicas que el ingeniero de software debe ser capaz de realizar».
> **Por qué está mal:** un requerimiento funcional describe lo que hace el **sistema** para el usuario.
> **Cómo mejorarlo:** «Describen las acciones que el sistema debe realizar».

> **Los ejemplos funcionales incluyen cosas que no lo son.** Plataformas, colores, fuentes y plazos de finalización.
> **Por qué está mal:** la plataforma es una restricción, los colores pertenecen al diseño y el plazo es parte del proyecto.
> **Cómo mejorarlo:** usar funciones: registrar una venta, buscar un producto, imprimir un recibo.

> **Se dice que los no funcionales no afectan la funcionalidad.** Dos definiciones se contradicen en este punto.
> **Por qué está mal:** un sistema que tarda un minuto en responder tiene la función, pero no se puede usar.
> **Cómo mejorarlo:** «No agregan funciones, pero determinan si las que existen sirven».

### Mejoras opcionales

- Agregar un ejemplo propio de un mismo sistema con ambos tipos.
- Cerrar con una definición propia que una las tres consultadas.

## Conceptos para repasar

- [Funcionales y no funcionales](../../Guia%20de%20estudio%20-%20Teoria.md#2-funcionales-y-no-funcionales)
- [Escribir un buen requerimiento](../../Guia%20de%20estudio%20-%20Teoria.md#8-escribir-un-buen-requerimiento)

[Volver a los trabajos](../README.md)
