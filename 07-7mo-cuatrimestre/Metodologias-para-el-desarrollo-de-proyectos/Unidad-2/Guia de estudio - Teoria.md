# Metodologías de desarrollo

Cómo investigar con método, cómo trabajar con Scrum en el día a día y cuándo conviene PMBOK, Lean Startup o Design Thinking.

## Tabla de Contenidos

1. [Metodologías de investigación](#1-metodologías-de-investigación)
2. [CMMI, TSP y PSP](#2-cmmi-tsp-y-psp)
3. [Scrum: las responsabilidades](#3-scrum-las-responsabilidades)
4. [Scrum: la lista del producto](#4-scrum-la-lista-del-producto)
5. [Scrum: estimar](#5-scrum-estimar)
6. [Scrum: los eventos paso a paso](#6-scrum-los-eventos-paso-a-paso)
7. [XP y Kanban](#7-xp-y-kanban)
8. [PMBOK](#8-pmbok)
9. [Lean Startup](#9-lean-startup)
10. [Design Thinking](#10-design-thinking)
11. [Un mismo caso con tres enfoques](#11-un-mismo-caso-con-tres-enfoques)
12. [Cómo elegir](#12-cómo-elegir)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Metodologías de investigación

Una metodología de investigación es el camino ordenado para reunir y analizar información hasta responder una pregunta. Hay tres enfoques:

| | Cuantitativa | Cualitativa | Mixta |
|---|---|---|---|
| **Pregunta** | ¿Cuánto? ¿Hay relación? | ¿Cómo lo viven? ¿Por qué? | Las dos |
| **Datos** | Números | Palabras, imágenes, conductas | Ambos |
| **Muestra** | Grande, a menudo al azar | Pequeña, elegida por su experiencia | Combinada |
| **Análisis** | Estadística | Interpretar temas y significados | Se comparan los dos |
| **Resultado** | Se puede generalizar | Se entiende a fondo | Una visión más completa |

### Métodos

| Enfoque | Método | Qué hace |
|---|---|---|
| Cuantitativo | **Experimental** | Cambia una variable y mide el efecto |
| | **Descriptivo** | Retrata una situación con datos |
| | **Correlacional** | Mide si dos variables cambian juntas |
| | ***Ex post facto*** | Busca causas de algo que ya ocurrió |
| Cualitativo | **Fenomenológico** | Entiende cómo se vive una experiencia |
| | **Etnográfico** | Estudia una cultura desde dentro |
| | **Estudio de caso** | Analiza a fondo una situación |
| | **Investigación-acción** | Resuelve un problema junto con quienes lo viven |

**Que dos cosas cambien juntas no prueba que una cause la otra.** Para hablar de causa hace falta un experimento o descartar otras explicaciones.

### Técnicas

- **Cuantitativas:** encuestas, cuestionarios, escalas de Likert (de «muy en desacuerdo» a «muy de acuerdo»), mediciones.
- **Cualitativas:** entrevistas, grupos focales, observación, diario de campo, análisis de documentos.

### Diseños mixtos

| Diseño | Orden | Ejemplo |
|---|---|---|
| **Convergente** | Los dos al mismo tiempo, y se comparan | Encuesta y entrevistas en la misma semana |
| **Explicativo secuencial** | Primero números, luego palabras | 40 % abandonó la app. Se entrevista a diez para saber por qué |
| **Exploratorio secuencial** | Primero palabras, luego números | Las entrevistas sugieren tres causas. Una encuesta mide cuál pesa más |

### Reconocer el tipo en un artículo

| Pistas en el texto | Enfoque |
|---|---|
| Muestra, hipótesis, media, correlación, *p* < 0.05, gráficas | Cuantitativo |
| Experiencias, percepciones, entrevistas a profundidad, categorías | Cualitativo |
| Las dos cosas, y una sección que las une | Mixto |

---

## 2. CMMI, TSP y PSP

Son tres propuestas para mejorar la forma de hacer software, cada una con un alcance distinto:

| | PSP | TSP | CMMI |
|---|---|---|---|
| **Mejora a** | Una persona | Un equipo | Una organización |
| **Idea** | Anotar tiempo y defectos para estimar mejor | Metas, roles y ciclos con datos | Procesos cada vez más maduros, por niveles |
| **Ventaja** | Conoces tu ritmo real | Menos defectos al final | Resultados que no dependen de unas cuantas personas |
| **Desventaja** | Exige registrar todo | Todos deben conocer PSP | Caro y largo para empresas pequeñas |
| **Conviene a** | Quien quiere mejorar su trabajo | Equipos con software delicado | Empresas que participan en licitaciones |

La explicación completa, con niveles y ejemplos, está en [Estándares y métricas](../../../04-4to-cuatrimestre/Estandares-y-metricas/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#7-psp-el-proceso-de-una-persona).

---

## 3. Scrum: las responsabilidades

Scrum es un marco de trabajo para resolver problemas complejos en ciclos cortos llamados **sprints**. Lo crearon Ken Schwaber y Jeff Sutherland en los años noventa. Si no lo conoces, empieza por la [introducción de 2do](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-scrum). Aquí se ve cómo se aplica.

| | Product Owner | Scrum Master | Developers |
|---|---|---|---|
| **Responde por** | El valor del producto | Que Scrum funcione | Un incremento terminado |
| **Hace** | Ordena la lista, explica las necesidades, habla con los interesados | Quita obstáculos, enseña, facilita | Estiman, diseñan, programan, prueban |
| **Decide** | Qué va primero | Nada del producto ni del código | Cómo hacerlo y cuánto cabe en el sprint |
| **No es** | El jefe del equipo ni quien reparte tareas | El jefe del proyecto, el secretario ni el auditor | Un grupo de áreas separadas que se pasan el trabajo |

El equipo completo suele tener **diez personas o menos**. Mucho material habla de «equipo de desarrollo de 3 a 9 personas»: así lo decía la guía hasta 2020. Hoy es un solo equipo con tres responsabilidades.

### Ejercicio: ¿a quién le toca?

Asigna cada actividad: *ordenar la lista · estimar el esfuerzo · cancelar un sprint · quitar un obstáculo de la empresa · decidir cómo se reparte el trabajo · asegurar la calidad · explicar la visión del producto · proteger al equipo de interrupciones · asignar tareas a los demás*.

<details>
<summary>Respuesta</summary>

| Product Owner | Scrum Master | Developers | Nadie |
|---|---|---|---|
| Ordenar la lista | Quitar un obstáculo de la empresa | Estimar el esfuerzo | Asignar tareas a los demás |
| Explicar la visión | Proteger de interrupciones | Decidir cómo se reparte el trabajo | |
| Cancelar un sprint | | Asegurar la calidad | |

Nadie asigna tareas: el equipo se organiza solo. Un sprint se cancela solo si su objetivo ya no sirve, y es poco común.
</details>

---

## 4. Scrum: la lista del producto

El **Product Backlog** es la lista ordenada de todo lo que podría mejorar el producto. Nunca está completa: cambia conforme se aprende.

### Qué puede contener

| Elemento | Ejemplo |
|---|---|
| **Historia de usuario** | Como paciente, quiero cambiar mi cita para no perderla |
| **Error** (*bug*) | La hora aparece en otra zona horaria |
| **Deuda técnica** | Separar el módulo de avisos, que está duplicado |
| ***Spike*** | Investigar dos días qué servicio de mensajes conviene |

Una historia se puede dividir en **tareas**: diseñar la pantalla, validar los datos, programar la consulta, probar.

### Priorizar con MoSCoW

| Letra | Significa | Regla |
|---|---|---|
| **M** (*must*) | Debe tener | Sin esto no sirve o no es seguro |
| **S** (*should*) | Debería tener | Importante, pero hay forma de esperar |
| **C** (*could*) | Podría tener | Agradable, si alcanza el tiempo |
| **W** (*won't*) | No tendrá por ahora | Se acuerda dejarlo fuera |

**Ejercicio.** Clasifica las características de una bicicleta para una niña o un niño de 6 años: estructura con dos ruedas, asiento ajustable, frenos, timbre, cubierta de la cadena, color atractivo, amortiguador trasero, suspensión delantera, válvulas para inflar, pedales.

<details>
<summary>Una solución</summary>

| Debe | Debería | Podría | No por ahora |
|---|---|---|---|
| Estructura y ruedas | Asiento ajustable | Color atractivo | Amortiguador trasero |
| Frenos | Cubierta de la cadena | Timbre | Suspensión delantera |
| Pedales | | | |
| Válvulas para inflar | | | |

No hay una única respuesta. La cubierta de la cadena puede ser «debe» si se considera un riesgo para los dedos. Lo importante es poder justificarlo. Si todo queda en «debe», no se priorizó.
</details>

### Otras técnicas

- **Comparación por pares:** se compara cada elemento con los demás y se cuenta cuántas veces gana.
- **100 puntos:** cada persona reparte 100 puntos entre los elementos y se suman.

| Característica | Persona 1 | Persona 2 | Total |
|---|---:|---:|---:|
| Agendar cita | 50 | 40 | **90** |
| Recordatorio | 30 | 45 | **75** |
| Modo oscuro | 20 | 15 | **35** |

### Listo para empezar y terminado

| | Definición de listo (DoR) | Definición de terminado (DoD) |
|---|---|---|
| **Pregunta** | ¿Podemos empezar esto? | ¿Podemos entregarlo? |
| **¿Es parte de Scrum?** | No. Es una práctica opcional | Sí |
| **Ejemplo** | Se entiende, tiene criterios de aceptación, no depende de otra cosa | Código revisado, pruebas aprobadas, documentación al día, funciona en el ambiente de pruebas |

La definición de terminado la acuerda todo el equipo, o la organización si ya tiene una. Es **la misma para todas las historias**. Los **criterios de aceptación**, en cambio, son propios de cada una.

Una historia casi terminada no está terminada: regresa a la lista.

---

## 5. Scrum: estimar

La guía de Scrum no obliga a usar ninguna técnica. La más común son los **puntos de historia**: un número que compara el tamaño de una historia con el de otras. **No son horas.**

Se considera el esfuerzo, la complejidad, lo que no se sabe y las dependencias.

| Puntos | Tamaño | Qué hacer |
|---|---|---|
| 1, 2, 3 | Pequeña y clara | Se puede tomar |
| 5, 8 | Mediana, con algunas dudas | Aclarar antes |
| 13, 21 | Grande e incierta | Dividirla |

Se usan números de **Fibonacci** porque se separan cada vez más. Entre algo enorme y algo más enorme no tiene caso discutir si es 20 o 21.

### *Planning poker*

1. El Product Owner lee la historia y responde dudas.
2. Cada persona elige una carta en secreto.
3. Todas se muestran al mismo tiempo. Así nadie copia a quien tiene más experiencia.
4. Quienes eligieron la más alta y la más baja explican por qué.
5. Se vota otra vez hasta llegar a un acuerdo.

**Ejemplo.** «Cambiar una cita» recibe 3, 3, 5 y 13. Quien puso 13 recuerda que hay que avisar al médico y liberar el horario. Nadie más lo había pensado. En la segunda ronda todos ponen 8.

La diferencia no es un problema: es la señal de que faltaba hablar de algo.

### Velocidad

Son los puntos que el equipo **termina** por sprint. Si en los últimos tres terminó 18, 22 y 20, puede planear cerca de 20. No sirve para comparar equipos, porque cada uno mide distinto.

---

## 6. Scrum: los eventos paso a paso

| Evento | Máximo (sprint de un mes) | Entra | Sale |
|---|---|---|---|
| **Sprint Planning** | 8 horas | La lista ordenada | Objetivo y plan del sprint |
| **Daily Scrum** | 15 minutos al día | El avance | Un plan para el día |
| **Sprint Review** | 4 horas | El incremento | Cambios en la lista |
| **Sprint Retrospective** | 3 horas | Cómo se trabajó | Mejoras para el siguiente sprint |

Si el sprint dura dos semanas, suelen tomar cerca de la mitad.

### Sprint Planning

Responde tres preguntas:

1. **¿Por qué** vale la pena este sprint? Es el objetivo.
2. **¿Qué** se puede terminar?
3. **¿Cómo** se hará?

> **Objetivo:** que un paciente pueda cambiar su cita sin llamar por teléfono.

### Daily Scrum

Es para que los Developers se coordinen, no para rendir cuentas. Muchos equipos usan tres preguntas: qué hice, qué haré, qué me detiene. Son opcionales.

| Así no | Mejor |
|---|---|
| «Ayer trabajé en lo mío» | «Terminé la consulta de horarios. Hoy sigo con el aviso» |
| Resolver un problema entre dos mientras ocho esperan | Anotarlo y hablarlo al terminar |

### Refinamiento

Es dar detalle, estimar y ordenar los elementos que vienen. No es un evento: ocurre durante el sprint. Como referencia, se le suele dedicar hasta 10 % del tiempo.

### Sprint Review

Se muestra lo terminado a los interesados y se conversa sobre lo que sigue. No es una exposición: es usar el producto juntos.

### Sprint Retrospective

Se habla de **cómo** se trabajó: personas, relaciones, procesos y herramientas.

| Salió bien | Se puede mejorar | Acción |
|---|---|---|
| Las historias eran claras | Las pruebas quedaron para el último día | Probar cada historia antes de tomar otra |

Es mejor una sola acción que sí se cumpla que diez que se olvidan.

---

## 7. XP y Kanban

| | Scrum | XP | Kanban |
|---|---|---|---|
| **Se enfoca en** | Organizar al equipo | Buenas prácticas de código | El flujo del trabajo |
| **Ciclos** | Sprint de hasta un mes | 1 a 2 semanas | No hay: es continuo |
| **Cambios a mitad del ciclo** | No deben poner en riesgo el objetivo | Se pueden intercambiar | En cualquier momento |
| **Práctica característica** | Retrospectiva | Programación en pareja, pruebas primero | Límite de trabajo en curso |
| **Mide** | Avance hacia el objetivo | Pruebas aprobadas | Tiempo de ciclo |

Los detalles están en la guía de 2do: [XP](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#5-programación-extrema) y [Kanban](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#7-kanban).

Dos tiempos que se confunden en Kanban:

- **Tiempo de ciclo:** desde que se empieza hasta que se termina.
- **Tiempo de espera** (*lead time*): desde que se pide hasta que se entrega.

---

## 8. PMBOK

Es la guía del Project Management Institute (PMI) con conocimientos y buenas prácticas para dirigir proyectos de cualquier sector. **No es una metodología**: no dice «haz esto el lunes». Cada organización toma lo que le sirve.

### Los cinco grupos de procesos

| Grupo | Qué se hace | Resultado |
|---|---|---|
| **Inicio** | Se autoriza el proyecto y se nombra a quien lo dirige | Acta de constitución |
| **Planificación** | Se definen alcance, cronograma, costo, riesgos y comunicación | Plan para la dirección del proyecto |
| **Ejecución** | Se hace el trabajo | Entregables |
| **Monitoreo y control** | Se compara lo real con lo planeado y se corrige | Reportes y cambios aprobados |
| **Cierre** | Se entrega y se guarda lo aprendido | Aceptación y lecciones aprendidas |

### El acta de constitución

Es corta y responde lo básico:

| Dato | Ejemplo |
|---|---|
| Objetivo | Reducir 20 % las faltas a citas en seis meses |
| Alcance | Sitio web para agendar, cambiar y cancelar |
| Fuera del alcance | Pagos y expediente clínico |
| Fecha y presupuesto | 12 semanas, 180,000 pesos |
| Riesgo principal | Que los pacientes prefieran llamar |
| Responsable | Dirección de proyectos |

### Ha cambiado

- Hasta la sexta edición se organizaba en procesos y diez áreas de conocimiento.
- La séptima (2021) pasó a principios y dominios de desempeño.
- La octava (2025) simplificó ambos y volvió a incluir procesos, sin hacerlos obligatorios.

**No es solo para cascada.** Las ediciones recientes incluyen formas ágiles e híbridas.

**Conviene cuando** hay contrato, presupuesto fijo, muchas personas o consecuencias graves si algo falla.

---

## 9. Lean Startup

Sirve cuando **no se sabe si alguien quiere lo que se va a construir**. En vez de hacer todo el producto, se prueba la idea con el menor esfuerzo posible. La propuso Eric Ries en 2011.

```mermaid
flowchart LR
    C["Construir<br/>algo mínimo"] --> M["Medir<br/>qué hace la gente"] --> A["Aprender<br/>¿era cierto?"]
    A -->|"sí: continuar"| C
    A -->|"no: cambiar de rumbo"| C
```

- **Producto mínimo viable (MVP):** la versión más pequeña que permite aprender algo. Puede ser una página con un botón, sin sistema detrás.
- **Pivotar:** cambiar una parte de la idea por lo que se aprendió, sin empezar de cero.

### Ejemplo

| Paso | Qué ocurrió |
|---|---|
| **Suposición** | «Los estudiantes pagarían por una app que organice sus tareas» |
| **Construir** | Una página que explica la idea, con el botón «Avísame» |
| **Medir** | De 100 visitas, 5 dejaron su correo |
| **Aprender** | Al preguntarles, prefieren recibir recordatorios por mensaje, no otra app |
| **Decidir** | Cambiar la app por un servicio de mensajes y probar otra vez |

### Métricas que engañan

| Se ve bien | Dice más |
|---|---|
| 10,000 descargas | Cuántas personas regresan a la semana |
| 500 «me gusta» | Cuántas pagan |

Define **antes** de medir qué resultado contaría como un sí. Después es fácil convencerse de que cualquier número es bueno.

---

## 10. Design Thinking

Sirve cuando **no está claro cuál es el problema**. Empieza por entender a las personas.

```mermaid
flowchart LR
    E["Empatizar"] --> D["Definir"] --> I["Idear"] --> P["Prototipar"] --> V["Evaluar"]
    V -.-> E
    V -.-> D
    V -.-> I
```

| Fase | Qué se hace | Ejemplo |
|---|---|---|
| **Empatizar** | Observar y escuchar | Los estudiantes entregan tarde porque las fechas están en tres plataformas, no por descuido |
| **Definir** | Escribir el problema real | «Los estudiantes necesitan ver todas sus entregas en un solo lugar» |
| **Idear** | Proponer muchas ideas sin juzgar | Calendario único, avisos, lista ordenada por urgencia |
| **Prototipar** | Hacer versiones simples | Tres pantallas en Figma |
| **Evaluar** | Probar con personas | Prefieren un color por materia que una lista por fecha |

No es una línea recta: probar suele llevar de vuelta a una fase anterior.

Se parece al [proceso de UX](../../Experiencia-de-usuario/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-el-proceso-de-ux). Design Thinking se usa para cualquier problema. El de UX, para diseñar un producto.

---

## 11. Un mismo caso con tres enfoques

**Encargo:** una aplicación que ayude a estudiantes a organizar sus tareas.

| | PMBOK | Lean Startup | Design Thinking |
|---|---|---|---|
| **Primera pregunta** | ¿Qué hay que entregar, cuándo y con cuánto? | ¿Alguien la usaría? | ¿Qué les pasa a los estudiantes? |
| **Primera semana** | Acta, alcance y cronograma | Publicar una página y medir el interés | Entrevistar a diez estudiantes |
| **Primer resultado** | Plan aprobado | Un dato: cuántos se registran | Un problema bien definido |
| **Si algo cambia** | Se solicita y se aprueba el cambio | Se pivota | Se regresa a una fase anterior |
| **Éxito** | Entregar lo acordado en tiempo y costo | Comprobar que la idea tiene clientes | Resolver una necesidad real |
| **Riesgo** | Construir bien algo que nadie quería | Abandonar pronto una buena idea | Quedarse en ideas sin construir |

### Se pueden combinar

```mermaid
flowchart LR
    D["Design Thinking<br/>encontrar el problema"] --> L["Lean Startup<br/>comprobar que interesa"] --> S["Scrum<br/>construirlo por partes"]
    P["PMBOK<br/>presupuesto, riesgos y contrato"] -.-> D
    P -.-> L
    P -.-> S
```

---

## 12. Cómo elegir

| Situación | Conviene |
|---|---|
| No sabemos qué problema tiene la gente | Design Thinking |
| Tenemos una idea, pero no sabemos si interesa | Lean Startup |
| Sabemos qué construir y los detalles van a cambiar | Scrum |
| Llegan solicitudes todos los días, como en soporte | Kanban |
| El código es delicado y cambia mucho | Prácticas de XP |
| Contrato con fecha, costo y alcance fijos | Prácticas de PMBOK |
| Queremos mejorar la forma de trabajar de toda la empresa | CMMI |

Ninguna corrige un equipo que no se comunica ni un objetivo que nadie entiende.

---

## 13. Preguntas de repaso

<details>
<summary>Un estudio encuesta a 400 personas y después entrevista a 12 para entender los resultados. ¿Qué diseño es?</summary>

Mixto, explicativo secuencial: primero los números y luego las palabras que los explican.
</details>

<details>
<summary>¿Quién reparte las tareas en Scrum?</summary>

Nadie. Los Developers se organizan solos. El Product Owner ordena qué es más importante, no quién lo hace.
</details>

<details>
<summary>¿Qué diferencia hay entre definición de terminado y criterios de aceptación?</summary>

La definición de terminado es igual para todas las historias. Los criterios de aceptación son propios de cada una.
</details>

<details>
<summary>Un equipo hace 40 puntos por sprint y otro hace 25. ¿Cuál es mejor?</summary>

No se puede saber. Cada equipo usa su propia escala. Los puntos sirven para planear, no para comparar.
</details>

<details>
<summary>En planning poker salen 2, 3 y 13. ¿Se saca el promedio?</summary>

No. Se escucha a quienes votaron 2 y 13. Quizá alguien sabe algo que los demás no.
</details>

<details>
<summary>¿PMBOK es una metodología?</summary>

No. Es una guía de buenas prácticas. Cada proyecto decide cuáles usar y puede combinarlas con formas ágiles.
</details>

<details>
<summary>¿Un MVP es un producto mal hecho?</summary>

No. Es el más pequeño que permite comprobar una suposición. Lo que hace debe funcionar bien.
</details>

<details>
<summary>¿Por qué Design Thinking empieza con entrevistas y no con ideas?</summary>

Porque si no se entiende el problema, las ideas pueden resolver algo que a nadie le pasa.
</details>

---

## 14. Para profundizar

- [La guía de Scrum en español](https://scrumguides.org/docs/scrumguide/v2020/2020-Scrum-Guide-Spanish-Latin-South-American.pdf), versión de 2020. Son pocas páginas.
- [Manifiesto ágil](https://agilemanifesto.org/iso/es/manifesto.html), en español.
- [La guía de Kanban](https://kanbanguides.org/), en inglés.
- [PMBOK](https://www.pmi.org/standards/pmbok), página oficial, en inglés.
- [Design Thinking](https://www.interaction-design.org/literature/topics/design-thinking), en inglés.

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Siguiente unidad](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
