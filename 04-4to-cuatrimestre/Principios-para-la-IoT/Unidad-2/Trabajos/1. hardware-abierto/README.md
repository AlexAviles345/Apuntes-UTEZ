# Hardware abierto y sistemas embebidos

Investigación sobre dos conceptos que se cruzan en las placas de desarrollo: un diseño que cualquiera puede copiar y una computadora hecha para una sola tarea.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Definir el hardware abierto y sus características | Cumple parcialmente: el nombre de la asociación que lo define está mal escrito |
| Dar tres ejemplos de hardware abierto | Cumple parcialmente: solo se nombran |
| Definir los sistemas embebidos y sus características | Cumple |
| Describir la estructura de un sistema embebido | Cumple |
| Dar tres ejemplos de sistemas embebidos | Cumple parcialmente: solo se nombran |
| Citar las fuentes | Cumple parcialmente: son enlaces sin autor, título ni fecha |

## Contenido

### Hardware abierto

Es un objeto físico cuyo diseño se publica con una licencia que permite estudiarlo, modificarlo, fabricarlo y venderlo. Aplica al hardware los principios del código abierto. No es un tipo de aparato, sino una forma de compartir su diseño.

**Características**

- Los archivos de diseño están disponibles en un formato que se puede editar.
- Cualquier persona puede fabricar el original o una versión modificada.
- También se permite venderlo.

**Ejemplos:** Cubieboard, RepRap y VIA OpenBook.

### Sistemas embebidos

Un sistema embebido es una computadora diseñada para una función específica, con sus componentes integrados en una placa. Su centro suele ser un microcontrolador: un chip que reúne procesador, memoria y entradas y salidas.

| Característica | Qué significa |
|---|---|
| Función específica | Hace una tarea, no muchas |
| Funcionamiento prolongado | Opera largos periodos sin detenerse |
| Inicio rápido | Está listo en muy poco tiempo |
| Eficiencia energética | Consume poco; importa cuando usa batería |
| Confiabilidad | Se espera que no falle, sobre todo en salud y seguridad |
| Recursos limitados | Tiene poca memoria y poco procesamiento |

**Estructura**

| Parte | Función |
|---|---|
| Microcomputadora | Procesa la información que recibe |
| Sensores | Detectan lo que pasa en el entorno |
| Actuadores | Entregan el resultado, por ejemplo en una pantalla |
| Software | Le dice al hardware qué hacer |

**Ejemplos:** sistemas de calefacción, cajeros automáticos y robots de fábrica.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura completa y comparación con la [definición de hardware de fuente abierta](https://www.oshwa.org/definition/).

### Lo que está bien

- Separa con claridad los dos temas y da características de cada uno.
- La estructura en cuatro partes (microcomputadora, sensores, actuadores y software) es justo la que se usa en el resto de la materia.

### Errores y cómo corregirlos

> **El nombre de la asociación está mal.** Sección de características del hardware abierto.
>
> **Por qué está mal:** se escribió "Open Software Hardware Association (OSHW)". La organización es la *Open Source Hardware Association*, con siglas OSHWA. "Open software hardware" no tiene sentido.
>
> **Cómo mejorarlo:** escribe el nombre completo y enlaza su definición oficial, que es la fuente original.

> **La diferencia entre hardware libre y hardware abierto no se sostiene.** Misma sección.
>
> **Por qué está mal:** se dice que el libre permite crear una réplica y que el abierto solo permite usar el objeto "sin sorpresas". Pero un párrafo antes se define el hardware abierto como el que cualquiera puede fabricar y vender. Las dos ideas se contradicen.
>
> **Cómo mejorarlo:** explica que en la práctica los dos términos describen las mismas libertades y que "libre" pone el acento en los derechos de las personas y "abierto" en el modelo de desarrollo. Si citas una opinión distinta, aclara de quién es.

> **Hay fragmentos copiados sin adaptar.** Definición de hardware abierto.
>
> **Por qué está mal:** quedó la frase "en este artículo nos importa solo…", que pertenece a la página consultada. Copiar un texto sin comillas ni cita es plagio, aunque la dirección aparezca al final.
>
> **Cómo mejorarlo:** lee la fuente, ciérrala y explica la idea con tus palabras. Si una frase debe ir literal, ponla entre comillas y cita junto a ella.

> **Los ejemplos no explican nada.** Las dos listas de ejemplos.
>
> **Por qué está mal:** solo aparecen el nombre y una fotografía. No se sabe qué es una RepRap ni por qué cuenta como hardware abierto.
>
> **Cómo mejorarlo:** agrega una línea por ejemplo. RepRap: impresora 3D que puede fabricar parte de sus propias piezas y cuyos planos son públicos. Cajero automático: usa sensores para detectar la tarjeta y los billetes, y actuadores para entregarlos.

### Mejoras opcionales

- Agrega [Arduino](https://www.arduino.cc/) como ejemplo: es el hardware abierto más conocido y el entorno que usa esta materia.
- Escribe las referencias con autor, título, fecha y dirección.

## Conceptos para repasar

- [Hardware abierto](../../Guia%20de%20estudio%20-%20Teoria.md#2-hardware-abierto)
- [Sistemas embebidos](../../Guia%20de%20estudio%20-%20Teoria.md#3-sistemas-embebidos)

[Volver a los trabajos](../README.md)
