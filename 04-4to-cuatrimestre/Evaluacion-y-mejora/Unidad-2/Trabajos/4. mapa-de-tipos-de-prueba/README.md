# Mapa de tipos de prueba

Mapa conceptual con los niveles y tipos de prueba de software.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Incluir los cuatro niveles de prueba | Cumple |
| Incluir otros tipos | Cumple parcialmente: falta regresión |
| Definir cada uno | Cumple |

## Contenido

```mermaid
flowchart LR
    T[Tipos de pruebas] --> U[Unitarias]
    T --> I[Integración]
    T --> S[Sistema]
    T --> A[Aceptación]
    T --> O[Otros]
    U --> U1[Revisan cada componente<br>por separado]
    I --> I1[Revisan que los componentes<br>trabajen juntos]
    S --> S1[Revisan el sistema completo<br>en un entorno parecido al real]
    A --> A1[Revisan que cumpla lo que<br>pidió el cliente]
    O --> R[Rendimiento] --> R1[Velocidad y estabilidad<br>con carga]
    O --> G[Seguridad] --> G1[Vulnerabilidades y<br>protección de datos]
    O --> B[Usabilidad] --> B1[Facilidad de uso]
    O --> C[Compatibilidad] --> C1[Otros navegadores,<br>equipos y sistemas]
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** lectura y comparación con la teoría.

### Lo que está bien

- Separa los cuatro niveles de los demás tipos.
- Las definiciones son cortas y claras.

### Errores y cómo corregirlos

> **Faltan las pruebas de regresión.**
>
> **Por qué está mal:** son parte de los tipos vistos y las que más se repiten durante el desarrollo.
>
> **Cómo mejorarlo:** agregar la rama "Regresión: repetir pruebas después de un cambio para confirmar que nada se dañó".

### Mejoras opcionales

- Cambiar "Otros" por "No funcionales", que dice qué tienen en común.
- Agregar un ejemplo a cada tipo.
- Relacionar cada nivel con quién lo hace.

## Conceptos para repasar

- [Niveles de prueba](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-niveles-de-prueba)
- [Otros tipos de prueba](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-otros-tipos-de-prueba)

[Volver a los trabajos](../README.md)
