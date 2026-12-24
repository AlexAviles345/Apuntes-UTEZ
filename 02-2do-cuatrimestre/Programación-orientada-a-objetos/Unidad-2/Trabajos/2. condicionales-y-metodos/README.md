# Condicionales y métodos

Cuatro programas que toman decisiones. El último separa los cálculos en métodos.

## Objetivo

| Programa | Objetivo | Estado |
|---|---|---|
| [IMC](IMC/src/main/java/com/mycompany/imc/IMC.java) | Calcular el índice de masa corporal y mostrar su categoría | Cumple |
| [IMC con métodos](IMC%20con%20metodos/src/main/java/com/mycompany/imc/IMC.java) | Lo mismo, con un método para el cálculo y otro para la categoría | Cumple |
| [MayorMenorEdad](MayorMenorEdad/src/main/java/com/mycompany/mayormenoredad/MayorMenorEdad.java) | Clasificar a una persona como niño, adolescente, adulto o anciano según su edad | Cumple parcialmente |
| [Historia](Historia/src/main/java/com/mycompany/historia/Historia.java) | Juego de aventura en texto donde las decisiones cambian la historia | No cumple |

## Cómo funciona

**Índice de masa corporal.** Se divide el peso entre la altura al cuadrado y se compara el resultado con cuatro rangos:

| IMC | Categoría |
|---|---|
| Menor que 18.5 | Peso bajo |
| De 18.5 a menos de 25 | Peso normal |
| De 25 a menos de 30 | Sobrepeso |
| 30 o más | Obesidad |

```text
Ingrese su peso en kg: 70
Ingrese su altura en metros: 1.75

Indice de masa corporal (IMC): 22.857142857142858 kg/m^2
Categoria: Peso normal
```

**De un bloque a dos métodos.** Las dos versiones dan el mismo resultado. En la segunda, `main` se lee como una lista de pasos y cada método se puede probar o reutilizar por separado:

```java
imc = calcularIMC( peso, altura );
categoria = definirCategoria(imc);
```

**Operador ternario.** `MayorMenorEdad` elige el mensaje en una sola línea:

```java
System.out.println((edad < 18) ? "\nUsted no puede votar" : "\nUsted puede votar");
```

**Historia.** La idea es que `realizarOpcion` muestre una pregunta con sus opciones y devuelva la respuesta. Así se evita repetir los mismos `println` en cada escena.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java IMC/src/main/java/com/mycompany/imc/IMC.java
java "IMC con metodos/src/main/java/com/mycompany/imc/IMC.java"
java MayorMenorEdad/src/main/java/com/mycompany/mayormenoredad/MayorMenorEdad.java
```

`Historia` no compila. La causa y la solución están en la siguiente sección.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación y ejecución con valores de cada categoría, cero y negativos. `Historia` se revisó leyendo el código, porque no se puede ejecutar.

### Lo que está bien

- Los límites de las categorías del IMC no dejan huecos ni se repiten.
- Los datos negativos se vuelven a pedir.
- Separar `calcularIMC` y `definirCategoria` da a cada método una sola tarea.

### Errores y cómo corregirlos

> **`Historia` no compila.** [Historia.java](Historia/src/main/java/com/mycompany/historia/Historia.java), línea 74.
> **Por qué está mal:** `realizarOpcion` usa `leer`, pero esa variable se creó dentro de `main`. Una variable local solo existe en el método donde se declara.
> **Cómo mejorarlo:** declararla en la clase para que la compartan los dos métodos.
>
> ```java
> public class Historia {
>     static Scanner leer = new Scanner(System.in);
> ```

> **La opción 3 muestra el texto de la opción 2.** [Historia.java](Historia/src/main/java/com/mycompany/historia/Historia.java), línea 71.
> **Por qué está mal:** se imprime `opc2` donde va `opc3`. El jugador vería «Agua» dos veces.
> **Cómo mejorarlo:** `System.out.println("3. " + opc3);`.

> **La historia no termina.** [Historia.java](Historia/src/main/java/com/mycompany/historia/Historia.java), líneas 23 a 59.
> **Por qué está mal:** se pide una segunda decisión, pero ninguna respuesta lleva a un final. Además, las líneas 25 a 30 repiten la pregunta que ya hizo `realizarOpcion`, y los menús numeran dos opciones con el 2.
> **Cómo mejorarlo:** usar `realizarOpcion` en todas las escenas y cerrar cada camino con un desenlace, por ejemplo `System.out.println("Encontraste agua y te rescataron. FIN");`.

> **La edad solo se divide en dos grupos.** [MayorMenorEdad.java](MayorMenorEdad/src/main/java/com/mycompany/mayormenoredad/MayorMenorEdad.java), línea 31.
> **Por qué está mal:** se piden cuatro categorías y el programa solo dice si la persona puede votar.
> **Cómo mejorarlo:** usar una cadena de condiciones. Los límites deben definirse antes; estos son un ejemplo.
>
> ```java
> String etapa;
> if (edad < 12) etapa = "niño";
> else if (edad < 18) etapa = "adolescente";
> else if (edad < 60) etapa = "adulto";
> else etapa = "anciano";
> ```

> **Una altura de 0 da un resultado sin sentido.** En las dos versiones de `IMC`, línea 39.
> **Por qué está mal:** se rechazan los negativos, pero no el cero. La división entre 0.0 no lanza un error, da `Infinity`, y la persona aparece con obesidad.
> **Cómo mejorarlo:** cambiar `altura < 0` por `altura <= 0`, y lo mismo con el peso.

### Mejoras opcionales

- En `else if(imc >= 18.5 && imc < 25)` sobra la primera parte. Si se llegó ahí, ya se sabe que el IMC es mayor o igual a 18.5.
- El último `else if(imc >= 30)` puede ser un simple `else`.

## Conceptos para repasar

- [Estructuras de decisión](../../Guia%20de%20estudio%20-%20Teoria.md#5-estructuras-de-decisión)
- [Métodos](../../Guia%20de%20estudio%20-%20Teoria.md#7-métodos)

[Volver a los trabajos](../README.md)
