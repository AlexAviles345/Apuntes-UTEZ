# Instalación de Android Studio y ejecución en un teléfono

Dos manuales: uno instala Android Studio en Windows y crea un dispositivo virtual, y el otro ejecuta una aplicación en un teléfono real.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Descargar e instalar Android Studio | Cumple |
| Instalar los componentes del SDK | Cumple parcialmente: incluye dos que no hacen falta |
| Crear y abrir un dispositivo virtual | Cumple |
| Preparar el teléfono para depurar | Cumple |
| Ejecutar la aplicación en el teléfono | Cumple parcialmente: activa una opción que no corresponde |

## Contenido

### Instalar Android Studio

1. Descarga el instalador desde la [página oficial](https://developer.android.com/studio). El manual usa la versión Koala Feature Drop, 2024.1.2.
2. Acepta los términos y ejecuta el archivo.
3. En **Choose Components** deja marcado **Android Virtual Device**.
4. Conserva la carpeta que propone y presiona **Install**.
5. Al terminar, deja marcado **Start Android Studio** y presiona **Finish**.

### Instalar los componentes

En **Tools → SDK Manager → SDK Tools** se eligen los paquetes:

![Lista de herramientas del SDK con las casillas marcadas](imagenes/componentes-del-sdk.webp)

| Paquete | Para qué sirve | ¿Hace falta? |
|---|---|---|
| Android SDK Platform-Tools | Incluye `adb`, que se comunica con el dispositivo | Sí |
| Google USB Driver | Permite que Windows reconozca teléfonos Pixel. Otras marcas tienen su propio controlador | Solo en Windows |
| Google Play services | Biblioteca para mapas, ubicación y otros servicios | No para empezar: Gradle la descarga cuando un proyecto la usa |
| Google Web Driver | Automatizar pruebas de páginas web | No |
| Intel x86 Emulator Accelerator (HAXM) | Aceleraba el emulador en equipos viejos | No: está descontinuado |

### Crear un dispositivo virtual

1. Abre **Tools → Device Manager** y elige **+ → Create Virtual Device**.
2. Elige la categoría **Phone** y el modelo **Pixel 2**.

   ![Selección del modelo Pixel 2](imagenes/dispositivo-virtual.webp)

3. Elige la imagen del sistema **S**, que es Android 12 (API 31). Si tiene un botón de descarga, presiónalo primero.

   ![Selección de la imagen del sistema S, API 31](imagenes/imagen-del-sistema.webp)

4. Revisa el resumen y presiona **Finish**.
5. En **Device Manager**, presiona el triángulo para encenderlo.

### Ejecutar en un teléfono

1. Entra en **Ajustes → Acerca del teléfono → Información de software**.
2. Toca siete veces **Número de compilación**. Aparece el aviso "Se activó el modo de desarrollador".
3. En **Opciones de desarrollador**, activa **Depuración por USB**.
4. Conecta el teléfono y acepta el aviso **¿Permitir depuración por USB?**
5. En Android Studio, elige el teléfono en la lista de dispositivos y presiona **Run**.

![Dispositivo virtual encendido y aviso de depuración por USB](imagenes/emulador-y-depuracion-usb.webp)

Los nombres del menú son los de un teléfono Samsung. En otras marcas cambian un poco.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura de los dos manuales y comparación con la documentación oficial. No se repitió la instalación.

### Lo que está bien

- Cada paso tiene su captura, y casi todos señalan dónde hacer clic.
- Cubre las dos formas de probar una aplicación: con emulador y con teléfono.
- Las capturas del segundo manual muestran la aplicación funcionando en un teléfono real.

### Errores y cómo corregirlos

> **Compartir internet no es depurar.** Manual del teléfono, "Ejecutar tu aplicación", paso 3.
>
> **Por qué está mal:** pide elegir "Anclaje a red por USB". Esa opción comparte el internet del teléfono con la computadora. Por eso el paso 4 menciona un aviso de Windows sobre una red nueva, que no tiene relación con ejecutar aplicaciones.
>
> **Cómo mejorarlo:** dejar el modo **Transferir archivos** y aceptar el aviso **¿Permitir depuración por USB?** Ese permiso es el que conecta el teléfono con Android Studio.

> **Instala componentes que no se necesitan.** Los dos manuales, paso 2 de la configuración.
>
> **Por qué está mal:** marca HAXM, que en la misma pantalla aparece como *Deprecated*, y Google Web Driver, que es para probar páginas web. Las versiones recientes del emulador ya no usan HAXM.
>
> **Cómo mejorarlo:** en Windows 10 y 11, activar la característica **Plataforma del hipervisor de Windows** y reiniciar. Es la opción que recomienda la documentación actual.

> **La numeración salta del 2 al 4.** Primer manual, "Configuración de un dispositivo virtual".
>
> **Por qué está mal:** quien sigue el manual piensa que falta un paso.
>
> **Cómo mejorarlo:** usar la numeración automática del procesador de texto.

> **No dice qué hacer cuando algo falla.**
>
> **Por qué está mal:** es común que el teléfono no aparezca en la lista, y el manual solo dice "desplace esa opción".
>
> **Cómo mejorarlo:** agregar una tabla de problemas:
>
> | Problema | Qué revisar |
> |---|---|
> | El teléfono no aparece | El cable: algunos solo cargan. Después, el controlador USB de la marca |
> | Aparece como *unauthorized* | Desbloquear el teléfono y aceptar el aviso de depuración |
> | Sigue sin aparecer | Ejecutar `adb devices` en una terminal, o usar **Troubleshoot Device Connections** |
> | El emulador es muy lento | Que la virtualización esté activa en el BIOS |

### Mejoras opcionales

- Decir los requisitos del equipo: 8 GB de RAM como mínimo y 16 GB recomendados.
- Desactivar la depuración por USB cuando no se use, porque da acceso amplio al teléfono.
- Mencionar **Pair Devices Using Wi-Fi**, que evita el cable desde Android 11.

## Conceptos para repasar

- [Preparar Android Studio](../../Guia%20de%20estudio%20-%20Teoria.md#5-preparar-android-studio)
- [Probar en un teléfono](../../Guia%20de%20estudio%20-%20Teoria.md#6-probar-en-un-teléfono)

[Volver a los trabajos](../README.md)
