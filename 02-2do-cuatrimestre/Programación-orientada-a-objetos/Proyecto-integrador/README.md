# Joyería

Tienda de joyería hecha con JavaFX. Tiene cuentas de cliente y administrador, catálogo, carrito, descuentos y una pantalla de gestión.

Los requerimientos y los diagramas están en [Análisis de una joyería](../../Metodologías-y-modelado-de-desarrollo-de-software/Proyecto-integrador/README.md).

| Catálogo | Artículo con descuento |
|---|---|
| ![Catálogo con nueve joyas por página y un menú superior](imagenes/02-catalogo.webp) | ![Detalle de un collar con el precio anterior y el precio con 20 % de descuento](imagenes/03-articulo.webp) |

| Carrito | Pedido |
|---|---|
| ![Carrito con dos artículos y un botón para quitar cada uno](imagenes/04-carrito.webp) | ![Resumen del pedido con precio, cantidad y total](imagenes/05-pedido.webp) |

| Inicio de sesión | Gestión del administrador |
|---|---|
| ![Pantalla de inicio de sesión con usuario, contraseña y enlace para crear cuenta](imagenes/01-login.webp) | ![Edición de nombre, precio, cantidad y descripción de un artículo](imagenes/06-gestion.webp) |

## Objetivo

Proyecto en equipo. El objetivo se deduce del programa: aplicar clases, herencia, listas, archivos y ventanas en una sola aplicación.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Crear cuenta e iniciar sesión | [CrearCuentaController](Joyeria/src/controlador/CrearCuentaController.java) y [LoginController](Joyeria/src/controlador/LoginController.java) | Cumple parcialmente |
| Dos tipos de usuario con distinto comportamiento | [Usuario](Joyeria/src/modelo/Usuario.java), [Cliente](Joyeria/src/modelo/Cliente.java) y [Administrador](Joyeria/src/modelo/Administrador.java) | Cumple |
| Catálogo por páginas, cargado desde archivos | [MenuPrincipalController](Joyeria/src/controlador/MenuPrincipalController.java) | Cumple |
| Comprar un artículo o todo el carrito | [ComprarArticulosController](Joyeria/src/controlador/ComprarArticulosController.java) | Cumple parcialmente |
| Descuento según lo gastado | `calcularDescuento()` | No cumple para clientes |
| Editar el perfil | [ModificarDatosCuentaController](Joyeria/src/controlador/ModificarDatosCuentaController.java) | Cumple parcialmente |
| Suspender clientes y editar artículos | [GestionAppController](Joyeria/src/controlador/GestionAppController.java) | Cumple |
| Recuperar contraseña y filtrar por categoría | Aparecen en pantalla sin función | Pendiente |

## Tecnologías y estructura

Java 8 y JavaFX. También funciona con Java 21 y JavaFX por separado.

```text
Joyeria/src/
├── joyeria/       # Clase principal: crea las cuentas de prueba y abre el inicio de sesión
├── modelo/        # Usuario, Cliente, Administrador y Articulo
├── vista/         # Una vista FXML por pantalla
├── controlador/   # Un controlador por vista
└── recursos/      # Imágenes y archivos de texto con los productos
```

## Cómo funciona

### Clases del modelo

```mermaid
classDiagram
    class Usuario {
        <<abstract>>
        #String usuarioCuenta
        #double cantidadDinero
        #double dineroGastado
        #double cantidadDescuento
        #ArrayList idArticulos
        #ArrayList cantidadArticulos
        +calcularDescuento()*
        +mensajeDescuentosDisponibles()* String
        +agregarArticuloCarrito(int, int)
    }
    class Cliente {
        +calcularDescuento()
        +agregarNuevoCliente(Cliente[], Cliente)$ Cliente[]
    }
    class Administrador {
        +calcularDescuento()
        +modificarEstadoCliente(Cliente, boolean) Cliente
    }
    class Articulo {
        -String nombreArticulo
        -double precio
        -int unidadesDisponibles
        -String rutaImagen
    }
    Usuario <|-- Cliente
    Usuario <|-- Administrador
    Usuario ..> Articulo : guarda su id en el carrito
```

El descuento muestra para qué sirve el polimorfismo. `ComprarArticulosController` trabaja con un `Usuario` y cada tipo responde distinto:

| | Cliente | Administrador |
|---|---|---|
| Descuento inicial | 0 % | 20 % |
| Por cada $10,000 gastados | +10 % | +10 % |
| Límite que se buscaba | 40 % | 70 % |

