# Representación gráfica de clases

Diseño de las clases que participan cuando un cliente hace un pedido en un restaurante. Es un trabajo de diagramas, sin código, hecho en equipo.

## Objetivo

Elegir un escenario cotidiano, diseñar sus clases con atributos y métodos, y señalar dónde aparecen los pilares de la programación orientada a objetos.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Clases con atributos y métodos | `Cliente`, `Mesero` y `Cocinero` | Cumple |
| Abstracción | Solo se modelan los datos del pedido | Cumple parcialmente |
| Encapsulamiento | Atributos privados (`-`) y métodos públicos (`+`) | Cumple |
| Herencia | `Mesero` y `Cocinero` heredan de `Empleado` | Cumple |
| Polimorfismo | Tres objetos de `Cocinero` con distinta especialidad | No cumple |

## Cómo funciona

El pedido recorre cuatro mensajes entre los objetos:

```mermaid
sequenceDiagram
    participant C as Cliente
    participant M as Mesero
    participant K as Cocinero
    C->>M: hacerPedido()
    M->>K: informarAlCocinero()
    K->>M: entregarPlatilloMesero()
    M->>C: entregarPlatilloCliente()
```

El mesero y el cocinero comparten datos, por eso se agruparon en una superclase:

```mermaid
classDiagram
    class Empleado {
        -nombre
        -edad
        -añosDeExperiencia
        -uniforme
        -salario
        -horaDeDescanso
        +usarUtensilios()
        +limpiar()
    }
    class Mesero {
        -platillos
        -costoPlatillos
        -fechaHora
        -numeroPedido
        +informarAlCocinero()
        +entregarPlatilloCliente()
        +atenderCliente()
    }
    class Cocinero {
        -especialidad
        +realizarPlatillo()
        +entregarPlatilloMesero()
    }
    class Cliente {
        -nombre
        -numCliente
        +hacerPedido()
        +modificarPedido()
        +cancelarPedido()
    }
    Empleado <|-- Mesero
    Empleado <|-- Cocinero
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** revisión de los diagramas. No hay código que ejecutar.

### Lo que está bien

- La herencia pasa la prueba «es un»: un mesero es un empleado y un cocinero también.
- `Cliente` queda fuera de la jerarquía, porque no es un empleado.
- Todos los atributos son privados, así que el estado se protege.

### Errores y cómo corregirlos

> **El polimorfismo mostrado es en realidad instanciación.**
> **Por qué está mal:** se dibujaron tres cocineros con especialidades distintas: comida mexicana, repostería y pastas. Son tres objetos de la misma clase, y los tres ejecutan el mismo `realizarPlatillo()`. Lo que cambia es el dato, no el comportamiento.
> **Cómo mejorarlo:** buscar una acción que cada empleado haga a su manera. Por ejemplo, declarar `trabajar()` en `Empleado` y redefinirlo en cada subclase.

```mermaid
classDiagram
    class Empleado {
        +trabajar()
    }
    class Mesero {
        +trabajar() toma la orden
    }
    class Cocinero {
        +trabajar() prepara el platillo
    }
    Empleado <|-- Mesero
    Empleado <|-- Cocinero
```

Así, un ciclo que recorre a todos los empleados y llama a `trabajar()` obtiene una respuesta distinta de cada uno.

> **`Mesero` guarda datos que no son suyos.**
> **Por qué está mal:** `platillos`, `costoPlatillos`, `fechaHora` y `numeroPedido` describen un pedido. Un mesero atiende muchos pedidos al día, y con este diseño solo puede guardar uno.
> **Cómo mejorarlo:** crear la clase `Pedido` con esos datos. El cliente la crea, el mesero la registra y el cocinero la prepara.

### Mejoras opcionales

- Los objetos se dibujaron con la misma flecha que la herencia. En UML, un objeto se escribe subrayado, como <ins>juan : Cocinero</ins>, y se une a su clase con una línea punteada.
- Indicar el tipo de cada atributo, por ejemplo `-salario: double`.

## Conceptos para repasar

- [Clase y objeto](../../Guia%20de%20estudio%20-%20Teoria.md#2-clase-y-objeto)
- [Polimorfismo](../../Guia%20de%20estudio%20-%20Teoria.md#6-polimorfismo)
- [Cómo pasar de un problema a sus clases](../../Guia%20de%20estudio%20-%20Teoria.md#8-cómo-pasar-de-un-problema-a-sus-clases)

[Volver a la materia](../../../README.md)
