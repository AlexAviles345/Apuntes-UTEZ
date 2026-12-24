# Salario de un empleado con horas extras

Programa con ventana que calcula el pago semanal de un empleado. Hay dos versiones: la segunda agrega el nombre y una lista de empleados.

| Versión 1 | Versión 2 |
|---|---|
| ![Ventana con el salario calculado de un empleado](imagenes/01-version-1.webp) | ![Ventana con la lista de dos empleados, sus horas y su salario](imagenes/02-version-2.webp) |

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Pagar las primeras 40 horas al precio normal | `EmpleadoHorarioNormal` | Cumple |
| Pagar al doble las siguientes 10 horas | `EmpleadoHorarioDoble` | Cumple |
| Pagar al triple las horas después de la 50 | `EmpleadoHorarioTriple` | Cumple |
| Usar una clase abstracta y herencia | [Empleado.java](Version%202/SalarioEmpleado/src/salarioempleado/Empleado.java) | Cumple |
| Guardar y mostrar varios empleados (versión 2) | `devolverArreglo…()` y `construirMensajeEmpleados()` | Cumple parcialmente |

## Cómo funciona

```mermaid
classDiagram
    class Empleado {
        <<abstract>>
        #String nombre
        #double salarioPorHora
        #int horasTrabajadas
        #double salarioFinal
        #int[] horasArreglo
        +calcularHoras()
        +calcularSalario()* double
        +tipoEmpleado(int)$ String
    }
    Empleado <|-- EmpleadoHorarioNormal
    Empleado <|-- EmpleadoHorarioDoble
    Empleado <|-- EmpleadoHorarioTriple
```

1. `tipoEmpleado(horas)` decide qué clase hija corresponde.
2. `calcularHoras()` reparte las horas en un arreglo: normales, dobles y triples.
3. `calcularSalario()` multiplica cada grupo por 1, 2 o 3.

Ejemplo con 55 horas a $100:

| Tipo | Horas | Cálculo | Pago |
|---|---|---|---|
| Normales | 40 | 40 × 100 | $4,000 |
| Dobles | 10 | 10 × 100 × 2 | $2,000 |
| Triples | 5 | 5 × 100 × 3 | $1,500 |
| **Total** | 55 | | **$7,500** |

## Ejecución

Necesitas JavaFX. Descárgalo de [openjfx.io](https://openjfx.io/) y usa la ruta de su carpeta `lib`:

```bash
cd "Version 2/SalarioEmpleado"
javac -encoding UTF-8 --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -d out src/salarioempleado/*.java
cp src/salarioempleado/VistaFXML.fxml out/salarioempleado/
java --module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml -cp out salarioempleado.SalarioEmpleado
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El cálculo es correcto en los tres casos. La ventana falla con campos vacíos y con la lista vacía.
**Comprobado con:** ejecución de ambas versiones con 30, 45 y 55 horas, texto, campos vacíos y lista sin empleados.

### Lo que está bien

- Cada clase hija tiene una sola responsabilidad: su fórmula de pago.
- El constructor de la clase padre recibe los datos comunes.
- Se rechazan números negativos y cero.

### Errores y cómo corregirlos

> **La ventana no responde con campos vacíos o con letras.** [FXMLController.java](Version%202/SalarioEmpleado/src/salarioempleado/FXMLController.java) de la versión 2, líneas 61 y 62. En la versión 1 son las líneas 50 y 51.
> **Por qué está mal:** `parseDouble` y `parseInt` lanzan `NumberFormatException` antes de llegar a la validación, así que nunca se ve el mensaje "Datos incorrectos".
> **Cómo mejorarlo:** convertir dentro de un `try` y mostrar el mismo aviso en el `catch`.
>
> ```java
> try {
>     salario = Double.parseDouble(textSueldo.getText().trim());
>     horas = Integer.parseInt(textHoras.getText().trim());
> } catch (NumberFormatException e) {
>     new Alert(Alert.AlertType.WARNING, "Escribe el sueldo y las horas con números").showAndWait();
>     return;
> }
> ```

> **"Ver todos los empleados" falla si no hay ninguno.** [Empleado.java](Version%202/SalarioEmpleado/src/salarioempleado/Empleado.java), línea 156.
> **Por qué está mal:** los arreglos empiezan en `null`. Leer `nombres.length` lanza `NullPointerException`.
> **Cómo mejorarlo:** usar una lista que empiece vacía. Resuelve también el siguiente punto.

> **Los datos de cada empleado están repartidos en tres arreglos.** Misma clase, líneas 94 a 152.
> **Por qué está mal:** hay tres métodos casi iguales para agrandar un arreglo de nombres, otro de horas y otro de salarios. Si uno se desordena, los datos de un empleado se mezclan con los de otro.
> **Cómo mejorarlo:** guardar los objetos completos. `ArrayList` crece solo y los tres métodos desaparecen.
>
> ```java
> private final ArrayList<Empleado> empleados = new ArrayList<>();
>
> // Al calcular
> empleados.add(e);
>
> // Al mostrar
> String mensaje = "";
> for (Empleado empleado : empleados) {
>     mensaje += empleado.getNombre() + ": $" + empleado.getSalarioFinal() + "\n";
> }
> ```

### Mejoras opcionales

- Los tres `if` del controlador repiten las mismas líneas. Crea el objeto en una variable `Empleado e` y llama una sola vez a `e.calcularHoras()` y `e.calcularSalario()`. El polimorfismo ejecuta la fórmula correcta.
- `JOptionPane` pertenece a Swing. En JavaFX se usa `Alert`.
- La versión 2 acepta un empleado sin nombre.
- `arregloSalario` se declara y no se usa en ninguna versión.

## Conceptos para repasar

- [Clases abstractas e interfaces](../../Guia%20de%20estudio%20-%20Teoria.md#5-clases-abstractas-e-interfaces)
- [Arreglos y ArrayList](../../Guia%20de%20estudio%20-%20Teoria.md#6-arreglos-y-arraylist)
- [Excepciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)

[Volver a los trabajos](../README.md)
