# Adapter: áreas

Calcula en centímetros cuadrados el área de un cuadrado y de un triángulo cuyas medidas se escriben en pulgadas.

## Objetivo

Practicar el patrón [Adapter](../../Guia%20de%20estudio%20-%20Teoria.md#adapter). El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Convertir pulgadas a centímetros | `AreaCuadrado`, `AreaTriangulo` | Cumple |
| Adaptar una clase incompatible | `ClienteAdapter` | No cumple: las clases ya eran compatibles |
| Mostrar las dos áreas | `Cliente` | No cumple: los resultados son incorrectos |

## Cómo funciona

```mermaid
classDiagram
    class ClienteCalculadora {
        <<interface>>
        +calcular() double
    }
    ClienteCalculadora <|.. AreaCuadrado
    ClienteCalculadora <|.. AreaTriangulo
    ClienteCalculadora <|.. ClienteAdapter
    ClienteAdapter o-- ClienteCalculadora
    Cliente ..> ClienteAdapter
```

`Cliente` pide las medidas, crea la figura, la mete en `ClienteAdapter` y llama a `calcular()`.

## Ejecución

```bash
cd AdapterAreas/src/main/java
javac -encoding UTF-8 -d ../../../out *.java
java -cp ../../../out Cliente
```

Con lado 10, base 6 y altura 4:

```text
Área de cuadrado de 10 pulgadas: 107.52666666666666 cm²
Área del triangulo de 10 pulgadas: 107.52666666666666 cm²
```

Lo correcto es **645.16 cm²** y **77.42 cm²**.

## Revisión del trabajo

**Resultado:** No cumple
**Comprobado con:** Java 21, con las medidas del ejemplo y el cálculo a mano.

### Lo que está bien

- La conversión de pulgadas a centímetros es correcta y usa una constante con nombre.
- Los atributos son `final`: una figura no cambia después de crearse.

### Errores y cómo corregirlos

> **El triángulo muestra el área del cuadrado.** [Cliente.java](AdapterAreas/src/main/java/Cliente.java#L25), línea 25.
> **Por qué está mal:** crea `clienteWrapper2`, pero imprime `clienteWrapper`.
> **Cómo mejorarlo:** usar `clienteWrapper2.calcular()`. Con nombres como `cuadrado` y `triangulo`, el error se nota más.

> **El área sale seis veces menor.** [ClienteAdapter.java](AdapterAreas/src/main/java/ClienteAdapter.java#L24), líneas 24, 38 y 43.
> **Por qué está mal:** divide el resultado entre 6 sin motivo. También cambia el signo de las medidas, pero al multiplicar dos negativos el resultado es igual, así que no sirve de nada.
> **Cómo mejorarlo:** quitar las dos operaciones. Un adaptador traduce, no cambia el resultado.

> **No adapta nada.** [ClienteAdapter.java](AdapterAreas/src/main/java/ClienteAdapter.java#L1-L7), líneas 1 a 7.
> **Por qué está mal:** recibe un `ClienteCalculadora` y entrega un `ClienteCalculadora`. Adapter se usa cuando la clase que ya existe tiene **otra** interfaz.
> **Cómo mejorarlo:** que la figura solo sepa de pulgadas y el adaptador haga la conversión:
>
> ```java
> interface FiguraEnPulgadas { double areaEnPulgadas(); }
>
> class AdaptadorPulgadas implements ClienteCalculadora {
>     private static final double CM2_POR_PULGADA2 = 2.54 * 2.54;
>     private final FiguraEnPulgadas figura;
>
>     AdaptadorPulgadas(FiguraEnPulgadas figura) { this.figura = figura; }
>
>     @Override
>     public double calcular() {
>         return figura.areaEnPulgadas() * CM2_POR_PULGADA2;
>     }
> }
> ```
>
> Con un cuadrado de 10 pulgadas da 645.16.

> **El texto siempre dice «10 pulgadas».** [Cliente.java](AdapterAreas/src/main/java/Cliente.java#L14), líneas 14 y 25.
> **Por qué está mal:** la medida la escribe quien usa el programa.
> **Cómo mejorarlo:** mostrar la variable: `"Área del cuadrado de " + lado + " pulgadas: "`.

### Mejoras opcionales

- Mostrar dos decimales con `String.format("%.2f", area)`.
- Rechazar medidas negativas o iguales a cero.
- Quitar los `instanceof`. Con el cambio anterior, el adaptador funciona con cualquier figura.
- Bajar la versión de Java en [pom.xml](AdapterAreas/pom.xml): pide la 22, y el código funciona desde la 16.

## Conceptos para repasar

- Interfaz esperada, clase existente y adaptador
- Diferencia entre Adapter y Decorator
- `instanceof` con variable

[Volver a los trabajos](../README.md)
