# Proyecto integrador: tienda de béisbol OBL

Base de datos completa de OBL, una tienda de artículos de béisbol. Es un trabajo en equipo que cierra lo que empezó como [diagrama en la Unidad 1](../Unidad-1/Trabajos/4.%20liga-beisbol-modelado/README.md) y se [normalizó en la Unidad 2](../Unidad-2/Trabajos/3.%20liga-beisbol-normalizacion/README.md).

## Objetivo

A partir de un esquema y unos datos iniciales, modificar las tablas, cambiar registros y responder 34 consultas.

| Etapa | Qué pide | Estado |
|---|---|---|
| Preguntas sobre el esquema | Siete preguntas de tablas, restricciones y rangos | Cumple |
| Cambios de estructura | Valor por defecto, `CHECK`, agregar y quitar una columna | Cumple |
| Cambios de datos, a) a n) | Insertar, actualizar y borrar | Cumple parcialmente |
| Consultas, a) a hh) | De un `SELECT` simple a varios `JOIN` | Cumple parcialmente |

## Cómo funciona

```mermaid
erDiagram
    TEAMS |o--o{ CUSTOMERS : "es representado por"
    SALES_REPRESENTATIVES |o--o{ CUSTOMERS : "atiende"
    SALES_REPRESENTATIVES ||--o{ SALES_REPRESENTATIVES : "supervisa"
    SALES_REPRESENTATIVES ||--o| SALES_REP_ADDRESSES : "vive en"
    CUSTOMERS ||--o{ CUSTOMERS_ADDRESSES : "tiene"
    CUSTOMERS ||--o{ ORDERS : "realiza"
    ORDERS ||--o{ ORDERED_ITEMS : "incluye"
    ITEMS ||--o{ ORDERED_ITEMS : "aparece en"
    INVENTORY_LIST ||--o{ ITEMS : "contiene"
    ITEMS ||--o{ PRICE_HISTORY : "cambia de precio en"
    CUSTOMERS {
        varchar2 ctr_number PK
        varchar2 email UK
        number current_balance
        varchar2 loyalty_card_number UK "opcional"
        varchar2 sre_id FK "opcional"
        varchar2 tem_id FK "opcional"
    }
    ORDERED_ITEMS {
        varchar2 itm_number PK, FK
        varchar2 odr_id PK, FK
        number quantity_ordered
        number quantity_shipped
    }
    PRICE_HISTORY {
        varchar2 itm_number PK, FK
        date start_date PK
        date start_time PK
        number price
        date end_date "opcional"
        date end_time "opcional"
    }
```

| Archivo | Contenido |
|---|---|
| [proyecto-obl.sql](proyecto-obl.sql) | Tablas, datos iniciales, cambios y consultas |
| [comprobacion-number.sql](comprobacion-number.sql) | Prueba qué valores acepta `NUMBER(2)` y `NUMBER(3,2)` |

El esquema también tiene un disparador, `fkntm_orders`, que impide pasar un pedido de un cliente a otro.

### 1. Preguntas sobre el esquema

| Pregunta | Respuesta |
|---|---|
| ¿Cuántas tablas se crean? | 10 |
| ¿Cuántas columnas tiene `price_history`? | 6 |
| ¿Qué obliga a que `category` tenga un valor? | `NOT NULL` |
| ¿Cómo se llama la clave foránea entre clientes y sus direcciones? | `customer_address_customer_fk` |
| ¿Qué rango acepta `commission_rate`, `NUMBER(2)`? | De −99 a 99 |
| ¿Qué rango acepta `price`, `NUMBER(7,2)`? | De −99 999.99 a 99 999.99 |
| ¿Qué columnas forman la clave primaria de `price_history`? | `itm_number`, `start_date` y `start_time` |

En `NUMBER(7,2)`, el 7 es el total de dígitos y el 2, los decimales. Quedan cinco para la parte entera.

### 2. Una restricción que protege el saldo

El equipo agregó `CHECK (current_balance >= 0)`. En el paso e), insertar un cliente con saldo −5 falla a propósito:

![Error ORA-02290 por violar la restricción check_current_balance](imagenes/01-restriccion-check.webp)

El paso f) lo inserta con saldo 50 y se acepta.

### 3. Historial de precios

Los pasos i) y j) cierran el precio anterior del bate y registran el nuevo. Las dos últimas filas muestran el cambio de 149 a 99.99:

![Historial de precios con el precio anterior cerrado y el nuevo vigente](imagenes/02-historial-precios.webp)

`TRUNC(SYSDATE)` guarda la fecha sin hora. Así se corrige el error de la [entrega anterior](../Unidad-3/Trabajos/3.%20liga-beisbol-ddl-dml/README.md), que guardaba el año 24.

### 4. Consultas

| Incisos | Qué se practica |
|---|---|
| a) a f) | Todas las columnas o solo algunas |
| g) a i) | Cálculos y alias |
| j) a m) | `WHERE` con igualdad, comparación, fecha y `BETWEEN` |
| n) y o) | Varias condiciones con `OR` y `AND` |
| p) y q) | Texto con `LIKE` |
| r) y s) | `IS NULL` e `IS NOT NULL` |
| t) a v) | Direcciones por zona y ciudad |
| w) y x) | `ORDER BY` |
| y) y z) | `NATURAL JOIN` |
| aa) a ee) | `INNER JOIN` de dos y tres tablas |
| ff) | Una tabla unida consigo misma |
| gg) | `RIGHT OUTER JOIN` |
| hh) | Producto cartesiano con `CROSS JOIN` |

El inciso gg) conserva los equipos sin cliente. Jets aparece con las columnas del cliente vacías:

![Equipos con los datos de su cliente; Jets no tiene cliente](imagenes/05-equipos-sin-clientes.webp)

