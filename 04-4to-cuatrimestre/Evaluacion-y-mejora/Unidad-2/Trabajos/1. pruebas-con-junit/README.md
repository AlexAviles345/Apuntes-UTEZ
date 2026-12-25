# Pruebas unitarias con JUnit

Una clase con las cuatro operaciones básicas y doce pruebas que revisan sus resultados.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Crear un proyecto Maven con JUnit 4 | [pom.xml](OperacionesSumaAJCA/pom.xml#L18-L24) | Cumple |
| Programar suma, resta, multiplicación y división | [Operaciones.java](OperacionesSumaAJCA/src/main/java/Operaciones.java) | Cumple parcialmente: no trata la división entre cero |
| Escribir tres pruebas para cada operación | [OperacionesTest.java](OperacionesSumaAJCA/src/test/java/OperacionesTest.java) | Cumple parcialmente: aceptan resultados incorrectos |
| Documentar los casos de prueba | [Casos de prueba](#casos-de-prueba) | Cumple parcialmente: describen un menú que no existe |

## Cómo funciona

### Crear las pruebas

1. Crear un proyecto Maven.
2. Agregar la dependencia de JUnit en `pom.xml` y recargar el proyecto.
3. En la clase, usar **Generate > Test**, elegir JUnit 4 y marcar los métodos.
4. Escribir en cada prueba los datos, el resultado esperado y la comparación.
5. Ejecutar con el botón verde del editor o con Maven.

Al generar la clase también se pueden marcar `setUp/@Before` y `tearDown/@After`. Son métodos para preparar datos **antes** de cada prueba y limpiar **después**.

### Una prueba

```java
@Test
public void sumaNumeros() {
    Operaciones instancia = new Operaciones();
    System.out.println("TC001_Suma: Prueba numero 1 de metodo suma");
    double a=5;
    double b=3;
    double R_Esperado=8;
    double R_Obtenido=instancia.sumaNumeros(a,b);
    assertEquals(R_Esperado,R_Obtenido, 2);
}
```

### Casos de prueba

| Caso | Datos | Resultado esperado | Estado |
|---|---|---|---|
| TC001_Suma | 5 y 3 | 8 | Pasó |
| TC002_Suma | 5 y −3 | 2 | Pasó |
| TC003_Suma | 5 y 0 | 5 | Pasó |
| TC001_Resta | 4 y 1 | 3 | Pasó |
| TC002_Resta | 7 y −4 | 11 | Pasó |
| TC003_Resta | 1.25 y 6.2 | −4.95 | Pasó |
| TC001_Multiplicacion | 2 y 3 | 6 | Pasó |
| TC002_Multiplicacion | −10 y 3 | −30 | Pasó |
| TC003_Multiplicacion | 1.5 y 8.9 | 13.35 | Pasó |
| TC001_Division | 1 y 2 | 0.5 | Pasó |
| TC002_Division | −10 y 5 | −2 | Pasó |
| TC003_Division | 4.7 y −8.2 | −0.57 | Pasó |

## Ejecución

Necesitas [Maven](https://maven.apache.org/download.cgi) y Java 22 o posterior. Dentro de `OperacionesSumaAJCA`:

```bash
mvn test
```

Con Java 17 se puede usar `mvn test -Dmaven.compiler.release=17`.

Desde el editor, el botón verde de la clase ejecuta las doce pruebas. Con Maven no se ejecuta ninguna hasta quitar TestNG, como se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Maven y Java 17, con el `pom.xml` original y sin TestNG. También se cambiaron las operaciones a propósito para ver si las pruebas lo detectaban.

| Prueba de revisión | Resultado |
|---|---|
| `mvn test` con el proyecto original | `BUILD SUCCESS`, pero **0 pruebas** ejecutadas |
| `mvn test` sin TestNG | 12 de 12 pasan |
| División que siempre devuelve 0 y suma con 1.9 de más, tolerancia de 2 | **Las 12 siguen pasando** |
| El mismo cambio, con tolerancia de 0.01 | Fallan 6, que son las tres de suma y las tres de división |

### Lo que está bien

- Incluye números positivos, negativos, cero y decimales.
- Cada prueba crea su propio objeto, así que no dependen entre sí.
- Los datos del código y los de los casos documentados coinciden.

### Errores y cómo corregirlos

> **La tolerancia acepta resultados incorrectos.** [OperacionesTest.java](OperacionesSumaAJCA/src/test/java/OperacionesTest.java#L16), línea 16. Se repite en las otras once pruebas.
>
> **Por qué está mal:** el tercer valor de `assertEquals` es la diferencia permitida. Con 2, la prueba que espera 0.5 acepta de −1.5 a 2.5. Una división que siempre devuelva 0 pasa las tres pruebas.
>
> **Cómo mejorarlo:** usar una diferencia pequeña. En TC003_Division el esperado está redondeado a dos decimales, por eso conviene 0.01:
>
> ```java
> assertEquals(R_Esperado, R_Obtenido, 0.01);
> ```

> **Maven no ejecuta ninguna prueba.** [pom.xml](OperacionesSumaAJCA/pom.xml#L26-L32), líneas 26 a 32.
>
> **Por qué está mal:** el proyecto incluye JUnit y también TestNG, que no se usa. Al encontrar TestNG, Maven lo elige para ejecutar y no reconoce las pruebas de JUnit. El resultado parece correcto porque dice `BUILD SUCCESS`.
>
> **Cómo mejorarlo:** borrar la dependencia de TestNG y revisar siempre la línea `Tests run`.

> **La división entre cero no se trata ni se prueba.** [Operaciones.java](OperacionesSumaAJCA/src/main/java/Operaciones.java#L15-L17), líneas 15 a 17.
>
> **Por qué está mal:** con `double`, dividir entre cero no lanza un error: devuelve `Infinity`, o `NaN` si los dos son cero. Es el caso límite más importante de esta clase.
>
> **Cómo mejorarlo:** decidir qué debe pasar y comprobarlo:
>
> ```java
> public double divisionNumeros(double a, double b) {
>     if (b == 0) {
>         throw new IllegalArgumentException("No se puede dividir entre cero");
>     }
>     return a / b;
> }
> ```
>
> ```java
> @Test(expected = IllegalArgumentException.class)
> public void noDivideEntreCero() {
>     new Operaciones().divisionNumeros(5, 0);
> }
> ```

> **Los casos documentados describen una pantalla que no existe.**
>
> **Por qué está mal:** los pasos dicen "Ir al menú Realizar operación > Suma", pero el proyecto es una clase sin menú. Otra persona no podría seguirlos.
>
> **Cómo mejorarlo:** escribir lo que de verdad se hace: "Llamar a `sumaNumeros` con `<A>` y `<B>`".

### Mejoras opcionales

- Usar `maven.compiler.release` con una versión LTS, como 17 o 21. El proyecto pide Java 22, que ya no recibe actualizaciones.
- Poner nombres que expliquen el caso: `sumaConNegativo` en lugar de `sumaNumeros2`.
- Crear el objeto una vez en un método con `@Before`.
- Quitar los `System.out.println`: el informe ya muestra qué prueba se ejecutó.
- Con JUnit 5, una prueba parametrizada reduciría las doce a cuatro.

## Conceptos para repasar

- [Aserciones y tolerancia](../../Guia%20de%20estudio%20-%20Teoria.md#3-aserciones)
- [JUnit 4 y JUnit 5](../../Guia%20de%20estudio%20-%20Teoria.md#junit-4-y-junit-5)
- [Cobertura y mutación](../../Guia%20de%20estudio%20-%20Teoria.md#7-cobertura)

[Volver a los trabajos](../README.md)
