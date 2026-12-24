# Unidad 2 — Arquitecturas y modelado UML

Un modelo es una versión simplificada del sistema. Permite encontrar errores en un dibujo, cuando corregirlos todavía es barato.

## Tabla de Contenidos

1. [Arquitectura de software](#1-arquitectura-de-software)
2. [Bases de la orientación a objetos](#2-bases-de-la-orientación-a-objetos)
3. [Qué es UML](#3-qué-es-uml)
4. [Diagrama de casos de uso](#4-diagrama-de-casos-de-uso)
5. [Diagrama de actividades](#5-diagrama-de-actividades)
6. [Diagrama de clases](#6-diagrama-de-clases)
7. [Diagrama de secuencia](#7-diagrama-de-secuencia)
8. [Diagrama de componentes](#8-diagrama-de-componentes)
9. [Diagrama de despliegue](#9-diagrama-de-despliegue)
10. [Que los diagramas coincidan](#10-que-los-diagramas-coincidan)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Ejercicios resueltos](#12-ejercicios-resueltos)
13. [Tipo examen](#13-tipo-examen)
14. [Para profundizar](#14-para-profundizar)

## 1. Arquitectura de software

Define las partes principales de un sistema, cómo se comunican y qué reglas siguen. Es difícil de cambiar después, así que se decide pronto.

| Estilo | Cómo funciona | Conviene cuando |
|---|---|---|
| Cliente-servidor | El cliente pide y el servidor responde | Muchos usuarios comparten datos |
| En capas | Cada capa usa la de abajo | Se quiere separar pantalla, reglas y datos |
| Monolítica | Todo se publica como una unidad | El equipo o el producto empiezan |
| Microservicios | Servicios independientes que se comunican por API | Varios equipos publican por separado |

```mermaid
flowchart TD
    P["Presentación<br/>pantallas"] --> N["Negocio<br/>reglas y cálculos"]
    N --> D["Datos<br/>consultas"]
    D --> B[("Base de datos")]
```

Con las capas separadas, se puede cambiar la base de datos sin tocar las pantallas.

**Capa** y **nivel** no son lo mismo. Las capas son divisiones del código. Los niveles son equipos distintos. Tres capas pueden estar en una sola computadora.

## 2. Bases de la orientación a objetos

| Pilar | Idea |
|---|---|
| Abstracción | Quedarse con lo importante para el problema |
| Encapsulamiento | Ocultar los datos y dar acceso con métodos |
| Herencia | Una clase amplía a otra |
| Polimorfismo | El mismo mensaje provoca respuestas distintas |

| Visibilidad | Símbolo UML | Acceso en Java |
|---|---|---|
| `public` | `+` | Desde cualquier clase |
| `protected` | `#` | Mismo paquete y subclases |
| Sin modificador | `~` | Mismo paquete |
| `private` | `-` | Solo la propia clase |

Están explicados con código en [Programación orientada a objetos](../../Programación-orientada-a-objetos/README.md).

## 3. Qué es UML

El **lenguaje unificado de modelado** es una notación estándar para describir sistemas. No es un lenguaje de programación ni una metodología: solo indica cómo dibujar.

| Vista | Diagramas | Responde a |
|---|---|---|
| Comportamiento | Casos de uso, actividades, secuencia, estados | ¿Qué hace? |
| Estructura | Clases, objetos, componentes, despliegue, paquetes | ¿De qué está hecho? |

No hacen falta todos. Se eligen los que ayudan a entender o decidir algo.

## 4. Diagrama de casos de uso

Muestra **qué** puede hacer cada actor, sin explicar cómo.

| Elemento | Símbolo | Significado |
|---|---|---|
| Actor | Muñeco | Persona o sistema externo |
| Caso de uso | Óvalo con un verbo | Objetivo del actor |
| Límite | Rectángulo | Lo que pertenece al sistema |
| Asociación | Línea | El actor participa |
| `«include»` | Flecha punteada hacia lo incluido | Se ejecuta **siempre** |
| `«extend»` | Flecha punteada hacia el caso base | Se ejecuta **a veces** |
| Generalización | Flecha con triángulo | «Es un tipo de» |

```mermaid
flowchart LR
    A(["Cliente"]) --- B(["Retirar dinero"])
    B -. "«include»" .-> C(["Validar NIP"])
    D(["Imprimir recibo"]) -. "«extend»" .-> B
```

Validar el NIP ocurre en todos los retiros. Imprimir el recibo es opcional. Observa el sentido de cada flecha: `include` sale del caso base y `extend` llega a él.

### Pasos

1. Identificar a los actores.
2. Preguntar qué quiere lograr cada uno.
3. Dibujar el límite del sistema.
4. Agregar `include` y `extend` solo donde aporten.

### Descripción de un caso de uso

```text
Caso de uso:  Retirar dinero
Actor:        Cliente
Precondición: La tarjeta es válida
Flujo normal: 1. Ingresa el NIP
              2. Ingresa la cantidad
              3. El sistema verifica el saldo
              4. Entrega el dinero
Alternativos: 1a. NIP incorrecto: pide otro intento
              3a. Saldo insuficiente: pide otra cantidad
Resultado:    El saldo disminuye y queda registrado
```

## 5. Diagrama de actividades

Muestra los pasos de un proceso, con decisiones y tareas simultáneas.

| Elemento | Símbolo |
|---|---|
| Inicio | Círculo negro |
| Actividad | Rectángulo redondeado |
| Decisión y fusión | Rombo |
| Condición | Texto entre corchetes: `[saldo suficiente]` |
| División y unión | Barra gruesa |
| Fin de actividad | Círculo negro dentro de otro: termina **todo** |
| Fin de flujo | Círculo con una X: termina solo ese camino |
| Señal | Pentágono al enviar, figura con muesca al recibir |
| Carriles | Columnas con el responsable |

```mermaid
flowchart TD
    I((" ")) --> A["Elegir libro"]
    A --> B{"¿Hay copias?"}
    B -->|Sí| C["Registrar préstamo"]
    B -->|No| D["Avisar que no hay"]
    C --> E["Descontar una copia"]
    C --> F["Enviar correo"]
    E --> G["Entregar libro"]
    F --> G
    G --> Z((("Fin")))
    D --> Z
```

Una **decisión** sigue un solo camino. Una **división** los sigue todos a la vez, y la **unión** espera a que terminen.

No conviene poner en paralelo «guardar» y «mostrar que se guardó»: el mensaje podría aparecer aunque falle el guardado.

## 6. Diagrama de clases

Muestra las clases, sus datos y cómo se relacionan.

```mermaid
classDiagram
    class Libro {
        -String isbn
        -String titulo
        +estaDisponible() boolean
    }
    class Prestamo {
        -Date fechaEntrega
        +calcularMulta() double
    }
    class Persona {
        <<abstract>>
        #String nombre
    }
    Persona <|-- Estudiante
    Persona <|-- Docente
    Persona "1" --> "0..*" Prestamo : solicita
    Prestamo "0..*" --> "1" Libro : incluye
```

### Relaciones

| Relación | Símbolo | Significa | Ejemplo |
|---|---|---|---|
| Asociación | Línea | Se conocen | Cliente — Cuenta |
| Agregación | Rombo vacío | Tiene partes que pueden existir solas | Equipo ◇ Jugador |
| Composición | Rombo lleno | Las partes desaparecen con el todo | Pedido ◆ Renglón |
| Dependencia | Flecha punteada | Lo usa por un momento | Reporte ⇢ Impresora |
| Herencia | Triángulo | «Es un» | Perro ▷ Animal |

### Multiplicidad

| Valor | Significa |
|---|---|
| `1` | Exactamente uno |
| `0..1` | Ninguno o uno |
| `0..*` | Ninguno o varios |
| `1..*` | Al menos uno |

El número se escribe junto a la clase **que se cuenta**. En `Persona "1" --> "0..*" Prestamo`, una persona tiene cero o más préstamos y cada préstamo es de una persona.

Para no invertirlos, se leen en voz alta los dos sentidos.

### Prueba de la herencia

La frase «A **es un** B» debe tener sentido:

- «Un docente es una persona»: correcto.
- «Un cliente es un no cliente»: incorrecto. Hace falta una clase general.

### Tipos de datos

| Dato | Tipo recomendado | Motivo |
|---|---|---|
| Teléfono, NIP, código postal, tarjeta | `String` | No se calculan y pueden empezar con cero |
| Dinero | `BigDecimal` | `double` acumula errores de redondeo |
| Edad | Calcularla | Se obtiene de la fecha de nacimiento |

## 7. Diagrama de secuencia

Muestra los mensajes entre objetos en orden de tiempo, de arriba hacia abajo.

| Elemento | Símbolo |
|---|---|
| Línea de vida | Línea vertical punteada |
| Activación | Barra sobre la línea: está trabajando |
| Mensaje síncrono | Flecha continua con punta llena: espera respuesta |
| Mensaje asíncrono | Flecha continua con punta abierta: no espera |
| Respuesta | Flecha punteada |

| Marco | Uso |
|---|---|
| `alt` | Elegir entre dos o más caminos |
| `opt` | Un camino que puede ocurrir o no |
| `loop` | Repetir |
| `par` | Al mismo tiempo |
| `ref` | Continúa en otro diagrama |

```mermaid
sequenceDiagram
    actor U as Usuario
    participant P as Pantalla
    participant S as Sistema
    participant B as Base de datos
    U->>P: buscar(titulo)
    P->>S: buscarLibro(titulo)
    S->>B: consultar(titulo)
    B-->>S: resultados
    alt Hay coincidencias
        S-->>P: lista
        P-->>U: muestra los libros
    else No hay
        S-->>P: vacío
        P-->>U: muestra «Sin resultados»
    end
```

La condición de un `loop` dice cuándo **se repite**. Para pedir otra vez una cuenta incorrecta es `[la cuenta no existe]`.

Los participantes son objetos o componentes, no acciones: `Carrito`, en lugar de «Agregar artículo al carrito».

## 8. Diagrama de componentes

Muestra las piezas de software y lo que se ofrecen entre sí.

| Interfaz | Símbolo | Quién la dibuja |
|---|---|---|
| Proporcionada | Círculo | Quien **ofrece** el servicio |
| Requerida | Semicírculo | Quien lo **necesita** |

```mermaid
flowchart LR
    I["Interfaz web"] -->|necesita: registrar préstamo| P["Préstamos"]
    I -->|necesita: buscar libro| C["Catálogo"]
    P --> B[("Base de datos")]
    C --> B
```

## 9. Diagrama de despliegue

Muestra en qué equipos se instala cada pieza y cómo se conectan.

| Elemento | Representa |
|---|---|
| Nodo `«device»` | Equipo físico |
| Nodo `«execution environment»` | Entorno: servidor web, máquina virtual de Java |
| Artefacto | Archivo instalado: `.jar`, `.html`, ejecutable |
| Conexión | Protocolo: HTTPS, JDBC |

```mermaid
flowchart LR
    subgraph PC["«device» Computadora"]
        N["Navegador"]
    end
    subgraph SW["«device» Servidor web"]
        A["tienda.jar"]
    end
    subgraph SB["«device» Servidor de datos"]
        B[("Base de datos")]
    end
    N -- HTTPS --> A
    A -- JDBC --> B
```

El navegador no se conecta directamente a la base de datos. El servidor web queda en medio para aplicar las reglas y proteger los datos.

## 10. Que los diagramas coincidan

| Si aparece… | Debe existir… |
|---|---|
| Un caso de uso | Un diagrama de actividades o secuencia que lo explique, si es complejo |
| Un participante en la secuencia | Una clase o un componente |
| Un mensaje a un objeto | Un método en su clase |
| Un dato en una pantalla | Un atributo en alguna clase |

Los errores más graves suelen aparecer al comparar diagramas, no al revisar uno solo.

## 11. Preguntas de repaso

**¿Cuál es la diferencia entre `include` y `extend`?**
`include` se ejecuta siempre. `extend`, solo en ciertos casos.

**¿Composición o agregación entre un libro y sus capítulos?**
Composición: sin el libro, los capítulos no existen.

**¿Qué marco usarías para mostrar un mensaje solo si hay error?**
`opt`, porque tiene un solo camino.

**¿Qué diagrama muestra en qué servidor se instala la aplicación?**
El de despliegue.

## 12. Ejercicios resueltos

**1. Organiza en una jerarquía: manzana, helado, pan, fruta, comida, cereal, naranja, postre, *mousse* de chocolate y *baguette*.**

```mermaid
classDiagram
    Comida <|-- Fruta
    Comida <|-- Cereal
    Comida <|-- Postre
    Fruta <|-- Manzana
    Fruta <|-- Naranja
    Cereal <|-- Pan
    Pan <|-- Baguette
    Postre <|-- Helado
    Postre <|-- MousseDeChocolate
```

Otra respuesta válida pone a `Pan` directamente bajo `Comida`.

**2. Escribe la multiplicidad: «Un cliente hace varios pedidos y cada pedido es de un cliente».**
`Cliente "1" --> "0..*" Pedido`. Se usa cero porque un cliente nuevo todavía no tiene pedidos.

**3. ¿Qué relación hay entre «Comprar» e «Iniciar sesión»?**
Suele ser una **precondición**, no un `include`: el usuario inicia sesión una vez y puede comprar varias.

## 13. Tipo examen

En un cine, el cliente compra boletos eligiendo función y asientos. El pago siempre se valida. Puede agregar palomitas si quiere.

1. Identifica el actor, los casos de uso y sus relaciones.
2. Propón cuatro clases con sus multiplicidades.
3. ¿Qué diagrama usarías para mostrar qué pasa si dos personas eligen el mismo asiento?

<details>
<summary>Respuesta</summary>

1. Actor: cliente. «Comprar boletos» incluye «Validar pago». «Agregar palomitas» extiende «Comprar boletos».
2. `Compra "1" --> "1..*" Boleto`, `Boleto "0..*" --> "1" Funcion`, `Boleto "0..*" --> "1" Asiento`. Un asiento puede tener muchos boletos, pero solo uno por función.
3. El de secuencia, porque importa el orden en que llegan las peticiones.

</details>

## 14. Para profundizar

- [Especificación de UML, OMG](https://www.omg.org/spec/UML/)
- [Casos de uso, uml-diagrams.org](https://www.uml-diagrams.org/use-case-diagrams.html)
- [Diagramas de secuencia, uml-diagrams.org](https://www.uml-diagrams.org/sequence-diagrams.html)
- [Estilos de arquitectura, Microsoft](https://learn.microsoft.com/es-es/azure/architecture/guide/architecture-styles/)
- [Microservicios, Martin Fowler](https://martinfowler.com/articles/microservices.html)

[Volver a la materia](../README.md)