### Recorrido por las pantallas

```mermaid
flowchart LR
    L[Inicio de sesión] --> M[Catálogo]
    N[Crear cuenta] --> M
    L --> N
    M --> A[Artículo]
    M --> K[Carrito]
    A --> P[Pedido]
    K --> P
    P --> M
    M --> E[Perfil]
    M --> G[Gestión: solo administrador]
    M --> S[Contacto y términos]
```

1. Cada botón carga otra vista con `FXMLLoader` y obtiene su controlador.
2. El controlador actual le entrega los datos con un método `init(...)`: la ventana, el usuario y los artículos.
3. Al regresar, llama a `show(...)` del controlador anterior y le devuelve los datos actualizados.

Los datos viven en la memoria. Al cerrar el programa se pierden las cuentas nuevas, las compras y los cambios.

### Archivos de productos

`infoProductos.txt` tiene un producto por línea, con los campos separados por `|`:

```text
Anillo dorado con piedra central|1980|11/03/2024|5|/recursos/joya_0002.png
```

El orden es nombre, precio, fecha, unidades e imagen. La línea 2 de `descripcionProductos.txt` describe el producto de la línea 2. `line.split("\\|")` separa los campos; la barra se escapa porque `split` recibe una expresión regular, y en ella `|` significa «o».

## Ejecución

Ejecuta los comandos desde la carpeta `Joyeria`, porque el programa busca `src/recursos` a partir de ahí.

Con Java 8 de Oracle, que ya incluye JavaFX:

```bash
cd Joyeria
javac -encoding UTF-8 -d out src/joyeria/*.java src/modelo/*.java src/controlador/*.java
cp -r src/vista src/recursos out/
java -Dfile.encoding=UTF-8 -cp out joyeria.Joyeria
```

