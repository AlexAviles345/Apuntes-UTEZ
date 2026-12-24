# Normalización de una tienda de béisbol

Segunda etapa de la base de datos de OBL, una tienda de artículos de béisbol. Es un trabajo en equipo que parte del [primer diagrama](../../../Unidad-1/Trabajos/4.%20liga-beisbol-modelado/README.md), resuelve sus relaciones, agrega historial, lo normaliza y lo convierte en tablas.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Resolver relaciones de varios a varios | `DETAILS ORDER` | Cumple |
| Identificar supertipos y subtipos | `ITEM`, con ropa, equipamiento y otros | Cumple parcialmente |
| Dar seguimiento a los cambios | `ASSIGNED REPRESENTATIVE` y `HISTORY INVENTORY LIST` | Cumple parcialmente |
| Normalizar hasta 3FN | Diagrama final | Cumple parcialmente |
| Convertir el modelo en tablas | Once tablas con `pk`, `uk` y `fk` | Cumple parcialmente |

## Cómo funciona

### 1. Relaciones

`DETAILS ORDER` separa la relación de varios a varios entre pedidos y artículos. Con esto se corrige el problema principal del primer diagrama.

![Diagrama con CUSTOMER, TEAM, SALES REPRESENTATIVE, ORDER, DETAILS ORDER, ITEM e INVENTORY LIST](imagenes/01-relaciones.webp)

La raya roja marca una relación que identifica, y la línea punteada, una opcional.

### 2. Seguimiento de cambios

Dos entidades nuevas guardan la historia: qué representante atendió a cada cliente y en qué fechas, y qué cambió en el inventario.

![Diagrama con las entidades ASSIGNED REPRESENTATIVE y HISTORY INVENTORY LIST agregadas](imagenes/02-seguimiento.webp)

### 3. Formas normales

Los datos de contacto pasan a `CUSTOMER INFORMATION` y `REPRESENTATIVE INFORMATION`, porque una persona puede tener varios. Los artículos comprados pasan de `ORDER` a `DETAILS ORDER`.

![Diagrama en tercera forma normal con las tablas de contacto separadas](imagenes/03-tercera-forma-normal.webp)

### 4. Tablas

![Tablas de clientes, equipos, representantes y pedidos con sus claves](imagenes/04-tablas-clientes.webp)

