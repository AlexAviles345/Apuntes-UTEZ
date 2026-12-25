# Conversor de divisas

Aplicación que convierte una cantidad entre euro, quetzal, yen, dólar canadiense y rublo.

## Objetivo

Realizar una aplicación Android que convierta divisas, con un mínimo de cinco y usando `Spinner`.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Convertir una cantidad de una divisa a otra | [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L46-L111), líneas 46 a 111 | Cumple |
| Al menos cinco divisas | [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L39), línea 39 | Cumple |
| Elegirlas con `Spinner` | [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L39-L42), líneas 39 a 42 | Cumple |

## Cómo funciona

1. Se elige la divisa de origen y la de destino, y se escribe la cantidad.
2. **Convertir** busca la tasa de esa combinación, multiplica y muestra dos decimales.
3. Si la cantidad está vacía, avisa "Introduce una cantidad válida".
4. **Limpiar** borra la cantidad y el resultado.

`toDoubleOrNull()` evita que la aplicación se cierre: si el texto no es un número, devuelve `null` en lugar de un error.

Las capturas están en las [pruebas de esta aplicación](../../../../Evaluacion-y-mejora/Unidad-3/Trabajos/5.%20pruebas-moviles-y-usabilidad/README.md#casos-de-la-aplicación).

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo con Android 5.0 o superior y presiona **Run**.

## Revisión del trabajo

**Resultado:** Cumple

**Comprobado con:** lectura del código y ejecución de la función `convertCurrency` por separado con Kotlin. La aplicación completa no se volvió a ejecutar.

Convertir 100 unidades y regresar a la divisa original debería dar 100:

| De ida | De regreso | Diferencia |
|---|---|---|
| 100 EUR = 853.00 GTQ | 100.00 EUR | 0.0 % |
| 100 EUR = 16,195.00 JPY | 100.41 EUR | 0.4 % |
| 100 EUR = 10,446.00 RUB | 100.28 EUR | 0.3 % |
| 100 GTQ = 1,899.00 JPY | 100.65 GTQ | 0.6 % |
| 100 GTQ = 1,225.00 RUB | 100.45 GTQ | 0.5 % |
| 100 JPY = 65.00 RUB | 100.75 JPY | 0.8 % |
| 100 CAD = 67.00 EUR | 99.83 CAD | −0.2 % |
| 100 CAD = 571.00 GTQ | 102.78 CAD | **2.8 %** |
| 100 CAD = 10,833.00 JPY | 99.66 CAD | −0.3 % |
| 100 CAD = 6,993.00 RUB | 97.90 CAD | **−2.1 %** |

### Lo que está bien

- Cubre las veinte combinaciones posibles.
- No se cierra con una cantidad vacía.
- El teclado solo ofrece números, y los controles están bien distribuidos.
- El comentario sobre `lateinit` explica una idea difícil de Kotlin con palabras propias.

### Errores y cómo corregirlos

> **Las tasas no concuerdan entre sí.** [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L46-L97), líneas 46 a 97.
>
> **Por qué está mal:** hay veinte tasas escritas a mano y redondeadas por separado. Por eso ir y regresar cambia la cantidad, hasta 2.8 %. Agregar una sexta divisa obligaría a escribir diez más.
>
> **Cómo mejorarlo:** guardar una sola tasa por divisa, siempre contra la misma. Ida y vuelta coinciden, y agregar una divisa es una línea:
>
> ```kotlin
> // Cuánto vale 1 euro en cada divisa. Consultado el: (fecha)
> val porEuro = mapOf("EUR" to 1.0, "GTQ" to 8.53, "JPY" to 161.95, "CAD" to 1.49, "RUB" to 104.46)
>
> fun convertCurrency(amount: Double, from: String, to: String): Double =
>     amount / porEuro.getValue(from) * porEuro.getValue(to)
> ```

> **No dice de cuándo son las tasas.**
>
> **Por qué está mal:** las divisas cambian todos los días. Quien usa la aplicación cree que el dato es actual.
>
> **Cómo mejorarlo:** mostrar "Tasas del (fecha)" en la pantalla o pedirlas a un servicio en internet. La unidad 2 explica [cómo consumir una API](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#14-consumir-una-api).

> **El botón "Convertir" casi no se lee en modo oscuro.** [activity_main.xml](proyecto/app/src/main/res/layout/activity_main.xml#L78-L84), líneas 78 a 84.
>
> **Por qué está mal:** el botón siempre es azul oscuro, pero el tema nocturno pone las letras en negro ([themes.xml](proyecto/app/src/main/res/values-night/themes.xml#L7), línea 7). El contraste es de 1.6 a 1, cuando lo mínimo es 4.5 a 1.
>
> **Cómo mejorarlo:** fijar el color de la letra con `android:textColor="@color/white"`. Con blanco sube a 13.5 a 1.

> **Las cantidades pequeñas pierden precisión.** [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L106), línea 106.
>
> **Por qué está mal:** 1 JPY son 0.0062 EUR, y la aplicación muestra 0.01, un 60 % más.
>
> **Cómo mejorarlo:** usar más decimales cuando el resultado es menor que 1: `val formato = if (result < 1) "%.4f" else "%.2f"`.

> **El resultado anterior se queda en pantalla.** [MainActivity.kt](proyecto/app/src/main/java/com/example/conversor/MainActivity.kt#L99-L111), líneas 99 a 111.
>
> **Por qué está mal:** si cambias la divisa después de convertir, sigue el resultado viejo y parece de la nueva selección.
>
> **Cómo mejorarlo:** borrar `tvResult` cuando cambia una lista o la cantidad, o convertir de inmediato.

### Mejoras opcionales

- Avisar cuando la divisa de origen y la de destino son la misma.
- Mostrar el nombre completo: "EUR – Euro".
- Agregar un botón para intercambiar las dos divisas.
- Elegir una divisa inicial distinta en cada lista: ahora las dos empiezan en EUR.
- Usar `BigDecimal` si se manejara dinero real.

### Configuración modificada

La imagen `img_conversor` se convirtió de PNG a WebP. Se ve igual y el código no cambia, porque la usa por su nombre sin extensión.

## Conceptos para repasar

- [Listas, adaptadores y Spinner](../../Guia%20de%20estudio%20-%20Teoria.md#14-listas-adaptadores-y-spinner)
- [Eventos y validación](../../Guia%20de%20estudio%20-%20Teoria.md#13-eventos-y-validación)

[Volver a los trabajos](../README.md)
