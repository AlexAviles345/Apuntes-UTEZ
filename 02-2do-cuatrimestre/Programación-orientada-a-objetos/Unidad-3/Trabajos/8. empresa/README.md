# Jerarquía de empleados de una empresa

Simulación en consola de una empresa con cuatro puestos. Cada puesto tiene su menú, y sus acciones afectan a los demás.

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Clase base con los datos de todo empleado | [Empleado.java](EmpresaNissan/src/empresanissan/Empleado.java) | Cumple |
| Cuatro puestos que heredan de ella | `AyudanteGeneral`, `Supervisor`, `Gerente` y `DirectorEjecutivo` | Cumple |
| Asignar tareas y evaluar al ayudante | [Supervisor.java](EmpresaNissan/src/empresanissan/Supervisor.java) | Cumple parcialmente |
| Ascender, despedir y dar de alta en el seguro | [Gerente.java](EmpresaNissan/src/empresanissan/Gerente.java) y [DirectorEjecutivo.java](EmpresaNissan/src/empresanissan/DirectorEjecutivo.java) | Cumple parcialmente |
| Cubrir la vacante cuando alguien renuncia | [EmpresaNissan.java](EmpresaNissan/src/empresanissan/EmpresaNissan.java) | No cumple |
| Jubilar a un empleado | `jubilacion()` en `Empleado` | No cumple |

## Cómo funciona

```mermaid
classDiagram
    class Empleado {
        <<abstract>>
        #String idEmpleado
        #String status
        #String nombre
        #String puesto
        #double salario
        +renunciar()
        +jubilacion()
        +pasarDatosAscenso() String[]
        +recibirDatosAscenso(String[])
        +consultarOpciones()* String[]
    }
    class AyudanteGeneral {
        -String tarea
        -String desempeño
        +Trabajar()
    }
    class Supervisor {
        +definirTareaAyudante(String) String
        +evaluarDesempeñoAyudante(String) String
    }
    class Gerente {
        +promocion(AyudanteGeneral)
        +despedir(String) String
        +darDeAltaSeguroSocial(String) String
    }
    class DirectorEjecutivo {
        +promocion(String, String)
        +despedir(String)
    }
    Empleado <|-- AyudanteGeneral
    Empleado <|-- Supervisor
    Empleado <|-- Gerente
    Empleado <|-- DirectorEjecutivo
```

1. Hay una variable por puesto. Si vale `null`, el puesto está vacante y el programa pide los datos de una persona nueva.
2. `consultarOpciones()` es abstracto: cada puesto devuelve su propia lista y `desplegarOpciones()` la muestra. Un solo método dibuja los cuatro menús.
3. En un ascenso, los datos salen de un objeto con `pasarDatosAscenso()` y entran en otro con `recibirDatosAscenso()`.

El salario del ayudante depende de su tarea y de su desempeño:

| Tarea | Base | Bueno | Regular | Malo |
|---|---|---|---|---|
| Mantenimiento de la maquinaria | $1,500 | $1,600 | $1,500 | $1,300 |
| Manipulación de materiales | $1,800 | $1,900 | $1,800 | $1,600 |
| Asistencia en la línea de producción | $2,000 | $2,100 | $2,000 | $1,800 |

## Ejecución

