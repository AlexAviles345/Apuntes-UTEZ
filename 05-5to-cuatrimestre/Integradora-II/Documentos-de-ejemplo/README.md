# Documentos de ejemplo

Un proyecto completo, de la primera reunión a la entrega. El caso es inventado: una escuela quiere cambiar la libreta de préstamos de su biblioteca por un sistema web.

No hay código de este sistema. Los documentos muestran cómo se llenan y cómo se conectan entre sí.

## Documentos

| N.º | Documento | Qué contiene |
|---|---|---|
| 1 | [Minutas](1.%20minutas.md) | Qué se acordó en cada reunión |
| 2 | [Alcance del proyecto](2.%20alcance-del-proyecto.md) | Qué se hará y qué no |
| 3 | [Documento de requerimientos](3.%20documento-de-requerimientos.md) | Qué hace el sistema: 8 requerimientos funcionales y 9 no funcionales |
| 4 | [Diagramas](4.%20diagramas.md) | Representación conceptual y cinco diagramas UML |
| 5 | [EDT y cronograma](5.%20edt-y-cronograma.md) | Cómo se dividió el trabajo, la ruta crítica y las fechas reales |
| 6 | [Registro de riesgos](6.%20registro-de-riesgos.md) | 10 riesgos con prioridad, respuesta y seguimiento |
| 7 | [Plan de pruebas](7.%20plan-de-pruebas.md) | 27 casos, sus resultados y la matriz de trazabilidad |
| 8 | [Manual](8.%20manual.md) | Cómo se usa y cómo se instala |
| 9 | [Carta de liberación](9.%20carta-de-liberacion.md) | Qué se entregó y quién lo aceptó |

## Cómo se conectan

El requerimiento R3 sirve de ejemplo. Su identificador aparece en casi todos los documentos:

```mermaid
flowchart LR
    M[Minuta 2<br>hasta 3 libros] --> R[R3<br>Registrar préstamo]
    R --> D[Diagramas de<br>actividades y secuencia]
    R --> E[1.3.2<br>en el cronograma]
    R --> C[CP-R3-01 a CP-R3-06<br>plan de pruebas]
    C --> L[Carta de liberación<br>6 de 6 casos]
```

Si alguien pregunta por qué un alumno no puede llevarse cuatro libros, la respuesta está en la minuta 2.

## Usarlos como plantilla

1. Copia el archivo a tu proyecto.
2. Conserva los títulos y las tablas. Cambia el contenido.
3. Sustituye `[Nombre]` y `[Firma]` en tu copia privada.
4. Quita las secciones que tu proyecto no necesita.
5. Anota la versión cada vez que cambies algo ya aprobado.

## Revisa antes de entregarlos

| Error común | Cómo detectarlo |
|---|---|
| Dos documentos se contradicen, por ejemplo en quién puede aprobar algo | Busca cada regla en el alcance, los requerimientos y las pruebas |
| Requerimientos como «diseño intuitivo» o «búsqueda eficaz» | Pregunta qué número o condición los comprueba |
| Riesgos asignados a puestos que el equipo no tiene | Compara los responsables con la lista del equipo |
| Todos los riesgos siguen como «identificado» al terminar | Agrega el seguimiento con fechas |
| Actividades que terminan antes de empezar | Resta las fechas: ninguna duración puede ser negativa |
| La hoja de cálculo cambia `1.2` por una fecha | Da formato de texto a la columna antes de escribir |
| Todas las pruebas son del caso correcto | Revisa que haya datos vacíos, límites y usuarios sin permiso |
| Contraseñas en el manual | Usa valores de ejemplo y un archivo `.env` |

[Cómo se hace cada documento](../Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
