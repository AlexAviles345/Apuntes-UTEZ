# Modelado de arquitecturas de software

Un diagrama permite discutir un sistema antes de construirlo. Esta guía explica los lenguajes que existen para dibujarlo y se centra en el modelo C4, que es el que usan los trabajos de la unidad.

## Tabla de Contenidos

1. [Modelos y lenguajes](#1-modelos-y-lenguajes)
2. [Lenguajes de descripción de arquitectura](#2-lenguajes-de-descripción-de-arquitectura)
3. [UML, SysML y ArchiMate](#3-uml-sysml-y-archimate)
4. [Modelo C4](#4-modelo-c4)
5. [Diagramas complementarios de C4](#5-diagramas-complementarios-de-c4)
6. [Cómo hacer un diagrama C4 paso a paso](#6-cómo-hacer-un-diagrama-c4-paso-a-paso)
7. [Herramientas](#7-herramientas)
8. [Qué lenguaje elegir](#8-qué-lenguaje-elegir)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Modelos y lenguajes

Un **modelo** es una versión simplificada de algo real. Muestra lo que importa para una pregunta y quita lo demás. Un mapa del metro no tiene las calles, y por eso se entiende.

Un **lenguaje de modelado** da reglas para que todos entiendan lo mismo:

- **Sintaxis:** qué símbolos se pueden usar y cómo se unen.
- **Semántica:** qué significa cada símbolo.

Si una flecha significa «usa» para una persona y «envía datos» para otra, el diagrama confunde más de lo que ayuda.

Los diagramas de arquitectura sirven para comunicar el diseño, tomar decisiones, documentar y ayudar a quien llega nuevo al proyecto.

---

## 2. Lenguajes de descripción de arquitectura

Un **ADL** (*Architecture Description Language*) es un lenguaje formal para describir la arquitectura. Se basa en tres piezas:

| Pieza | Qué es | Ejemplo |
|---|---|---|
| Componente | Una parte que hace un trabajo | Servicio de pagos |
| Conector | La forma en que dos partes se comunican | Llamada HTTP, cola de mensajes |
| Configuración | Cómo se unen componentes y conectores | El diagrama completo |

Como es formal, una computadora puede analizarlo. Por ejemplo, puede avisar que dos piezas no son compatibles o calcular si un sistema responderá a tiempo.

| ADL | Para qué se creó |
|---|---|
| **AADL** | Sistemas con equipos y tiempos estrictos, como aviones y autos. Es el más vigente |
| **Acme** | Intercambiar descripciones entre distintos ADL |
| **Armani** | Agregar a Acme reglas que el diseño debe respetar |
| **ADML** | Guardar una arquitectura en XML |
| **Aesop** | Crear herramientas de diseño para un estilo específico |
| **ArTek** | Arquitecturas de un solo tipo de sistema |

Casi todos nacieron en universidades en los años noventa. Fuera de sistemas críticos se usan más UML, ArchiMate y C4, que son más fáciles de leer.

---

## 3. UML, SysML y ArchiMate

### UML

El **lenguaje unificado de modelado** describe software, sobre todo orientado a objetos. La versión 2.5.1 tiene 14 diagramas:

| Grupo | Diagramas | Responde a |
|---|---|---|
| Estructura | Clases, objetos, componentes, despliegue, paquetes, estructura compuesta y perfiles | ¿De qué está hecho? |
| Comportamiento | Casos de uso, actividades, estados, secuencia, comunicación, tiempos y vista general de interacción | ¿Qué hace? |

No hay que usarlos todos. Con casos de uso, clases, secuencia y actividades se cubre casi cualquier proyecto escolar. Hay ejemplos de los cuatro en los [diagramas de Integradora I](../../../03-3er-cuatrimestre/Integradora-I/Documentos-de-ejemplo/5.%20diagramas.md).

### SysML

Es una versión de UML para **sistemas que no son solo software**: equipos, personas, instalaciones y procesos. La versión 1 tiene nueve diagramas. Reutiliza siete de UML, algunos con cambios, y agrega dos:

- **Requisitos:** relaciona cada requisito con la parte que lo cumple.
- **Paramétrico:** muestra fórmulas y límites, como el peso máximo de un dron.

Las clases se llaman **bloques**. Un bloque puede ser un motor, un sensor o un programa.

### ArchiMate

Describe **toda una empresa**, no un solo sistema. Muestra qué procesos dependen de qué aplicaciones, y esas de qué equipos.

| Capa | Contiene | Ejemplo |
|---|---|---|
| Negocio | Personas, procesos y servicios | Atender una reserva |
| Aplicación | Programas y sus datos | Sistema de reservas |
| Tecnología | Servidores, redes y equipos | Servidor en la nube |

En cada capa se distingue **quién** actúa, **qué hace** y **sobre qué**. Así se responde una pregunta frecuente: si se apaga este servidor, ¿qué procesos se detienen?

Lo mantiene The Open Group, igual que [TOGAF](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#togaf), y se suelen usar juntos.

---

## 4. Modelo C4

Lo creó Simon Brown. Su idea es dibujar el sistema con distintos acercamientos, como en un mapa: primero el país, luego la ciudad y luego la calle. El nombre viene de sus cuatro niveles en inglés: *Context, Containers, Components, Code*.

```mermaid
flowchart LR
    A[1. Contexto<br/>el sistema y su entorno] --> B[2. Contenedores<br/>aplicaciones y datos]
    B --> C[3. Componentes<br/>partes de un contenedor]
    C --> D[4. Código<br/>clases de un componente]
```

| Nivel | Muestra | Para quién | ¿Tecnologías? |
|---|---|---|---|
| 1. Contexto | El sistema, sus usuarios y los sistemas externos | Cualquier persona | No |
| 2. Contenedores | Aplicaciones, servicios y bases de datos | Personal técnico, también de operaciones | Sí |
| 3. Componentes | Las partes dentro de **un** contenedor | Quienes programan y diseñan | Sí |
| 4. Código | Clases y sus relaciones | Quienes programan | Sí |

Los dos primeros sirven en casi todos los proyectos. El tercero, solo si ayuda. El cuarto casi nunca se dibuja, porque cambia con cada modificación: conviene generarlo desde el código, y solo en partes complicadas.

### Elementos

| Elemento | Qué es |
|---|---|
| **Persona** | Un tipo de usuario, no alguien en particular |
| **Sistema de software** | Lo que se construye, o un sistema externo que se usa |
| **Contenedor** | Algo que se ejecuta o guarda datos, y que se publica por separado |
| **Componente** | Un grupo de funciones relacionadas detrás de una interfaz |
| **Relación** | Una flecha en un solo sentido, con un texto que dice para qué |
| **Frontera** | Una línea punteada que separa lo propio de lo externo |

### Qué es un contenedor

**No es un contenedor de Docker.** Es cualquier pieza que debe estar funcionando para que el sistema trabaje:

- página web, aplicación móvil o de escritorio
- API, microservicio o función en la nube
- base de datos o carpeta de archivos
- programa de consola o bot

De cada uno se escriben tres datos: **nombre, tecnología y descripción**. Por ejemplo: «API de reservas · Spring Boot · Registra y cancela reservas».

Una prueba rápida: si dos partes se publican juntas y viven en el mismo programa, son componentes del mismo contenedor.

### Qué es un componente

Vive dentro de un contenedor. No se publica por separado. Los más comunes en una API son:

| Tipo | Trabajo |
|---|---|
| Controlador | Recibir la petición y dar la respuesta |
| Servicio o caso de uso | Aplicar las reglas del negocio |
| Repositorio o DAO | Leer y guardar datos |
| Adaptador o cliente externo | Hablar con otro sistema |
| Validador | Comprobar los datos recibidos |
| Seguridad | Revisar la identidad y los permisos |
| Manejador de eventos | Reaccionar a un aviso |
| Caché | Guardar por un momento lo que se consulta mucho |

Un buen componente tiene una responsabilidad clara y se puede reemplazar sin cambiar los demás.

---

## 5. Diagramas complementarios de C4

| Diagrama | Qué muestra | Cuándo hacerlo |
|---|---|---|
| **Panorama de sistemas** | Todos los sistemas de una empresa, sin centrarse en uno | Se administran varios sistemas |
| **Dinámico** | Los pasos numerados de una operación | Un proceso es difícil de seguir |
| **Despliegue** | En qué equipo se ejecuta cada contenedor | Hay que publicar u operar el sistema |

El diagrama de despliegue usa dos tipos de nodo:

- **Nodos de despliegue**, donde corren los contenedores: servidor, máquina virtual, contenedor de Docker o teléfono.
- **Nodos de infraestructura**, que ayudan a que funcione: DNS, balanceador de carga, cortafuegos o CDN.

```mermaid
flowchart LR
    U[Teléfono del cliente] --> D[DNS] --> B[Balanceador]
    subgraph nube[Nube]
        B --> S1[Servidor 1: API]
        B --> S2[Servidor 2: API]
        S1 --> BD[(Servidor MySQL)]
        S2 --> BD
    end
```

Aquí se ve algo que el diagrama de contenedores no dice: la API está repetida para soportar más clientes.

---

## 6. Cómo hacer un diagrama C4 paso a paso

Ejemplo: un sistema para reservar canchas.

**1. Lista a las personas y los sistemas externos.** Deportista, encargado, administrador y servicio de correo.

**2. Dibuja el contexto.**

```mermaid
flowchart TD
    D([Deportista]) -- reserva y cancela --> S[Sistema de reservas]
    E([Encargado]) -- registra llegadas --> S
    A([Administrador]) -- administra canchas --> S
    S -- envía confirmaciones --> C[Servicio de correo]
    C -- entrega el mensaje --> D
```

**3. Abre el sistema y dibuja los contenedores.**

```mermaid
flowchart TD
    D([Personas]) -- usan, HTTPS --> W[Página web · React]
    W -- consulta y registra, JSON/HTTPS --> API[API de reservas · Spring Boot]
    API -- lee y guarda, SQL --> BD[(Base de datos · MySQL)]
    API -- solicita el envío, SMTP --> C[Servicio de correo]
```

**4. Elige un contenedor y dibuja sus componentes**, solo si hace falta.

**5. Revisa cada diagrama:**

- [ ] Tiene un título que dice el sistema y el nivel.
- [ ] Cada flecha se puede leer como una oración: «el deportista *reserva* en el sistema».
- [ ] Las flechas apuntan de quien inicia hacia quien responde.
- [ ] Ningún elemento queda sin conectar.
- [ ] Cada contenedor tiene tecnología y descripción.
- [ ] Los nombres son iguales en todos los niveles.
- [ ] Cada necesidad del cliente se puede señalar en el diagrama.

La última pregunta es la que más errores descubre. Los [trabajos](Trabajos/README.md) tienen ejemplos reales de varios de ellos.

---

## 7. Herramientas

| Herramienta | Cómo se usa | Ventaja |
|---|---|---|
| [draw.io](https://www.drawio.com/) | Se arrastran figuras. Tiene una biblioteca C4 | Gratuita y fácil |
| [Mermaid](https://mermaid.js.org/) | Se escribe texto dentro de un Markdown | GitHub lo muestra sin instalar nada |
| [Structurizr](https://structurizr.com/) | Se describe el modelo con texto | Un solo modelo genera todos los niveles |
| [PlantUML](https://plantuml.com/es/) | Se escribe texto | Muy completa para UML |
| [Archi](https://www.archimatetool.com/) | Programa de escritorio | Gratuita, para ArchiMate |

Los diagramas escritos como texto tienen una ventaja: Git muestra qué cambió. En una imagen no se puede ver.

Así se describe el mismo sistema con Structurizr:

```text
workspace {
    model {
        deportista = person "Deportista"
        correo = softwareSystem "Servicio de correo"
        reservas = softwareSystem "Sistema de reservas" {
            web = container "Página web" "Muestra los horarios" "React"
            api = container "API" "Registra las reservas" "Spring Boot"
            bd = container "Base de datos" "Guarda las reservas" "MySQL"
        }
        deportista -> web "Reserva y cancela"
        web -> api "Consulta y registra" "JSON/HTTPS"
        api -> bd "Lee y guarda" "SQL"
        api -> correo "Solicita el envío" "SMTP"
    }
    views {
        systemContext reservas {
            include *
            autoLayout
        }
        container reservas {
            include *
            autoLayout
        }
    }
}
```

---

## 8. Qué lenguaje elegir

| | UML | SysML | ArchiMate | C4 |
|---|---|---|---|---|
| Describe | Un programa | Un sistema con equipos y software | Una empresa completa | Un sistema de software |
| Detalle | Alto | Alto | Bajo | De bajo a alto, por niveles |
| Cantidad de símbolos | Muchos | Muchos | Muchos | Muy pocos |
| Lo entiende alguien no técnico | En parte | No | En parte | Sí, los primeros niveles |
| Tiempo para aprenderlo | Semanas | Semanas | Semanas | Unas horas |
| Quién lo mantiene | OMG | OMG | The Open Group | Simon Brown |

Se pueden combinar. Una combinación común es **C4 para la estructura** y **UML para el detalle**: secuencia para un proceso y clases para un módulo complicado.

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre sintaxis y semántica?</summary>

La sintaxis dice qué símbolos se pueden usar y cómo se unen. La semántica dice qué significan.
</details>

<details>
<summary>¿Cuáles son las tres piezas de un lenguaje de descripción de arquitectura?</summary>

Componentes, conectores y configuración.
</details>

<details>
<summary>¿Un contenedor de C4 es lo mismo que uno de Docker?</summary>

No. En C4 es una aplicación o un almacén de datos que se publica por separado. Puede ejecutarse en Docker o no.
</details>

<details>
<summary>¿Qué diagrama le mostrarías a un cliente que no es técnico?</summary>

El de contexto. No tiene tecnologías y muestra quién usa el sistema y con qué se conecta.
</details>

<details>
<summary>Una página en React y su API en Spring Boot, ¿son contenedores o componentes?</summary>

Dos contenedores: se ejecutan y se publican por separado. El controlador de reservas, dentro de la API, es un componente.
</details>

<details>
<summary>¿Qué está mal en una flecha que dice «usa»?</summary>

No explica para qué. Es mejor «Consulta los horarios [JSON/HTTPS]».
</details>

<details>
<summary>¿Por qué casi nunca se dibuja el nivel de código?</summary>

Porque cambia todo el tiempo y el diagrama queda desactualizado. Si hace falta, se genera desde el código.
</details>

<details>
<summary>Hay que modelar un dron con motores, sensores y programa. ¿Qué lenguaje conviene?</summary>

SysML, porque describe equipos y software, y tiene un diagrama para límites como el peso o la batería.
</details>

---

## 10. Para profundizar

- [Modelo C4](https://c4model.com/), sitio oficial, en inglés.
- [Especificación de UML](https://www.omg.org/spec/UML/) y [de SysML](https://www.omg.org/spec/SysML/), en inglés.
- [Especificación de ArchiMate](https://pubs.opengroup.org/architecture/archimate32-doc/), en inglés.
- [Diagramas de Mermaid](https://mermaid.js.org/intro/), en inglés.
- [AADL](https://www.sei.cmu.edu/projects/architecture-analysis-and-design-language-aadl/), en inglés.

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad: patrones de diseño](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
