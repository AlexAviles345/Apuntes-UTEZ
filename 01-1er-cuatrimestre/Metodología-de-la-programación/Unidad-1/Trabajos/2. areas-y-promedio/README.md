# Áreas y promedio

Cuatro programas de consola en Java. Todos siguen el mismo recorrido: leen datos con `Scanner`, hacen un cálculo y muestran el resultado.

## Objetivo

| Programa | Objetivo | Estado |
|---|---|---|
| [CalcularArea](CalcularArea/src/App.java) | Calcular el área de un rectángulo | Cumple |
| [CuadradoRectangulo](CuadradoRectangulo/src/CuadradoRectangulo.java) | Decir si la figura es un cuadrado o un rectángulo y calcular su área | Cumple |
| [CirculoArea](CirculoArea/src/AreaCirculo.java) | Calcular el área de un círculo con una constante para π | Cumple |
| [PromedioNumeros](PromedioNumeros/src/PromedioNumeros.java) | Obtener el promedio de tres números | Cumple |

El objetivo de `CalcularArea` se deduce de lo que hace el programa. `CuadradoRectangulo` resuelve el mismo cálculo y agrega una decisión.

## Cómo funciona

| Programa | Entrada | Proceso | Salida |
|---|---|---|---|
| CalcularArea | Base y altura | `base * altura` | Área |
| CuadradoRectangulo | Base y altura | Compara las medidas y calcula `base * altura` | Tipo de figura y área |
| CirculoArea | Radio | `PI * (radio * radio)` | Área |
| PromedioNumeros | Tres números | `(num1 + num2 + num3)/3` | Promedio |

La decisión de `CuadradoRectangulo` guarda el nombre de la figura en una variable y la usa en los dos mensajes. Así no hace falta repetir la salida para cada caso:

```java
if(base == altura){
    figura = "cuadrado";
}
else{
    figura = "rectangulo";
}
```

En `PromedioNumeros`, los paréntesis son necesarios. Sin ellos, la división se haría antes que la suma y solo afectaría a `num3`.

## Ejecución

Desde esta carpeta, con Java 11 o posterior:

```bash
java CalcularArea/src/App.java
java CuadradoRectangulo/src/CuadradoRectangulo.java
java CirculoArea/src/AreaCirculo.java
java PromedioNumeros/src/PromedioNumeros.java
```

| Programa | Entrada | Resultado |
|---|---|---|
| CalcularArea | 4 y 2.5 | `10.0` |
| CuadradoRectangulo | 3 y 3 | Cuadrado, `9.0` |
| CuadradoRectangulo | 3 y 5 | Rectángulo, `15.0` |
| CirculoArea | 2 | `12.5664` |
| PromedioNumeros | 7, 8 y 10 | `8.333333333333334` |

## Revisión

**Resultado:** Cumple.
**Comprobado con:** compilación con todas las advertencias activadas, sin avisos, y ejecución con los datos de la tabla, valores negativos y decimales con coma.

### Lo que está bien

- Usan `double`, por lo que aceptan decimales y no pierden precisión al dividir.
- π está declarada como constante.
- Los nombres de las variables indican qué guardan.

### Mejoras opcionales

> **Las áreas aceptan medidas negativas.** `CalcularArea`, `CuadradoRectangulo` y `CirculoArea`.
> **Por qué conviene cambiarlo:** una base de `-4` y una altura de `3` dan un área de `-12.0`. Un radio de `-2` da `12.5664`, que parece correcto y oculta el error.
> **Cómo mejorarlo:** leer cada medida con un método que insista hasta recibir un valor válido. También evita que el programa termine con `InputMismatchException` cuando se escriben letras.
>
> ```java
> static double leerPositivo(Scanner leer, String mensaje) {
>     while (true) {
>         System.out.print(mensaje);
>         if (leer.hasNextDouble()) {
>             double valor = leer.nextDouble();
>             if (valor > 0) {
>                 return valor;
>             }
>         } else {
>             leer.next(); // Descarta el texto que no es un número
>         }
>         System.out.println("Ingrese un numero mayor que cero");
>     }
> }
> ```

> **π tiene solo cuatro decimales.** [AreaCirculo.java](CirculoArea/src/AreaCirculo.java), línea 6.
> **Por qué conviene cambiarlo:** con radio 2 el área es `12.5664`, y con más precisión es `12.566370614359172`.
> **Cómo mejorarlo:** usar `Math.PI`, que ya viene incluida en Java.

> **El promedio muestra demasiados decimales.** [PromedioNumeros.java](PromedioNumeros/src/PromedioNumeros.java), línea 16.
> **Por qué conviene cambiarlo:** el promedio de 0.1, 0.2 y 0.3 aparece como `0.20000000000000004`.
> **Cómo mejorarlo:** dar formato a la salida.
>
> ```java
> System.out.printf("El promedio es: %.2f%n", promedio);
> ```

El separador decimal depende de la configuración regional. Con español de México, `7.5` es válido y `7,5` detiene el programa.

## Conceptos para repasar

- [Tipos de datos en Java](../../Guia%20de%20estudio%20-%20Teoria.md#4-tipos-de-datos-en-java)
- [Errores comunes con los números](../../Guia%20de%20estudio%20-%20Teoria.md#5-errores-comunes-con-los-números)

[Volver a los trabajos](../README.md)
