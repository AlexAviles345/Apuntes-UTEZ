# Análisis de temperatura y humedad con Python

Lee las lecturas del sensor desde un archivo CSV y las grafica con pandas y Matplotlib. Los datos vienen del trabajo [Sensor DHT11 a MySQL](../7.%20sensor-dht11-a-mysql/README.md).

## Objetivo

| Requisito | Estado |
|---|---|
| Leer el CSV y nombrar las columnas | Cumple con pandas 2; falla con pandas 3 |
| Graficar la temperatura y la humedad | Cumple parcialmente |
| Graficar las dos en una misma figura | Cumple parcialmente |
| Guardar las gráficas como imagen | Cumple |

## Cómo funciona

El cuaderno original está en [cuaderno_original.py](cuaderno_original.py). Cada `# %%` es una celda de Jupyter: bibliotecas, lectura del archivo, gráfica de temperatura, gráfica de humedad y las dos juntas.

Se agregó [analisis.py](analisis.py), una versión corregida que funciona con [datos.csv](datos.csv).

| Medida | Mínimo | Promedio | Máximo |
|---|---:|---:|---:|
| Temperatura (°C) | 31.8 | 33.5 | 35.2 |
| Humedad (%) | 40 | 79.0 | 98 |

Son 105 lecturas de once minutos, de las 12:17 a las 12:27. La temperatura casi no cambia. La humedad salta de 45 a 98 % en pocos minutos, algo que el aire de un salón no hace solo: es lo que se ve al soplar cerca del sensor.

### Gráfica original

![Gráfica original, con los puntos encimados en líneas verticales](imagenes/grafica-original.webp)

### Gráfica corregida

La línea es el promedio de cada minuto y la zona clara va del valor mínimo al máximo.

![Gráfica corregida, con el promedio, el mínimo y el máximo de cada minuto](imagenes/grafica-corregida.webp)

## Ejecución

Necesita [Python](https://www.python.org/downloads/) 3.10 o posterior. En esta carpeta:

```bash
pip install pandas matplotlib
python analisis.py
```

El programa muestra una tabla por minuto y guarda `temperatura-y-humedad.png`.

El cuaderno original busca `Tb_DHT111.csv`, un archivo de clase que no se conserva. Sus columnas eran `id`, `temperatura`, `humedad` y `fecha`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** ejecución del cuaderno original con pandas 2.3 y 3.1, usando las lecturas de `datos.csv` en el formato que esperaba, y de `analisis.py` con las dos versiones.

### Lo que está bien

- Las gráficas tienen título, unidades y cuadrícula.
- Guarda las imágenes con `savefig`, así que se pueden usar en un reporte.
- Separa la temperatura y la humedad en dos ejes, porque tienen escalas distintas.

### Errores y cómo corregirlos

> **Las lecturas de un mismo minuto quedan encimadas.** [cuaderno_original.py](cuaderno_original.py#L36), líneas 36 y 38.
> **Por qué está mal:** la fecha del CSV no tiene segundos: hasta once lecturas comparten la misma hora. La gráfica las pone una sobre otra y aparecen líneas verticales que no existieron.
> **Cómo mejorarlo:** exportar la fecha con segundos desde MySQL:
>
> ```sql
> SELECT DATE_FORMAT(fecha, '%Y-%m-%d %H:%i:%s') AS fecha, temperatura, humedad
> FROM datos;
> ```
>
> Si ya no se tienen los segundos, resumir por minuto, como hace `analisis.py`.

> **La lectura del archivo falla con pandas 3.** [cuaderno_original.py](cuaderno_original.py#L13), línea 13.
> **Por qué está mal:** `parse_dates={"tiempo": [3]}` se retiró de pandas. La versión 3.1 termina con `TypeError: Only booleans and lists are accepted`.
> **Cómo mejorarlo:** leer la columna y convertirla después:
>
> ```python
> df = pd.read_csv("datos.csv")
> df["fecha"] = pd.to_datetime(df["fecha"], format="%d/%m/%Y %H:%M")
> ```
>
> El formato es importante: sin él, `02/01/2025` puede leerse como 1 de febrero.

> **Los colores de la temperatura muestran la humedad.** [cuaderno_original.py](cuaderno_original.py#L101), línea 101.
> **Por qué está mal:** se crean `colors1` y `colors2`, pero las dos gráficas usan `colors`, que se quedó con la humedad de la celda anterior. Un punto rojo en temperatura no significa más calor.
> **Cómo mejorarlo:** usar `c=colors1` en la primera gráfica y `c=colors2` en la segunda. Como la altura ya indica el valor, también se puede usar un solo color.

> **El rango de fechas está escrito a mano.** [cuaderno_original.py](cuaderno_original.py#L25-L27), líneas 25 a 27, y sus copias.
> **Por qué está mal:** con lecturas de otro día la gráfica sale vacía, porque los puntos quedan fuera del rango.
> **Cómo mejorarlo:** quitar `set_xlim` para que Matplotlib use las fechas de los datos, o calcularlo con `df.index.min()` y `df.index.max()`.

### Mejoras opcionales

- El eje de temperatura va de 20 a 50 y los datos ocupan menos de cuatro grados. Con un rango menor se ven mejor los cambios.
- `legend(title=...)` crea un recuadro vacío, porque las líneas no tienen `label`. Para el título basta con `set_title`.
- `Prueba_plot.png` y `HUMEDAD.png` son la misma gráfica; sobra guardar la primera.
- `datetime` y `seaborn` se importan, pero no se usan.

### Configuración modificada

- Se quitó un nombre propio del título y del archivo de la última gráfica.
- Las celdas se pasaron a un archivo `.py`. Se agregaron `analisis.py` y las lecturas de `datos.csv`.

## Conceptos para repasar

- Leer CSV con pandas
- Agrupar datos con `groupby`
- Formato de fechas
- Elegir los ejes de una gráfica

[Volver a los trabajos](../README.md)
