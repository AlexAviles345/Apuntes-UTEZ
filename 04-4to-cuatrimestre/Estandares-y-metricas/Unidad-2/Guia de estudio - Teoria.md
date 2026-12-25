# Unidad 2 — Estimación del tamaño, el esfuerzo y el costo

Cómo calcular cuántas horas y cuánto dinero necesita un sistema antes de construirlo, con dos técnicas: puntos de casos de uso y puntos de función.

## Tabla de Contenidos

1. [Estimar y cotizar](#1-estimar-y-cotizar)
2. [Puntos de casos de uso](#2-puntos-de-casos-de-uso)
3. [Ejemplo de puntos de casos de uso](#3-ejemplo-de-puntos-de-casos-de-uso)
4. [Puntos de función](#4-puntos-de-función)
5. [Complejidad de cada componente](#5-complejidad-de-cada-componente)
6. [Ajuste de los puntos de función](#6-ajuste-de-los-puntos-de-función)
7. [Ejemplo de puntos de función](#7-ejemplo-de-puntos-de-función)
8. [Cuál técnica usar](#8-cuál-técnica-usar)
9. [Cómo detectar un resultado imposible](#9-cómo-detectar-un-resultado-imposible)
10. [Formulario](#10-formulario)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Estimar y cotizar

**Estimar** es calcular de forma aproximada el tiempo, el costo y los recursos que necesita un proyecto. Depende de su alcance, su tamaño, sus tareas y sus riesgos.

**Cotizar** es ponerle precio a esa estimación:

```math
\text{Precio} = \text{horas estimadas} \times \text{precio por hora}
```

Por ejemplo, 400 horas a \$80 cada una son \$32,000.

```mermaid
flowchart LR
    R[Requisitos] --> T["Tamaño<br/>(puntos)"] --> E["Esfuerzo<br/>(horas)"] --> C["Costo<br/>(dinero)"]
    E --> D["Duración<br/>(semanas)"]
```

| Término | Ejemplo | Cuidado |
|---|---|---|
| **Esfuerzo** | 320 horas-persona | Es el trabajo total, sin importar cuántas personas lo hagan |
| **Duración** | 4 semanas | Depende de cuántas personas trabajan a la vez y de cuánto pueden avanzar en paralelo |

> [!IMPORTANT]
> En un equipo hay varios puestos y sueldos. El precio por hora debe ser un promedio que tome en cuenta cuántas horas trabaja cada quien.

## 2. Puntos de casos de uso

La propuso **Gustav Karner** en 1993. Parte de los casos de uso, así que se puede aplicar pronto, cuando apenas se conocen los requisitos.

```mermaid
flowchart TD
    A["1. Peso de los actores"] --> C["3. Cuenta sin ajustar<br/>CCUNA"]
    B["2. Peso de los casos de uso"] --> C
    T["4. Factor técnico"] --> FT["TCF"]
    E["5. Factor ambiental"] --> FE["ECF"]
    C --> U["6. Puntos ajustados<br/>UCP"]
    FT --> U
    FE --> U
    U --> H["7. Horas"]
    H --> P["8. Precio"]
```

### Paso 1. Peso de los actores

| Tipo | Cómo se comunica con el sistema | Peso |
|---|---|---:|
| Simple | Otro sistema, por medio de una API | 1 |
| Medio | Otro sistema por un protocolo como TCP/IP, o una persona por línea de comandos | 2 |
| Complejo | Una persona, por una interfaz gráfica | 3 |

### Paso 2. Peso de los casos de uso

Se cuentan las transacciones de cada caso, con sus caminos alternos.

| Transacciones | Tipo | Peso |
|---|---|---:|
| 3 o menos | Simple | 5 |
| De 4 a 7 | Medio | 10 |
| Más de 7 | Complejo | 15 |

### Paso 3. Cuenta sin ajustar

Las siglas CCUNA significan *cuenta de casos de uso no ajustada*. En inglés se escribe UUCP.

```math
\text{CCUNA} = \text{peso de los actores} + \text{peso de los casos de uso}
```

### Paso 4. Factor técnico

Cada punto se califica de **0** (sin influencia) a **5** (esencial). La calificación se multiplica por su peso y se suman los resultados.

| Factor | Descripción | Peso |
|---|---|---:|
| T1 | Sistema distribuido | 2 |
| T2 | Rendimiento o tiempo de respuesta | 1 |
| T3 | Eficiencia de quien usa el sistema | 1 |
| T4 | Procesamiento interno complejo | 1 |
| T5 | El código debe ser reutilizable | 1 |
| T6 | Facilidad de instalación | 0.5 |
| T7 | Facilidad de uso | 0.5 |
| T8 | Portabilidad | 2 |
| T9 | Facilidad de cambio | 1 |
| T10 | Concurrencia: varias personas a la vez | 1 |
| T11 | Seguridad especial | 1 |
| T12 | Acceso directo para terceros | 1 |
| T13 | Capacitación especial para usarlo | 1 |

```math
\text{TCF} = 0.6 + (0.01 \times \text{factor técnico})
```

> [!WARNING]
> El número es **0.01**, no 0.1. Con 0.1 el resultado crece varias veces. Si un formulario trae 0.1, compruébalo con la [sección 9](#9-cómo-detectar-un-resultado-imposible).

### Paso 5. Factor ambiental

Mide al equipo y sus condiciones, también de 0 a 5. El orden de los factores cambia entre autores, pero los pesos son los mismos.

| Factor | Descripción | Peso |
|---|---|---:|
| E1 | Conocimiento del proceso y de UML | 1.5 |
| E2 | Personal de medio tiempo | −1 |
| E3 | Capacidad de quien dirige el análisis | 0.5 |
| E4 | Experiencia en ese tipo de aplicación | 0.5 |
| E5 | Experiencia en orientación a objetos | 1 |
| E6 | Motivación | 1 |
| E7 | Dificultad del lenguaje de programación | −1 |
| E8 | Requisitos estables | 2 |

```math
\text{ECF} = 1.4 - (0.03 \times \text{factor ambiental})
```

Un equipo con experiencia **baja** el resultado. Los factores con peso negativo lo suben.

### Paso 6. Puntos ajustados

```math
\text{UCP} = \text{CCUNA} \times \text{TCF} \times \text{ECF}
```

### Paso 7. Horas

```math
\text{Horas} = \text{UCP} \times \text{factor de productividad}
```

El **factor de productividad** son las horas que toma cada punto. Lo mejor es calcularlo con proyectos terminados: horas reales entre UCP. Si no hay datos, se usa entre 15 y 30 según la experiencia, y **20** para un equipo nuevo.

Las horas se redondean solo al final.

> [!NOTE]
> Hay que anotar qué incluyen esas horas. Algunos equipos usan el resultado como esfuerzo total. Otros lo toman solo como programación, cerca del 40 % del proyecto, y suman aparte análisis, diseño, pruebas y gestión. La diferencia es de más del doble.

### Paso 8. Precio

Horas por precio por hora, como en la sección 1.

## 3. Ejemplo de puntos de casos de uso

Un sistema tiene una cuenta sin ajustar de 222, un factor técnico de 19.5 y un factor ambiental de 26. El equipo es nuevo.

| Paso | Operación | Resultado |
|---|---|---:|
| TCF | 0.6 + (0.01 × 19.5) | 0.795 |
| ECF | 1.4 − (0.03 × 26) | 0.62 |
| UCP | 222 × 0.795 × 0.62 | 109.42 |
| Horas | 109.42 × 20 | 2,188 |

Cuando el proyecto termina, se dividen las horas reales entre los UCP. Si fueron 2,500 horas, el nuevo factor de productividad es 2,500 ÷ 109.42 ≈ 22.8. Con ese dato la próxima estimación será mejor.

## 4. Puntos de función

La creó **Allan Albrecht** en 1979. Mide el tamaño del software por **lo que ofrece a quien lo usa**, sin importar el lenguaje ni las líneas de código. Los puntos de función son al software lo que los kilómetros a la distancia.

Primero se dibuja la **frontera** del sistema: la línea que separa lo que construimos de las personas y de los sistemas externos. Después se cuentan cinco tipos de componentes.

```mermaid
flowchart LR
    U([Persona u<br/>otro sistema])
    subgraph F["Frontera del sistema"]
        P[Procesos]
        L[("Archivos lógicos<br/>internos · ALI")]
        P <--> L
    end
    X[("Archivos de interfaz<br/>externos · AIE")]
    U -- "Entrada · EE" --> P
    P -- "Salida · SE" --> U
    U <-- "Consulta · CE" --> P
    X -- "solo lectura" --> P
```

| Componente | Qué es | Ejemplo |
|---|---|---|
| **ALI**, archivo lógico interno | Grupo de datos relacionados que **nuestro** sistema mantiene | Empleados con sus horarios |
| **AIE**, archivo de interfaz externo | Grupo de datos que usamos, pero que **otro** sistema mantiene | Catálogo de códigos postales |
| **EE**, entrada externa | Proceso que recibe datos y cambia un ALI o el comportamiento del sistema | Dar de alta a un empleado |
| **SE**, salida externa | Proceso que muestra datos **calculados** o derivados | Reporte con el total de faltas |
| **CE**, consulta externa | Proceso que muestra datos **tal como están guardados** | Ver los datos de un empleado |

### Cómo contar bien

- Un ALI **no es una tabla**. Es un grupo de datos que la persona reconoce. *Horario* no tiene sentido sin *Empleado*, así que ambos forman un solo ALI.
- Cada **proceso completo** cuenta por separado. Alta, modificación y baja de empleados son tres entradas.
- Si el reporte calcula totales o promedios, es salida. Si solo lista, es consulta.
- Un paso interno, como validar un código antes de registrar la asistencia, no se cuenta aparte: es parte de la entrada.

## 5. Complejidad de cada componente

La complejidad depende de dos cantidades:

- **Campos:** cuántos datos distintos se usan, sin repetir.
- **Archivos** que se leen o cambian, para EE, SE y CE. **Subgrupos** de datos, para ALI y AIE.

**Entradas (EE)**

| Archivos | 1 a 4 campos | 5 a 15 campos | 16 o más |
|---|---|---|---|
| 0 o 1 | Baja | Baja | Media |
| 2 | Baja | Media | Alta |
| 3 o más | Media | Alta | Alta |

**Salidas (SE) y consultas (CE)**

| Archivos | 1 a 5 campos | 6 a 19 campos | 20 o más |
|---|---|---|---|
| 0 o 1 | Baja | Baja | Media |
| 2 o 3 | Baja | Media | Alta |
| 4 o más | Media | Alta | Alta |

**Archivos (ALI y AIE)**

| Subgrupos | 1 a 19 campos | 20 a 50 campos | 51 o más |
|---|---|---|---|
| 1 | Baja | Baja | Media |
| 2 a 5 | Baja | Media | Alta |
| 6 o más | Media | Alta | Alta |

### Pesos

| Componente | Baja | Media | Alta |
|---|---:|---:|---:|
| ALI | 7 | 10 | 15 |
| AIE | 5 | 7 | 10 |
| EE | 3 | 4 | 6 |
| SE | 4 | 5 | 7 |
| CE | 3 | 4 | 6 |

Se multiplica cada cantidad por su peso y se suma todo. El resultado son los **puntos de función sin ajustar**.

> [!WARNING]
> Las consultas y las salidas usan la misma tabla de complejidad, pero **no los mismos pesos**. Una consulta baja vale 3 y una salida baja, 4.

## 6. Ajuste de los puntos de función

Se responden 14 preguntas, de 0 (no importa) a 5 (es esencial), y se suman.

1. ¿Requiere respaldo y recuperación confiables?
2. ¿Necesita comunicaciones especializadas para enviar o recibir datos?
3. ¿Tiene procesamiento distribuido?
4. ¿El desempeño es crucial?
5. ¿Funcionará en un entorno que ya se usa mucho?
6. ¿Los datos se capturan en línea?
7. ¿Esa captura usa varias pantallas u operaciones?
8. ¿Los ALI se actualizan en línea?
9. ¿Las entradas, salidas, archivos o consultas son complejos?
10. ¿El procesamiento interno es complejo?
11. ¿El código se diseña para reutilizarse?
12. ¿El diseño incluye la conversión de datos y la instalación?
13. ¿Se instalará en varias organizaciones?
14. ¿Se diseña para que sea fácil de cambiar y de usar?

```math
\text{PFA} = \text{puntos sin ajustar} \times \left[0.65 + (0.01 \times \text{suma de las respuestas})\right]
```

Con 70 puntos sin ajustar y una suma de 36: 70 × (0.65 + 0.36) = **70.7**.

### Interpretar el tamaño

| Puntos ajustados | Tamaño orientativo |
|---|---|
| Hasta 100 | Sencillo |
| De 101 a 300 | Medio |
| De 301 a 500 | Difícil |

### Pasar a horas

```math
\text{Horas} = \text{PFA} \times \text{horas por punto}
```

Las horas por punto salen de proyectos anteriores. En los trabajos de esta unidad se usan **8 horas**, es decir, un punto por persona al día. Es una suposición, no una constante de la técnica.

## 7. Ejemplo de puntos de función

Sistema de préstamos de una biblioteca pequeña:

| Componente | Cuáles | Complejidad | Cálculo | Puntos |
|---|---|---|---|---:|
| ALI | Libros, usuarios, préstamos | Baja | 3 × 7 | 21 |
| EE | Alta de libro, alta de usuario, devolución | Baja | 3 × 3 | 9 |
| EE | Registrar préstamo, que usa los tres archivos | Media | 1 × 4 | 4 |
| SE | Reporte de atrasos con el total de multas | Media | 1 × 5 | 5 |
| CE | Buscar libro, consultar usuario | Baja | 2 × 3 | 6 |
| | | | **Total** | **45** |

La suma de las 14 respuestas es 28:

| Paso | Operación | Resultado |
|---|---|---:|
| Ajuste | 0.65 + (0.01 × 28) | 0.93 |
| PFA | 45 × 0.93 | 41.85 |
| Horas | 41.85 × 8 | 335 |
| Precio | 335 × \$150 | \$50,250 |

## 8. Cuál técnica usar

| | Puntos de casos de uso | Puntos de función |
|---|---|---|
| Parte de | Actores y casos de uso | Entradas, salidas, consultas y archivos |
| Cuándo | Al inicio, con los requisitos | Cuando ya se conocen datos y pantallas |
| Ventaja | Rápida | Más detallada, con reglas publicadas |
| Riesgo | Depende de cómo se dividieron los casos | Depende de no olvidar componentes |
| Toma en cuenta al equipo | Sí, con el factor ambiental | No |

Las dos dependen del **criterio** de quien califica. Para reducir ese riesgo:

1. Que estimen varias personas por separado y comparen.
2. Usar las dos técnicas. Si los resultados se parecen, hay más confianza.
3. Si difieren mucho, **buscar la causa antes de cotizar**. Casi siempre es un error de fórmula o algo que no se contó.
4. Entregar un rango y las suposiciones, no un solo número.

## 9. Cómo detectar un resultado imposible

Los factores tienen límites. Si el tuyo queda fuera, hay un error.

| Factor | Mínimo | Máximo |
|---|---:|---:|
| TCF | 0.6 | 1.3 |
| ECF | 0.425 | 1.7 |
| Ajuste de puntos de función | 0.65 | 1.35 |

De dónde sale el máximo del TCF: los 13 pesos suman 14, y con todas las calificaciones en 5 se llega a 70. Entonces 0.6 + (0.01 × 70) = 1.3.

Otras señales:

- Los puntos ajustados cambian mucho respecto a los no ajustados. En puntos de función, el ajuste no pasa de 35 % hacia arriba o hacia abajo.
- Dos técnicas dan resultados diez veces distintos.

## 10. Formulario

| Dato | Fórmula |
|---|---|
| CCUNA | actores + casos de uso |
| Factor técnico | suma de (peso × calificación), T1 a T13 |
| Factor ambiental | suma de (peso × calificación), E1 a E8 |
| TCF | 0.6 + (0.01 × factor técnico) |
| ECF | 1.4 − (0.03 × factor ambiental) |
| UCP | CCUNA × TCF × ECF |
| Horas por casos de uso | UCP × factor de productividad (de 15 a 30; 20 si el equipo es nuevo) |
| Puntos de función sin ajustar | suma de (cantidad × peso) |
| PFA | puntos sin ajustar × [0.65 + (0.01 × suma de respuestas)] |
| Horas por puntos de función | PFA × horas por punto |
| Precio | horas × precio por hora |

Otros nombres para los mismos datos:

| En esta guía | También aparece como |
|---|---|
| TCF | FAT, factor de ajuste técnico |
| ECF | EFC, EF o FARA, factor de ajuste relativo al ambiente |
| UCP | CCUA, cuenta de casos de uso ajustada |
| Factor de productividad | PF o FP |

## 11. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre estimar y cotizar?</summary>

Estimar calcula tamaño, horas y recursos. Cotizar convierte esas horas en un precio.
</details>

<details>
<summary>2. Un caso de uso tiene 7 transacciones. ¿Cuánto pesa?</summary>

10. De 4 a 7 es medio; complejo es a partir de 8.
</details>

<details>
<summary>3. Obtuviste un TCF de 4.2. ¿Qué pasó?</summary>

Hay un error, porque el máximo es 1.3. Lo más común es usar 0.1 en lugar de 0.01.
</details>

<details>
<summary>4. ¿«Reporte con el promedio de retardos» es una salida o una consulta?</summary>

Una salida, porque el promedio se calcula. Una consulta muestra los datos tal como están guardados.
</details>

<details>
<summary>5. ¿Cuántas entradas hay en alta, modificación y baja de productos?</summary>

Tres. Cada una es un proceso completo.
</details>

<details>
<summary>6. Calcula las horas: CCUNA 60, factor técnico 30, factor ambiental 20, equipo nuevo.</summary>

TCF = 0.6 + 0.30 = 0.90. ECF = 1.4 − 0.60 = 0.80. UCP = 60 × 0.90 × 0.80 = 43.2. Horas = 43.2 × 20 = 864.
</details>

<details>
<summary>7. Dos personas trabajan 320 horas en total. ¿Cuánto dura el proyecto si cada una trabaja 40 horas por semana?</summary>

Cuatro semanas, si pueden avanzar en paralelo todo el tiempo: 320 ÷ (2 × 40) = 4.
</details>

## 12. Para profundizar

- [Estimar con puntos de casos de uso](https://www.mountaingoatsoftware.com/articles/estimating-with-use-case-points), en inglés: la técnica completa y cómo ajustar las horas por punto.
- [IFPUG](https://ifpug.org/): la organización que publica las reglas para contar puntos de función.
- [Introducción a los puntos de función](https://www.eng.auburn.edu/~kchang/comp6710/readings/Introduction%20to%20Function%20Points.htm), en inglés: qué cuenta como entrada, salida, consulta y archivo.

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
