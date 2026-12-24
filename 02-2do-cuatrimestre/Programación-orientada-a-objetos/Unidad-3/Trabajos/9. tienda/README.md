# Tienda con carrito de compras

Tienda en consola con cinco productos, un carrito y un saldo inicial de $500.

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Mostrar los productos disponibles | `verArticulosDisponibles()` en [Tienda.java](Tienda/src/tienda/Tienda.java) | Cumple |
| Agregar productos al carrito | [CarritoDeCompras.java](Tienda/src/tienda/CarritoDeCompras.java) | Cumple parcialmente |
| Comprar y descontar existencias y saldo | `case 4` en `Tienda.java` | Cumple |
| Eliminar productos del carrito | `case 5` en `Tienda.java` | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart TD
    M{Menú} -->|3| A[Elegir producto y unidades]
    A --> B{¿Hay existencias?}
    B -->|Sí| C[Agregar al carrito]
    B -->|No| A
    M -->|4| D[Sumar precio por cantidad]
    D --> E{¿Alcanza el saldo?}
    E -->|Sí| F[Descontar existencias y saldo, vaciar carrito]
    E -->|No| G[Dinero insuficiente]
```

- `Producto` guarda nombre, precio y cantidad con atributos privados y métodos `get` y `set`.
- `CarritoDeCompras` usa tres `ArrayList`: nombres, identificadores y cantidades. La posición 0 de las tres listas describe el mismo producto.
- `Tienda` tiene el menú y el arreglo de productos.

Ejemplo: 2 de arroz ($20) y 3 de leche ($19).

```text
Contenido del carrito:
Arroz, 2 unidades
Leche, 3 unidades

Saldo disponible: $500.0
El total es de $97.0, seguro que desea comprar? 1)Si  2)No
```

Al confirmar, el arroz baja de 5 a 3 unidades y la leche de 10 a 7.

## Ejecución

```bash
javac -encoding UTF-8 -d out Tienda/src/tienda/*.java
java -cp out tienda.Tienda
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La compra normal es correcta. Algunas opciones fuera de rango detienen el programa y se puede comprar más de lo que hay.
**Comprobado con:** compra completa, saldo insuficiente, producto repetido, producto agotado y posiciones que no existen.

### Lo que está bien

- El total multiplica precio por cantidad.
- Las existencias bajan al pagar, no al agregar al carrito.
- El saldo se revisa antes de comprar.

### Errores y cómo corregirlos

> **Se pueden comprar más unidades de las que existen.** [Tienda.java](Tienda/src/tienda/Tienda.java), línea 62.
> **Por qué está mal:** solo compara la cantidad pedida con las existencias. No considera las unidades que ya están en el carrito. Con 5 de arroz se pueden agregar 5 y luego otras 5, y la existencia queda en -5.
> **Cómo mejorarlo:** restar lo que ya está en el carrito. Primero, un método en `CarritoDeCompras`:
>
> ```java
> public int unidadesDe(int idArticulo) {
>     int total = 0;
>     for (int i = 0; i < idArticulos.size(); i++) {
>         if (idArticulos.get(i) == idArticulo) {
>             total += cantidadArticulos.get(i);
>         }
>     }
>     return total;
> }
> ```

> **Elegir un producto que no existe detiene el programa.** Misma línea.
> **Por qué está mal:** con la opción 9 se busca `productos[8]` en un arreglo de 5 y se lanza `ArrayIndexOutOfBoundsException`.
> **Cómo mejorarlo:** validar la opción antes de usarla. El siguiente punto muestra el código.

> **Un producto agotado deja al usuario en un ciclo sin salida.** Líneas 58 a 68.
> **Por qué está mal:** si hay 0 unidades, ninguna cantidad cumple la condición y el programa la pide para siempre.
> **Cómo mejorarlo:** calcular primero las unidades disponibles. Este código reemplaza las líneas 57 a 69 y corrige los tres errores.
>
> ```java
> if (opc2 >= 1 && opc2 <= productos.length) {
>     Producto producto = productos[opc2 - 1];
>     int disponibles = producto.getCantidad() - carrito.unidadesDe(opc2 - 1);
>
>     if (disponibles == 0) {
>         System.out.println("Ya no quedan unidades de " + producto.getNombre());
>     } else {
>         do {
>             System.out.print("Ingrese el numero de unidades que desea (1 a " + disponibles + "): ");
>             cantidadProductos = leer.nextInt();
>         } while (cantidadProductos < 1 || cantidadProductos > disponibles);
>         carrito.agregarArticulo(producto.getNombre(), opc2 - 1, cantidadProductos);
>         System.out.println("Has agregado correctamente las unidades al carrito");
>     }
> } else if (opc2 != 6) {
>     System.out.println("Ese articulo no existe");
> }
> ```

> **Eliminar una posición que no existe detiene el programa.** Línea 120.
> **Por qué está mal:** la condición revisa `opc`, que es la opción del menú, en lugar de `opc2`, que es la posición elegida. Por eso casi siempre se cumple y `remove` lanza `IndexOutOfBoundsException`.
> **Cómo mejorarlo:** usar `if (opc2 >= 1 && opc2 <= carrito.tamañoCarrito())`.

### Mejoras opcionales

- Una clase `LineaCarrito` con el producto y la cantidad reemplaza las tres listas y evita que se desordenen.
- `calcularTotalCompra()` no se usa y olvida multiplicar por la cantidad. Conviene corregirlo y llamarlo desde el menú, o borrarlo.
- La compra se confirma con cualquier número distinto de 2. Es más seguro comprar solo si la respuesta es 1.
- La opción 6 muestra "Opcion incorrecta" antes de salir. Agrega un `case 6` con `break`.
- El código comentado de `Producto.java` (líneas 41 a 53) se puede borrar.

## Conceptos para repasar

- [Encapsulamiento en la práctica](../../Guia%20de%20estudio%20-%20Teoria.md#2-encapsulamiento-en-la-práctica)
- [Arreglos y ArrayList](../../Guia%20de%20estudio%20-%20Teoria.md#6-arreglos-y-arraylist)
- [Excepciones](../../Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)

[Volver a los trabajos](../README.md)