```bash
javac -encoding UTF-8 -d out EmpresaNissan/src/empresanissan/*.java
java -cp out empresanissan.EmpresaNissan
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los menús, los datos y los salarios funcionan. Las renuncias con otros empleados activos detienen el programa.
**Comprobado con:** ejecución de los cuatro menús, con puestos ocupados y vacantes.

### Lo que está bien

- La clase abstracta reúne los datos comunes y obliga a cada puesto a definir su menú.
- Antes de ascender se revisa que el puesto superior esté libre.
- El supervisor que renuncia sí es reemplazado por el ayudante.

### Errores y cómo corregirlos

> **El programa se detiene cuando renuncia el gerente y hay un ayudante.** [EmpresaNissan.java](EmpresaNissan/src/empresanissan/EmpresaNissan.java), línea 258.
> **Por qué está mal:** la línea 251 deja `supervisor` en `null` y la 258 llama a `supervisor.recibirDatosAscenso(...)`. No hay objeto que reciba los datos, así que se lanza `NullPointerException`.
> **Cómo mejorarlo:** crear el objeto del nuevo puesto antes de pasarle los datos.
>
> ```java
> gerente.renunciar();
> gerente = null;
> if (supervisor != null) {
>     gerente = new Gerente();
>     gerente.recibirDatosAscenso(supervisor.pasarDatosAscenso());
>     gerente.setPuesto("Gerente");
>     gerente.setSalario(5000);
>     supervisor = null;
> }
> if (ayudante != null) {
>     supervisor = new Supervisor();
>     supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
>     supervisor.setPuesto("Supervisor");
>     supervisor.setSalario(2500);
>     ayudante = null;
> }
> ```
>
> Con el cambio, el supervisor queda como gerente con $5,000 y el ayudante como supervisor con $2,500.

> **La renuncia del director tiene el mismo problema y además copia a la persona equivocada.** Líneas 424, 432 y 440.
> **Por qué está mal:** la línea 424 revisa que exista un gerente, pero toma los datos del supervisor. Si no hay supervisor, el programa se detiene. Las líneas 432 y 440 usan un puesto que se acaba de poner en `null`.
> **Cómo mejorarlo:** usar `gerente.pasarDatosAscenso()` en la 424 y aplicar el mismo patrón: vaciar el puesto, crear el objeto y copiar los datos.

> **Evaluar sin ayudante detiene el programa.** Línea 133.
> **Por qué está mal:** se llama a `ayudante.getNombre()` sin revisar si hay ayudante. La opción de asignar tarea, unas líneas antes, sí lo revisa.
> **Cómo mejorarlo:** usar la misma condición `if (ayudante != null)`.

> **La persona jubilada sigue trabajando.** [Empleado.java](EmpresaNissan/src/empresanissan/Empleado.java), línea 101.
> **Por qué está mal:** `jubilacion()` guarda el texto `"Estatus"` como estado. El menú solo considera libre un puesto si el estado es `"Inactivo"`.
> **Cómo mejorarlo:** asignar `"Inactivo"`. Así, el siguiente ingreso pide los datos de una persona nueva.

> **Después de un ascenso el puesto es `null` y el salario no cambia.** `EmpresaNissan.java`, líneas 217, 348 y 364.
> **Por qué está mal:** `pasarDatosAscenso()` copia el salario anterior y no incluye el puesto. Un ayudante ascendido aparece con `Puesto: null` y $1,600.
> **Cómo mejorarlo:** llamar a `setPuesto` y `setSalario` después de copiar los datos. Es mejor hacerlo en el constructor de cada clase hija, para no repetirlo en cada ascenso.

> **El director ve dos veces el menú de información al consultar al gerente.** Línea 335.
> **Por qué está mal:** hay cuatro opciones, pero el ciclo se repite cuando la opción es mayor que 3.
> **Cómo mejorarlo:** cambiar la condición a `opcVer > 4`.

### Mejoras opcionales

- `AyudanteGeneral`, `Gerente` y `DirectorEjecutivo` declaran otro atributo `puesto` que oculta el heredado. `getPuesto()` nunca lo usa. Conviene borrarlo.
- La opción 5 muestra "Opcion incorrecta" antes de salir. Agrega un `case 5` con `break`.
- Un solo `Scanner` para todo el programa evita que varios lectores compitan por la misma entrada.
- `main` tiene más de 400 líneas. Un método por menú facilita leerlo.
- Los estados quedarían más seguros con un `enum`: un texto como `"Estatus"` no compilaría.

## Conceptos para repasar

- [Herencia y polimorfismo en código](../../Guia%20de%20estudio%20-%20Teoria.md#4-herencia-y-polimorfismo-en-código)
- [Clases abstractas e interfaces](../../Guia%20de%20estudio%20-%20Teoria.md#5-clases-abstractas-e-interfaces)
- [Excepciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)

[Volver a los trabajos](../README.md)
