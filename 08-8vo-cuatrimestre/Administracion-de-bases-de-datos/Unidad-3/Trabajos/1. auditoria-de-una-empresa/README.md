# Auditoría de una empresa

Revisa y corrige una base con empleados, ventas y departamentos llena de errores a propósito.

## Objetivo

Garantizar que los datos cumplan las reglas de una empresa de software:

- Todos los empleados tienen correo con el dominio `@softwaresys.example`.
- El salario está dentro del rango de su puesto: gerente de 70 000 a 90 000, vendedor de 30 000 a 50 000 y secretaria de 25 000 a 40 000.

| Requisito | Dónde | Estado |
|---|---|---|
| Detectar datos incompletos o inconsistentes | [correcciones.sql](correcciones.sql#L1-L6), líneas 1 a 6 | Cumple parcialmente |
| Eliminar duplicados | [correcciones.sql](correcciones.sql#L9-L15), líneas 9 a 15 | Cumple parcialmente: quedó una venta repetida |
| Corregir errores de escritura | [correcciones.sql](correcciones.sql#L19-L40), líneas 19 a 40 | Cumple parcialmente: quedaron dos |
| Normalizar | [correcciones.sql](correcciones.sql#L43-L89), líneas 43 a 89 | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    A["empresa.sql<br/>datos con errores"] --> B["Detectar"] --> C["Quitar duplicados"] --> D["Corregir textos<br/>y salarios"] --> E["Separar puestos<br/>y dirección"]
```

Estructura final:

```mermaid
erDiagram
    puestos ||--o{ empleados : ocupa
    empleados ||--o{ ventas : realiza
    departamentos {
        int id_departamento PK
        varchar nombre
        varchar ubicacion
    }
    puestos {
        int id_puesto PK
        varchar nombre_puesto
        decimal salario_min
        decimal salario_max
    }
    empleados {
        int id_empleado PK
        varchar nombre
        decimal salario
        varchar correo
        int id_puesto FK
        varchar calle
        varchar numero
        varchar colonia
    }
```

## Ejecución

```bash
mysql -u root -p --default-character-set=utf8mb4 < empresa.sql
mysql -u root -p --default-character-set=utf8mb4 < correcciones.sql
```

### Configuración modificada

El dominio de los correos se cambió por uno de ejemplo. Se quitaron las instrucciones automáticas de `mysqldump` y se agregó la creación de la base. Los errores originales se conservaron.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36; se ejecutaron los dos archivos y se revisó cada tabla.

### Lo que está bien

- Antes de borrar al empleado repetido, pasó su venta al que se conserva. Así no se rompe la llave foránea.
- Crea la tabla `puestos` con sus rangos. Ahora se puede revisar un salario con una consulta.
- Llena las columnas nuevas antes de borrar la anterior.
- Comenta el motivo de cada cambio.

### Errores y cómo corregirlos

> **Quedó una venta repetida.** [correcciones.sql](correcciones.sql#L14), línea 14.
> **Por qué está mal:** las ventas 1 y 4 son del mismo empleado, por 25 000 y del mismo día. Antes no se notaba, porque una era de «Juaan Perez» y otra de «Juan Perez». Al unirlos, la venta se cuenta dos veces.
> **Cómo mejorarlo:** revisar las ventas después de unir a los empleados y confirmar si son la misma.

> **Se inventaron salarios.** [correcciones.sql](correcciones.sql#L36-L40), líneas 36 a 40.
> **Por qué está mal:** a Luis se le puso 0 por no conocer su puesto, y eso baja el promedio. A los demás se les puso el límite del rango: a Pedro se le bajaron 20 000 pesos. Una auditoría no puede cambiar un sueldo por su cuenta.
> **Cómo mejorarlo:** dejar `NULL` lo desconocido y entregar una lista de los salarios fuera de rango a recursos humanos.

> **Se decidió sin confirmar en ventas.** [correcciones.sql](correcciones.sql#L4-L5), líneas 4 y 5.
> **Por qué está mal:** la venta de −5 000 puede ser una devolución. La venta sin monto se borró, y con ella la fecha y el vendedor.
> **Cómo mejorarlo:** marcarlas como pendientes y buscar el recibo.

> **Siguen quedando errores.** [correcciones.sql](correcciones.sql#L20-L30), líneas 20 a 30.
> **Por qué está mal:** «Luis Gracía» debería ser «Luis García» y «Maria Lopéz», «María López». El departamento 2 se sigue llamando con el **texto** `'NULL'` y el 3 no tiene ubicación.
> **Cómo mejorarlo:** corregir los nombres y convertir el texto en un nulo real: `UPDATE departamentos SET nombre = NULL WHERE nombre = 'NULL'`.

> **Los mismos errores pueden volver.**
> **Por qué está mal:** la base todavía acepta un correo sin dominio, un monto negativo o un puesto vacío.
> **Cómo mejorarlo:** agregar restricciones, como en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#7-evitar-que-los-errores-regresen).

### Mejoras opcionales

- Usar una transacción para los `UPDATE` y revisar antes de confirmar.
- Guardar el número de la calle sin `#` y la colonia sin «Col.».
- La columna `puesto` no rompía la tercera forma normal: dependía directamente del empleado. La rompería guardar ahí también el salario mínimo y máximo. Separarla sí conviene, para no repetir textos.
- Relacionar a los empleados con su departamento. Hoy no se sabe a cuál pertenecen.

## Conceptos para repasar

- [Criterios de calidad](../../Guia%20de%20estudio%20-%20Teoria.md#2-criterios-de-calidad)
- [Corregir sin perder información](../../Guia%20de%20estudio%20-%20Teoria.md#6-corregir-sin-perder-información)

[Volver a los trabajos](../README.md)
