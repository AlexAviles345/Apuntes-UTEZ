# Requisitos de negocio

Análisis individual de dos casos, una biblioteca digital y un hospital, para separar lo que la base de datos debe respetar de lo que solo da contexto.

## Objetivo

Leer cada caso y clasificar sus frases en reglas de negocio, restricciones, problemas y suposiciones.

| Requisito | Estado |
|---|---|
| Clasificar el caso de la biblioteca | Cumple parcialmente |
| Clasificar el caso del hospital | Cumple parcialmente |

## Casos y solución entregada

### Biblioteca digital LibBook

Renta CD y da acceso en línea a artículos y revistas. Atrae miembros con facilidad, pero su número no es estable. Quiere agregar inscripciones con cuota y tres tipos de miembro, y mejorar su sistema de información para soportar el cambio.

| Categoría | Respuesta del trabajo |
|---|---|
| Reglas | La inscripción de alumnos es gratuita. Los corporativos y los docentes pagan una cuota y reciben privilegios |
| Restricciones | El tipo de miembro solo cambia con una justificación válida. Los miembros pagan una cuota y al inicio hay tres tipos, aunque pueden agregarse más |
| Problemas | El sistema de información debe adaptarse al cambio. La idea principal es introducir las inscripciones |
| Suposiciones | El número de miembros no es estable |

### Hospital Star Care

Tiene varias especialidades. El identificador de cada médico empieza con `DC` y el de cada paciente con `PT`. Los médicos tienen al menos siete años de experiencia, y el paciente se registra en su primera visita.

| Categoría | Respuesta del trabajo |
|---|---|
| Reglas | Hay varias especialidades. Médicos y pacientes reciben un identificador único con su prefijo |
| Restricciones | Mínimo siete años de experiencia. El paciente se registra en la primera visita |
| Problemas | No menciona |
| Suposiciones | No tiene |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las reglas y las restricciones están bien identificadas. Problemas y suposiciones se confunden en el primer caso.
**Comprobado con:** lectura de los dos casos y comparación con las [definiciones de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#5-reglas-de-negocio).

### Lo que está bien

- Reconoce que el cambio de tipo con justificación y los siete años de experiencia limitan los datos.
- Indica cuando una categoría no aparece en el caso, en lugar de dejarla vacía.

### Errores y cómo corregirlos

> **«El número de miembros no es estable» se clasificó como suposición.**
> **Por qué está mal:** el caso lo afirma y dice que preocupa al negocio. Es un **problema**. Una suposición es algo que el texto no dice.
> **Cómo mejorarlo:** pasarlo a problemas y anotar como suposición, por ejemplo, que cada miembro tiene un solo tipo a la vez.

> **«Introducir las inscripciones» se clasificó como problema.**
> **Por qué está mal:** es la **solución** que propone el negocio.
> **Cómo mejorarlo:** separar el problema, la inestabilidad de los miembros, de la propuesta, las cuotas y los tipos.

> **«Los miembros pagan una cuota» contradice «la inscripción de alumnos es gratuita».**
> **Por qué está mal:** las dos frases se copiaron sin conciliarlas. Quien diseñe la base no sabrá si la cuota es obligatoria.
> **Cómo mejorarlo:** unirlas en una regla: «cada tipo de miembro tiene una cuota, que es cero para los alumnos».

> **El hospital «no tiene» suposiciones.**
> **Por qué está mal:** que el texto no las mencione es lo normal. Buscarlas es parte del análisis.
> **Cómo mejorarlo:** anotar lo que se dio por hecho, por ejemplo, que un médico puede tener varias especialidades.

### Una clasificación más precisa

| Categoría | LibBook | Star Care |
|---|---|---|
| Regla | Cada miembro tiene un tipo. Cada tipo tiene una cuota y privilegios. La cuota de alumno es cero | Cada médico y cada paciente tiene un identificador único |
| Restricción | Cambiar de tipo exige una justificación | Prefijos `DC` y `PT`. Al menos siete años de experiencia |
| Problema | El número de miembros es inestable y el sistema actual no soporta el cambio | El caso no describe ninguno |
| Suposición | Un miembro tiene un solo tipo a la vez | Un médico puede tener varias especialidades |

Los tipos de miembro pueden crecer. Por eso conviene una tabla `TIPO_MIEMBRO` y no una lista fija en el código.

El caso también usa «particular» en una frase y «profesorado» en otra para el tercer tipo. Es una duda que se debe aclarar con el cliente antes de diseñar.

### Mejoras opcionales

- Reescribir cada regla con sujeto, «debe» o «puede», y verbo. Así se convierte directamente en una relación.
- Numerar las reglas para citarlas después en el diagrama.

## Conceptos para repasar

- [Reglas de negocio](../../Guia%20de%20estudio%20-%20Teoria.md#5-reglas-de-negocio)
- [Relaciones](../../Guia%20de%20estudio%20-%20Teoria.md#9-relaciones)

[Volver a los trabajos](../README.md)
