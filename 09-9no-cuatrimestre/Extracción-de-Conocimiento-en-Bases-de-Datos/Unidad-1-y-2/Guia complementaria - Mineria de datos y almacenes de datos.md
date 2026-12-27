# Minería de datos y almacenes de datos

De dónde salen los datos que se analizan, dónde se juntan y qué pasos hay entre una tabla de ventas y una decisión.

La limpieza, los tipos de variables y el ETL están en la [guía de teoría](Guia%20de%20estudio%20-%20Teoria.md). Aquí se ve lo que ocurre antes y alrededor. El ejemplo es una cadena de panaderías.

## Tabla de Contenidos

1. [Del dato a la decisión](#1-del-dato-a-la-decisión)
2. [Inteligencia artificial, aprendizaje automático y minería](#2-inteligencia-artificial-aprendizaje-automático-y-minería)
3. [Big data](#3-big-data)
4. [KDD: los pasos para extraer conocimiento](#4-kdd-los-pasos-para-extraer-conocimiento)
5. [Qué se puede buscar en los datos](#5-qué-se-puede-buscar-en-los-datos)
6. [Dos bases para dos trabajos](#6-dos-bases-para-dos-trabajos)
7. [El almacén de datos](#7-el-almacén-de-datos)
8. [Hechos y dimensiones](#8-hechos-y-dimensiones)
9. [Estrella y copo de nieve](#9-estrella-y-copo-de-nieve)
10. [Consultar la estrella](#10-consultar-la-estrella)
11. [Cuando una dimensión cambia](#11-cuando-una-dimensión-cambia)
12. [Glosario](#12-glosario)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Del dato a la decisión

| Nivel | Qué es | En la panadería |
|---|---|---|
| **Dato** | Un valor suelto | 40 |
| **Información** | El dato con contexto | El sábado se vendieron 40 conchas en Centro |
| **Conocimiento** | Un patrón que se repite y se entiende | Los sábados se vende más pan dulce |
| **Sabiduría** | Saber qué hacer con eso | Hornear más los sábados y menos los lunes |

Cada nivel necesita al anterior. Con datos equivocados no hay análisis que ayude: se decide mal, pero con gráficas.

---

## 2. Inteligencia artificial, aprendizaje automático y minería

Se usan como sinónimos y no lo son:

```mermaid
flowchart TD
    IA["Inteligencia artificial<br/>programas que resuelven tareas que parecen requerir inteligencia"]
    IA --> ML["Aprendizaje automático<br/>aprende de ejemplos, sin reglas escritas a mano"]
    ML --> DL["Aprendizaje profundo<br/>usa redes neuronales de muchas capas"]
    MD["Minería de datos<br/>busca patrones útiles en datos guardados"] -. "usa sus técnicas" .-> ML
```

| | Inteligencia artificial | Aprendizaje automático | Minería de datos |
|---|---|---|---|
| Pregunta | ¿Cómo resolver esto? | ¿Cómo aprender de ejemplos? | ¿Qué hay en estos datos que no sabíamos? |
| Ejemplo | Un personaje que juega ajedrez con reglas | Predecir la venta de mañana | Descubrir que quien compra café lleva concha |
| Resultado | Un comportamiento | Un modelo | Un hallazgo que alguien interpreta |

Un programa puede ser inteligencia artificial sin aprender nada. El personaje de ajedrez con reglas fijas es uno.

---

## 3. Big data

Datos que ya no se pueden manejar bien con una sola computadora y las herramientas de siempre. Se describe con cinco palabras:

| V | Pregunta | Ejemplo |
|---|---|---|
| **Volumen** | ¿Cuántos son? | Años de recibos de mil sucursales |
| **Velocidad** | ¿Qué tan rápido llegan? | Pagos cada segundo |
| **Variedad** | ¿De qué tipo son? | Tablas, fotos y comentarios |
| **Veracidad** | ¿Son confiables? | Precios capturados con un cero de más |
| **Valor** | ¿Sirven para algo? | Saber cuánto hornear |

Según su forma:

| Tipo | Cómo es | Ejemplo |
|---|---|---|
| **Estructurado** | Filas y columnas fijas | Una tabla de SQL |
| **Semiestructurado** | Con etiquetas, sin columnas fijas | JSON, XML |
| **No estructurado** | Sin orden definido | Fotos, audio, texto libre |

Un archivo de 50 mil filas no es *big data*. Pandas lo abre en segundos, y usar un grupo de servidores solo agregaría trabajo.

---

## 4. KDD: los pasos para extraer conocimiento

**KDD** significa *descubrimiento de conocimiento en bases de datos*. La minería es solo uno de sus pasos:

```mermaid
flowchart LR
    A["1. Selección"] --> B["2. Limpieza"] --> C["3. Transformación"] --> D["4. Minería"] --> E["5. Interpretación"]
    E -. "no convence: volver" .-> A
```

| Paso | Qué se hace | En la panadería |
|---|---|---|
| **Selección** | Elegir qué datos responden la pregunta | Ventas de un año, sin nómina |
| **Limpieza** | Corregir vacíos, repetidos y errores | Quitar recibos cancelados |
| **Transformación** | Darles la forma que pide el método | Sumar por día, agregar el día de la semana |
| **Minería** | Aplicar el algoritmo | Agrupar sucursales parecidas |
| **Interpretación** | Decidir si el resultado sirve | "Este grupo vende más los domingos" |

La limpieza y la transformación suelen llevarse la mayor parte del tiempo.

**CRISP-DM** es otra forma muy usada en empresas. Agrega dos cosas que KDD no nombra: empezar por **entender el negocio** y terminar **poniendo el resultado en uso**.

---

## 5. Qué se puede buscar en los datos

| Tarea | Pregunta | Dónde se estudia |
|---|---|---|
| **Clasificación** | ¿A qué grupo conocido pertenece? | [Unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) |
| **Regresión** | ¿Cuánto será? | [Unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) |
| **Agrupamiento** | ¿Qué elementos se parecen, sin grupos previos? | [Unidad 4](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) |
| **Asociación** | ¿Qué cosas aparecen juntas? | Abajo |
| **Detección de anomalías** | ¿Qué se sale de lo normal? | Valores atípicos, en la [teoría](Guia%20de%20estudio%20-%20Teoria.md#2-data-cleaning-limpieza-de-datos) |

### Asociación con un ejemplo

De 100 recibos, 40 tienen café, 50 tienen concha y 30 tienen las dos cosas.

| Medida | Cuenta | Lectura |
|---|---|---|
| **Soporte** | 30 ÷ 100 = 0.30 | El 30 % de las compras lleva las dos |
| **Confianza** (café → concha) | 30 ÷ 40 = 0.75 | De quienes llevan café, el 75 % lleva concha |
| **Lift** | 0.75 ÷ 0.50 = 1.5 | Es 1.5 veces lo que se esperaría por casualidad |

Un *lift* de 1 significa que no hay relación, aunque la confianza sea alta.

> **Que ocurran juntas no dice por qué.** Tal vez el café no provoca la compra de la concha: ambas se venden más en la mañana.

---

## 6. Dos bases para dos trabajos

| | Operación (OLTP) | Análisis (OLAP) |
|---|---|---|
| Para qué | Cobrar, registrar, corregir | Comparar y decidir |
| Consultas | Muchas y pequeñas | Pocas y enormes |
| Datos | Los de hoy | Años de historia |
| Diseño | Normalizado, sin repetir | Con repeticiones, fácil de leer |
| Quién la usa | Cajeros, aplicaciones | Analistas, reportes |

Si se analizan cinco años en la misma base donde se cobra, las cajas se ponen lentas. Por eso se separan.

---

## 7. El almacén de datos

Un **almacén de datos** (*data warehouse*) es una base aparte que reúne la historia de toda la empresa, ya limpia y lista para consultar.

```mermaid
flowchart LR
    C["Cajas<br/>MySQL"] --> E["ETL"]
    X["Inventario<br/>Excel"] --> E
    W["Pedidos web<br/>API"] --> E
    E --> D[("Almacén")]
    D --> M1["Ventas"]
    D --> M2["Compras"]
    M1 --> R["Tableros y modelos"]
    M2 --> R
```

Cuatro características:

| Característica | Significa |
|---|---|
| **Por temas** | Se organiza por ventas o compras, no por programa |
| **Integrado** | "Cuernavaca", "CUERNAVACA" y "Cva." quedan iguales |
| **Histórico** | Cada dato tiene fecha |
| **Estable** | Se agrega; casi nunca se corrige o borra |

| Término parecido | Diferencia |
|---|---|
| **Data mart** | Una parte del almacén, para un solo departamento |
| **Data lake** | Guarda todo sin ordenar, tal como llega, por si se necesita después |
| **ELT** | Primero carga y después transforma dentro del almacén, al revés que ETL |

---

## 8. Hechos y dimensiones

| | Tabla de hechos | Tabla de dimensión |
|---|---|---|
| Guarda | Lo que pasó, en números | Cómo describirlo |
| Responde | ¿Cuánto? | ¿Quién, qué, dónde, cuándo? |
| Tamaño | Millones de filas, pocas columnas | Pocas filas, muchas columnas |
| Ejemplo | Cantidad e importe | Producto, sucursal, fecha |

Lo primero que se decide es el **grano**: qué representa **una** fila de hechos. Aquí es "lo vendido de un producto, en una sucursal, en un día". Si se mezclan filas por día con filas por mes, las sumas salen dobles.

¿Por qué una tabla de fechas? Para tener el día de la semana, el mes o si fue festivo sin calcularlo en cada consulta.

---

## 9. Estrella y copo de nieve

**Estrella:** los hechos al centro y cada dimensión en una sola tabla.

```mermaid
erDiagram
    dim_fecha ||--o{ hechos_venta : ""
    dim_producto ||--o{ hechos_venta : ""
    dim_sucursal ||--o{ hechos_venta : ""
    hechos_venta {
        int fecha_id FK
        int producto_id FK
        int sucursal_id FK
        int cantidad
        decimal importe
    }
    dim_fecha {
        int fecha_id PK
        date fecha
        string dia_semana
        int mes
        int anio
    }
    dim_producto {
        int producto_id PK
        string nombre
        string categoria
    }
    dim_sucursal {
        int sucursal_id PK
        string nombre
        string ciudad
    }
```

**Copo de nieve:** las dimensiones se dividen a su vez. La categoría pasa a su propia tabla y la ciudad también.

```mermaid
flowchart LR
    CA["dim_categoria"] --> P["dim_producto"] --> H["hechos_venta"]
    CI["dim_ciudad"] --> S["dim_sucursal"] --> H
    F["dim_fecha"] --> H
```

| | Estrella | Copo de nieve |
|---|---|---|
| Uniones por consulta | Menos | Más |
| Datos repetidos | Sí: "Pan dulce" en cada producto | No |
| Cambiar el nombre de una categoría | Muchas filas | Una fila |
| Conviene | Casi siempre | Dimensiones enormes o que cambian mucho |

Si varias tablas de hechos comparten dimensiones, como ventas y compras con el mismo producto, se llama **constelación**.

---

## 10. Consultar la estrella

```sql
CREATE TABLE dim_producto (
  producto_id INTEGER PRIMARY KEY,
  nombre      VARCHAR(60),
  categoria   VARCHAR(40)
);

CREATE TABLE hechos_venta (
  fecha_id    INTEGER REFERENCES dim_fecha (fecha_id),
  producto_id INTEGER REFERENCES dim_producto (producto_id),
  sucursal_id INTEGER REFERENCES dim_sucursal (sucursal_id),
  cantidad    INTEGER,
  importe     DECIMAL(10, 2),
  PRIMARY KEY (fecha_id, producto_id, sucursal_id)
);
```

¿Cuánto se vendió por categoría y mes?

```sql
SELECT p.categoria, f.mes, SUM(v.importe) AS total
FROM hechos_venta v
JOIN dim_producto p ON p.producto_id = v.producto_id
JOIN dim_fecha    f ON f.fecha_id    = v.fecha_id
WHERE f.anio = 2026
GROUP BY p.categoria, f.mes
ORDER BY f.mes, total DESC;
```

| categoria | mes | total |
|---|---|---|
| Bebida | 1 | 1000 |
| Pan dulce | 1 | 780 |
| Pan salado | 1 | 300 |
| Bebida | 2 | 875 |
| Pan dulce | 2 | 600 |
| Pan salado | 2 | 240 |

Casi todas las preguntas tienen esta forma: sumar hechos, unir dimensiones, filtrar y agrupar. Las maneras de moverse por los datos tienen nombre:

| Operación | Qué hace | Ejemplo |
|---|---|---|
| **Roll-up** | Subir a un resumen | De día a mes |
| **Drill-down** | Bajar al detalle | De mes a día |
| **Slice** | Fijar un valor | Solo Cuernavaca |
| **Dice** | Fijar varios | Cuernavaca, sábados, pan dulce |
| **Pivot** | Girar filas y columnas | Los meses como columnas |

---

## 11. Cuando una dimensión cambia

La sucursal Mercado se muda de Jiutepec a Temixco. ¿Qué pasa con las ventas anteriores?

| Tipo | Qué se hace | Efecto |
|---|---|---|
| **1** | Se reemplaza el valor | Las ventas viejas aparecen en Temixco |
| **2** | Se agrega otra fila con su periodo | Cada venta conserva la ciudad que tenía |
| **3** | Se guarda "actual" y "anterior" | Solo se recuerda el último cambio |

El tipo 2 es el más usado. Por eso las dimensiones tienen un identificador propio: la misma sucursal puede tener dos filas.

---

## 12. Glosario

| Término | Significado |
|---|---|
| **Dimensión** | Tabla que describe un hecho |
| **ETL** | Extraer, transformar y cargar |
| **Grano** | Lo que representa una fila de hechos |
| **Hecho** | Algo que ocurrió y se puede medir |
| **Medida** | Número que se suma o promedia |
| **OLAP** | Consultas para analizar |
| **OLTP** | Registro de operaciones diarias |
| **Patrón** | Algo que se repite y permite anticipar |

---

## 13. Preguntas de repaso

<details>
<summary><strong>"Se vendieron 40". ¿Es dato o información?</strong></summary>

Un dato: falta saber qué, dónde y cuándo.

</details>

<details>
<summary><strong>¿KDD y minería de datos son lo mismo?</strong></summary>

No. La minería es un paso de KDD. Antes hay que elegir, limpiar y transformar; después, interpretar.

</details>

<details>
<summary><strong>¿El precio va en los hechos o en la dimensión producto?</strong></summary>

El importe cobrado va en los hechos, porque es lo que pasó ese día. Si solo está en el producto, al subir el precio cambiarían las ventas de años anteriores.

</details>

<details>
<summary><strong>La confianza de "agua → bolsa" es 0.90, pero el 90 % de todas las compras lleva bolsa. ¿Es un hallazgo?</strong></summary>

No. El <em>lift</em> es 0.90 ÷ 0.90 = 1: comprar agua no cambia nada.

</details>

<details>
<summary><strong>¿Cuándo no hace falta un almacén de datos?</strong></summary>

Cuando hay una sola fuente, pocos datos y las consultas no estorban a la operación. Una copia de la base para reportes puede bastar.

</details>

---

## 14. Para profundizar

- [Guía de CRISP-DM](https://www.ibm.com/docs/es/spss-modeler/saas?topic=dm-crisp-help-overview)
- [Modelado con estrella en Power BI](https://learn.microsoft.com/es-es/power-bi/guidance/star-schema)
- [Técnicas de modelado dimensional](https://www.kimballgroup.com/data-warehouse-business-intelligence-resources/kimball-techniques/dimensional-modeling-techniques/)

---

[Teoría de la unidad](Guia%20de%20estudio%20-%20Teoria.md) · [Unidad 3](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
