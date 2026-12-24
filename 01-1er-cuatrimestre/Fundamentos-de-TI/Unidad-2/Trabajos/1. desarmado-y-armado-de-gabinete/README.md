# Desarmado y armado de un gabinete

Desarmar por completo una computadora de escritorio, reconocer sus piezas, limpiarla y volver a armarla. Práctica realizada en equipo en octubre de 2023.

## Objetivo

| Requisito | Estado |
|---|---|
| Desarmar el gabinete y separar sus componentes | Cumple |
| Limpiar el equipo y cambiar la pasta térmica del procesador | Cumple |
| Registrar tornillos, cables, ranuras y módulos | Cumple parcialmente: faltan tres datos |
| Volver a armar el equipo y comprobar que funciona | Cumple parcialmente: no se registró la prueba de encendido |

## Piezas del equipo

![Piezas del gabinete desarmado sobre una mesa, numeradas del 1 al 14](imagenes/01-piezas-del-gabinete.webp)

| # | Pieza | Función |
|---|---|---|
| 1 | Gabinete | Sostiene y protege las piezas, y dirige el flujo de aire |
| 2 | Panel lateral y frente | Cierran el gabinete |
| 3 | Fuente de poder | Convierte la corriente alterna en los voltajes que usa el equipo |
| 4 | Módulo de memoria RAM | Guarda los programas y datos en uso |
| 5 | Placa base | Conecta todos los componentes |
| 6 | Procesador | Ejecuta las instrucciones |
| 7 | Disipador del chipset | Enfría el chip que comunica al procesador con otros componentes |
| 8 | Ranuras de memoria | Reciben los módulos de RAM |
| 9 | Conector de 24 pines | Lleva la energía de la fuente a la placa base |
| 10 | Unidad óptica con su soporte | Lee discos. El soporte también sostiene el disco duro |
| 11 | Disco duro | Almacena el sistema operativo y los archivos |
| 12 | Disipador con ventilador | Retira el calor del procesador |
| 13 | Tornillos | Conviene separarlos según la pieza que fijan |
| 14 | Pulsera antiestática | Iguala la carga eléctrica entre la persona y el equipo |

### Placa base

![Placa base con el procesador, dos ranuras de expansión y dos ranuras de memoria, numerada del 1 al 7](imagenes/02-placa-base.webp)

| # | Pieza | Qué observar |
|---|---|---|
| 1 | Procesador | La pasta térmica se ve seca y agrietada: es momento de cambiarla |
| 2 | Disipador del chipset | No tiene ventilador; enfría solo con sus aletas |
| 3 | Ranura PCI Express x16 | La más larga, para una tarjeta de video |
| 4 | Ranura PCI Express x1 | La corta, para tarjetas de red o de sonido |
| 5 | Ranuras de memoria | Hay dos. Los seguros de los extremos sujetan cada módulo |
| 6 | Pila CMOS | Mantiene la hora y la configuración con el equipo apagado |
| 7 | Reguladores de voltaje | Ajustan la energía que recibe el procesador |

El conector azul que se ve en el borde de la primera foto es la salida de video VGA. Está soldado a la placa, por lo que el equipo puede dar imagen sin una tarjeta de video.

## Datos registrados

| Elemento | Resultado |
|---|---|
| Herramienta | Destornillador de cruz |
| Panel lateral | 2 tornillos |
| Disco duro | 4 tornillos al soporte que comparte con la unidad óptica |
| Fuente de poder | 4 tornillos |
| Conector de la placa base | 24 pines |
| Cables desconectados | Datos SATA, energía SATA y cables del panel frontal |
| Tarjeta adaptadora | Tarjeta de red |
| Módulos de memoria | 2 |

## Procedimiento

### Desarmar

