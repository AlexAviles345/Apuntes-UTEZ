# Técnicas y modelos

Cómo explicar un negocio en una página, cómo escribir lo que un sistema debe hacer y cómo calcular su tiempo y su costo.

## Tabla de Contenidos

1. [Modelo de negocio](#1-modelo-de-negocio)
2. [Modelos comunes en tecnología](#2-modelos-comunes-en-tecnología)
3. [El lienzo Canvas](#3-el-lienzo-canvas)
4. [Ejemplo de Canvas](#4-ejemplo-de-canvas)
5. [Documentar requisitos](#5-documentar-requisitos)
6. [Antes de estimar](#6-antes-de-estimar)
7. [Técnicas de estimación](#7-técnicas-de-estimación)
8. [Puntos de función](#8-puntos-de-función)
9. [Calcular el costo](#9-calcular-el-costo)
10. [Lista para un proyecto completo](#10-lista-para-un-proyecto-completo)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Modelo de negocio

Explica cómo una organización **crea, entrega y captura valor**. No es solo «cómo ganar dinero»: también dice qué problema resuelve, para quién y si puede sostenerse.

| Parte | Pregunta | Ejemplo: una app de idiomas |
|---|---|---|
| **Crear valor** | ¿Qué ofrece? | Lecciones que se adaptan a tu nivel |
| **Entregar valor** | ¿Cómo llega? | App y sitio web |
| **Capturar valor** | ¿Cómo gana? | Suscripción sin anuncios |
| **Ecosistema** | ¿Quién más participa? | Tiendas de apps, nube, escuelas |

---

## 2. Modelos comunes en tecnología

| Modelo | Cómo gana | Ejemplo | Riesgo |
|---|---|---|---|
| **Freemium** | Lo básico es gratis y lo avanzado se paga | Spotify, Canva | Que casi nadie pague |
| **Suscripción** | Pago cada mes o año | Netflix | Que cancelen |
| **Plataforma** (*marketplace*) | Comisión por unir a quien vende y a quien compra | Mercado Libre, Airbnb | Necesita muchos de los dos lados |
| **Publicidad** | Anuncios | YouTube | Depende de tener mucha audiencia |
| **SaaS** | Se paga por persona o por uso | Slack | Costos de servidores y soporte |
| **Código abierto comercial** | El código es libre, se cobra soporte o alojamiento | Red Hat, GitLab | Que otros ofrezcan lo mismo |

Muchos combinan varios. YouTube tiene anuncios y también suscripción.

---

## 3. El lienzo Canvas

El *Business Model Canvas* resume un negocio en **nueve bloques** dentro de una hoja. Lo propuso Alexander Osterwalder. Sirve para ver todo junto y detectar lo que no encaja.

<table>
<tr>
<td rowspan="2"><strong>8. Socios clave</strong><br>¿Quién nos ayuda?</td>
<td><strong>7. Actividades clave</strong><br>¿Qué debemos hacer bien?</td>
<td rowspan="2" colspan="2"><strong>2. Propuesta de valor</strong><br>¿Qué problema resolvemos y por qué nos elegirían?</td>
<td><strong>4. Relación con clientes</strong><br>¿Cómo los atendemos?</td>
<td rowspan="2"><strong>1. Segmentos de clientes</strong><br>¿Para quién es?</td>
</tr>
<tr>
<td><strong>6. Recursos clave</strong><br>¿Qué necesitamos?</td>
<td><strong>3. Canales</strong><br>¿Cómo llegamos a ellos?</td>
</tr>
<tr>
<td colspan="3"><strong>9. Estructura de costos</strong><br>¿En qué gastamos?</td>
<td colspan="3"><strong>5. Fuentes de ingresos</strong><br>¿Por qué y cómo pagan?</td>
</tr>
</table>

La mitad derecha mira al cliente. La izquierda, a la operación. Los números indican un buen orden para llenarlo.

| Bloque | Opciones frecuentes |
|---|---|
| **Relación con clientes** | Personal, automática, autoservicio, comunidad |
| **Fuentes de ingresos** | Suscripción, pago por uso, venta, comisión, anuncios |
| **Recursos clave** | Humanos, físicos, intelectuales (marca, código), financieros |

### Errores comunes

- **«Nuestro cliente es todo el mundo».** Elige un grupo concreto.
- **Describir funciones en la propuesta de valor.** «App con notificaciones» no es valor. «No vuelves a olvidar una cita» sí.
- **Confundir a quien usa con quien paga.** En una app escolar puede usarla el alumno y pagarla la escuela.
- **Ingresos que no cubren los costos.** Compara los dos bloques.
- **Llenarlo y no comprobarlo.** Al principio todo son suposiciones.

---

## 4. Ejemplo de Canvas

**Aula Par:** una plataforma inventada donde estudiantes avanzados dan asesorías a otros.

| Bloque | Contenido |
|---|---|
| **1. Segmentos** | Estudiantes que van a reprobar una materia. Estudiantes avanzados que quieren un ingreso |
| **2. Propuesta de valor** | Ayuda de alguien que ya pasó esa materia, el mismo día y a bajo costo |
| **3. Canales** | Sitio web, grupos de cada carrera, recomendación de docentes |
| **4. Relación** | Autoservicio, con calificaciones de otros estudiantes |
| **5. Ingresos** | 15 % de comisión por asesoría |
| **6. Recursos** | Plataforma, asesores verificados, marca |
| **7. Actividades** | Verificar asesores, mantener el sitio, conseguir usuarios |
| **8. Socios** | Universidades, servicio de pagos, servicio de videollamadas |
| **9. Costos** | Desarrollo, servidores, comisiones de pago, difusión |

### ¿Los números cuadran?

Una asesoría cuesta 120 pesos. Con 15 % quedan **18 pesos** por asesoría. Si operar cuesta 9,000 pesos al mes:

`9,000 ÷ 18 = 500 asesorías al mes` para no perder.

Es el **punto de equilibrio**. Si parece imposible, hay que cambiar el precio, la comisión o los costos **antes** de programar.

---

## 5. Documentar requisitos

| Técnica | Conviene cuando |
|---|---|
| **Documento de especificación** | Hay un contrato o el sistema es grande |
| **Historias de usuario** | El equipo es ágil y conversa seguido con el cliente |
| **Diagramas UML** | Hay procesos o datos complicados |
| **Prototipos** | Cuesta explicar algo con palabras |
| **Tabla de requisitos** | Se quiere dar seguimiento a cada uno |

### Una historia completa

> **Como** estudiante, **quiero** filtrar asesores por materia **para** encontrar ayuda rápido.
>
> **Criterios de aceptación**
> - Al elegir «Cálculo» solo aparecen asesores de esa materia.
> - Si no hay ninguno, se muestra «Aún no hay asesores de esta materia».
> - Los resultados aparecen en menos de 2 segundos.

### Una tabla de requisitos

| ID | Requisito | Tipo | Prioridad | Cómo se comprueba |
|---|---|---|---|---|
| RF-01 | Filtrar asesores por materia | Funcional | Debe | Prueba con tres materias |
| RF-02 | Calificar una asesoría terminada | Funcional | Debería | No deja calificar dos veces |
| RNF-01 | Responder en menos de 2 segundos con 200 personas | No funcional | Debe | Prueba de carga |

Para aprender a redactarlos, revisa [Metodologías y modelado](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#8-escribir-un-buen-requerimiento). Los diagramas están en la [unidad de UML](../../../02-2do-cuatrimestre/Metodolog%C3%ADas-y-modelado-de-desarrollo-de-software/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

---

## 6. Antes de estimar

| Concepto | Qué es | Ejemplo |
|---|---|---|
| **Esfuerzo** | Horas de trabajo | 40 horas |
| **Duración** | Tiempo en el calendario | Dos semanas, si se dedica medio día |
| **Costo** | Lo que se gasta | 40 h × 300 pesos = 12,000 pesos |

**No son lo mismo.** Con dos personas, 40 horas de esfuerzo pueden durar media semana. Pero agregar gente no siempre acorta: hay que explicarle el proyecto, y algunas tareas no se pueden dividir.

---

## 7. Técnicas de estimación

| Técnica | Cómo funciona | Ventaja | Desventaja |
|---|---|---|---|
| **Juicio de expertos** | Se pregunta a quien ya lo ha hecho | Rápida | Depende de la persona |
| **Análoga** | Se compara con un proyecto parecido | Sirve al inicio | Dos proyectos nunca son iguales |
| **Paramétrica** | Cantidad × dato conocido | Se puede justificar | Necesita datos propios |
| **Descomposición (EDT)** | Se divide en partes pequeñas y se suman | Más precisa | Toma tiempo |
| **Tres puntos** | Combina un caso optimista, uno probable y uno pesimista | Muestra la incertidumbre | Hay que pensar tres valores |

La **EDT** (estructura de desglose del trabajo) se conoce en inglés como WBS.

### Ejemplos

**Paramétrica.** Cada pantalla ha tomado 6 horas en promedio. Son 10 pantallas: `10 × 6 = 60 horas`.

**Descomposición.** Inicio de sesión:

| Tarea | Horas |
|---|---:|
| Diseño | 3 |
| Desarrollo | 6 |
| Pruebas | 2 |
| **Total** | **11** |

**Tres puntos.** Optimista 8 horas, probable 12 y pesimista 28:

`(8 + 4 × 12 + 28) ÷ 6 = 14 horas`

El resultado es mayor que lo más probable, porque lo malo puede salirse mucho más de lo previsto.

---

## 8. Puntos de función

Miden el tamaño de un sistema por **lo que hace para quien lo usa**, sin importar el lenguaje.

| Componente | Qué es | Peso bajo | Medio | Alto |
|---|---|---:|---:|---:|
| **EE** Entrada externa | Datos que llegan y cambian algo | 3 | 4 | 6 |
| **SE** Salida externa | Información calculada | 4 | 5 | 7 |
| **CE** Consulta externa | Mostrar datos sin cambiarlos | 3 | 4 | 6 |
| **ALI** Archivo lógico interno | Datos que mantiene el sistema | 7 | 10 | 15 |
| **AIE** Archivo de interfaz externo | Datos que mantiene otro sistema | 5 | 7 | 10 |

### Ejemplo con Aula Par

| Componente | Cuáles | Cálculo | Puntos |
|---|---|---|---:|
| ALI | Personas, asesorías, materias | 3 bajos × 7 | 21 |
| AIE | Pagos | 1 bajo × 5 | 5 |
| EE | Registrarse, publicar horario, reservar, cancelar, calificar | 5 bajas × 3 | 15 |
| SE | Reporte de ganancias | 1 media × 5 | 5 |
| CE | Buscar asesores, ver perfil, ver mis reservas | 3 bajas × 3 | 9 |
| | | **Total sin ajustar** | **55** |

Con una suma de ajuste de 32: `55 × (0.65 + 0.01 × 32) = 55 × 0.97 = 53.35 puntos`.

Si el equipo tarda 8 horas por punto: `53.35 × 8 ≈ 427 horas`.

Las 8 horas son un ejemplo. **Ese número debe salir de tus proyectos anteriores.** Un ALI es un grupo de datos con sentido propio, no una tabla.

Las tablas para decidir si algo es bajo, medio o alto, y el factor de ajuste, están en [Estándares y métricas](../../../04-4to-cuatrimestre/Estandares-y-metricas/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#4-puntos-de-función).

---

## 9. Calcular el costo

| Parte | Incluye |
|---|---|
| **Personas** | Horas × costo por hora. Suele ser la mayor parte |
| **Infraestructura** | Servidores, base de datos, dominio, transferencia |
| **Licencias** | Herramientas de pago |
| **Reserva** | Un porcentaje para imprevistos, por ejemplo 5 a 15 % |

### Ejemplo: sistema de ventas en tres meses

Los precios son inventados. Dólar a 18 pesos.

**Personas**

| Rol | Por hora | Horas | Subtotal |
|---|---:|---:|---:|
| Desarrollo | 400 | 80 | 32,000 |
| Pruebas | 300 | 40 | 12,000 |
| Dirección del proyecto | 450 | 20 | 9,000 |
| **Total** | | **140** | **53,000** |

**Lo demás**

| Concepto | Cálculo | Pesos |
|---|---|---:|
| Infraestructura | 50 USD × 3 meses × 18 | 2,700 |
| Licencias | 4 USD × 3 personas × 3 meses × 18 | 648 |

**Total**

| | Pesos |
|---|---:|
| Subtotal: 53,000 + 2,700 + 648 | 56,348.00 |
| Reserva del 10 % | 5,634.80 |
| **Costo estimado** | **61,982.80** |

### El costo no es el precio

El costo es lo que **gastas**. El precio es lo que **cobras**:

| | Pesos |
|---|---:|
| Costo | 61,982.80 |
| Ganancia del 25 % sobre el costo | 15,495.70 |
| Precio antes de impuestos | 77,478.50 |
| IVA del 16 % | 12,396.56 |
| **Total para el cliente** | **89,875.06** |

### Qué se suele olvidar

- Reuniones, correcciones y capacitación.
- Lo que cuesta mantener el sistema después de entregarlo.
- Que los servicios en dólares cambian con el tipo de cambio.
- Que las capas gratuitas de la nube terminan.

**Entrega un rango, no un número exacto.** «Entre 55,000 y 75,000 pesos» es más honesto que «61,982.80».

---

## 10. Lista para un proyecto completo

- [ ] Canvas con los nueve bloques y su punto de equilibrio
- [ ] Alcance: qué incluye y qué no
- [ ] Al menos diez historias de usuario con criterios de aceptación
- [ ] Definición de terminado
- [ ] Un prototipo por historia principal
- [ ] Estimación con dos técnicas, comparadas entre sí
- [ ] Costo con reserva
- [ ] Riesgos y qué hacer con cada uno
- [ ] Conclusión: qué se aprendió y qué cambiarías

En [Integradora II](../../../05-5to-cuatrimestre/Integradora-II/README.md) hay ejemplos de estos documentos.

---

## 11. Preguntas de repaso

<details>
<summary>«App con inteligencia artificial y modo oscuro». ¿Es una propuesta de valor?</summary>

No. Son características. La propuesta de valor dice qué gana la persona, como «encuentras en un minuto la receta que puedes hacer con lo que tienes».
</details>

<details>
<summary>Una app gratuita con anuncios. ¿Quién es el cliente?</summary>

Quien paga: los anunciantes. Quienes la usan también son un segmento, porque sin ellos no hay anuncios que vender. Van los dos en el Canvas.
</details>

<details>
<summary>Una tarea tiene 24 horas de esfuerzo. ¿Se termina mañana?</summary>

No necesariamente. Una persona con 6 horas útiles al día tardaría cuatro días.
</details>

<details>
<summary>Optimista 4, probable 6, pesimista 14. ¿Cuál es la estimación?</summary>

(4 + 4 × 6 + 14) ÷ 6 = 42 ÷ 6 = <strong>7 horas</strong>.
</details>

<details>
<summary>Un reporte que suma las ventas del mes, ¿es salida o consulta?</summary>

Salida externa, porque calcula. Si solo mostrara la lista de ventas, sería una consulta.
</details>

<details>
<summary>Costo: 40,000. Quieres ganar 25 % sobre el costo. ¿Precio antes de IVA?</summary>

40,000 × 1.25 = <strong>50,000 pesos</strong>.
</details>

<details>
<summary>Ganas 30 pesos por venta y gastas 12,000 al mes. ¿Cuál es el punto de equilibrio?</summary>

12,000 ÷ 30 = <strong>400 ventas al mes</strong>.
</details>

---

## 12. Para profundizar

- [Business Model Canvas](https://www.strategyzer.com/library/the-business-model-canvas), de sus autores, en inglés.
- [IFPUG](https://ifpug.org/), la asociación que mantiene los puntos de función, en inglés.

[Unidad anterior](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
