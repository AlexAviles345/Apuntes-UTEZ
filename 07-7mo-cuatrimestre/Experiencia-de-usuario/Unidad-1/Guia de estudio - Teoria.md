# Usabilidad y experiencia de usuario

Qué hace que una aplicación sea fácil, útil y accesible, y qué pasos seguir para diseñarla con las personas en mente.

## Tabla de Contenidos

1. [Usabilidad y experiencia de usuario](#1-usabilidad-y-experiencia-de-usuario)
2. [Las diez heurísticas de Nielsen](#2-las-diez-heurísticas-de-nielsen)
3. [Accesibilidad](#3-accesibilidad)
4. [Interesados y usuarios](#4-interesados-y-usuarios)
5. [El panal de la experiencia de usuario](#5-el-panal-de-la-experiencia-de-usuario)
6. [El proceso de UX](#6-el-proceso-de-ux)
7. [Diseño centrado en el usuario](#7-diseño-centrado-en-el-usuario)
8. [Ejemplo completo](#8-ejemplo-completo)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Usabilidad y experiencia de usuario

**Usabilidad** es qué tan bien pueden ciertas personas usar un producto para lograr algo concreto, en su situación real. Se mide con tres cosas:

- **Efectividad:** ¿lo lograron?
- **Eficiencia:** ¿cuánto tiempo y esfuerzo les costó?
- **Satisfacción:** ¿cómo se sintieron?

La **experiencia de usuario (UX)** es más amplia. Incluye todo lo que la persona vive con el producto: antes, durante y después de usarlo.

| | Usabilidad | Experiencia de usuario | Interfaz (UI) |
|---|---|---|---|
| Pregunta | ¿Se puede usar bien? | ¿Vale la pena usarlo? | ¿Cómo se ve y qué se toca? |
| Ejemplo | Pagar toma tres pasos claros | El pedido llega a tiempo y devolverlo es fácil | El botón «Pagar» y su color |

### Cinco cualidades de algo usable

| Cualidad | Qué significa | Cómo comprobarla |
|---|---|---|
| **Fácil de aprender** | Se entiende sin un tutorial | Alguien nuevo completa la tarea |
| **Eficiente** | Se trabaja rápido una vez aprendido | Medir el tiempo de una tarea |
| **Fácil de recordar** | Se vuelve a usar sin aprender de nuevo | Probar otra vez semanas después |
| **Pocos errores** | Los evita y ayuda a corregirlos | Contar los errores |
| **Satisfactorio** | Usarlo es agradable | Preguntar al terminar |

---

## 2. Las diez heurísticas de Nielsen

Una heurística es una regla general. Estas diez sirven para revisar una interfaz y encontrar problemas comunes. No son leyes.

| | Heurística | Ejemplo |
|---|---|---|
| 1 | **Visibilidad del estado del sistema** | Una barra de avance al subir un archivo |
| 2 | **Correspondencia con el mundo real** | «Página no encontrada» en vez de «Error 404» |
| 3 | **Control y libertad** | «Deshacer» después de borrar un correo |
| 4 | **Consistencia y estándares** | La lupa siempre significa buscar |
| 5 | **Prevención de errores** | Un calendario para elegir la fecha en vez de escribirla |
| 6 | **Reconocer en lugar de recordar** | Mostrar las búsquedas recientes |
| 7 | **Flexibilidad y eficiencia** | Atajos de teclado para quien ya sabe |
| 8 | **Diseño estético y minimalista** | Mostrar solo lo que hace falta para decidir |
| 9 | **Ayudar a entender y corregir errores** | «Faltan 2 dígitos en el teléfono» |
| 10 | **Ayuda y documentación** | Preguntas frecuentes junto a la tarea |

En [Evaluación y mejora](../../../04-4to-cuatrimestre/Evaluacion-y-mejora/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#1-las-diez-heurísticas-de-nielsen) está cómo hacer una evaluación con ellas y dar una puntuación.

### Dos detalles que suelen fallar

- **Un botón desactivado no siempre previene errores.** Si «Enviar» aparece gris sin explicación, la persona no sabe qué falta. Suele ser mejor dejarlo activo y señalar los campos incompletos.
- **Un mensaje de error puede decir de más.** Al iniciar sesión, «El correo existe, pero la contraseña no» ayuda a un atacante. Usa «El correo o la contraseña no coinciden».

---

## 3. Accesibilidad

Es diseñar para que **todas las personas** puedan usar el producto, también quienes tienen una discapacidad visual, auditiva, motriz o cognitiva.

Ayuda a más gente de la que parece. Los subtítulos sirven a una persona sorda y a quien viaja en un autobús ruidoso. Un botón grande sirve a quien tiene temblor y a quien carga una bolsa.

### Cuatro principios

| Principio | Significa | Qué hacer |
|---|---|---|
| **Perceptible** | La información llega por más de un sentido | Texto alternativo en imágenes, subtítulos, buen contraste |
| **Operable** | Se puede manejar de varias formas | Que todo funcione con teclado, zonas amplias para tocar |
| **Comprensible** | Se entiende y es predecible | Lenguaje sencillo, etiquetas claras, errores explicados |
| **Robusto** | Funciona con distintos programas y dispositivos | HTML correcto que entienda un lector de pantalla |

Vienen de las **WCAG**, las pautas de accesibilidad para la web. Tienen tres niveles: A, AA y AAA. Casi siempre se pide el **AA**.

### Revisión rápida

- [ ] ¿Puedo usar todo sin ratón, con `Tab` y `Enter`?
- [ ] ¿Se ve en qué elemento estoy?
- [ ] ¿El texto normal tiene un contraste de al menos 4.5 a 1?
- [ ] ¿Las imágenes con información tienen texto alternativo?
- [ ] ¿Cada campo tiene su etiqueta visible?
- [ ] ¿Se entiende si no distingo los colores?
- [ ] ¿Se puede ampliar la letra al 200 % sin que se rompa?

---

## 4. Interesados y usuarios

Un **interesado** (*stakeholder*) es cualquier persona o grupo al que le afecta el proyecto o que puede influir en él.

Un **usuario** es quien usa el producto directamente.

| | Interesado | Usuario |
|---|---|---|
| Relación | Decide, invierte, supervisa o se ve afectado | Usa la interfaz |
| Le importa | El negocio, el costo, la ley | Terminar su tarea |
| Usa el producto | A veces | Siempre |
| Punto de vista | General | Su propia experiencia |

**Todo usuario es un interesado, pero no todo interesado es usuario.**

### Tipos

| Clasificación | Tipo | Ejemplo |
|---|---|---|
| Por su lugar | Interno | Gerencia, desarrollo, mercadotecnia |
| | Externo | Clientes, proveedores, gobierno |
| Por su importancia | Primario | Clientes y empleados: sin ellos no hay proyecto |
| | Secundario | Medios de comunicación, competencia |
| Por su interés | Directo | Quien usa o administra el sistema |
| | Indirecto | Soporte técnico, la comunidad |

### Qué aportan

- **Recursos:** dinero, trabajo, materiales.
- **Conocimiento:** cómo funciona el negocio y qué necesita el mercado.
- **Legitimidad:** permisos, leyes y aceptación.

No confundas *stakeholder* con *shareholder*. El segundo es un **accionista**: tiene una parte de la empresa. Todo accionista es un interesado, pero no al revés.

### A quién escuchar y cuánto

```mermaid
quadrantChart
    title Interesados de una app de citas médicas
    x-axis Poco interés --> Mucho interés
    y-axis Poco poder --> Mucho poder
    quadrant-1 Trabajar de cerca
    quadrant-2 Mantener satisfechos
    quadrant-3 Seguir de lejos
    quadrant-4 Mantener informados
    Dirección de la clínica: [0.78, 0.85]
    Secretaría de Salud: [0.25, 0.78]
    Pacientes: [0.85, 0.35]
    Medios locales: [0.2, 0.2]
```

Que alguien tenga poco poder de decisión no significa que importe menos. Los pacientes no aprueban el presupuesto, pero **el diseño gira en torno a ellos**.

---

## 5. El panal de la experiencia de usuario

Peter Morville resumió en siete cualidades lo que hace buena a una experiencia. Muestra que ser fácil de usar no basta.

![Panal de siete hexágonos: valioso en el centro; alrededor útil, usable, encontrable, creíble, accesible y deseable](imagenes/panal.webp)

| Cualidad | Pregunta | Señal de que falta |
|---|---|---|
| **Útil** | ¿Resuelve una necesidad real? | Funciones que nadie usa |
| **Usable** | ¿Se puede usar sin confundirse? | La gente pregunta «¿y ahora qué?» |
| **Deseable** | ¿Dan ganas de usarlo? | Se ve descuidado |
| **Encontrable** | ¿Se encuentra lo que se busca? | Menús con nombres raros |
| **Accesible** | ¿Lo puede usar cualquiera? | No funciona con teclado |
| **Creíble** | ¿Da confianza? | Faltas de ortografía, sin datos de contacto |
| **Valioso** | ¿Aporta algo a la persona y a la organización? | Nadie vuelve |

---

## 6. El proceso de UX

```mermaid
flowchart LR
    I["1. Investigar"] --> O["2. Organizar"] --> D["3. Diseñar"] --> P["4. Prototipar"] --> T["5. Probar"] --> E["6. Evaluar"]
    E -->|"mejorar"| D
    E -->|"faltó entender algo"| I
```

| Etapa | Objetivo | Qué se usa |
|---|---|---|
| **1. Investigar** | Saber quiénes son y qué les cuesta trabajo | Entrevistas, encuestas, observación |
| **2. Organizar** | Ordenar lo aprendido y la estructura del producto | Perfiles, mapa de recorrido, flujo de usuario |
| **3. Diseñar** | Dibujar la interfaz | Bocetos, *wireframes*, diseño visual |
| **4. Prototipar** | Simular el producto sin programarlo | Pantallas enlazadas en Figma |
| **5. Probar** | Ver a personas reales usándolo | Pruebas en persona o a distancia |
| **6. Evaluar** | Decidir qué cambiar | Tareas completadas, tiempo, errores |

Corregir un dibujo toma minutos. Corregir un sistema terminado, semanas. Por eso se prueba antes de programar.

### Investigar

| | Entrevista | Encuesta |
|---|---|---|
| Responde | Por qué | Cuántos |
| Personas | Pocas | Muchas |
| Resultado | Historias y motivos | Números |

Pregunta por lo que la persona **ya hizo**, no por lo que haría. «Cuéntame la última vez que pagaste la renta» dice más que «¿Usarías una app para pagar la renta?».

### Organizar

**Perfil de usuario (*persona*).** Un personaje inventado que resume a un grupo real:

> **Rosa, 58 años.** Vende comida por las mañanas. Usa el teléfono para mensajes y videos. Quiere saber cuánto gana al mes. Le cuesta leer letra pequeña y le da miedo «borrar algo».

**Mapa de recorrido.** Los pasos que sigue, y cómo se siente en cada uno:

| Paso | Qué hace | Cómo se siente | Oportunidad |
|---|---|---|---|
| Vende | Cobra en efectivo | Con prisa | Registrar con un solo toque |
| Cierra el día | Cuenta el dinero | Cansada | Mostrar el total sin que sume |
| Fin de mes | Revisa su libreta | Confundida | Resumen con un solo número grande |

**Flujo de usuario.** Las pantallas para completar una tarea:

```mermaid
flowchart LR
    A["Inicio"] --> B["Toca «Vendí»"] --> C["Escribe la cantidad"] --> D{"¿Es válida?"}
    D -->|Sí| E["Total del día actualizado"]
    D -->|No| F["Mensaje: escribe un número"] --> C
```

### Prototipar

| Fidelidad | Cómo se ve | Sirve para |
|---|---|---|
| **Baja** | Cajas y líneas, a veces en papel | Probar la idea y el orden |
| **Media** | Textos y tamaños reales, sin acabado | Probar la navegación |
| **Alta** | Casi igual al producto final | Probar los detalles y presentarlo |

### Probar

1. Da una **tarea**, no instrucciones: «Registra una venta de 80 pesos».
2. Pide que **piense en voz alta**.
3. **No ayudes** ni defiendas el diseño. Lo que la persona no entiende es el resultado de la prueba.
4. Anota dónde se detuvo.

Con cerca de cinco personas por grupo suele aparecer la mayoría de los problemas graves. Es mejor hacer varias rondas pequeñas que una enorme.

---

## 7. Diseño centrado en el usuario

Es una forma de trabajar: cada decisión se apoya en lo que se sabe de las personas, no en lo que el equipo supone.

```mermaid
flowchart LR
    A["Entender el contexto de uso"] --> B["Definir lo que necesita"] --> C["Diseñar soluciones"] --> D["Evaluar con personas"]
    D -->|"no cumple"| A
    D -->|"no cumple"| B
    D -->|"no cumple"| C
    D -->|"cumple"| E["Listo"]
```

| Característica | En la práctica |
|---|---|
| **Centrado en la persona** | Se diseña para alguien concreto, no para «todos» |
| **Iterativo** | Se prueba, se corrige y se vuelve a probar |
| **Basado en evidencia** | «Cuatro de cinco no encontraron el botón», no «a mí me gusta así» |
| **Empático** | Se toma en cuenta su situación: prisa, cansancio, mala conexión |
| **Colaborativo** | Participan diseño, desarrollo, negocio y usuarios |

El **proceso de UX** son los pasos. El **diseño centrado en el usuario** es la forma de pensar detrás de ellos.

---

## 8. Ejemplo completo

Una aplicación para controlar gastos personales:

| Etapa | Qué pasó |
|---|---|
| **Investigar** | Se entrevistó a jóvenes que anotan sus gastos en una hoja de cálculo. La dejan porque es tedioso en el teléfono |
| **Organizar** | Tres secciones: Gastos, Ingresos y Resumen del mes |
| **Diseñar** | Botones grandes y un color con icono por tipo de gasto |
| **Prototipar** | Pantallas enlazadas en Figma |
| **Probar** | Tres de cinco personas tardaron en encontrar «Agregar gasto» |
| **Evaluar** | El botón pasa a la parte inferior, siempre visible. Se repite la prueba |

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre usabilidad y experiencia de usuario?</summary>

La usabilidad es qué tan bien se puede usar algo para lograr una tarea. La experiencia incluye además si es útil, si da confianza y cómo se siente la persona antes, durante y después.
</details>

<details>
<summary>Al guardar un formulario no aparece nada. ¿Qué heurística falla?</summary>

La primera: visibilidad del estado del sistema. La persona no sabe si se guardó.
</details>

<details>
<summary>¿Quién es interesado pero no usuario en una app escolar?</summary>

Quien aprueba el presupuesto o quien revisa que se cumpla la ley de datos personales. El proyecto les afecta, aunque no abran la app.
</details>

<details>
<summary>Una app señala los errores solo pintando el campo de rojo. ¿Qué principio de accesibilidad incumple?</summary>

Perceptible. Quien no distingue el rojo no se entera. Falta un texto o un icono.
</details>

<details>
<summary>¿Por qué se prueba con un prototipo y no con el producto terminado?</summary>

Porque cambiar un dibujo es rápido y barato. Cuando ya está programado, cada cambio cuesta mucho más.
</details>

<details>
<summary>En una prueba, la persona pregunta qué botón debe tocar. ¿Qué respondes?</summary>

Algo como «¿Qué harías si yo no estuviera?». Si le dices la respuesta, pierdes la información que buscabas.
</details>

<details>
<summary>¿Todo stakeholder es shareholder?</summary>

No. El <em>shareholder</em> es accionista. El <em>stakeholder</em> es cualquier interesado, como un cliente o un vecino.
</details>

---

## 10. Para profundizar

- [Las diez heurísticas](https://www.nngroup.com/articles/ten-usability-heuristics/), explicadas por Jakob Nielsen, en inglés.
- [Introducción a la accesibilidad web](https://www.w3.org/WAI/fundamentals/accessibility-intro/es), del W3C.
- [Diseño de la experiencia de usuario](https://semanticstudios.com/user_experience_design/), el artículo original del panal, en inglés.
- [Por qué bastan cinco usuarios](https://www.nngroup.com/articles/why-you-only-need-to-test-with-5-users/), en inglés.

[Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
