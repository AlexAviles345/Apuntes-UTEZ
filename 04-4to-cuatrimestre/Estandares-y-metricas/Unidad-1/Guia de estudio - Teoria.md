# Unidad 1 — Calidad, normas y procesos de software

Qué significa que un programa tenga calidad, qué normas ayudan a medirla y qué modelos usan las personas, los equipos y las empresas para mejorar su forma de trabajar.

## Tabla de Contenidos

1. [Calidad de software](#1-calidad-de-software)
2. [Norma, estándar, modelo y proceso](#2-norma-estándar-modelo-y-proceso)
3. [Características de calidad](#3-características-de-calidad)
4. [Medidas, métricas e indicadores](#4-medidas-métricas-e-indicadores)
5. [Casos de uso](#5-casos-de-uso)
6. [Metodologías ágiles](#6-metodologías-ágiles)
7. [PSP: el proceso de una persona](#7-psp-el-proceso-de-una-persona)
8. [TSP: el proceso de un equipo](#8-tsp-el-proceso-de-un-equipo)
9. [CMMI: la madurez de una organización](#9-cmmi-la-madurez-de-una-organización)
10. [MoProSoft](#10-moprosoft)
11. [Cómo se relacionan](#11-cómo-se-relacionan)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Calidad de software

La **calidad de software** es la capacidad de un programa de cumplir los requisitos establecidos, funcionar y usarse de manera eficiente, ser robusto y tener un mantenimiento fácil.

Se puede ver desde dos lados:

| Lado | Pregunta | Ejemplo |
|---|---|---|
| **Producto** | ¿El programa es bueno? | Responde en menos de dos segundos y no pierde datos |
| **Proceso** | ¿La forma de hacerlo es buena? | Los requisitos se revisan y cada cambio se prueba |

Un buen proceso no garantiza un buen producto, pero lo hace más probable y, sobre todo, repetible.

### Para qué sirven las normas y los estándares

- El resultado cumple los requisitos y lo que espera el cliente.
- El sistema es fiable y seguro.
- Bajan el tiempo y el costo, porque hay una guía y se repiten menos errores.
- El equipo se comunica mejor, porque todos trabajan con los mismos objetivos.

## 2. Norma, estándar, modelo y proceso

En el uso diario se mezclan, pero no son lo mismo.

| Concepto | Qué es | Ejemplo |
|---|---|---|
| **Norma** | Documento aprobado por un organismo reconocido, con reglas y criterios para evaluar | ISO/IEC 25010, NMX-I-059-NYCE |
| **Estándar** | Forma de trabajar acordada para obtener un resultado uniforme. Puede ser una norma o una regla interna | Guía de estilo del código del equipo |
| **Modelo de procesos** | Conjunto de buenas prácticas para comparar y mejorar la forma de trabajar | CMMI, MoProSoft |
| **Proceso** | Pasos, responsables y resultados que se siguen de verdad | «Todo cambio pasa por revisión antes de unirse» |

> [!NOTE]
> En inglés, *standard* significa las dos cosas: norma y estándar. Por eso en español se usan como sinónimos.

Los estándares de un proyecto indican cómo se levantan y escriben los requisitos, cómo se diseñan las pruebas y cómo se gestionan los errores.

### Normas que conviene reconocer

| Norma | De qué trata |
|---|---|
| **ISO 9001** | Gestión de la calidad en cualquier organización |
| **ISO/IEC 25010** | Características de calidad de un producto de software |
| **ISO/IEC/IEEE 12207** | Procesos del ciclo de vida del software |
| **ISO/IEC 33000** (familia) | Evaluación de procesos. Reemplazó a ISO/IEC 15504, conocida como SPICE |
| **ISO/IEC 29110** | Procesos para organizaciones muy pequeñas, de hasta 25 personas |
| **ISO/IEC 27001** | Gestión de la seguridad de la información |

## 3. Características de calidad

Una norma de calidad define **qué se mide**. Las más citadas son funcionalidad, fiabilidad, usabilidad, rendimiento y seguridad. La norma **ISO/IEC 25010**, en su edición de 2023, las organiza en nueve:

| Característica | Pregunta que responde | Ejemplo en un sistema de asistencia |
|---|---|---|
| Adecuación funcional | ¿Hace lo que debe y sin errores? | Cada código registra a la persona correcta |
| Eficiencia de desempeño | ¿Responde a tiempo con los recursos que tiene? | Registra una entrada en menos de un segundo |
| Compatibilidad | ¿Convive e intercambia datos con otros sistemas? | Envía las faltas al sistema de nómina |
| Capacidad de interacción | ¿Se aprende y se usa con facilidad? | Muestra «Entrada registrada» |
| Fiabilidad | ¿Sigue funcionando y se recupera de fallos? | No pierde registros si se va la luz |
| Seguridad (*security*) | ¿Protege los datos y verifica quién entra? | Solo un administrador ve los reportes |
| Mantenibilidad | ¿Es fácil de cambiar y probar? | Cambiar un horario no obliga a tocar el código |
| Flexibilidad | ¿Se adapta e instala en otros entornos? | Funciona en Windows y en Linux |
| Protección (*safety*) | ¿Evita daños a personas, bienes o al ambiente? | Más importante en sistemas médicos o de transporte |

La edición de 2011 tenía ocho características. La de 2023 agregó la protección y cambió dos nombres: *usabilidad* pasó a *capacidad de interacción* y *portabilidad* a *flexibilidad*. Muchos libros siguen usando los nombres anteriores.

## 4. Medidas, métricas e indicadores

| Término | Qué es | Ejemplo |
|---|---|---|
| **Medida** | Un dato directo | 12 defectos; 3 000 líneas de código |
| **Métrica** | Una relación entre medidas, que permite comparar | 12 ÷ 3 = 4 defectos por cada mil líneas |
| **Indicador** | Una métrica con un límite que dice si hay que actuar | «Más de 5 defectos por cada mil líneas: se revisa el módulo» |

Según lo que se observa, hay tres grupos:

| Grupo | Qué mide | Ejemplos |
|---|---|---|
| Del producto | El programa | Densidad de defectos, tiempo de respuesta, cobertura de pruebas |
| Del proceso | La forma de trabajar | Días para corregir un error, defectos hallados antes de entregar |
| Del proyecto | Avance, esfuerzo y costo | Horas reales contra horas estimadas |

Una métrica sirve si ayuda a decidir algo. Medir las líneas de código de cada persona, por ejemplo, premia escribir más y no escribir mejor.

El tamaño, el esfuerzo y el costo se estiman en la [Unidad 2](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

## 5. Casos de uso

Un **caso de uso** describe una tarea que un actor puede hacer en el sistema. El **diagrama de casos de uso** muestra juntas todas esas tareas y se relaciona con los requisitos del negocio.

Tiene una ventaja sobre una lista de requisitos: los agrupa por el rol u objetivo de quien usa el sistema, y así es más fácil notar lo que falta.

### Cómo se elaboran

1. **Identificar a los actores.** Primero los usuarios clave, para quienes se hace el sistema. Después los de soporte o gestión, y los sistemas externos.
2. **Identificar las tareas** que hace cada actor.
3. **Contar las transacciones** de cada tarea. Una transacción es un conjunto de acciones que se hacen todas o ninguna.
4. **Describir cada caso** con una plantilla: actor, condición previa, pasos, caminos alternos y resultado.

### Ejemplo

```mermaid
flowchart LR
    B([Bibliotecario])
    U([Usuario])
    subgraph S["Sistema de biblioteca"]
        P((Registrar<br/>préstamo))
        V((Verificar<br/>adeudos))
        M((Cobrar<br/>multa))
        D((Registrar<br/>devolución))
        C((Consultar<br/>catálogo))
    end
    B --- P
    B --- D
    U --- C
    P -. "include" .-> V
    M -. "extend" .-> D
```

| Relación | Significado | Dirección de la flecha |
|---|---|---|
| `include` | El caso base **siempre** usa al otro | Del base al incluido: *Registrar préstamo* → *Verificar adeudos* |
| `extend` | El otro caso agrega algo **solo a veces** | Del que extiende al base: *Cobrar multa* → *Registrar devolución* |

> [!TIP]
> Para elegir, pregunta: «¿se puede completar la tarea sin este paso?». Si no se puede, es `include`. Si se puede, es `extend`.

La plantilla y más ejemplos están en [Metodologías y modelado, Unidad 2](../../../02-2do-cuatrimestre/Metodologías-y-modelado-de-desarrollo-de-software/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#4-diagrama-de-casos-de-uso).

## 6. Metodologías ágiles

Una metodología ágil trabaja en **ciclos cortos**. Al final de cada uno se entrega algo que ya funciona, se recibe la opinión del cliente y se ajusta el plan.

Parten del **Manifiesto Ágil** (2001), que valora más:

| Se valora más | Que |
|---|---|
| Individuos e interacciones | Procesos y herramientas |
| Software funcionando | Documentación extensiva |
| Colaboración con el cliente | Negociación contractual |
| Respuesta ante el cambio | Seguir un plan |

Lo de la derecha también importa. Ser ágil no significa trabajar sin documentos ni sin plan.

| Metodología | Idea central | Práctica más conocida |
|---|---|---|
| **Scrum** | Avanzar en sprints de un mes o menos | Sprint, Product Backlog, revisión y retrospectiva |
| **Kanban** | Ver el trabajo y limitar lo que está en proceso | Tablero con límite por columna |
| **XP** | Calidad técnica en cada cambio | Programación en pareja, pruebas primero, integración continua |
| **Lean** | Quitar lo que no aporta valor | Entregar pronto y decidir lo más tarde posible |

La investigación de la unidad las describe con más detalle: [Metodologías ágiles](Trabajos/1.%20metodologias-agiles/README.md). Scrum y Kanban paso a paso están en [Metodologías y modelado, Unidad 4](../../../02-2do-cuatrimestre/Metodologías-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md#4-desarrollo-ágil).

## 7. PSP: el proceso de una persona

El **Proceso Personal de Software** (*Personal Software Process*, PSP) es un conjunto de prácticas para que cada persona administre su tiempo, mejore su productividad y cuide la calidad desde el principio. Lo propuso Watts Humphrey en 1995, primero para estudiantes y después para quienes empiezan su vida profesional.

La idea es sencilla: **anotar, comparar y mejorar**.

```mermaid
flowchart LR
    A["Estimar tamaño<br/>y tiempo"] --> B["Desarrollar y anotar<br/>tiempo y defectos"]
    B --> C["Comparar lo real<br/>con lo estimado"]
    C --> D["Cambiar algo<br/>del proceso"]
    D --> A
```

Se aprende por niveles, y cada uno agrega prácticas al anterior:

| Nivel | Qué agrega |
|---|---|
| PSP0 y PSP0.1 | Registrar tiempo y defectos; usar un estándar de código; medir el tamaño |
| PSP1 y PSP1.1 | Estimar tamaño y tiempo con datos propios; planear tareas y calendario |
| PSP2 y PSP2.1 | Revisar el diseño y el código antes de compilar; usar plantillas de diseño |

### Ejemplo de registro

| Programa | Estimado | Real | Defectos | Dónde se encontraron |
|---|---:|---:|---:|---|
| Alta de productos | 60 min | 95 min | 6 | 5 al probar, 1 al revisar |
| Consulta de productos | 60 min | 80 min | 4 | 2 al probar, 2 al revisar |

Con estos datos se sabe que se estima de menos: en total se planearon 120 minutos y se usaron 175, un 46 % más. La próxima estimación ya puede corregirse.

**Desventaja:** hay que tomar muchos datos, y si se inventan, el método no sirve.

## 8. TSP: el proceso de un equipo

El **Proceso de Equipo de Software** (*Team Software Process*, TSP) lleva esas ideas al trabajo en equipo. También es de Watts Humphrey. Surgió porque PSP cubre solo la parte individual, y un proyecto incluye además requisitos, integración, documentación y coordinación. Quienes participan deben conocer PSP.

Tiene dos partes: **formar** el equipo y **gestionarlo**.

### Roles

| Rol | De qué se encarga |
|---|---|
| Líder del equipo | Dirige, revisa que todos registren sus datos y presenta el avance semanal |
| Gestor de desarrollo | Guía el diseño y la construcción del producto |
| Gestor de planificación | Ayuda a planear y a dar seguimiento |
| Gestor de calidad y proceso | Define el plan de calidad y los estándares; modera las inspecciones |
| Gestor de requisitos y soporte | Guía los requisitos y consigue las herramientas necesarias |

### El ciclo

Un proyecto se divide en varios ciclos. Cada uno pasa por estas fases:

```mermaid
flowchart LR
    L[Lanzamiento] --> E[Estrategia] --> P[Plan] --> R[Requisitos]
    R --> D[Diseño] --> I[Implementación] --> T[Pruebas] --> M[Postmortem]
    M -. "siguiente ciclo" .-> L
```

El **postmortem** compara lo planeado con lo ocurrido y decide qué cambiar en el siguiente ciclo.

### Qué busca

- Más calidad con menos costo, porque los defectos se corrigen pronto y las pruebas duran menos.
- Equipos que planean su propio trabajo y se sienten dueños de él.
- Fechas y costos más previsibles.

### Cómo es un equipo eficaz

- Sus integrantes aceptan las metas porque ayudaron a definirlas.
- Hay confianza para opinar, pedir ayuda y decir que algo va mal.
- Se ayudan cuando hace falta y se adaptan a los cambios.
- Las decisiones se toman con datos y las asume todo el equipo.

## 9. CMMI: la madurez de una organización

**CMMI** (*Capability Maturity Model Integration*, integración de modelos de madurez de capacidades) es un marco para evaluar y mejorar los procesos de una organización. Reúne buenas prácticas y ayuda a decidir qué mejorar primero.

Su antecesor, CMM, lo creó el Instituto de Ingeniería de Software (SEI) de la Universidad Carnegie Mellon a finales de los 80 y principios de los 90. CMMI integró después varios modelos en uno. Hoy lo administra ISACA y su versión 3.0 es de 2023.

### Niveles de madurez

```mermaid
flowchart LR
    N1["1. Inicial"] --> N2["2. Gestionado"] --> N3["3. Definido"] --> N4["4. Gestionado<br/>cuantitativamente"] --> N5["5. En optimización"]
```

| Nivel | Cómo se trabaja | Señal para reconocerlo |
|---|---|---|
| **1. Inicial** | Sin procesos estables | El éxito depende de ciertas personas y no se repite |
| **2. Gestionado** | Cada **proyecto** planea y da seguimiento | Hay requisitos y versiones bajo control, pero cada proyecto lo hace a su modo |
| **3. Definido** | Toda la **organización** comparte procesos documentados | Cada proyecto adapta el mismo estándar y hay capacitación |
| **4. Gestionado cuantitativamente** | Las decisiones usan **datos** y estadística | Se sabe cuánto suele variar un resultado y se actúa cuando se sale de lo normal |
| **5. En optimización** | La mejora es **continua** | Se analizan las causas de los defectos para prevenirlos |

La diferencia entre el 2 y el 3 es quién define el proceso: en el 2, cada proyecto; en el 3, la organización. Las versiones recientes agregan un nivel 0, *Incompleto*, para cuando el trabajo puede o no terminarse.

No se usa solo en software. También hay prácticas para servicios, proveedores, ingeniería de sistemas y gestión de proyectos.

## 10. MoProSoft

El **Modelo de Procesos para la Industria de Software** (MoProSoft) se hizo en México para que las empresas y áreas que desarrollan o mantienen software mejoren su forma de trabajar. Es la base de la norma mexicana **NMX-I-059-NYCE**.

### Características

- Es específico para desarrollar y mantener software.
- Es fácil de entender y de aplicar: el documento tiene menos de 200 páginas.
- Está pensado para empresas pequeñas y medianas, como la mayoría de las mexicanas.
- Cuesta poco capacitarse, adoptarlo y evaluarse.
- Ayuda a cumplir otros modelos, como ISO 9001 o CMMI.

### Categorías y procesos

```mermaid
flowchart TD
    subgraph DIR["Alta Dirección"]
        GN[Gestión de Negocio]
    end
    subgraph GER["Gerencia"]
        GP[Gestión de Procesos]
        GY[Gestión de Proyectos]
        GR[Gestión de Recursos]
    end
    subgraph OPE["Operación"]
        AP[Administración de<br/>Proyectos Específicos]
        DM[Desarrollo y<br/>Mantenimiento de Software]
    end
    DIR --> GER --> OPE
```

Las tres categorías coinciden con la estructura de una empresa: quien decide, quien coordina y quien construye.

### Niveles de capacidad

| Nivel | Nombre | Qué significa |
|---|---|---|
| 0 | Incompleto | El proceso no existe o no alcanza su propósito |
| 1 | Realizado | Alcanza su propósito |
| 2 | Gestionado | Además se planea, se supervisa y se controlan sus resultados |
| 3 | Establecido | Usa un proceso definido para toda la organización |
| 4 | Predecible | Funciona dentro de límites medidos |
| 5 | En optimización | Mejora de forma continua para cumplir las metas de la empresa |

Aquí se califica **cada proceso** por separado. En los niveles de madurez de CMMI se califica a la **organización** completa.

Una empresa sin procesos puede usarlo como primera versión y ajustarlo con la experiencia. Una que ya los tiene puede compararlos para encontrar lo que le falta.

## 11. Cómo se relacionan

| Modelo | A quién ayuda | Para qué |
|---|---|---|
| **PSP** | Una persona | Conocer y mejorar su propio trabajo |
| **TSP** | Un equipo | Planear, coordinarse y entregar con calidad |
| **MoProSoft** | Una empresa pequeña o mediana | Ordenar sus procesos con poco costo |
| **CMMI** | Una organización de cualquier tamaño | Evaluar su madurez y decidir qué mejorar |

PSP, TSP y CMMI se apoyan entre sí: CMMI dice **qué** debe lograr la organización, TSP muestra **cómo** puede trabajar un equipo y PSP lleva esa disciplina a cada persona. También se pueden combinar con una metodología ágil, porque unas prácticas miden y otras organizan el trabajo diario.

## 12. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre calidad del producto y calidad del proceso?</summary>

La del producto evalúa el programa: si cumple, si es rápido, si es seguro. La del proceso evalúa cómo se hizo: si se planea, se revisa y se prueba. Un buen proceso hace más probable un buen producto.
</details>

<details>
<summary>2. ¿«15 defectos» es una medida o una métrica?</summary>

Una medida. Se vuelve métrica al relacionarla con otra, por ejemplo 15 defectos entre 5 mil líneas: 3 defectos por cada mil líneas.
</details>

<details>
<summary>3. Al dar de alta a alguien siempre se genera su código. ¿Es include o extend?</summary>

`include`, porque siempre ocurre. La flecha sale de *Dar de alta* y llega a *Generar código*.
</details>

<details>
<summary>4. ¿Por qué surgió TSP si ya existía PSP?</summary>

Porque PSP cubre el trabajo individual. Un proyecto también necesita requisitos, integración, documentación, roles y coordinación entre personas.
</details>

<details>
<summary>5. En una empresa, cada proyecto planea bien, pero cada uno a su manera. ¿En qué nivel de CMMI está?</summary>

En el 2, Gestionado. Para llegar al 3 necesita un proceso común, documentado para toda la organización, que cada proyecto adapte.
</details>

<details>
<summary>6. ¿Qué tres categorías de procesos tiene MoProSoft?</summary>

Alta Dirección, Gerencia y Operación.
</details>

<details>
<summary>7. ¿Qué cambió en ISO/IEC 25010 en 2023?</summary>

Pasó de ocho a nueve características: agregó la protección (*safety*). Además, usabilidad pasó a llamarse capacidad de interacción y portabilidad, flexibilidad.
</details>

## 13. Para profundizar

- [ISO/IEC 25010:2023](https://www.iso.org/standard/78176.html): modelo de calidad de un producto de software.
- [Manifiesto Ágil](https://agilemanifesto.org/iso/es/manifesto.html): sus cuatro valores y doce principios.
- [Niveles de CMMI](https://cmmiinstitute.com/learning/appraisals/levels): descripción oficial de cada nivel.
- [Cuerpo de conocimiento de PSP](https://www.sei.cmu.edu/documents/1867/2009_003_001_15029.pdf): qué debe saber quien lo aplica.
- [Norma NMX-I-059/02-NYCE-2016](https://platiica.economia.gob.mx/normalizacion/nmx-i-059-2-nyce-2016/): ficha de la norma mexicana basada en MoProSoft.

Siguiente tema: [Unidad 2 — Estimación del tamaño, el esfuerzo y el costo](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
