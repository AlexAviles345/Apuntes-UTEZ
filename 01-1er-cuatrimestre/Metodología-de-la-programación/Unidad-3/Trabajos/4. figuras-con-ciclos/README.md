# Figuras con ciclos

Programas que dibujan un cuadrado hueco y triángulos con asteriscos mediante ciclos anidados.

## Objetivo

Los objetivos se deducen de los mensajes y comentarios de cada programa.

| Programa | Objetivo | Estado |
|---|---|---|
| [ImprimirCuadrado](Cuadrado/src/ImprimirCuadrado.java) | Dibujar el contorno de un cuadrado de lado 4 o mayor | Cumple |
| [Triangulos](Triangulo/src/Triangulos.java) | Dibujar un triángulo alineado a la izquierda y otro a la derecha | Cumple |
| [Triangulo](Triangulo/src/Triangulo.java) y [TrianguloInvertido](Triangulo/src/TrianguloInvertido.java) | Resolver cada triángulo por separado | Cumple |

## Cómo funciona

El ciclo exterior recorre las filas. El interior dibuja los caracteres de cada una.

**Cuadrado.** Una posición está en el centro si no pertenece a la primera ni a la última fila, ni a la primera ni a la última columna:

```java
if( ( i>0 && i<lado-1 ) && ( j>0 && j<lado-1 ) )
```

```text
****
*  *
*  *
****
```

**Triángulo a la derecha.** Cada fila necesita espacios y después asteriscos. Con altura 4:

| Fila | Espacios | Asteriscos | Resultado |
|---|---|---|---|
| 1 | 3 | 1 | `   *` |
| 2 | 2 | 2 | `  **` |
| 3 | 1 | 3 | ` ***` |
| 4 | 0 | 4 | `****` |

Los espacios son `altura - fila` y los asteriscos son `fila`. Hacer esta tabla antes de programar ayuda a encontrar la fórmula.

## Ejecución

```bash
java Cuadrado/src/ImprimirCuadrado.java
java Triangulo/src/Triangulos.java
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación sin avisos y ejecución con lados 3 y 4 y alturas 3 y 4.

### Lo que está bien

- El cuadrado valida el lado mínimo y explica el motivo.
- El interior del cuadrado se decide con una sola condición.

### Mejoras opcionales

- En `Triangulos`, `signos` siempre vale `i + 1`. Se puede eliminar y usar esa expresión.
- Los triángulos no validan la altura. Con 0 o un número negativo no dibujan nada ni avisan.
- `TrianguloInvertido` dibuja un triángulo alineado a la derecha, no uno invertido. `TrianguloDerecha` sería más preciso.
- Desde Java 11, `" ".repeat(altura - i - 1) + "*".repeat(i + 1)` construye la fila sin ciclos interiores.

## Conceptos para repasar

- [Ciclos anidados](../../Guia%20de%20estudio%20-%20Teoria.md#ciclos-anidados)

[Volver a los trabajos](../README.md)
