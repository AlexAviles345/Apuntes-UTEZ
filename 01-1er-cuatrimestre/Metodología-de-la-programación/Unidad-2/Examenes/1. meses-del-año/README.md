# Meses del año

Programa que recibe un número del 1 al 12 y muestra el mes que le corresponde y cuántos días tiene.

## Objetivo

El objetivo se deduce de los mensajes del programa.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Leer un número entre 1 y 12 | [Meses.java](Meses/src/Meses.java), línea 10 | Cumple |
| Mostrar el mes y sus días | `switch`, líneas 12 a 60 | Cumple |
| Avisar si el número está fuera del rango | `default`, líneas 61 a 63 | Cumple |

## Cómo funciona

Cada `case` guarda el nombre del mes y sus días. Si el número no existe, `default` activa `errorNumDias`. Al final, un solo `if` decide si se muestran los datos. Así no hace falta repetir los tres mensajes en los doce casos.

## Ejecución

```bash
java Meses/src/Meses.java
```

```text
Ingrese un numero entre 1 y 12: 2

El numero introducido si está entre 1 y 12
El mes elegido es: Febrero
Este mes tiene 28 dias
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** compilación sin avisos y ejecución con 2 y 13.

### Lo que está bien

- Todos los casos tienen `break`.
- El valor no válido se maneja en un solo lugar.

### Mejoras opcionales

> **Febrero siempre tiene 28 días.** [Meses.java](Meses/src/Meses.java), línea 19.
> **Por qué conviene cambiarlo:** en un año bisiesto tiene 29.
> **Cómo mejorarlo:** pedir también el año y usar `Year.isLeap`. Los meses con los mismos días se pueden agrupar. Requiere Java 14 o posterior e `import java.time.Year;`.
>
> ```java
> int numDias = switch (num) {
>     case 4, 6, 9, 11 -> 30;
>     case 2 -> Year.isLeap(anio) ? 29 : 28;
>     default -> 31;
> };
> ```

- `errorNumDias == false` se puede escribir como `!errorNumDias`.

## Conceptos para repasar

- [Estructura switch](../../Guia%20de%20estudio%20-%20Teoria.md#5-estructura-switch)

[Volver a la materia](../../../README.md)
