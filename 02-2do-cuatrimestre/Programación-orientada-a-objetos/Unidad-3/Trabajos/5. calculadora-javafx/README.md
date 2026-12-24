# Calculadora con JavaFX

Calculadora de dos números con suma, resta, multiplicación y división.

![Calculadora con la operación 7.5 / 2 = 3.75 en pantalla](imagenes/01-operacion.webp)

## Objetivo

El objetivo se deduce del código y de la ventana.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Escribir números con botones | `agregarNum()` en [FXMLController.java](Calculadora/src/calculadora/FXMLController.java) | Cumple |
| Realizar las cuatro operaciones básicas | `realizarOperacion()` en [CalcularOperacion.java](Calculadora/src/calculadora/CalcularOperacion.java) | Cumple parcialmente |
| Permitir un solo punto decimal por número | `desabilitarBtnPuntoDecimal()` | Cumple |
| Borrar y empezar de nuevo | `reiniciarValores()` | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    A[Primer número] --> B[Operación]
    B --> C[Segundo número]
    C --> D[Botón =]
    D --> E[Resultado]
    E -->|otro número| A
```

1. Cada botón agrega un carácter a dos textos: el número que se está armando y la operación completa que se ve en pantalla.
2. `tipoOperacion` indica a qué número pertenece el dígito. Si está vacío, se arma el primero; si no, el segundo.
3. Al elegir una operación se deshabilitan los cuatro botones de operación, así no se pueden escribir dos signos seguidos.
4. El botón `=` convierte los textos a `double`, calcula y agrega el resultado a la pantalla.

## Ejecución

Necesitas JavaFX. Descárgalo de [openjfx.io](https://openjfx.io/) y usa la ruta de su carpeta `lib`:

```bash
javac -encoding UTF-8 --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -d out Calculadora/src/calculadora/*.java
cp Calculadora/src/calculadora/VistaFXML.fxml out/calculadora/
java --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -cp out calculadora.Calculadora
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las operaciones con resultado positivo son correctas. Fallan los decimales negativos y la división entre cero.
**Comprobado con:** ejecución de la ventana con las operaciones de esta tabla.

| Operación | Resultado | ¿Correcto? |
|---|---|---|
| 7 x 8 | 56 | Sí |
| 12.5 x 4 | 50 | Sí |
| 7.5 / 2 | 3.75 | Sí |
| 2.5 - 5 | -2 | No, es -2.5 |
| 8 / 0 | 2147483647 | No, la división entre cero no está definida |
| .1 + .2 | 0.30000000000000004 | Falta redondear |

### Lo que está bien

- El cálculo está en `CalcularOperacion` y la ventana solo lo usa.
- Deshabilitar los botones evita errores de escritura sin mostrar mensajes.
- El resultado entero se muestra sin `.0`.

### Errores y cómo corregirlos

> **Los resultados negativos pierden sus decimales.** [CalcularOperacion.java](Calculadora/src/calculadora/CalcularOperacion.java), línea 66.
> **Por qué está mal:** la condición `resultado > (int) resultado` detecta decimales solo en números positivos. El `(int)` de -2.5 es -2, y -2.5 no es mayor que -2. Entonces se muestra el entero.
> **Cómo mejorarlo:** comparar si son iguales, en lugar de cuál es mayor. El método del siguiente punto lo resuelve.

> **Dividir entre cero muestra 2147483647.** Misma clase, líneas 62 y 69.
> **Por qué está mal:** con `double`, `8 / 0` no lanza una excepción, da `Infinity`. Al convertirlo a `int` se obtiene el entero más grande posible, que parece un resultado válido.
> **Cómo mejorarlo:** dar formato al resultado en un solo método.
>
> ```java
> private String formatear(double valor) {
>     if (Double.isNaN(valor) || Double.isInfinite(valor)) {
>         return "Error";
>     }
>     double redondeado = Math.rint(valor * 1e10) / 1e10;
>     if (redondeado == (long) redondeado) {
>         return String.valueOf((long) redondeado);
>     }
>     return String.valueOf(redondeado);
> }
> ```
>
> Las líneas 66 a 70 quedan como `operacionCompleta += formatear(resultado);`. Con este cambio, los tres casos incorrectos de la tabla muestran `-2.5`, `Error` y `0.3`.

> **Presionar `=` sin escribir el segundo número provoca una excepción.** Misma clase, líneas 77 y 78.
> **Por qué está mal:** `Double.parseDouble("")` lanza `NumberFormatException`. La pantalla no cambia y el usuario no sabe qué pasó.
> **Cómo mejorarlo:** al inicio de `clickBtnIgual`, salir del método si falta algún número. También se puede mantener deshabilitado el botón `=` hasta que haya dos números.

### Mejoras opcionales

- Después de un resultado, presionar `+` y otro número reinicia la cuenta. Para encadenar operaciones, guarda el resultado como primer número.
- Los diez métodos `clickBtnNum…` hacen lo mismo. Un solo método puede leer el texto del botón con `((Button) event.getSource()).getText()`.
- `contadorNumeros` (línea 29) no se usa y el código comentado de las líneas 34 a 37 se puede borrar.

## Conceptos para repasar

- [Interfaces gráficas con JavaFX](../../Guia%20de%20estudio%20-%20Teoria.md#8-interfaces-gráficas-con-javafx)
- [Excepciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)
- [Precisión de los números decimales](../../../Unidad-2/Trabajos/5.%20ecuaciones-y-numeros/README.md)

[Volver a los trabajos](../README.md)
