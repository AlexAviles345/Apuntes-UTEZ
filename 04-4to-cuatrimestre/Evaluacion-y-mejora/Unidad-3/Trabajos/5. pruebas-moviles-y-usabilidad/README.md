# Pruebas móviles y de usabilidad

Dos evaluaciones: once casos para una [aplicación que convierte divisas](../../../../Diseno-de-apps/Unidad-1/Trabajos/5.%20conversor-de-divisas/README.md) y la revisión de usabilidad del sitio web de la universidad.

## Objetivo

Objetivo inferido de los documentos.

| Requisito | Estado |
|---|---|
| Escribir casos de distintos tipos para una app | Cumple |
| Ejecutarlos en dispositivos reales | Cumple |
| Guardar evidencias | Cumple parcialmente: algunas no coinciden con su caso |
| Evaluar un sitio con la lista Sirius | Cumple |

## Contenido

### Casos de la aplicación

| Caso | Tipo | Qué se hace | Resultado esperado | Estado |
|---|---|---|---|---|
| TC001_Conversion | Funcional | Convertir 2 EUR a JPY | 323.90 JPY | Pasó |
| TC002_Conversion | Funcional | Convertir 5 EUR a EUR | Un aviso de que es la misma divisa | **Falló:** muestra 5.00 EUR |
| TC001_Limpiar | Funcional | Convertir y presionar "Limpiar" | La pantalla queda vacía | Pasó |
| TC001_ModoOscuro | Usabilidad | Activar el modo oscuro | Los colores cambian | Pasó |
| TC001_SeleccionOpciones | Usabilidad | Elegir dos divisas | Las listas responden con fluidez | Pasó |
| TC001_Instalación | Instalación | Instalar en un teléfono con Android 14 | Se instala y abre | Pasó |
| TC002_Instalación | Compatibilidad | Instalar en una tableta con Android 12 | Se instala y abre | Pasó |
| TC001_ProteccionXSS | Seguridad | Escribir un `<script>` en la cantidad | No se ejecuta | Pasó: el campo solo acepta números |
| TC001_Almacenamiento | Consumo | Revisar el espacio ocupado | Menos de 20 MB | Pasó: 6 MB |
| TC001_Memoria | Consumo | Dejarla abierta 15 minutos | Menos de 100 MB | Pasó: 50 MB |
| TC001_Interrupciones | Interrupción | Recibir una llamada y convertir | El resultado no cambia | Pasó |

**Resultado:** 10 de 11 casos aprobados.

![Conversión a yenes, misma divisa, cantidad vacía y modo claro](imagenes/conversor.webp)

### Usabilidad del sitio de la universidad

Se evaluaron 78 criterios con la lista Sirius.

| Apartado | Resultado |
|---|---|
| Aspectos generales | 78.2 % |
| Identidad e información | 58.7 % |
| Estructura y navegación | 54.6 % |
| Rotulado | 100.0 % |
| Diseño de la página | 83.3 % |
| Facilidad de entender | 85.7 % |
| Control y respuesta al usuario | 84.6 % |
| Elementos multimedia | 34.6 % |
| Búsqueda | 6.7 % |
| Ayuda | 50.0 % |
| **Total** | **60.25 %** |

Problemas anotados: el logotipo es pequeño, algunas imágenes están mal recortadas o tienen poca resolución, no hay buscador ni sección de ayuda, y solo se traduce el texto.

La evaluación es de noviembre de 2024. El sitio pudo cambiar desde entonces.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** lectura de los casos y del código de la aplicación, y un cálculo nuevo del porcentaje de usabilidad. La aplicación no se volvió a ejecutar.

### Lo que está bien

- Cubre siete tipos de prueba, incluidos consumo e interrupciones.
- Se probó en dos equipos reales, con versiones y pantallas distintas.
- Registra un caso fallido con su explicación.
- Encontró un problema de contraste: el texto de "Convertir" casi no se ve en modo oscuro.

### Errores y cómo corregirlos

> **El problema de contraste no llegó a los casos.**
>
> **Por qué está mal:** las evidencias dicen que el botón casi no se lee en modo oscuro, pero TC001_ModoOscuro aparece como aprobado porque solo pide que cambien los colores.
>
> **Cómo mejorarlo:** agregar un caso con un valor medible: "El texto del botón tiene un contraste de al menos 4.5 a 1 en los dos modos".

> **Algunas evidencias no corresponden a su caso.**
>
> **Por qué está mal:** TC001_Interrupciones convierte euros a yenes, pero la captura muestra dólares canadienses. TC001_Memoria dice 50 MB y la evidencia habla de un máximo de 60. TC001_Limpiar no tiene captura.
>
> **Cómo mejorarlo:** guardar cada captura con el identificador del caso y copiar el valor exacto.

> **El caso de XSS tiene los datos al revés.**
>
> **Por qué está mal:** el paso 4 dice "Ingresar 5 en el campo `<script>`…", cuando debía ser escribir el `<script>` en el campo "Cantidad".
>
> **Cómo mejorarlo:** "Escribir `<CANTIDAD>` en el campo 'Cantidad'", y dejar el valor en los datos de prueba.

> **Faltan casos sobre el cálculo.**
>
> **Por qué está mal:** solo se revisa una de las veinte combinaciones de divisas. El código tiene una tasa escrita para cada una y no todas concuerdan: 100 EUR son 16 195 JPY, y de regreso dan 100.41 EUR.
>
> **Cómo mejorarlo:** agregar un caso de ida y vuelta, y otros con 0, decimales y una cantidad muy grande.

### Mejoras opcionales

- Convertir la cantidad vacía, que sí aparece en las evidencias, en un caso con su identificador.
- Medir la fluidez con un tiempo, por ejemplo "menos de 300 ms".
- Pedir a dos personas más que llenen la lista Sirius y comparar los resultados.

## Conceptos para repasar

- [Pruebas de aplicaciones móviles](../../Guia%20de%20estudio%20-%20Teoria.md#8-pruebas-de-aplicaciones-móviles)
- [Una lista con puntuación](../../Guia%20de%20estudio%20-%20Teoria.md#una-lista-con-puntuación)

[Volver a los trabajos](../README.md)
