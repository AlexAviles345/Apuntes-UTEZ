# Puntos de casos de uso

Trabajo en equipo: se dibujan los casos de uso de un sistema de registro de asistencia y, a partir de ellos, se calculan las horas necesarias para desarrollarlo.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Diagrama de casos de uso | [Diagrama](#diagrama-de-casos-de-uso) | Cumple parcialmente: algunas relaciones están al revés |
| Peso de actores y casos de uso | [Pasos 1 a 3](#pasos-1-a-3-cuenta-sin-ajustar) | Cumple |
| Factores técnico y ambiental | [Pasos 4 a 7](#pasos-4-a-7-factores-de-ajuste) | Cumple parcialmente: el ajuste técnico es incorrecto |
| Horas estimadas | [Pasos 8 a 10](#pasos-8-a-10-puntos-y-horas) | No cumple: 3,101 horas en lugar de 709 |

## Contenido

### Diagrama de casos de uso

El sistema registra la entrada y la salida del personal con un código QR. Lo usan tres actores: el **checador**, que es el dispositivo que lee el código, el **administrador** y el **superadministrador**.

![Diagrama de casos de uso del sistema de asistencia](imagenes/casos-de-uso.webp)

### Pasos 1 a 3. Cuenta sin ajustar

| Actor | Peso |
|---|---:|
| Checador | 1 |
| Administrador | 3 |
| Superadministrador | 3 |
| **Total** | **7** |

El equipo contó como transacciones todos los óvalos que cuelgan de cada caso principal. Los nombres de esta tabla se dedujeron del diagrama, porque la entrega solo dice CU1 a CU5:

| Caso | Nombre en el diagrama | Transacciones | Peso |
|---|---|---:|---:|
| CU1 | Dar de alta al administrador | 3 | 5 |
| CU2 | Buscar administrador | 5 | 10 |
| CU3 | Dar de alta a empleado | 4 | 10 |
| CU4 | Buscar empleado | 13 | 15 |
| CU5 | Escanear código QR | 3 | 5 |
| **Total** | | | **45** |

CCUNA = 45 + 7 = **52**

### Pasos 4 a 7. Factores de ajuste

| Factor técnico | Peso | Calificación | Resultado |
|---|---:|---:|---:|
| T1. Sistema distribuido | 2 | 2 | 4 |
| T2. Tiempo de respuesta | 1 | 5 | 5 |
| T3. Eficiencia de quien lo usa | 1 | 5 | 5 |
| T4. Procesamiento interno complejo | 1 | 5 | 5 |
| T5. Código reutilizable | 1 | 5 | 5 |
| T6. Facilidad de instalación | 0.5 | 3 | 1.5 |
| T7. Facilidad de uso | 0.5 | 5 | 2.5 |
| T8. Portabilidad | 2 | 0 | 0 |
| T9. Facilidad de cambio | 1 | 3 | 3 |
| T10. Concurrencia | 1 | 0 | 0 |
| T11. Seguridad especial | 1 | 5 | 5 |
| T12. Acceso para terceros | 1 | 0 | 0 |
| T13. Capacitación especial | 1 | 0 | 0 |
| **Total** | | | **36** |

| Factor ambiental | Peso | Calificación | Resultado |
|---|---:|---:|---:|
| E1. Conocimiento del proceso y de UML | 1.5 | 5 | 7.5 |
| E2. Personal de medio tiempo | −1 | 3 | −3 |
| E3. Capacidad de quien dirige el análisis | 0.5 | 5 | 2.5 |
| E4. Experiencia en la aplicación | 0.5 | 2 | 1 |
| E5. Experiencia en orientación a objetos | 1 | 5 | 5 |
| E6. Motivación | 1 | 4 | 4 |
| E7. Dificultad del lenguaje | −1 | 2 | −2 |
| E8. Requisitos estables | 2 | 4 | 8 |
| **Total** | | | **23** |

### Pasos 8 a 10. Puntos y horas

| Paso | Entregado | Correcto |
|---|---|---|
| Ajuste técnico (TCF) | 0.6 + (**0.1** × 36) = 4.2 | 0.6 + (**0.01** × 36) = **0.96** |
| Ajuste ambiental (ECF) | 1.4 − (0.03 × 23) = 0.71 | 0.71 |
| Puntos ajustados (UCP) | 52 × 4.2 × 0.71 = 155.064 | 52 × 0.96 × 0.71 = **35.44** |
| Factor de productividad | 20 horas por punto | 20 horas por punto |
| Horas estimadas | **3,101** | **709** |

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** todas las operaciones se repitieron con un programa y el diagrama se comparó con las reglas de UML.

### Lo que está bien

- Sigue los diez pasos en orden, con cada operación visible. Gracias a eso se pudo encontrar el error.
- El checador es un actor simple y las dos personas son actores complejos.
- Los pesos, las multiplicaciones y las sumas de los dos factores son correctos.
- El factor ambiental resta lo que debe restar: medio tiempo y dificultad del lenguaje.
- Usa 20 horas por punto, lo recomendado para un equipo nuevo.

### Errores y cómo corregirlos

> **El ajuste técnico usa 0.1 en lugar de 0.01.** Paso 6.
> **Por qué está mal:** el factor queda en 4.2 y nunca puede pasar de 1.3. Multiplica el proyecto por cuatro en vez de ajustarlo un poco. El total sale 4.4 veces más grande: 3,101 horas en lugar de 709.
> **Cómo mejorarlo:** usar `0.6 + (0.01 × 36) = 0.96` y revisar que cada factor esté dentro de sus [límites](../../Guia%20de%20estudio%20-%20Teoria.md#9-cómo-detectar-un-resultado-imposible).

> **Hay relaciones `include` y `extend` invertidas o confundidas.** Diagrama.
> **Por qué está mal:** en *Dar de alta al administrador*, llenar el formulario y confirmar aparecen como `extend`, es decir, opcionales. Sin ellos no hay alta. En *Dar de alta a empleado*, las flechas de *Asignar días* y *Asignar horarios* apuntan al caso base, y la de `include` va del base al incluido.
> **Cómo mejorarlo:** así quedarían las dos altas:

```mermaid
flowchart LR
    S([Superadministrador])
    A([Administrador])
    A1((Dar de alta<br/>al administrador))
    F((Llenar<br/>formulario))
    C((Confirmar<br/>alta))
    A2((Dar de alta<br/>a empleado))
    Q((Generar<br/>código QR))
    D((Asignar<br/>días))
    H((Asignar<br/>horarios))
    S --- A1
    A --- A2
    A1 -. "include" .-> F
    A1 -. "include" .-> C
    A2 -. "include" .-> Q
    A2 -. "include" .-> D
    A2 -. "include" .-> H
```

> **Un caso tiene el nombre equivocado.** Diagrama.
> **Por qué está mal:** de *Buscar administrador* sale *Dar de baja al empleado*. El superadministrador da de baja administradores.
> **Cómo mejorarlo:** cambiarlo a *Dar de baja al administrador*.

> **La concurrencia tiene calificación 0.** Factor T10.
> **Por qué está mal:** muchas personas checan a la misma hora, así que el sistema atiende varios registros a la vez.
> **Cómo mejorarlo:** calificarla con 3 o más. Con 3, el factor técnico sube a 39 y la estimación a 731 horas.

### Mejoras opcionales

- Separar *Buscar empleado*. Reúne 13 óvalos, entre ellos reportes, bajas y modificaciones, que son metas distintas. Dividido en tres o cuatro casos, el peso sería más realista.
- Incluir el inicio de sesión de los administradores: no aparece en el diagrama.
- Escribir en la entrega el nombre de cada caso, no solo CU1 a CU5.
- Corregir «Complejidad de **autores**» por «actores».
- Aclarar si las 709 horas son todo el proyecto o solo la programación.

## Conceptos para repasar

- [Puntos de casos de uso](../../Guia%20de%20estudio%20-%20Teoria.md#2-puntos-de-casos-de-uso)
- [Cómo detectar un resultado imposible](../../Guia%20de%20estudio%20-%20Teoria.md#9-cómo-detectar-un-resultado-imposible)
- [Relaciones include y extend](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-casos-de-uso)

El mismo sistema se estima con otra técnica en [Sistema de registro de asistencia](../2.%20sistema-de-asistencia/README.md).

[Volver a los trabajos](../README.md)
