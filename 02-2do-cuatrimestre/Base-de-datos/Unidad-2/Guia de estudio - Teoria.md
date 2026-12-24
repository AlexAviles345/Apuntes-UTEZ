# Unidad 2 — Normalización y paso al modelo físico

Un primer diagrama casi siempre repite datos o mezcla cosas distintas en la misma entidad. Esta unidad muestra cómo refinarlo, cómo comprobarlo con las formas normales y cómo convertirlo en tablas.

## Tabla de Contenidos

1. [Relaciones que identifican](#1-relaciones-que-identifican)
2. [Resolver relaciones de varios a varios](#2-resolver-relaciones-de-varios-a-varios)
3. [Supertipos y subtipos](#3-supertipos-y-subtipos)
4. [Relaciones especiales](#4-relaciones-especiales)
5. [Datos que cambian con el tiempo](#5-datos-que-cambian-con-el-tiempo)
6. [Por qué normalizar](#6-por-qué-normalizar)
7. [Dependencias funcionales](#7-dependencias-funcionales)
8. [Primera forma normal](#8-primera-forma-normal)
9. [Segunda forma normal](#9-segunda-forma-normal)
10. [Tercera forma normal](#10-tercera-forma-normal)
11. [Del modelo lógico al físico](#11-del-modelo-lógico-al-físico)
12. [Convertir relaciones en claves foráneas](#12-convertir-relaciones-en-claves-foráneas)
13. [Herramientas para dibujar el modelo](#13-herramientas-para-dibujar-el-modelo)
14. [Preguntas de repaso](#14-preguntas-de-repaso)
15. [Preguntas tipo examen resueltas](#15-preguntas-tipo-examen-resueltas)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Relaciones que identifican

A veces una entidad no se identifica sola: necesita el identificador de otra. Un asiento «12» existe en todas las salas, así que solo es único junto con su sala.

| | Relación que identifica | Relación normal |
|---|---|---|
| El UID de la otra entidad | Forma parte del propio | Es un dato más |
| En notación Barker | Raya transversal sobre la línea | Sin raya |
| En MySQL Workbench | Línea continua | Línea punteada |
| En la tabla | La clave foránea está dentro de la primaria | La clave foránea queda fuera |
| Obligatoriedad | Siempre obligatoria | Obligatoria u opcional |

```mermaid
erDiagram
    SALA ||--o{ ASIENTO : "contiene"
    SALA {
        int id PK
        string nombre
    }
    ASIENTO {
        int sala_id PK, FK
        int numero PK
    }
```

Si la entidad ya tiene un `id` propio y único, la relación no necesita identificar. Agregar la raya haría la clave más larga sin ganar nada.

## 2. Resolver relaciones de varios a varios

Una tabla relacional no puede guardar una relación M:M directamente. Se resuelve con una **entidad de intersección** entre las dos.

**Antes:** un alumno toma varios cursos y un curso tiene varios alumnos. ¿Dónde se guarda la calificación? No es solo del alumno ni solo del curso.

**Después:**

```mermaid
erDiagram
    ALUMNO ||--o{ INSCRIPCION : "realiza"
    CURSO ||--o{ INSCRIPCION : "recibe"
    INSCRIPCION {
        int alumno_id PK, FK
        int curso_id PK, FK
        date fecha
        decimal calificacion
    }
```

Características de la entidad de intersección:

- Queda en el lado de «varios» de las dos relaciones, y ambas son obligatorias.
- Su identificador suele ser la combinación de los dos UID. Si la pareja se puede repetir, por ejemplo al recursar una materia, se agrega la fecha o un `id` artificial.
- Guarda los atributos que describen a la pareja: cantidad, fecha, calificación.

## 3. Supertipos y subtipos

Cuando varias entidades comparten atributos, lo común va en un **supertipo** y lo particular en sus **subtipos**.

| Supertipo `EMPLEADO` | Subtipo `TIEMPO COMPLETO` | Subtipo `POR HORAS` |
|---|---|---|
| `# id`, `* nombre`, `* correo` | `* salario`, `* seguro` | `* tarifa por hora` |

Dos reglas permiten comprobarlos:

- **Exhaustivos:** toda instancia pertenece a algún subtipo. Por eso se suele agregar `OTRO`.
- **Excluyentes:** ninguna instancia pertenece a dos.

Un subtipo sin atributos ni relaciones propias no hace falta. En ese caso basta un atributo `categoría`.

## 4. Relaciones especiales

| Relación | Qué representa | Ejemplo |
|---|---|---|
| **Recursiva** | Una entidad se une consigo misma | Un empleado supervisa a otros empleados |
| **Jerárquica** | Una cadena de relaciones 1:M | Edificio, piso, salón |
| **De arco** | Exactamente una de varias relaciones es válida | Una membresía es de un alumno **o** de un docente |
| **No transferible** | No se puede cambiar una vez creada | Un pedido no pasa a otro cliente |

```mermaid
erDiagram
    EMPLEADO |o--o{ EMPLEADO : "supervisa a"
```

La relación recursiva es opcional en los dos lados: quien dirige la empresa no tiene supervisor, y muchos empleados no supervisan a nadie.

## 5. Datos que cambian con el tiempo

Si `PRODUCTO` guarda un solo `precio`, al actualizarlo se pierde el anterior. Para conservar la historia se crea una entidad con fechas.

```mermaid
erDiagram
    PRODUCTO ||--|{ HISTORIAL_PRECIO : "ha costado"
    HISTORIAL_PRECIO {
        int producto_id PK, FK
        date fecha_inicio PK
        decimal precio
        date fecha_fin "opcional"
    }
```

| producto_id | fecha_inicio | precio | fecha_fin |
|---|---|---|---|
| 7 | 2024-01-10 | 120.00 | 2024-03-31 |
| 7 | 2024-04-01 | 135.00 | *(vacía)* |

- `fecha_fin` es **opcional**: vacía significa «vigente». Si fuera obligatoria, no se podría registrar el precio actual.
- `fecha_inicio` forma parte del identificador, porque el mismo producto aparece varias veces.
- Para saber el precio de un día se busca el rango que lo contiene, no una fecha de inicio igual a ese día.

Preguntas que indican si hace falta historia: ¿el valor cambia? ¿A alguien le importa el valor anterior? ¿Hay que saber quién lo cambió?

## 6. Por qué normalizar

**Normalizar** es repartir los atributos en tablas para que cada dato se guarde una sola vez. Esta tabla de préstamos de una biblioteca no está normalizada:

| lector | telefono | libro | titulo | editorial | ciudad_editorial | devolucion |
|---|---|---|---|---|---|---|
| Ana Ruiz | 555-0101, 555-0102 | 10 | Redes | Norte | Puebla | 15/04 |
| Ana Ruiz | 555-0101, 555-0102 | 11 | SQL | Norte | Puebla | 17/04 |
| Luis Mora | 555-0103 | 10 | Redes | Norte | Puebla | 20/04 |

Provoca tres **anomalías**:

| Anomalía | Qué pasa |
|---|---|
| **De inserción** | No se puede registrar un libro nuevo hasta que alguien lo pida |
| **De actualización** | Si la editorial cambia de ciudad, hay que corregir tres filas. Si se olvida una, la base se contradice |
| **De borrado** | Al borrar los préstamos de Ana se pierde el libro 11 |

## 7. Dependencias funcionales

Un atributo B **depende** de A cuando, al conocer A, solo hay un valor posible de B. Se escribe `A → B`.

| Dependencia | Lectura |
|---|---|
| `libro → titulo` | Cada número de libro tiene un solo título |
| `editorial → ciudad` | Cada editorial está en una ciudad |
| `(lector, libro) → devolucion` | La fecha depende de la pareja |

| Tipo | Cómo es | La prohíbe |
|---|---|---|
| **Completa** | Depende de toda la clave | Ninguna, es lo que se busca |
| **Parcial** | Depende de una parte de una clave compuesta | 2FN |
| **Transitiva** | Depende de otro atributo que no es clave | 3FN |

Las formas normales se resumen en una frase: cada atributo depende **de la clave** (1FN), **de toda la clave** (2FN) y **de nada más que la clave** (3FN).

## 8. Primera forma normal

> Una tabla está en 1FN si tiene clave primaria y cada celda guarda un solo valor, sin grupos que se repiten.

Antes de empezar conviene pasar a la **forma no normalizada (UNF)** con tres pasos: reunir los datos en una lista, quitar los calculados, como un total, y asignar un identificador.

Problemas de la tabla de préstamos: `telefono` tiene dos valores en una celda y no hay identificador del lector.

**Solución:** los teléfonos pasan a su propia tabla.

**LECTOR_TELEFONO** — clave (`lector_id`, `telefono`)

| lector_id | telefono |
|---|---|
| 1 | 555-0101 |
| 1 | 555-0102 |
| 2 | 555-0103 |

**PRESTAMO** — clave (`lector_id`, `libro_id`)

| lector_id | libro_id | nombre | titulo | editorial | ciudad_editorial | devolucion |
|---|---|---|---|---|---|---|
| 1 | 10 | Ana Ruiz | Redes | Norte | Puebla | 15/04 |
| 1 | 11 | Ana Ruiz | SQL | Norte | Puebla | 17/04 |
| 2 | 10 | Luis Mora | Redes | Norte | Puebla | 20/04 |

Dos errores comunes:

- Crear `telefono1` y `telefono2`. Sigue siendo un grupo repetido, ahora en columnas.
- Creer que 1FN prohíbe que un valor aparezca en varias filas. Lo que prohíbe es tener varios valores en una celda.

## 9. Segunda forma normal

> Una tabla está en 2FN si está en 1FN y ningún atributo depende solo de una parte de la clave.

La clave de `PRESTAMO` es (`lector_id`, `libro_id`):

| Atributo | Depende de | ¿Cumple? |
|---|---|---|
| `nombre` | `lector_id` | No, dependencia parcial |
| `titulo`, `editorial`, `ciudad_editorial` | `libro_id` | No, dependencia parcial |
| `devolucion` | Los dos | Sí |

**Solución:** cada parte de la clave se lleva sus atributos.

- LECTOR(<ins>id</ins>, nombre)
- LIBRO(<ins>id</ins>, titulo, editorial, ciudad_editorial)
- PRESTAMO(<ins>lector_id</ins>, <ins>libro_id</ins>, devolucion)

Si la clave primaria tiene una sola columna, no hay partes. La tabla que ya está en 1FN también cumple 2FN.

## 10. Tercera forma normal

> Una tabla está en 3FN si está en 2FN y ningún atributo depende de otro que no sea clave.

En `LIBRO` hay una cadena: `id → editorial → ciudad_editorial`. La ciudad depende de la editorial, no del libro.

**Solución:** la editorial pasa a su propia tabla, y el libro guarda su clave.

```mermaid
erDiagram
    LECTOR ||--o{ LECTOR_TELEFONO : "tiene"
    LECTOR ||--o{ PRESTAMO : "solicita"
    LIBRO ||--o{ PRESTAMO : "se presta en"
    EDITORIAL ||--o{ LIBRO : "publica"
    LECTOR {
        int id PK
        string nombre
    }
    LECTOR_TELEFONO {
        int lector_id PK, FK
        string telefono PK
    }
    LIBRO {
        int id PK
        string titulo
        int editorial_id FK
    }
    EDITORIAL {
        int id PK
        string nombre
        string ciudad
    }
    PRESTAMO {
        int lector_id PK, FK
        int libro_id PK, FK
        date devolucion
    }
```

La clave foránea queda en `LIBRO`, el lado de «varios»: cada libro tiene una editorial y cada editorial publica muchos libros. Ponerla al revés es un error frecuente.

**Comprobación final.** Las tres anomalías desaparecen: se puede registrar un libro sin prestarlo, la ciudad se corrige en una fila y borrar un préstamo no borra el libro.

Queda una limitación: con esa clave, el mismo lector no puede pedir dos veces el mismo libro. Si el negocio lo permite, se agrega `fecha_prestamo` a la clave.

## 11. Del modelo lógico al físico

| Modelo lógico | Modelo físico |
|---|---|
| Entidad, en singular | Tabla, en plural: `ALUMNO` pasa a `alumnos` |
| Instancia | Fila |
| Atributo | Columna. Los espacios se cambian por `_` |
| UID primario | Clave primaria, `pk` |
| UID secundario | Clave única, `uk` |
| Relación | Clave foránea, `fk` |
| Obligatorio `*` | `NOT NULL` |

Una **tabla de diseño** documenta cada columna antes de escribir el SQL:

**ALUMNOS (ALO)**

| Tipo de clave | Opcionalidad | Columna |
|---|---|---|
| pk | * | id |
| uk | * | correo |
| | * | nombre |
| | o | telefono |
| fk | * | carrera_id |

### Abreviaturas

Las tablas suelen tener un nombre corto de tres letras para nombrar restricciones, como `alo_pk`.

| Nombre de la entidad | Regla | Ejemplo |
|---|---|---|
| Varias palabras | Primera letra de la primera palabra, primera de la segunda y última de la última | `PRIVATE HOME`: **PHE** |
| Una palabra de varias sílabas | Primera letra de la primera sílaba, primera de la segunda y última de la palabra | `EMPLOYEE`: **EPE** |
| Una sílaba | Primera, segunda y última letra | `FLIGHT`: **FLT** |

### Nombres válidos en Oracle

- Empiezan con una letra.
- Usan letras, números, `$`, `#` y `_`, sin espacios.
- Miden hasta 30 caracteres en versiones anteriores a la 12.2, y hasta 128 bytes después.
- No son palabras reservadas, como `ORDER`, `DATE` o `SIZE`. Por eso una tabla de pedidos se llama `orders`.

Entre comillas dobles se acepta casi cualquier nombre, pero después hay que escribirlo siempre igual y con comillas. Es mejor evitarlo.

## 12. Convertir relaciones en claves foráneas

| Relación | Dónde va la clave foránea |
|---|---|
| **1:M** | En la tabla del lado «varios» |
| **1:M que identifica** | En el lado «varios» y dentro de la clave primaria |
| **1:1** | En el lado obligatorio, con `UNIQUE` |
| **M:M** | En la tabla de intersección, una por cada entidad |
| **Recursiva** | En la misma tabla |
| **Arco** | Una columna opcional por relación y un `CHECK` que exige exactamente una |

`NOT NULL` en la clave foránea significa que la relación es obligatoria. Sin él, es opcional.

```sql
CREATE TABLE empleados (
    id            NUMBER(5) CONSTRAINT epo_pk PRIMARY KEY,
    nombre        VARCHAR2(40) NOT NULL,
    supervisor_id NUMBER(5) CONSTRAINT epo_epo_fk REFERENCES empleados (id)
);

CREATE TABLE gafetes (
    folio       NUMBER(6) CONSTRAINT gfe_pk PRIMARY KEY,
    empleado_id NUMBER(5) NOT NULL
        CONSTRAINT gfe_epo_uk UNIQUE
        CONSTRAINT gfe_epo_fk REFERENCES empleados (id)
);
```

`supervisor_id` es recursiva y opcional. En `gafetes`, `UNIQUE` convierte la relación 1:M en 1:1, porque un empleado no puede aparecer dos veces.

### Subtipos

| Opción | Cómo queda | Cuándo conviene |
|---|---|---|
| **Una tabla** | Todas las columnas juntas y una columna `tipo` | Los subtipos tienen pocos atributos propios |
| **Una tabla por subtipo** | Cada una repite las columnas comunes | Casi nunca se consultan juntos |
| **Una tabla por entidad** | El supertipo y sus subtipos, unidos 1:1 | Los subtipos tienen muchos atributos o relaciones propias |

Con una sola tabla, un `CHECK` evita combinaciones sin sentido:

```sql
CREATE TABLE docentes (
    id      NUMBER(5) CONSTRAINT dce_pk PRIMARY KEY,
    nombre  VARCHAR2(40) NOT NULL,
    tipo    CHAR(1) NOT NULL,
    salario NUMBER(8,2),
    tarifa  NUMBER(6,2),
    CONSTRAINT dce_tipo_ck CHECK (
        (tipo = 'C' AND salario IS NOT NULL AND tarifa IS NULL)
        OR (tipo = 'H' AND tarifa IS NOT NULL AND salario IS NULL)
    )
);
```

## 13. Herramientas para dibujar el modelo

| Herramienta | Notación | Qué genera |
|---|---|---|
| **Oracle SQL Developer Data Modeler** | Barker, Bachman o ingeniería de la información | Pasa del modelo lógico al relacional y genera el DDL de Oracle |
| **MySQL Workbench** | Pata de gallo | Genera el script de MySQL y también lee una base existente |
| **Mermaid** | Pata de gallo | Diagrama escrito como texto, útil en un README |

Flujo de trabajo en Data Modeler:

1. Crear el modelo **lógico**: entidades, atributos con su tipo y relaciones.
2. Marcar en cada atributo si es UID primario u obligatorio.
3. Definir en cada relación el origen, el destino, la opcionalidad y si es transferible.
4. Usar la ingeniería directa (*Engineer to Relational Model*) para obtener el modelo relacional.
5. Generar el DDL y revisarlo antes de ejecutarlo.

La herramienta dibuja y convierte, pero no decide. Un diagrama mal pensado produce tablas mal pensadas.

## 14. Preguntas de repaso

<details>
<summary>¿Qué es una dependencia parcial y cuándo puede existir?</summary>

Es cuando un atributo depende solo de una parte de la clave. Solo existe si la clave primaria es compuesta.

</details>

<details>
<summary>¿Qué atributos van en la entidad de intersección?</summary>

Los que describen a la pareja y no a una sola de las entidades, como la cantidad de un producto en un pedido.

</details>

<details>
<summary>¿Dónde va la clave foránea en una relación 1:M?</summary>

En la tabla del lado «varios».

</details>

<details>
<summary>¿Por qué fecha_fin debe ser opcional en un historial?</summary>

Porque el registro vigente todavía no termina. Vacía significa que sigue activo.

</details>

<details>
<summary>¿Repetir la clave foránea en varias filas es redundancia?</summary>

No. Es la forma de conectar las filas. La redundancia que se evita es repetir los datos que esa clave ya identifica.

</details>

## 15. Preguntas tipo examen resueltas

**1.** DETALLE(<ins>pedido_id</ins>, <ins>producto_id</ins>, cantidad, nombre_producto). ¿Qué forma normal incumple?

- a) 1FN
- b) 2FN
- c) 3FN
- d) Ninguna

<details>
<summary>Ver respuesta</summary>

**b)** `nombre_producto` depende solo de `producto_id`, que es una parte de la clave. Debe estar en `PRODUCTO`.

</details>

**2.** EMPLEADO(<ins>id</ins>, nombre, puesto, salario_base), donde el salario base lo define el puesto. ¿Qué forma normal incumple?

<details>
<summary>Ver respuesta</summary>

**3FN.** Hay una dependencia transitiva: `id → puesto → salario_base`. Se crea PUESTO(<ins>id</ins>, nombre, salario_base), y `EMPLEADO` guarda `puesto_id`. No incumple 2FN porque la clave es simple.

</details>

**3.** Normaliza hasta 3FN: `FACTURA(folio, fecha, rfc_cliente, nombre_cliente, productos, total)`, donde `productos` contiene varias claves, nombres, cantidades y precios.

<details>
<summary>Ver respuesta</summary>

1. **UNF:** se quita `total`, porque se calcula. El identificador es `folio`.
2. **1FN:** los productos pasan a otra tabla.
   - FACTURA(<ins>folio</ins>, fecha, rfc_cliente, nombre_cliente)
   - DETALLE(<ins>folio</ins>, <ins>clave_producto</ins>, nombre_producto, cantidad, precio_venta)
3. **2FN:** `nombre_producto` depende solo de `clave_producto`.
   - PRODUCTO(<ins>clave</ins>, nombre, precio_actual)
   - DETALLE(<ins>folio</ins>, <ins>clave_producto</ins>, cantidad, precio_venta)
4. **3FN:** `folio → rfc_cliente → nombre_cliente` es transitiva.
   - CLIENTE(<ins>rfc</ins>, nombre)
   - FACTURA(<ins>folio</ins>, fecha, rfc_cliente)

`precio_venta` se queda en `DETALLE`. No es redundante: guarda el precio cobrado ese día, aunque después cambie el precio actual.

</details>

**4.** Un pago puede ser de una factura o de una suscripción, pero nunca de las dos. ¿Qué relación es y cómo se protege en la tabla?

<details>
<summary>Ver respuesta</summary>

Es una relación de **arco**. La tabla tiene dos claves foráneas opcionales y una restricción:

```sql
CREATE TABLE pagos (
    id             NUMBER(6) CONSTRAINT pgo_pk PRIMARY KEY,
    factura_id     NUMBER(6),
    suscripcion_id NUMBER(6),
    CONSTRAINT pgo_arco_ck CHECK (
        (factura_id IS NOT NULL AND suscripcion_id IS NULL)
        OR (factura_id IS NULL AND suscripcion_id IS NOT NULL)
    )
);
```

</details>

## 16. Para profundizar

- [Conceptos básicos de normalización](https://learn.microsoft.com/es-es/office/troubleshoot/access/database-normalization-description), Microsoft
- [Integridad de los datos](https://docs.oracle.com/en/database/oracle/oracle-database/19/cncpt/data-integrity.html), documentación de Oracle
- [Reglas para nombrar objetos](https://docs.oracle.com/en/database/oracle/oracle-database/19/sqlrf/Database-Object-Names-and-Qualifiers.html)
- [Oracle SQL Developer Data Modeler](https://docs.oracle.com/en/database/oracle/sql-developer-data-modeler/index.html)
- [Unidad 1: modelo entidad-relación](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [Unidad 3: SQL](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)
