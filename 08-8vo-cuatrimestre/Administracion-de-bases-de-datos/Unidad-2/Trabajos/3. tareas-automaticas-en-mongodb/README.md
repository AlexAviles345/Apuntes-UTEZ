# Tareas automáticas en MongoDB

Seis archivos `.bat` que consultan y respaldan bases de MongoDB desde Windows.

## Objetivo

Ejecutar consultas y respaldos sin abrir `mongosh`, y guardar el resultado en un archivo.

| Requisito | Dónde | Estado |
|---|---|---|
| Mostrar todos los empleados | [consultar-empleados.bat](consultar-empleados.bat) | **No funciona**: nombre de colección incorrecto |
| Filtrar por salario | [consultar-salario-mayor.bat](consultar-salario-mayor.bat), [consultar-salario-en-rango.bat](consultar-salario-en-rango.bat) | Cumple |
| Guardar la consulta en un archivo | [consultar-y-guardar.bat](consultar-y-guardar.bat) | Cumple |
| Copia completa | [copia-completa.bat](copia-completa.bat) | Cumple |
| Alumnos activos con promedio de 7 o menos | [promedios-bajos.bat](promedios-bajos.bat) | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    B["Archivo .bat"] -->|"mongosh --quiet --eval"| M[("MongoDB")]
    M --> P["Pantalla"]
    M --> T["Archivo de texto"]
    B -->|"mongodump"| R["Carpeta respaldos"]
```

`>` envía el resultado a un archivo y reemplaza lo que tenía. `>>` lo agrega al final.

## Ejecución

1. Carga los datos de ejemplo:

   ```bash
   mongosh empleados8D datos/empleados.js
   mongosh escuela datos/alumnos.js
   ```

2. Cambia `root` y `TU_CONTRASENA` en los archivos.
3. Haz doble clic en el `.bat`.

Resultado con esos datos: 10 empleados ganan entre 5 000 y 100 000, 6 ganan más de 50 000 y hay 1 alumno activo con promedio de 7 o menos.

### Configuración modificada

La contraseña se cambió por `TU_CONTRASENA` y las rutas por la carpeta del propio archivo. Los nombres de los alumnos son inventados.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MongoDB 8.0 y mongosh 2.5.8 en Windows. Se probaron las consultas y un `.bat` con filtros `$gt`.

### Lo que está bien

- Usa `--quiet`, así el archivo guarda solo los datos.
- Pide solo los campos necesarios: `{nombre: 1, salario: 1}`.
- Combina dos condiciones en una misma consulta.

### Errores y cómo corregirlos

> **La consulta no muestra a nadie.** [consultar-empleados.bat](consultar-empleados.bat#L5), línea 5.
> **Por qué está mal:** dice `db.empleado` y la colección se llama `empleados`. MongoDB no avisa: una colección que no existe se comporta como una vacía.
> **Cómo mejorarlo:** `db.empleados.find()`.

> **La consulta guarda como máximo 20 documentos.** [consultar-y-guardar.bat](consultar-y-guardar.bat#L5), línea 5.
> **Por qué está mal:** `find()` muestra los primeros 20 y espera que alguien pida más. Con 50 documentos, el archivo tendría solo 20.
> **Cómo mejorarlo:** escribir `EJSON.stringify(db.empleados.find().toArray(), null, 2)`. Además, el resultado es JSON válido.

> **La contraseña está en cada archivo.** Los seis `.bat`.
> **Por qué está mal:** quien abra uno entra a la base como `root`.
> **Cómo mejorarlo:** crear un usuario con el rol `read` para las consultas y otro con `backup` para la copia. Guardar la conexión en un archivo aparte y usarlo con `--config` en `mongodump`.

> **La copia siempre usa la misma carpeta.** [copia-completa.bat](copia-completa.bat#L5), línea 5.
> **Por qué está mal:** cada respaldo reemplaza al anterior.
> **Cómo mejorarlo:** agregar la fecha a la carpeta, como en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#8-automatizar).

### Mejoras opcionales

- Quitar `.pretty()`: `mongosh` ya da formato.
- Cambiar el mensaje «Consultando empleados…» en el archivo de alumnos.
- Quitar `pause` si se va a programar la tarea.

## Conceptos para repasar

- [Automatizar](../../Guia%20de%20estudio%20-%20Teoria.md#8-automatizar)
- [Usuarios y roles](../../Guia%20de%20estudio%20-%20Teoria.md#10-seguridad-usuarios-y-roles)

[Volver a los trabajos](../README.md)
