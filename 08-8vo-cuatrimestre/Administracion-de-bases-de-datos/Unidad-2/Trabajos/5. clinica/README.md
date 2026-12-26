# Clínica: práctica completa de la unidad

Administra la base de una clínica infantil: la crea, la respalda, copia sus cambios, mueve una colección y automatiza una consulta.

## Objetivo

Reunir en un solo ejercicio respaldos, exportación, importación y automatización con un archivo `.bat`.

| Requisito | Dónde | Estado |
|---|---|---|
| Crear `clinica_jueves` con pacientes, médicos, citas y medicamentos | [datos.js](datos.js) | Cumple |
| Respaldo completo | [comandos.txt](comandos.txt#L36), línea 36 | Cumple parcialmente: faltó una colección |
| Cambiar una cita, borrar un medicamento y copiar los cambios | [comandos.txt](comandos.txt#L42-L55), líneas 42 a 55 | Cumple parcialmente: el cambio de la cita no se guardó |
| Exportar `pacientes` a JSON | [comandos.txt](comandos.txt#L59), línea 59 | Cumple |
| Borrar la colección e importarla con el asistente | Compass | Cumple |
| `.bat` con los médicos que tienen más de una cita cancelada | [consulta-medicos-citas-canceladas.bat](consulta-medicos-citas-canceladas.bat) | Cumple |

## Cómo funciona

La consulta agrupa las citas canceladas por médico y deja solo a quienes tienen más de una:

```js
db.citas.aggregate([
  { $match: { estatus: "Cancelada" } },
  { $group: { _id: "$medico", totalCanceladas: { $sum: 1 } } },
  { $match: { totalCanceladas: { $gt: 1 } } }
])
```

```mermaid
flowchart LR
    A["5 citas"] -->|"$match"| B["1 cancelada"] -->|"$group"| C["Carlos Mendoza: 1"] -->|"$match: más de 1"| D["Sin resultados"]
```

Con los datos del ejercicio la respuesta vacía **es correcta**: solo hay una cita cancelada. Al agregar otra del mismo médico, la consulta devuelve `{ _id: 'Carlos Mendoza', totalCanceladas: 2 }`.

## Ejecución

```bash
mongosh clinica_jueves datos.js
```

Después sigue [comandos.txt](comandos.txt). Para probar el `.bat`, cambia `TU_CONTRASENA` y agrega una segunda cita cancelada.

### Configuración modificada

Los datos se reunieron en `datos.js`. De `medicamentos` solo se conservaba un registro, así que se agregó otro de ejemplo. La contraseña se cambió por `TU_CONTRASENA` y se quitaron las rutas del equipo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MongoDB 8.0; se revisó el contenido de los archivos `.bson` de la entrega y se ejecutó la consulta.

### Lo que está bien

- La consulta filtra antes de agrupar. Así trabaja con menos documentos.
- Guarda las fechas con `new Date()` y las alergias como un arreglo.
- Revisa el oplog antes de copiarlo, para saber desde qué hora empezar.

### Errores y cómo corregirlos

> **La copia «incremental de citas» no tiene citas.** [comandos.txt](comandos.txt#L55), línea 55.
> **Por qué está mal:** la consulta pide `clinica_jueves.medicamentos`, igual que la anterior. Al abrir el archivo, contiene el medicamento borrado. El cambio de la cita de Mariana López no quedó en ninguna copia.
> **Cómo mejorarlo:** cambiar el nombre por `clinica_jueves.citas`, o pedir toda la base con `$regex`.

> **El respaldo completo no incluye `medicamentos`.** [comandos.txt](comandos.txt#L32-L36), líneas 32 a 36.
> **Por qué está mal:** al cambiar a conjunto de réplicas se usó otra carpeta de datos y hubo que insertar todo otra vez. Esa colección se insertó después de la copia. El borrado posterior no se puede recuperar.
> **Cómo mejorarlo:** comprobar con `show collections` antes de respaldar y revisar las carpetas creadas.

> **El archivo de pacientes se llama `exportacion-citas.json`.** [comandos.txt](comandos.txt#L59), línea 59.
> **Por qué está mal:** contiene pacientes. Quien lo use puede importarlo en la colección equivocada.
> **Cómo mejorarlo:** `pacientes.json`.

### Mejoras opcionales

- Relacionar las citas con el `_id` del paciente y del médico, no con su nombre. Dos personas pueden llamarse igual.
- Convertir la réplica sin mover los datos: basta reiniciar el mismo servidor con `replSetName`.
- Cambiar el mensaje del `.bat`: dice «Consultando empleados…».

## Conceptos para repasar

- [Copia incremental y diferencial](../../Guia%20de%20estudio%20-%20Teoria.md#5-copia-incremental-y-diferencial)
- [Agregación en MongoDB](../../../../../05-5to-cuatrimestre/Base-de-datos-para-cómputo-en-la-nube/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Volver a los trabajos](../README.md)
