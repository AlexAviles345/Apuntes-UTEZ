# Documentos de ejemplo

Los documentos de un proyecto completo, de la entrevista al acta de cierre. El caso es inventado: un deportivo quiere cambiar el cuaderno donde anota las reservas de sus canchas por un sistema web.

No hay código de este sistema. Los documentos muestran qué lleva cada parte y cómo se conectan.

## Documentos

| N.º | Documento | Qué contiene |
|---|---|---|
| 1 | [Resumen de requisitos](1.%20resumen-de-requisitos.md) | Lo que necesita el cliente y las respuestas que se aclararon |
| 2 | [Minutas](2.%20minutas.md) | Cinco reuniones con objetivos, asistentes, asuntos y acuerdos |
| 3 | [Project charter](3.%20project-charter.md) | Objetivo, alcance por rol, entregables, hitos, supuestos y riesgos |
| 4 | [Documento formal de requerimientos](4.%20documento-de-requerimientos.md) | 12 requerimientos funcionales, 22 no funcionales y escenarios |
| 5 | [Diagramas](5.%20diagramas.md) | Representación conceptual, casos de uso, clases, actividades y entidad-relación |
| 6 | [Prototipos](6.%20prototipos.md) | Pantallas de los tres roles |
| 7 | [EDT y cronograma](7.%20edt-y-cronograma.md) | División del trabajo, fechas y ruta crítica |
| 8 | [Acta de cierre](8.%20acta-de-cierre.md) | Qué se entregó y quién lo aceptó |
| 9 | [Lecciones aprendidas](9.%20lecciones-aprendidas.md) | Mejores prácticas, problemas recurrentes y experiencias exitosas |

## Cómo se conectan

La regla «no hay dos reservas para el mismo horario» aparece en casi todos:

```mermaid
flowchart LR
    A[Resumen<br>9 reservas repetidas] --> B[Project charter<br>objetivo general]
    B --> C[RF-07 y RNF-11<br>requerimientos]
    C --> D[Índice único<br>entidad-relación]
    C --> E[3.5 Módulo de reservas<br>cronograma]
    D --> F[Acta de cierre<br>prueba con 100 solicitudes]
    F --> G[Lección 2]
```

Si alguien pregunta por qué existe esa prueba, el camino se puede seguir hacia atrás hasta la entrevista.

## Usarlos como plantilla

1. Copia el archivo a tu proyecto.
2. Conserva los títulos y las tablas. Cambia el contenido.
3. Sustituye `[Nombre]`, `[correo]` y `[Firma]` solo en tu copia privada.
4. Anota la versión cada vez que cambies algo ya aprobado.

## Revisa antes de entregarlos

| Error común | Cómo detectarlo |
|---|---|
| Una función del project charter no está en los requerimientos | Marca cada función del charter en el otro documento |
| Al quitar un rol o un tema se borra una función que sí hacía falta | Compara la lista de requerimientos con la versión anterior |
| Cualquiera puede registrarse como administrador | Revisa quién asigna el rol |
| Una regla se entiende de dos formas, como «cancelar, 24 horas» | Repítela con una fecha y una hora |
| Requerimientos como «rápido» o «intuitivo» | Pregunta qué número o condición los comprueba |
| Todo tiene prioridad alta | Pregunta qué se quitaría si faltara un mes |
| Los días del cronograma no coinciden con las fechas | Usa `DIAS.LAB(inicio, fin)` en la hoja de cálculo |
| La base de datos se crea cuando el programa ya terminó | Escribe de qué depende cada actividad |
| `include` en un caso de uso que no siempre ocurre | Pregunta «¿pasa siempre?» |
| Un color significa cosas distintas según la pantalla | Define una sola tabla de estados |
| El acta dice «total satisfacción» sin haber revisado | Anota las pruebas aprobadas y los pendientes |

Otro caso resuelto, con registro de riesgos, plan de pruebas y manual, está en los [documentos de ejemplo de Integradora II](../../../05-5to-cuatrimestre/Integradora-II/Documentos-de-ejemplo/README.md).

[Guía de administración de proyectos](../Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
