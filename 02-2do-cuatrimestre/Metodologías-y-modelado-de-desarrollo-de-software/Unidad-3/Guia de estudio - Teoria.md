# Unidad 3 — Procesos de negocio con BPMN

BPMN describe cómo se realiza un trabajo: quién participa, qué hace, en qué orden y qué pasa cuando algo cambia.

## Tabla de Contenidos

1. [Proceso de negocio](#1-proceso-de-negocio)
2. [Qué es BPMN](#2-qué-es-bpmn)
3. [Eventos](#3-eventos)
4. [Actividades](#4-actividades)
5. [Compuertas](#5-compuertas)
6. [Participantes y conexiones](#6-participantes-y-conexiones)
7. [Datos y anotaciones](#7-datos-y-anotaciones)
8. [Cómo modelar un proceso](#8-cómo-modelar-un-proceso)
9. [Errores frecuentes](#9-errores-frecuentes)
10. [Diagrama de contexto](#10-diagrama-de-contexto)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Ejercicios resueltos](#12-ejercicios-resueltos)
13. [Tipo examen](#13-tipo-examen)
14. [Para profundizar](#14-para-profundizar)

## 1. Proceso de negocio

Es un conjunto de actividades ordenadas que produce un resultado para alguien.

| Parte | Ejemplo: vender un anillo |
|---|---|
| Entrada | Pedido del cliente |
| Actividades | Verificar existencias, cobrar, entregar |
| Responsables | Cliente, vendedor, sistema |
| Reglas | No vender sin existencias |
| Resultado | Anillo entregado y venta registrada |

## 2. Qué es BPMN

*Business Process Model and Notation* es un estándar para dibujar procesos. La versión 2.0 también define cómo ejecutarlos con un programa.

| | BPMN | Actividades de UML |
|---|---|---|
| Enfoque | Trabajo de una organización | Comportamiento de un sistema |
| Lo leen | Negocio y desarrollo | Sobre todo desarrollo |
| Participantes | Contenedores y carriles | Particiones |
| Mensajes entre organizaciones | Tienen su propio símbolo | No tienen uno específico |

Los elementos básicos son cuatro: eventos, actividades, compuertas y conexiones.

## 3. Eventos

Algo que **ocurre**. Se dibujan con un círculo.

| Evento | Borde | Ejemplo |
|---|---|---|
| Inicio | Delgado | Llega un pedido |
| Intermedio | Doble | Esperar 24 horas |
| Fin | Grueso | Pedido entregado |

| Tipo | Icono | Uso |
|---|---|---|
| Simple | Ninguno | Sin una causa específica |
| Mensaje | Sobre | Se recibe o envía un mensaje |
| Temporizador | Reloj | Una fecha o un plazo |
| Error | Rayo | Algo falló |
| Terminación | Círculo relleno | Detiene **todo** el proceso |

## 4. Actividades

Trabajo que se **realiza**. Se dibujan con un rectángulo redondeado y se nombran con un verbo: «Validar pago».

| Tarea | Icono | Quién la hace |
|---|---|---|
| Usuario | Persona | Alguien usando un sistema |
| Manual | Mano | Alguien sin un sistema |
| Servicio | Engranes | Un programa, automáticamente |
| Envío | Sobre oscuro | Manda un mensaje |
| Recepción | Sobre claro | Espera un mensaje |
| Script | Hoja | El motor del proceso ejecuta código |
| Regla de negocio | Tabla | Se aplica una regla |

Un **subproceso** agrupa varias tareas y se marca con `+`. Una tarea también puede repetirse:

| Marca | Significa |
|---|---|
| Flecha circular | Se repite hasta cumplir una condición |
| Tres líneas verticales | Varias veces al mismo tiempo, una por elemento |
| Tres líneas horizontales | Varias veces, una después de otra |

## 5. Compuertas

Dividen o unen caminos. **No hacen trabajo**: el dato que necesitan lo obtiene una tarea anterior.

| Compuerta | Símbolo | Al dividir | Al unir |
|---|---|---|---|
| Exclusiva | Vacía o `X` | Sigue **un** camino | Pasa en cuanto llega uno |
| Paralela | `+` | Sigue **todos** | Espera a **todos** |
| Inclusiva | `O` | Sigue uno o varios | Espera a los que se activaron |
| Basada en eventos | Pentágono | Sigue lo que ocurra primero | — |
| Compleja | `*` | Condición especial | Condición especial |

```mermaid
flowchart LR
    I(("Inicio")) --> A["Registrar pedido"] --> P1{"+"}
    P1 --> B["Preparar el paquete"] --> P2{"+"}
    P1 --> C["Generar la factura"] --> P2
    P2 --> D["Enviar"] --> F(("Fin"))
```

El envío espera a que el paquete **y** la factura estén listos.

### La unión debe corresponder a la división

```mermaid
flowchart LR
    A["Elegir pago"] --> X{"X"}
    X -->|Tarjeta| B["Pedir tarjeta"] --> P{"+"}
    X -->|Transferencia| C["Mostrar cuenta"] --> P
    P --> D["Confirmar"]
```

Este proceso **se queda detenido**. La primera compuerta activa un solo camino, pero la segunda espera los dos. Se corrige con otra compuerta exclusiva al unir.

| División | Unión | Resultado |
|---|---|---|
| Exclusiva | Exclusiva | Correcto |
| Paralela | Paralela | Correcto |
| Exclusiva | Paralela | Se bloquea |
| Paralela | Exclusiva | Lo que sigue se repite por cada camino |

## 6. Participantes y conexiones

| Elemento | Representa |
|---|---|
| Contenedor (*pool*) | Una organización o un proceso |
| Carril (*lane*) | Un puesto, un área o un sistema dentro del contenedor |

| Conexión | Línea | Une |
|---|---|---|
| Flujo de secuencia | Continua | Pasos del **mismo** contenedor |
| Flujo de mensaje | Punteada, con círculo al inicio | Contenedores **distintos** |
| Asociación | De puntos | Un elemento con un dato o una nota |

Entre carriles se usa el flujo de secuencia. Entre contenedores, solo el de mensaje.

## 7. Datos y anotaciones

| Elemento | Símbolo | Ejemplo |
|---|---|---|
| Objeto de datos | Hoja | Factura |
| Almacén de datos | Cilindro | Inventario |
| Anotación | Corchete con texto | «Máximo tres intentos» |
| Grupo | Rectángulo punteado | Pasos relacionados |

## 8. Cómo modelar un proceso

1. Definir dónde inicia y con qué resultado termina.
2. Identificar a los participantes.
3. Dibujar el camino en el que todo sale bien.
4. Agregar decisiones, errores y esperas.
5. Recorrer cada camino con el dedo hasta un final.
6. Revisarlo con quienes hacen el trabajo.

## 9. Errores frecuentes

| Error | Corrección |
|---|---|
| Compuerta sin pregunta o salidas sin etiqueta | Escribir «¿Pago aprobado?», «Sí» y «No» |
| Una tarea sin salida | Conectarla con otro paso o con un final |
| La compuerta «hace» algo | Poner una tarea antes |
| Dividir con `X` y unir con `+` | Usar la misma compuerta |
| Flujo de secuencia entre contenedores | Usar flujo de mensaje |
| Un solo final para todo | Un final por resultado |

## 10. Diagrama de contexto

Muestra el sistema como **una sola pieza** y todo lo externo con lo que intercambia información. También se llama diagrama de flujo de datos de nivel 0.

```mermaid
flowchart LR
    C["Cliente"] -->|pedido y pago| S(("Tienda en línea"))
    S -->|comprobante| C
    A["Administrador"] -->|artículos y precios| S
    S -->|reporte de ventas| A
    S -->|solicitud de cobro| P["Proveedor de pagos"]
    P -->|aprobación o rechazo| S
```

- Las entidades externas son personas u otros sistemas.
- Cada flecha lleva el nombre de un **dato**, no de una acción.
- La base de datos propia no aparece: está dentro del sistema.

## 11. Preguntas de repaso

**¿Qué diferencia hay entre un evento y una actividad?**
El evento ocurre. La actividad se realiza y toma tiempo.

**¿Cuándo se usa una tarea de servicio?**
Cuando el sistema la hace sin intervención de una persona.

**¿Qué compuerta usarías para enviar un correo y preparar un paquete a la vez?**
La paralela.

**¿Puede un flujo de secuencia pasar de un contenedor a otro?**
No. Se usa un flujo de mensaje.

## 12. Ejercicios resueltos

**1. Solicitud de vacaciones: el empleado la envía y el jefe decide. Si la aprueba, Recursos Humanos la registra. Siempre se avisa al empleado.**

```mermaid
flowchart TD
    subgraph E["Empleado"]
        I(("Inicio")) --> A["Enviar solicitud"]
    end
    subgraph J["Jefe"]
        B["Revisar solicitud"] --> C{"¿Se aprueba?"}
    end
    subgraph R["Recursos Humanos"]
        D["Registrar vacaciones"] --> G["Avisar aprobación"] --> F1(("Aprobada"))
        H["Avisar rechazo"] --> F2(("Rechazada"))
    end
    A --> B
    C -->|Sí| D
    C -->|No| H
```

**2. Elige la compuerta: el cliente puede pedir envoltura, tarjeta de felicitación, ambas o ninguna.**
Inclusiva, con un camino predeterminado para «ninguna».

**3. Un pedido se cancela si no se paga en 24 horas. ¿Cómo se representa?**
Con una compuerta basada en eventos. Un camino espera el mensaje «Pago recibido» y el otro, un temporizador de 24 horas.

## 13. Tipo examen

Un restaurante recibe un pedido por internet. Comprueba que haya ingredientes. Si faltan, avisa al cliente y termina. Si los hay, prepara la comida y cobra al mismo tiempo. Al terminar ambas cosas, entrega el pedido.

1. ¿Qué compuertas necesitas?
2. ¿Cuántos finales tiene?
3. ¿Qué pasaría si se une con una compuerta exclusiva después de preparar y cobrar?

<details>
<summary>Respuesta</summary>

1. Una exclusiva para «¿Hay ingredientes?» y dos paralelas: una para dividir y otra para unir la preparación y el cobro.
2. Dos: «Pedido entregado» y «Pedido rechazado».
3. No esperaría a los dos caminos. La entrega se iniciaría dos veces, una de ellas antes de tiempo.

</details>

## 14. Para profundizar

- [Especificación de BPMN 2.0.2, OMG](https://www.omg.org/spec/BPMN/2.0.2/About-BPMN)
- [Bloqueos por compuertas que no corresponden](https://dev.to/crismoteam/bpm-traps-deadlock-multimerge-in-bpmn-p98)
- [Modelo C4: contexto, contenedores y componentes](https://c4model.com/)

[Volver a la materia](../README.md)
