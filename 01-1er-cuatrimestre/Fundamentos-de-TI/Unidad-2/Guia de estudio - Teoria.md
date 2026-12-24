# Unidad 2 — Hardware, mantenimiento y soporte técnico

Qué hay dentro de una computadora, cómo se cuida y cómo se encuentra una falla sin cambiar piezas al azar.

## Tabla de Contenidos

1. [Seguridad antes de abrir un equipo](#1-seguridad-antes-de-abrir-un-equipo)
2. [Partes de una computadora](#2-partes-de-una-computadora)
3. [Energía y fuente de poder](#3-energía-y-fuente-de-poder)
4. [Procesador y memoria](#4-procesador-y-memoria)
5. [Almacenamiento y RAID](#5-almacenamiento-y-raid)
6. [Ranuras, puertos y cables](#6-ranuras-puertos-y-cables)
7. [Qué pasa al encender](#7-qué-pasa-al-encender)
8. [Mantenimiento preventivo](#8-mantenimiento-preventivo)
9. [Solución de problemas en seis pasos](#9-solución-de-problemas-en-seis-pasos)
10. [Portátiles y dispositivos móviles](#10-portátiles-y-dispositivos-móviles)
11. [Impresoras](#11-impresoras)
12. [El trabajo de soporte técnico](#12-el-trabajo-de-soporte-técnico)
13. [Preguntas de repaso](#13-preguntas-de-repaso)

## 1. Seguridad antes de abrir un equipo

**Para la persona**

- Apaga y desconecta el equipo. Quítate anillos, relojes y collares.
- No abras una fuente de poder ni un monitor antiguo de tubo (CRT). Conservan voltajes peligrosos después de desconectarlos.
- Espera a que se enfríen el disipador y el fusor de una impresora láser.

**Para el equipo**

La **descarga electrostática** (ESD) es la chispa que se siente al tocar una perilla. Una mucho menor, que ni siquiera se percibe, puede dañar un chip.

- Usa una pulsera antiestática conectada a una parte metálica sin pintura.
- Sujeta las tarjetas y los módulos por los bordes.
- Guarda las piezas en bolsas antiestáticas.

**Al desechar**

Baterías, tóner, pantallas y placas contienen materiales que no deben ir a la basura común. Llévalos a un centro de acopio de residuos electrónicos. La **hoja de datos de seguridad** (SDS) de cada producto indica cómo manejarlo y qué hacer en un accidente.

## 2. Partes de una computadora

| Componente | Función |
|---|---|
| Gabinete | Protege las piezas y dirige el flujo de aire |
| Fuente de poder | Convierte la corriente alterna en corriente continua |
| Placa base | Comunica a todos los componentes |
| Chipset | Controla la comunicación con los puertos, las unidades y las ranuras |
| Procesador (CPU) | Ejecuta las instrucciones |
| Disipador y ventilador | Retiran el calor del procesador |
| RAM | Guarda lo que está en uso y se borra al apagar |
| Almacenamiento | Conserva el sistema y los archivos |
| Tarjeta adaptadora | Agrega o mejora una función, como video, red o sonido |

El **factor de forma** es el tamaño y la distribución de la placa. El gabinete debe admitirlo.

| Factor de forma | Tamaño | Uso común |
|---|---|---|
| ATX | 30.5 × 24.4 cm | Escritorio con varias ranuras |
| Micro-ATX | 24.4 × 24.4 cm | Escritorio compacto |
| Mini-ITX | 17 × 17 cm | Equipos pequeños |

Los periféricos son de **entrada** (teclado, mouse, escáner, lector de huella), de **salida** (monitor, impresora, bocinas) o de ambas (pantalla táctil).

Puedes ver estas piezas en [Desarmado y armado de un gabinete](Trabajos/1.%20desarmado-y-armado-de-gabinete/README.md).

## 3. Energía y fuente de poder

| Magnitud | Unidad | Qué mide |
|---|---|---|
| Voltaje (V) | Voltio | El empuje que mueve la corriente |
| Corriente (I) | Amperio | La cantidad de carga que circula por segundo |
| Resistencia (R) | Ohmio | La oposición al paso de la corriente |
| Potencia (P) | Vatio | La energía que se usa por segundo |

- Ley de Ohm: `V = I × R`
- Potencia: `P = V × I`

Un componente que usa 12 V y 10 A consume `12 × 10 = 120 W`. La fuente debe cubrir la suma de los componentes y dejar un margen.

La fuente entrega 3.3 V, 5 V y 12 V por distintos conectores:

| Conector | Alimenta |
|---|---|
| ATX de 24 pines (20 en equipos antiguos) | Placa base |
| 4 u 8 pines de 12 V | Procesador |
| SATA de 15 pines | Discos y unidades ópticas |
| Molex de 4 pines | Unidades antiguas y algunos ventiladores |
| PCI Express de 6 u 8 pines | Tarjeta de video |

### Problemas de energía

| Problema | Qué ocurre |
|---|---|
| Apagón | Se pierde la energía por completo |
| Baja de tensión | El voltaje disminuye durante un tiempo |
| Pico | Sube de golpe durante un instante |
| Sobretensión | Sube y permanece alto más tiempo que en un pico |
| Ruido | Interferencia que altera la señal |

| Protección | Picos | Bajas y apagones |
|---|---|---|
| Supresor de sobretensión | Sí | No |
| SPS, fuente de reserva | Sí, en la mayoría | Sí, con una breve pausa al cambiar a la batería |
| UPS en línea | Sí | Sí, sin pausa |

Un UPS da tiempo para guardar y apagar. No sustituye a la red eléctrica por horas.

## 4. Procesador y memoria

- **Núcleo.** Unidad que ejecuta instrucciones. Varios núcleos atienden varias tareas a la vez.
- **Hilo.** Con **hyperthreading**, un núcleo atiende dos secuencias de instrucciones.
- **Frecuencia.** Ciclos por segundo, en GHz. Solo es comparable entre procesadores de la misma familia.
- **Caché.** Memoria pequeña y muy rápida dentro del procesador.
- **Overclocking.** Subir la frecuencia por encima de lo especificado. Aumenta el calor y puede anular la garantía.
- **GPU.** Procesador especializado en gráficos y en cálculos paralelos.
- **Socket.** Lugar donde se coloca el procesador. Ambos deben coincidir.

La **pasta térmica** rellena los huecos microscópicos entre el procesador y el disipador. Se aplica poca: en exceso conduce peor el calor.

| Memoria | Conserva los datos sin energía | Uso |
|---|---|---|
| ROM y flash | Sí | Firmware de la placa |
| RAM dinámica (DRAM) | No | Memoria principal |
| RAM estática (SRAM) | No | Caché |

La RAM actual es **DDR**. Cada generación (DDR3, DDR4, DDR5) tiene la muesca en otra posición, así que no entra en una placa de otra generación. Las computadoras de escritorio usan módulos **DIMM** y muchas portátiles, **SODIMM**, que son más cortos.

## 5. Almacenamiento y RAID

| Tipo | Cómo guarda | Ventaja | Limitación |
|---|---|---|---|
| HDD | Discos magnéticos que giran | Mucha capacidad por poco costo | Lento y sensible a golpes |
| SSD SATA | Memoria flash | Rápido y sin partes móviles | Limitado por SATA, a 6 Gb/s |
| SSD NVMe | Memoria flash por PCI Express | El más rápido de la lista | Requiere una ranura compatible |
| Unidad óptica | Láser sobre un disco | Útil para medios antiguos | Lenta y en desuso |

> **M.2** es la forma del conector, no la velocidad. Una unidad M.2 puede ser SATA o NVMe, y hay que revisar cuál acepta la placa.

**RAID** une varios discos para ganar velocidad, tolerar fallas o ambas:

| Nivel | Técnica | Discos mínimos | Fallas que soporta |
|---|---|---|---|
| 0 | Reparte los datos | 2 | Ninguna |
| 1 | Copia idéntica | 2 | 1 |
| 5 | Reparte con una paridad | 3 | 1 |
| 6 | Reparte con doble paridad | 4 | 2 |
| 10 | Copia y reparto | 4 | 1 por cada par |

La **paridad** es información adicional que permite reconstruir los datos de un disco dañado.

> RAID no es un respaldo. Si se borra un archivo o entra un virus, el cambio llega a todos los discos.

## 6. Ranuras, puertos y cables

| Ranura | Uso |
|---|---|
| PCI Express x16 | Tarjeta de video |
| PCI Express x1 y x4 | Red, sonido, puertos adicionales |
| PCI | Tarjetas antiguas. No es compatible con PCI Express |
| M.2 | SSD y tarjetas de Wi-Fi |

| Salida de video | Señal | Audio |
|---|---|---|
| VGA | Analógica | No |
| DVI | Digital, y analógica en algunos conectores | Normalmente no |
| HDMI | Digital | Sí |
| DisplayPort | Digital | Sí |

En USB hay que distinguir el **conector** de la **velocidad**. USB-C es una forma de conector reversible, y puede ofrecer desde 480 Mb/s hasta varias decenas de Gb/s según el equipo y el cable.

Cada unidad **SATA** usa dos cables: uno angosto de datos hacia la placa y otro más ancho de energía desde la fuente.

## 7. Qué pasa al encender

1. La fuente entrega energía estable a la placa.
2. El **firmware**, BIOS o UEFI, realiza la prueba **POST**: revisa procesador, memoria y video.
3. Si algo falla, avisa con pitidos, luces o un código en pantalla.
4. Lee la configuración y busca una unidad con un sistema operativo.
5. Entrega el control al arranque del sistema. Continúa en [Secuencia de arranque](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#7-secuencia-de-arranque).

| | BIOS | UEFI |
|---|---|---|
| Esquema de disco para arrancar Windows | MBR | GPT |
| Interfaz | Texto | Suele ser gráfica y admitir mouse |
| Arranque seguro | No | Sí |

La **pila CMOS** mantiene la hora y, en muchos equipos, la configuración. Una hora que se reinicia cada vez que se apaga es señal de que la pila se agotó.

El firmware se actualiza solo cuando resuelve un problema concreto o de seguridad. Un corte de energía durante el proceso puede dejar la placa inservible.

## 8. Mantenimiento preventivo

Evita fallas antes de que aparezcan. El polvo bloquea el aire, y el calor acorta la vida de los componentes.

| Frecuencia sugerida | Tarea |
|---|---|
| Semanal o automática | Respaldar los archivos y revisar actualizaciones |
| Mensual | Limpiar teclado, pantalla y exterior |
| Cada 6 a 12 meses | Quitar el polvo interno y revisar ventiladores y cables |
| Cuando sube la temperatura | Cambiar la pasta térmica |

La frecuencia aumenta si hay polvo, humo o mascotas.

- Usa el aire comprimido con la lata vertical, en ráfagas cortas y sin dejar girar los ventiladores.
- Aplica el limpiador en el paño, nunca directo sobre el equipo.
- Mantén la temperatura y la humedad dentro de lo que indica el fabricante.

## 9. Solución de problemas en seis pasos

Antes de empezar, respalda los datos.

```mermaid
flowchart TD
    A["1. Identificar el problema"] --> B["2. Proponer una causa probable"]
    B --> C{"3. ¿La prueba la confirma?"}
    C -- No --> B
    C -- Sí --> D["4. Planear y aplicar la solución"]
    D --> E["5. Verificar todo y prevenir"]
    E --> F["6. Documentar"]
```

**Ejemplo:** una computadora enciende, pero no muestra imagen.

1. **Identificar.** Se pregunta qué cambió. La persona agregó memoria ayer.
2. **Causa probable.** Un módulo quedó mal colocado.
3. **Probar.** Se retira el módulo nuevo y el equipo da imagen.
4. **Solucionar.** Se coloca de nuevo hasta que los seguros cierran.
5. **Verificar.** El equipo inicia y reconoce toda la memoria.
6. **Documentar.** Se anota síntoma, causa, solución y fecha.

Empieza por lo más simple, como cables, interruptor y monitor. Cambia **una sola cosa a la vez**: si cambias tres, no sabrás cuál resolvió el problema.

| Síntoma | Causas probables |
|---|---|
| No enciende | Cable, interruptor de la fuente, fuente dañada o botón desconectado |
| Enciende sin imagen | Memoria mal colocada, cable de video o tarjeta de video |
| Se apaga después de unos minutos | Sobrecalentamiento o ventilador detenido |
| No encuentra el sistema operativo | Orden de arranque, cable o disco dañado |
| Se pierde la hora | Pila CMOS agotada |
| Clics repetidos en un HDD | Falla mecánica: respalda de inmediato |

## 10. Portátiles y dispositivos móviles

En una portátil, las piezas son más compactas y varias suelen ir soldadas. Antes de comprar una ampliación, revisa en el manual qué se puede cambiar.

| Conexión | Alcance o uso |
|---|---|
| Bluetooth | Accesorios a pocos metros. Primero se vinculan |
| NFC | Pagos y etiquetas, a pocos centímetros |
| Celular | Internet por la red del operador, identificado con la SIM |
| Anclaje a red (*tethering*) | Comparte el Internet del teléfono con otros equipos |

El modo avión apaga la conexión celular. Wi-Fi y Bluetooth se pueden activar de nuevo por separado.

### Correo

| Protocolo | Función | Puerto cifrado |
|---|---|---|
| SMTP | Enviar | 587 o 465 |
| IMAP | Leer y sincronizar en varios dispositivos | 993 |
| POP3 | Descargar, por lo general a un solo dispositivo | 995 |

### Ahorro de energía

| Estado | Qué ocurre |
|---|---|
| Suspender | La sesión queda en la RAM. Vuelve rápido y gasta poca energía |
| Hibernar | La sesión se guarda en el disco. No necesita energía |
| Apagar | Se cierra todo |

Para elegir un equipo, revisa [Comparación de dispositivos móviles](Trabajos/2.%20comparacion-de-dispositivos-moviles/README.md).

## 11. Impresoras

| Tipo | Cómo imprime | Conviene para |
|---|---|---|
| Inyección de tinta | Gotas de tinta | Color y fotos, bajo volumen |
| Láser | Tóner fijado con calor | Mucho texto a bajo costo por página |
| Térmica | Calor sobre papel especial | Recibos y etiquetas |
| Impacto | Golpes sobre una cinta | Formatos con copia al carbón |
| 3D | Capas de material | Piezas y prototipos |
| Virtual | Genera un archivo, como un PDF | Compartir sin papel |

La velocidad se mide en páginas por minuto (**ppm**) y la resolución en puntos por pulgada (**dpi**).

Una impresora láser sigue siete pasos:

1. **Procesamiento.** Convierte la página en una imagen de puntos.
2. **Carga.** El tambor recibe una carga eléctrica uniforme.
3. **Exposición.** El láser dibuja la imagen sobre el tambor.
4. **Revelado.** El tóner se adhiere a la imagen.
5. **Transferencia.** El tóner pasa al papel.
6. **Fusión.** El calor y la presión lo fijan.
7. **Limpieza.** Se retiran los restos de tóner del tambor.

El paso ayuda a encontrar la falla. Si el texto se borra al tocarlo, el problema está en la fusión. No aspires tóner con una aspiradora doméstica: el polvo es tan fino que atraviesa el filtro.

Para compartir una impresora se puede usar una computadora, que debe estar encendida, o un **servidor de impresión**, que administra la cola de trabajos.

## 12. El trabajo de soporte técnico

**Con las personas.** Escucha sin interrumpir y resume el problema para confirmar que lo entendiste. Empieza con preguntas abiertas, como «¿qué estabas haciendo cuando ocurrió?». Evita los tecnicismos y no culpes.

**Niveles de atención.** El nivel 1 registra el caso y resuelve problemas conocidos. El nivel 2 atiende los que requieren más conocimiento. Un buen registro evita que la persona explique todo de nuevo.

**Documentación.** Un procedimiento escrito permite que otra persona repita el trabajo y obtenga el mismo resultado.

**Recuperación ante desastres.** Un plan define qué servicios se restauran primero, dónde están los respaldos y quién hace cada tarea. Un plan que nunca se prueba puede fallar cuando se necesita.

### Datos protegidos

| Sigla | Qué incluye |
|---|---|
| PII | Datos que identifican a una persona, como nombre, domicilio o huella |
| PCI | Datos de tarjetas de pago |
| PHI | Información de salud |

Durante una reparación se puede tener acceso a archivos, contraseñas y mensajes ajenos. Solo se abre lo necesario para el trabajo y con autorización.

### Licencias

| Licencia | Permite |
|---|---|
| Personal | Usar el programa en el número de equipos indicado |
| Empresarial | Usarlo en toda la organización, según el contrato |
| Código abierto | Usar, estudiar y modificar el código, con las condiciones de la licencia |

### Informática forense

Si aparece evidencia de un delito, deja de usar el equipo, no abras archivos y avisa a la persona responsable. Encenderlo o apagarlo puede alterar pruebas.

- **Datos volátiles.** Están en la RAM y se pierden al apagar. Se recopilan primero.
- **Datos persistentes.** Están en el disco.
- **Cadena de custodia.** Registro de quién tuvo la evidencia, cuándo y para qué.

### Automatización

Un **script** es un archivo de texto con instrucciones que se ejecutan en orden. Este, de Windows, copia los archivos nuevos o modificados de una carpeta:

```bat
@echo off
robocopy "%USERPROFILE%\Documents" "E:\Respaldo" /E /R:2 /W:5
```

`/E` incluye las subcarpetas, `/R:2` reintenta dos veces y `/W:5` espera cinco segundos entre intentos. Comprueba que `E:` sea la unidad de respaldo antes de ejecutarlo.

## 13. Preguntas de repaso

1. ¿Por qué no se debe abrir una fuente de poder desconectada?
2. ¿Cuántos vatios usa un componente de 12 V y 5 A?
3. ¿Qué diferencia hay entre un UPS y un supresor de sobretensión?
4. ¿Se puede colocar un módulo DDR4 en una placa DDR5?
5. ¿Por qué RAID 1 no sustituye a un respaldo?
6. Una computadora pierde la hora cada noche. ¿Qué pieza revisarías?
7. ¿Qué paso de la impresión láser falla si el tóner se desprende del papel?
8. ¿Qué pasa si cambias tres piezas a la vez y el equipo funciona?

<details>
<summary>Respuestas</summary>

1. Sus condensadores conservan carga peligrosa.
2. `12 × 5 = 60 W`.
3. El supresor protege de subidas de voltaje. El UPS también mantiene el equipo encendido durante un apagón.
4. No. La muesca está en otra posición y las señales eléctricas son distintas.
5. Los borrados y los daños por virus se copian a ambos discos.
6. La pila CMOS.
7. La fusión.
8. No sabes cuál era la causa y quizá reemplazaste piezas en buen estado.

</details>

## Para profundizar

- [Estados de energía del sistema, en Microsoft Learn](https://learn.microsoft.com/en-us/windows/win32/power/system-power-states)
- [Consejo de normas de seguridad de tarjetas de pago](https://www.pcisecuritystandards.org/)
- [Donación y reciclaje de electrónicos, de la EPA](https://www.epa.gov/recycle/electronics-donation-and-recycling)

[Volver a la materia](../README.md)
