# Unidad 1 — Modelo entidad-relación y modelo relacional

Antes de crear una tabla hay que entender qué información necesita el negocio y cómo se conecta. Esta unidad recorre ese camino: de los datos sueltos a las reglas de negocio, y de las reglas a un diagrama entidad-relación.

## Tabla de Contenidos

1. [Datos, información y bases de datos](#1-datos-información-y-bases-de-datos)
2. [Sistema de información y SGBD](#2-sistema-de-información-y-sgbd)
3. [Modelos de base de datos](#3-modelos-de-base-de-datos)
4. [Reglas del modelo relacional](#4-reglas-del-modelo-relacional)
5. [Reglas de negocio](#5-reglas-de-negocio)
6. [Modelo conceptual, lógico y físico](#6-modelo-conceptual-lógico-y-físico)
7. [Entidades y atributos](#7-entidades-y-atributos)
8. [Identificadores únicos](#8-identificadores-únicos)
9. [Relaciones](#9-relaciones)
10. [Notaciones](#10-notaciones)
11. [Del enunciado al diagrama](#11-del-enunciado-al-diagrama)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Preguntas tipo examen resueltas](#13-preguntas-tipo-examen-resueltas)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Datos, información y bases de datos

| Concepto | Qué es | Ejemplo |
|---|---|---|
| **Dato** | Un hecho suelto, sin contexto | `38.5` |
| **Información** | Datos combinados o procesados que ayudan a decidir | «La temperatura del paciente subió a 38.5 °C en dos horas» |
| **Metadato** | Un dato que describe a otro dato | La columna se llama `temperatura`, es numérica y se mide en °C |

Una **base de datos** es un conjunto de datos estructurado y centralizado, guardado en una computadora. Permite consultar, agregar, modificar y borrar datos cuando se necesitan.

Guardar todo en una hoja de cálculo funciona al principio. Estos problemas aparecen al crecer:

| Problema de la tabla única | Cómo ayuda una base relacional |
|---|---|
| El mismo teléfono se escribe en cien filas | Se guarda una vez y las demás filas lo señalan |
| Se corrige en unas filas y en otras no | Hay un solo lugar que corregir |
| Alguien escribe «doce» donde va un número | Cada columna acepta solo su tipo de dato |
| Todos ven todo | Se dan permisos por tabla y por usuario |

## 2. Sistema de información y SGBD

| Término | Qué incluye |
|---|---|
| **Sistema** | Partes relacionadas que trabajan con un mismo fin |
| **Sistema de información** | Personas, procesos, programas y datos que reúnen, guardan y entregan información |
| **Base de datos** | Los datos y su estructura |
| **SGBD**, sistema gestor de bases de datos | El programa que administra la base: Oracle Database, MySQL, PostgreSQL |

```mermaid
flowchart LR
    U[Persona] --> A[Aplicación]
    A -->|SQL| G[SGBD]
    G --> B[(Base de datos)]
    B --> G
    G --> A
    A --> U
```

La aplicación nunca abre los archivos de la base directamente. Le pide los datos al SGBD, que revisa permisos, aplica las restricciones y atiende a varios usuarios a la vez.

## 3. Modelos de base de datos

Un modelo define cómo se organizan los datos y cómo se conectan.

| Modelo | Cómo organiza los datos | Ventaja | Límite |
|---|---|---|---|
| **Archivo plano** | Una sola tabla de texto, con campos separados por comas o tabuladores | Fácil de crear | Repite datos y se daña con facilidad |
| **Jerárquico** | Un árbol. Cada registro tiene un solo padre | Rápido si se recorre desde la raíz | No representa bien las relaciones de varios a varios |
| **De red** | Registros unidos por enlaces. Un registro puede tener varios padres | Más flexible que el árbol | Hay que conocer los enlaces para llegar a un dato |
| **Orientado a objetos** | Objetos con atributos y comportamiento | Se parece al programa que lo usa | Poco usado en sistemas administrativos |
| **Relacional** | Tablas unidas por valores en común | Se consulta con SQL, sin describir el recorrido | Requiere un buen diseño previo |

```mermaid
flowchart TB
    subgraph J[Jerárquico]
        J1[Escuela] --> J2[Grupo A]
        J1 --> J3[Grupo B]
        J2 --> J4[Alumno 1]
        J3 --> J5[Alumno 2]
    end
    subgraph N[Red]
        N1[Curso SQL] --> N3[Alumno 1]
        N2[Curso Java] --> N3
        N2 --> N4[Alumno 2]
    end
```

En el modelo de red, el alumno 1 depende de dos cursos. En el jerárquico habría que repetirlo.

## 4. Reglas del modelo relacional

El modelo relacional se basa en la teoría de conjuntos. Una **relación** es un conjunto de **tuplas**, y en la práctica se dibuja como una tabla.

| Término formal | Término común | Qué representa |
|---|---|---|
| Relación | Tabla | Un tipo de cosa: `alumnos` |
| Tupla | Fila o registro | Un caso concreto: una alumna |
| Atributo | Columna o campo | Una característica: `nombre` |
| Dominio | Tipo de dato y valores permitidos | Texto de hasta 40 caracteres |

Reglas que cumple toda tabla:

1. Su nombre es único en el esquema.
2. Cada columna tiene un nombre único dentro de la tabla.
3. Todos los valores de una columna son del mismo tipo.
4. Cada fila es distinta de las demás.
5. El orden de las filas y de las columnas no tiene significado.
6. Cada celda guarda un solo valor.

Las tablas se conectan con claves:

| Clave | Para qué sirve |
|---|---|
| **Primaria** (PK) | Identifica cada fila. No se repite ni queda vacía |
| **Foránea** (FK) | Guarda la clave primaria de otra tabla y así une las dos |
| **Única** (UK) | Impide repetir un valor que no es la clave primaria, como un correo |

## 5. Reglas de negocio

Una **regla de negocio** es una política o condición de la organización que la base debe respetar. Se escribe antes de diseñar, en frases cortas y verificables.

| Tipo | Qué describe | Ejemplo | Dónde se resuelve |
|---|---|---|---|
| **Estructural** | Qué datos existen y cómo se unen | Cada mascota pertenece a un cliente | En el diagrama |
| **De procedimiento** | Pasos, permisos o condiciones en el tiempo | Una cita se cancela con 24 horas de anticipación | En la aplicación o en un disparador |

Al leer un caso conviene separar cuatro cosas:

| Categoría | Pregunta que responde | Ejemplo en un gimnasio |
|---|---|---|
| **Regla** | ¿Cómo trabaja el negocio? | Cada socio elige un plan |
| **Restricción** | ¿Qué está prohibido o limitado? | Un socio no puede tener dos planes activos |
| **Problema** | ¿Qué duele hoy y motiva el proyecto? | Los pagos se registran en papel y se pierden |
| **Suposición** | ¿Qué se da por hecho sin que el texto lo confirme? | Los precios están en pesos mexicanos |

> Una suposición nunca aparece escrita en el caso. Si está escrita, es una regla, una restricción o un problema. Las suposiciones se anotan para confirmarlas con el cliente.

## 6. Modelo conceptual, lógico y físico

El diseño avanza en tres niveles. Cada uno agrega detalle al anterior.

| | Conceptual | Lógico | Físico |
|---|---|---|---|
| Pregunta | ¿Qué le importa al negocio? | ¿Qué datos hay y cómo se relacionan? | ¿Cómo se crea en este SGBD? |
| Entidades y relaciones | Sí | Sí | Tablas y claves foráneas |
| Atributos | No | Sí, con opcionalidad | Columnas con tipo de dato |
| Identificadores | No | Sí | Claves primarias y únicas |
| Depende del SGBD | No | No | Sí |

```mermaid
flowchart LR
    R[Reglas de negocio] --> C[Conceptual]
    C --> L[Lógico: diagrama ER]
    L --> F[Físico: tablas]
    F --> S[Script SQL]
```

## 7. Entidades y atributos

Una **entidad** es algo que el negocio necesita registrar: una persona, un objeto, un lugar o un hecho. Suele aparecer como sustantivo en el texto. Un caso concreto de la entidad es una **instancia**.

| Entidad | Instancias |
|---|---|
| `MASCOTA` | Luna, Rocky |
| `CITA` | La del 3 de mayo a las 10:00 |

Un **atributo** describe a la entidad. Se clasifica de varias maneras:

| Clasificación | Opciones | Ejemplo |
|---|---|---|
| Obligatorio | Obligatorio `*` u opcional `o` | `* nombre`, `o segundo apellido` |
| Estabilidad | Volátil o no volátil | `edad` cambia cada año; `fecha de nacimiento` no |
| Composición | Atómico o compuesto | `código postal` frente a `dirección` |
| Cantidad de valores | De un valor o de varios | `CURP` frente a `teléfonos` |

Consejos para elegir atributos:

- Guarda el dato estable y calcula el volátil. Con la fecha de nacimiento siempre se obtiene la edad correcta.
- Divide los compuestos si vas a buscar por una de sus partes, por ejemplo por ciudad.
- Un atributo con varios valores es la señal de que falta otra entidad.
- No repitas el nombre de la entidad: en `MASCOTA` basta `nombre`.

**¿Entidad o atributo?** Si necesita sus propios datos, es una entidad. `raza` puede ser un atributo; si además hay que guardar su tamaño y sus cuidados, `RAZA` pasa a ser una entidad.

## 8. Identificadores únicos

El **identificador único** (UID) distingue una instancia de todas las demás. Debe tener valor siempre, no repetirse y no cambiar con el tiempo.

| Tipo | Qué es | Ejemplo |
|---|---|---|
| **Simple** | Un solo atributo | `# matrícula` |
| **Compuesto** | Varios atributos juntos | `# edificio` y `# número` de un salón |
| **Artificial** | Lo genera el sistema porque no hay uno natural | `# id` de una cita |
| **Candidato** | Cualquiera que podría servir | `matrícula`, `correo` y `CURP` |
| **Primario** | El candidato que se eligió | `# matrícula` |
| **Secundario** | Los candidatos que no se eligieron | `(#) correo` |

El nombre de una persona no es un buen identificador: se repite. El correo tampoco conviene como primario, porque puede cambiar.

## 9. Relaciones

Una **relación** une dos entidades, o una entidad consigo misma. Se lee en los dos sentidos y en cada uno responde dos preguntas:

| Pregunta | Nombre | Respuestas |
|---|---|---|
| ¿Es obligatoria? | **Opcionalidad** | «debe» o «puede» |
| ¿Con cuántos? | **Cardinalidad** | «uno y solo uno» o «uno o varios» |

Plantilla para leerla:

> Cada **ENTIDAD A** *(debe / puede)* **verbo** *(uno y solo uno / uno o varios)* **ENTIDAD B**.

```mermaid
erDiagram
    CLIENTE ||--o{ MASCOTA : "tiene"
```

- Cada CLIENTE **puede** tener **una o varias** MASCOTAS.
- Cada MASCOTA **debe** pertenecer a **un y solo un** CLIENTE.

| Símbolo junto a la entidad | Significado |
|---|---|
| `\|\|` | Uno y solo uno |
| `o\|` | Cero o uno |
| `\|{` | Uno o varios |
| `o{` | Cero, uno o varios |

Tipos según la cardinalidad:

| Tipo | Ejemplo | Frecuencia |
|---|---|---|
| **1:1** | Un empleado tiene un gafete | Rara. Revisa si son la misma entidad |
| **1:M** | Un cliente tiene varias mascotas | La más común |
| **M:M** | Un alumno toma varios cursos y un curso tiene varios alumnos | Se divide en dos 1:M con una [entidad de intersección](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#2-resolver-relaciones-de-varios-a-varios) |

### Matriz de relaciones

Antes de dibujar, una matriz ayuda a no olvidar relaciones. Se escribe el verbo que va de la fila a la columna:

| | CLIENTE | MASCOTA | CITA |
|---|---|---|---|
| **CLIENTE** | | tiene | |
| **MASCOTA** | pertenece a | | asiste a |
| **CITA** | | es de | |

Si una celda tiene verbo, la celda opuesta también debe tenerlo. Una entidad con toda su fila vacía está aislada: falta una relación o sobra la entidad.

## 10. Notaciones

El mismo modelo se puede dibujar con distintos símbolos.

| Notación | Entidad | Relación |
|---|---|---|
| **Barker** | Rectángulo redondeado, con `#`, `*` y `o` antes de cada atributo | Línea continua si es obligatoria y punteada si es opcional. «Pata de gallo» en el lado de varios |
| **Ingeniería de la información** | Rectángulo con los atributos adentro | Pata de gallo, con un círculo para «cero» y una raya para «uno» |
| **Chen** | Rectángulo, con los atributos en óvalos | Rombo con el verbo, y `1`, `N` o `M` en las líneas |
| **Bachman** | Rectángulo | Flecha hacia el lado de varios |

Reglas de escritura en Barker:

- La entidad va en mayúsculas y en singular: `CLIENTE`.
- El atributo va en minúsculas y en singular.
- Cada extremo de la relación lleva su verbo.

## 11. Del enunciado al diagrama

**Caso.** Una veterinaria atiende a las mascotas de sus clientes. De cada cliente guarda nombre, teléfono y, si lo tiene, correo. Un cliente puede tener varias mascotas, y de cada una se registra nombre, especie y fecha de nacimiento. Las mascotas asisten a citas. Cada cita tiene fecha, motivo y un veterinario responsable, del que se conoce nombre y cédula.

1. **Subraya los sustantivos** que necesitan datos propios: cliente, mascota, cita y veterinario.
2. **Asigna los atributos** a cada uno y marca los opcionales. El correo es opcional.
3. **Elige el identificador.** La cédula identifica al veterinario. Los demás usan un `id` artificial.
4. **Escribe las relaciones** en los dos sentidos:
   - Cada cliente puede tener una o varias mascotas. Cada mascota debe ser de un cliente.
   - Cada mascota puede asistir a una o varias citas. Cada cita debe ser de una mascota.
   - Cada veterinario puede atender una o varias citas. Cada cita debe tener un veterinario.
5. **Dibuja el diagrama** y vuelve a leer el caso para comprobar que nada falta.

```mermaid
erDiagram
    CLIENTE ||--o{ MASCOTA : "tiene"
    MASCOTA ||--o{ CITA : "asiste a"
    VETERINARIO ||--o{ CITA : "atiende"
    CLIENTE {
        int id PK
        string nombre
        string telefono
        string correo "opcional"
    }
    MASCOTA {
        int id PK
        string nombre
        string especie
        date fecha_nacimiento
    }
    CITA {
        int id PK
        date fecha
        string motivo
    }
    VETERINARIO {
        string cedula PK
        string nombre
    }
```

El cliente no se une a la cita. Se llega a él por la mascota, y agregar esa línea repetiría un dato que ya se conoce.

## 12. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre dato e información?</summary>

El dato es un hecho suelto. La información aparece cuando los datos se combinan o se interpretan y sirven para decidir.

</details>

<details>
<summary>¿Es lo mismo una base de datos que un SGBD?</summary>

No. La base son los datos y su estructura. El SGBD es el programa que la administra, como Oracle o MySQL.

</details>

<details>
<summary>¿Qué limita al modelo jerárquico y el de red sí permite?</summary>

Que un registro tenga más de un padre.

</details>

<details>
<summary>¿Qué diferencia hay entre opcionalidad y cardinalidad?</summary>

La opcionalidad dice si la relación es obligatoria. La cardinalidad dice con cuántas instancias se relaciona.

</details>

<details>
<summary>¿Por qué se guarda la fecha de nacimiento en lugar de la edad?</summary>

Porque la edad es volátil: habría que actualizarla cada año en todas las filas. Con la fecha se calcula siempre bien.

</details>

<details>
<summary>¿Qué agrega el modelo lógico al conceptual?</summary>

Los atributos, los identificadores y la opcionalidad y cardinalidad de cada relación.

</details>

## 13. Preguntas tipo examen resueltas

**1.** Un taller guarda en `CLIENTE` los atributos `auto1`, `auto2` y `auto3`. ¿Qué está mal?

- a) Falta un identificador
- b) Un atributo con varios valores se repartió en columnas
- c) Los nombres deben ir en mayúsculas
- d) Nada, si nadie tiene más de tres autos

<details>
<summary>Ver respuesta</summary>

**b)** El auto necesita su propia entidad, `AUTO`, con una relación 1:M desde `CLIENTE`. Con tres columnas, el cuarto auto no cabe, y buscar un auto obliga a revisar las tres.

</details>

**2.** ¿Cómo se lee `AUTOR ||--o{ LIBRO`?

<details>
<summary>Ver respuesta</summary>

- Cada AUTOR **puede** tener **cero, uno o varios** LIBROS.
- Cada LIBRO **debe** tener **uno y solo un** AUTOR.

El símbolo se lee en el extremo contrario: `o{` está junto a LIBRO y dice cuántos libros tiene un autor. Si un libro pudiera tener varios autores, la relación sería M:M.

</details>

**3.** Clasifica las frases de este caso: «Un cine vende boletos en línea. Las filas en taquilla superan los 30 minutos. Cada boleto es para una función y un asiento. No se puede vender dos veces el mismo asiento en la misma función».

<details>
<summary>Ver respuesta</summary>

| Frase | Categoría |
|---|---|
| Cada boleto es para una función y un asiento | Regla de negocio |
| No se puede vender dos veces el mismo asiento en la misma función | Restricción |
| Las filas superan los 30 minutos | Problema |
| Todas las salas tienen asientos numerados | Suposición: el caso no lo dice y hay que confirmarlo |

</details>

**4.** En `SALON`, el número se repite entre edificios. ¿Cuál es un buen identificador?

- a) `número`
- b) `edificio`
- c) `edificio` y `número`
- d) `capacidad`

<details>
<summary>Ver respuesta</summary>

**c)** Es un identificador compuesto. Por separado, cada uno se repite; juntos no.

</details>

**5.** Un hospital registra pacientes y médicos. Un paciente puede ser atendido por varios médicos, y un médico atiende a varios pacientes. De cada atención se guarda la fecha y el diagnóstico. Dibuja el modelo.

<details>
<summary>Ver respuesta</summary>

La relación es M:M y tiene datos propios. Por eso aparece una tercera entidad, `ATENCION`:

```mermaid
erDiagram
    PACIENTE ||--o{ ATENCION : "recibe"
    MEDICO ||--o{ ATENCION : "realiza"
    ATENCION {
        int id PK
        date fecha
        string diagnostico
    }
```

La fecha no puede ir en `PACIENTE`, porque un paciente tiene varias atenciones. Tampoco en `MEDICO`, por la misma razón.

</details>

## 14. Para profundizar

- [Introducción a Oracle Database](https://docs.oracle.com/en/database/oracle/oracle-database/19/cncpt/introduction-to-oracle-database.html), documentación oficial
- [Tablas y clústeres de tablas](https://docs.oracle.com/en/database/oracle/oracle-database/19/cncpt/tables-and-table-clusters.html)
- [Diagramas entidad-relación en MySQL Workbench](https://dev.mysql.com/doc/workbench/en/wb-relationship-tools.html)
- [Unidad 2: normalización](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
