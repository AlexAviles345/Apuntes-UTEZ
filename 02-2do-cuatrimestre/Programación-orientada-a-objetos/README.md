# Programación orientada a objetos

La materia parte de los cuatro pilares de la programación orientada a objetos, repasa el lenguaje Java y los une en programas con varias clases, ventanas y una base de datos.

**Cuatrimestre:** 2do
**Tecnologías:** Java, JavaFX, Swing y MySQL

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Paradigma orientado a objetos | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajo](Unidad-1/Trabajos/1.%20representacion-de-clases/README.md) · [Examen](Unidad-1/Examenes/1.%20herencia/README.md) |
| 2 | Fundamentos del lenguaje Java | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Clases, colecciones, interfaces gráficas y MySQL | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Apunte](Unidad-3/Apuntes/1.%20crud-java-mysql/README.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 1 a 3 | Proyecto integrador | [Joyería](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Representación de clases](Unidad-1/Trabajos/1.%20representacion-de-clases/README.md) | Pasar de un problema a sus clases | Cumple parcialmente |
| 1 | [Herencia y polimorfismo](Unidad-1/Examenes/1.%20herencia/README.md) | Examen de recuperación | Cumple parcialmente |
| 2 | [Primeros programas](Unidad-2/Trabajos/1.%20primeros-programas/README.md) | Entrada de datos, `if` y `switch` | Cumple parcialmente |
| 2 | [Condicionales y métodos](Unidad-2/Trabajos/2.%20condicionales-y-metodos/README.md) | Condiciones encadenadas y separación en métodos | Cumple parcialmente |
| 2 | [Ciclos](Unidad-2/Trabajos/3.%20ciclos/README.md) | `for`, `do-while` y números aleatorios | Cumple parcialmente |
| 2 | [Cadenas de caracteres](Unidad-2/Trabajos/4.%20cadenas/README.md) | Recorrer, invertir y reemplazar texto | Cumple parcialmente |
| 2 | [Ecuaciones y números](Unidad-2/Trabajos/5.%20ecuaciones-y-numeros/README.md) | Clases `Math` y `Random`, precisión numérica | Cumple parcialmente |
| 3 | [Clase Fecha](Unidad-3/Trabajos/1.%20fechas/README.md) | Atributos, constructor y métodos | Cumple parcialmente |
| 3 | [Clase Persona](Unidad-3/Trabajos/2.%20persona/README.md) | Encapsulamiento y métodos estáticos | Cumple parcialmente |
| 3 | [Videojuego](Unidad-3/Trabajos/3.%20videojuego/README.md) | Objetos que interactúan por turnos | Cumple parcialmente |
| 3 | [Suma con JavaFX](Unidad-3/Trabajos/4.%20suma-javafx/README.md) | Primera ventana | Cumple |
| 3 | [Calculadora con JavaFX](Unidad-3/Trabajos/5.%20calculadora-javafx/README.md) | Botones, controlador y formato de números | Cumple parcialmente |
| 3 | [Herencia](Unidad-3/Trabajos/6.%20herencia/README.md) | Clases abstractas, sobrecarga y polimorfismo | Cumple parcialmente |
| 3 | [Salario de un empleado](Unidad-3/Trabajos/7.%20salario-empleado/README.md) | Herencia con una ventana | Cumple parcialmente |
| 3 | [Empresa](Unidad-3/Trabajos/8.%20empresa/README.md) | Jerarquía de cuatro puestos | Cumple parcialmente |
| 3 | [Tienda](Unidad-3/Trabajos/9.%20tienda/README.md) | `ArrayList`, existencias y saldo | Cumple parcialmente |
| 3 | [CRUD con Java y MySQL](Unidad-3/Apuntes/1.%20crud-java-mysql/README.md) | JDBC y variables de entorno | Cumple parcialmente |
| 1 a 3 | [Joyería](Proyecto-integrador/README.md) | Aplicación completa con JavaFX | Cumple parcialmente |

## Cómo ejecutar los programas

Cada README indica sus comandos. Todos necesitan un JDK, que incluye `javac` y `java`.

- **Consola.** Compila los archivos `.java` del proyecto y ejecuta la clase que tiene `main`.
- **JavaFX.** Java 8 de Oracle ya lo incluye. Desde Java 11 se descarga de [openjfx.io](https://openjfx.io/) y se indica su carpeta `lib` al compilar y ejecutar.
- **MySQL.** El CRUD necesita el servidor, el conector para Java y las variables de `.env.example`.

Los proyectos con `pom.xml` también se pueden abrir con Maven o desde el IDE.
