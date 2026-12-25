# Separar pares e impares

Reparte una lista de números: los pares van a una cola y los impares a una pila.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Guardar los pares en una cola | [Utils.java](SepararNumerosParesImpares/src/Utils.java#L12), líneas 12 y 13 | Cumple |
| Guardar los impares en una pila | [Utils.java](SepararNumerosParesImpares/src/Utils.java#L14), líneas 14 a 16 | Cumple |
| Mostrar las dos estructuras | [Utils.java](SepararNumerosParesImpares/src/Utils.java#L20), líneas 20 a 30 | Cumple |

## Cómo funciona

Un número es par si el residuo de dividirlo entre 2 es 0. Los pares salen en el orden en que entraron y los impares al revés:

```text
Entrada: 10, 15, 20, 25, 30, 
Cola: 10, 20, 30, 
Pila: 25, 15, 
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out SepararNumerosParesImpares/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** la lista del programa y el orden de salida de cada estructura.

### Lo que está bien

- Cada estructura tiene capacidad para todos los números, por si todos son pares o todos impares.
- Reutiliza las clases `Queue` y `Stack` sin modificarlas.

### Mejoras opcionales

- El método vacía la lista que recibe con `remove(0)`. Quien lo llama pierde sus datos, y en un `ArrayList` cada eliminación mueve todos los demás. Un *for-each* hace lo mismo sin modificarla:

  ```java
  for (Integer numero : numeros) {
      if (numero % 2 == 0) {
          cola.offer(numero);
      } else {
          pila.push(numero);
      }
  }
  ```

## Conceptos para repasar

- [Pilas](../../Guia%20de%20estudio%20-%20Teoria.md#1-pilas)
- [Colas](../../Guia%20de%20estudio%20-%20Teoria.md#3-colas)

[Volver a los trabajos](../README.md)
