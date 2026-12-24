# Introducción a POO

Tres clases de animales que comparten características y responden de forma distinta a la misma acción.

## Objetivo

Crear objetos, usar herencia y agregar un `Animal` propio al programa principal. El objetivo se deduce del código y sus comentarios.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Clase base con datos y acciones comunes | [Animal.java](POO/src/Animal.java) | Cumple |
| Clases que la extienden | [Dog.java](POO/src/Dog.java) y [Cat.java](POO/src/Cat.java) | Cumple |
| Agregar un objeto `Animal` | [App.java](POO/src/App.java), líneas 15 a 18 | Cumple |

## Cómo funciona

```mermaid
classDiagram
    class Animal {
        -String name
        -int age
        +getName() String
        +getAge() int
        +makeSound() void
        +eat() void
    }
    class Dog {
        -String breed
        +makeSound() void
    }
    class Cat {
        -String color
        +makeSound() void
    }
    Animal <|-- Dog
    Animal <|-- Cat
```

`Dog` y `Cat` no vuelven a escribir `eat()` ni `getName()`, porque los heredan. Solo redefinen `makeSound()`:

```text
Balto Esta comiendo          <- método heredado de Animal
Balto it´s barking           <- método propio de Dog
Garfield it's meowing        <- método propio de Cat
Firulais Esta emitiendo un sonido   <- método original de Animal
```

## Ejecución

Como hay varios archivos, primero se compilan juntos:

```bash
javac -encoding UTF-8 -d out POO/src/*.java
java -cp out App
```

`java App.java` directamente no encuentra las otras clases en Java 21 y versiones anteriores.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación sin avisos y ejecución del programa.

### Lo que está bien

- Los atributos son privados y se leen con métodos.
- `super(name, age)` evita repetir el trabajo del constructor de `Animal`.
- `@Override` protege contra errores al escribir el nombre del método.

### Mejoras opcionales

> **`breed` y `color` se guardan, pero nunca se usan.** [Dog.java](POO/src/Dog.java), línea 2, y [Cat.java](POO/src/Cat.java), línea 2.
> **Por qué conviene cambiarlo:** al ser privados y no tener un método que los devuelva, no hay forma de consultarlos.
> **Cómo mejorarlo:** agregar un método de lectura.
>
> ```java
> public String getBreed() {
>     return breed;
> }
> ```

> **El polimorfismo no se aprecia por completo.** [App.java](POO/src/App.java), líneas 4 a 13.
> **Por qué conviene cambiarlo:** cada animal se trata por separado. La ventaja aparece al recorrerlos juntos.
> **Cómo mejorarlo:** guardar todos en un arreglo del tipo padre.
>
> ```java
> Animal[] animales = { myDog, myCat, myAnimal };
> for (Animal animal : animales) {
>     animal.makeSound();
> }
> ```

- Los mensajes mezclan español e inglés. Conviene elegir un idioma.
- En `it´s` se usa un acento agudo. El apóstrofo correcto es `'`.

## Conceptos para repasar

- [Programación orientada a objetos](../../Guia%20de%20estudio%20-%20Teoria.md#5-programación-orientada-a-objetos)

[Volver a los trabajos](../README.md)
