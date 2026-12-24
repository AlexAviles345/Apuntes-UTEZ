# Aventuras en el reino de Java

Combate por turnos entre un guerrero y un hechicero. El usuario pone los nombres, y el programa decide al azar cada ataque, habilidad u objeto.

## Objetivo

El objetivo se deduce del diseño de clases y del funcionamiento del juego.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Dos personajes con atributos y ataques propios | `Guerrero` y `Hechicero` | Cumple |
| Habilidades especiales que duran varios turnos | Furia, fortaleza, veneno y debilidad | Cumple |
| Objetos de defensa que usan ambos | `ObjetoDefensa`: escudo, curación y espejo | Cumple |
| Combate por turnos hasta tener un ganador | `Videojuego.iniciarCombate()` | Cumple parcialmente |
| Subir de nivel y ver estadísticas | `subirNivel()` y opción 2 del menú | Cumple |

## Cómo funciona

```mermaid
classDiagram
    class Guerrero {
        ~String nombre
        ~int nivel
        ~int vida
        ~int vidaCombate
        ~int[] dañoAtaques
        ~int fortalecido
        ~int furioso
        ~int debilidad
        ~int veneno
        +recibirDaño(int, String)
        +lanzarAtaque(int) int
        +fortalecer()
        +furia()
        +contarTurnos()
        +subirNivel()
    }
    class Hechicero {
        ~String nombre
        ~int nivel
        ~int vida
        ~int vidaCombate
        ~int[] dañoAtaques
        +recibirDaño(int, String)
        +lanzarAtaque(int) int
        +lanzarHechizo(int, String) int
        +asignarVeneno() int
        +contarTurnos()
        +subirNivel()
    }
    class ObjetoDefensa {
        ~int cura$
        +usarEscudo(String) int
        +usarCuracion(String, int, int) int
        +usarEspejo(String, String)$ int
    }
    class Videojuego {
        +main(String[])$
        +iniciarCombate(int, Hechicero, Guerrero, ObjetoDefensa)$
        +terminarCombate(Hechicero, Guerrero, int)$ boolean
    }
    Videojuego --> Guerrero
    Videojuego --> Hechicero
    Videojuego --> ObjetoDefensa
```

**Un turno.** Se elige un número de 0 a 3. De 0 a 2 es un ataque normal, y el 3 abre otra selección entre cinco habilidades u objetos. Después se descuenta un turno a los efectos activos y se revisa si alguien perdió.

| Personaje | Vida | Ataques | Habilidades |
|---|---|---|---|
| Guerrero | 500 | Espadazo 100, Embestida 75, Golpe 40 | Fortaleza: recibe 50 % menos. Furia: hace 30 % más |
| Hechicero | 350 | Rayo eléctrico 130, Lanzallamas 105, Terremoto 40 | Veneno: 30 por turno. Debilidad: el rival recibe 50 % más |

```text
(H) Merlin ha lanzado el ataque Rayo electrico
(G) Conan ha reflejado Rayo electrico de (H) Merlin
(H) Merlin ha recibido 55 puntos de daño   55/350 --> 0/350

(H) Merlin ha sido derrotado!!
```

**Efectos por turnos.** Cada efecto es un contador. `furia()` suma los turnos que durará más uno, porque el turno en que se activa también se descuenta. Mientras el contador sea mayor que 0, `lanzarAtaque()` aplica el aumento.

**La vida no baja de cero.** Si el daño es mayor que la vida restante, solo se descuenta lo que queda. Por eso el mensaje dice 55 y no 130.

## Ejecución

Desde esta carpeta, con Java 8 o posterior:

```bash
javac -encoding UTF-8 -d out Videojuego/src/videojuego/*.java
java -cp out videojuego.Videojuego
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación y 5000 combates simulados, sin pausas entre turnos. Ninguno se detuvo por un error ni dejó vida negativa.

### Lo que está bien

- Cada clase tiene una responsabilidad: personajes, objetos y control del combate.
- Los efectos se combinan sin romper el juego.
- Los comentarios explican lo que no es evidente, como el turno extra de los contadores.

### Errores y cómo corregirlos

> **Un guerrero sin vida puede seguir en el combate, y a veces ganan los dos.** [Videojuego.java](Videojuego/src/videojuego/Videojuego.java), línea 208.
> **Por qué está mal:** el veneno se descuenta al terminar el turno del guerrero, pero ahí solo se revisa si murió el hechicero. El hechicero juega otro turno contra un rival con 0 de vida. Si ese ataque se refleja en el espejo y lo derrota, los dos se declaran ganadores y suben de nivel. Pasó en 2 de 5000 combates.
> **Cómo mejorarlo:** revisar a los dos personajes al final de cada turno y detener el combate con el primero que llegue a 0.

> **El mensaje de salida nunca aparece.** [Videojuego.java](Videojuego/src/videojuego/Videojuego.java), líneas 51 y 64.
> **Por qué está mal:** el `case 4` está dentro de `if (opc != 4)`, así que es imposible llegar a él.
> **Cómo mejorarlo:** quitar el `if`, porque el ciclo ya termina con `while (opc != 4)`.

### Mejoras opcionales

> **`Guerrero` y `Hechicero` repiten código.**
> **Por qué conviene cambiarlo:** los dos tienen nombre, nivel, vida, ataques, escudo y espejo, y comparten `subirNivel()`, la revisión de vida y el restablecimiento. Un cambio de regla obliga a editar dos clases.
> **Cómo mejorarlo:** crear una superclase abstracta. Con ella, `iniciarCombate` puede tener una sola rama para los dos turnos, en lugar de dos bloques casi iguales.
>
> ```java
> abstract class Personaje {
>     protected String nombre;
>     protected int nivel = 1;
>     protected int vida;
>     protected int vidaCombate;
>     protected int escudo;
>     protected int espejo;
>
>     abstract void usarHabilidad(Personaje rival);
>
>     void subirNivel() {
>         nivel++;
>         vida += 10;
>     }
> }
> ```

- El guerrero ganó el 66 % de las simulaciones. Subir la vida del hechicero equilibraría el juego.
- El usuario solo pone los nombres. Dejarle elegir el ataque lo haría interactivo.
- Los atributos se cambian desde otra clase, como `guerrero.veneno += ...`. Un método `envenenar(turnos, daño)` protegería el estado.

## Conceptos para repasar

- [Clases abstractas](../../Guia%20de%20estudio%20-%20Teoria.md#5-clases-abstractas-e-interfaces)
- [Miembros estáticos](../../Guia%20de%20estudio%20-%20Teoria.md#3-miembros-estáticos)

[Volver a los trabajos](../README.md)
