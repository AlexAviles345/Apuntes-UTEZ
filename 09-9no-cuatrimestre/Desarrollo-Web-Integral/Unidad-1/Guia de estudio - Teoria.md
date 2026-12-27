# Metodologías y arquitectura de referencia

Cómo organizar al equipo y cómo dividir el sistema antes de escribir código. Se comparan Cascada, RUP, Scrum y Shape Up con un mismo caso, y después se arma la base de un proyecto web formado por varios servicios.

## Tabla de Contenidos

1. [Para qué sirve una metodología](#1-para-qué-sirve-una-metodología)
2. [Cuatro formas de trabajar](#2-cuatro-formas-de-trabajar)
3. [Cascada con un ejemplo](#3-cascada-con-un-ejemplo)
4. [Un cambio a media obra](#4-un-cambio-a-media-obra)
5. [Historias de usuario](#5-historias-de-usuario)
6. [Shape Up](#6-shape-up)
7. [Escribir un pitch](#7-escribir-un-pitch)
8. [La gráfica de colina](#8-la-gráfica-de-colina)
9. [Cómo elegir](#9-cómo-elegir)
10. [Qué documentos entrega cada una](#10-qué-documentos-entrega-cada-una)
11. [Arquitectura de referencia](#11-arquitectura-de-referencia)
12. [El recorrido de una petición](#12-el-recorrido-de-una-petición)
13. [Un repositorio para todo](#13-un-repositorio-para-todo)
14. [Ramas de trabajo](#14-ramas-de-trabajo)
15. [Errores frecuentes](#15-errores-frecuentes)
16. [Glosario](#16-glosario)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Para qué sirve una metodología

Una **metodología** es un acuerdo sobre cómo se trabaja: quién decide, en qué orden se hacen las cosas y cuándo se revisa el avance. No garantiza que el proyecto salga bien, pero evita que cada quien trabaje a su manera.

Piensa en una mudanza. Se puede empacar toda la casa y hacer un solo viaje, o llevar primero lo que se usa a diario y volver por lo demás. Las dos formas funcionan; lo que no funciona es que la mitad de la familia haga una y la otra mitad, la otra.

Sin un acuerdo aparecen siempre los mismos problemas:

| Problema | Ejemplo |
|---|---|
| **Nadie sabe qué sigue** | Dos personas hacen la misma pantalla |
| **El alcance crece solo** | "Ya que estás en eso, agrega también..." |
| **Los errores se ven tarde** | El cliente ve el sistema el último día |
| **No hay forma de decir que terminó** | "Ya casi queda" durante tres semanas |

---

## 2. Cuatro formas de trabajar

| | Cascada | RUP | Scrum | Shape Up |
|---|---|---|---|---|
| **Idea central** | Una fase termina antes de empezar la siguiente | Fases con varias vueltas, atacando primero lo riesgoso | Entregas cortas que se revisan | Tiempo fijo y alcance ajustable |
| **Duración del ciclo** | Todo el proyecto | Varias iteraciones por fase | 1 a 4 semanas | 6 semanas y 2 de descanso |
| **Quién decide qué se hace** | El documento de requisitos | Los casos de uso | Product Owner | Una mesa de apuestas |
| **Qué pasa si no alcanza el tiempo** | Se retrasa la entrega | Se pasa a otra iteración | Vuelve a la lista | Se recorta o se detiene |
| **Cuándo ve algo el cliente** | Al final | Al cerrar cada iteración | Al cerrar cada sprint | Al cerrar el ciclo |

Tres de ellas ya están explicadas con detalle en otras materias:

- [Cascada, V, espiral y RUP](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-4/Guia%20de%20estudio%20-%20Teoria.md)
- [Scrum paso a paso, XP y Kanban](../../../07-7mo-cuatrimestre/Metodologias-para-el-desarrollo-de-proyectos/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#3-scrum-las-responsabilidades)

Aquí se ve qué cambia en la práctica cuando el mismo proyecto se hace de una forma o de otra.

### Las fases de RUP en una línea

| Fase | Pregunta que responde |
|---|---|
| **Inicio** | ¿Vale la pena hacerlo? |
| **Elaboración** | ¿Qué arquitectura usamos y qué puede salir mal? |
| **Construcción** | ¿Cómo lo programamos por partes? |
| **Transición** | ¿Cómo lo entregamos a quien lo va a usar? |

---

## 3. Cascada con un ejemplo

> **Caso.** Una biblioteca escolar quiere un sistema para prestar libros. Cada alumno puede tener hasta tres a la vez y debe devolverlos en siete días.

```mermaid
flowchart LR
    R["Requisitos"] --> D["Diseño"] --> P["Programación"] --> T["Pruebas"] --> E["Entrega"]
```

Cada fase produce un documento, y la siguiente se apoya en él.

**1. Requisitos.** Se escriben como frases que se pueden comprobar:

| Clave | Requisito |
|---|---|
| R1 | El sistema registra un préstamo con alumno, libro y fecha |
| R2 | Un alumno no puede tener más de tres libros a la vez |
| R3 | La fecha de devolución es siete días después del préstamo |
| R4 | La lista de préstamos marca los que ya vencieron |

**2. Diseño.** Se decide cómo se va a cumplir, todavía sin programar:

```mermaid
flowchart TD
    A["Escanear credencial"] --> B{"¿Tiene menos de 3?"}
    B -- "Sí" --> C["Escanear libro"] --> D["Guardar con fecha + 7 días"]
    B -- "No" --> E["Avisar y mostrar los que tiene"]
```

**3. Programación.** Se sigue el diseño. Si falta algo, se vuelve al documento; no se improvisa.

**4. Pruebas.** Cada requisito tiene al menos una:

| Requisito | Prueba | Resultado esperado |
|---|---|---|
| R2 | Prestar un cuarto libro al mismo alumno | Se rechaza y se muestran los tres que tiene |
| R3 | Prestar el 28 de febrero de un año normal | Vence el 7 de marzo |
| R4 | Revisar un préstamo de hace ocho días | Aparece como vencido |

**5. Entrega.** Sistema, manual y lista de lo que se probó.

> La tabla que une cada requisito con su prueba se llama **matriz de trazabilidad**. Si un requisito no tiene prueba, nadie sabe si se cumplió.

---

## 4. Un cambio a media obra

El sistema está en pruebas y la escuela avisa: *"los maestros también van a pedir libros, hasta diez y por un mes"*. Parece un cambio pequeño. Esto es lo que toca:

| Fase | Qué hay que rehacer |
|---|---|
| Requisitos | R2 y R3 dejan de ser un número fijo: dependen del tipo de persona |
| Diseño | Falta un dato en la base y una decisión en el diagrama |
| Programación | El `3` y el `7` estaban escritos en el código |
| Pruebas | Se repiten las de alumno y se agregan las de maestro |

Por eso Cascada encarece los cambios tardíos: cada uno recorre otra vez todas las fases.

Con las otras formas de trabajar, el mismo cambio se atiende así:

| Metodología | Qué pasa con el cambio |
|---|---|
| **RUP** | Se analiza su riesgo y entra en la siguiente iteración |
| **Scrum** | Se anota en la lista del producto y se ordena por valor |
| **Shape Up** | No interrumpe el ciclo; se prepara como propuesta para el siguiente |

> **Regla práctica:** un número que el cliente puede cambiar no se escribe dentro del código. Va en una tabla o en un archivo de configuración.

---

## 5. Historias de usuario

Una **historia** dice quién necesita algo, qué necesita y para qué. Los **criterios de aceptación** dicen cómo se comprueba.

```text
Como encargada de la biblioteca,
quiero ver los préstamos vencidos al abrir el sistema,
para llamar a esos alumnos antes de que termine la semana.

Criterios de aceptación
1. Dado un préstamo que venció ayer, cuando abro el inicio, entonces aparece en rojo.
2. Dado un préstamo que vence hoy, cuando abro el inicio, entonces todavía no aparece.
3. Si no hay vencidos, se lee "Todo al día".
```

El segundo criterio es el más valioso: aclara el caso límite que nadie pregunta y que casi siempre se programa mal.

La plantilla y los errores comunes están en [Documentar requisitos](../../../07-7mo-cuatrimestre/Metodologias-para-el-desarrollo-de-proyectos/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#5-documentar-requisitos).

---

## 6. Shape Up

**Shape Up** nació en Basecamp, una empresa que hace software para organizar equipos. Cambia la pregunta de siempre. En lugar de *"¿cuánto tardará esto?"*, pregunta *"¿cuánto tiempo merece esto?"*.

Es como comprar un regalo: no eliges el regalo y luego ves cuánto cuesta. Decides cuánto quieres gastar y buscas el mejor que quepa en ese presupuesto.

```mermaid
flowchart LR
    S["Dar forma<br>preparar la propuesta"] --> A["Apostar<br>elegir qué se hace"] --> C["Construir<br>6 semanas"] --> E["Enfriamiento<br>2 semanas"] --> S
```

| Término | Qué significa | Ejemplo |
|---|---|---|
| **Apetito** (*appetite*) | Tiempo que se está dispuesto a invertir | "Esto merece dos semanas, no seis" |
| **Dar forma** (*shaping*) | Definir la solución a grandes rasgos | Un dibujo a lápiz, no una pantalla terminada |
| **Pitch** | Documento corto con la propuesta | Una o dos páginas |
| **Mesa de apuestas** (*betting table*) | Reunión donde se elige qué entra al ciclo | Se eligen dos de siete propuestas |
| **Hoyo de conejo** (*rabbit hole*) | Detalle que puede comerse todo el tiempo | "¿Y si hay dos lectores de código?" |
| **Fuera de alcance** (*no-gos*) | Lo que a propósito no se hará | "No habrá aplicación móvil" |
| **Alcances** (*scopes*) | Partes que se pueden terminar por separado | "Registrar préstamo", "avisar vencidos" |
| **Cortacircuitos** (*circuit breaker*) | Si no se termina en el ciclo, se detiene | No hay prórroga automática |

### Por qué detener en lugar de alargar

Si un proyecto de seis semanas no se terminó, algo no se entendió. Darle más tiempo suele esconder el problema. El cortacircuitos obliga a parar, pensar y decidir si vale la pena proponerlo de otra forma.

### No existe la lista eterna de pendientes

Una propuesta que no se elige no se guarda en una lista. Si de verdad importa, alguien volverá a presentarla. Así no se acumulan cientos de ideas viejas que nadie va a leer.

---

## 7. Escribir un pitch

Tiene cinco partes. Este es para la misma biblioteca:

> **Problema.** Cada viernes la encargada revisa un cuaderno de 40 hojas para saber quién no ha devuelto un libro. Tarda dos horas y se le pasan varios.
>
> **Apetito.** Dos semanas, dos personas.
>
> **Solución.** Al abrir el sistema aparece una sola lista: nombre, libro y días de retraso, del más atrasado al menos atrasado. Un botón marca "ya avisé".
>
> **Hoyos de conejo.** Los días de vacaciones complican la cuenta. En esta versión se cuentan todos los días y se aclara en la pantalla.
>
> **Fuera de alcance.** No se envían correos, no se cobran multas y no hay reportes por mes.

Lo que lo hace bueno:

- El problema se cuenta con una **situación real**, no con "falta un módulo de reportes".
- La solución es concreta, pero deja decisiones a quien la construye.
- Dice con claridad **qué no se hará**. Es la parte que más discusiones evita.

---

## 8. La gráfica de colina

"Llevamos el 80 %" no dice nada: el último 20 % puede ser lo más difícil. Shape Up muestra el avance como una colina.

```text
                 ya sabemos cómo
                      ____
                   /        \
     averiguar   /            \   hacer
   qué y cómo  /                \  lo que ya se sabe
             /                    \
   ________/                        \________
   inicio                              terminado
```

| Alcance | Lugar | Qué quiere decir |
|---|---|---|
| Registrar préstamo | Bajando, casi al final | Solo faltan detalles |
| Calcular retraso | En la punta | Ya se probó que funciona; falta la pantalla |
| Leer la credencial | Subiendo | Todavía no se sabe qué lector sirve |

Un punto que lleva una semana sin moverse de la subida es la señal de que alguien necesita ayuda, aunque no la haya pedido.

---

## 9. Cómo elegir

| Situación | Conviene | Por qué |
|---|---|---|
| Requisitos claros, contrato cerrado o trámite legal | Cascada | El cambio es raro y todo debe quedar por escrito |
| Sistema grande con partes riesgosas | RUP | Ataca el riesgo antes de construir |
| Requisitos que cambian y cliente disponible | Scrum | Corrige cada pocas semanas |
| Producto propio y equipo con experiencia | Shape Up | Hay libertad para recortar el alcance |
| Soporte: llegan fallas todos los días | Kanban | No se puede planear por ciclos |

Tres preguntas que ayudan a decidir:

1. ¿Qué tan seguro es que los requisitos no van a cambiar?
2. ¿Con qué frecuencia puede el cliente revisar?
3. ¿Qué es fijo: la fecha, el alcance o el presupuesto?

Si la fecha y el alcance son fijos a la vez, lo único que se puede mover es la calidad. Ese es el proyecto que más problemas da.

---

## 10. Qué documentos entrega cada una

| Metodología | Al empezar | Durante | Al terminar |
|---|---|---|---|
| **Cascada** | Documento de requisitos | Diseño, plan y casos de prueba | Manual y acta de entrega |
| **RUP** | Visión y lista de riesgos | Casos de uso y arquitectura | Manual y plan de instalación |
| **Scrum** | Lista del producto ordenada | Lista del sprint, tablero e incremento | Resultado de la revisión y de la retrospectiva |
| **Shape Up** | Pitch | Alcances y gráfica de colina | Lo publicado y lo que se recortó |

Un documento que nadie consulta no es evidencia de orden: es trabajo perdido. Antes de escribirlo conviene saber quién lo va a leer.

---

## 11. Arquitectura de referencia

Una **arquitectura de referencia** es un plano base que varios equipos comparten para no empezar de cero. La de esta materia separa la aplicación en tres niveles:

```mermaid
flowchart TB
    subgraph Navegador
        H["Contenedor (webshell)<br>menú y sesión"] --> M1["Microfrontend<br>Préstamos"]
        H --> M2["Microfrontend<br>Catálogo"]
    end
    M1 --> G["API Gateway"]
    M2 --> G
    G --> S1["Servicio de préstamos"] --> D1[("Base 1")]
    G --> S2["Servicio de catálogo"] --> D2[("Base 2")]
    S2 --> R[("Redis")]
```

| Pieza | Responsabilidad | Tecnología de la materia |
|---|---|---|
| **Contenedor** | Menú, sesión y diseño común | Next.js o React |
| **Microfrontend** | Las pantallas de un solo tema | React |
| **API Gateway** | Única entrada; reenvía, limita y registra | NestJS |
| **Microservicio** | Las reglas de un solo tema, con su propia base | NestJS y Prisma |
| **Base de datos** | Guardar | PostgreSQL |
| **Caché** | Responder más rápido lo que se repite | Redis |
| **Contrato** | Decir qué recibe y qué devuelve cada API | OpenAPI |

### SOFEA

**SOFEA** (*Service-Oriented Front-End Architecture*) es la idea de que el navegador se encarga de toda la presentación y el servidor solo entrega datos.

| Antes | Con SOFEA |
|---|---|
| El servidor arma cada página HTML | El servidor responde JSON |
| Cambiar una pantalla obliga a tocar el servidor | La interfaz y la API cambian por separado |
| La API solo sirve a esa página | La misma API sirve a la web y al celular |

Next.js mezcla las dos ideas: puede armar una parte en el servidor para que cargue rápido y dejar el resto al navegador. Se explica en la [Unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#3-componentes-de-servidor-y-de-cliente).

### Preguntas que hay que responder antes de programar

| Tema | Pregunta |
|---|---|
| **Comunicación** | ¿Los servicios se llaman entre sí o se avisan con eventos? |
| **Datos** | ¿Cada servicio tiene su base? ¿Qué pasa si uno necesita datos de otro? |
| **Errores** | Si un servicio no responde, ¿se cae todo o solo esa parte? |
| **Seguridad** | ¿Quién revisa la sesión: el gateway, cada servicio o los dos? |
| **Contrato** | ¿Cómo se avisa que una API cambió? |

### ¿Hace falta todo esto?

Para un proyecto escolar o una empresa pequeña, casi nunca. Un **monolito bien ordenado**, con carpetas por tema, se construye y se publica más rápido. Los microservicios resuelven un problema de equipos grandes: que veinte personas puedan publicar sin estorbarse. Si hay cuatro, el costo supera al beneficio.

La comparación completa está en [Fundamentos de arquitectura](../../../07-7mo-cuatrimestre/Arquitecturas-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-estilos-distribuidos).

---

## 12. El recorrido de una petición

```mermaid
sequenceDiagram
    participant N as Navegador
    participant G as API Gateway
    participant P as Servicio de préstamos
    participant C as Servicio de catálogo
    N->>G: POST /prestamos con el token
    G->>G: ¿El token es válido?
    G->>P: Reenvía con el id de la persona
    P->>C: ¿El libro 42 está disponible?
    C-->>P: Sí
    P->>P: ¿Tiene menos de tres? Guarda
    P-->>G: 201 con el préstamo
    G-->>N: 201
```

Dos detalles importantes:

- El gateway comprueba **quién** es la persona. El servicio comprueba **si puede** hacer esa operación. No basta con lo primero.
- Si el catálogo no responde, el servicio de préstamos debe contestar un error claro en poco tiempo, no quedarse esperando.

---

## 13. Un repositorio para todo

Un **monorepo** guarda varios proyectos en un mismo repositorio.

```text
biblioteca/
├── apps/
│   ├── web/                # contenedor
│   └── prestamos-web/      # microfrontend
├── services/
│   ├── api-gateway/
│   ├── prestamos/
│   └── catalogo/
├── packages/
│   ├── ui/                 # botones, tarjetas y colores compartidos
│   └── contratos/          # tipos generados desde OpenAPI
├── docs/
│   ├── 01-vision.md
│   ├── 02-arquitectura.md
│   ├── decisiones/         # por qué se eligió cada cosa
│   └── 03-como-ejecutar.md
├── docker-compose.yml      # bases y Redis para trabajar en local
└── pnpm-workspace.yaml
```

| | Monorepo | Un repositorio por servicio |
|---|---|---|
| **Cambio que toca dos partes** | Un solo commit | Dos commits que hay que coordinar |
| **Código compartido** | Se usa directo | Se publica como paquete |
| **Permisos** | Todos ven todo | Se controlan por repositorio |
| **Pruebas automáticas** | Hay que indicar qué probar | Se prueba solo ese servicio |

En `decisiones/` se guarda un archivo corto por cada elección importante: qué se decidió, qué otras opciones había y por qué. Se le conoce como **ADR** (*Architecture Decision Record*) y evita volver a discutir lo mismo cada seis meses.

### npm, pnpm y las dependencias escondidas

Los dos instalan paquetes. `npm` pone todo en una carpeta plana, así que un proyecto puede usar por accidente un paquete que nunca declaró. `pnpm` guarda una sola copia en el disco y solo deja usar lo que está en `package.json`.

| | npm | pnpm |
|---|---|---|
| **Espacio** | Una copia por proyecto | Una copia por computadora |
| **Paquetes no declarados** | Funcionan por casualidad | Fallan, y muestran el error |
| **Monorepos** | Sí, con *workspaces* | Sí, con `pnpm-workspace.yaml` |

Si algo funciona con `npm` y falla con `pnpm`, casi siempre falta una dependencia en `package.json`.

---

## 14. Ramas de trabajo

```mermaid
gitGraph
    commit id: "inicio"
    branch develop
    commit id: "base"
    branch feature/prestamos
    commit id: "guardar"
    commit id: "validar"
    checkout develop
    merge feature/prestamos
    branch release/1.0
    commit id: "ajustes"
    checkout main
    merge release/1.0 tag: "v1.0"
    checkout develop
    merge release/1.0
```

| Rama | Para qué |
|---|---|
| `main` | Lo que está publicado. Nadie escribe directo |
| `develop` | Lo que se va juntando para la siguiente versión |
| `feature/...` | Una función. Vive pocos días |
| `release/...` | Últimos ajustes antes de publicar |
| `hotfix/...` | Arreglo urgente que sale de `main` |

Los equipos que publican varias veces al día suelen usar algo más simple: `main` y ramas de uno o dos días. Mientras más vive una rama, más difícil es unirla.

Los comandos para arreglar errores de Git están en la [Unidad 2](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#8-mapa-de-git).

---

## 15. Errores frecuentes

| Error | Por qué falla | Qué hacer |
|---|---|---|
| Decir "usamos Scrum" y solo hacer juntas diarias | Sin revisión ni ajuste no hay Scrum | Mostrar algo que funcione cada sprint |
| Seguir Cascada con requisitos dudosos | El cambio llega en pruebas | Hacer antes un prototipo |
| Escribir un pitch con todas las pantallas | Ya no hay margen para recortar | Describir la idea, no cada botón |
| Dividir en microservicios desde el primer día | Se programa más comunicación que negocio | Empezar con un monolito ordenado |
| Dos servicios que escriben en la misma tabla | Un cambio en uno rompe al otro | Una base por servicio |
| Documentar al final | Nadie recuerda por qué se decidió | Escribir la decisión el mismo día |

---

## 16. Glosario

| Término | Significado |
|---|---|
| **Alcance** | Todo lo que el proyecto sí va a hacer |
| **Artefacto** | Documento o producto que genera la metodología |
| **Caso límite** | Situación en la orilla de una regla: el día exacto, el valor cero |
| **Contrato** | Acuerdo escrito de qué recibe y devuelve una API |
| **Iteración** | Vuelta completa de trabajo que termina con algo revisable |
| **Microfrontend** | Parte de la interfaz que se construye por separado |
| **Monolito** | Aplicación que se publica como una sola pieza |
| **Trazabilidad** | Poder seguir un requisito hasta su código y su prueba |

---

## 17. Preguntas de repaso

<details>
<summary><strong>¿Qué diferencia hay entre estimar y tener un apetito?</strong></summary>

La estimación parte de la solución y calcula el tiempo. El apetito parte del tiempo que se quiere invertir y busca una solución que quepa.

</details>

<details>
<summary><strong>El cliente pide un cambio en la fase de pruebas de un proyecto en Cascada. ¿Qué se revisa primero?</strong></summary>

El documento de requisitos. A partir de ahí se busca qué diseño, qué código y qué pruebas dependen del requisito que cambió, y con eso se calcula el costo antes de aceptar.

</details>

<details>
<summary><strong>¿Por qué una gráfica de colina dice más que un porcentaje?</strong></summary>

Porque separa lo que todavía se está averiguando de lo que ya solo falta hacer. Un 80 % puede esconder la parte que nadie sabe resolver.

</details>

<details>
<summary><strong>Si el gateway ya revisó el token, ¿el servicio puede confiar en todo lo que llega?</strong></summary>

No. El gateway sabe quién es la persona; el servicio sabe si ese préstamo es suyo. Además, alguien dentro de la red podría llamar al servicio sin pasar por el gateway.

</details>

<details>
<summary><strong>Un equipo de tres personas hará una tienda pequeña. ¿Microservicios?</strong></summary>

No de entrada. Un monolito dividido por temas se publica más rápido y se puede separar después, cuando una parte crezca más que las otras.

</details>

---

## 18. Para profundizar

- [Shape Up](https://basecamp.com/shapeup), libro completo y gratuito
- [Guía de Scrum](https://scrumguides.org/), en español
- [Monolito primero](https://martinfowler.com/bliki/MonolithFirst.html), Martin Fowler
- [Workspaces de pnpm](https://pnpm.io/workspaces)

---

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