1. Apaga el equipo, desconecta el cable de corriente y mantén presionado el botón de encendido unos segundos.
2. Colócate la pulsera antiestática y conéctala a una parte metálica sin pintura del gabinete.
3. Quita el panel lateral y **toma una foto de los cables** antes de moverlos.
4. Desconecta los cables de energía, los de datos y los del panel frontal. Jala del conector, nunca del cable.
5. Retira las tarjetas adaptadoras y la memoria.
6. Saca el soporte con el disco duro y la unidad óptica.
7. Retira la fuente de poder. No la abras: conserva carga aunque esté desconectada.
8. Quita el disipador con cuidado. Si está pegado, gíralo un poco antes de levantarlo.
9. Saca los tornillos de la placa base y levántala por los bordes.

### Dar mantenimiento

1. Retira el polvo con aire comprimido en ráfagas cortas. Detén las aspas de los ventiladores para que no giren.
2. Limpia la pasta térmica anterior con un paño sin pelusa y alcohol isopropílico.
3. Aplica una cantidad pequeña de pasta nueva, del tamaño de un grano de arroz, en el centro del procesador.
4. Coloca el disipador y aprieta sus tornillos poco a poco, en cruz.

### Armar y probar

1. Sigue los pasos de desarmado en orden inverso.
2. Compara cada cable con la foto inicial.
3. Conecta el ventilador del procesador antes de encender.
4. Enciende el equipo y entra al BIOS o UEFI. Comprueba que reconoce la memoria y el disco, y que la temperatura es normal.
5. Cierra el gabinete.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** comparación de las respuestas con las fotos de la práctica. El equipo no se volvió a revisar.

### Lo que está bien

- Se usó una pulsera antiestática.
- El desarmado llegó hasta el procesador, y se cambió la pasta térmica.
- Se registró la cantidad y el tipo de tornillos.

### Errores y cómo corregirlos

> **El tipo de memoria está incompleto.** Se respondió «RAM».
> **Por qué está mal:** RAM es la categoría. El dato que sirve para comprar o cambiar un módulo es su generación, porque una placa DDR2 no acepta DDR3.
> **Cómo mejorarlo:** leer la etiqueta del módulo y anotar generación, capacidad y velocidad. Con el equipo encendido, el programa CPU-Z muestra esos datos.

> **La ranura de la tarjeta de red quedó en duda.** «PCI o PCI-E x1».
> **Por qué está mal:** son ranuras distintas y sus tarjetas no son intercambiables.
> **Cómo mejorarlo:** revisar la placa. En la foto se ven una PCI Express x16 y una x1, y ninguna PCI. La tarjeta corresponde a la x1.

> **La configuración de puentes del disco quedó sin responder.**
> **Por qué está mal:** parece un dato olvidado, cuando la respuesta correcta es que no aplica.
> **Cómo mejorarlo:** explicar que el disco es SATA. Los puentes maestro y esclavo eran de los discos IDE, que compartían un mismo cable; en SATA cada unidad tiene el suyo.

> **Hay cantidades que no coinciden.** Una respuesta dice que la unidad óptica tenía 2 tornillos y otra, 4. Además, se registraron 2 módulos de memoria y en la foto aparece uno.
> **Por qué está mal:** al armar no se sabe cuál es la cantidad correcta.
> **Cómo mejorarlo:** llenar la tabla mientras se retira cada pieza y anotar por separado los tornillos del soporte y los del gabinete.

> **Falta la prueba final.** Se menciona un problema con los cables, pero no qué pasó ni si el equipo encendió.
> **Por qué está mal:** armarlo no demuestra que funciona.
> **Cómo mejorarlo:** anotar el síntoma, la causa, la solución y el resultado al encender.

### Mejoras opcionales

- Fotografiar el interior antes de desconectar los cables, y no solo las piezas al final.
- Registrar la temperatura del procesador antes y después de cambiar la pasta térmica.

## Conceptos para repasar

- [Seguridad antes de abrir un equipo](../../Guia%20de%20estudio%20-%20Teoria.md#1-seguridad-antes-de-abrir-un-equipo)
- [Partes de una computadora](../../Guia%20de%20estudio%20-%20Teoria.md#2-partes-de-una-computadora)
- [Mantenimiento preventivo](../../Guia%20de%20estudio%20-%20Teoria.md#8-mantenimiento-preventivo)

[Volver a los trabajos](../README.md)
