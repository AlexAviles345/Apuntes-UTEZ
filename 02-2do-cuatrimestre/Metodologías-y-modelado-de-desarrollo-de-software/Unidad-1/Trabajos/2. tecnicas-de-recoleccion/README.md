# Técnicas de recolección de requerimientos

Entrevista, cuestionario y observación en una joyería local para descubrir qué sistema necesitaba. Trabajo en equipo, punto de partida del [proyecto integrador](../../../Proyecto-integrador/README.md).

## Objetivo

Aplicar técnicas de recolección con un cliente real y sacar conclusiones para el sistema.

| Requisito | Estado |
|---|---|
| Aplicar un cuestionario | Cumple |
| Hacer una entrevista | Cumple parcialmente, no se registraron las preguntas ni las respuestas |
| Observar el trabajo del negocio | Cumple parcialmente, solo aparece en las conclusiones |
| Presentar conclusiones | Cumple |

## Qué se descubrió

El negocio diseña y vende joyería de plata. Anota las ventas, las compras y el inventario a mano, en una libreta.

| Tema | Respuesta del cliente |
|---|---|
| Usuarios del sistema | Miembros de la empresa y clientes |
| Plataformas | Varias: computadora y teléfono |
| Organización del catálogo | Por tipo: anillos, collares, pulseras |
| Etiquetas y códigos de barras | Sí |
| Historial de compras de los clientes | Sí |
| Acceso | Con contraseña |
| Alertas de inventario bajo | Sí, por correo y en el sistema |
| Reportes | Detallados por cada venta |
| Cambios de precio | Manuales, con aprobación del gerente |
| Varios idiomas y monedas | Sí |
| Registro del cuidado de las joyas y del equipo de trabajo | Sí |
| Facturas | No |
| Promociones y descuentos | No |
| Búsqueda avanzada | No |
| Manual de usuario | No |

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** revisión de cada pregunta y comparación de las respuestas con las conclusiones y con los requerimientos del proyecto.

### Lo que está bien

- Se consultó a un cliente real y se combinaron tres técnicas.
- Las preguntas cubren usuarios, datos, plataformas y seguridad.
- La conclusión parte de un problema concreto: el registro a mano.

### Errores y cómo corregirlos

> **La entrevista y la observación no tienen evidencia.** Solo se muestran las respuestas del cuestionario.
> **Por qué está mal:** sin registro no se puede saber de dónde sale cada requerimiento ni volver a consultarlo.
> **Cómo mejorarlo:** anotar la fecha, el rol de la persona, las preguntas y lo observado paso a paso.

> **Hay preguntas repetidas.** Búsqueda avanzada y compatibilidad con varias plataformas aparecen dos veces.
> **Por qué está mal:** alargan el cuestionario sin dar información nueva.
> **Cómo mejorarlo:** revisar la lista completa antes de enviarla y probarla con otra persona.

> **Varias respuestas no llegaron a los requerimientos.** Alertas de inventario, reportes, idiomas y monedas.
> **Por qué está mal:** el cliente las pidió y el sistema propuesto no las incluye. También ocurrió lo contrario: se agregaron promociones y búsqueda avanzada, que había descartado.
> **Cómo mejorarlo:** hacer una [tabla de trazabilidad](../../../Proyecto-integrador/1.%20requerimientos.md#trazabilidad-con-lo-que-pidió-el-cliente) que una cada respuesta con su requerimiento.

### Mejoras opcionales

- Cambiar preguntas de «sí o no» por otras que expliquen el motivo: «¿Cómo decides cuándo volver a comprar un producto?».
- Preguntar primero por el problema y después por las funciones.

## Conceptos para repasar

- [Técnicas de recolección](../../Guia%20de%20estudio%20-%20Teoria.md#5-técnicas-de-recolección)
- [Validar y dar seguimiento](../../Guia%20de%20estudio%20-%20Teoria.md#9-validar-y-dar-seguimiento)

[Volver a los trabajos](../README.md)
