# Sistema de registro de asistencia

Documento que analiza un sistema para registrar entradas y salidas con código QR: su base de datos, su tamaño en puntos de función, su costo y la comparación con los puntos de casos de uso.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Justificar el sistema | [Justificación](#justificación) | Cumple |
| Casos de uso y su estimación | [Trabajo anterior](../1.%20puntos-de-casos-de-uso/README.md) | Cumple parcialmente |
| Diagrama de la base de datos | [Base de datos](#base-de-datos) | Cumple parcialmente |
| Diagrama de función y puntos de función | [Puntos de función](#puntos-de-función) | Cumple parcialmente: faltan componentes |
| Costo del proyecto | [Horas y costo](#horas-y-costo) | Cumple parcialmente |
| Conclusión | [Conclusión](#conclusión) | Cumple parcialmente: no explica la diferencia |

## Contenido

### Justificación

Una empresa necesita saber cuándo entra y sale su personal. El sistema lo registra con un código QR que lee un dispositivo checador y guarda los datos en un servidor. Con ellos, los administradores generan reportes para dar seguimiento y proponer mejoras.

El documento busca que la empresa conozca el alcance, el esfuerzo, el tiempo y el costo antes de empezar.

### Base de datos

![Diagrama de la base de datos con cuatro entidades](imagenes/base-de-datos.webp)

`#` marca un identificador, `*` un dato obligatorio y `o` uno opcional.

| Entidad | Qué guarda |
|---|---|
| **Empleado** | Datos personales, tipo de empleado, código QR y horas de entrada y salida |
| **Horario** | Hora de entrada y salida de un empleado en cada día |
| **RegistroAsistencia** | Fecha y hora reales de entrada y de salida |
| **Periodo** | Nombre del periodo al que pertenece el registro |

### Puntos de función

![Diagrama de función con entradas, consultas y salidas](imagenes/diagrama-de-funcion.webp)

Las dos líneas verticales son la frontera del sistema. Lo que se contó:

| Componente | Cuáles | Peso | Cantidad | Total |
|---|---|---:|---:|---:|
| ALI | Datos del sistema | 7 | 1 | 7 |
| EE | Horarios, periodos y administradores; empleados; registrar entrada; registrar salida | 3 | 4 | 12 |
| SE | Reportes de empleados; reportes de administradores | 4 | 2 | 8 |
| CE | Consultar administradores; consultar empleados; verificar código | 4 | 3 | 12 |
| AIE | Ninguno | | 0 | 0 |
| **Total** | | | | **39** |

Respuestas a las 14 preguntas de ajuste:

| Pregunta | Valor | Pregunta | Valor |
|---|---:|---|---:|
| 1. Respaldo y recuperación | 5 | 8. ALI actualizados en línea | 3 |
| 2. Comunicaciones especializadas | 5 | 9. Componentes complejos | 2 |
| 3. Procesamiento distribuido | 1 | 10. Procesamiento interno complejo | 3 |
| 4. Desempeño crucial | 4 | 11. Código reutilizable | 5 |
| 5. Entorno muy utilizado | 3 | 12. Conversión e instalación | 1 |
| 6. Captura de datos en línea | 0 | 13. Varias organizaciones | 0 |
| 7. Captura en varias pantallas | 0 | 14. Fácil de cambiar y usar | 5 |

La suma es **37**.

PFA = 39 × [0.65 + (0.01 × 37)] = **39.78**

### Horas y costo

| Dato | Operación | Resultado |
|---|---|---:|
| Puntos por hora | 1 ÷ 8 | 0.125 |
| Horas | 39.78 ÷ 0.125 = 318.24 | 318 |
| Meses, con 100 horas por mes | 318.24 ÷ 100 = 3.18 | 3 |
| Costo, a \$500 por hora | 318 × \$500 | \$159,000 |

### Conclusión

Las dos técnicas dieron resultados muy distintos: 3,101 horas con casos de uso y 318 con puntos de función. El documento considera viable el sistema, con un costo mínimo de \$150,000, accesible para empresas medianas y grandes. También advierte dos gastos adicionales: capacitar a los administradores y dar mantenimiento.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** todas las operaciones se repitieron con un programa y los componentes se contaron otra vez a partir de los tres diagramas.

### Lo que está bien

- Reúne en un solo documento la justificación, los diagramas, las dos estimaciones y el costo.
- La fórmula de los puntos ajustados y sus operaciones son correctas.
- Muestra cómo pasa de puntos a horas, meses y dinero.
- La salida es opcional en la base de datos. Así se puede guardar la entrada antes de que la persona salga.
- Reconoce que las dos estimaciones no coinciden, en vez de ocultarlo.

### Errores y cómo corregirlos

> **La diferencia entre las dos técnicas no se investigó.** Conclusión.
> **Por qué está mal:** 3,101 y 318 horas describen el mismo sistema, y una es casi diez veces la otra. Con \$500 por hora serían \$1,550,500 o \$159,000, y el documento solo presenta el costo menor. No se puede cotizar así.
> **Cómo mejorarlo:** buscar la causa. La primera cifra tiene un [error de fórmula](../1.%20puntos-de-casos-de-uso/README.md#errores-y-cómo-corregirlos) y la segunda deja componentes sin contar. Al corregir ambas quedan cerca: **709 y 620 horas**.

> **Faltan componentes en el conteo.** Diagrama de función.
> **Por qué está mal:** todos los datos se cuentan como un solo archivo lógico, y una flecha reúne horarios, periodos y administradores. Las modificaciones y las bajas, que sí están en los casos de uso, no aparecen.
> **Cómo mejorarlo:** contar cada grupo de datos y cada proceso completo. Un conteo orientativo, todo en complejidad baja:

| Componente | Cuáles | Cálculo | Puntos |
|---|---|---|---:|
| ALI | Administradores, empleados con sus horarios, registros de asistencia, periodos | 4 × 7 | 28 |
| EE | Alta, cambio y baja de administradores; alta, cambio y baja de empleados; periodos; entrada; salida | 9 × 3 | 27 |
| SE | Reporte de administradores, de varios empleados y de un empleado | 3 × 4 | 12 |
| CE | Consultar administrador, buscar empleados, consultar empleado | 3 × 3 | 9 |
| **Total** | | | **76** |

> Con el mismo ajuste: 76 × 1.02 = 77.52 puntos, y 77.52 × 8 = 620 horas. *Verificar código* ya no se cuenta aparte, porque es un paso de registrar la entrada o la salida.

> **Las consultas tienen el peso de las salidas.** Tabla de complejidad.
> **Por qué está mal:** se usó 4 para una consulta baja, y su peso es 3.
> **Cómo mejorarlo:** 3 × 3 = 9 en lugar de 12. Solo con este cambio, el total baja de 39 a 36 puntos y el costo a \$147,000.

> **La captura en línea se calificó con 0.** Preguntas 6 y 8.
> **Por qué está mal:** el checador envía cada registro al servidor en ese momento, así que sí hay captura en línea. Además, contradice la pregunta 8, que dice que los archivos se actualizan en línea.
> **Cómo mejorarlo:** calificar la pregunta 6 con 4 o 5.

> **El horario se guarda dos veces.** Diagrama de la base de datos.
> **Por qué está mal:** *Empleado* tiene hora de entrada y de salida, y *Horario* también, por día. Si se cambia una y no la otra, el sistema no sabe cuál vale.
> **Cómo mejorarlo:** dejar las horas solo en *Horario*. También conviene guardar la **fecha de nacimiento** en lugar de la edad, que cambia cada año.

> **No hay dónde guardar las cuentas de los administradores.** Diagrama de la base de datos.
> **Por qué está mal:** dos de los tres actores deben identificarse, pero ninguna entidad tiene usuario ni contraseña.
> **Cómo mejorarlo:** agregar una entidad *Usuario*:

```mermaid
erDiagram
    EMPLEADO ||--o{ HORARIO : tiene
    EMPLEADO ||--o{ REGISTRO_ASISTENCIA : genera
    PERIODO ||--o{ REGISTRO_ASISTENCIA : agrupa
    EMPLEADO ||--o| USUARIO : "puede tener"
    EMPLEADO {
        int id_empleado PK
        string nombre
        string apellido_paterno
        string apellido_materno
        date fecha_nacimiento
        string codigo_qr UK
    }
    USUARIO {
        int id_usuario PK
        int id_empleado FK
        string correo UK
        string contrasena_cifrada
        string rol
    }
    HORARIO {
        int id_horario PK
        int id_empleado FK
        string dia
        time entrada
        time salida
    }
    REGISTRO_ASISTENCIA {
        int id_registro PK
        int id_empleado FK
        int id_periodo FK
        datetime entrada
        datetime salida
    }
    PERIODO {
        int id_periodo PK
        string nombre
        date inicio
        date fin
    }
```

### Mejoras opcionales

- Usar el dato de los **dos programadores**, que se menciona pero no entra en el cálculo. Si trabajan a la vez, 318 horas a 100 por mes serían cerca de mes y medio, no tres.
- Explicar por qué un punto son 8 horas y por qué un mes tiene 100 horas de trabajo.
- El encabezado de la tabla dice «Peso + Cantidad». Las cuentas están bien, porque se multiplicó.
- El diagrama llama «archivo lógico **externo**» al ALI: es interno.
- Hacer que las flechas del checador salgan de su cuadro y crucen la frontera.
- El diagrama de la base de datos se presenta como «UML», pero es un diagrama entidad-relación. La justificación también anuncia el flujo de actividades, y ese diagrama no está.

## Conceptos para repasar

- [Puntos de función](../../Guia%20de%20estudio%20-%20Teoria.md#4-puntos-de-función)
- [Complejidad y pesos](../../Guia%20de%20estudio%20-%20Teoria.md#5-complejidad-de-cada-componente)
- [Cuál técnica usar](../../Guia%20de%20estudio%20-%20Teoria.md#8-cuál-técnica-usar)

[Volver a los trabajos](../README.md)
