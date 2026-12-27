# Auditoría de un hospital

Busca y corrige errores en una base con 200 pacientes, 100 médicos, citas, recetas y medicamentos.

## Objetivo

Revisar todas las tablas con once criterios de calidad y explicar cada error: qué es, qué criterio falla, por qué y cómo se corrigió. El correo se debe formar con el nombre, el **primer** apellido y el dominio `@hospitalvital.example`.

| Requisito | Dónde | Estado |
|---|---|---|
| Encontrar errores y su criterio | [Resumen](#cómo-funciona) | Cumple parcialmente |
| Corregir datos incompletos o incorrectos | [correcciones.sql](correcciones.sql) | Cumple parcialmente |
| Normalizar | [correcciones.sql](correcciones.sql#L8-L34), líneas 8 a 34 | Cumple parcialmente |
| Eliminar o unir duplicados | | Falta |

## Cómo funciona

| Error encontrado | Criterio | Corrección |
|---|---|---|
| Países mal escritos en médicos | Exactitud | `UPDATE` por lista |
| Nacionalidad repetida como texto | Integridad | Tabla `nacionalidades` |
| Correos de pacientes con otro dominio | Exactitud | Se conserva lo anterior a `@` |
| Correos con espacios | Usabilidad | `REPLACE` |
| Títulos dentro del nombre del médico | Exactitud | `REGEXP_REPLACE` y correo nuevo |
| Descripciones falsas de dos medicamentos | Exactitud y confiabilidad | Texto nuevo |

## Ejecución

La base del ejercicio no está incluida. En su lugar hay un archivo con datos inventados y los mismos tipos de error:

```bash
mysql -u root -p --default-character-set=utf8mb4 < datos-de-prueba.sql
mysql -u root -p --default-character-set=utf8mb4 hospitalsaludvital < correcciones.sql
```

### Configuración modificada

El dominio de los correos se cambió por uno de ejemplo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36; se ejecutó con los datos de prueba y se midió la base entregada.

### Lo que está bien

- Revisa el contenido, no solo el formato: notó que la descripción de dos medicamentos era falsa y peligrosa.
- Quita los títulos con una expresión regular, sin modificar cada nombre a mano.
- Relaciona cada error con un criterio y lo explica.

### Errores y cómo corregirlos

> **Convierte a estadounidenses y colombianos en mexicanos.** [correcciones.sql](correcciones.sql#L4), línea 4.
> **Por qué está mal:** asigna `'México'` a las tres formas mal escritas: «Mexcio», «Estados Unidoss» y «Colmbia». Es el error más grave, porque el dato ahora parece correcto y ya no se puede distinguir.
> **Cómo mejorarlo:** un valor para cada caso:
>
> ```sql
> UPDATE medicos SET nacionalidad = CASE nacionalidad
>     WHEN 'Mexcio' THEN 'México'
>     WHEN 'Estados Unidoss' THEN 'Estados Unidos'
>     WHEN 'Colmbia' THEN 'Colombia'
>     ELSE nacionalidad
> END;
> ```

> **Se perdió la nacionalidad de tres médicos.** [correcciones.sql](correcciones.sql#L16-L34), líneas 16 a 34.
> **Por qué está mal:** la lista de países se escribió a mano. Quien tenía otro valor se quedó sin relación, y después se borró la columna con el dato original.
> **Cómo mejorarlo:** obtener la lista con `SELECT DISTINCT` y comprobar que no quede nadie sin relación **antes** de `DROP COLUMN`. Los pasos están en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#pasar-un-texto-a-un-catálogo).

> **La relación no tiene llave foránea.** [correcciones.sql](correcciones.sql#L21-L22), líneas 21 y 22.
> **Por qué está mal:** se puede guardar `id_nacionalidad = 999`. El motivo de crear la tabla era garantizar la integridad.
> **Cómo mejorarlo:** agregar `ADD FOREIGN KEY (id_nacionalidad) REFERENCES nacionalidades(id)`.

> **117 correos todavía tienen acentos o ñ.** [correcciones.sql](correcciones.sql#L41-L69), líneas 41 a 69.
> **Por qué está mal:** quedaron 34 de médicos y 83 de pacientes. Muchos servidores los rechazan. También quedaron 2 pacientes con el correo vacío y uno repetido.
> **Cómo mejorarlo:** cambiar las letras con `REPLACE` antes de formar el correo, generar los que faltan y agregar un número a los repetidos.

> **Usa el segundo apellido.** [correcciones.sql](correcciones.sql#L67), línea 67.
> **Por qué está mal:** `SUBSTRING_INDEX(nombre_completo, ' ', -1)` toma la última palabra. «Ana Ruiz Mora» queda como `ana.mora` y la regla pide `ana.ruiz`.
> **Cómo mejorarlo:** guardar nombre, primer apellido y segundo apellido en columnas separadas. Con un solo texto no se puede saber dónde empieza el apellido.

> **El archivo falla si no se elige antes la base.** [correcciones.sql](correcciones.sql#L11), línea 11.
> **Por qué está mal:** `CREATE TABLE nacionalidades` no lleva el nombre de la base, y las demás líneas sí. Aparece `ERROR 1046: No database selected`.
> **Cómo mejorarlo:** empezar con `USE hospitalsaludvital;`.

### Mejoras opcionales

- Pedir a personal médico que valide las descripciones de los medicamentos.
- Incluir los títulos femeninos: `Dra.`, `Mtra.` y `Sra.`.
- La nacionalidad como texto no rompía la tercera forma normal, porque depende directamente de la persona. El catálogo se justifica porque evita errores de escritura.
- Restricciones `NOT NULL`, `UNIQUE` y `CHECK` para que los errores no regresen.

## Conceptos para repasar

- [Encontrar errores con SQL](../../Guia%20de%20estudio%20-%20Teoria.md#5-encontrar-errores-con-sql)
- [Corregir sin perder información](../../Guia%20de%20estudio%20-%20Teoria.md#6-corregir-sin-perder-información)

[Volver a los trabajos](../README.md)
