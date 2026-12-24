# Tarea integradora: registro de alumnos

Programa de consola que registra nombre, edad y calificación de un grupo, y los muestra en una tabla. Reúne lo visto en la materia: variables, condicionales, ciclos, arreglos y métodos.

## Objetivo

El objetivo se deduce del menú y de los comentarios del programa.

| Requisito | Versión 1 | Versión 2 |
|---|---|---|
| Definir el tamaño del grupo | Cumple | Cumple |
| Agregar alumnos y avisar si el grupo está lleno | Cumple | Cumple |
| Validar edad de 1 a 100 y calificación de 0 a 10 | Cumple | Cumple |
| Rechazar un nombre vacío | Cumple parcialmente | No cumple |
| Buscar un alumno por nombre | Cumple | Cumple |
| Mostrar todos en una tabla | Cumple parcialmente | Cumple parcialmente |
| Actualizar los datos de un alumno | No incluido | Cumple |

- [Version 1](Version%201/TareaIntegradora/src/Alumnos.java): agregar, buscar y mostrar.
- [Version 2](Version%202/TareaIntegradora/src/Alumnos.java): añade la opción de actualizar.

## Cómo funciona

```mermaid
flowchart TD
    A["Pedir tamaño del grupo"] --> B["Mostrar menú"]
    B --> C{"Opción"}
    C -- "1" --> D["Buscar posición vacía y guardar"]
    C -- "2" --> E["Buscar por nombre"]
    C -- "3" --> F["Construir la tabla"]
    C -- "4" --> G["Buscar y actualizar"]
    C -- "5" --> H(["Salir"])
    D --> B
    E --> B
    F --> B
    G --> B
```

Los datos están en tres arreglos paralelos. La posición `i` de `nombres`, `edades` y `calificaciones` corresponde al mismo alumno.

| Método | Función |
|---|---|
| `posicionVacia()` | Encuentra el primer lugar libre, o devuelve `-1` si el grupo está lleno |
| `construirTabla()` | Calcula el ancho de las columnas y arma los renglones |
| `crearLineasHorizontales()` | Dibuja las líneas de la tabla |
| `crearRenglonTabla()` | Completa cada celda con espacios |

El ancho se adapta al nombre más largo, así que la tabla queda alineada:

```text
-------------------------------------------
|  Nombre     |  Edad  |  Calificacion  |
-------------------------------------------
|  Ana Lopez  |  20    |  9.5           |
|  Luis       |  21    |  8.0           |
-------------------------------------------
```

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java "Version 2/TareaIntegradora/src/Alumnos.java"
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución de todas las opciones, grupo lleno, valores fuera de rango, nombre vacío, grupo de tamaño 0, texto en lugar de número y calificaciones con muchos decimales.

### Lo que está bien

- Los datos no válidos se vuelven a pedir con un mensaje claro.
- La búsqueda no distingue mayúsculas de minúsculas.
- La tabla está separada del menú en métodos propios.
- La versión 2 permite conservar el nombre al actualizar.

### Errores y cómo corregirlos

> **La validación del nombre no es confiable.** [Versión 1](Version%201/TareaIntegradora/src/Alumnos.java), líneas 43 a 45.
> **Por qué está mal:** hay dos problemas. `nombres[pos] == ""` compara objetos y no textos, por lo que con Java 8 acepta un nombre vacío. Con versiones recientes sí lo rechaza, pero al repetir el ciclo se ejecuta otra vez `leer.nextLine()` y se pierde el primer nombre que se escribe. La versión 2 eliminó la validación.
> **Cómo mejorarlo:** consumir el salto de línea una sola vez, antes del ciclo, y usar `isBlank()`.
>
> ```java
> leer.nextLine();
> do {
>     System.out.print("\nIngrese el nombre del alumno: ");
>     nombres[pos] = leer.nextLine();
>     if (nombres[pos].isBlank())
>         System.out.println("Nombre no valido");
> } while (nombres[pos].isBlank());
> ```

> **La tabla se desalinea con una calificación larga.** [Versión 1](Version%201/TareaIntegradora/src/Alumnos.java), línea 160, y [versión 2](Version%202/TareaIntegradora/src/Alumnos.java), línea 219.
> **Por qué está mal:** al medir la columna de calificaciones, guarda el ancho en `mayorE`, que es el de la edad.
> **Cómo mejorarlo:** cambiar la variable.
>
> ```java
> mayorC = String.valueOf(calificaciones[i]).length();
> ```

> **Un grupo de 0 alumnos detiene el programa.** Opción «Mostrar alumnos» en ambas versiones.
> **Por qué está mal:** `nombres[0]` no existe si el arreglo está vacío. Con un tamaño negativo falla al crear los arreglos.
> **Cómo mejorarlo:** pedir de nuevo el tamaño mientras sea menor que 1.

> **Escribir letras donde se espera un número termina el programa.** Todas las lecturas con `nextInt()` y `nextDouble()`.
> **Por qué está mal:** lanza `InputMismatchException` y se pierden los alumnos registrados.
> **Cómo mejorarlo:** comprobar con `leer.hasNextInt()` antes de leer y descartar el texto con `leer.next()`.

### Mejoras opcionales

> **La búsqueda está escrita dos veces.** [Versión 2](Version%202/TareaIntegradora/src/Alumnos.java), opciones 2 y 4.
> **Por qué conviene cambiarlo:** cualquier corrección se tendría que hacer en ambos lugares.
> **Cómo mejorarlo:** crear un método que devuelva la posición, o `-1` si no existe.
>
> ```java
> static int buscarAlumno(String nombre) {
>     for (int i = 0; i < nombres.length; i++) {
>         if (nombres[i] != null && nombres[i].equalsIgnoreCase(nombre)) {
>             return i;
>         }
>     }
>     return -1;
> }
> ```

- Si dos alumnos tienen el mismo nombre, solo se puede consultar el primero. Un número de registro los distinguiría.
- Una clase `Alumno` con nombre, edad y calificación evitaría mantener tres arreglos sincronizados. Es el siguiente paso natural después de [Introducción a POO](../2.%20introduccion-a-poo/README.md).
- `encabezadoTabla` es una variable compartida que cambia dentro de un método. Construir el encabezado aparte haría más fácil seguir el programa.

## Conceptos para repasar

- [Arreglos y matrices](../../Guia%20de%20estudio%20-%20Teoria.md#8-arreglos-y-matrices)
- [Métodos](../../Guia%20de%20estudio%20-%20Teoria.md#9-métodos)
- [Los textos se comparan con equals](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#los-textos-se-comparan-con-equals)

[Volver a los trabajos](../README.md)
