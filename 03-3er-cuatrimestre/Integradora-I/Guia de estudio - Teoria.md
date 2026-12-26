# Integradora I — Administración de proyectos

Cómo llevar un proyecto de software desde la primera reunión hasta el cierre. Los ejemplos son de un caso inventado, las reservas de canchas de un deportivo, y de sus [documentos](Documentos-de-ejemplo/README.md).

## Tabla de Contenidos

1. [Qué es un proyecto](#1-qué-es-un-proyecto)
2. [Las cinco fases](#2-las-cinco-fases)
3. [Quién participa](#3-quién-participa)
4. [Habilidades para dirigir un proyecto](#4-habilidades-para-dirigir-un-proyecto)
5. [De lo que dicen a un requisito](#5-de-lo-que-dicen-a-un-requisito)
6. [Project charter](#6-project-charter)
7. [Dividir y programar el trabajo](#7-dividir-y-programar-el-trabajo)
8. [Seguimiento](#8-seguimiento)
9. [Control de cambios](#9-control-de-cambios)
10. [Presentar el proyecto](#10-presentar-el-proyecto)
11. [Cierre y lecciones aprendidas](#11-cierre-y-lecciones-aprendidas)
12. [Errores frecuentes](#12-errores-frecuentes)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Ejercicios resueltos](#14-ejercicios-resueltos)
15. [Para profundizar](#15-para-profundizar)

---

## 1. Qué es un proyecto

Un proyecto es un trabajo **temporal** que produce algo **único**. Tiene inicio, fin y un resultado que se puede entregar.

| Proyecto | Operación diaria |
|---|---|
| Crear el sistema de reservas | Atender las reservas cada día |
| Termina cuando se entrega | Se repite mientras exista el servicio |
| El equipo se forma para eso | El personal es permanente |

**Tres límites que se mueven juntos:**

```mermaid
flowchart TD
    A[Alcance<br>qué se hará] --- T[Tiempo<br>cuándo termina]
    T --- C[Costo<br>personas y recursos]
    C --- A
    Q((Calidad))
    A -.- Q
    T -.- Q
    C -.- Q
```

Si el cliente agrega funciones y la fecha no cambia, hacen falta más personas o baja la calidad. En un proyecto escolar el tiempo y el equipo son fijos, así que casi siempre se ajusta el **alcance**.

---

## 2. Las cinco fases

```mermaid
flowchart LR
    A[Inicio] --> B[Planificación]
    B --> C[Ejecución]
    C --> E[Cierre]
    D[Monitoreo y control] -.-> B
    D -.-> C
    C -.->|ajustar el plan| B
```

| Fase | Pregunta | Qué se hace | Qué produce |
|---|---|---|---|
| **Inicio** | ¿Por qué y para quién? | Definir la meta, los límites generales y el equipo | [Project charter](Documentos-de-ejemplo/3.%20project-charter.md) |
| **Planificación** | ¿Cómo y cuándo? | Detallar requisitos, tareas, fechas, responsables y riesgos | [Requerimientos](Documentos-de-ejemplo/4.%20documento-de-requerimientos.md), [EDT y cronograma](Documentos-de-ejemplo/7.%20edt-y-cronograma.md) |
| **Ejecución** | ¿Lo estamos haciendo? | Diseñar, programar y resolver obstáculos | Aplicación y base de datos |
| **Monitoreo y control** | ¿Vamos bien? | Comparar lo planeado con lo real y corregir | [Minutas](Documentos-de-ejemplo/2.%20minutas.md), avance semanal |
| **Cierre** | ¿Se cumplió? | Entregar, comparar con los objetivos y anotar lo aprendido | [Acta de cierre](Documentos-de-ejemplo/8.%20acta-de-cierre.md) y [lecciones](Documentos-de-ejemplo/9.%20lecciones-aprendidas.md) |

**El monitoreo no es la cuarta etapa.** Ocurre desde el inicio hasta el cierre. Si se espera a terminar de programar para revisar el avance, ya no hay tiempo de corregir.

**Fases del proyecto y del software.** Son distintas y se combinan:

| Fase del proyecto | Etapas del software |
|---|---|
| Planificación | Análisis de requerimientos y parte del diseño |
| Ejecución | Diseño, programación y pruebas |
| Cierre | Entrega |

Con Scrum, la planificación, la ejecución y el control se repiten en cada *sprint*. Se explica en [metodologías ágiles](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-scrum).

---

## 3. Quién participa

| Papel | Responsabilidad | En el sistema de reservas |
|---|---|---|
| Patrocinador (*sponsor*) | Autoriza el proyecto y consigue los recursos | Docente de la materia |
| Cliente | Dice qué necesita y aprueba el resultado | El administrador del deportivo |
| Líder | Coordina, comunica y decide dentro de los límites | Una persona del equipo |
| Equipo | Hace el trabajo | Cuatro analistas programadores |
| Usuarios | Usan el sistema | Deportistas, encargados y administrador |

El cliente y los usuarios pueden ser personas distintas. El administrador conoce el problema, pero quien está de pie en la entrada con una tableta es el encargado. Por eso el sistema se prueba con los dos.

---

## 4. Habilidades para dirigir un proyecto

| Habilidad | Qué significa | Ejemplo |
|---|---|---|
| **Liderazgo** | Guiar, motivar y apoyar, no solo repartir tareas | Una persona no conoce los servlets: se le asigna a alguien de apoyo antes de que se atrase |
| **Comunicación** | Que todos entiendan lo mismo | Después de la reunión se envía la minuta con acuerdos, responsables y fechas |
| **Negociación** | Llegar a un acuerdo que sirva a todos | «Podemos cerrar canchas por mantenimiento si dejamos los filtros del historial para después» |
| **Resolución de problemas** | Encontrar la causa y elegir entre opciones | Los horarios no aparecen: se revisa si falla la página, el servidor o la base |
| **Conocer la organización** | Entender cómo trabaja el cliente y qué le importa | Saber que en vacaciones hay más reservas ayuda a elegir la fecha de entrega |

### Tomar una decisión

1. Escribe el problema en una frase.
2. Anota al menos dos opciones.
3. Compara qué cuesta y qué arriesga cada una.
4. Elige y anota por qué.
5. Revisa después si funcionó.

**Ejemplo.** Faltan 10 días. Quedan dos funciones y solo cabe una:

| Opción | Días | A quién afecta | Si no se hace |
|---|---|---|---|
| Cerrar por mantenimiento | 5 | A todas las personas con reserva | Llegan a una cancha cerrada |
| Filtros del historial | 4 | A pocas personas | Se busca a simple vista en la lista |

Se elige el cierre por mantenimiento. La otra se anota como pendiente y se avisa al cliente.

### Resolver un desacuerdo en el equipo

- Habla del trabajo, no de la persona: «la consulta tarda 8 segundos» en lugar de «lo hiciste mal».
- Escucha las dos versiones antes de opinar.
- Busca un dato que decida: una prueba, el requerimiento o la pregunta al cliente.
- Deja por escrito el acuerdo.

---

## 5. De lo que dicen a un requisito

Las técnicas para reunir información, como entrevista, cuestionario y observación, están en [técnicas de recolección](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-técnicas-de-recolección). Aquí se ve qué hacer con las respuestas.

```mermaid
flowchart LR
    A[Lo que dicen] --> B[Necesidad]
    B --> C[Regla con un ejemplo]
    C --> D[Requerimiento]
    D --> E[Prueba]
```

**Ejemplo completo:**

| Paso | Resultado |
|---|---|
| Lo que dicen | «Que se pueda cancelar con tiempo» |
| Necesidad | Liberar la cancha para otra persona |
| Regla con un ejemplo | Si la reserva es a las 18:00, se cancela hasta las 15:00 |
| Requerimiento | El deportista cancela su reserva hasta 3 horas antes |
| Prueba | Con 4 horas se cancela. Con 2 horas explica por qué no se puede |

**Señales de que falta preguntar:**

| Dicen | Pregunta |
|---|---|
| «Rápido», «intuitivo», «seguro» | ¿Cómo sabríamos que lo es? |
| «Siempre», «nunca», «todos» | ¿Hay alguna excepción? |
| «Como en el otro sistema» | ¿Me muestra qué parte? |
| Un número sin unidad ni momento, «24 horas» | ¿Desde cuándo se cuentan? |
| «Los usuarios» | ¿Cuáles? |

El [resumen de requisitos](Documentos-de-ejemplo/1.%20resumen-de-requisitos.md#6-respuestas-que-se-aclararon) muestra cinco respuestas confusas y cómo quedaron.

---

## 6. Project charter

También se llama **acta de constitución**. Es un documento corto, de dos a cuatro páginas, que autoriza el proyecto. Se firma **antes** de planificar con detalle.

| Parte | Qué lleva | Error común |
|---|---|---|
| Objetivo | Qué cambia, para quién y para cuándo | «Optimizar y facilitar los procesos» |
| Alcance | Funciones principales con prioridad | Todo con prioridad alta |
| Fuera del alcance | Lo que se decidió no hacer | No escribirlo |
| Entregables | Qué recibe el cliente | Olvidar los manuales |
| Hitos | Fechas importantes | Que no coincidan con el cronograma |
| Limitaciones | Condiciones que ya existen | Escribir temores: «quizá no sepamos hacerlo» es un riesgo |
| Supuestos | Lo que se cree cierto | Escribir promesas |
| Riesgos | Qué puede fallar y qué se hará | Frases generales sin respuesta |
| Firmas | Quién lo aprueba | Empezar sin ellas |

**Un objetivo que se puede comprobar:**

| Pregunta | Respuesta |
|---|---|
| ¿Qué cambia? | Las reservas repetidas |
| ¿De cuánto a cuánto? | De 9 al mes a ninguna |
| ¿Para quién? | Quienes usan las canchas |
| ¿Cuándo? | El 23 de agosto |

> Que las personas reserven una cancha por internet, sin reservas repetidas, a más tardar el 23 de agosto.

**¿Limitación, supuesto o riesgo?**

| Frase | Es |
|---|---|
| La base de datos debe ser MySQL | Limitación: es una condición |
| Quienes reservan tienen correo | Supuesto: nadie lo comprobó |
| Un integrante puede dejar el equipo | Riesgo: puede pasar |
| Se cumplirán los requerimientos | Ninguno: es un compromiso |

**Charter y documento de requerimientos.** El charter dice «reservar cancha». El documento de requerimientos dice qué datos pide, qué reglas sigue y qué pasa cuando falla. Cada función del charter debe aparecer en el segundo.

---

## 7. Dividir y programar el trabajo

La EDT, el cronograma, la ruta crítica y los riesgos se explican paso a paso en la [guía de Integradora II](../../05-5to-cuatrimestre/Integradora-II/Guia%20de%20estudio%20-%20Teoria.md#9-estructura-de-desglose-del-trabajo). Aquí hay dos ideas que evitan los problemas más comunes.

### Dividir por función

| Por capas | Por función |
|---|---|
| Base de datos → *backend* → *frontend* | Usuarios → canchas → reservas |
| Nada funciona hasta el final | Cada parte se puede probar y mostrar |
| Un error se descubre al unir todo | Un error se descubre esa semana |

### Comprobar un cronograma

1. Ninguna actividad empieza antes de que termine lo que necesita.
2. La duración coincide con los días hábiles entre las fechas.
3. Una parte no dura más que la fase que la contiene.
4. Las fechas de los hitos son iguales a las del charter.
5. Los periodos sin trabajo están explicados.
6. Cada actividad tiene **una** persona responsable.
7. Hay margen antes de la entrega.

**Contar días hábiles.** Se cuentan el primer y el último día, sin fines de semana ni festivos:

```text
Del jueves 23 al viernes 31 de mayo de 2024
Jue 23, vie 24, lun 27, mar 28, mié 29, jue 30, vie 31 = 7 días
```

```python
from datetime import date, timedelta

def dias_habiles(inicio, fin, festivos=()):
    dias = 0
    while inicio <= fin:
        if inicio.weekday() < 5 and inicio not in festivos:
            dias += 1
        inicio += timedelta(days=1)
    return dias

print(dias_habiles(date(2024, 5, 23), date(2024, 5, 31)))  # 7
```

Un cronograma que cumple los siete puntos está en [EDT y cronograma](Documentos-de-ejemplo/7.%20edt-y-cronograma.md#2-cronograma).

---

## 8. Seguimiento

El plan sirve si se compara con lo que pasa.

**Tablero.** Cada tarea es una tarjeta que avanza de columna:

| Por hacer | En proceso | En revisión | Terminado |
|---|---|---|---|
| RF-11 Reporte de uso | RF-08 Cancelar reserva | RF-07 Reservar cancha | RF-02 Iniciar sesión |

- Una tarjeta lleva el identificador del requerimiento, una persona y una fecha.
- Limita cuántas hay «En proceso». Dos por persona es suficiente.
- «Terminado» significa probado, no solo programado.

**Avance semanal.** Tres preguntas bastan: qué se terminó, qué sigue y qué estorba.

**Medir el avance.** Cuenta lo terminado, no las horas:

```text
Avance planeado = tareas que debían estar terminadas ÷ total = 9 ÷ 18 = 50 %
Avance real     = tareas terminadas ÷ total                  = 7 ÷ 18 = 39 %
Atraso          = 50 − 39 = 11 puntos
```

Una tarea «al 90 %» cuenta como cero. Así nadie se confía con trabajo que parece casi listo.

**Con el cliente.** Muestra algo que funcione cada dos semanas. En el caso de ejemplo pasaron [seis semanas](Documentos-de-ejemplo/9.%20lecciones-aprendidas.md#1-seis-semanas-sin-mostrar-avances) sin una reunión, justo durante la programación.

---

## 9. Control de cambios

Los cambios son normales. El problema es aceptarlos sin calcular lo que cuestan.

```mermaid
flowchart LR
    A[Llega el cambio] --> B[Anotarlo]
    B --> C[Calcular días<br>y qué afecta]
    C --> D{¿El cliente<br>lo aprueba?}
    D -->|Sí| E[Actualizar documentos<br>y cronograma]
    D -->|No| F[Guardarlo<br>para después]
```

**Registro de ejemplo:**

| N.º | Cambio | Lo pide | Costo | Qué se mueve | Decisión |
|---|---|---|---|---|---|
| C-01 | Recuperar la contraseña | Cliente | 2 días | El margen baja de 13 a 11 días | Aprobado |
| C-02 | Avisos por WhatsApp | Cliente | 6 días | El margen bajaría de 11 a 5 días | No se incluye. Se anota como mejora |

**Quitar algo también es un cambio.** Al borrar un rol del documento es fácil borrar con él una función que los demás necesitan. Antes de aprobar una versión, compárala con la anterior.

Guardar los documentos en Git muestra cada diferencia:

```bash
git diff HEAD~1 -- requerimientos.md
```

---

## 10. Presentar el proyecto

### Avance

| Lámina | Contenido |
|---|---|
| Objetivo | Una frase: verbo, objeto y condición |
| Qué está terminado | Fases y funciones, con una captura o una demostración |
| Qué sigue | Tareas y fechas |
| Riesgos | Los que ya ocurrieron y qué se hizo |
| Qué se necesita | Decisiones o datos que debe dar el cliente |

**Objetivo con verbo, objeto y condición:**

> **Mostrar** (verbo) **las pantallas para reservar** (objeto) **funcionando con la base de datos** (condición).

### Presentación final

1. El problema, con un caso real.
2. Qué se hizo y para quién.
3. **Demostración:** una reserva completa, desde consultar los horarios hasta registrar la llegada.
4. Un diagrama general y la base de datos.
5. Lo planeado contra lo real.
6. Lecciones aprendidas y lo que falta.

Prepara capturas o un video por si falla la conexión. Usa datos inventados: una lista de personas reales en la pantalla expone sus datos.

---

## 11. Cierre y lecciones aprendidas

El proyecto no termina al dejar de programar. Termina cuando el cliente recibe, revisa y acepta.

1. Comparar el resultado con el objetivo y los requerimientos.
2. Entregar aplicación, código, base de datos y manuales.
3. Anotar lo que falta y quién lo atenderá.
4. Firmar el [acta de cierre](Documentos-de-ejemplo/8.%20acta-de-cierre.md).
5. Reunir al equipo para anotar lo aprendido y agradecer el trabajo.

**Una lección útil tiene tres partes:**

| Parte | Poco útil | Útil |
|---|---|---|
| Qué pasó | «Hubo mala comunicación» | «No mostramos avances al cliente entre el 5 de junio y el 17 de julio» |
| Consecuencia | «Nos atrasamos» | «Pidió cambiar el orden de una lista que ya estaba programada» |
| La próxima vez | «Comunicarnos mejor» | «Mostrar un avance cada dos semanas, aunque sea pequeño» |

También se anota lo que **sí** funcionó. Si no se escribe, el siguiente equipo lo vuelve a descubrir.

---

## 12. Errores frecuentes

| Error | Cómo evitarlo |
|---|---|
| Empezar a programar sin aprobar los requerimientos | Aprobar al menos las funciones principales |
| Un objetivo que no se puede medir | Escribir de cuánto a cuánto y para cuándo |
| Todo con prioridad alta | Preguntar qué dejarían fuera si solo hubiera un mes |
| Copiar un documento anterior y no cambiarlo todo | Leerlo completo antes de enviarlo |
| Usar varios nombres para la misma cosa | Empezar por una tabla de palabras |
| Dejar las pruebas y los manuales para el último día | Darles su propia actividad y sus días |
| Quitar una función sin avisar | Registrarla como un cambio |
| Publicar documentos con nombres, correos o firmas | Usar puestos en la copia pública |

---

## 13. Preguntas de repaso

<details>
<summary>¿Por qué atender reservas todos los días no es un proyecto?</summary>

Porque se repite y no tiene fecha de fin. Crear el sistema sí es un proyecto: es temporal y produce algo único.

</details>

<details>
<summary>El cliente pide dos funciones más y la fecha no se puede mover. ¿Qué opciones hay?</summary>

Agregar personas o recursos, o quitar otras funciones. Aceptar sin cambiar nada baja la calidad.

</details>

<details>
<summary>¿Cuándo ocurre el monitoreo?</summary>

Durante todo el proyecto, no después de la ejecución.

</details>

<details>
<summary>«Hay una tableta en la entrada del deportivo.» ¿Es limitación, supuesto o riesgo?</summary>

Un supuesto, mientras nadie lo compruebe.

</details>

<details>
<summary>¿Qué diferencia hay entre el project charter y el documento de requerimientos?</summary>

El charter autoriza el proyecto y resume qué incluye. El de requerimientos detalla cada función con datos, reglas y criterios de aceptación.

</details>

<details>
<summary>¿Por qué conviene dividir el trabajo por función?</summary>

Porque cada parte se puede probar y mostrar al terminarla. Por capas, nada funciona hasta unirlas todas.

</details>

<details>
<summary>Una tarea lleva tres semanas «al 90 %». ¿Cuánto avance representa?</summary>

Cero, hasta que esté terminada y probada.

</details>

---

## 14. Ejercicios resueltos

**1. Corrige el objetivo:** «Mejorar el control de los préstamos del laboratorio».

<details>
<summary>Ver respuesta</summary>

Una versión posible: «Que el encargado sepa en menos de un minuto quién tiene cada equipo del laboratorio, con un registro en línea que reemplace la libreta, antes del 30 de noviembre».

Dice qué cambia, para quién, cuánto y cuándo.

</details>

**2. ¿Cuántos días hábiles hay del viernes 7 al miércoles 19 de junio de 2024?**

<details>
<summary>Ver respuesta</summary>

7, 10, 11, 12, 13, 14, 17, 18 y 19 = **9 días**. Los días 8, 9, 15 y 16 son fin de semana.

</details>

**3. Un proyecto tiene 24 tareas. Hoy debían estar terminadas 15 y hay 12, más 2 casi listas. ¿Cómo va?**

<details>
<summary>Ver respuesta</summary>

```text
Planeado: 15 ÷ 24 = 62.5 %
Real:     12 ÷ 24 = 50 %
Atraso:   12.5 puntos, o 3 tareas
```

Las dos casi listas no cuentan.

</details>

**4. Convierte en requerimiento:** «Que avise cuando ya casi sea la reserva».

<details>
<summary>Ver respuesta</summary>

Primero se pregunta por qué medio, con cuánto tiempo y si aplica a reservas canceladas. Una versión posible:

- **Regla:** el sistema envía un correo 4 horas antes de cada reserva activa.
- **Criterio 1:** el correo incluye cancha, fecha, hora y folio.
- **Criterio 2:** una reserva cancelada no genera correo.

</details>

**5. Hay 67 días disponibles y la ruta crítica suma 63. ¿Es buen margen?**

<details>
<summary>Ver respuesta</summary>

```text
67 − 63 = 4 días
4 ÷ 67 = 6 %
```

Es poco. Con un margen de 15 %, la ruta crítica debería ser de 57 días o menos: 67 × 0.85 = 56.95. Conviene quitar alcance o repartir trabajo de la ruta crítica.

</details>

---

## 15. Para profundizar

- [Planear, probar y entregar un proyecto](../../05-5to-cuatrimestre/Integradora-II/Guia%20de%20estudio%20-%20Teoria.md), la continuación de esta guía
- [Requerimientos paso a paso](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [Estimar y cotizar](../../04-4to-cuatrimestre/Estandares-y-metricas/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [Guía de Git y GitHub para equipos](Guia%20de%20Git%20y%20GitHub.md)
- [Fases de la administración de proyectos](https://asana.com/es/resources/project-management-phases)

[Volver a la materia](README.md)
