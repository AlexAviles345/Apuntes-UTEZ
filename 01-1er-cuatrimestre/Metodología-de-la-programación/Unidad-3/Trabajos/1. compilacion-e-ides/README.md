# Compilación e IDE de Java

Compilar y ejecutar un programa desde la terminal, y comparar ese proceso con el de tres entornos de desarrollo.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Compilar y ejecutar un programa sin un IDE | [Compiling1](Compiling1/Compiling.java) | Cumple |
| Recibir datos al ejecutar | [Compiling2](Compiling2/Compiling.java) | Cumple |
| Conocer tres IDE para Java | Tabla comparativa | Cumple |

## Compilar desde la terminal

1. Comprueba que Java esté instalado con `java -version` y `javac -version`.
2. Entra a la carpeta del programa.
3. Compila. Si no hay errores, el comando no muestra nada y aparece `Compiling.class`.
4. Ejecuta el nombre de la clase, sin extensión.

```bash
cd Compiling2
javac Compiling.java
java Compiling
```

```text
No tiene datos
```

Los textos escritos después del nombre de la clase llegan en el arreglo `args`:

```bash
java Compiling Ana Luis
```

```text
Tiene datos de entrada
Hello world Ana
Nombre: Ana
Nombre: Luis
```

`args.length` indica cuántos se recibieron. El programa lo revisa antes de usar `args[0]`, porque esa posición no existe si no se escribió nada. El ciclo `for(String datos: args)` recorre el arreglo sin necesitar un índice.

## Comparación de IDE

| | Eclipse | IntelliJ IDEA | NetBeans |
|---|---|---|---|
| Origen | IBM, 2001 | JetBrains, 2001 | Proyecto estudiantil en Praga, 1996 |
| Mantenido por | Eclipse Foundation | JetBrains | Apache Software Foundation |
| Licencia | Código abierto | Funciones gratuitas y otras de pago | Código abierto |
| Destaca por | Extensiones para muchos lenguajes | Análisis del código y refactorización | Instalación sencilla con las herramientas de Java incluidas |

El programa [CodigoAscii](../../../Unidad-2/Trabajos/2.%20condicionales/README.md) abierto en cada uno:

**Eclipse**

![Código Java en Eclipse, con el explorador de paquetes a la izquierda](imagenes/01-eclipse.webp)

**IntelliJ IDEA**

![Código Java en el editor de IntelliJ IDEA](imagenes/02-intellij.webp)

**NetBeans**

![Código Java en el editor de NetBeans](imagenes/03-netbeans.webp)

Los tres compilan, ejecutan y depuran. El mismo programa produce el mismo resultado en cualquiera de ellos, porque todos usan el JDK. Visual Studio Code también sirve para Java si se instala su paquete de extensiones.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación y ejecución de ambos programas, con argumentos y sin ellos.

### Lo que está bien

- Compiling2 comprueba que haya argumentos antes de leerlos.
- Las llaves de cada bloque están comentadas en los puntos que se están aprendiendo.

### Mejoras opcionales

- `Compiling` nombra la acción de compilar, no lo que hace el programa. `Saludo` lo describiría mejor.
- Desde Java 11, `java Compiling.java` compila y ejecuta en un paso los programas de un solo archivo.

## Conceptos para repasar

- [Cómo se ejecuta un programa de Java](../../Guia%20de%20estudio%20-%20Teoria.md#2-cómo-se-ejecuta-un-programa-de-java)
- [Qué aporta un IDE](../../Guia%20de%20estudio%20-%20Teoria.md#4-qué-aporta-un-ide)

[Volver a los trabajos](../README.md)
