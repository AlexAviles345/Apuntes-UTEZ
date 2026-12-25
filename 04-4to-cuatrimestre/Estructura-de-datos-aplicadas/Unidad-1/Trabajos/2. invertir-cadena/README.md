# Invertir una cadena

Escribe un texto al revés con dos métodos: uno recursivo y otro con un ciclo.

## Objetivo

Objetivo inferido del programa.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Invertir con recursividad | [`invertir`](VoltearCadena/src/Operaciones.java#L3) | Cumple |
| Invertir con un ciclo | [`invertirItera`](VoltearCadena/src/Operaciones.java#L14) | Cumple |

## Cómo funciona

**Recursivo.** Separa la primera letra, invierte el resto y pone esa letra al final:

```java
str = invertir(str.substring(1)) + str.charAt(0);
```

| Llamada | Resto por invertir | Letra que espera |
|---|---|---|
| `invertir("sol")` | `"ol"` | `s` |
| `invertir("ol")` | `"l"` | `o` |
| `invertir("l")` | `""` | `l` |
| `invertir("")` | Caso base: devuelve `""` | |

De regreso se arma `"" + l + o + s`, que es `"los"`.

**Iterativo.** Recorre el texto desde la última posición hasta la 0 y junta cada letra.

```text
Ingresa una palabra: Hola mundo
Invertir recursivo: odnum aloH
Invertir iterativo: odnum aloH
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out VoltearCadena/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** una frase con espacios y una cadena vacía.

### Lo que está bien

- El caso base es la cadena vacía, así que también funciona si no se escribe nada.
- El programa separa la lógica (`Operaciones`) de la entrada de datos (`App`).

### Mejoras opcionales

- En `invertirItera` sobra la línea 19, que recorta `str`. El ciclo ya avanza con `i`.
- Juntar texto con `+=` crea una cadena nueva en cada vuelta. Con textos largos conviene `StringBuilder`:

  ```java
  return new StringBuilder(str).reverse().toString();
  ```

- La versión recursiva hace una llamada por letra. Un texto de miles de letras puede provocar `StackOverflowError`.

## Conceptos para repasar

- [Recursividad](../../Guia%20de%20estudio%20-%20Teoria.md#6-recursividad)
- [Recursión o ciclo](../../Guia%20de%20estudio%20-%20Teoria.md#7-recursión-o-ciclo)

[Volver a los trabajos](../README.md)
