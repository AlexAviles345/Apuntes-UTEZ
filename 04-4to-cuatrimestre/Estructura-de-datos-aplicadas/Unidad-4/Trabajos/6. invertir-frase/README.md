# Invertir una frase

Cambia el orden de las palabras de una frase con una pila, sin invertir las letras.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Separar la frase en palabras | [App.java](InvertirFrase/src/App.java#L15), línea 15 | Cumple |
| Invertir el orden con una pila | [`invertirFrase`](InvertirFrase/src/App.java#L14) | Cumple |

## Cómo funciona

`split(" ")` separa la frase en palabras. Cada una entra a la pila y al sacarlas quedan en orden contrario:

```text
Hola mundo cruel  →  cruel mundo Hola
```

La capacidad de la pila es igual al número de palabras, así que siempre alcanza.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out InvertirFrase/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** una frase normal, una con dos espacios seguidos y una entrada vacía.

### Lo que está bien

- Calcula la capacidad a partir de los datos.
- Separa la lógica de la entrada por teclado.

### Mejoras opcionales

- El resultado termina con un espacio de más, y dos espacios seguidos cuentan como una palabra vacía. Así se resuelven los dos casos:

  ```java
  String[] palabras = frase.trim().split("\\s+");
  // …
  return fraseInvertida.trim();
  ```

- Sumar textos dentro de un ciclo crea un `String` nuevo en cada vuelta. Con frases largas conviene `StringBuilder`.

## Conceptos para repasar

- [Problemas que se resuelven con pilas y colas](../../Guia%20de%20estudio%20-%20Teoria.md#6-problemas-que-se-resuelven-con-pilas-y-colas)

[Volver a los trabajos](../README.md)
