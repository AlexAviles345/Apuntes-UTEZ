# CRUD de alumnos con Java y MySQL

Ejercicio guiado para conectar una ventana de Swing con una base de datos MySQL. CRUD son las cuatro operaciones básicas: crear, leer, actualizar y eliminar.

![Formulario con los campos id, nombres y apellidos, tres botones y una tabla](imagenes/01-formulario.webp)

## Objetivo

El objetivo se deduce de la ventana y del código.

| Operación | Dónde se resuelve | Estado |
|---|---|---|
| Conectar con MySQL | [CConexion.java](Java_crud_Mysql2/src/CConexion.java) | Cumple |
| Crear: botón "Guardar" | `InsertarAlumno()` en [CAlumnos.java](Java_crud_Mysql2/src/CAlumnos.java) | Cumple |
| Leer: tabla de alumnos | Sin código | Pendiente |
| Actualizar: botón "Modificar" | Sin código | Pendiente |
| Eliminar: botón "Eliminar" | Sin código | Pendiente |

## Cómo funciona

```mermaid
sequenceDiagram
    participant F as FormAlumno
    participant A as CAlumnos
    participant C as CConexion
    participant M as MySQL
    F->>A: InsertarAlumno(nombres, apellidos)
    A->>C: establecerConexion()
    C->>M: abre la conexión
    A->>M: INSERT con los dos valores
    M-->>A: fila guardada
    A-->>F: mensaje de confirmación
```

| Archivo | Qué hace |
|---|---|
| [Base prueba.sql](Base%20prueba.sql) | Crea la base, la tabla `Alumnos` y muestra una consulta de cada tipo |
| [CConexion.java](Java_crud_Mysql2/src/CConexion.java) | Abre la conexión con los datos de las variables de entorno |
| [CAlumnos.java](Java_crud_Mysql2/src/CAlumnos.java) | Guarda un alumno |
| [FormAlumno.java](Java_crud_Mysql2/src/FormAlumno.java) | Ventana. `FormAlumno.form` es su diseño para NetBeans |
| [Java_crud_Mysql.java](Java_crud_Mysql2/src/Java_crud_Mysql.java) | Inicia el programa |

Los signos `?` de la consulta reservan el lugar de cada valor. Así, lo que escribe el usuario se trata como dato y no como parte de la instrucción SQL. Esto evita la **inyección SQL**.

## Ejecución

1. Ejecuta [Base prueba.sql](Base%20prueba.sql) en MySQL Workbench o en la terminal.
2. Descarga el conector [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) y guarda el archivo `.jar` en esta carpeta como `mysql-connector-j.jar`.
3. Copia [.env.example](.env.example) como `.env` y escribe tus datos.
4. Carga las variables, compila y ejecuta.

En Git Bash:

```bash
set -a; source .env; set +a
javac -encoding UTF-8 -d out Java_crud_Mysql2/src/*.java
java -cp "out;mysql-connector-j.jar" Java_crud_Mysql
```

En Linux o macOS cambia `;` por `:` en la última línea. Si usas NetBeans o IntelliJ, agrega el `.jar` como biblioteca y define las variables en la configuración de ejecución.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La conexión y el guardado funcionan. Faltan las otras tres operaciones.
**Comprobado con:** ejecución contra MySQL 8.0 guardando un alumno, con campos vacíos y con una base que no existe.

### Lo que está bien

- La conexión, los datos y la ventana están en clases distintas.
- La consulta usa parámetros `?` en lugar de unir textos.
- Los datos de conexión no están escritos en el código.

### Errores y cómo corregirlos

> **La conexión nunca se cierra.** [CAlumnos.java](Java_crud_Mysql2/src/CAlumnos.java), línea 54.
> **Por qué está mal:** cada clic en "Guardar" abre una conexión nueva. MySQL acepta una cantidad limitada y, al llenarse, rechaza las siguientes.
> **Cómo mejorarlo:** abrirla dentro de un `try` con recursos, que la cierra siempre, incluso si hay un error.
>
> ```java
> String sql = "INSERT INTO Alumnos (nombres, apellidos) VALUES (?, ?)";
> try (Connection con = objetoConexion.establecerConexion();
>         PreparedStatement ps = con.prepareStatement(sql)) {
>     ps.setString(1, getNombresAlumno());
>     ps.setString(2, getApellidosAlumno());
>     ps.executeUpdate();
>     JOptionPane.showMessageDialog(null, "Alumno guardado");
> } catch (SQLException e) {
>     JOptionPane.showMessageDialog(null, "No se pudo guardar el alumno: " + e.getMessage());
> }
> ```
>
> El ejemplo también cambia `CallableStatement` por `PreparedStatement`. El primero es para procedimientos almacenados y el segundo para consultas normales.

> **Si falla la conexión aparecen dos errores, y el segundo confunde.** [CConexion.java](Java_crud_Mysql2/src/CConexion.java), líneas 37 a 41.
> **Por qué está mal:** el método muestra el problema y después devuelve `null`. `CAlumnos` usa ese `null` y aparece un `NullPointerException` que no explica nada.
> **Cómo mejorarlo:** declarar `throws SQLException` en `establecerConexion()` y dejar que el `catch` del ejemplo anterior muestre el mensaje.

> **Se guardan alumnos sin nombre.** `CAlumnos.java`, líneas 46 y 47.
> **Por qué está mal:** no se revisan los campos, y la tabla tampoco lo impide.
> **Cómo mejorarlo:** validar con `getText().trim().isEmpty()` antes de guardar y declarar las columnas `NOT NULL`.

> **El script SQL falla en Linux.** [Base prueba.sql](Base%20prueba.sql), las líneas de `UPDATE` y `DELETE`.
> **Por qué está mal:** la tabla se llama `Alumnos`, pero las condiciones usan `alumnos.id`. En Linux, MySQL distingue mayúsculas en los nombres de tabla.
> **Cómo mejorarlo:** quitar el prefijo, que no hace falta con una sola tabla: `WHERE id = 1`.

### Qué falta para completar el CRUD

La [sección de JDBC de la guía](../../Guia%20de%20estudio%20-%20Teoria.md#9-conexión-a-mysql-con-jdbc) tiene una clase con las cuatro operaciones, lista para conectar con los botones y la tabla.

### Mejoras opcionales

- El mensaje "Se conecto correctamente el alumno" debería decir que se guardó.
- `InsertarAlumno` recibe campos de Swing. Si recibe dos `String`, se puede usar y probar sin la ventana.

[Volver a la materia](../../../README.md)
