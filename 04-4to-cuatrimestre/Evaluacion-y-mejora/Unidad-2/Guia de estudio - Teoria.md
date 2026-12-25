# Unidad 2 — Pruebas unitarias y de seguridad

Esta unidad pasa de la teoría al código: pruebas unitarias con JUnit, desarrollo guiado por pruebas, entornos de prueba, reportes y las vulnerabilidades más comunes según OWASP.

## Tabla de Contenidos

1. [Pruebas unitarias](#1-pruebas-unitarias)
2. [JUnit](#2-junit)
3. [Aserciones](#3-aserciones)
4. [Más opciones de JUnit 5](#4-más-opciones-de-junit-5)
5. [Objetos simulados](#5-objetos-simulados)
6. [Desarrollo guiado por pruebas](#6-desarrollo-guiado-por-pruebas)
7. [Cobertura](#7-cobertura)
8. [Pruebas manuales y automatizadas](#8-pruebas-manuales-y-automatizadas)
9. [Entornos de prueba](#9-entornos-de-prueba)
10. [Alcance, revisión y reportes](#10-alcance-revisión-y-reportes)
11. [Pruebas de seguridad y OWASP](#11-pruebas-de-seguridad-y-owasp)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. Pruebas unitarias

Una **prueba unitaria** revisa una parte pequeña del código, como un método o una clase, sin depender del resto.

Ayuda a encontrar errores pronto, a cambiar código con confianza y a entender qué hace cada método.

Una buena prueba unitaria es:

| Característica | Qué significa |
|---|---|
| **Automática** | Ella misma decide si pasó; nadie tiene que leer la consola |
| **Independiente** | No necesita que otra se ejecute antes |
| **Repetible** | Da el mismo resultado siempre |
| **Rápida** | Tarda milisegundos |
| **Clara** | Con el nombre se entiende qué falló |

Si el método usa la base de datos, internet o archivos reales, la prueba deja de ser unitaria y pasa a ser de **integración**.

### Preparar, actuar y comprobar

Casi todas las pruebas tienen tres partes:

```java
@Test
void divideDosPositivos() {
    Calculadora calculadora = new Calculadora();      // Preparar

    double resultado = calculadora.dividir(10, 4);    // Actuar

    assertEquals(2.5, resultado, 0.0001);             // Comprobar
}
```

## 2. JUnit

[JUnit](https://junit.org/) es la herramienta más usada para probar código de Java. Funciona con los editores y con Maven o Gradle.

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.11.3</version>
    <scope>test</scope>
</dependency>
```

`scope` con valor `test` indica que la biblioteca solo se usa al probar, no en el programa final.

Las clases de prueba van en `src/test/java` y su nombre termina en `Test`. Se ejecutan con `mvn test`.

### JUnit 4 y JUnit 5

| | JUnit 4 | JUnit 5 |
|---|---|---|
| Dependencia | `junit:junit` | `org.junit.jupiter:junit-jupiter` |
| Paquete | `org.junit` | `org.junit.jupiter.api` |
| Antes de cada prueba | `@Before` | `@BeforeEach` |
| Después de cada prueba | `@After` | `@AfterEach` |
| Una vez, al inicio | `@BeforeClass` | `@BeforeAll` |
| Una vez, al final | `@AfterClass` | `@AfterAll` |
| Omitir una prueba | `@Ignore` | `@Disabled` |
| Comprobar una excepción | `@Test(expected = …)` | `assertThrows(…)` |

> **Cuidado:** si se importa `org.junit.Test` en un proyecto que solo tiene JUnit 5, el código no compila. Y si Maven encuentra dos herramientas de prueba distintas, puede elegir la equivocada y ejecutar **cero** pruebas sin marcar error. Siempre hay que revisar cuántas se ejecutaron.

### Preparar datos comunes

`@BeforeEach` se ejecuta antes de **cada** prueba. Así todas empiezan con un objeto nuevo:

```java
class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void preparar() {
        calculadora = new Calculadora();
    }
}
```

```mermaid
flowchart LR
    A["@BeforeAll"] --> B["@BeforeEach"] --> C["@Test"] --> D["@AfterEach"]
    D -- otra prueba --> B
    D --> E["@AfterAll"]
```

## 3. Aserciones

Una **aserción** compara el resultado con lo esperado. Si no coincide, la prueba falla.

| Método | Comprueba que |
|---|---|
| `assertEquals(esperado, actual)` | Los dos valores son iguales |
| `assertEquals(esperado, actual, tolerancia)` | Dos decimales se parecen lo suficiente |
| `assertTrue(condicion)` y `assertFalse(condicion)` | La condición es verdadera o falsa |
| `assertNull(objeto)` y `assertNotNull(objeto)` | El valor es nulo o no lo es |
| `assertThrows(Excepcion.class, () -> …)` | El código lanza esa excepción |

El orden importa: primero lo **esperado** y después lo obtenido. Si se invierten, el mensaje de error confunde.

### La tolerancia

Los decimales no siempre son exactos: en Java, `0.1 + 0.2` da `0.30000000000000004`. Por eso se acepta una diferencia pequeña.

```java
assertEquals(0.3, 0.1 + 0.2, 0.0001);   // Bien: acepta una diferencia mínima
assertEquals(0.5, 0.0, 2);              // Mal: también pasa, y el resultado es incorrecto
```

La tolerancia debe ser mucho menor que los valores que se comparan. Con una de 2, casi cualquier resultado pequeño se acepta.

## 4. Más opciones de JUnit 5

### Varios datos con una sola prueba

```java
@ParameterizedTest
@CsvSource({"10, 2, 5", "-10, 5, -2", "1, 4, 0.25"})
void divide(double a, double b, double esperado) {
    assertEquals(esperado, calculadora.dividir(a, b), 0.0001);
}
```

Se ejecuta tres veces. Agregar un caso es agregar un texto.

### Excepciones

```java
@Test
void rechazaDividirEntreCero() {
    IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> calculadora.dividir(5, 0));

    assertEquals("No se puede dividir entre cero", error.getMessage());
}
```

### Tiempo máximo

```java
@Test
void respondeATiempo() {
    assertTimeout(Duration.ofMillis(100), () -> calculadora.dividir(10, 2));
}
```

### Agrupar pruebas

```java
@Nested
class CuandoElDivisorEsNegativo {
    @Test
    void cambiaElSigno() {
        assertEquals(-3, calculadora.dividir(9, -3), 0.0001);
    }
}
```

### Buenas prácticas

- Poner un nombre que diga qué se espera: `rechazaDividirEntreCero` en lugar de `prueba3`.
- Comprobar una sola idea por prueba.
- Probar los límites, el cero, los vacíos y los errores, no solo el caso ideal.
- Ver fallar la prueba al menos una vez. Una prueba que nunca falla no protege nada.

## 5. Objetos simulados

Si una clase depende de otra que envía correos o consulta una base de datos, en la prueba unitaria se cambia por un objeto simulado. En Java se usa [Mockito](https://site.mockito.org/).

```java
@Test
void avisaPorCorreoAlConfirmar() {
    Correo correo = mock(Correo.class);
    when(correo.enviar("persona@example.com", "Pedido confirmado")).thenReturn(true);
    ServicioPedidos servicio = new ServicioPedidos(correo);

    assertTrue(servicio.confirmar("persona@example.com"));
    verify(correo).enviar("persona@example.com", "Pedido confirmado");
}
```

| Instrucción | Qué hace |
|---|---|
| `mock(Clase.class)` | Crea el objeto simulado |
| `when(…).thenReturn(…)` | Define qué responde |
| `verify(…)` | Comprueba que se llamó con esos datos |

Para poder hacerlo, la clase debe **recibir** su dependencia en el constructor, no crearla por dentro.

## 6. Desarrollo guiado por pruebas

En el **desarrollo guiado por pruebas** (TDD, *Test-Driven Development*) la prueba se escribe antes que el código.

```mermaid
flowchart LR
    R[Rojo<br>Escribir una prueba que falle] --> V[Verde<br>Escribir lo mínimo para que pase] --> F[Refactorizar<br>Ordenar sin cambiar el resultado] --> R
```

### Ejemplo: saber si un número es par

**1. Rojo.** El método todavía no existe, así que la prueba falla:

```java
@Test
void dosEsPar() {
    assertTrue(new Calculadora().esPar(2));
}
```

**2. Verde.** Lo mínimo para que pase:

```java
public boolean esPar(int numero) {
    return true;
}
```

**3. Otra prueba.** Obliga a escribir la solución real:

```java
@Test
void tresNoEsPar() {
    assertFalse(new Calculadora().esPar(3));
}
```

```java
public boolean esPar(int numero) {
    return numero % 2 == 0;
}
```

**4. Refactorizar.** Se mejoran nombres o se quitan repeticiones. Las pruebas confirman que nada cambió.

| A favor | En contra |
|---|---|
| Aclara qué debe hacer el código antes de escribirlo | Requiere práctica |
| El diseño queda en partes pequeñas | Al principio parece más lento |
| Cada función nace con su prueba | Las pruebas mal escritas también hay que mantenerlas |

Es útil al crear funciones y al corregir errores: primero se escribe una prueba que reproduce el problema.

## 7. Cobertura

La **cobertura** es el porcentaje del código que se ejecutó durante las pruebas. En Java se mide con [JaCoCo](https://www.jacoco.org/jacoco/).

Sirve para encontrar partes sin probar, pero no mide si las pruebas son buenas. Una prueba sin aserciones, o con una tolerancia enorme, también suma cobertura.

| Tipo | Qué cuenta |
|---|---|
| **Líneas** | Las que se ejecutaron |
| **Ramas** | Cada camino de un `if` o un `switch` |

Una forma de medir la calidad es cambiar el código a propósito y ver si alguna prueba falla. Se llama **prueba de mutación**.

## 8. Pruebas manuales y automatizadas

| | Manuales | Automatizadas |
|---|---|---|
| **Costo inicial** | Bajo | Alto: hay que escribir los scripts |
| **Costo al repetir** | Alto | Muy bajo |
| **Velocidad** | Lenta | Rápida |
| **Consistencia** | Depende de la persona | Siempre hace lo mismo |
| **Encuentra lo inesperado** | Sí | No: solo revisa lo que se programó |
| **Mantenimiento** | Actualizar el documento | Actualizar el código cuando cambia la pantalla |
| **Conviene para** | Usabilidad, exploración y casos de una sola vez | Regresión, cálculos y casos que se repiten |

No compiten: se automatiza lo repetitivo para dedicar tiempo a explorar.

## 9. Entornos de prueba

Un **entorno de pruebas** es un lugar controlado, parecido al real pero separado de él. Así se puede borrar, fallar y repetir sin afectar a nadie.

| Necesidad | Herramientas |
|---|---|
| Automatizar un navegador | Selenium, Cypress, Playwright, Puppeteer, WebdriverIO |
| Automatizar un teléfono | Appium, Espresso (Android), XCUITest (iOS) |
| Probar una API | Postman, REST Assured, SoapUI |
| Ejecutar pruebas al subir código | GitHub Actions, Jenkins, GitLab CI, CircleCI |
| Crear entornos iguales | Docker, Vagrant |
| Observar el sistema | Grafana, New Relic, Elasticsearch con Kibana |
| Revisar la seguridad | ZAP, Burp Suite |

### Buenas prácticas

- Usar las mismas versiones que en producción.
- Usar datos inventados, nunca los de personas reales.
- Guardar la configuración en Git, sin contraseñas.
- Regresar a un estado conocido antes de cada ejecución.

## 10. Alcance, revisión y reportes

El **alcance** dice qué se prueba y qué no. Se define con los requisitos, las partes críticas, el tiempo disponible y el riesgo.

Antes de ejecutar se revisa la documentación:

| Qué se revisa | Pregunta |
|---|---|
| **Claridad** | ¿Otra persona puede seguir los pasos? |
| **Cobertura** | ¿Cada requisito tiene al menos un caso? |
| **Trazabilidad** | ¿Cada caso indica qué requisito comprueba? |
| **Factibilidad** | ¿Hay datos, equipo y tiempo para hacerlo? |

### Reporte de un defecto

| Campo | Ejemplo |
|---|---|
| Título | La división entre cero muestra "Infinity" |
| Pasos | 1. Escribir 5 y 0. 2. Clic en "Dividir" |
| Resultado esperado | El mensaje "No se puede dividir entre cero" |
| Resultado actual | Se muestra "Infinity" |
| Gravedad | Media |
| Entorno | Versión 1.0, Windows 10, Chrome 131 |
| Evidencia | Captura de pantalla |

Un buen título dice **qué pasa y dónde**. "No funciona" no ayuda a corregir.

## 11. Pruebas de seguridad y OWASP

[OWASP](https://owasp.org/) es una organización sin fines de lucro que publica guías y herramientas gratuitas de seguridad. Su documento más conocido es el **Top 10**, con los riesgos más graves de las aplicaciones web.

| 2021 | 2025 |
|---|---|
| A01 Pérdida de control de acceso | A01 Pérdida de control de acceso; ahora incluye SSRF |
| A02 Fallas criptográficas | A02 Configuración de seguridad incorrecta |
| A03 Inyección | A03 Fallas en la cadena de suministro de software |
| A04 Diseño inseguro | A04 Fallas criptográficas |
| A05 Configuración de seguridad incorrecta | A05 Inyección |
| A06 Componentes vulnerables y desactualizados | A06 Diseño inseguro |
| A07 Fallas de identificación y autenticación | A07 Fallas de autenticación |
| A08 Fallas de integridad de software y datos | A08 Fallas de integridad de software o datos |
| A09 Fallas de registro y monitoreo | A09 Fallas de registro y alertas |
| A10 Falsificación de solicitudes del lado del servidor (SSRF) | A10 Mal manejo de condiciones excepcionales |

### Inyección SQL

Ocurre cuando un dato que escribe el usuario se une al texto de la consulta:

```java
// Vulnerable
String consulta = "SELECT * FROM cuentas WHERE id = '" + id + "'";
```

Si `id` vale `' OR '1'='1`, la condición siempre se cumple y devuelve todas las cuentas. La solución es enviar el dato aparte, con un parámetro:

```java
// Seguro
PreparedStatement consulta = conexion.prepareStatement("SELECT * FROM cuentas WHERE id = ?");
consulta.setString(1, id);
```

### XSS

El **XSS** (*Cross-Site Scripting*) ocurre cuando una página muestra como código lo que escribió un usuario:

```javascript
celda.innerHTML = nombre;     // Vulnerable: ejecuta el HTML que venga en "nombre"
celda.textContent = nombre;   // Seguro: lo muestra como texto
```

### Herramientas

| Herramienta | Para qué sirve |
|---|---|
| **ZAP** | Analiza una página web, sola o como intermediaria entre el navegador y el servidor |
| **Dependency-Check** | Busca bibliotecas con vulnerabilidades conocidas |
| **Amass** | Descubre los subdominios de una organización |
| **Juice Shop** | Tienda insegura a propósito, para practicar |

Un análisis automático con ZAP sigue estos pasos:

1. Instalar ZAP y escribir la dirección de la aplicación propia.
2. Dejar que recorra las páginas.
3. Ejecutar el análisis activo.
4. Revisar las alertas por nivel: alto, medio, bajo e informativo.
5. Confirmar cada una a mano, porque hay **falsos positivos**.

> **Importante:** solo se analizan sistemas propios o con permiso por escrito. Hacerlo con otros puede ser delito.

## 12. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre @BeforeEach y @BeforeAll?</summary>

`@BeforeEach` se ejecuta antes de cada prueba. `@BeforeAll` se ejecuta una sola vez, antes de todas.
</details>

<details>
<summary>2. ¿Por qué assertEquals recibe una tolerancia con decimales?</summary>

Porque los decimales se guardan con aproximaciones. `0.1 + 0.2` no da exactamente `0.3`. La tolerancia debe ser muy pequeña.
</details>

<details>
<summary>3. Maven dice BUILD SUCCESS. ¿Significa que las pruebas pasaron?</summary>

No necesariamente. También lo dice si no se ejecutó ninguna. Hay que leer la línea `Tests run`.
</details>

<details>
<summary>4. ¿Cuáles son los tres pasos de TDD?</summary>

Rojo: escribir una prueba que falle. Verde: escribir lo mínimo para que pase. Refactorizar: mejorar el código sin cambiar su comportamiento.
</details>

<details>
<summary>5. Un proyecto tiene 100 % de cobertura. ¿Está bien probado?</summary>

No se puede saber solo con eso. La cobertura dice qué se ejecutó, no si se comprobó el resultado.
</details>

<details>
<summary>6. ¿Cómo se evita la inyección SQL?</summary>

Con consultas parametrizadas, como `PreparedStatement`. Validar las entradas ayuda, pero no la sustituye.
</details>

<details>
<summary>7. ¿Qué conviene automatizar primero?</summary>

Lo que se repite en cada versión y tiene un resultado claro, como los cálculos y las pruebas de regresión.
</details>

## 13. Para profundizar

- [Guía de usuario de JUnit](https://docs.junit.org/current/user-guide/): anotaciones, parámetros y configuración.
- [Documentación de Mockito](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html): cómo simular dependencias.
- [OWASP Top 10:2025](https://owasp.org/Top10/2025/): descripción, ejemplos y prevención.
- [ZAP: primeros pasos](https://www.zaproxy.org/getting-started/): análisis automático y manual.
- [Prevención de inyección SQL](https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html): ejemplos en varios lenguajes.

Siguiente tema: [Unidad 3 — Usabilidad, automatización y pruebas móviles](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
