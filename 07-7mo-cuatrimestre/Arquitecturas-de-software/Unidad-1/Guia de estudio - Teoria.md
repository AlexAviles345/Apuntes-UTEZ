# Fundamentos de arquitectura de software

La arquitectura son las decisiones más importantes de un sistema: en qué partes se divide, qué hace cada una y cómo se comunican. Son las más difíciles de cambiar después.

## Tabla de Contenidos

1. [Qué es la arquitectura de software](#1-qué-es-la-arquitectura-de-software)
2. [Dónde aparece en un proyecto](#2-dónde-aparece-en-un-proyecto)
3. [Requerimientos y atributos de calidad](#3-requerimientos-y-atributos-de-calidad)
4. [Estilos de arquitectura](#4-estilos-de-arquitectura)
5. [Estilos monolíticos](#5-estilos-monolíticos)
6. [Estilos distribuidos](#6-estilos-distribuidos)
7. [Cómo elegir un estilo](#7-cómo-elegir-un-estilo)
8. [Marcos de trabajo de arquitectura](#8-marcos-de-trabajo-de-arquitectura)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Qué es la arquitectura de software

Es la estructura de un sistema. Describe tres cosas:

- **Los elementos:** aplicaciones, módulos, servicios y bases de datos.
- **Sus relaciones:** quién llama a quién y con qué protocolo.
- **Sus propiedades:** lo que se espera de cada uno, como su velocidad o su seguridad.

### Una ciudad como ejemplo

| Ciudad | Sistema de una tienda en línea |
|---|---|
| Edificios | Módulos: pedidos, pagos, inventario, notificaciones |
| Calles | Comunicación entre módulos: llamadas HTTP o mensajes |
| Parques y plazas | Interfaz: lo que usan los clientes |
| Red eléctrica y puentes | Infraestructura: servidores, bases de datos y APIs |
| Policía y semáforos | Seguridad y reglas de acceso |

Pintar un edificio es fácil. Mover una calle no lo es: afecta a todos los que la usan. Con el código pasa igual.

### Para qué sirve

- **Cambiar sin romper.** Si cada parte tiene una sola responsabilidad, un cambio afecta a pocas.
- **Trabajar en equipo.** Cada grupo puede avanzar en su parte si acuerdan cómo se conectan.
- **Detectar problemas pronto.** Corregir un diagrama cuesta minutos. Corregir un sistema en uso puede costar meses.

Una buena arquitectura busca que el sistema sea **modular** (partes separadas), **escalable** (soporta más uso), **flexible** (acepta cambios), **segura** y **tolerante a fallos** (si una parte falla, el resto sigue).

---

## 2. Dónde aparece en un proyecto

Se define después de conocer los requerimientos y antes de programar. Las etapas de siempre son: requerimientos, diseño, programación, pruebas, publicación y mantenimiento.

| Modelo | Cómo avanza | Cuándo se define la arquitectura |
|---|---|---|
| Cascada | Una etapa termina antes de empezar la otra | Completa, al inicio |
| Prototipos | Se muestra una versión, se corrige y se repite | Cuando el prototipo se aprueba |
| Evolutivo | El sistema crece en versiones | Una base al inicio, que se ajusta |
| Espiral | En cada vuelta se analizan los riesgos | En cada vuelta, empezando por lo más riesgoso |
| Basado en componentes | Se arma con piezas que ya existen | Al inicio: decide qué piezas caben |

Los modelos se explican con más detalle en [metodologías y modelado](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/README.md).

### Los tres primeros pasos

1. **Elegir el estilo:** la forma general del sistema.
2. **Elegir los patrones de diseño:** soluciones para problemas dentro del código. Se ven en la [unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).
3. **Diseñar los componentes:** qué hace cada parte y cómo se usa.

---

## 3. Requerimientos y atributos de calidad

| Tipo | Responde a | Ejemplo en una tienda |
|---|---|---|
| **Funcional** | ¿Qué hace el sistema? | El cliente puede cancelar un pedido |
| **No funcional** | ¿Qué tan bien lo hace? | El catálogo carga en menos de 2 segundos |

Los no funcionales también se llaman **atributos de calidad**. Son los que más influyen en la arquitectura: «vender productos» se puede hacer con cualquier estilo, pero «atender a un millón de personas a la vez» descarta varios.

### Los más comunes

| Atributo | Qué busca | Cómo ayuda la arquitectura |
|---|---|---|
| Rendimiento | Responder rápido | Menos llamadas entre partes |
| Escalabilidad | Soportar más uso | Poder repetir solo la parte saturada |
| Disponibilidad | Que siempre esté en línea | Tener reemplazos para lo que falle |
| Seguridad | Proteger datos y accesos | Poner lo más delicado detrás de más barreras |
| Mantenibilidad | Cambiar con poco esfuerzo | Partes independientes |
| Usabilidad | Que sea fácil de usar | Mensajes claros y respuesta inmediata |
| Accesibilidad | Que lo use cualquier persona | Teclado, lectores de pantalla y buen contraste |
| Compatibilidad | Funcionar en varios entornos | Navegadores, sistemas operativos y versiones anteriores |

### Escribirlos para poder comprobarlos

«El sistema debe ser rápido» no se puede probar. Un **escenario** lo hace concreto con seis datos:

| Parte | Ejemplo |
|---|---|
| Fuente: quién lo provoca | Un cliente |
| Estímulo: qué hace | Busca un producto |
| Artefacto: qué parte responde | El servicio de catálogo |
| Ambiente: en qué situación | Con 1,000 personas conectadas |
| Respuesta: qué debe pasar | Muestra los resultados |
| Medida: cómo se comprueba | En menos de 2 segundos en 95 de cada 100 búsquedas |

### No se puede tener todo

Mejorar un atributo suele afectar a otro. Esa elección se llama ***trade-off*** o concesión:

- **Seguridad y usabilidad:** pedir un código en cada acceso protege más y molesta más.
- **Seguridad y rendimiento:** cifrar y revisar permisos toma tiempo.
- **Escalabilidad y simplicidad:** dividir el sistema permite crecer, pero cuesta más operarlo.

Conviene escoger los cinco o seis atributos más importantes y aceptar que los demás serán solo suficientes. Además, cada palabra se debe aclarar: «escalable» puede significar más usuarios, más datos o más sucursales.

---

## 4. Estilos de arquitectura

Un estilo define la forma general del sistema. La primera diferencia es cómo se publica:

| | Monolítico | Distribuido |
|---|---|---|
| Publicación | Todo junto, como una sola pieza | Varias piezas por separado |
| Comunicación | Llamadas dentro del mismo programa | Por la red |
| Ventaja | Simple de crear, probar y operar | Cada parte crece o cambia sola |
| Dificultad | Para cambiar algo se publica todo | La red falla y hay más que vigilar |
| Estilos | Capas, microkernel | Eventos, microservicios, basado en servicios |

Monolítico no significa mal hecho. Es una buena forma de empezar.

---

## 5. Estilos monolíticos

### Capas

El código se separa por tipo de tarea. Cada capa usa la que está debajo.

```mermaid
flowchart TD
    P[Presentación: pantallas] --> N[Negocio: reglas]
    N --> D[Datos: consultas]
    D --> BD[(Base de datos)]
    S[Capa paralela: seguridad, registros y errores] -.- P
    S -.- N
    S -.- D
```

| Tipo de capa | Regla |
|---|---|
| **Cerrada** | No se puede saltar: presentación pide a negocio, nunca a datos |
| **Abierta** | Se puede saltar cuando no aporta nada |
| **Paralela** | La usan todas. Ahí van la seguridad, los registros, los errores y los objetos que se comparten, como los DTO |

| Ventajas | Desventajas |
|---|---|
| Permite pensar en una capa a la vez | Un campo nuevo cambia todas las capas |
| Se puede cambiar una capa por dentro sin afectar a las demás | Cada capa agrega un paso |
| Una capa se puede reutilizar | Puede haber capas que solo pasan los datos |

**Úsalo** en sistemas pequeños, con poco tiempo o dinero, o con un equipo que empieza.

### Microkernel

Tiene un **núcleo** pequeño con lo indispensable y **plugins** que agregan funciones. Los plugins siguen un **contrato**: la forma acordada de conectarse.

```mermaid
flowchart LR
    P1[Plugin: corrector] --> N((Núcleo del editor))
    P2[Plugin: tema oscuro] --> N
    P3[Plugin: Git] --> N
```

Un navegador con extensiones funciona así: abre páginas sin ninguna, y cada extensión agrega algo.

| Ventajas | Desventajas |
|---|---|
| Se agregan funciones sin tocar el núcleo | Es difícil decidir qué va en el núcleo |
| Crece poco a poco | Cambiar el contrato afecta a todos los plugins |
| Las reglas particulares quedan fuera del núcleo | |

**Úsalo** en productos que cada cliente personaliza, en herramientas con pasos configurables, como la integración continua, o para conectar distintos equipos.

La kata de [calificación de tareas](../Unidad-2/Trabajos/2.%20kata-calificacion-de-tareas/README.md) compara estos dos estilos con el mismo problema.

---

## 6. Estilos distribuidos

### Orientado a eventos

Un **evento** es un aviso de algo que ya pasó, como «pago aprobado». Quien lo publica no espera respuesta. Hay dos formas de organizarlo:

**Con bróker.** El bróker reparte el evento y cada quien sabe qué hacer.

```mermaid
flowchart LR
    P[Pagos] -- pago aprobado --> B[[Bróker]]
    B --> I[Inventario: descuenta]
    B --> E[Envíos: crea la guía]
    B --> N[Notificaciones: envía el correo]
```

**Con mediador.** El mediador conoce los pasos y ordena cada uno.

```mermaid
sequenceDiagram
    participant M as Mediador
    participant I as Inventario
    participant E as Envíos
    participant N as Notificaciones
    M->>I: 1. Descuenta el producto
    I-->>M: Listo
    M->>E: 2. Crea la guía
    E-->>M: Listo
    M->>N: 3. Avisa al cliente
```

| | Bróker | Mediador |
|---|---|---|
| Se parece a | Un cartero: solo entrega | Un director de orquesta: indica cuándo |
| Los pasos ocurren | Al mismo tiempo | En orden |
| Si un paso falla | Es difícil saber dónde se quedó | El mediador lo sabe y puede corregir |

| Ventajas | Desventajas |
|---|---|
| Las partes no se conocen entre sí | Es difícil seguir qué pasó y en qué orden |
| Es fácil agregar otro receptor | No hay una transacción que cubra todo |
| Soporta mucho volumen | Los datos tardan un poco en coincidir |

**Úsalo** cuando varios sistemas reaccionan a lo mismo, o llegan muchos datos en tiempo real, como los de sensores.

### Microservicios

El sistema se divide en servicios pequeños. Cada uno se publica solo y tiene **su propia base de datos**, que nadie más consulta.

```mermaid
flowchart TD
    C[Cliente] --> G[API Gateway]
    G --> A[Pedidos] --> DA[(BD pedidos)]
    G --> B[Catálogo] --> DB[(BD catálogo)]
    G --> D[Usuarios] --> DD[(BD usuarios)]
```

| Ventajas | Desventajas |
|---|---|
| Se publica un servicio sin detener los demás | Hay mucho que publicar, vigilar y registrar |
| Se repite solo el que está saturado | A veces se repite código o datos |
| Cada uno puede usar otro lenguaje | Es difícil decidir el tamaño correcto |

**El tamaño** no se mide en líneas. Un servicio debe cubrir una parte del negocio completa. Si dos servicios siempre cambian juntos, quizá son uno. Se practica en la kata de [reservas de restaurantes](../Unidad-2/Trabajos/3.%20kata-reservas-de-restaurantes/README.md).

### Basado en servicios

Es un punto medio: entre 4 y 12 servicios más grandes, publicados por separado, que casi siempre comparten **una base de datos**.

| Ventajas | Desventajas |
|---|---|
| Menos comunicación por la red | Un cambio en la base puede afectar a todos |
| Se pueden usar transacciones normales | No escala tan bien como los microservicios |
| Más fácil de operar que los microservicios | |

Se usa en el trabajo de [inscripción a deportes](../Unidad-2/Trabajos/4.%20inscripcion-a-deportes/README.md).

### Otros estilos

| Estilo | Idea | Ejemplo |
|---|---|---|
| Cliente-servidor | Uno pide y otro responde | Un navegador y una página web |
| Tuberías y filtros | Cada paso transforma los datos y los pasa al siguiente | `cat ventas.txt \| sort \| uniq` en Linux |
| *Serverless* | Se publican funciones y la nube las ejecuta cuando hacen falta | Reducir una foto al subirla |

---

## 7. Cómo elegir un estilo

| Si el proyecto… | Considera |
|---|---|
| Es pequeño, con poco tiempo o un equipo que empieza | Capas |
| Es un producto que cada cliente extiende | Microkernel |
| Tiene áreas claras, pero no necesita escalar mucho | Basado en servicios |
| Tiene varios equipos y partes con cargas muy distintas | Microservicios |
| Reacciona a muchos avisos en tiempo real | Eventos |

Se pueden combinar. Por ejemplo, microservicios que se avisan con eventos y que por dentro están hechos en capas.

Al decidir, anota **qué se eligió, por qué y qué se descartó**. Esa nota se llama ADR (*Architecture Decision Record*) y evita repetir la discusión meses después.

---

## 8. Marcos de trabajo de arquitectura

Un **framework de programación**, como Spring Boot o React, da código para construir. Un **framework de arquitectura** da una guía para describir y planear los sistemas de toda una empresa. Busca que la tecnología apoye los objetivos del negocio.

| Marco | Origen | Cómo organiza la información |
|---|---|---|
| **Zachman** | John Zachman, 1987 | Una tabla de 6 preguntas por 6 puntos de vista: 36 celdas |
| **TOGAF** | The Open Group | Cuatro áreas y un ciclo de trabajo llamado ADM |
| **DoDAF** | Defensa de Estados Unidos | Ocho puntos de vista con modelos definidos |
| **IAF** | Capgemini | Cuatro áreas por cuatro niveles de detalle |

También se menciona **ATOM**, que revisa arquitectura, tecnología, organización y gestión. Tiene muy poca documentación pública.

### Zachman

Las columnas son preguntas: **qué** (datos), **cómo** (procesos), **dónde** (lugares), **quién** (personas), **cuándo** (tiempos) y **por qué** (motivos). Las filas son quienes miran el sistema, desde la dirección hasta quien lo usa.

Sirve para comprobar que nada se olvidó. No dice en qué orden trabajar.

### TOGAF

Divide la empresa en cuatro arquitecturas: **negocio**, **datos**, **aplicaciones** y **tecnología**. Su método, el **ADM**, indica los pasos: definir la visión, describir cómo está cada área y cómo debería estar, planear el cambio, vigilarlo y volver a empezar. Es el más usado.

### DoDAF

Nació para sistemas militares, donde muchos equipos deben entenderse. Sus puntos de vista son: general, capacidades, datos e información, operación, proyectos, servicios, estándares y sistemas.

### IAF

Cruza cuatro áreas con cuatro niveles. Con el ejemplo de una tienda que quiere vender por internet:

| Área | Qué describe | Ejemplo |
|---|---|---|
| Negocio | Procesos y personas | Recibir el pedido, cobrar y entregar |
| Información | Datos necesarios | Productos, clientes y estado del pedido |
| Sistemas de información | Aplicaciones | Página web, control de pedidos y pasarela de pago |
| Infraestructura tecnológica | Equipos y servicios | Servidores en la nube, red y base de datos |

| Nivel | Pregunta |
|---|---|
| Contextual | ¿Por qué se hace? |
| Conceptual | ¿Qué se necesita? |
| Lógico | ¿Cómo funcionará? |
| Físico | ¿Con qué se construye? |

Además toma en cuenta la seguridad y el gobierno en todas las áreas. Si se cambia una aplicación, obliga a preguntar si los datos y los equipos la soportan.

| Ventajas | Desventajas |
|---|---|
| Une el lenguaje del negocio con el técnico | Es mucho para una empresa pequeña |
| Evita pagar tecnología que no apoya un objetivo | Requiere capacitación y tiempo |
| No depende de un fabricante | Hay menos ejemplos públicos que de TOGAF |

### ¿Hace falta uno?

Para un proyecto escolar o una empresa pequeña, no. Bastan una lista de atributos de calidad, unos diagramas y las decisiones anotadas. Los marcos ayudan cuando hay decenas de sistemas y equipos.

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué describe la arquitectura de un sistema?</summary>

Sus elementos, cómo se relacionan y qué se espera de cada uno.
</details>

<details>
<summary>¿Por qué los requerimientos no funcionales influyen más en la arquitectura?</summary>

Porque la misma función se puede construir con cualquier estilo. Lo que descarta opciones es la cantidad de usuarios, la velocidad, la seguridad o el presupuesto.
</details>

<details>
<summary>Corrige este requerimiento: «el sistema debe ser seguro».</summary>

Hay que hacerlo comprobable. Por ejemplo: «después de 5 contraseñas incorrectas seguidas, la cuenta se bloquea 15 minutos».
</details>

<details>
<summary>¿Qué diferencia hay entre una capa cerrada y una abierta?</summary>

La cerrada obliga a pasar por ella. La abierta se puede saltar.
</details>

<details>
<summary>¿Cuándo conviene un mediador en lugar de un bróker?</summary>

Cuando los pasos tienen un orden o hay que saber qué hacer si uno falla.
</details>

<details>
<summary>¿Cuál es la diferencia principal entre microservicios y basado en servicios?</summary>

En microservicios cada uno es pequeño y tiene su propia base de datos. En basado en servicios son pocos, más grandes y suelen compartir la base.
</details>

<details>
<summary>Una escuela quiere un sistema de inscripciones con tres programadores y cuatro meses. ¿Qué estilo usarías?</summary>

Capas. El equipo y el tiempo son limitados y no hay partes que necesiten crecer por separado. Los microservicios agregarían trabajo de operación sin una ventaja clara.
</details>

<details>
<summary>¿Qué diferencia hay entre Spring Boot y TOGAF, si los dos son frameworks?</summary>

Spring Boot da código para construir una aplicación. TOGAF da un método para planear los sistemas de una empresa.
</details>

---

## 10. Para profundizar

- [Guía de arquitectura de aplicaciones](https://learn.microsoft.com/es-es/azure/architecture/guide/architecture-styles/), de Microsoft, con estilos y cuándo usarlos.
- [Microservices](https://martinfowler.com/articles/microservices.html), de Martin Fowler, en inglés.
- [TOGAF](https://www.opengroup.org/togaf), de The Open Group, en inglés.
- [DoDAF 2.02](https://dodcio.defense.gov/Library/DoD-Architecture-Framework/), en inglés.
- [Ejemplos de ADR](https://adr.github.io/), en inglés.

[Siguiente unidad: modelado](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
