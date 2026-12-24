# Clase Fecha

Programa que guarda una fecha y permite cambiarla, adelantarla, mostrarla o reiniciarla desde un menú. Es la primera clase propia de la unidad con atributos, constructor y métodos.

## Objetivo

El objetivo se deduce del menú y de los métodos.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Crear la fecha con un valor inicial | Constructor de `Fecha` | Cumple |
| Reiniciar y mostrar la fecha | `reiniciarFecha()` y `visualizarFecha()` | Cumple |
| Cambiar a una fecha posterior | `setFecha()` y validaciones del menú | Cumple parcialmente |
| Avanzar días, meses y años | `avanzarFecha()`, `calcularDias()` y `calcularMeses()` | Cumple parcialmente |

## Cómo funciona

```mermaid
classDiagram
    class Fecha {
        ~int dia
        ~int mes
        ~int año
        ~int diaDefault
        ~int mesDefault
        ~int añoDefault
        ~String[] meses
        ~int[] numDiasMes
        +Fecha(int, int, int)
        +setFecha(int, int, int)
        +reiniciarFecha()
        +avanzarFecha(int, int, int)
        +visualizarFecha()
        +rangoCorrecto(int, int, int, String) boolean
        +calcularDias(int)
        +calcularMeses(int)
    }
    class TrabajoFechas {
        +main(String[])
    }
    TrabajoFechas --> Fecha
```

[TrabajoFechas.java](TrabajoFechas/src/trabajofechas/TrabajoFechas.java) muestra el menú y valida los datos. [Fecha.java](TrabajoFechas/src/trabajofechas/Fecha.java) guarda el estado y hace los cálculos.

**Avanzar días.** `numDiasMes` tiene los días de cada mes. Si la suma rebasa el mes actual, se descuentan esos días, se pasa al siguiente mes y se repite. Al pasar de diciembre se suma un año:

```text
La fecha se ha reiniciado al 1 de enero de 1900
Avanzar 366 días
Has avanzado hasta el 2 de enero de 1901
```

## Ejecución

Desde esta carpeta, con Java 8 o posterior:

```bash
javac -encoding UTF-8 -d out TrabajoFechas/src/trabajofechas/*.java
java -cp out trabajofechas.TrabajoFechas
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación y ejecución avanzando 0, 1, 31 y 366 días, 25 meses, y cambios de fecha a fin de mes y en año bisiesto.

### Lo que está bien

- El menú queda separado de la clase que hace los cálculos.
- `reiniciarFecha()` se usa también en el constructor, así que no se repite código.
- Avanzar muchos días cruza bien los meses y los años.

### Errores y cómo corregirlos

> **Puede quedar en una fecha que no existe.** [Fecha.java](TrabajoFechas/src/trabajofechas/Fecha.java), líneas 91 a 106.
> **Por qué está mal:** al avanzar meses no se revisa el día. Desde el 31 de enero, avanzar un mes da «31 de febrero de 1900».
> **Cómo mejorarlo:** ajustar el día al último del nuevo mes, después de sumar meses y años.
>
> ```java
> dia = Math.min(dia, numDiasMes[mes - 1]);
> ```

> **No reconoce los años bisiestos.** [Fecha.java](TrabajoFechas/src/trabajofechas/Fecha.java), línea 16.
> **Por qué está mal:** febrero siempre tiene 28 días. El 29 de febrero de 2024 se rechaza, y del 28 de febrero de 2024 se pasa al 1 de marzo.
> **Cómo mejorarlo:** calcular los días del mes con el año. Un año es bisiesto si es divisible entre 4, excepto los que terminan en 00, que deben ser divisibles entre 400.
>
> ```java
> private int diasDelMes(int mes, int año) {
>     boolean bisiesto = (año % 4 == 0 && año % 100 != 0) || año % 400 == 0;
>     return (mes == 2 && bisiesto) ? 29 : numDiasMes[mes - 1];
> }
> ```

> **Una opción equivocada cierra el programa.** [TrabajoFechas.java](TrabajoFechas/src/trabajofechas/TrabajoFechas.java), líneas 91 a 94.
> **Por qué está mal:** el ciclo solo sigue si la opción está entre 1 y 4. Escribir 9 por error termina el programa.
> **Cómo mejorarlo:** usar `case 5` para salir, `default` para avisar del error y `while (opc != 5)`.

### Mejoras opcionales

- Los atributos no tienen modificador de acceso, así que cualquier clase del paquete puede cambiar `fecha.mes` a 50. Conviene que sean `private` y tengan getters.
- `rangoCorrecto` no depende de la fecha. Puede ser `static` y estar en la clase del menú.
- En un programa real se usa [LocalDate](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html), que ya resuelve bisiestos y fin de mes: `LocalDate.of(1900, 1, 31).plusMonths(1)` da el 28 de febrero.

## Conceptos para repasar

- [Construir una clase](../../Guia%20de%20estudio%20-%20Teoria.md#1-construir-una-clase)
- [Getters, setters y encapsulamiento](../../Guia%20de%20estudio%20-%20Teoria.md#2-encapsulamiento-en-la-práctica)

[Volver a los trabajos](../README.md)
