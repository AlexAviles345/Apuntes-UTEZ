# Agenda de contactos

Agenda de consola que guarda nombres y teléfonos en un arreglo de tamaño fijo.

## Objetivo

Objetivo inferido del programa.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Definir la capacidad al iniciar | [App.java](Agenda/src/App.java#L9), líneas 9 a 14 | Cumple |
| Agregar un contacto si hay espacio | [`agregarContacto`](Agenda/src/Agenda.java#L28) | Cumple parcialmente |
| Eliminar por nombre | [`eliminarContacto`](Agenda/src/Agenda.java#L37) | Cumple |
| Buscar por nombre | [`buscarContacto`](Agenda/src/Agenda.java#L75) | Cumple |
| Listar los contactos | [`listarContactos`](Agenda/src/Agenda.java#L95) | Cumple |

## Cómo funciona

`Agenda` tiene un arreglo de `Contacto` y un contador. El contador indica cuántos contactos hay y también la siguiente posición libre.

Un arreglo no puede tener huecos si se quiere recorrer solo hasta el contador. Por eso, al eliminar, los contactos siguientes avanzan un lugar:

| | Posición 0 | Posición 1 | Posición 2 | Contador |
|---|---|---|---|---|
| Antes de eliminar a Ana | Ana | Beto | Carla | 3 |
| Después | Beto | Carla | `null` | 2 |

La búsqueda usa `equalsIgnoreCase`, así que `ana ruiz` encuentra a `Ana Ruiz`.

```text
Nombre del contacto: ana ruiz

------------------
Nombre: Ana Ruiz
Telefono: 5550000001
------------------
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Agenda/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cuatro operaciones funcionan; el teléfono se guarda con un tipo que no le conviene.
**Comprobado con:** capacidad 0, agenda llena, búsqueda sin importar mayúsculas, eliminación y letras en lugar de un teléfono.

### Lo que está bien

- Vuelve a pedir la capacidad si no es mayor que 0.
- Avisa cuando la agenda está llena o vacía antes de pedir más datos.
- Al eliminar no deja huecos.

### Errores y cómo corregirlos

> **El teléfono pierde los ceros iniciales.** [Contacto.java](Agenda/src/Contacto.java#L3), línea 3.
> **Por qué está mal:** es un `long`. Al guardar `0550000002` se muestra `550000002`. Un teléfono no se suma ni se compara como cantidad: es un texto formado por dígitos.
> **Cómo mejorarlo:** usar `String`, leerlo con `nextLine()` y revisar el formato.
>
> ```java
> String numero = leer.nextLine().trim();
> if (!numero.matches("\\d{10}")) {
>     System.out.println("El teléfono debe tener 10 dígitos");
> }
> ```

> **Escribir letras en el teléfono cierra el programa.** [App.java](Agenda/src/App.java#L39), línea 39.
> **Por qué está mal:** `nextLong()` lanza `InputMismatchException`. Lo mismo ocurre en el menú.
> **Cómo mejorarlo:** el cambio a `String` lo resuelve en el teléfono. En el menú se puede usar `hasNextInt()` antes de leer.

> **`setNumeroTelefono` recibe un `int`.** [Contacto.java](Agenda/src/Contacto.java#L21), línea 21.
> **Por qué está mal:** el atributo es `long`, y un número de 10 dígitos casi nunca cabe en un `int`.
> **Cómo mejorarlo:** el parámetro y el atributo deben tener el mismo tipo.

### Mejoras opcionales

- Buscar y eliminar repiten el mismo ciclo. Un método privado `buscarPosicion(String nombre)` serviría para los dos.
- Se pueden agregar dos contactos con el mismo nombre, y solo se encuentra el primero.
- `ArrayList` evita definir la capacidad y mover los elementos. Aquí el arreglo es útil porque deja ver cómo funciona por dentro.

## Conceptos para repasar

- [Operaciones frecuentes](../../Guia%20de%20estudio%20-%20Teoria.md#4-operaciones-frecuentes)
- [Arreglos de una dimensión](../../Guia%20de%20estudio%20-%20Teoria.md#1-arreglos-de-una-dimensión)

[Volver a los trabajos](../README.md)
