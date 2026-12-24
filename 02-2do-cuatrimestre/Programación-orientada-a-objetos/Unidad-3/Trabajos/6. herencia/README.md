# Herencia

Cuatro proyectos cortos para practicar herencia, clases abstractas, sobrecarga y polimorfismo.

| Proyecto | Qué practica | Estado |
|---|---|---|
| [Herencia2](Herencia2/src/main/java/poo/herencia2) | Jerarquía de vehículos | No compila |
| [Figuras - 5 de marzo](Figuras%20-%205%20de%20marzo/src/main/java/poo/main) | Clase abstracta con tres figuras | No compila |
| [Figuras - 11 de marzo](Figuras%20-%2011%20de%20marzo/src/main/java/poo/main) | Sobrecarga y método abstracto | Cumple |
| [Barcos](Barcos/src/poo) | Polimorfismo con un arreglo | Cumple |

## Objetivo

El objetivo se deduce del código: crear una clase base con lo común y clases hijas que agreguen o cambien comportamiento.

## Cómo funciona

### Figuras

```mermaid
classDiagram
    class ObjGeometrico {
        <<abstract>>
        #double px
        #double py
        +imprimirCentro()
        +escribir(int)
        +escribir(String)
        +calcularPerimetro()* double
    }
    class Circulo {
        -double radio
        +area() double
        +escribir(String, int)
    }
    class Cuadrado {
        -double l
        +area() double
    }
    class Triangulo {
        -double base
        -double altura
        +area() double
    }
    ObjGeometrico <|-- Circulo
    ObjGeometrico <|-- Cuadrado
    ObjGeometrico <|-- Triangulo
```

- `ObjGeometrico` guarda el centro, que toda figura tiene. Cada hija guarda sus propias medidas.
- `calcularPerimetro()` es abstracto: la clase base obliga a tenerlo, pero no sabe calcularlo.
- `escribir` está **sobrecargado**. Java elige la versión según los argumentos.

`Triangulo` solo existe en la versión del 5 de marzo.

### Barcos

`Velero` y `DeVapor` heredan de `Barco` y cambian su método `alarma()`. El programa guarda ambos en un arreglo de `Barco`:

```text
Se crea parte de un barco
Se crea parte de un velero
Se crea parte de un barco
Se crea parte del barco de vapor
S.O.S desde un velero
S.O.S desde un barco de vapor
```

La salida muestra dos reglas de la herencia:

1. El constructor de la clase padre se ejecuta antes que el de la hija.
2. Aunque el arreglo es de `Barco`, se ejecuta el método de la clase real de cada objeto. Eso es polimorfismo.

## Ejecución

```bash
javac -encoding UTF-8 -d out Barcos/src/poo/*.java
java -cp out poo.POO
```

```bash
javac -encoding UTF-8 -d out "Figuras - 11 de marzo"/src/main/java/poo/main/*.java
java -cp out poo.main.Main
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Dos de los cuatro proyectos funcionan.
**Comprobado con:** compilación de los cuatro proyectos y ejecución de los dos que compilan.

### Lo que está bien

- La clase base reúne solo lo que comparten todas las figuras.
- Las hijas llaman a `super(...)` para inicializar el centro en lugar de repetir ese código.
- `Barcos` usa el tipo de la clase padre en el arreglo, que es la forma de aprovechar el polimorfismo.

### Errores y cómo corregirlos

> **Figuras del 5 de marzo no compila.** [Main.java](Figuras%20-%205%20de%20marzo/src/main/java/poo/main/Main.java), líneas 24, 25 y 27.
> **Por qué está mal:** las variables son de tipo `ObjGeometrico` y esa clase no declara `area()`. El compilador solo permite llamar a métodos que existen en el tipo de la variable, aunque el objeto real sí los tenga.
> **Cómo mejorarlo:** declararlo como método abstracto en [ObjGeometrico.java](Figuras%20-%205%20de%20marzo/src/main/java/poo/main/ObjGeometrico.java), igual que el perímetro.
>
> ```java
> abstract public double area();
> ```
>
> Con esa línea el proyecto compila y muestra las áreas 1256.64 y 529.0.

La versión del 11 de marzo evita el error de otra forma: declara las variables como `Circulo` y `Cuadrado`. Compila, pero ya no puede tratar a todas las figuras por igual, por ejemplo en un arreglo que sume sus áreas. El método abstracto es mejor solución.

> **Herencia2 no compila.** [Auto.java](Herencia2/src/main/java/poo/herencia2/Auto.java), línea 22, y [Bicicleta.java](Herencia2/src/main/java/poo/herencia2/Bicicleta.java), línea 14.
> **Por qué está mal:** llaman a un constructor de `Vehiculo` con ocho parámetros que no existe. Además, `Moto` no hereda de `Vehiculo` y `Bicicleta` pide placa y gasolina, que no le corresponden.
> **Cómo mejorarlo:** poner en `Vehiculo` solo lo que comparten todos y crear una clase intermedia para los que tienen motor.

```mermaid
classDiagram
    class Vehiculo {
        #int numRuedas
        #int numAsientos
        #double velocidad
    }
    class VehiculoMotor {
        #String placa
        #double capacidadGasolina
    }
    Vehiculo <|-- Bicicleta
    Vehiculo <|-- VehiculoMotor
    VehiculoMotor <|-- Auto
    VehiculoMotor <|-- Moto
```

Cada constructor recibe sus datos y pasa los demás a su padre:

```java
public VehiculoMotor(int numRuedas, int numAsientos, double velocidad,
                     String placa, double capacidadGasolina) {
    super(numRuedas, numAsientos, velocidad);
    this.placa = placa;
    this.capacidadGasolina = capacidadGasolina;
}
```

> **El perímetro del triángulo solo sirve para triángulos equiláteros.** [Triangulo.java](Figuras%20-%205%20de%20marzo/src/main/java/poo/main/Triangulo.java), línea 27.
> **Por qué está mal:** calcula `base * 3`, que supone tres lados iguales. La clase recibe base y altura, y con esos datos no se conocen los otros lados.
> **Cómo mejorarlo:** pedir los tres lados en el constructor y sumarlos.

### Mejoras opcionales

- El texto "Centro del triangulo" muestra el centro del círculo (línea 19 en la versión del 5 de marzo y 17 en la del 11).
- `Math.PI` es más preciso que `3.1416`.
- Agrega `@Override` a `alarma()` en `Velero` y `DeVapor`. Si el nombre tiene un error, el compilador avisa.

## Conceptos para repasar

- [Herencia y polimorfismo en código](../../Guia%20de%20estudio%20-%20Teoria.md#4-herencia-y-polimorfismo-en-código)
- [Clases abstractas e interfaces](../../Guia%20de%20estudio%20-%20Teoria.md#5-clases-abstractas-e-interfaces)

[Volver a los trabajos](../README.md)
