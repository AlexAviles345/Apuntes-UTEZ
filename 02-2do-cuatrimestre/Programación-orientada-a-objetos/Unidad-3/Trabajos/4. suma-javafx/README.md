# Suma con JavaFX

Primera ventana hecha con JavaFX: dos campos, un botón y un resultado.

![Ventana con los números 12 y 30, el botón Sumar y el resultado 42](imagenes/01-suma.webp)

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Diseñar la ventana en un archivo aparte | [VistaFXML.fxml](Ejemplo/src/ejemplo/VistaFXML.fxml) | Cumple |
| Responder al clic del botón | `Click()` en [FXMLController.java](Ejemplo/src/ejemplo/FXMLController.java) | Cumple |
| Separar el cálculo de la ventana | [Suma.java](Ejemplo/src/ejemplo/Suma.java) | Cumple |

## Cómo funciona

```mermaid
sequenceDiagram
    participant U as Usuario
    participant V as VistaFXML.fxml
    participant C as FXMLController
    participant S as Suma
    U->>V: escribe 12 y 30, presiona Sumar
    V->>C: Click()
    C->>S: new Suma(12, 30)
    S-->>C: suma() = 42
    C->>V: setText("42")
```

1. `Ejemplo` hereda de `Application`. Al iniciar, JavaFX llama a su método `start`, que carga la vista y muestra la ventana.
2. En la vista, `fx:id="textFieldNum1"` une el campo con el atributo del controlador que tiene ese nombre y la anotación `@FXML`.
3. `onAction="#Click"` indica qué método se ejecuta al presionar el botón.
4. Un `TextField` guarda texto, así que hay que convertirlo con `Integer.parseInt`. Para mostrar el resultado se hace lo contrario con `String.valueOf`.

## Ejecución

JavaFX ya no viene con Java desde la versión 11. Descárgalo de [openjfx.io](https://openjfx.io/) y usa la ruta de su carpeta `lib`:

```bash
javac -encoding UTF-8 --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -d out Ejemplo/src/ejemplo/*.java
cp Ejemplo/src/ejemplo/VistaFXML.fxml out/ejemplo/
java --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -cp out ejemplo.Ejemplo
```

El segundo comando copia la vista junto a las clases. Sin ese archivo, `getResource` devuelve `null` y la ventana no abre.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** ejecución de la ventana con números enteros, texto y campos vacíos.

### Lo que está bien

- La vista, el controlador y el cálculo están en archivos separados.
- El campo del resultado no se puede editar.

### Mejoras opcionales

> **La ventana no responde si se escriben letras o decimales.** [FXMLController.java](Ejemplo/src/ejemplo/FXMLController.java), líneas 41 y 42.
> **Por qué conviene cambiarlo:** `parseInt("abc")` lanza `NumberFormatException`. El usuario no ve ningún mensaje, solo que el botón no hace nada.
> **Cómo mejorarlo:** capturar el error y avisar.
>
> ```java
> try {
>     int a = Integer.parseInt(textFieldNum1.getText().trim());
>     int b = Integer.parseInt(textFieldNum2.getText().trim());
>     textFieldResultado.setText(String.valueOf(new Suma(a, b).suma()));
> } catch (NumberFormatException e) {
>     textFieldResultado.setText("Escribe números enteros");
> }
> ```

- El método `Click` debería empezar con minúscula y decir qué hace, por ejemplo `sumar`.

## Conceptos para repasar

- [Interfaces gráficas con JavaFX](../../Guia%20de%20estudio%20-%20Teoria.md#8-interfaces-gráficas-con-javafx)
- [Excepciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)

[Volver a los trabajos](../README.md)
