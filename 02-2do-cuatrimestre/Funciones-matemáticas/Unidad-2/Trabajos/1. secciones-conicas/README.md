# Secciones cónicas

Investigación individual: definición y elementos de la circunferencia, la elipse, la parábola y la hipérbola, con una figura de cada una.

## Objetivo

El objetivo se deduce del contenido: definir las cuatro curvas y nombrar sus partes.

| Requisito | Estado |
|---|---|
| Circunferencia | Cumple |
| Elipse | Cumple |
| Parábola | Cumple parcialmente |
| Hipérbola | Cumple parcialmente |
| Figura de cada curva | Cumple parcialmente |

## Contenido

### Circunferencia

**Definición:** todos los puntos que están a la misma distancia de otro, llamado centro.

![Circunferencia con centro en (2, −1), radio 3, un diámetro, una cuerda y una tangente](imagenes/01-circunferencia.webp)

| Elemento | Qué es |
|---|---|
| **Centro** | El punto fijo |
| **Radio** | La distancia del centro a cualquier punto de la curva |
| **Cuerda** | Segmento que une dos puntos de la curva |
| **Diámetro** | Cuerda que pasa por el centro. Es la más larga |
| **Secante** | Recta que corta la curva en dos puntos |
| **Tangente** | Recta que la toca en un solo punto |
| **Arco** | Parte de la curva entre dos puntos |

### Elipse

**Definición:** todos los puntos cuya **suma** de distancias a dos puntos fijos es constante. En la figura, $d_1 + d_2 = 10$ para cualquier punto $P$.

![Elipse de vértices (−5, 0) y (5, 0), con focos en (−4, 0) y (4, 0), y las distancias de P a cada foco](imagenes/02-elipse.webp)

| Elemento | Qué es | En la figura |
|---|---|---|
| **Focos**, $F_1$ y $F_2$ | Los dos puntos fijos | (±4, 0) |
| **Eje focal** | Recta que pasa por los focos | El eje x |
| **Centro** | Punto medio entre los focos | (0, 0) |
| **Vértices**, $V_1$ y $V_2$ | Donde la curva corta al eje focal | (±5, 0) |
| **Eje mayor** | Segmento entre los vértices. Mide $2a$ | 10 |
| **Eje menor** | Segmento entre $B_1$ y $B_2$. Mide $2b$ | 6 |
| **Semiejes** | La mitad de cada eje: $a$ y $b$ | 5 y 3 |
| **Distancia del centro a un foco** | Se escribe $c$ | 4 |

### Parábola

**Definición:** todos los puntos que están a la misma distancia de un punto fijo y de una recta fija. En la figura, el punto naranja está a 6.5 de los dos.

![Parábola con vértice (1, 2), foco (1, 4) y directriz y = 0](imagenes/03-parabola.webp)

| Elemento | Qué es | En la figura |
|---|---|---|
| **Foco** | El punto fijo. Está dentro de la curva, no sobre ella | (1, 4) |
| **Directriz** | La recta fija | $y = 0$ |
| **Eje de simetría** | Recta perpendicular a la directriz que pasa por el foco | $x = 1$ |
| **Vértice** | Donde la curva corta a su eje. Está a la mitad entre el foco y la directriz | (1, 2) |
| **Lado recto** | Segmento paralelo a la directriz que pasa por el foco y une dos puntos de la curva | Mide 8 |

### Hipérbola

**Definición:** todos los puntos cuya **diferencia** de distancias a dos puntos fijos, en valor absoluto, es constante. En la figura es 6, igual que la distancia entre los vértices.

![Hipérbola de vértices (−3, 0) y (3, 0), focos (−5, 0) y (5, 0), sus dos ejes y sus asíntotas](imagenes/04-hiperbola.webp)

