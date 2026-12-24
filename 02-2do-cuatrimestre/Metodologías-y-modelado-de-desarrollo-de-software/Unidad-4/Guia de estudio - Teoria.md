# Unidad 4 — Metodologías de desarrollo y WAE

Una metodología organiza el trabajo: qué se hace, en qué orden, quién participa y cómo se revisa.

## Tabla de Contenidos

1. [Ciclo de vida del software](#1-ciclo-de-vida-del-software)
2. [Modelos tradicionales](#2-modelos-tradicionales)
3. [Proceso Unificado](#3-proceso-unificado)
4. [Desarrollo ágil](#4-desarrollo-ágil)
5. [Programación extrema](#5-programación-extrema)
6. [Scrum](#6-scrum)
7. [Kanban](#7-kanban)
8. [Cómo elegir](#8-cómo-elegir)
9. [Diagramas WAE](#9-diagramas-wae)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Ejercicios resueltos](#11-ejercicios-resueltos)
12. [Tipo examen](#12-tipo-examen)
13. [Para profundizar](#13-para-profundizar)

## 1. Ciclo de vida del software

| Etapa | Pregunta |
|---|---|
| Requisitos | ¿Qué necesita el cliente? |
| Diseño | ¿Cómo se construirá? |
| Desarrollo | ¿Cómo se programa? |
| Pruebas | ¿Funciona y resuelve el problema? |
| Entrega | ¿Cómo llega a los usuarios? |
| Mantenimiento | ¿Qué se corrige o mejora? |

Todas las metodologías hacen este trabajo. Cambia si se recorre una sola vez o en ciclos cortos.

## 2. Modelos tradicionales

### Cascada

```mermaid
flowchart LR
    A["Requisitos"] --> B["Diseño"] --> C["Desarrollo"] --> D["Pruebas"] --> E["Mantenimiento"]
```

Cada etapa empieza cuando termina la anterior. Conviene si los requisitos son claros y casi no cambian.

### Modelo en V

Relaciona cada etapa con una prueba.

| Etapa | Se comprueba con |
|---|---|
| Requisitos | Pruebas de aceptación |
| Análisis del sistema | Pruebas de sistema |
| Arquitectura | Pruebas de integración |
| Diseño de módulos | Pruebas unitarias |

Conviene cuando un fallo es muy grave, como en equipos médicos.

### Espiral

```mermaid
flowchart LR
    A["1. Objetivos"] --> B["2. Riesgos"] --> C["3. Desarrollo"] --> D["4. Evaluación"]
    D -->|otra vuelta| A
```

En cada vuelta se atienden primero los riesgos mayores. Conviene en proyectos grandes con mucha incertidumbre.

### Prototipos e incremental

| Modelo | Idea |
|---|---|
| Prototipos | Mostrar una versión simple para entender mejor lo que se necesita |
| Incremental | Entregar partes terminadas, una tras otra |

**Iterar** es mejorar lo mismo. **Incrementar** es agregar algo nuevo.

## 3. Proceso Unificado

Es iterativo e incremental, dirigido por casos de uso y centrado en la arquitectura. Usa UML para los modelos. **RUP** es una versión específica, creada por la empresa Rational.

| Fase | Objetivo | Termina cuando… |
|---|---|---|
| Inicio | Definir alcance y viabilidad | Se decide continuar |
| Elaboración | Comprobar la arquitectura y reducir riesgos | La base es estable |
| Construcción | Desarrollar las funciones | El sistema se puede probar completo |
| Transición | Entregarlo a los usuarios | Está en uso |

Las fases no son las etapas de la cascada. En cada una hay requisitos, diseño, código y pruebas, en distinta cantidad.

## 4. Desarrollo ágil

El manifiesto ágil valora más:

| Lo primero | Que lo segundo |
|---|---|
| Personas e interacciones | Procesos y herramientas |
| Software que funciona | Documentación exhaustiva |
| Colaborar con el cliente | Negociar contratos |
| Responder al cambio | Seguir un plan |

Lo segundo también tiene valor. Ser ágil **no** significa trabajar sin plan ni documentación.

## 5. Programación extrema

XP se centra en la calidad del código y en recibir opiniones pronto.

**Valores:** comunicación, simplicidad, retroalimentación, valentía y respeto.

| Práctica | En qué consiste |
|---|---|
| Juego de planificación | El cliente ordena las historias y el equipo las estima |
| Entregas pequeñas | Publicar pronto y seguido |
| Metáfora | Una idea común para hablar del sistema |
| Diseño simple | Solo lo que se necesita ahora |
| Pruebas | Escribirlas antes del código |
| Refactorización | Mejorar el código sin cambiar lo que hace |
| Programación en pareja | Dos personas, una computadora |
| Propiedad colectiva | Cualquiera puede mejorar cualquier parte |
| Integración continua | Unir y probar el código varias veces al día |
| Ritmo sostenible | Sin horas extra constantes |
| Cliente en el equipo | Resuelve dudas de inmediato |
| Estándares de código | Todos escriben con las mismas reglas |

**Papeles:** programador, cliente, encargado de pruebas, encargado de seguimiento, entrenador, consultor y gestor.

## 6. Scrum

Marco de trabajo para resolver problemas complejos en ciclos de un mes o menos, llamados **sprints**.

```mermaid
flowchart LR
    PB["Product Backlog"] --> SP["Sprint Planning"] --> SB["Sprint Backlog"]
    SB --> S["Sprint<br/>con Daily Scrum"]
    S --> I["Incremento"]
    I --> R["Sprint Review"] --> T["Sprint Retrospective"]
    T -->|siguiente sprint| SP
```

### Responsabilidades

| Quién | De qué responde |
|---|---|
| Product Owner | Del valor del producto y del orden de su lista |
| Scrum Master | De que Scrum se entienda y funcione |
| Developers | De crear el incremento |

Es un solo equipo, sin jerarquías ni equipos internos. Suele tener diez personas o menos.

### Eventos

| Evento | Para qué | Máximo en un sprint de un mes |
|---|---|---|
| Sprint Planning | Decidir qué se hará y cómo | 8 horas |
| Daily Scrum | Ajustar el trabajo del día | 15 minutos |
| Sprint Review | Revisar el resultado con los interesados | 4 horas |
| Sprint Retrospective | Mejorar la forma de trabajar | 3 horas |

El propio sprint también es un evento y contiene a los demás.

### Artefactos

| Artefacto | Contiene | Compromiso |
|---|---|---|
| Product Backlog | Todo lo que podría necesitar el producto | Objetivo del producto |
| Sprint Backlog | Lo elegido para el sprint y su plan | Objetivo del sprint |
| Incremento | Lo terminado, listo para usarse | Definición de terminado |

La **definición de terminado** evita discusiones. Por ejemplo: código revisado, pruebas aprobadas y manual actualizado.

### Historia de usuario

No pertenece a Scrum, pero se usa mucho con él:

> **Como** clienta, **quiero** filtrar por precio **para** encontrar algo dentro de mi presupuesto.

## 7. Kanban

Muestra el trabajo en un tablero y limita cuánto se hace al mismo tiempo.

| Por hacer | En proceso (máx. 2) | En revisión (máx. 1) | Terminado |
|---|---|---|---|
| Historial | Carrito | Búsqueda | Registro |
| Reportes | Pagos | | Inicio de sesión |

Si «En revisión» está llena, el equipo ayuda a revisar antes de empezar algo nuevo.

## 8. Cómo elegir

| Situación | Conviene |
|---|---|
| Requisitos fijos y contrato cerrado | Cascada |
| Un fallo pone en riesgo a personas | Modelo en V |
| Proyecto grande y con muchos riesgos | Espiral o Proceso Unificado |
| Requisitos que cambian y cliente disponible | Scrum o XP |
| Soporte con peticiones constantes | Kanban |

Se pueden combinar. Es común usar Scrum para organizarse y prácticas de XP para programar.

## 9. Diagramas WAE

*Web Application Extension* agrega a UML símbolos para modelar sitios web. Separa lo que ocurre en el servidor de lo que ve el navegador.

| Elemento | Representa |
|---|---|
| Página de servidor | Código que se ejecuta en el servidor |
| Página de cliente | HTML que muestra el navegador |
| Formulario | Campos que se envían |
| Conjunto de marcos | Página dividida en zonas |
| Destino | Zona donde se abre otra página |
| Objeto JavaScript | Código que corre en el navegador |

| Relación | De → a | Significa |
|---|---|---|
| `«build»` | Servidor → cliente | Genera la página |
| `«submit»` | Formulario → servidor | Envía los datos |
| `«link»` | Cliente → otra página | Enlace |
| `«targeted link»` | Cliente → otra página | Enlace que se abre en un destino |
| `«redirect»` | Servidor → otra página | Manda al navegador a otro sitio |
| `«frame content»` | Marco → página | Contenido de la zona |

```mermaid
flowchart LR
    C["Página de cliente<br/>Iniciar sesión"] --- F["Formulario<br/>correo, contraseña"]
    F -->|«submit»| S["Página de servidor<br/>validarSesion"]
    S -->|«redirect»| M["Página de cliente<br/>Menú"]
    S -->|«build»| E["Página de cliente<br/>Datos incorrectos"]
```

El `«redirect»` sale del **servidor**. Una página de cliente usa `«link»`.

Los marcos (`frameset`) ya no forman parte de HTML. Hoy se usan CSS y componentes, pero siguen apareciendo en diagramas antiguos.

## 10. Preguntas de repaso

**¿Qué diferencia hay entre cascada y V?**
La V relaciona cada etapa con una prueba desde el inicio.

**¿Quién ordena el Product Backlog?**
El Product Owner.

**¿El Daily Scrum es para informar al jefe?**
No. Es para que los Developers ajusten su plan.

**¿Qué relación WAE une un formulario con el servidor?**
`«submit»`.

## 11. Ejercicios resueltos

**1. Una tienda pequeña quiere vender en línea. No sabe bien qué necesita y puede reunirse cada semana. ¿Qué eliges?**
Scrum. Los requisitos van a cambiar y el cliente puede revisar cada incremento.

**2. Corrige: «El Scrum Master reparte las tareas y el sprint dura tres meses».**
Los Developers se organizan solos y el sprint dura un mes o menos.

**3. Escribe una historia con criterios de aceptación.**

```text
Como cliente, quiero ver mis compras anteriores
para repetir un pedido.

- Muestra fecha, artículos y total.
- La más reciente aparece primero.
- Si no hay compras, muestra «Todavía no tienes compras».
```

## 12. Tipo examen

Un hospital necesita un programa que controle la dosis de un medicamento. Los requisitos están definidos por una norma y cada función debe comprobarse.

1. ¿Qué modelo eliges y por qué?
2. ¿Con qué prueba se comprueba la arquitectura?
3. ¿Por qué no bastaría con probar al final?

<details>
<summary>Respuesta</summary>

1. El modelo en V: los requisitos son estables y cada etapa necesita su prueba.
2. Con pruebas de integración.
3. Un error de requisitos descubierto al final obliga a repetir casi todo. Además, un fallo puede dañar a un paciente.

</details>

## 13. Para profundizar

- [Manifiesto ágil](https://agilemanifesto.org/iso/es/manifesto.html)
- [Guía de Scrum 2020](https://scrumguides.org/scrum-guide.html)
- [Guía de Scrum en español, PDF](https://scrumguides.org/docs/scrumguide/v2020/2020-Scrum-Guide-Spanish-Latin-South-American.pdf)
- [Reglas de programación extrema](http://www.extremeprogramming.org/rules.html)

[Volver a la materia](../README.md)
