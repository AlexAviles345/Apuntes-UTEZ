# Clase Persona

Clase con atributos privados, dos constructores, getters, setters y métodos que comparan personas.

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Atributos privados con acceso por métodos | Atributos, getters y setters de `Persona` | Cumple |
| Más de un constructor | `Persona()` y `Persona(nombre, age, peso, estatura)` | Cumple |
| Métodos que calculan con los datos del objeto | `IMC()`, `mayor()` y `PersonaMenor()` | Cumple parcialmente |

## Cómo funciona

[Persona.java](Trabajo/src/main/java/com/mycompany/trabajo/Persona.java) define la clase y [Trabajo.java](Trabajo/src/main/java/com/mycompany/trabajo/Trabajo.java) crea tres personas.

**Dos constructores.** El vacío deja valores neutros para llenarlos después con setters. El otro recibe todo de una vez. Java elige según los argumentos, es decir, hay sobrecarga.

**`this`.** En el constructor, `this.nombre = nombre` guarda el parámetro en el atributo. En `edad = age` no hace falta `this`, porque los nombres son distintos.

**Un objeto como parámetro.** `PersonaMenor` recibe otra persona y compara las edades:

```java
public boolean PersonaMenor(Persona Ob){
    return (edad < Ob.edad);
}
```

Puede leer `Ob.edad`, aunque sea privado, porque los dos objetos son de la misma clase. `private` protege contra otras clases, no contra otros objetos.

```text
Nombre: Juanito Edad: 10 Peso: 65.0 Estatura: 1.9
Nombre:  Edad: 56 Peso: 0.0 Estatura: 0.0
La persona tiene sobrepeso
```

## Ejecución

Desde esta carpeta, con Java 8 o posterior:

```bash
javac -encoding UTF-8 -d out Trabajo/src/main/java/com/mycompany/trabajo/*.java
java -cp out com.mycompany.trabajo.Trabajo
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** compilación, ejecución y revisión de cada método.

### Lo que está bien

- Los atributos son privados y se accede a ellos con métodos.
- Los métodos usan los datos del objeto en lugar de pedirlos como parámetro.

### Errores y cómo corregirlos

> **Una persona sin datos aparece con sobrepeso.** [Persona.java](Trabajo/src/main/java/com/mycompany/trabajo/Persona.java), líneas 70 a 72.
> **Por qué está mal:** con el constructor vacío, peso y estatura valen 0. La división 0.0 / 0.0 da `NaN`, y cualquier comparación con `NaN` es falsa, así que el ternario cae en la última opción.
> **Cómo mejorarlo:** revisar los datos antes de calcular.
>
> ```java
> if (peso <= 0 || estatura <= 0) {
>     return "sin datos";
> }
> ```

> **Los setters aceptan cualquier valor.** [Persona.java](Trabajo/src/main/java/com/mycompany/trabajo/Persona.java), líneas 34 a 48.
> **Por qué está mal:** `setEdad(-5)` se guarda sin aviso. Un atributo privado no protege nada si su setter no valida.
> **Cómo mejorarlo:** rechazar los valores imposibles, por ejemplo con `throw new IllegalArgumentException("Edad no válida")`.

### Mejoras opcionales

- Los rangos usados son menor que 20, de 20 a 25 y mayor que 25. La clasificación habitual para adultos empieza el peso normal en 18.5 y separa la obesidad desde 30.
- Los métodos empiezan con minúscula por convención: `calcularImc()` y `esMenorQue(Persona otra)`.
- Sobrescribir `toString()` en lugar de `imprimir()` permite usar `System.out.println(persona)`.

## Conceptos para repasar

- [Construir una clase](../../Guia%20de%20estudio%20-%20Teoria.md#1-construir-una-clase)
- [Encapsulamiento en la práctica](../../Guia%20de%20estudio%20-%20Teoria.md#2-encapsulamiento-en-la-práctica)

[Volver a los trabajos](../README.md)
