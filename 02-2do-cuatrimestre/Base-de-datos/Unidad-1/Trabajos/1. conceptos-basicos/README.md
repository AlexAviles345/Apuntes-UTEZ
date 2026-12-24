# Conceptos básicos

Investigación individual con las definiciones que se usan durante toda la materia.

## Objetivo

El objetivo se deduce del contenido: definir los términos básicos y los modelos de datos.

| Requisito | Estado |
|---|---|
| Dato, metadato e información | Cumple |
| Modelo relacional, jerárquico, orientado a objetos y de red | Cumple parcialmente |
| Sistema, sistema de información y base de datos | Cumple |
| Fuentes consultadas | Cumple |

## Definiciones

| Concepto | Definición del trabajo |
|---|---|
| **Dato** | Representación simbólica de un atributo o una variable. Describe hechos, sucesos y entidades |
| **Metadatos** | «Datos que hablan acerca de los datos»: describen el contenido de un archivo o de una información |
| **Información** | Conjunto organizado de datos procesados que cambia lo que sabe quien lo recibe |
| **Modelo relacional** | Se basa en la lógica de predicados y la teoría de conjuntos. Los datos se guardan en tablas, llamadas relaciones |
| **Modelo jerárquico** | Organiza los registros en forma de árbol, con una raíz |
| **Modelo orientado a objetos** | Reúne en un solo objeto un registro y todos sus atributos |
| **Modelo de red** | Registros enlazados entre sí. A diferencia del jerárquico, permite varios nodos padre |
| **Sistema** | Conjunto ordenado de componentes relacionados, con estructura, composición y entorno |
| **Sistema de información** | Mecanismos que administran datos para recuperarlos y procesarlos con facilidad |
| **Base de datos** | Datos organizados de modo que se obtengan con rapidez distintos tipos de información |

**Un mismo ejemplo para distinguir los tres primeros.** `38.5` es un dato. «Temperatura en °C» es su metadato. «El paciente tiene fiebre» es información.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones generales son correctas. Tres frases sobre los modelos confunden registro, campo y tupla.
**Comprobado con:** comparación de cada definición con la [teoría de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md#3-modelos-de-base-de-datos).

### Lo que está bien

- Cada concepto se define con palabras claras y sin copiar párrafos largos.
- Señala la diferencia que importa entre el modelo jerárquico y el de red: el número de padres.
- Cada definición tiene su fuente.

### Errores y cómo corregirlos

> **En el modelo de red compara el registro con un campo.**
> **Por qué está mal:** dice que los registros «son similares a los campos» de una base relacional y que cada uno contiene un solo valor. Un registro equivale a una **fila** y tiene varios campos. Es cada campo el que guarda un solo valor.
> **Cómo mejorarlo:** «un registro es un conjunto de campos, y cada campo contiene un solo valor».

> **Dice que las relaciones son «conjuntos de datos llamados tuplas».**
> **Por qué está mal:** la relación es la tabla completa y la tupla es una de sus filas. Tal como está escrito, parecen lo mismo.
> **Cómo mejorarlo:** «una relación es un conjunto de tuplas; cada tupla es una fila».

> **En el modelo jerárquico, «cada registro tiene un único elemento o raíz».**
> **Por qué está mal:** la raíz es una sola para todo el árbol, no una por registro. Lo que cada registro tiene es un único padre.
> **Cómo mejorarlo:** «el árbol tiene una raíz y cada registro, excepto la raíz, tiene un solo padre».

### Mejoras opcionales

- Agregar un ejemplo por concepto. La diferencia entre dato e información se entiende mejor así.
- Incluir el SGBD, que falta y suele confundirse con la base de datos.
- Mencionar a las personas y los procesos en el sistema de información, no solo los mecanismos.

## Conceptos para repasar

- [Datos, información y bases de datos](../../Guia%20de%20estudio%20-%20Teoria.md#1-datos-información-y-bases-de-datos)
- [Sistema de información y SGBD](../../Guia%20de%20estudio%20-%20Teoria.md#2-sistema-de-información-y-sgbd)
- [Reglas del modelo relacional](../../Guia%20de%20estudio%20-%20Teoria.md#4-reglas-del-modelo-relacional)

## Fuentes consultadas

[Dato](https://es.wikipedia.org/wiki/Dato) · [Metadatos](https://www.docunecta.com/blog/que-son-los-metadatos) · [Información](https://es.wikipedia.org/wiki/Informaci%C3%B3n) · [Modelo relacional](https://bookdown.org/paranedagarcia/database/el-modelo-relacional.html) · [Bases orientadas a objetos](https://www.ionos.mx/digitalguide/hosting/cuestiones-tecnicas/base-de-datos-orientada-a-objetos/) · [Bases de datos de red](https://ayudaleyprotecciondatos.es/bases-de-datos/red/) · [Sistema](https://concepto.de/sistema/) · [Sistema de información](https://concepto.de/sistema-de-informacion/) · [Modelos de base de datos](https://www.lucidchart.com/pages/es/que-es-un-modelo-de-base-de-datos)

[Volver a los trabajos](../README.md)
