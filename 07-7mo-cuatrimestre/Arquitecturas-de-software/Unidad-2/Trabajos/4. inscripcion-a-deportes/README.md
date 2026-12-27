# Inscripción a deportes

Modelo C4 completo de un sistema con el que los estudiantes se inscriben en actividades deportivas.

## Objetivo

Hacer los diagramas de contexto, contenedores y componentes con el estilo **basado en servicios**.

**Lo que pide el cliente**

| Tema | Necesidad |
|---|---|
| Estudiantes | Inscribirse si cumplen los requisitos, como un certificado médico aprobado |
| Entrenadores | Administrar actividades, ver la lista de inscritos y enviar avisos a todos |
| Administradores | Administrar entrenadores y consultar informes de asistencia |
| Integración | Comprobar en el portal de la universidad que la matrícula esté activa |
| Reglas | Controlar el cupo y dar prioridad a quien ya participó |
| Contexto | Debe funcionar con internet lento, y los espacios pueden cambiar |

| Requisito | Estado |
|---|---|
| Diagrama de contexto | Cumple |
| Contenedores basados en servicios | Cumple: servicios separados y una sola base de datos |
| Componentes | Cumple parcialmente: el estudiante no llega al servicio que lo inscribe |
| Cubrir todas las necesidades | Cumple parcialmente: faltan los avisos |

## Resultado

### Contexto

![Diagrama de contexto: estudiante, entrenador y administrador usan el sistema de inscripción, que valida matrículas en el portal de la universidad](imagenes/contexto.webp)

### Contenedores

![Diagrama de contenedores: una SPA llama a los servicios de actividades, entrenadores y estudiantes, que comparten una base de datos MySQL](imagenes/contenedores.webp)

### Componentes

![Diagrama de componentes: tres vistas en React y, en cada servicio, un controlador, un servicio y un repositorio](imagenes/componentes.webp)

Cada servicio se divide igual: el **controlador** recibe la petición, el **servicio** aplica las reglas y el **repositorio** consulta la base de datos.

Archivos editables: [contexto](diagramas/contexto.drawio) · [contenedores](diagramas/contenedores.drawio) · [componentes](diagramas/componentes.drawio)

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación de los tres diagramas entre sí y con cada necesidad del cliente.

### Lo que está bien

- Respeta el estilo pedido: pocos servicios, separados por tema, y una base de datos compartida.
- Los tres niveles usan los mismos nombres, así que se puede pasar de uno a otro sin perderse.
- La comunicación con el portal está en un solo lugar. Si el portal cambia, solo se modifica ese servicio.

### Errores y cómo corregirlos

> **La inscripción se salta las validaciones.** Diagrama de componentes: la vista del estudiante solo llama al controlador de actividades.
> **Por qué está mal:** la matrícula se valida en el servicio de estudiantes, y a ese servicio solo llega el administrador. Según el diagrama, nadie comprueba la matrícula al inscribirse.
> **Cómo mejorarlo:** agregar la relación `Vista estudiante → Controller estudiante: solicita inscripción`.

> **Faltan los avisos a los inscritos.** Los tres diagramas.
> **Por qué está mal:** es una necesidad del cliente y no hay contenedor ni sistema externo que envíe mensajes.
> **Cómo mejorarlo:** agregar un sistema de correo en el contexto y un servicio de notificaciones en los contenedores.

> **Dos componentes se llaman igual.** «Repository entrenador» aparece en el servicio de entrenadores y en el de actividades.
> **Por qué está mal:** el segundo guarda actividades. El nombre hace pensar que los dos servicios comparten código.
> **Cómo mejorarlo:** llamarlo «Repository actividades».

> **No se ve dónde se aplican varias reglas.** Cupo, prioridad, certificado médico y registro de asistencia.
> **Por qué está mal:** son lo más importante del sistema y el diagrama solo dice «maneja la lógica».
> **Cómo mejorarlo:** mencionarlas en la descripción de cada componente o separar uno que las compruebe, como «Validador de requisitos».

### Mejoras opcionales

- Hacer un diagrama de componentes por contenedor. Uno con todos los servicios es difícil de leer.
- Quitar el servicio de validación de matrículas y dejarlo como componente del servicio de estudiantes. Solo tiene una clase, y publicarlo aparte cuesta más de lo que ayuda.
- Indicar cómo se atiende el internet lento, por ejemplo con una página ligera que guarde datos en el navegador.

## Conceptos para repasar

- Arquitectura basada en servicios
- Contenedor y componente
- Controlador, servicio y repositorio

[Volver a los trabajos](../README.md)
