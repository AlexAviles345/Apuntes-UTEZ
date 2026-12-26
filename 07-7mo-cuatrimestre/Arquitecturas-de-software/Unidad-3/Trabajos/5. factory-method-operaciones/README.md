# Factory Method: operaciones

Pide diez números y muestra su mediana, moda y media, y la lista al revés. Cada operación la crea una fábrica.

## Objetivo

Practicar el patrón [Factory Method](../../Guia%20de%20estudio%20-%20Teoria.md#factory-method) con varias operaciones. El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Una fábrica por operación | `FabricaMedia`, `FabricaMediana`, `FabricaModa`, `FabricaInversor` | Cumple |
| Interfaz común | `Operacion` | Cumple parcialmente: el inversor no la usa |
| Calcular media, mediana y moda | `Media`, `Mediana`, `Moda` | Cumple |
| Invertir la lista | `Inversor` | No cumple: invierte la lista ya ordenada |

## Cómo funciona

```mermaid
classDiagram
    class FabricaCalcular {
        <<abstract>>
        +iniciar() Operacion
    }
    class Operacion {
        <<interface>>
        +iniciar(int[] numeros) Object
    }
    FabricaCalcular <|-- FabricaMedia
    FabricaCalcular <|-- FabricaMediana
    FabricaCalcular <|-- FabricaModa
    FabricaCalcular <|-- FabricaInversor
    Operacion <|.. Media
    Operacion <|.. Mediana
    Operacion <|.. Moda
    Operacion <|.. Inversor
    FabricaMedia ..> Media : crea
    FabricaMediana ..> Mediana : crea
    FabricaModa ..> Moda : crea
    FabricaInversor ..> Inversor : crea
```

## Ejecución

```bash
cd FactoryMethodOperaciones/src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out Main
```

Con los números `5 3 3 9 1 0 3 7 8 2`:

```text
Mediana: 3.0
Moda: [3]
Media: 4.1
Lista de numeros invertida: 9, 8, 7, 5, 3, 3, 3, 2, 1, 0,
```

La lista invertida debería ser `2, 8, 7, 3, 0, 1, 9, 3, 3, 5`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Java 21, con los números del ejemplo y con una lista de tres números.

### Lo que está bien

- Agregar una operación no cambia las que ya existen: se crean una clase y su fábrica.
- La moda devuelve una lista, porque puede haber varios números empatados.

### Errores y cómo corregirlos

> **La lista invertida sale ordenada de mayor a menor.** [Mediana.java](FactoryMethodOperaciones/src/Mediana.java#L6), línea 6.
> **Por qué está mal:** `Arrays.sort` cambia el arreglo original. Cuando el inversor lo recibe, ya no está en el orden en que se escribió.
> **Cómo mejorarlo:** ordenar una copia: `int[] copia = numeros.clone();` y `Arrays.sort(copia);`.

> **Con una cantidad impar de números, el programa falla.** [Mediana.java](FactoryMethodOperaciones/src/Mediana.java#L11), línea 11, y [Main.java](FactoryMethodOperaciones/src/Main.java#L35), línea 35.
> **Por qué está mal:** en ese caso la mediana devuelve un entero, y `main` lo convierte a `double`: `ClassCastException`. Hoy no ocurre porque siempre se piden diez.
> **Cómo mejorarlo:** que cada operación indique qué devuelve, en lugar de usar `Object`:
>
> ```java
> interface Operacion<T> {
>     T ejecutar(int[] numeros);
> }
>
> class Mediana implements Operacion<Double> { … }
> class Moda implements Operacion<List<Integer>> { … }
> ```
>
> Así el compilador detecta el error y ya no hacen falta conversiones.

> **El inversor no cumple su interfaz.** [Inversor.java](FactoryMethodOperaciones/src/Inversor.java#L7-L9), líneas 7 a 9, y [Main.java](FactoryMethodOperaciones/src/Main.java#L27), línea 27.
> **Por qué está mal:** `iniciar()` devuelve un objeto vacío y el trabajo está en `invertir()`. Para usarlo, `main` tiene que saber qué clase es, y eso es justo lo que la fábrica debía evitar.
> **Cómo mejorarlo:** pasar el contenido de `invertir()` a `iniciar()`.

### Mejoras opcionales

- Cambiar los nombres: `iniciar()` se usa para crear y también para calcular. `crear()` y `calcular()` son más claros.
- Quitar la coma final de la lista, por ejemplo con `Arrays.toString()`.
- Usar una sola fábrica que reciba el nombre de la operación. Una clase por cada `new` es mucho código para algo tan simple.

## Conceptos para repasar

- Modificar un arreglo recibido como parámetro
- Genéricos
- `ClassCastException`

[Volver a los trabajos](../README.md)