Con Java 11 o posterior, descarga JavaFX de [openjfx.io](https://openjfx.io/) y agrega a `javac` y a `java` estas opciones:

```bash
--module-path "RUTA_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml
```

Cuentas de prueba:

| Tipo | Usuario | Contraseña |
|---|---|---|
| Cliente | `cliente` | `demo-cliente` |
| Administrador | `admin` | `demo-admin` |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Todas las pantallas funcionan y se puede completar una compra. El descuento de clientes y las existencias del carrito tienen errores que afectan los cobros.
**Comprobado con:** recorrido completo como cliente y como administrador en Java 8, y una compra en Java 21. Las correcciones propuestas también se ejecutaron.

### Lo que está bien

- El modelo, las vistas y los controladores están separados.
- La clase abstracta `Usuario` evita repetir el carrito y los datos de la cuenta.
- Las acciones importantes piden confirmación.
- Los controles se deshabilitan cuando no hay existencias o no se aceptan los términos.

### Errores y cómo corregirlos

> **El descuento del cliente crece con cada compra.** [Cliente.java](Joyeria/src/modelo/Cliente.java), línea 36.
> **Por qué está mal:** `cantidadDescuento += desc` suma sobre el descuento anterior. Después de gastar $23,000 corresponde 20 %, pero con cada compra siguiente pasa a 40 %, 60 %, 80 % y 100 %. En la sexta compra, los artículos son gratis.
> **Cómo mejorarlo:** empezar de cero antes del ciclo, como ya hace `Administrador` con su 20 % inicial.
>
> ```java
> cantidadDescuento = 0;
> ```

> **Se pueden vender más unidades de las que hay.** [MenuPrincipalController.java](Joyeria/src/controlador/MenuPrincipalController.java), líneas 486 a 489 y 498 a 501.
> **Por qué está mal:** `encontrarArticuloCarrito` devuelve una **posición** y `existenciaArticuloCarrito` espera un **id**. La condición casi nunca coincide y el carrito no se ajusta. Con 5 anillos se pueden poner 4 en el carrito, comprar 4 directamente y después comprar el carrito: se venden 8.
> **Cómo mejorarlo:** revisar si la posición existe.
>
> ```java
> int posicion = this.cliente.encontrarArticuloCarrito(articulo.getIdArticulo());
> if (posicion != -1) {
>     this.cliente.actualizarArticulosCarrito(posicion, articulo.getUnidadesDisponibles());
> }
> ```
>
> [Usuario.java](Joyeria/src/modelo/Usuario.java) tiene la misma confusión en la línea 224, y puede quitar del carrito un artículo distinto. Debe ser `eliminarArticuloCarrito(idArticulos.get(posicion))`.

> **La contraseña se muestra en la consola.** [ModificarDatosCuentaController.java](Joyeria/src/controlador/ModificarDatosCuentaController.java), línea 139. Además, el campo del inicio de sesión es un `TextField` y la contraseña se ve al escribirla.
> **Por qué está mal:** una contraseña no debe aparecer en pantalla ni en registros.
> **Cómo mejorarlo:** borrar el `println` y usar `PasswordField` en [LoginFXML.fxml](Joyeria/src/vista/LoginFXML.fxml), línea 44. En una aplicación real, también se guarda un *hash* en lugar del texto.

> **Sin fecha de nacimiento se crea la cuenta y después no abre el perfil.** [CrearCuentaController.java](Joyeria/src/controlador/CrearCuentaController.java), línea 103.
> **Por qué está mal:** `getValue() + ""` convierte `null` en el texto `"null"`, que no está vacío y pasa la validación. Al abrir el perfil, ese texto no se puede dividir en día, mes y año, y se lanza `ArrayIndexOutOfBoundsException`.
> **Cómo mejorarlo:** revisar el valor antes de convertirlo.
>
> ```java
> LocalDate fecha = dateFechaNacimiento.getValue();
> fechaNacimiento = fecha == null ? "" : fecha.toString();
> ```

> **Repetir el usuario de una cuenta nueva provoca una excepción.** Misma clase, líneas 130 a 153.
> **Por qué está mal:** usa la misma posición en el arreglo de clientes y en el de administradores. Si el duplicado es el cliente 1, busca `admins[1]`, que no existe. Tampoco avisa si el usuario solo cambia en mayúsculas.
> **Cómo mejorarlo:** obtener primero la cuenta encontrada y comparar solo con ella.
>
> ```java
> Usuario existente = idCliente != -1 ? clientes[idCliente] : admins[idAdmin];
> if (existente.getUsuarioCuenta().equalsIgnoreCase(nombreUsuario)) {
>     mandarNotificacionUsuario(2, "Advertencia", "El usuario ya está ocupado");
> } else {
>     mandarNotificacionUsuario(2, "Advertencia", "El correo ya pertenece a otra cuenta");
> }
> ```

> **Buscar sin escribir un id no muestra el aviso.** [GestionAppController.java](Joyeria/src/controlador/GestionAppController.java), línea 107.
> **Por qué está mal:** `getText() != ""` compara si son el mismo objeto, no si el texto es igual. La condición se cumple y `parseInt("")` lanza `NumberFormatException`. Con letras ocurre lo mismo.
> **Cómo mejorarlo:** convertir el id dentro de un `try` y mostrar el aviso en `catch (NumberFormatException e)`.

> **Los acentos se ven mal en Java 8 para Windows y el programa depende de la carpeta actual.** `MenuPrincipalController.java`, líneas 318 y 352.
> **Por qué está mal:** `FileReader` usa la codificación del sistema, y los archivos están en UTF-8: «corazón» aparece como «corazÃ³n». Además, `new File("src/recursos/...")` no existe al distribuir el programa en un `.jar`.
> **Cómo mejorarlo:** leer el archivo como recurso e indicar la codificación.
>
> ```java
> new BufferedReader(new InputStreamReader(
>         getClass().getResourceAsStream("/recursos/infoProductos.txt"), StandardCharsets.UTF_8))
> ```

### Mejoras opcionales

- `asignarArticulosPantalla()` repite el mismo bloque nueve veces. Con arreglos de `ImageView`, `Text` y `HBox` queda en un solo ciclo.
- Los controladores tienen métodos duplicados para cliente y administrador. Como ambos son `Usuario`, basta uno.
- `mandarNotificacionUsuario` se repite en seis clases. Puede ser un método estático en una clase de apoyo.
- Un `ArrayList` reemplaza los métodos que copian arreglos para agregar un elemento.
- `numArticulosComprados` nunca se actualiza y la pantalla de gestión siempre muestra 0.
- Guardar los datos en una base evitaría perderlos al cerrar.

## Conceptos para repasar

- [Clases abstractas e interfaces](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#5-clases-abstractas-e-interfaces)
- [Arreglos y ArrayList](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-arreglos-y-arraylist)
- [Excepciones](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#7-excepciones)
- [Interfaces gráficas con JavaFX](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#8-interfaces-gráficas-con-javafx)

[Volver a la materia](../README.md)
