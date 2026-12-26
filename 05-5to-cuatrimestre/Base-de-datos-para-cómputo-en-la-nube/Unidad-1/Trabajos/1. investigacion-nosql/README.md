# Investigación: bases NoSQL

Investigación individual sobre las bases de datos no relacionales, las orientadas a objetos y las orientadas a documentos.

## Objetivo

| Requisito | Estado |
|---|---|
| Definir los tres conceptos | Cumple |
| Explicar en qué se diferencian | Cumple parcialmente |
| Dar dos gestores de cada tipo | Cumple parcialmente |
| Incluir las fuentes | Cumple |

## Qué es cada una

| Concepto | En qué consiste |
|---|---|
| **No relacional** | Cualquier base que no organiza la información en tablas de filas y columnas |
| **Orientada a objetos** | Guarda los objetos de un lenguaje como Java o C++, con su clase y sus relaciones |
| **Orientada a documentos** | Guarda registros independientes, parecidos a JSON, que pueden tener campos distintos |

La primera es la categoría general. Las otras dos entran en ella porque no usan tablas.

## En qué se diferencian

| | Objetos | Documentos |
|---|---|---|
| Estructura | Fija: la define la clase | Flexible |
| Formato | El del lenguaje de programación | JSON, BSON o XML |
| Relaciones | Referencias entre objetos | Datos anidados o referencias |
| Uso común | Programas de escritorio o de ingeniería | Aplicaciones web y móviles |

## Gestores

| Tipo | Gestor | Para qué se usa |
|---|---|---|
| Columnas | Cassandra | Mucha escritura, repartida entre varios equipos |
| Clave-valor y documentos | DynamoDB | Servicio administrado de AWS con respuesta rápida |
| Objetos | ObjectDB | Guardar objetos de Java |
| Objetos | ObjectStore | Guardar objetos de C++ y Java |
| Documentos | CouchDB | Se consulta por HTTP |
| Documentos | RavenDB | Transacciones, muy usado con .NET |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son claras y tienen fuentes. Hay una confusión entre dos gestores y faltan los cuatro tipos de NoSQL.
**Comprobado con:** comparación con la documentación de cada gestor.

### Lo que está bien

- Da más de una definición y las compara.
- Explica que las tres categorías no están separadas: una contiene a las otras.

### Errores y cómo corregirlos

> **Confunde Couchbase con CouchDB.**
> **Por qué está mal:** el título dice Couchbase, pero el texto describe CouchDB. Son dos productos distintos.
> **Cómo mejorarlo:** elegir uno. CouchDB se consulta por HTTP; Couchbase tiene un lenguaje parecido a SQL.

> **Dice que las orientadas a documentos son más simples porque sus archivos lo son.**
> **Por qué está mal:** un documento puede tener objetos y arreglos en varios niveles. Lo que cambia es que no exige una estructura fija.
> **Cómo mejorarlo:** comparar la **flexibilidad**, no la complejidad.

> **Dos gestores están mal escritos.**
> **Por qué está mal:** aparecen como «Casandra» y «DynamoB». Con esos nombres no se encuentra la documentación.
> **Cómo mejorarlo:** `Cassandra` y `DynamoDB`.

### Mejoras opcionales

- Agregar los tipos clave-valor, columnas y grafos. Están en [Los cuatro tipos de bases NoSQL](../../Guia%20de%20estudio%20-%20Teoria.md#3-los-cuatro-tipos-de-bases-nosql).
- Incluir MongoDB, que es el gestor que usa la materia.
- Poner un ejemplo del mismo dato en tabla, objeto y documento.

## Conceptos para repasar

- [Los cuatro tipos de bases NoSQL](../../Guia%20de%20estudio%20-%20Teoria.md#3-los-cuatro-tipos-de-bases-nosql)
- [Bases de datos orientadas a objetos](../../Guia%20de%20estudio%20-%20Teoria.md#4-bases-de-datos-orientadas-a-objetos)

[Volver a los trabajos](../README.md)
