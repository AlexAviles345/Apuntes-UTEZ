# Kata: calificación de tareas

Sistema que ejecuta y califica tareas de programación de una universidad. Se diseñó dos veces, con dos estilos de arquitectura.

## Objetivo

Hacer el diagrama de contexto y comparar cómo cambian los contenedores al usar **capas** o **microkernel**.

**Lo que pide el cliente**

| Tema | Necesidad |
|---|---|
| Estudiantes | Subir su código, con todos los intentos que quieran antes de la fecha límite |
| Profesores | Definir la fecha límite y los criterios de calificación, como pruebas o métricas |
| Sistema | Ejecutar el código, calificarlo y guardar todo para auditoría |
| Plagio | Comparar con otras tareas y usar un servicio externo |
| Integración | Conectarse con el sistema de aprendizaje de la universidad (LMS), que es antiguo y difícil de cambiar |
| Contexto | Más de 300 estudiantes al año, presupuesto muy bajo y auditoría anual del Estado |

| Requisito | Estado |
|---|---|
| Diagrama de contexto | Cumple |
| Contenedores con arquitectura por capas | Cumple |
| Contenedores con microkernel | No cumple: es otro estilo y está incompleto |

## Resultado

### Contexto

![Diagrama de contexto: estudiante, profesor, personal administrativo y entidad estatal usan el sistema de calificación, conectado con un detector de plagio y el LMS](imagenes/contexto.webp)

### Contenedores: por capas

![Diagrama de contenedores con una sola aplicación web y una base de datos MySQL](imagenes/contenedores-capas.webp)

Toda la aplicación se publica como una sola pieza. Las capas están dentro de ella, por eso aquí no se ven: se mostrarían en el diagrama de componentes.

### Contenedores: microkernel

![Diagrama de contenedores con una SPA, tres servicios y una base de datos, varios sin relación entre sí](imagenes/contenedores-microkernel.webp)

Archivos editables: [contexto](diagramas/contexto.drawio) · [capas](diagramas/contenedores-capas.drawio) · [microkernel](diagramas/contenedores-microkernel.drawio)

## ¿Qué estilo conviene?

| Criterio | Capas | Microkernel |
|---|---|---|
| Presupuesto bajo | Mejor: es simple y conocido | Requiere diseñar los contratos de los plugins |
| Agregar otro lenguaje de programación | Hay que cambiar la aplicación | Mejor: se agrega un plugin |
| Cambiar el servicio de plagio o el LMS | Afecta el código principal | Mejor: se cambia un plugin |

Con poco presupuesto y un solo lenguaje, bastan las capas. Si se califican muchos lenguajes con reglas distintas, conviene el microkernel.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación de los diagramas con las necesidades y con la definición de cada estilo.

### Lo que está bien

- Incluye a la entidad estatal que audita, un usuario fácil de olvidar.
- Separa los sistemas externos de lo que se va a construir.
- El diagrama por capas indica tecnología y protocolo en cada parte.

### Errores y cómo corregirlos

> **El microkernel no tiene núcleo ni plugins.** Diagrama de contenedores con microkernel.
> **Por qué está mal:** muestra servicios separados que se llaman por HTTP. Eso se parece a una arquitectura basada en servicios. En un microkernel hay un núcleo mínimo y los plugins se conectan a él.
> **Cómo mejorarlo:** dejar en el núcleo lo que siempre se usa y sacar a plugins lo que puede cambiar:
>
> ```mermaid
> flowchart LR
>     W[Aplicación web] --> N[Núcleo: tareas, intentos y calificaciones]
>     N --> P1[Plugin: Java]
>     N --> P2[Plugin: Python]
>     N --> P3[Plugin: plagio]
>     N --> P4[Plugin: LMS]
>     N --> BD[(MySQL)]
>     P3 --> T[Detector externo]
>     P4 --> L[LMS]
> ```

> **Hay contenedores sin conectar.** Mismo diagrama: la base de datos, el contenedor LMS y la SPA.
> **Por qué está mal:** nadie guarda datos en MySQL, la SPA no llama a ningún servicio y lo que llega del LMS no va a ninguna parte. Un contenedor sin relaciones no participa en el sistema.
> **Cómo mejorarlo:** seguir una tarea de principio a fin y dibujar cada paso: subir, guardar, ejecutar, calificar y registrar la nota.

> **Quedó texto de la plantilla.** Tres relaciones dicen «e.g. Makes API calls» y «e.g. JSON/HTTP».
> **Por qué está mal:** no explica qué se envía ni para qué.
> **Cómo mejorarlo:** escribir la acción y el protocolo, como «Envía el código para compararlo [HTTPS]».

> **Las relaciones con el detector de plagio están invertidas.** Diagrama de contexto y de microkernel.
> **Por qué está mal:** la flecha sale del servicio externo, pero quien inicia la comunicación es el sistema.
> **Cómo mejorarlo:** apuntar la flecha del sistema al detector. En el diagrama por capas ya está así.

> **El código de los estudiantes se ejecuta en la aplicación web.** Diagrama por capas.
> **Por qué está mal:** un programa con un ciclo infinito o con malas intenciones puede detener el sistema o leer sus datos.
> **Cómo mejorarlo:** agregar un contenedor aparte que lo ejecute aislado, sin red y con límite de tiempo y memoria.

### Mejoras opcionales

- Corregir «APS NET MVC» por **ASP.NET MVC**.
- Mostrar cómo se devuelve la calificación al LMS, no solo cómo se reciben los estudiantes.

## Conceptos para repasar

- Arquitectura por capas y microkernel
- Núcleo, plugin y contrato
- Ejecutar código ajeno de forma aislada

[Volver a los trabajos](../README.md)
