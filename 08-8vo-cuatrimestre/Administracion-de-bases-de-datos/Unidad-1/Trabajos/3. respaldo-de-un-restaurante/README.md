# Estrategia de respaldo para un restaurante

Clasifica los datos de un restaurante, decide cada cuánto respaldarlos y prueba las copias con cambios simulados.

## Objetivo

Definir una estrategia para el restaurante «Delicias Gourmet», que recibe unos 30 pedidos al día, cambia su menú cada semana y casi nunca modifica su configuración.

| Requisito | Dónde | Estado |
|---|---|---|
| Clasificar los datos | [Clasificación](#clasificación) | Cumple parcialmente |
| Explicar el efecto de perder cada tipo | Preguntas | Cumple |
| Proponer la frecuencia y justificarla | [Estrategia](#estrategia-corregida) | Cumple parcialmente |
| Copia completa, incremental y diferencial | `mysqldump` y `mysqlbinlog` | Cumple parcialmente |

## Cómo funciona

### Clasificación

La entrega clasificó columna por columna. Esta es la misma información, agrupada por tabla:

| Tabla | Cambia | Si se pierde | Clase |
|---|---|---|---|
| `ordenes`, `detalle_orden` | Unas 30 veces al día | No se sabe qué cobrar ni qué se vendió | Crítica |
| `reservas` | Todos los días | Llegan clientes sin mesa | Crítica |
| `clientes` | Al registrar a alguien | Se pierden datos que solo tiene el cliente | Crítica, aunque cambie poco |
| `menu`, `platos` | Cada semana | Se puede volver a capturar | Semicrítica |
| `mesas` | Casi nunca | Se captura en minutos | Estática |
| `alertas` | Según los eventos | Bajo | Estática |

### Estrategia corregida

| Copia | Cuándo | Se conserva |
|---|---|---|
| Completa de toda la base | Diario, al cerrar | 14 días |
| Incremental | Cada hora mientras está abierto | 2 días |
| Completa mensual, fuera del local | Primer día del mes | 12 meses |

Con esto se pierde como máximo una hora de pedidos.

## Ejecución

```bash
mysql -u root -p --default-character-set=utf8mb4 < restaurante.sql
```

El archivo crea ocho tablas, un disparador, un evento y un procedimiento.

### Configuración modificada

Se quitaron las instrucciones automáticas que escribe `mysqldump`, para que el archivo se pueda leer. La estructura y los registros son los mismos.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** MySQL 8.0.36; se cargó la base y se compararon dos copias completas.

### Lo que está bien

- Distingue entre **qué tan importante** es un dato y **qué tanto cambia**.
- Borra primero el detalle y después la orden, para respetar la llave foránea.
- Revisa en el registro binario qué quedó en cada copia.

### Errores y cómo corregirlos

> **La clasificación se contradice.**
> **Por qué está mal:** varias columnas aparecen como «estático y crítico» a la vez. Además, el total de una orden quedó como estático, cuando es de lo más importante y cambia todo el día. Tampoco se puede respaldar una columna sola.
> **Cómo mejorarlo:** clasificar por tabla, como en la [clasificación](#clasificación) de arriba.

> **Los datos «estáticos» se respaldan una vez al mes.**
> **Por qué está mal:** ahí estaban las órdenes y las reservas. Con una copia mensual se pueden perder unos 900 pedidos.
> **Cómo mejorarlo:** hacer la completa de **toda** la base cada día. Es pequeña y así todo corresponde al mismo momento.

> **La copia completa no incluye el evento ni el procedimiento.**
> **Por qué está mal:** `mysqldump restaurante` guarda el disparador, pero no `limpiar_reservas_antiguas` ni `registrar_reserva`. Al restaurar, el programa fallaría al registrar una reserva.
> **Cómo mejorarlo:** agregar `--routines --events`.

> **Se intentó restaurar una copia diferencial sobre la base ya modificada.**
> **Por qué está mal:** esos cambios ya estaban aplicados.
> **Cómo mejorarlo:** borrar la base, restaurar la completa y después la diferencial.

### Mejoras opcionales

- El disparador recalcula el total solo al insertar. Si se cambia o se borra un detalle, el total queda mal.
- `menu` y `platos` guardan lo mismo con precios distintos. Conviene dejar una sola tabla.
- `mesas` tiene `numero_mesa` y `numero`. Una de las dos sobra.

## Conceptos para repasar

- [RPO y RTO](../../Guia%20de%20estudio%20-%20Teoria.md#3-cada-cuánto-respaldar-rpo-y-rto)
- [Dónde guardar las copias](../../Guia%20de%20estudio%20-%20Teoria.md#4-dónde-guardar-las-copias)

[Volver a los trabajos](../README.md)
