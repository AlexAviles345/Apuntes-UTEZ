# Singleton: calculadora

Pide diez números y calcula su media, su mediana y cuántas veces aparecen el 0 y el 1.

## Objetivo

Practicar el patrón [Singleton](../../Guia%20de%20estudio%20-%20Teoria.md#singleton) con una calculadora estadística. El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Permitir una sola instancia | `CalculadoraSingleton.getInstancie()` | Cumple, con un solo hilo |
| Calcular la media y la mediana | `calcularMedia()`, `calcularMediana()` | Cumple |
| Calcular la moda | `calcularModa()` | No cumple: solo cuenta ceros y unos |

## Cómo funciona

1. El constructor es `private`, así que nadie puede usar `new CalculadoraSingleton()`.
2. `getInstancie()` crea el objeto la primera vez y lo guarda en un atributo `static`.
3. Las siguientes llamadas devuelven ese mismo objeto.

## Ejecución

```bash
cd CalculadoraSingletonJava/src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out Main
```

Con los números `5 3 3 9 1 0 3 7 8 2`:

```text
Media: 4.1
Mediana: 3.0
numero 0: 1
numero 1: 1
```

La moda de esos números es **3**, porque aparece tres veces.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Java 21, con los números del ejemplo y una prueba con ocho hilos.

### Lo que está bien

- La mediana distingue entre una cantidad par y una impar de números.
- La media usa `double`, así no pierde los decimales.

### Errores y cómo corregirlos

> **La moda solo cuenta ceros y unos.** [CalculadoraSingleton.java](CalculadoraSingletonJava/src/CalculadoraSingleton.java#L65-L87), líneas 65 a 87.
> **Por qué está mal:** ignora cualquier otro número y devuelve cantidades, no la moda.
> **Cómo mejorarlo:** usar la versión que quedó comentada en las líneas 40 a 60, que sí es correcta: cuenta cada número en un `Map` y devuelve los que más se repiten.

> **Los métodos no usan la instancia.** [CalculadoraSingleton.java](CalculadoraSingletonJava/src/CalculadoraSingleton.java#L16), líneas 16, 30 y 65.
> **Por qué está mal:** son `static`, así que se pueden llamar sin crear el objeto: `CalculadoraSingleton.calcularMedia(numeros)`. El Singleton no aporta nada.
> **Cómo mejorarlo:** quitar `static` de los tres métodos.

> **Con varios hilos puede haber más de una instancia.** [CalculadoraSingleton.java](CalculadoraSingletonJava/src/CalculadoraSingleton.java#L8-L13), líneas 8 a 13.
> **Por qué está mal:** dos hilos pueden ver `null` al mismo tiempo y crear cada uno su objeto. En una prueba con ocho hilos y un constructor lento se crearon ocho.
> **Cómo mejorarlo:** crear la instancia al cargar la clase, o usar un `enum`, que Java garantiza que es único:
>
> ```java
> private static final CalculadoraSingleton INSTANCIA = new CalculadoraSingleton();
>
> public static CalculadoraSingleton getInstancia() {
>     return INSTANCIA;
> }
> ```

> **Calcular la mediana desordena los datos.** [CalculadoraSingleton.java](CalculadoraSingletonJava/src/CalculadoraSingleton.java#L17), línea 17.
> **Por qué está mal:** `Arrays.sort` ordena el arreglo original. Quien llama al método pierde el orden en que escribió los números.
> **Cómo mejorarlo:** ordenar una copia: `int[] copia = numeros.clone();`.

### Mejoras opcionales

- Cambiar `getInstancie` por `getInstancia`.
- Pensar si hace falta el patrón. Una calculadora no guarda datos, así que basta una clase con métodos `static`. El Singleton sirve cuando hay algo que compartir, como en el [control de sesión](../3.%20singleton-control-de-sesion/README.md).

## Conceptos para repasar

- Constructor privado y atributo `static`
- Creación al inicio y creación cuando se necesita
- Media, mediana y moda

[Volver a los trabajos](../README.md)
