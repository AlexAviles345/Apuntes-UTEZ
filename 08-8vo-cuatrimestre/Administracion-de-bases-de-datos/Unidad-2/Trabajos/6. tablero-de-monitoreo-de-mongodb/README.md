# Tableros de MongoDB en Grafana

Dos tableros que muestran el estado de MongoDB con datos de Prometheus.

## Objetivo

Vigilar un servidor MongoDB: cuántos documentos tiene, cuántas consultas recibe, cuánto tarda y cuánto espacio ocupa. El objetivo se deduce de los tableros.

| Requisito | Dónde | Estado |
|---|---|---|
| Publicar métricas con el exportador | Puerto 9216 | Cumple |
| Guardarlas con Prometheus | `prometheus.yml` | Cumple |
| Presentarlas en Grafana | [Tableros](#cómo-funciona) | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    M["MongoDB<br/>27017"] --> E["mongodb_exporter<br/>9216"] --> P["Prometheus<br/>9090"] --> G["Grafana<br/>3000"]
```

**Uso de las colecciones**

![Cuatro paneles: 1 alumno, 8 alertas, latencia de 733282 y 611 consultas](imagenes/tablero-documentos.webp)

**Estado del servidor**

![Siete paneles: 8 conexiones, tamaño de datos, tamaño de índices, 2 colecciones, espacio en disco y capacidad](imagenes/tablero-lecturas.webp)

Consultas del primer tablero:

```text
mongodb_collstats_storageStats_count{collection="alumnos", database="escuela"}
mongodb_collstats_latencyStats_reads_ops{collection="miembros", database="biblioteca"}
mongodb_collstats_latencyStats_reads_latency{collection="miembros", database="biblioteca"}
```

## Ejecución

1. Crea el usuario `exporter` con el rol `clusterMonitor` en la base `admin`.
2. Descarga [mongodb_exporter](https://github.com/percona/mongodb_exporter/releases) e inícialo:

   ```bash
   mongodb_exporter --mongodb.uri="mongodb://exporter:TU_CONTRASENA@localhost:27017/admin" --collect-all
   ```

3. Agrega esto a `prometheus.yml` y reinicia [Prometheus](https://prometheus.io/download/):

   ```yaml
   scrape_configs:
     - job_name: mongo
       static_configs:
         - targets: ["localhost:9216"]
   ```

4. En `http://localhost:9090/targets`, comprueba que diga **UP**.
5. En [Grafana](https://grafana.com/grafana/download), agrega Prometheus como origen y crea los paneles.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** las capturas de la entrega y la documentación de las métricas. Prometheus y Grafana no se instalaron para esta revisión.

### Lo que está bien

- El usuario del exportador solo puede leer métricas.
- Separa el uso de las colecciones del estado del servidor.
- Cada panel muestra también su historial en pequeño.

### Errores y cómo corregirlos

> **La «latencia» no es lo que tarda una consulta.**
> **Por qué está mal:** 733 282 es el tiempo **acumulado** desde que inició el servidor, en microsegundos. Solo puede subir.
> **Cómo mejorarlo:** dividir los dos contadores. Si corresponden a la misma colección, son unos 1 200 microsegundos por consulta:
>
> ```text
> rate(mongodb_collstats_latencyStats_reads_latency[5m]) / rate(mongodb_collstats_latencyStats_reads_ops[5m])
> ```

> **Los números no tienen unidad.**
> **Por qué está mal:** `115976601600` y `479271579648` son bytes, pero nadie los lee así.
> **Cómo mejorarlo:** elegir **Data > bytes (IEC)** en el panel. Se verían como 108 GiB y 446 GiB.

> **El color rojo no significa nada.**
> **Por qué está mal:** Grafana pone en rojo todo lo que pase de 80, su valor inicial. Tener 300 bytes por documento no es un problema.
> **Cómo mejorarlo:** definir los límites de cada panel. Por ejemplo, disco: verde hasta 70 %, amarillo hasta 85 % y rojo después.

### Mejoras opcionales

- Mostrar el disco como porcentaje usado, en un solo panel.
- Crear una alerta cuando `mongodb_up` valga 0.
- Exportar el tablero a JSON y guardarlo con el proyecto.

## Conceptos para repasar

- [Monitoreo de MongoDB](../../Guia%20de%20estudio%20-%20Teoria.md#11-monitoreo)
- [Prometheus y Grafana](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#13-monitoreo-con-prometheus-y-grafana)

[Volver a los trabajos](../README.md)
