# Modelado de una tienda de béisbol

Primera versión de la base de datos de OBL, una tienda que vende artículos de béisbol a personas y a equipos. Es un trabajo en equipo que continúa en la [Unidad 2](../../../Unidad-2/Trabajos/3.%20liga-beisbol-normalizacion/README.md) y termina en el [proyecto integrador](../../../Proyecto-integrador/README.md).

![Diagrama entidad-relación con ARTICLE, CUSTOMER, ORDER, EQUIPMENT, INVENTORY LIST y SALES REPRESENTATIVE](imagenes/01-diagrama-entidad-relacion.webp)

## Objetivo

Construir el modelo paso a paso, desde las reglas de la tienda hasta el diagrama.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Encontrar las entidades | Seis entidades | Cumple |
| Definir atributos obligatorios y opcionales | Marcas `*` y `o` | Cumple parcialmente |
| Elegir identificadores | Marcas `#` y `(#)` | Cumple |
| Listar relaciones con opcionalidad y cardinalidad | Tabla de relaciones | Cumple parcialmente |
| Comprobar las relaciones con una matriz | Matriz de 6 × 6 | Cumple parcialmente |
| Dibujar el diagrama en notación Barker | Diagrama | Cumple parcialmente |

## Cómo funciona

### 1. Reglas del negocio

- Un cliente compra artículos del inventario por medio de pedidos.
- Un cliente puede representar a un equipo. Los equipos reciben descuentos.
- Cada cliente que representa a un equipo tiene un representante de ventas.
- Dos representantes no atienden al mismo cliente.

### 2. Entidades

| Entidad | Identificador | Obligatorios | Opcionales |
|---|---|---|---|
| `CUSTOMER` | `ID Customer`, `(#) Email` | Nombre, dirección, teléfono, saldo | Equipo al que pertenece |
| `EQUIPMENT`, el equipo | `ID Team` | Número de jugadores, cliente registrado | Descuento |
| `ARTICLE` | `ID Article` | Nombre, categoría, precio | Descripción, color, talla |
| `INVENTORY LIST` | `Inventory Number` | Costo por unidad, unidades disponibles | |
| `ORDER` | `ID Order` | Artículos, unidades, precio total | Talla, color, fecha |
| `SALES REPRESENTATIVE` | `ID SR`, `(#) Email` | Nombre, dirección, teléfono, comisión total, tipo de comisión | |

### 3. Relaciones

| Relación | Opcionalidad | Cardinalidad |
|---|---|---|
| Un cliente adquiere artículos | Puede | 1:M |
| Un cliente realiza un pedido | Debe | 1:1 |
| Un cliente pide cualquier artículo del inventario | Puede | 1:M |
| Un equipo pide equipación | Puede | M:M |
| Un cliente de equipo tiene un representante | Debe | 1:M |
| Dos vendedores no atienden al mismo cliente | Debe | 1:1 |

### 4. Matriz

| | ARTICLE | INVENTORY LIST | CUSTOMER | ORDER | EQUIPMENT | SALES REP. |
|---|---|---|---|---|---|---|
| **ARTICLE** | | contain | acquired to | | | |
| **INVENTORY LIST** | contained in | | | | | |
| **CUSTOMER** | acquired by | | | make a | | |
| **ORDER** | | | make by | | make a | |
| **EQUIPMENT** | | | | make by | | assigned to |
| **SALES REP.** | | | | | attended by | |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las entidades y los identificadores son correctos. El diagrama no permite saber qué artículos tiene cada pedido.
**Comprobado con:** lectura de cada relación en los dos sentidos y comparación con las tablas finales del [proyecto integrador](../../../Proyecto-integrador/README.md).

### Lo que está bien

- Encuentra las seis entidades que se mantienen hasta el final.
- Reconoce el correo como identificador secundario.
- La matriz es simétrica: ninguna relación quedó anotada en un solo sentido.
- Crea `EQUIPMENT / ORDER` para resolver la relación de varios a varios.

### Errores y cómo corregirlos

> **El pedido no se une al artículo.**
> **Por qué está mal:** `ORDER` guarda `Purchased Items`, `Item Size` y `Color` como atributos. Un pedido con guantes y calcetines necesita varios valores en cada uno. Además, `ARTICLE` está unido a `CUSTOMER`, así que se sabe quién compró pero no en qué pedido.
> **Cómo mejorarlo:** quitar la relación entre artículo y cliente, y crear una entidad entre pedido y artículo. El cliente se obtiene por el pedido.

> **`EQUIPMENT` significa «equipamiento», no «equipo de personas».**
> **Por qué está mal:** quien lea el diagrama pensará en bates y guantes, que son artículos. El identificador sí se llama `ID Team`.
> **Cómo mejorarlo:** llamarla `TEAM` y agregar el nombre del equipo, que falta.

> **La tabla de relaciones y el diagrama se contradicen.**
> **Por qué está mal:** la tabla dice que un cliente **debe** realizar **un** pedido, 1:1. El diagrama permite varios, y es lo correcto: una tienda espera que el cliente vuelva.
> **Cómo mejorarlo:** corregir la tabla: «un cliente puede realizar uno o varios pedidos; cada pedido debe ser de un cliente».

> **Falta la relación entre cliente y equipo.**
> **Por qué está mal:** solo existe como texto en `Team to wich you belong` y `Register Customer`. Son dos copias del mismo dato y pueden no coincidir.
> **Cómo mejorarlo:** dibujar la relación «un cliente puede representar a un equipo» y quitar esos dos atributos.

> **La fecha del pedido es opcional y el total es obligatorio.**
> **Por qué está mal:** todo pedido tiene fecha. El total, en cambio, se calcula con las cantidades y los precios, y guardarlo puede dejar dos resultados distintos.
> **Cómo mejorarlo:** hacer obligatoria la fecha y quitar `Total Price`.

> **Varios verbos de la matriz están invertidos.**
> **Por qué está mal:** se lee de la fila a la columna. `ARTICLE` *contain* `INVENTORY LIST` dice que el artículo contiene al inventario, y `CUSTOMER` *acquired by* `ARTICLE` que el cliente fue comprado por el artículo.
> **Cómo mejorarlo:** intercambiar esos verbos y leer cada celda en voz alta. En la fila `ORDER`, la relación con `EQUIPMENT` debe decir *made by*.

### Modelo corregido

```mermaid
erDiagram
    CUSTOMER ||--o{ ORDER : "realiza"
    ORDER ||--|{ ORDER_ITEM : "incluye"
    ITEM ||--o{ ORDER_ITEM : "aparece en"
    INVENTORY_LIST ||--o{ ITEM : "contiene"
    TEAM |o--o{ CUSTOMER : "es representado por"
    SALES_REPRESENTATIVE |o--o{ CUSTOMER : "atiende a"
    ORDER_ITEM {
        int order_id PK, FK
        int item_id PK, FK
        int quantity
        decimal unit_price
    }
```

`unit_price` guarda el precio cobrado ese día. No es una copia innecesaria: el precio del artículo puede cambiar después.

### Mejoras opcionales

- Separar la dirección en calle, ciudad y código postal, para buscar por zona.
- Usar un solo idioma y corregir `wich`, `make by` por `made by` y `contain` por `contains`.

## Conceptos para repasar

- [Relaciones y matriz](../../Guia%20de%20estudio%20-%20Teoria.md#9-relaciones)
- [Notaciones](../../Guia%20de%20estudio%20-%20Teoria.md#10-notaciones)
- [Resolver relaciones de varios a varios](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#2-resolver-relaciones-de-varios-a-varios)

[Volver a los trabajos](../README.md)
