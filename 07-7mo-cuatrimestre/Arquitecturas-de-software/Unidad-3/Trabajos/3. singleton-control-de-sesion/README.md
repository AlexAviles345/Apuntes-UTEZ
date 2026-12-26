# Singleton: control de sesión

Menú de consola para iniciar sesión, ver quién está activo y cerrar sesión. Solo puede haber una sesión a la vez.

## Objetivo

Usar el patrón [Singleton](../../Guia%20de%20estudio%20-%20Teoria.md#singleton) para que todo el programa comparta la misma sesión. El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Una sola instancia de la sesión | `getInstancia()` | Cumple |
| Impedir una segunda sesión | `iniciarSesion()` | Cumple |
| Mostrar y cerrar la sesión | `mostrarUsuarioActivo()`, `cerrarSesion()` | Cumple |

## Cómo funciona

```mermaid
stateDiagram-v2
    [*] --> SinSesion
    SinSesion --> Activa: iniciarSesion("ana")
    Activa --> Activa: iniciarSesion("luis") devuelve false
    Activa --> SinSesion: cerrarSesion()
```

El usuario se guarda en el objeto único. Mientras no sea `null`, hay una sesión abierta.

## Ejecución

```bash
cd ControlSesionSingleton/src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out Main
```

Mensajes al elegir 2, 1 (`ana`), 1, 2, 3 y 5:

```text
No hay ningun usuario con sesion iniciada
Sesión iniciada
Ya hay una sesion iniciada previamente
Usuario actual: ana
Sesion cerrada
Saliendo del programa
```

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** Java 21, con todas las opciones del menú y una opción que no existe.

### Lo que está bien

- Es un buen uso del patrón: la sesión es un dato que todo el programa comparte.
- La regla de una sola sesión está en la clase, no solo en el menú. `iniciarSesion` también la revisa.
- Los métodos no son `static`, así que obligan a usar la instancia.

### Errores y cómo corregirlos

> **Escribir letras en el menú detiene el programa.** [Main.java](ControlSesionSingleton/src/Main.java#L17), línea 17.
> **Por qué está mal:** `nextInt()` lanza `InputMismatchException` si no recibe un número.
> **Cómo mejorarlo:** leer la línea y convertirla dentro de un `try`:
>
> ```java
> try {
>     opc = Integer.parseInt(scanner.nextLine().trim());
> } catch (NumberFormatException e) {
>     opc = 0; // cae en "Opción invalida"
> }
> ```

> **Acepta un usuario vacío.** [InicioSesionSingleton.java](ControlSesionSingleton/src/InicioSesionSingleton.java#L18-L24), líneas 18 a 24.
> **Por qué está mal:** solo comprueba que no sea `null`. Al presionar Enter queda una sesión abierta sin nombre.
> **Cómo mejorarlo:** agregar `!usuario.isBlank()` a la condición.

### Mejoras opcionales

- Quitar la opción 4: `mostrarNombre()` devuelve siempre el mismo texto y no depende de la sesión.
- Corregir «Mostrar nombren» en el menú.
- En una aplicación web este diseño no sirve: hay un usuario por navegador, no uno por servidor. Ahí se usan sesiones o tokens.

## Conceptos para repasar

- Estado compartido
- Leer números con `Scanner` sin errores
- Sesión de escritorio y sesión web

[Volver a los trabajos](../README.md)