![Tablas de pedidos, detalle, artículos e inventario con sus claves](imagenes/05-tablas-pedidos.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La estructura general es buena y se acerca a la versión final. En el paso a tablas se perdieron datos y quedaron claves mal elegidas.
**Comprobado con:** lectura de cada tabla y comparación con el script del [proyecto integrador](../../../Proyecto-integrador/README.md).

### Lo que está bien

- Resuelve pedido y artículo con una entidad de intersección.
- Distingue qué datos necesitan historia.
- Documenta tipo de clave, opcionalidad y columna antes de escribir el SQL.
- Convierte los nombres a plural y sin espacios.

### Errores y cómo corregirlos

> **El cliente se quedó sin nombre.**
> **Por qué está mal:** al separar los datos de contacto, `Name` no quedó ni en `CUSTOMER` ni en `CUSTOMER INFORMATION`, y tampoco está en las tablas.
> **Cómo mejorarlo:** dejarlo en `CUSTOMERS`. Es un solo valor y depende del cliente. Al dividir una tabla, conviene revisar que cada atributo original aparezca en alguna de las nuevas.

> **`DETAILS ORDERS` usa la fecha como clave primaria.**
> **Por qué está mal:** dos artículos del mismo pedido tienen la misma fecha, y dos pedidos del mismo día también. La segunda fila se rechazaría. Pasa lo mismo con `date` en el historial de inventario.
> **Cómo mejorarlo:** en el detalle, la clave es (`order_id`, `item_id`). En el historial, (`inventory_list_id`, `date`).

> **`ORDERS` conserva color y precio.**
> **Por qué está mal:** el color es del artículo, y un pedido puede llevar varios. `items_purchased`, en el detalle, tampoco hace falta: `item_id` ya lo dice.
> **Cómo mejorarlo:** quitar las tres columnas y agregar `unit_price` al detalle, con el precio cobrado ese día.

> **El equipo está dos veces en `CUSTOMERS`.**
> **Por qué está mal:** `team_belong` es opcional y `team_id` obligatorio, y guardan lo mismo. Con `team_id` obligatorio, un cliente sin equipo no se puede registrar.
> **Cómo mejorarlo:** dejar solo `team_id`, opcional.

> **La fecha final es obligatoria.** `final_date` en `ASSIGNED REPRESENTATIVES`.
> **Por qué está mal:** el representante actual todavía no tiene fecha de término, así que no se podría guardar.
> **Cómo mejorarlo:** hacerla opcional. Vacía significa «asignación vigente».

> **Dos tablas tienen una clave copiada de otra.**
> **Por qué está mal:** `SALES REPRESENTATIVES` e `INVENTORY LISTS` usan `id_asignament` como clave. En el diagrama es `Id`.
> **Cómo mejorarlo:** llamarla `id` en ambas. En la segunda hoja, además, la línea de `ORDERS` sale de `customer_id` y debe salir de `id`.

> **Los subtipos no tienen atributos propios.**
> **Por qué está mal:** ropa, equipamiento y otros no guardan nada distinto, y `Category` ya da esa información.
> **Cómo mejorarlo:** quitar los subtipos, o darles sus atributos: talla para la ropa y material para el equipamiento.

### Tablas corregidas

```mermaid
erDiagram
    TEAMS |o--o{ CUSTOMERS : "es representado por"
    CUSTOMERS ||--o{ CUSTOMER_CONTACTS : "tiene"
    CUSTOMERS ||--o{ ASSIGNED_REPRESENTATIVES : "recibe"
    SALES_REPRESENTATIVES ||--o{ ASSIGNED_REPRESENTATIVES : "se asigna en"
    CUSTOMERS ||--o{ ORDERS : "realiza"
    ORDERS ||--|{ ORDER_DETAILS : "incluye"
    ITEMS ||--o{ ORDER_DETAILS : "aparece en"
    INVENTORY_LISTS ||--o{ ITEMS : "contiene"
    INVENTORY_LISTS ||--o{ INVENTORY_HISTORY : "registra"
    CUSTOMERS {
        int id PK
        string name
        decimal current_balance
        int team_id FK "opcional"
    }
    ASSIGNED_REPRESENTATIVES {
        int id PK
        int customer_id FK
        int representative_id FK
        date start_date
        date end_date "opcional"
    }
    ORDER_DETAILS {
        int order_id PK, FK
        int item_id PK, FK
        int quantity
        decimal unit_price
    }
    INVENTORY_HISTORY {
        int inventory_list_id PK, FK
        date changed_at PK
        string description
    }
```

### Mejoras opcionales

- Guardar también el historial de precios de los artículos. La versión final lo agrega con `price_history`.
- Mostrar qué dependencia rompe cada forma normal. El diagrama cambia, pero no se explica por qué.
- Usar la raya de identificación solo donde la clave la necesita. `ORDER` ya tiene su propio `Id`.
- Corregir `asignament`, `star_date` e `historys`.

## Conceptos para repasar

- [Datos que cambian con el tiempo](../../Guia%20de%20estudio%20-%20Teoria.md#5-datos-que-cambian-con-el-tiempo)
- [Del modelo lógico al físico](../../Guia%20de%20estudio%20-%20Teoria.md#11-del-modelo-lógico-al-físico)
- [Convertir relaciones en claves foráneas](../../Guia%20de%20estudio%20-%20Teoria.md#12-convertir-relaciones-en-claves-foráneas)

[Volver a los trabajos](../README.md)