## Ejecución

En Oracle, con la sesión en español. El script tiene meses como `Ene` y `Abr`, y dos consultas comparan fechas escritas como texto:

```sql
ALTER SESSION SET NLS_DATE_FORMAT = 'DD/MON/YYYY' NLS_DATE_LANGUAGE = 'SPANISH';
```

Después ejecuta `proyecto-obl.sql`. Dos errores son normales:

- **ORA-00942** en los `DROP TABLE`, solo la primera vez.
- **ORA-02290** en el paso e), que se provoca a propósito.

> `comprobacion-number.sql` borra la tabla `price_history` y la vuelve a crear con otras columnas. Ejecútalo en otro esquema.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los cambios de estructura y casi todas las consultas son correctos. El precio en una fecha no encuentra nada y los nombres de los representantes salen pegados.
**Comprobado con:** revisión de los resultados obtenidos en Oracle y ejecución del script y de cada corrección en H2 en modo Oracle.

### Lo que está bien

- Prueba los rangos de `NUMBER` con un script, en lugar de responder de memoria.
- Actualiza solo el precio vigente con `end_date IS NULL`.
- Borra una dirección por su clave, sin tocar las otras del mismo cliente.
- Usa alias para distinguir las columnas del cliente y del representante.
- Responde las 34 consultas, cada una con su inciso.

### Errores y cómo corregirlos

> **La consulta del precio en una fecha no devuelve nada.** [proyecto-obl.sql](proyecto-obl.sql), líneas 535 y 536.
> **Por qué está mal:** busca un precio que haya **empezado** el 12 de diciembre de 2016. El que estaba vigente ese día empezó el 25 de noviembre.
> **Cómo mejorarlo:** buscar el periodo que contiene la fecha. Devuelve 14.99.
>
> ```sql
> SELECT i.name, p.price
> FROM items i INNER JOIN price_history p ON i.itm_number = p.itm_number
> WHERE p.itm_number = 'im01101045'
>   AND p.start_date <= DATE '2016-12-12'
>   AND (p.end_date IS NULL OR p.end_date >= DATE '2016-12-12');
> ```

![Consulta sin resultados porque compara la fecha de inicio](imagenes/03-precio-sin-resultado.webp)

> **El nombre y el apellido salen pegados.** [proyecto-obl.sql](proyecto-obl.sql), línea 540.
> **Por qué está mal:** `CONCAT` une los dos textos sin espacio: `CharlesRaymond`.
> **Cómo mejorarlo:** usar `||`, que permite unir más de dos partes. Las comillas dobles conservan las mayúsculas del alias.
>
> ```sql
> SELECT s.first_name || ' ' || s.last_name AS "Rep",
>        r.first_name || ' ' || r.last_name AS "Supervisor"
> FROM sales_representatives s
> INNER JOIN sales_representatives r ON s.supervisor_id = r.id;
> ```

![Representantes y supervisores con el nombre y el apellido pegados](imagenes/04-supervisores.webp)

> **La tarjeta de lealtad se guardó con otra letra.** [proyecto-obl.sql](proyecto-obl.sql), líneas 359 y 364.
> **Por qué está mal:** se escribió `Ic4587`, con i mayúscula, y es `lc4587`, con ele minúscula. Se ven casi iguales, pero buscar la tarjeta correcta no encuentra al cliente.
> **Cómo mejorarlo:** corregirla y exigir el formato con `CHECK (loyalty_card_number LIKE 'lc%')`.

> **Falta el nombre del equipo en el inciso dd).** [proyecto-obl.sql](proyecto-obl.sql), línea 529.
> **Por qué está mal:** se pide la consulta anterior filtrada por un cliente. Muestra `c.tem_id`, la clave, aunque sí une la tabla `teams`.
> **Cómo mejorarlo:** cambiar `c.tem_id` por `t.name AS name_team`.

> **El celular se guarda como número.** [proyecto-obl.sql](proyecto-obl.sql), línea 180.
> **Por qué está mal:** un número pierde los ceros iniciales. `07715246890` se guarda como `7715246890`.
> **Cómo mejorarlo:** usar texto, como ya hace `phone_number`.
>
> ```sql
> ALTER TABLE customers ADD mobile_phone_number VARCHAR2(11);
> ```

> **La fecha del inciso l) depende de la sesión.** [proyecto-obl.sql](proyecto-obl.sql), línea 448.
> **Por qué está mal:** `'28/May/2019'` es texto. Con otro formato de fecha, da error o compara otro día.
> **Cómo mejorarlo:** `WHERE odr_date < DATE '2019-05-28'`.

### Mejoras opcionales

- Evitar que la tarjeta de regalo deje un saldo negativo en h): `GREATEST(current_balance - 5, 0)`.
- Escribir n) y o) con `IN (50, 100, 150, 200)` y `NOT IN`.
- Hacer opcional `supervisor_id`. Al ser obligatorio, `sr01`, que no tiene jefe, aparece como su propio supervisor.
- Guardar fecha y hora en una sola columna. En Oracle, `DATE` ya incluye las dos. Tenerlas separadas permitió que el primer precio empezara en 2017 según `start_date` y en 2016 según `start_time`, línea 224.
- Cambiar `NATURAL JOIN` por `JOIN … ON`, con la columna escrita. El primero une por todas las columnas con el mismo nombre, y agregar una columna podría cambiar el resultado sin avisar.
- Terminar con `COMMIT`.

El inciso m) devuelve cero filas y es correcto: ningún costo está entre 3000 y 15 000. El más alto es 97.46.

## Conceptos para repasar

- [Tipos de dato en Oracle](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#2-tipos-de-dato-en-oracle)
- [Fechas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#5-fechas)
- [JOIN](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#10-join)

[Volver a la materia](../README.md)
