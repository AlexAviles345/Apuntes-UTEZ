# Pilas

Usa la pila que trae Java, construye una propia con un arreglo y la aplica para invertir un texto y revisar paréntesis.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Usar `java.util.Stack` | [App.java](Stack/src/App.java) | Cumple |
| Construir una pila genérica con un arreglo | [Pila.java](CustomStack/src/Pila.java) | Cumple |
| Invertir una cadena | [`invertirCadena`](CustomStack/src/Utils.java#L23) | Cumple |
| Verificar que los paréntesis estén balanceados | [`esBalanceado`](CustomStack/src/Utils.java#L41) | Cumple parcialmente |

## Cómo funciona

Una pila es **LIFO**: el último en entrar es el primero en salir, como una torre de platos.

`Pila` guarda los elementos en un arreglo y usa `tope` para saber cuál es el de arriba. Empieza en -1, que significa vacía.

| Operación | Qué hace con `tope` |
|---|---|
| `push(item)` | Primero suma 1 y luego guarda: `items[++tope] = item` |
| `pop()` | Primero devuelve y luego resta 1: `return items[tope--]` |
| `peek()` | Devuelve `items[tope]` sin moverlo |

- **Invertir una cadena.** Mete letra por letra y las saca en orden contrario: `Hola mundo` → `odnum aloH`.
- **Balancear paréntesis.** Cada `(` entra a la pila y cada `)` saca uno. Si al final está vacía, están completos.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out/CustomStack CustomStack/src/*.java
java -cp out/CustomStack App
java -cp out/CustomStack Utils
```

La pila de Java se ejecuta con `java Stack/src/App.java`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La pila es correcta. La revisión de paréntesis acepta algunas expresiones mal escritas.
**Comprobado con:** pila llena y vacía, y las expresiones `(a+b))`, `)` y `)(`.

### Lo que está bien

- Revisa si está llena o vacía antes de cada operación.
- Es genérica: la misma clase sirve para números, textos y caracteres.

### Errores y cómo corregirlos

> **Acepta paréntesis de cierre de más.** [Utils.java](CustomStack/src/Utils.java#L49), líneas 49 a 51.
> **Por qué está mal:** con `(a+b))`, el segundo `)` intenta sacar de una pila vacía. `pop` solo imprime un aviso, la pila sigue vacía y el resultado es `true`. Lo mismo pasa con `)`.
> **Cómo mejorarlo:** si llega un `)` y no hay nada que sacar, la expresión ya es incorrecta.
>
> ```java
> if (expresion.charAt(i) == ')') {
>     if (pila.isEmpty()) {
>         return false;
>     }
>     pila.pop();
> }
> ```

### Mejoras opcionales

- `java.util.Stack` se conserva por compatibilidad. La documentación de Java recomienda `Deque<String> pila = new ArrayDeque<>();`, que tiene los mismos `push`, `pop` y `peek`.
- Se puede ampliar a corchetes y llaves. En ese caso hay que comparar que el símbolo que sale corresponda con el que cierra.

## Conceptos para repasar

- [Pilas](../../Guia%20de%20estudio%20-%20Teoria.md#1-pilas)
- [Pila con un arreglo](../../Guia%20de%20estudio%20-%20Teoria.md#2-pila-con-un-arreglo)

[Volver a los trabajos](../README.md)
