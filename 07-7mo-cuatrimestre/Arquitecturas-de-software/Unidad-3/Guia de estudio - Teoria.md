# Patrones de diseño

Un patrón de diseño es una solución conocida para un problema que se repite. No es código para copiar: es una idea que se adapta a cada programa.

## Tabla de Contenidos

1. [Qué es un patrón de diseño](#1-qué-es-un-patrón-de-diseño)
2. [Los patrones GoF](#2-los-patrones-gof)
3. [Patrones de creación](#3-patrones-de-creación)
4. [Patrones estructurales](#4-patrones-estructurales)
5. [Patrones de comportamiento](#5-patrones-de-comportamiento)
6. [MVC](#6-mvc)
7. [Patrones emergentes](#7-patrones-emergentes)
8. [Cuándo no usar un patrón](#8-cuándo-no-usar-un-patrón)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Qué es un patrón de diseño

Tiene cuatro partes: un **nombre**, el **problema** que resuelve, la **solución** y sus **consecuencias**, buenas y malas.

Sirve para:

- **Hablar más rápido.** «Usa un Strategy» resume varios minutos de explicación.
- **No empezar de cero.** Otras personas ya encontraron los errores.
- **Aceptar cambios.** La mayoría separa lo que cambia de lo que no.

No es lo mismo que un estilo de arquitectura. El [estilo](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#4-estilos-de-arquitectura) define la forma de todo el sistema. El patrón resuelve algo dentro de una parte.

### Dos ideas que se repiten

- **Depender de una interfaz, no de una clase concreta.** Si el código pide un `Cobro`, funciona con tarjeta, transferencia o lo que se agregue después.
- **Componer antes que heredar.** Es más flexible tener un objeto dentro de otro, y cambiarlo, que crear una subclase por cada combinación.

---

## 2. Los patrones GoF

En 1994, cuatro autores publicaron un catálogo de 23 patrones. Se les conoce como *Gang of Four*, y de ahí viene **GoF**. Se dividen por su propósito:

| Creación: cómo crear objetos | Estructura: cómo unirlos | Comportamiento: cómo colaboran |
|---|---|---|
| **Singleton:** una sola instancia | **Adapter:** traduce una interfaz | **Strategy:** cambia un algoritmo |
| **Factory Method:** la subclase decide qué crear | **Decorator:** agrega funciones sin heredar | **Observer:** avisa a los interesados |
| **Abstract Factory:** crea familias que combinan | **Facade:** una entrada simple a algo complejo | **Command:** guarda una acción como objeto |
| **Builder:** arma algo por pasos | **Composite:** trata igual a uno y a un grupo | **State:** cambia según su estado |
| **Prototype:** copia un objeto | **Proxy:** controla el acceso a otro | **Template Method:** fija los pasos y deja huecos |
| | **Bridge:** separa idea e implementación | **Iterator:** recorre una colección |
| | **Flyweight:** comparte datos repetidos | **Chain of Responsibility:** pasa la petición hasta que alguien la atiende |
| | | **Mediator:** coordina a varios objetos |
| | | **Memento:** guarda un estado para volver a él |
| | | **Visitor:** agrega operaciones a varias clases |
| | | **Interpreter:** evalúa un lenguaje pequeño |

Java ya usa varios: `Iterator` en los `for` de listas, Decorator en `new BufferedReader(new FileReader(...))` y Builder en `StringBuilder`.

---

## 3. Patrones de creación

### Singleton

**Problema:** algo debe existir una sola vez y todo el programa lo comparte, como la configuración.

**Solución:** la clase no deja que otros la creen y entrega siempre el mismo objeto.

```java
public class Configuracion {
    private static final Configuracion INSTANCIA = new Configuracion();

    private Configuracion() { }

    public static Configuracion getInstancia() {
        return INSTANCIA;
    }
}
```

La forma más corta y segura en Java es un `enum`:

```java
enum Configuracion {
    INSTANCIA;

    private final Map<String, String> valores = new HashMap<>();

    public void guardar(String clave, String valor) { valores.put(clave, valor); }
    public String leer(String clave) { return valores.get(clave); }
}

Configuracion.INSTANCIA.guardar("idioma", "es");
```

| Forma | Ventaja | Cuidado |
|---|---|---|
| Crear al inicio | Simple y segura con varios hilos | Se crea aunque no se use |
| Crear cuando se pide, con `if (instancia == null)` | Ahorra recursos | Dos hilos pueden crear dos objetos |
| `enum` | Java garantiza que es única | No puede heredar de otra clase |

**Cuidado:** un Singleton es una variable global. Dificulta las pruebas y esconde qué necesita cada clase. Spring Boot resuelve lo mismo de otra forma: crea un solo objeto de cada `@Service` y lo entrega a quien lo pida en su constructor.

Ejemplos: [calculadora](Trabajos/2.%20singleton-calculadora/README.md) y [control de sesión](Trabajos/3.%20singleton-control-de-sesion/README.md).

### Factory Method

**Problema:** una clase necesita crear un objeto, pero el tipo exacto depende del caso.

**Solución:** declara un método para crearlo y cada subclase decide qué devuelve.

```java
interface Aviso { void enviar(String texto); }

abstract class Notificador {
    protected abstract Aviso crearAviso();        // método de fábrica

    public void confirmarPedido(int numero) {     // usa lo que se creó
        Aviso aviso = crearAviso();
        aviso.enviar("Pedido " + numero + " confirmado");
    }
}

class NotificadorSms extends Notificador {
    @Override
    protected Aviso crearAviso() { return new AvisoSms(); }
}
```

```mermaid
classDiagram
    class Notificador {
        <<abstract>>
        #crearAviso() Aviso
        +confirmarPedido(int numero)
    }
    class Aviso {
        <<interface>>
        +enviar(String texto)
    }
    Notificador <|-- NotificadorCorreo
    Notificador <|-- NotificadorSms
    Aviso <|.. AvisoCorreo
    Aviso <|.. AvisoSms
    NotificadorCorreo ..> AvisoCorreo : crea
    NotificadorSms ..> AvisoSms : crea
```

`confirmarPedido` no cambia al agregar otro tipo de aviso. Lo importante es que el creador **use** el objeto: si solo lo crea, el patrón no aporta mucho.

Un método con un `switch` que devuelve distintos objetos se llama **fábrica simple**. Es útil y más corto, pero no es Factory Method.

Ejemplos: [ajedrez](Trabajos/4.%20factory-method-ajedrez/README.md) y [operaciones](Trabajos/5.%20factory-method-operaciones/README.md).

---

## 4. Patrones estructurales

### Adapter

**Problema:** una clase que ya existe hace lo que se necesita, pero sus métodos son distintos de los que el programa espera. Pasa mucho con bibliotecas externas.

**Solución:** una clase intermedia traduce.

```java
interface Cobro { boolean cobrar(double pesos); }          // lo que espera el programa

class PasarelaExterna {                                    // lo que ya existe
    String charge(long centavos, String moneda) { … }
}

class AdaptadorPasarela implements Cobro {
    private final PasarelaExterna pasarela;

    AdaptadorPasarela(PasarelaExterna pasarela) { this.pasarela = pasarela; }

    @Override
    public boolean cobrar(double pesos) {
        long centavos = Math.round(pesos * 100);
        return pasarela.charge(centavos, "MXN").equals("OK");
    }
}
```

El adaptador cambia el **nombre**, los **datos** y el **resultado**, pero no agrega reglas. Si mañana se usa otra pasarela, solo cambia esta clase.

| Patrón | ¿Cambia la interfaz? | ¿Agrega funciones? |
|---|---|---|
| Adapter | Sí | No |
| Decorator | No | Sí |
| Facade | Ofrece una más simple | No |

Ejemplo: [áreas](Trabajos/1.%20adapter-areas/README.md), con los errores más comunes al usarlo.

---

## 5. Patrones de comportamiento

### Strategy

**Problema:** hay varias formas de hacer lo mismo y se elige una al ejecutar. Sin el patrón, crece un `if` por cada forma.

**Solución:** cada forma es una clase con la misma interfaz, y el **contexto** guarda la elegida.

```java
interface Descuento { double aplicar(double total); }

class Carrito {
    private Descuento descuento = total -> total;     // sin descuento

    void usar(Descuento nuevo) { this.descuento = nuevo; }
    double pagar(double total) { return descuento.aplicar(total); }
}

carrito.usar(total -> total * 0.90);                  // 10 %
carrito.pagar(500);                                   // 450.0
carrito.usar(total -> Math.max(0, total - 100));      // cupón de $100
carrito.pagar(500);                                   // 400.0
```

Cuando la interfaz tiene un solo método, una **lambda** evita crear una clase por estrategia.

Ejemplo: [pagos](Trabajos/6.%20strategy-pagos/README.md).

### Observer

**Problema:** varios objetos deben enterarse cuando otro cambia, sin que ese otro los conozca.

**Solución:** los interesados se suscriben y reciben un aviso en cada cambio.

```java
class Pedido {
    private final List<Consumer<String>> interesados = new ArrayList<>();

    void suscribir(Consumer<String> interesado) { interesados.add(interesado); }

    void cambiarEstado(String estado) {
        for (var interesado : interesados) {
            interesado.accept(estado);
        }
    }
}

pedido.suscribir(estado -> System.out.println("Correo: tu pedido está " + estado));
pedido.suscribir(estado -> System.out.println("Almacén: " + estado));
pedido.cambiarEstado("pagado");
```

Es la misma idea de `addEventListener` en JavaScript y de los [eventos](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#orientado-a-eventos) entre servicios.

**Cuidado:** quien se suscribe también debe poder cancelar. Si no, los objetos que ya no se usan siguen en memoria.

---

## 6. MVC

**Modelo-Vista-Controlador** separa una aplicación con pantallas en tres partes:

```mermaid
flowchart LR
    U([Usuario]) --> C[Controlador: recibe la acción]
    C --> M[Modelo: datos y reglas]
    M --> C
    C --> V[Vista: lo que se muestra]
    V --> U
```

Permite cambiar la pantalla sin tocar las reglas. No está en el catálogo GoF: es más grande que un patrón de diseño y combina varios, como Observer y Strategy. Se usa en [Aplicaciones web](../../../03-3er-cuatrimestre/Aplicaciones-web/README.md) con servlets y JSP.

---

## 7. Patrones emergentes

Son los que se han vuelto comunes con la nube y los microservicios. Resuelven problemas **entre** aplicaciones, no entre clases.

### API Gateway

Una sola puerta de entrada para todos los microservicios. Dirige cada petición y se encarga de lo común: identidad, límites de uso y registros.

**Cuidado:** si falla, falla todo. Debe estar repetida y no contener reglas del negocio.

### BFF

*Backend for Frontend*: una puerta de entrada **por cada tipo de cliente**. La aplicación móvil recibe pocos datos y la página de administración, todos.

```mermaid
flowchart LR
    M[App móvil] --> B1[BFF móvil]
    W[Página web] --> B2[BFF web]
    B1 --> P[Pedidos]
    B1 --> C[Catálogo]
    B2 --> P
    B2 --> C
```

### CQRS

Separa las operaciones que **cambian** datos (comandos) de las que solo los **leen** (consultas). Cada lado se diseña a su manera, incluso con bases de datos distintas.

Ayuda cuando se lee mucho más de lo que se escribe. A cambio, una consulta puede tardar un momento en mostrar el último cambio.

### Event Sourcing

En lugar de guardar solo el estado actual, guarda **todo lo que ocurrió**. El estado se obtiene repitiendo los eventos:

| Evento | Saldo |
|---|---|
| Cuenta abierta | $0 |
| Depósito de $500 | $500 |
| Retiro de $120 | $380 |

Da un historial completo, útil para auditorías. Es más complejo: las consultas necesitan un resumen aparte y los eventos viejos no se pueden modificar.

### Saga

Una compra usa pedidos, inventario y pagos, cada uno con su base de datos. No existe una transacción que cubra las tres. Una **saga** la divide en pasos, y cada paso tiene una acción que lo **compensa** si algo falla después:

```mermaid
sequenceDiagram
    participant P as Pedidos
    participant I as Inventario
    participant C as Pagos
    P->>I: Aparta el producto
    I-->>P: Apartado
    P->>C: Cobra
    C-->>P: Tarjeta rechazada
    P->>I: Compensación: libera el producto
    P->>P: Compensación: cancela el pedido
```

La compensación no borra lo que pasó: lo corrige con otra acción.

### Ventajas y desventajas

| Ventajas | Desventajas |
|---|---|
| Responden a problemas actuales y aceptan cambios | Hay menos ejemplos y material formal |
| Permiten crecer agregando servidores | Cada autor los explica o implementa distinto |
| Aprovechan mejor la nube | Tardan en aprenderse y hay menos especialistas |

---

## 8. Cuándo no usar un patrón

Un patrón agrega clases. Si el problema no existe, solo agrega trabajo.

| Señal | Qué hacer |
|---|---|
| Hay una sola forma de hacer algo y no se espera otra | Una clase normal |
| Se usa el patrón para practicarlo, no porque haga falta | Está bien en un ejercicio, no en un proyecto |
| Nadie del equipo entiende el resultado | Simplificar |

Un buen orden es: escribir la solución simple, notar que el mismo cambio se repite y entonces aplicar el patrón que lo resuelve.

### Cómo elegir

| Si… | Prueba |
|---|---|
| Hay varios `if` para elegir una forma de calcular | Strategy |
| Una biblioteca no encaja con tu código | Adapter |
| La clase no sabe qué objeto exacto crear | Factory Method |
| Varios objetos deben enterarse de un cambio | Observer |
| Hay un constructor con muchos parámetros | Builder |
| Usar algo requiere muchos pasos | Facade |

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre un patrón de diseño y un estilo de arquitectura?</summary>

El patrón resuelve un problema dentro de una parte del código. El estilo define la forma de todo el sistema.
</details>

<details>
<summary>¿Cuáles son los tres grupos de patrones GoF?</summary>

De creación, estructurales y de comportamiento.
</details>

<details>
<summary>¿Por qué puede fallar un Singleton que crea su instancia cuando se pide?</summary>

Porque dos hilos pueden comprobar al mismo tiempo que no existe y crear dos. Se evita creándola al inicio o con un <code>enum</code>.
</details>

<details>
<summary>¿Qué hace que una clase sea un adaptador?</summary>

Que implementa la interfaz que el programa espera y, por dentro, usa una clase con otra interfaz.
</details>

<details>
<summary>¿Strategy y Factory Method resuelven lo mismo?</summary>

No. Strategy cambia <strong>cómo</strong> se hace algo. Factory Method decide <strong>qué objeto</strong> se crea.
</details>

<details>
<summary>¿Qué diferencia hay entre API Gateway y BFF?</summary>

El API Gateway es una entrada para todos. En BFF hay una entrada distinta para cada tipo de cliente.
</details>

<details>
<summary>En una saga, el cobro falla después de apartar el producto. ¿Qué ocurre?</summary>

Se ejecuta la compensación del paso anterior: se libera el producto y se cancela el pedido.
</details>

<details>
<summary>Una tienda calcula el envío por peso, por distancia o gratis. ¿Qué patrón conviene?</summary>

Strategy: cada forma de calcular es una estrategia y el carrito guarda la elegida.
</details>

---

## 10. Para profundizar

- [Catálogo de patrones de diseño](https://refactoring.guru/es/design-patterns/catalog), con ejemplos en Java.
- [Patrones para la nube](https://learn.microsoft.com/es-es/azure/architecture/patterns/), de Microsoft: CQRS, Event Sourcing, Saga, BFF y API Gateway.
- [Patrones de microservicios](https://microservices.io/patterns/), en inglés.

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
