# Pruebas automatizadas y manuales

Comparación de las dos formas de probar, con una conclusión sobre cuándo usar cada una.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Explicar ventajas y desventajas de las pruebas automatizadas | Cumple |
| Explicar ventajas y desventajas de las pruebas manuales | Cumple |
| Escribir una conclusión propia | Cumple |

## Contenido

### Pruebas automatizadas

| Ventajas | Desventajas |
|---|---|
| Abarcan muchos más casos | Cuestan tiempo y dinero al inicio |
| Dan resultados consistentes al repetirse | No sirven para explorar ni para usar la intuición, como en usabilidad |
| Se ejecutan rápido y acortan cada ciclo | Hay que actualizarlas cuando cambia la aplicación |
| Son útiles en proyectos grandes, donde puede fallar mucho | |

### Pruebas manuales

| Ventajas | Desventajas |
|---|---|
| Aprovechan la intuición para encontrar problemas inesperados | Toman mucho tiempo si se repiten |
| Son rentables en proyectos pequeños | Hay que conocer el sistema y sus posibles fallos |
| | Una persona se puede equivocar |
| | Son difíciles de ampliar en proyectos grandes |

### Conclusión

Las pruebas manuales convienen en proyectos pequeños, con pocos casos. En los grandes también sirven, pero solo en los módulos más importantes, para ahorrar costos.

Las automatizadas convienen en proyectos grandes. Al llegar a más personas, hay más probabilidad de fallos o ataques, y estas pruebas detectan los errores comunes para corregirlos antes.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** lectura y comparación con la teoría de la unidad.

### Lo que está bien

- Da ventajas y desventajas de los dos lados.
- Relaciona cada forma con el tamaño del proyecto.
- Reconoce que la usabilidad necesita a una persona.

### Mejoras opcionales

- El tamaño no es el único criterio. También importa **cuántas veces se repetirá** la prueba: en un proyecto pequeño que cambia cada semana conviene automatizar.
- Los módulos más importantes suelen necesitar las dos: automáticas para los cálculos y manuales para explorar.
- Agregar un ejemplo con tiempos. Si una prueba manual tarda 5 minutos y automatizarla 60, se recupera el tiempo a partir de la repetición 12.

## Conceptos para repasar

- [Pruebas manuales y automatizadas](../../Guia%20de%20estudio%20-%20Teoria.md#8-pruebas-manuales-y-automatizadas)

[Volver a los trabajos](../README.md)
