# Biblioteca en UML

Casos de uso de una biblioteca escolar y el proceso para reservar un libro.

## Objetivo

Modelar las funciones de la biblioteca y detallar una de ellas con un diagrama de actividades.

| Requisito | Estado |
|---|---|
| Identificar actores y casos de uso | Cumple |
| Relacionar los casos de uso | Cumple parcialmente |
| Representar la reserva de un libro | Cumple |

## Casos de uso

![Casos de uso de la biblioteca con cliente, personal y encargado](imagenes/01-casos-de-uso.webp)

## Reservar un libro

![Actividades para reservar un libro según disponibilidad y fecha](imagenes/02-actividades-reservar.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** lectura de cada relación según las reglas de UML y recorrido de los caminos de la reserva.

### Lo que está bien

- El límite del sistema separa a los actores de las funciones.
- «Generar multa» extiende «Devolver libro»: solo ocurre si hay retraso.
- La reserva contempla libros sin copias, datos incorrectos y un plazo máximo de tres meses.

### Errores y cómo corregirlos

> **Se usa herencia para agrupar funciones.** «Devolver libro» y «Buscar libros» heredan de «Solicitar préstamo».
> **Por qué está mal:** la herencia significa «es un tipo de». Devolver no es un tipo de solicitar.
> **Cómo mejorarlo:** conectar cada caso de uso directamente con el actor.

> **«Modificar datos de libros» contiene registrar, consultar y eliminar.**
> **Por qué está mal:** esas acciones no son formas de modificar.
> **Cómo mejorarlo:** llamarlo «Gestionar libros», o separar cada acción. Lo mismo aplica a los usuarios.

```mermaid
flowchart LR
    C(["Cliente"]) --- B(["Buscar libro"])
    C --- P(["Solicitar préstamo"])
    C --- D(["Devolver libro"])
    P -. "«include»" .-> R(["Registrar préstamo"])
    M(["Generar multa"]) -. "«extend»" .-> D
    X(["Buscar por categoría"]) -. "«extend»" .-> B
```

> **Se usan los símbolos de señal para registrar y validar datos.**
> **Por qué está mal:** esas figuras significan enviar un aviso y esperar a que llegue uno. Aquí el sistema hace ambas cosas.
> **Cómo mejorarlo:** usar actividades normales.

### Mejoras opcionales

- Guardar la reserva antes de mostrar que se completó. En el diagrama ocurren al mismo tiempo.
- Unir «Verificar disponibilidad» y «Verificar disponibilidad de copias», o aclarar la diferencia.
- Dividir el diagrama en carriles para distinguir lo que hace el usuario y lo que hace el sistema.
- Cambiar el título del marco, que dice «Modelo de casos de uso» en un diagrama de actividades.

## Conceptos para repasar

- [Casos de uso](../../Guia%20de%20estudio%20-%20Teoria.md#4-diagrama-de-casos-de-uso)
- [Diagrama de actividades](../../Guia%20de%20estudio%20-%20Teoria.md#5-diagrama-de-actividades)

[Volver a los trabajos](../README.md)
