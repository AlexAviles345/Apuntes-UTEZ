# Calidad de datos

Cómo saber si los datos de una base sirven, cómo encontrar los que están mal, cómo corregirlos sin empeorarlos y cómo evitar que vuelva a pasar.

## Tabla de Contenidos

1. [Qué es la calidad de datos](#1-qué-es-la-calidad-de-datos)
2. [Criterios de calidad](#2-criterios-de-calidad)
3. [Aseguramiento de la calidad](#3-aseguramiento-de-la-calidad)
4. [Técnicas y pruebas](#4-técnicas-y-pruebas)
5. [Encontrar errores con SQL](#5-encontrar-errores-con-sql)
6. [Corregir sin perder información](#6-corregir-sin-perder-información)
7. [Evitar que los errores regresen](#7-evitar-que-los-errores-regresen)
8. [Informe de auditoría](#8-informe-de-auditoría)
9. [Glosario](#9-glosario)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Para profundizar](#11-para-profundizar)

---

## 1. Qué es la calidad de datos

Es el grado en que los datos **sirven para lo que se van a usar**. No hay datos buenos en general: un teléfono sin lada puede bastar para una libreta personal y ser inútil para un sistema de mensajes.

| Datos malos | Consecuencia |
|---|---|
| Un cliente registrado tres veces | Se le envía tres veces la misma publicidad y se cuenta como tres clientes |
| Una venta con monto negativo | El total del mes sale mal |
| Una alergia sin capturar | Riesgo para la salud del paciente |
| «Vemtas» y «Ventas» como departamentos | Los informes separan lo que es lo mismo |

Los errores cuestan más cuanto más tarde se encuentran. Rechazar un dato al capturarlo cuesta segundos; corregirlo en miles de registros puede costar semanas.

---

## 2. Criterios de calidad

| Criterio | Pregunta | Ejemplo de falla |
|---|---|---|
| **Exactitud** | ¿Corresponde a la realidad? | «Mexcio» en lugar de «México» |
| **Integridad** | ¿Está completo? | Un empleado sin puesto |
| **Consistencia** | ¿Se contradice con otro dato? | La fecha de baja es anterior a la de alta |
| **Validez** | ¿Cumple el formato y las reglas? | Un correo sin dominio |
| **Unicidad** | ¿Está una sola vez? | «Juan Perez» y «Juaan Perez» |
| **Actualización** | ¿Sigue vigente? | Un domicilio de hace diez años |
| **Confiabilidad** | ¿La fuente es de confianza? | Una descripción médica sin revisar |
| **Disponibilidad** | ¿Se puede consultar cuando se necesita? | El servidor está apagado |
| **Accesibilidad** | ¿Puede verlo quien debe, sin barreras? | Está en un formato que nadie puede abrir |
| **Pertinencia** | ¿Hace falta para el objetivo? | Pedir el estado civil para vender un libro |
| **Utilidad** | ¿Ayuda a decidir algo? | Un campo que nadie consulta |
| **Usabilidad** | ¿Se entiende y se puede manejar? | Una columna llamada `c3` |

Un mismo error puede fallar en varios criterios. Un correo con espacios no es válido y tampoco se puede usar.

> **«Integridad» tiene dos significados.** En calidad de datos suele querer decir que está completo. En bases de datos, la *integridad referencial* significa que cada llave foránea apunta a un registro que existe.

---

## 3. Aseguramiento de la calidad

Son los controles que mantienen los datos correctos **durante toda su vida**, no una limpieza que se hace una vez.

```mermaid
flowchart LR
    A["Definir reglas"] --> B["Medir"] --> C["Encontrar la causa"] --> D["Corregir"] --> E["Prevenir"] --> F["Vigilar"] --> B
```

| Paso | Qué se hace |
|---|---|
| **Definir** | Acordar las reglas con quien usa los datos: formatos, rangos y campos obligatorios |
| **Medir** | Contar cuántos registros no cumplen |
| **Encontrar la causa** | ¿Por qué entró mal? ¿El formulario lo permite? |
| **Corregir** | Arreglar lo que hay |
| **Prevenir** | Poner restricciones |
| **Vigilar** | Volver a medir cada cierto tiempo |

Corregir sin prevenir solo da tiempo hasta el siguiente error.

---

## 4. Técnicas y pruebas

| Técnica | En qué consiste |
|---|---|
| **Auditoría** | Revisión ordenada de todas las tablas, con reglas escritas |
| **Validación cruzada** | Comparar con otra fuente: el sistema de nómina, un catálogo oficial |
| **Reglas automáticas** | Restricciones, disparadores y validación en el formulario |
| **Normalización** | Guardar cada dato en un solo lugar |

| Prueba | Qué busca |
|---|---|
| **De integridad** | Campos importantes vacíos y llaves que no apuntan a nada |
| **De duplicidad** | Registros repetidos, iguales o casi iguales |
| **De consistencia** | Datos que se contradicen |
| **De validez** | Formatos y rangos que no se cumplen |

La normalización y sus formas normales se explican en [Base de datos, Unidad 2](../../../02-2do-cuatrimestre/Base-de-datos/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

---

## 5. Encontrar errores con SQL

**Datos que faltan.** Busca también el texto vacío y la palabra «NULL», que no son lo mismo que `NULL`:

```sql
SELECT * FROM empleados
WHERE puesto IS NULL OR TRIM(puesto) = '' OR puesto = 'NULL';
```

**Repetidos exactos:**

```sql
SELECT id_empleado, monto, fecha, COUNT(*) AS veces
FROM ventas
GROUP BY id_empleado, monto, fecha
HAVING COUNT(*) > 1;
```

**Repetidos parecidos.** `SOUNDEX` agrupa palabras que suenan igual. Está pensado para inglés, así que solo sirve como pista:

```sql
SELECT a.id_empleado, a.nombre, b.id_empleado, b.nombre
FROM empleados a
JOIN empleados b ON a.id_empleado < b.id_empleado
WHERE a.correo = b.correo OR SOUNDEX(a.nombre) = SOUNDEX(b.nombre);
```

**Valores distintos de una columna.** Es la forma más rápida de ver errores de escritura:

```sql
SELECT nacionalidad, COUNT(*) FROM medicos GROUP BY nacionalidad ORDER BY 2;
```

**Formato:**

```sql
SELECT * FROM empleados
WHERE correo NOT REGEXP '^[a-z0-9.]+@empresa\\.example$';
```

**Rango según otra tabla:**

```sql
SELECT e.nombre, e.salario, p.salario_min, p.salario_max
FROM empleados e JOIN puestos p USING (id_puesto)
WHERE e.salario NOT BETWEEN p.salario_min AND p.salario_max;
```

**Llaves sin pareja:**

```sql
SELECT v.* FROM ventas v
LEFT JOIN empleados e USING (id_empleado)
WHERE e.id_empleado IS NULL;
```

---

## 6. Corregir sin perder información

1. **Respalda** la base completa.
2. **Consulta antes de cambiar.** Escribe el `SELECT` con el mismo `WHERE` y revisa cuántas filas toca.
3. **Usa una transacción** y comprueba antes de confirmar.
4. **Anota** el valor anterior, el nuevo y el motivo.

```sql
START TRANSACTION;

UPDATE medicos
SET nacionalidad = CASE nacionalidad
    WHEN 'Mexcio'          THEN 'México'
    WHEN 'Estados Unidoss' THEN 'Estados Unidos'
    WHEN 'Colmbia'         THEN 'Colombia'
    ELSE nacionalidad
END;

SELECT nacionalidad, COUNT(*) FROM medicos GROUP BY nacionalidad;

COMMIT;      -- o ROLLBACK si algo no cuadra
```

`CREATE`, `ALTER` y `DROP` **confirman la transacción de inmediato** en MySQL. No se pueden deshacer con `ROLLBACK`.

### Corregir no es adivinar

| Situación | Qué no hacer | Qué hacer |
|---|---|---|
| No se conoce el salario | Poner 0 | Dejar `NULL` y pedir el dato |
| Una venta es negativa | Hacerla positiva sin preguntar | Puede ser una devolución. Consultar a ventas |
| El salario está fuera de rango | Ponerle el límite | Avisar a recursos humanos. Quizá el puesto está mal |
| Una venta sin monto | Borrarla | Buscar el recibo |

`0` y `NULL` son distintos: `0` afirma que la persona gana cero, y además baja el promedio. `AVG` ignora los `NULL`.

### Unir duplicados

1. Comparar **todas** las columnas y decidir cuál registro se conserva.
2. Copiar a ese registro lo que solo tiene el otro.
3. Cambiar las llaves foráneas que apuntan al que se va a borrar.
4. Borrarlo.
5. Revisar si las tablas relacionadas también quedaron con repetidos.

### Pasar un texto a un catálogo

```sql
CREATE TABLE nacionalidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

INSERT INTO nacionalidades (nombre)
SELECT DISTINCT nacionalidad FROM medicos WHERE nacionalidad IS NOT NULL;

ALTER TABLE medicos
    ADD id_nacionalidad INT,
    ADD FOREIGN KEY (id_nacionalidad) REFERENCES nacionalidades(id);

UPDATE medicos m JOIN nacionalidades n ON n.nombre = m.nacionalidad
SET m.id_nacionalidad = n.id;

-- Debe dar 0 antes de borrar la columna anterior
SELECT COUNT(*) FROM medicos WHERE nacionalidad IS NOT NULL AND id_nacionalidad IS NULL;

ALTER TABLE medicos DROP COLUMN nacionalidad;
```

La lista se obtiene **de los datos**, no se escribe a mano. Así ningún valor queda fuera.

---

## 7. Evitar que los errores regresen

```sql
ALTER TABLE empleados
    MODIFY nombre VARCHAR(100) NOT NULL,
    ADD CONSTRAINT correo_unico UNIQUE (correo),
    ADD CONSTRAINT correo_valido CHECK (correo REGEXP '^[a-z0-9.]+@empresa\\.example$'),
    ADD CONSTRAINT salario_positivo CHECK (salario > 0);
```

| Herramienta | Evita |
|---|---|
| `NOT NULL` | Campos vacíos |
| `UNIQUE` | Repetidos |
| `CHECK` | Valores fuera de regla. Funciona desde MySQL 8.0.16; antes se ignoraba |
| `FOREIGN KEY` | Referencias a registros que no existen |
| Catálogo y lista desplegable | Errores de escritura |
| Disparador | Reglas que dependen de otra tabla, como el rango de un puesto |

MySQL rechaza una restricción nueva si hay datos que no la cumplen. Por eso primero se corrige y después se agrega.

El formulario también debe validar, para avisar a tiempo. La base es la última defensa: protege aunque los datos lleguen por otro programa.

---

## 8. Informe de auditoría

Para cada problema:

| Dato | Ejemplo |
|---|---|
| Qué se encontró | 3 formas de escribir México |
| Dónde y cuántos | `medicos.nacionalidad`, 12 registros |
| Qué criterio falla | Exactitud y consistencia |
| Qué causa | Los informes por país salen divididos |
| Qué se hizo | Corrección con `CASE` y catálogo nuevo |
| Cómo se comprobó | Consulta de valores distintos, antes y después |
| Qué quedó pendiente | 3 médicos sin nacionalidad, se pidió a recursos humanos |

Incluye también lo que **no** pudiste corregir. Un problema conocido y anotado es mejor que un dato inventado.

---

## 9. Glosario

| Término | Significado |
|---|---|
| **Auditoría** | Revisión ordenada con reglas definidas |
| **Catálogo** | Tabla con los valores permitidos de un campo |
| **Depurar** | Corregir o quitar datos incorrectos |
| **Perfilado** | Contar vacíos, repetidos y valores distintos para conocer los datos |
| **Regla de negocio** | Condición que pone la organización, como el rango de un salario |
| **Restricción** | Regla que la base hace cumplir |

---

## 10. Preguntas de repaso

<details>
<summary>Un empleado no tiene puesto y le pusieron salario 0. ¿Qué problema crea?</summary>

Afirma algo falso y baja el promedio de salarios. Si no se conoce, debe quedar en <code>NULL</code> y anotarse como pendiente.
</details>

<details>
<summary>¿Por qué <code>UPDATE medicos SET nacionalidad = 'México' WHERE nacionalidad IN ('Mexcio', 'Colmbia')</code> es peor que no hacer nada?</summary>

Porque convierte a los colombianos en mexicanos. Antes el error se veía; ahora el dato parece correcto. Se corrige con <code>CASE</code>.
</details>

<details>
<summary>Borraste a un empleado repetido. ¿Qué más revisas?</summary>

Las tablas que lo usaban. Al pasar sus ventas al otro registro pueden aparecer ventas repetidas.
</details>

<details>
<summary>¿Qué criterio falla si la fecha de la última compra es anterior a la fecha de registro?</summary>

La consistencia: los dos datos se contradicen.
</details>

<details>
<summary>¿Por qué conviene agregar restricciones si ya se corrigieron los datos?</summary>

Porque la causa sigue ahí. Sin restricciones, el siguiente registro puede entrar con el mismo error.
</details>

<details>
<summary>¿Se puede deshacer un <code>DROP COLUMN</code> con <code>ROLLBACK</code>?</summary>

No. En MySQL se confirma de inmediato. Solo se recupera desde una copia de seguridad.
</details>

---

## 11. Para profundizar

- [Restricciones CHECK en MySQL](https://dev.mysql.com/doc/refman/8.4/en/create-table-check-constraints.html), en inglés.
- [Expresiones regulares en MySQL](https://dev.mysql.com/doc/refman/8.4/en/regexp.html), en inglés.
- [Instrucciones que confirman la transacción](https://dev.mysql.com/doc/refman/8.4/en/implicit-commit.html), en inglés.
- [Datos abiertos del gobierno de México](https://www.datos.gob.mx/), para practicar con datos reales.

[Unidad anterior](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
