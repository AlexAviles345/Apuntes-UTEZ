# Turnos de clínica con cola propia

Repite la simulación de pacientes, ahora con la cola circular construida en clase. Agrega un método para mostrar quién falta.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Atender a los pacientes en orden | [App.java](CustomQueueClinica/src/App.java#L13), líneas 13 a 25 | Cumple |
| Mostrar los que siguen en espera | [`mostrarEstadoQueue`](CustomQueueClinica/src/App.java#L28) | Cumple |

## Cómo funciona

La cola propia no se puede imprimir directamente, como la de Java. El método `mostrarEstadoQueue` lo resuelve en dos pasos:

1. Vacía la cola en otra auxiliar y va armando el texto.
2. Regresa todo a la cola original para no perder a nadie.

```text
Se esta atendiendo a Paciente 1
El siguiente paciente es Paciente 2
Cola: Paciente 2 -> Paciente 3 -> Paciente 4 -> Paciente 5 -> 
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out CustomQueueClinica/src/*.java
java -cp out App
```

Al compilar aparece el aviso `uses unchecked or unsafe operations`. No impide ejecutarlo; se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** ejecución completa, revisando que la cola se conserve después de mostrarla.

### Lo que está bien

- Recupera la cola original después de imprimirla.
- Los comentarios explican para qué sirve cada ciclo.

### Mejoras opcionales

- **Tipo del parámetro.** [App.java](CustomQueueClinica/src/App.java#L28), línea 28: recibe `Queue` sin indicar el tipo, y de ahí viene el aviso al compilar. Con `Queue<String> cola` desaparece.
- **Mostrar sin vaciar.** Si el método está dentro de `Queue`, puede leer el arreglo sin modificarlo:

  ```java
  @Override
  public String toString() {
      String cadena = "";
      for (int i = 0; i < itemsNumber; i++) {
          cadena += items[(head + i) % arrLength] + " -> ";
      }
      return cadena;
  }
  ```

  Con esto basta `System.out.println("Cola: " + queue);`.

## Conceptos para repasar

- [Cola circular](../../Guia%20de%20estudio%20-%20Teoria.md#4-cola-circular)
- [Genéricos](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#1-genéricos)

[Volver a los trabajos](../README.md)