| Elemento | Qué es | En la figura |
|---|---|---|
| **Focos** | Los dos puntos fijos | (±5, 0) |
| **Vértices** | Donde cada rama corta al eje que une los focos | (±3, 0) |
| **Eje transversal** o real | Segmento entre los vértices. Mide $2a$ | 6, en naranja |
| **Eje conjugado** o imaginario | Perpendicular al anterior por el centro. Mide $2b$ | 8, en verde |
| **Semiejes** | La mitad de cada eje: $a$ y $b$ | 3 y 4 |
| **Centro** | Donde se cruzan los ejes | (0, 0) |
| **Distancia entre los focos** | Mide $2c$ | 10 |
| **Asíntotas** | Rectas a las que se acercan las ramas. Se cruzan en el centro | $y = \pm \frac{4}{3}x$ |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cuatro curvas están y la mayoría de sus elementos son correctos. Hay errores en la parábola y en la hipérbola, y faltan las ecuaciones. Las definiciones y las figuras de arriba ya están corregidas.
**Comprobado con:** la [teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#9-las-secciones-cónicas) y el cálculo de cada elemento con las ecuaciones.

### Lo que está bien

- Usa el mismo orden en las cuatro: definición, elementos y figura.
- La definición de la elipse aclara que la suma debe ser mayor que la distancia entre los focos. Sin eso, la curva no existe.
- Distingue el centro, los vértices y los focos.

### Errores y cómo corregirlos

> **La hipérbola lleva el título «Elipse».**
> **Por qué está mal:** hay dos secciones con el mismo nombre y definiciones contrarias, una con suma y otra con diferencia.
> **Cómo mejorarlo:** cambiar el título y revisar los encabezados al terminar.

> **Dice que el eje transversal de la hipérbola une los dos focos.**
> **Por qué está mal:** une los dos **vértices** y mide $2a$. Entre los focos hay $2c$, que siempre es mayor. En la figura son 6 y 10.
> **Cómo mejorarlo:** «segmento entre los dos vértices».

> **La figura de la parábola coloca el foco en un punto equivocado.**
> **Por qué está mal:** la curva dibujada es $y = x^2$ y el foco aparece en (0, 2). Con $x^2 = 4py$ se obtiene $p = 1/4$, así que está en (0, 1/4).
> **Cómo mejorarlo:** calcular $p$ antes de dibujar, o comprobar que un punto de la curva quede a la misma distancia del foco y de la directriz.

> **El parámetro de la parábola se define de una forma y se dibuja de otra.**
> **Por qué está mal:** el texto dice «del foco a la directriz» y la figura marca «del vértice al foco», que es la mitad. Al sustituir en una fórmula, el resultado saldría al doble o a la mitad.
> **Cómo mejorarlo:** elegir una definición y decir cuál es. Aquí $p$ va del vértice al foco.

> **La diferencia de la hipérbola no indica valor absoluto.**
> **Por qué está mal:** $d_1 - d_2$ es positiva en una rama y negativa en la otra. Sin valor absoluto, la definición describe solo una rama.
> **Cómo mejorarlo:** $\lvert d_1 - d_2 \rvert = 2a$.

> **«Distancia focal» y «longitud focal» parecen lo mismo y no lo son.**
> **Por qué está mal:** en la elipse se usa para la distancia del centro a un foco, $c$, y en la hipérbola para la distancia entre los dos focos, $2c$.
> **Cómo mejorarlo:** escribir siempre el símbolo junto al nombre.

### Mejoras opcionales

- Agregar la ecuación de cada curva y un ejemplo con números.
- Explicar de dónde viene el nombre: las cuatro salen de cortar un cono.
- Incluir el lado recto y la excentricidad de la elipse y la hipérbola.
- Dibujar las figuras con GeoGebra o Python, para que los puntos queden en su lugar exacto.

## Conceptos para repasar

- [Elipse](../../Guia%20de%20estudio%20-%20Teoria.md#11-elipse), [parábola](../../Guia%20de%20estudio%20-%20Teoria.md#12-parábola) e [hipérbola](../../Guia%20de%20estudio%20-%20Teoria.md#13-hipérbola)
- [Identificar una cónica por su ecuación](../../Guia%20de%20estudio%20-%20Teoria.md#14-identificar-una-cónica)

[Volver a la materia](../../../README.md)
