# Arreglos y foreach

Recorre un arreglo de números y uno de objetos con `for` y con *for-each*, y obtiene la suma y el número mayor.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Recorrer un arreglo con `for` y con *for-each* | [App.java](ArraysForeach/src/App.java#L8), líneas 8 a 16 | Cumple |
| Sumar los elementos | [App.java](ArraysForeach/src/App.java#L12), líneas 12 a 18 | Cumple |
| Imprimir nombre y edad de cada persona | [App.java](ArraysForeach/src/App.java#L34), líneas 34 a 37 | Cumple |
| Encontrar el número mayor | [App.java](ArraysForeach/src/App.java#L40), líneas 40 a 46 | Cumple parcialmente |

Los nombres y las edades son inventados.

## Cómo funciona

| | `for` | *for-each* |
|---|---|---|
| Forma | `for (int i = 0; i < arreglo.length; i++)` | `for (int num : arreglo)` |
| Da acceso a | La posición y el valor | Solo el valor |
| Se usa cuando | Se modifica el arreglo o importa la posición | Solo se leen todos los elementos |

Al imprimir un arreglo directamente no aparece su contenido. `Arrays.toString` sí lo muestra:

```text
[I@5acf9800
Usando Arrays de java utils
[1, 2, 3, 4, 5]
```

En `[I@5acf9800`, `[` significa arreglo, `I` significa `int` y lo demás es su código *hash*, que cambia en cada ejecución.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out ArraysForeach/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Todo funciona con los datos del programa.
**Comprobado con:** ejecución completa y lectura del código.

### Lo que está bien

- Compara tres formas de mostrar un arreglo.
- Usa un arreglo de objetos, no solo de números.

### Errores y cómo corregirlos

> **El número mayor falla si todos son negativos.** [App.java](ArraysForeach/src/App.java#L41), línea 41.
> **Por qué está mal:** `mayor` empieza en 0. Con `{-4, -9, -1}` ningún número lo supera y la respuesta sería 0, que ni siquiera está en el arreglo.
> **Cómo mejorarlo:** empezar con el primer elemento.
>
> ```java
> int mayor = arreglo2[0];
> ```

### Mejoras opcionales

- El arreglo de personas se puede llenar al crearlo: `Person[] personas = { new Person("Ana", 29), new Person("Beto", 20) };`.

## Conceptos para repasar

- [Recorrer un arreglo](../../Guia%20de%20estudio%20-%20Teoria.md#2-recorrer-un-arreglo)
- [Imprimir, copiar y comparar](../../Guia%20de%20estudio%20-%20Teoria.md#3-imprimir-copiar-y-comparar)

[Volver a los trabajos](../README.md)
