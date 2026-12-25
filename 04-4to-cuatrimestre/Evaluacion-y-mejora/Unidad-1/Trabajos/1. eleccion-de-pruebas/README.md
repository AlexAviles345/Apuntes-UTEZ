# Elección del tipo de prueba

Opinión sobre por qué hay que elegir las pruebas según el sistema, con dos ejemplos.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Explicar por qué importa elegir bien | Cumple |
| Relacionar los tipos de prueba con casos concretos | Cumple |
| Dar una conclusión propia | Cumple |

## Contenido

Elegir el tipo de prueba correcto ayuda a garantizar la calidad. La elección depende del contexto de la aplicación y de su objetivo.

| Aplicación | Pruebas propuestas | Motivo |
|---|---|---|
| **Cuentas de banco** | Unitarias | Comprobar cada función, como consultar el saldo o transferir |
| | Seguridad | Proteger los datos de las cuentas |
| | Integración | Conectarse con otros servicios bancarios |
| | Rendimiento | Saber cómo responde con muchas personas a la vez |
| **Inventario de un negocio pequeño** | Sistema | Comprobar que todo funciona como en un caso real |
| | Aceptación | Confirmar que resuelve lo que pide el cliente |
| | Usabilidad | Ver qué tan fácil es de usar |

**Conclusión:** influye cómo está construida la aplicación, dónde y para qué se usa, y cuántas personas la usan. Por eso unas pruebas tienen más prioridad que otras.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** lectura y comparación con la teoría de la unidad.

### Lo que está bien

- Compara dos sistemas distintos y elige pruebas diferentes para cada uno.
- Justifica cada prueba con lo que hace la aplicación.
- La conclusión coincide con el sexto principio: las pruebas dependen del contexto.

### Mejoras opcionales

- Aclarar que son **prioridades**, no una lista cerrada. El inventario también necesita pruebas unitarias en sus cálculos, y el banco necesita pruebas de aceptación.
- Agregar las pruebas de **regresión**, útiles en los dos casos cada vez que se cambia el código.
- Ordenar las pruebas por riesgo. Por ejemplo, en el banco una transferencia duplicada es más grave que un botón mal alineado.

## Conceptos para repasar

- [Niveles de prueba](../../Guia%20de%20estudio%20-%20Teoria.md#5-niveles-de-prueba)
- [Los siete principios](../../Guia%20de%20estudio%20-%20Teoria.md#3-los-siete-principios)

[Volver a los trabajos](../README.md)
