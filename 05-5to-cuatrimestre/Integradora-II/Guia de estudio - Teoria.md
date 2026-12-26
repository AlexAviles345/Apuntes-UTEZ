# Integradora II — Planear, probar y entregar un proyecto

Los documentos que acompañan a un proyecto de software, en el orden en que se necesitan. Todos los ejemplos usan el mismo caso inventado: un sistema de préstamos para la biblioteca de una escuela. Los documentos completos están en [documentos de ejemplo](Documentos-de-ejemplo/README.md).

## Tabla de Contenidos

1. [Del problema a la entrega](#1-del-problema-a-la-entrega)
2. [Conocer lo que se necesita](#2-conocer-lo-que-se-necesita)
3. [Minutas de reunión](#3-minutas-de-reunión)
4. [Alcance del proyecto](#4-alcance-del-proyecto)
5. [Documento de requerimientos](#5-documento-de-requerimientos)
6. [Historias de usuario](#6-historias-de-usuario)
7. [Representación conceptual y diagramas](#7-representación-conceptual-y-diagramas)
8. [Prototipos y contraste](#8-prototipos-y-contraste)
9. [Estructura de desglose del trabajo](#9-estructura-de-desglose-del-trabajo)
10. [Cronograma](#10-cronograma)
11. [Riesgos](#11-riesgos)
12. [Plan de pruebas](#12-plan-de-pruebas)
13. [Entregar el proyecto](#13-entregar-el-proyecto)
14. [Errores frecuentes](#14-errores-frecuentes)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Del problema a la entrega

```mermaid
flowchart LR
    A[Entrevista] --> B[Alcance]
    B --> C[Requerimientos]
    C --> D[Prototipo]
    D --> E[EDT y cronograma]
    E --> F[Programación]
    F --> G[Pruebas]
    G --> H[Entrega]
    R[Riesgos] -.-> E
    R -.-> F
    R -.-> G
```

| Documento | Pregunta que responde | Ejemplo completo |
|---|---|---|
| Minuta | ¿Qué se acordó en la reunión? | [Tres minutas](Documentos-de-ejemplo/1.%20minutas.md) |
| Alcance | ¿Qué se hará y qué no? | [Alcance](Documentos-de-ejemplo/2.%20alcance-del-proyecto.md) |
| Requerimientos | ¿Qué debe hacer el sistema, con detalle? | [Requerimientos](Documentos-de-ejemplo/3.%20documento-de-requerimientos.md) |
| Diagramas | ¿Cómo se conectan sus partes? | [Seis diagramas](Documentos-de-ejemplo/4.%20diagramas.md) |
| Prototipo | ¿Cómo se verá? | — |
| EDT | ¿En qué partes se divide el trabajo? | [EDT](Documentos-de-ejemplo/5.%20edt-y-cronograma.md) |
| Cronograma | ¿Cuándo se hace cada parte? | [Cronograma](Documentos-de-ejemplo/5.%20edt-y-cronograma.md#3-actividades) |
| Registro de riesgos | ¿Qué puede salir mal y qué haremos? | [Riesgos](Documentos-de-ejemplo/6.%20registro-de-riesgos.md) |
| Plan de pruebas | ¿Cómo sabremos que funciona? | [Plan de pruebas](Documentos-de-ejemplo/7.%20plan-de-pruebas.md) |
| Manual | ¿Cómo se usa y cómo se instala? | [Manual](Documentos-de-ejemplo/8.%20manual.md) |
| Carta de liberación | ¿Qué se entregó y quién lo aceptó? | [Carta](Documentos-de-ejemplo/9.%20carta-de-liberacion.md) |

Los documentos cambian durante el proyecto. Conviene anotar en cada uno la versión, la fecha y qué se modificó.

---

## 2. Conocer lo que se necesita

| Técnica | Detalle | Alcance | Cuándo conviene |
|---|---|---|---|
| Entrevista | Alto | Pocas personas | Al inicio, para entender el problema |
| Cuestionario | Medio | Un grupo | Para confirmar puntos concretos |
| Encuesta | Medio | Muchas personas | Para conocer opiniones y frecuencias |

Suelen combinarse: primero una entrevista, después una encuesta y al final un cuestionario para validar.

**Preguntas útiles para la biblioteca:**

- ¿Cómo registran hoy un préstamo? ¿Me puede mostrar el último?
- ¿Qué hacen cuando un libro no regresa?
- ¿Quién puede autorizar una excepción?
- ¿Qué dato buscan más seguido y cuánto tardan en encontrarlo?

Preguntar por un caso real da mejores respuestas que «¿qué funciones quiere?».

Hay más ejemplos en [técnicas de recolección](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-técnicas-de-recolección).

---

## 3. Minutas de reunión

Una minuta resume una reunión. Evita que dos personas recuerden acuerdos distintos.

```markdown
# Minuta 2 — Revisión del prototipo

**Fecha y duración:** 20 de enero, 45 minutos
**Asistentes:** cliente, líder, diseño y desarrollo

## Temas
1. Pantalla para registrar préstamos
2. Reporte de libros atrasados

## Acuerdos
- El préstamo dura 7 días y se puede renovar una vez.
- El reporte se podrá descargar en PDF.

## Pendientes
| Tarea | Responsable | Fecha |
|---|---|---|
| Corregir el prototipo | Diseño | 24 de enero |
| Enviar la lista de libros | Cliente | 27 de enero |

**Próxima reunión:** 28 de enero
```

- Se envía el mismo día para que todos la confirmen.
- Cada pendiente tiene **una** persona responsable y una fecha.
- No se copia toda la conversación, solo lo que se decidió.
- Las minutas tienen nombres y datos de personas. No se publican en un repositorio abierto.

---

## 4. Alcance del proyecto

El alcance pone los límites. Es la primera referencia cuando alguien pide «solo una cosita más».

| Parte | Ejemplo |
|---|---|
| **Objetivo general** | Desarrollar un sistema web para registrar los préstamos de la biblioteca y reducir los libros perdidos |
| **Objetivos específicos** | Registrar préstamos y devoluciones; avisar de los atrasos; crear un reporte mensual |
| **Entregables** | Aplicación web, base de datos, manual de usuario |
| **Requisitos de alto nivel** | Registrar un préstamo en menos de un minuto |
| **Fuera del alcance** | Cobro de multas, versión para teléfono |
| **Limitaciones** | Cuatro personas y tres meses |
| **Supuestos** | La biblioteca tiene internet y una computadora |

**Diferencia que suele confundir:**

| Concepto | Qué es |
|---|---|
| Fuera del alcance | Algo que se decidió no hacer |
| Limitación | Una condición que dificulta el trabajo |
| Supuesto | Algo que se cree cierto sin haberlo comprobado |

Si un supuesto resulta falso, se convierte en un problema. Por eso cada uno debería tener su riesgo.

**Objetivos que se pueden medir.** «Mejorar la biblioteca» no se puede comprobar. «Reducir de cinco a un minuto el registro de un préstamo» sí.

**Cambios.** Cuando el cliente pide algo nuevo, se anota, se calcula cuánto tiempo toma y se decide junto con él qué se mueve.

---

## 5. Documento de requerimientos

Describe con detalle lo que hará el sistema. El cliente lo revisa y lo aprueba antes de programar.

| Tipo | Responde | Ejemplo |
|---|---|---|
| Funcional | ¿Qué hace? | Registrar la devolución de un libro |
| No funcional | ¿Con qué calidad? | La búsqueda responde en menos de 2 segundos con 10 000 libros |
| De interfaz | ¿Con qué se conecta? | Leer códigos de barras con un lector USB |

**Un requerimiento no funcional necesita un número.** «El sistema será rápido» no se puede probar.

| Poco claro | Comprobable |
|---|---|
| Debe ser seguro | Bloquea la cuenta 15 minutos después de 5 intentos fallidos |
| Debe ser fácil de usar | Una persona nueva registra un préstamo sin ayuda en 3 minutos |
| Debe estar disponible | Funciona de 7:00 a 20:00 en días de clase |

Contenido mínimo: objetivo, alcance, contexto, requerimientos, criterios de aceptación, anexos y un espacio para la aprobación.

Se explica paso a paso en [requerimientos](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md).

---

## 6. Historias de usuario

Una historia describe una función desde el punto de vista de quien la usa:

> **Como** [rol], **quiero** [acción] **para** [beneficio].

**Ejemplo completo:**

| Campo | Contenido |
|---|---|
| Identificador | R3 |
| Nombre | Registrar préstamo |
| Historia | Como bibliotecaria, quiero registrar un préstamo para saber quién tiene cada libro |
| Entrada | Matrícula del alumno y código del libro |
| Salida | Comprobante con la fecha de devolución |

**Reglas de negocio** — las condiciones de la biblioteca:

- Un alumno puede tener hasta 3 libros.
- El préstamo dura 7 días.
- No se presta a quien tiene libros atrasados.

**Criterios de aceptación** — cómo se comprueba:

- Si los datos son correctos, muestra el comprobante y el libro aparece como prestado.
- Si el alumno ya tiene 3 libros, muestra «Llegó al límite de préstamos» y no guarda nada.
- Si el código no existe, muestra «Libro no encontrado».
- Si el alumno tiene un atraso, muestra «Tiene libros atrasados» y no guarda nada.
- Si el libro ya está prestado, muestra «El libro ya está prestado».

**Las tres C** ayudan a escribirlas:

| C | Significado |
|---|---|
| Tarjeta (*card*) | Un texto corto |
| Conversación | Se aclara hablando con el cliente |
| Confirmación | Los criterios que dicen cuándo está terminada |

**INVEST** sirve para revisarlas. Una buena historia es independiente, negociable, valiosa, estimable, pequeña y comprobable.

Cada criterio de aceptación se convierte después en un [caso de prueba](#12-plan-de-pruebas).

---

## 7. Representación conceptual y diagramas

La representación conceptual es un dibujo sencillo de todo el sistema. Sirve para explicarlo a alguien que no programa: quién lo usa, qué partes tiene y qué información entra y sale.

```mermaid
flowchart LR
    A[Alumno] -->|consulta| W[Sistema de biblioteca]
    B[Bibliotecaria] -->|registra préstamos| W
    W --> D[(Base de datos)]
    W -->|aviso de atraso| A
    W -->|reporte| C[Dirección]
```

Para el detalle se usan otros diagramas:

| Diagrama | Muestra |
|---|---|
| Casos de uso | Qué puede hacer cada persona |
| Actividades | Los pasos de un proceso |
| Clases | Los datos y sus relaciones |
| Secuencia | Los mensajes entre las partes, en orden |
| Estados | Por qué situaciones pasa algo: un préstamo activo, atrasado o devuelto |

La forma de dibujarlos está en [diagramas UML](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#3-qué-es-uml). Los nombres deben coincidir en todos: si en uno dice «Préstamo», en otro no debe decir «Renta».

---

## 8. Prototipos y contraste

Un prototipo muestra las pantallas antes de programarlas. Cambiar un dibujo toma minutos; cambiar código, días.

| Tipo | Uso |
|---|---|
| Boceto | Acordar qué lleva cada pantalla |
| Prototipo visual | Definir colores, textos y tamaños |
| Prototipo interactivo | Probar el recorrido con una persona |

Cada pantalla lleva el identificador de su requerimiento, por ejemplo «R3. Registrar préstamo». Así se ve pronto si falta alguna.

**Contraste.** El texto debe distinguirse del fondo. Las pautas WCAG, nivel AA, piden:

| Texto | Contraste mínimo |
|---|---|
| Normal | 4.5 a 1 |
| Grande: desde 24 px, o 18.66 px en negritas | 3 a 1 |
| Iconos y bordes de campos | 3 a 1 |

Se mide con el [comprobador de WebAIM](https://webaim.org/resources/contrastchecker/). No uses solo el color para dar información: un campo con error necesita también un texto.

Para revisar una interfaz sirven las [heurísticas de Nielsen](../../04-4to-cuatrimestre/Evaluacion-y-mejora/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#1-las-diez-heurísticas-de-nielsen).

---

## 9. Estructura de desglose del trabajo

La EDT divide el proyecto en partes cada vez más pequeñas. Responde **qué** hay que entregar, no cuándo ni quién.

```mermaid
flowchart TD
    P[1. Sistema de biblioteca] --> A[1.1 Análisis]
    P --> B[1.2 Diseño]
    P --> C[1.3 Desarrollo]
    P --> D[1.4 Pruebas]
    P --> E[1.5 Entrega]
    A --> A1[1.1.1 Alcance]
    A --> A2[1.1.2 Requerimientos]
    B --> B1[1.2.1 Prototipo]
    B --> B2[1.2.2 Base de datos]
    C --> C1[1.3.1 Acceso]
    C --> C2[1.3.2 Préstamos]
    C --> C3[1.3.3 Reportes]
    C --> C4[1.3.4 Catálogo]
```

- **Regla del 100 %.** Las partes juntas deben sumar todo el trabajo, sin repetir ni faltar nada.
- **Paquete de trabajo.** Es el nivel más bajo. Una persona puede hacerlo y se puede estimar. Una referencia común es entre 8 y 80 horas.
- **Nombres.** Se usan entregables, como «Base de datos», y no acciones, como «Hacer la base».
- La numeración indica a qué parte pertenece: `1.2.2` está dentro de `1.2`.

Incluye también las pruebas, la documentación y las reuniones. Son lo que más se olvida.

---

## 10. Cronograma

El cronograma pone fechas a las partes de la EDT. Cada actividad necesita duración, responsable y **dependencias**: qué debe terminar antes. Este ejemplo tiene solo cuatro actividades para que se vea el cálculo.

| Actividad | Duración | Depende de |
|---|---|---|
| A. Requerimientos | 5 días | — |
| B. Base de datos | 10 días | A |
| C. Pantallas | 8 días | A |
| D. Pruebas | 5 días | B y C |

```mermaid
gantt
    dateFormat YYYY-MM-DD
    axisFormat %d/%m
    excludes weekends
    section Proyecto
    A. Requerimientos :a, 2025-01-13, 5d
    B. Base de datos  :crit, b, after a, 10d
    C. Pantallas      :c, after a, 8d
    D. Pruebas        :crit, d, after b, 5d
```

**Ruta crítica.** Es el camino más largo y define cuánto dura el proyecto:

```text
A → B → D = 5 + 10 + 5 = 20 días
A → C → D = 5 +  8 + 5 = 18 días
```

La ruta crítica es A, B y D. Si B se atrasa un día, todo se atrasa un día. C tiene **2 días de holgura**: puede atrasarse hasta dos días sin afectar la entrega.

- Un **hito** es una fecha importante sin duración, como «Requerimientos aprobados».
- Deja un margen antes de la entrega. Un 15 o 20 % del tiempo es una referencia útil.
- Anota la fecha real junto a la planeada. Sirve para estimar mejor el siguiente proyecto.

Para calcular el esfuerzo hay dos técnicas en [estimar y cotizar](../../04-4to-cuatrimestre/Estandares-y-metricas/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

---

## 11. Riesgos

Un riesgo es algo que **puede** pasar y afectaría al proyecto. Si ya pasó, es un problema.

| Categoría | Ejemplo |
|---|---|
| Técnico | Nadie ha usado la tecnología elegida |
| De personas | Alguien deja el equipo |
| De tiempo | Una parte tarda más de lo previsto |
| Económico | Sube el precio de un servicio |
| Externo | Cambia una regla de la escuela |

**Cómo escribirlo.** Causa, riesgo y efecto:

> Como **nadie del equipo ha publicado una aplicación**, la publicación **puede fallar** y **retrasar la entrega una semana**.

**Prioridad.** Se multiplica la probabilidad por el impacto, cada uno de 1 a 3:

| Probabilidad ↓ / Impacto → | Bajo (1) | Medio (2) | Alto (3) |
|---|---|---|---|
| **Alta (3)** | 3 | 6 | 9 |
| **Media (2)** | 2 | 4 | 6 |
| **Baja (1)** | 1 | 2 | 3 |

De 6 a 9 se atiende de inmediato, de 3 a 4 se vigila y de 1 a 2 se acepta.

**Qué hacer con cada uno:**

| Estrategia | Significado | Ejemplo |
|---|---|---|
| Evitar | Cambiar el plan para que no ocurra | Usar una tecnología que el equipo conoce |
| Mitigar | Reducir la probabilidad o el daño | Publicar una versión de prueba el primer mes |
| Transferir | Pasarlo a otra persona | Contratar un servicio que hace los respaldos |
| Aceptar | No hacer nada por ahora | Un cambio menor de colores |

**Registro de ejemplo:**

| ID | Riesgo | P | I | P × I | Respuesta | Responsable |
|---|---|---|---|---|---|---|
| RG-01 | El cliente cambia los requerimientos | 3 | 2 | 6 | Aprobar cada cambio y mover fechas | Líder |
| RG-02 | Se pierde la base de datos | 1 | 3 | 3 | Respaldo diario y prueba de restauración | Base de datos |
| RG-03 | Falta una persona una semana | 2 | 2 | 4 | Dos personas conocen cada módulo | Líder |

El registro se revisa cada semana. Un riesgo cambia de prioridad o deja de existir.

---

## 12. Plan de pruebas

El plan dice qué se prueba, quién, cuándo y con qué datos. Los casos salen de los criterios de aceptación.

**Un caso de prueba completo:**

| Campo | Contenido |
|---|---|
| Identificador | CP-R3-02 |
| Requerimiento | R3. Registrar préstamo |
| Nombre | Alumno en el límite de préstamos |
| Condición previa | El alumno 100 tiene 3 libros prestados |
| Datos | Alumno: 100. Libro: L-25 |
| Pasos | 1. Abrir «Préstamos». 2. Escribir los datos. 3. Presionar «Guardar» |
| Resultado esperado | Muestra «Llegó al límite de préstamos». No guarda nada |
| Resultado obtenido | Se llena al probar |
| Estado | Aprobado, con observaciones o rechazado |
| Seguimiento | Pendiente o corregido, con la fecha |

**Para cada función, prueba al menos:**

1. El caso correcto.
2. Datos vacíos o incorrectos.
3. Los límites. Si el máximo es 3, prueba con 2, 3 y 4.
4. Una persona sin permiso.

**Matriz de trazabilidad.** Une cada requerimiento con sus casos y muestra cuáles no se han probado:

| Requerimiento | Casos | Estado |
|---|---|---|
| R1. Iniciar sesión | CP-R1-01 a CP-R1-04 | 4 de 4 aprobados |
| R3. Registrar préstamo | CP-R3-01 a CP-R3-06 | 5 de 6 aprobados |
| R7. Reporte mensual | — | **Falta probar** |

- El resultado esperado se escribe **antes** de ejecutar la prueba.
- Quien programó una función no debería ser la única persona que la prueba.
- Después de corregir, se repite el caso que falló y los relacionados.

Los tipos de prueba y la redacción de casos se explican en [Evaluación y mejora](../../04-4to-cuatrimestre/Evaluacion-y-mejora/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#7-el-caso-de-prueba).

---

## 13. Entregar el proyecto

| Revisión | Pregunta |
|---|---|
| Requerimientos | ¿Todos están aprobados o tienen una nota que explica por qué no? |
| Instalación | ¿Otra persona puede instalarlo siguiendo el manual? |
| Datos | ¿Se quitaron los datos de prueba? |
| Contraseñas | ¿Están fuera del código y del repositorio? |
| Respaldo | ¿Se probó recuperar la base de datos? |
| Manual | ¿Explica las tareas con capturas y sin términos técnicos? |

**Carta de liberación.** El cliente firma que recibió el sistema. Incluye los entregables, los requerimientos aceptados, lo que queda pendiente y hasta cuándo hay soporte.

**En la presentación:** empieza por el problema, muestra el sistema resolviendo un caso real y termina con lo que falta. Ten un video o capturas por si no hay internet.

**Con el equipo:** anota qué funcionó, qué no y qué cambiarían. Es lo más útil para el siguiente proyecto.

---

## 14. Errores frecuentes

| Error | Consecuencia | Cómo evitarlo |
|---|---|---|
| Programar antes de aprobar los requerimientos | Se repite trabajo | Aprobar al menos los principales |
| Requerimientos sin número ni condición | No se sabe si se cumplen | Agregar criterios de aceptación |
| No escribir lo que queda fuera | El proyecto crece sin control | Incluir esa sección en el alcance |
| Riesgos genéricos copiados de una plantilla | No ayudan a decidir | Escribir causa y efecto propios |
| Cronograma sin dependencias | Fechas imposibles | Anotar qué va antes |
| Asignar un riesgo a un puesto que no existe en el equipo | Nadie lo atiende | Usar los puestos reales |
| No actualizar el estado de los riesgos | El registro deja de servir | Anotar qué pasó y cuándo |
| Dejar las pruebas para el final | No queda tiempo para corregir | Probar cada función al terminarla |
| Publicar documentos con nombres y firmas | Se exponen datos personales | Guardarlos en privado y publicar solo ejemplos |

---

## 15. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre una limitación y algo fuera del alcance?</summary>

La limitación es una condición que ya existe, como el tiempo. Lo que está fuera del alcance es una decisión de no hacer algo.

</details>

<details>
<summary>¿Por qué «el sistema debe ser rápido» es un mal requerimiento?</summary>

Porque no se puede comprobar. Debe decir cuánto tiempo y en qué condiciones.

</details>

<details>
<summary>¿Qué muestra una EDT y qué no?</summary>

Muestra las partes que se entregan. No muestra fechas ni orden.

</details>

<details>
<summary>A dura 4 días. B (6 días) y C (9 días) dependen de A. D (3 días) depende de B y C. ¿Cuánto dura el proyecto y qué holgura tiene B?</summary>

La ruta A, C y D suma 4 + 9 + 3 = 16 días. La ruta A, B y D suma 13. B tiene 3 días de holgura.

</details>

<details>
<summary>Un riesgo tiene probabilidad media (2) e impacto alto (3). ¿Qué prioridad tiene?</summary>

2 × 3 = 6. Se atiende de inmediato.

</details>

<details>
<summary>¿De dónde salen los casos de prueba?</summary>

De los criterios de aceptación de cada historia de usuario.

</details>

<details>
<summary>Si el máximo de libros es 3, ¿qué valores conviene probar?</summary>

2, 3 y 4: antes del límite, en el límite y después.

</details>

<details>
<summary>¿Para qué sirve la matriz de trazabilidad?</summary>

Para saber qué requerimientos tienen pruebas y cuáles no.

</details>

---

## 16. Para profundizar

- [Administración de proyectos](../../03-3er-cuatrimestre/Integradora-I/Guia%20de%20estudio%20-%20Teoria.md), con las fases, el *project charter* y el cierre
- [Metodologías ágiles y Scrum](../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#6-scrum)
- [El plan de pruebas](../../04-4to-cuatrimestre/Evaluacion-y-mejora/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#9-el-plan-de-pruebas)
- [Guía de Git y GitHub para equipos](../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/Guia%20de%20Git%20y%20GitHub.md)
- [Historias de usuario](https://www.atlassian.com/es/agile/project-management/user-stories)
- [Pautas de accesibilidad WCAG 2.2](https://www.w3.org/TR/WCAG22/)
- [Figma](https://www.figma.com/)
- [draw.io](https://www.drawio.com/)

[Volver a la materia](README.md)
