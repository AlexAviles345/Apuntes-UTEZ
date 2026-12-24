# Unidad 2 — Lógica de predicados

Cada `if`, cada ciclo y cada consulta a una base de datos dependen de una afirmación que puede ser verdadera o falsa. La lógica de predicados permite escribir esas afirmaciones sin ambigüedad, sobre todo cuando hablan de **todos** o de **algunos** elementos.

## Tabla de Contenidos

1. [De la proposición al predicado](#1-de-la-proposición-al-predicado)
2. [Conectivos lógicos](#2-conectivos-lógicos)
3. [Cuantificadores](#3-cuantificadores)
4. [Traducir frases](#4-traducir-frases)
5. [Negar una afirmación](#5-negar-una-afirmación)
6. [El orden de los cuantificadores](#6-el-orden-de-los-cuantificadores)
7. [En programación](#7-en-programación)
8. [Preguntas de repaso](#8-preguntas-de-repaso)

## 1. De la proposición al predicado

Una **proposición** es una afirmación verdadera o falsa: «El 4 es par». La lógica proposicional la trata como un bloque y no mira su contenido.

Un **predicado** describe una propiedad o una relación, y su valor depende de los objetos:

| Predicado | Significado | Ejemplo |
|---|---|---|
| *P(x)* | x es par | *P(4)* es verdadero, *P(7)* es falso |
| *M(x, y)* | x es mayor que y | *M(5, 2)* es verdadero |

| Elemento | Qué es |
|---|---|
| Constante | Un objeto concreto, como 4 o Ana |
| Variable | Representa un objeto cualquiera, como *x* |
| Dominio | El conjunto de objetos de los que se habla |
| Predicado | Propiedad o relación que se cumple o no |

*P(x)* sola no es verdadera ni falsa. Obtiene un valor cuando se sustituye *x* o cuando se usa un cuantificador.

El **dominio** importa. «Todos son positivos» es verdadero para los números 1, 2 y 3, pero falso para todos los enteros.

## 2. Conectivos lógicos

| Símbolo | Nombre | Se lee | En Java |
|---|---|---|---|
| ¬ | Negación | no | `!` |
| ∧ | Conjunción | y | `&&` |
| ∨ | Disyunción | o | `\|\|` |
| → | Implicación | si… entonces | `!a \|\| b` |
| ↔ | Equivalencia | si y solo si | `a == b` |

| *a* | *b* | *a* ∧ *b* | *a* ∨ *b* | *a* → *b* | *a* ↔ *b* |
|---|---|---|---|---|---|
| V | V | V | V | V | V |
| V | F | F | V | F | F |
| F | V | F | V | V | F |
| F | F | F | F | V | V |

La implicación suele causar dudas. Solo es falsa cuando se cumple la condición y no el resultado. «Si llueve, llevo paraguas» no se rompe un día sin lluvia, sin importar si se lleva o no.

## 3. Cuantificadores

| Símbolo | Nombre | Se lee | Es verdadero cuando |
|---|---|---|---|
| ∀ | Universal | para todo | Todos los elementos cumplen |
| ∃ | Existencial | existe al menos uno | Alguno cumple |

Con el dominio {2, 4, 7} y *P(x)*: «x es par»:

- ∀x *P(x)* es **falso**, porque 7 no es par.
- ∃x *P(x)* es **verdadero**, porque 2 lo es.

Para demostrar que un «para todo» es falso basta un **contraejemplo**. Para demostrar que un «existe» es verdadero basta un ejemplo.

## 4. Traducir frases

| Frase | Expresión |
|---|---|
| Todos los estudiantes tienen matrícula | ∀x (*Estudiante(x)* → *TieneMatrícula(x)*) |
| Algún estudiante reprobó | ∃x (*Estudiante(x)* ∧ *Reprobó(x)*) |
| Ningún estudiante reprobó | ∀x (*Estudiante(x)* → ¬*Reprobó(x)*) |

«Todos» se combina con → y «algún» con ∧. Si se escribe ∀x (*Estudiante(x)* ∧ *TieneMatrícula(x)*), la frase dice otra cosa: que todo lo que existe en el dominio es estudiante y tiene matrícula.

## 5. Negar una afirmación

Al negar, el cuantificador cambia y la negación pasa al predicado:

| Negación | Equivale a |
|---|---|
| ¬∀x *P(x)* | ∃x ¬*P(x)* |
| ¬∃x *P(x)* | ∀x ¬*P(x)* |
| ¬(*a* ∧ *b*) | ¬*a* ∨ ¬*b* |
| ¬(*a* ∨ *b*) | ¬*a* ∧ ¬*b* |

Las dos últimas son las **leyes de De Morgan**.

Lo contrario de «todos aprobaron» no es «nadie aprobó», sino «al menos uno no aprobó».

## 6. El orden de los cuantificadores

Cambiar el orden puede cambiar el significado. Con *A(x, y)*: «x aprecia a y»:

| Expresión | Significado |
|---|---|
| ∀x ∃y *A(x, y)* | Cada persona aprecia a alguien. Puede ser alguien distinto en cada caso |
| ∃y ∀x *A(x, y)* | Hay una persona a la que todos aprecian |

La segunda implica la primera, pero no al revés.

## 7. En programación

Un predicado es un método que devuelve `boolean`:

```java
static boolean esPar(int x) {
    return x % 2 == 0;
}
```

Los cuantificadores son recorridos que se detienen en cuanto conocen la respuesta:

```java
// ∀x P(x): se detiene al encontrar un contraejemplo
static boolean todosPares(int[] numeros) {
    for (int n : numeros) {
        if (!esPar(n)) {
            return false;
        }
    }
    return true;
}

// ∃x P(x): se detiene al encontrar un ejemplo
static boolean algunPar(int[] numeros) {
    for (int n : numeros) {
        if (esPar(n)) {
            return true;
        }
    }
    return false;
}
```

Java también los incluye:

```java
Arrays.stream(numeros).allMatch(n -> n % 2 == 0);    // ∀
Arrays.stream(numeros).anyMatch(n -> n % 2 == 0);    // ∃
```

### Con una lista vacía

`allMatch` devuelve `true` y `anyMatch` devuelve `false`. «Todos cumplen» es verdadero si no hay nada que lo contradiga. Por eso, «todos los pagos están confirmados» también se cumple cuando no hay ningún pago, y a veces conviene comprobar antes que la lista tenga elementos.

### De Morgan en una condición

Estas dos líneas son equivalentes. La segunda evita la negación exterior:

```java
if (!(edad >= 18 && tieneBoleto)) { ... }
if (edad < 18 || !tieneBoleto) { ... }
```

## 8. Preguntas de repaso

**1. ¿Qué agrega la lógica de predicados a la proposicional?**
Variables, predicados y cuantificadores, que permiten hablar de los objetos y no solo de frases completas.

**2. ¿Cuál es la negación de «todos los usuarios tienen contraseña»?**
Existe al menos un usuario sin contraseña.

**3. Con el dominio {1, 3, 5}, ¿es verdadero ∃x (x es par)?**
No. Ningún elemento es par.

**4. ¿Qué hace falta para demostrar que ∀x *P(x)* es falso?**
Un solo contraejemplo.

**5. ¿Qué devuelve `allMatch` con una lista vacía?**
`true`.

**6. ¿Cómo se simplifica `!(a || b)`?**
`!a && !b`.

## Para profundizar

- [Lógica clásica, Stanford Encyclopedia of Philosophy](https://plato.stanford.edu/entries/logic-classical/) (en inglés)
