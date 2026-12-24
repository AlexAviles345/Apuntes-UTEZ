# Unidad 1 — Requerimientos de software

Un **requerimiento** es una condición que el sistema debe cumplir para resolver el problema de alguien. Descubrirlos y escribirlos bien evita construir algo que nadie pidió.

## Tabla de Contenidos

1. [De la necesidad al requerimiento](#1-de-la-necesidad-al-requerimiento)
2. [Funcionales y no funcionales](#2-funcionales-y-no-funcionales)
3. [Tipos de requerimientos no funcionales](#3-tipos-de-requerimientos-no-funcionales)
4. [Interesados](#4-interesados)
5. [Técnicas de recolección](#5-técnicas-de-recolección)
6. [Análisis](#6-análisis)
7. [Documento de especificación](#7-documento-de-especificación)
8. [Escribir un buen requerimiento](#8-escribir-un-buen-requerimiento)
9. [Validar y dar seguimiento](#9-validar-y-dar-seguimiento)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Ejercicios resueltos](#11-ejercicios-resueltos)
12. [Tipo examen](#12-tipo-examen)
13. [Para profundizar](#13-para-profundizar)

## 1. De la necesidad al requerimiento

```mermaid
flowchart LR
    A["Recolectar<br/>preguntar y observar"] --> B["Analizar<br/>ordenar y resolver dudas"]
    B --> C["Especificar<br/>escribir el documento"]
    C --> D["Validar<br/>confirmar con el cliente"]
    D -->|faltan o cambian| A
```

Es un ciclo. Cada revisión suele descubrir algo nuevo.

## 2. Funcionales y no funcionales

| Tipo | Responde a | Ejemplo en una clínica |
|---|---|---|
| Funcional | ¿Qué hace el sistema? | Generar cada día la lista de pacientes con cita |
| No funcional | ¿Con qué calidad o límites? | Estar disponible de lunes a viernes de 8:30 a 17:30 |

Un truco para distinguirlos: si describe una **acción**, es funcional. Si describe **qué tan bien** o **con qué condición** se realiza, es no funcional.

Los no funcionales suelen aplicarse a todo el sistema. Por eso son difíciles de agregar al final: cambiar la seguridad o la velocidad puede obligar a rehacer el diseño.

## 3. Tipos de requerimientos no funcionales

| Tipo | Pregunta | Ejemplo medible |
|---|---|---|
| Rendimiento | ¿Qué tan rápido? | Buscar un producto en menos de 1 segundo |
| Seguridad | ¿Quién puede y cómo se protege? | Bloquear la cuenta después de 3 intentos |
| Disponibilidad | ¿Cuánto tiempo funciona? | Máximo 1 hora de pausa al mes |
| Usabilidad | ¿Es fácil de usar? | Completar una compra en 5 pasos o menos |
| Accesibilidad | ¿Puede usarlo cualquiera? | Toda función se maneja con el teclado |
| Compatibilidad | ¿Dónde funciona? | Dos últimas versiones de Chrome y Firefox |
| Confiabilidad | ¿Qué pasa si falla? | Recuperarse en 2 minutos sin perder ventas |
| Escalabilidad | ¿Soporta crecimiento? | 500 usuarios al mismo tiempo |
| Legal | ¿Qué normas aplican? | Cumplir la ley de protección de datos |

## 4. Interesados

Un interesado, o *stakeholder*, es cualquier persona afectada por el sistema, lo use o no.

| Interesado | Qué le importa |
|---|---|
| Cliente | Que resuelva el problema dentro del presupuesto |
| Usuario final | Que sea fácil de usar |
| Gerente | Tener información para decidir |
| Equipo de desarrollo | Requerimientos claros y posibles |
| Equipo de mantenimiento | Que se pueda corregir y ampliar |

El cliente que paga y el usuario que lo usa pueden ser personas distintas. Hay que escuchar a ambos.

## 5. Técnicas de recolección

| Técnica | Conviene cuando | Limitación |
|---|---|---|
| Entrevista | Hay pocas personas clave y hace falta detalle | Toma tiempo y depende de quien pregunta |
| Cuestionario | Son muchas personas | No permite aclarar las respuestas |
| Observación | La gente no sabe explicar lo que hace | Las personas pueden actuar distinto al ser vistas |
| Taller | Hay opiniones que se contradicen | Requiere reunir a todos |
| Revisión de documentos | Existen formatos o reglas escritas | Pueden estar desactualizados |
| Prototipo | Cuesta imaginar el resultado | El cliente puede creer que ya está terminado |

### Entrevista

Puede ser **estructurada**, con preguntas fijas, o **abierta**, siguiendo la conversación. Conviene empezar por el problema: «¿Qué es lo que más tiempo te quita?».

### Cuestionario

| Pregunta | Ejemplo | Resultado |
|---|---|---|
| Cerrada | ¿Usarás el sistema en el teléfono? Sí / No | Fácil de contar |
| Abierta | ¿Qué te gustaría mejorar del registro de ventas? | Más detalle, más difícil de analizar |

### Observación

| Tipo | Quien observa |
|---|---|
| Pasiva | Mira sin interrumpir y pregunta al final |
| Activa | Pregunta durante el trabajo |

Combinar dos o más técnicas descubre lo que una sola no muestra: lo que se dice en una entrevista no siempre coincide con lo que se hace.

## 6. Análisis

Se ordena la información y se buscan problemas:

- **Duplicados:** dos personas piden lo mismo con distintas palabras.
- **Contradicciones:** ventas pide un proceso rápido y contabilidad, tres autorizaciones.
- **Vacíos:** nadie dijo qué pasa si se cancela una compra.
- **Prioridad:** no todo puede ser urgente.

Una forma común de priorizar es **MoSCoW**:

| Nivel | Significado |
|---|---|
| *Must* | Imprescindible: sin esto no sirve |
| *Should* | Importante, pero hay forma de trabajar sin ello |
| *Could* | Deseable si sobra tiempo |
| *Won't* | No se hará en esta versión |

## 7. Documento de especificación

La **ERS**, especificación de requisitos de software, sirve como acuerdo entre el cliente y el equipo. También ayuda a estimar costos y a preparar las pruebas.

La estructura clásica viene del estándar **IEEE 830**:

| Sección | Contenido |
|---|---|
| 1. Introducción | Propósito, alcance, definiciones y referencias |
| 2. Descripción general | Contexto, funciones principales, usuarios, límites y suposiciones |
| 3. Requisitos específicos | Funcionales, de interfaz, de rendimiento y restricciones |
| Apéndices | Glosario, modelos y anexos |

IEEE 830 es de 1998 y ya fue reemplazado. La norma actual de esa línea es **ISO/IEC/IEEE 29148**, con edición de 2018. La estructura anterior todavía se usa para aprender y en muchas plantillas.

## 8. Escribir un buen requerimiento

| Cualidad | Significa |
|---|---|
| Correcto | Refleja lo que el cliente necesita |
| No ambiguo | Tiene una sola interpretación |
| Completo | Incluye los casos de error |
| Consistente | No contradice a otro |
| Verificable | Se puede probar |
| Modificable | Se cambia sin rehacer todo el documento |
| Rastreable | Se sabe de dónde viene y dónde se cumple |

| Mal escrito | Mejor |
|---|---|
| El sistema será rápido | Las búsquedas responden en menos de 1 segundo |
| Será fácil de usar | Una persona nueva registra una venta en menos de 3 minutos |
| Se podrán administrar productos | El administrador puede agregar, editar y ocultar productos |
| Mostrará errores | Si el correo no tiene formato válido, muestra «Revisa el correo» |

### Plantilla

```text
RF-07: Buscar artículos
Descripción:  El cliente busca artículos por nombre o categoría.
Entradas:     Texto o categoría (al menos uno).
Salidas:      Lista de coincidencias o mensaje «Sin resultados».
Reglas:       No se muestran artículos sin existencias.
Aceptación:   Al buscar «anillo» aparecen solo los anillos disponibles.
Prioridad:    Alta
Origen:       Entrevista del 22 de enero
```

El campo **Origen** permite comprobar que alguien realmente lo pidió.

## 9. Validar y dar seguimiento

| Pregunta | Término |
|---|---|
| ¿Estamos construyendo **el producto correcto**? | Validación |
| ¿Lo estamos construyendo **correctamente**? | Verificación |

La **matriz de trazabilidad** une cada necesidad con lo que la resuelve:

| Necesidad | Requerimiento | Caso de uso | Prueba |
|---|---|---|---|
| Saber qué se está agotando | RF-14 Alerta de existencias | Consultar inventario | P-14 |
| Consultar compras anteriores | RF-10 Historial | Consultar historial | P-10 |

- Una necesidad sin requerimiento es algo **olvidado**.
- Un requerimiento sin necesidad es algo que **nadie pidió**.

Los cambios son normales. Se registran con fecha, versión y motivo.

## 10. Preguntas de repaso

**¿«El sistema enviará un correo al confirmar la compra» es funcional?**
Sí, describe una acción.

**¿Qué tiene de malo «el sistema debe ser seguro»?**
No se puede comprobar. Falta decir qué medida y con qué límite.

**¿Qué técnica usarías si el personal no sabe explicar su trabajo?**
La observación.

**¿Para qué sirve registrar el origen?**
Para confirmar que se pidió y saber a quién consultar si cambia.

## 11. Ejercicios resueltos

**1. Escribe tres requerimientos de cada tipo para una biblioteca.**

| Funcionales | No funcionales |
|---|---|
| Buscar libros por título, autor o categoría | Mostrar los resultados en menos de 2 segundos |
| Registrar préstamos y devoluciones | Solo el personal puede eliminar libros |
| Calcular la multa por entrega tardía | Funcionar en teléfonos y computadoras |

**2. Corrige: «El sistema soportará muchos usuarios».**
«El sistema atenderá a 200 usuarios al mismo tiempo sin que una búsqueda tarde más de 2 segundos».

**3. Clasifica: «Las contraseñas se guardan cifradas con un algoritmo de hash».**
No funcional, de seguridad.

## 12. Tipo examen

Una papelería anota sus ventas en una libreta. La dueña quiere saber cada noche cuánto vendió y qué productos se están terminando. No quiere vender por internet.

1. Escribe dos requerimientos funcionales y uno no funcional.
2. ¿Qué técnicas usarías para conocer más?
3. Un compañero propone agregar una tienda en línea. ¿Qué le responderías?

<details>
<summary>Respuesta</summary>

1. Funcionales: generar un reporte diario del total vendido; avisar cuando un producto baje de la cantidad mínima. No funcional: registrar una venta en menos de 10 segundos.
2. Entrevista con la dueña, observación de una jornada de ventas y revisión de la libreta.
3. Que no tiene origen en ninguna necesidad y la dueña lo descartó. Agregarlo aumenta el costo sin resolver el problema.

</details>

## 13. Para profundizar

- [Estándar IEEE 830 y su reemplazo, IEEE](https://standards.ieee.org/ieee/830/1222/)
- [Manifiesto ágil, que valora la colaboración con el cliente](https://agilemanifesto.org/iso/es/manifesto.html)

[Volver a la materia](../README.md)
