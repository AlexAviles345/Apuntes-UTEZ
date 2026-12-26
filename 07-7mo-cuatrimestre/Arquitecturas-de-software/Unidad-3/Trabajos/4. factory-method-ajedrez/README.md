# Factory Method: ajedrez

Clases para crear juegos de mesa. Cada tablero decide qué juego crear.

## Objetivo

Practicar el patrón [Factory Method](../../Guia%20de%20estudio%20-%20Teoria.md#factory-method). El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Interfaz común para los juegos | `Juego` | Cumple |
| Que cada subclase cree su juego | `TableroAjedrez`, `TableroSolitario` | Cumple |
| Usar los tableros desde un cliente | `clienteFactoryMethod` | No cumple: `main` está vacío |

## Cómo funciona

```mermaid
classDiagram
    class Tablero {
        <<abstract>>
        -String[] jugadores
        #crearJuego() Juego
        +getJugadores() String[]
        +inicializar()
    }
    class Juego {
        <<interface>>
        +start()
    }
    Tablero <|-- TableroAjedrez
    Tablero <|-- TableroSolitario
    Juego <|.. JuegoAjedrez
    Juego <|.. JuegoSolitario
    TableroAjedrez ..> JuegoAjedrez : crea
    TableroSolitario ..> JuegoSolitario : crea
```

`Tablero` no sabe qué juego se usará. Solo declara `crearJuego()`, y cada subclase lo completa.

## Ejecución

```bash
cd FactoryMethodAjedrez/src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out clienteFactoryMethod
```

Termina sin mostrar nada, porque `main` está vacío.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Java 21. Se creó un `TableroAjedrez` en una prueba aparte para ver qué juego devuelve.

### Lo que está bien

- La estructura del patrón es correcta: creador abstracto, creadores concretos, interfaz y productos.
- `crearJuego()` es `protected`: solo lo usan el tablero y sus subclases.

### Errores y cómo corregirlos

> **Nadie usa las clases.** [clienteFactoryMethod.java](FactoryMethodAjedrez/src/clienteFactoryMethod.java#L4-L6), líneas 4 a 6, y [Tablero.java](FactoryMethodAjedrez/src/Tablero.java#L21), línea 21.
> **Por qué está mal:** `main`, `inicializar()` y `start()` están vacíos, así que no se ve la ventaja del patrón.
> **Cómo mejorarlo:** que el tablero use su propio método de fábrica, sin preguntar qué juego es:
>
> ```java
> // Tablero.java
> public void inicializar() {
>     Juego juego = crearJuego();
>     juego.start();
> }
>
> // clienteFactoryMethod.java
> Tablero tablero = new TableroAjedrez(new String[]{"Ana", "Luis"});
> tablero.inicializar();
> ```

> **Los jugadores recibidos se ignoran.** [TableroAjedrez.java](FactoryMethodAjedrez/src/TableroAjedrez.java#L10) y [TableroSolitario.java](FactoryMethodAjedrez/src/TableroSolitario.java#L10), línea 10.
> **Por qué está mal:** el tablero recibe una lista de jugadores, pero crea el juego con nombres escritos en el código.
> **Cómo mejorarlo:** usar los que recibió: `new JuegoAjedrez(getJugadores()[0], getJugadores()[1])`.

> **Olvidar `crearJuego()` no da error.** [Tablero.java](FactoryMethodAjedrez/src/Tablero.java#L13-L15), líneas 13 a 15.
> **Por qué está mal:** la clase base devuelve un atributo que nunca se llena. Una subclase incompleta compila y devuelve `null`.
> **Cómo mejorarlo:** declararlo abstracto, para que Java obligue a escribirlo: `protected abstract Juego crearJuego();`. El atributo `juego` ya no hace falta.

### Mejoras opcionales

- Agregar `@Override` en `crearJuego()` de las subclases.
- Nombrar la clase del cliente con mayúscula inicial: `ClienteFactoryMethod`.
- Comprobar que el ajedrez reciba dos jugadores y el solitario, uno.

## Conceptos para repasar

- Creador y producto
- Clases y métodos abstractos
- `@Override`

[Volver a los trabajos](../README.md)
