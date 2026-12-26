# Estructura del sitio «Mi Tiendita Online»

Planea una tienda en línea antes de programarla: sus rutas, sus archivos estáticos y su árbol de carpetas.

## Objetivo

Entregar el **mapa técnico** de un sitio: qué dirección atiende cada parte del sistema, con qué método y con qué archivos.

| Requisito | Dónde | Estado |
|---|---|---|
| Tabla con URL, método, vista, descripción, recursos y consideraciones | [mapa-del-sitio.md](mapa-del-sitio.md#rutas) | Cumple parcialmente: hay rutas que chocan |
| Lista de recursos estáticos | [mapa-del-sitio.md](mapa-del-sitio.md#recursos-estáticos) | Cumple parcialmente: un nombre no coincide |
| Estructura de directorios | [estructura-de-directorios.drawio](estructura-de-directorios.drawio) | Cumple parcialmente: faltan controladores |

## Cómo funciona

El sitio tiene tres zonas. El cliente recorre catálogo, carrito y pago; el administrador trabaja aparte.

```mermaid
flowchart TB
    I["/ Inicio"] --> C["/categories"] & O["/offers"] & P["/products"] & K["/contact"]
    P --> D["/products/{id}"] --> CA["/cart"] --> PA["/checkout/pay"] --> OK["/checkout/success"]
    A["/admin/dashboard"] --> AP["/admin/products"] --> E["crear · ver · editar"]
```

![Árbol de carpetas del proyecto](imagenes/estructura-de-directorios.webp)

## Ejecución

No hay código. El diagrama se abre en [draw.io](https://app.diagrams.net/).

### Configuración modificada

La hoja de cálculo se pasó a [mapa-del-sitio.md](mapa-del-sitio.md) para poder leerla aquí. El contenido es el mismo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación de las 29 rutas, los recursos y el árbol de carpetas entre sí.

### Lo que está bien

- Separa crear (`POST`), reemplazar (`PUT`), cambiar solo el estatus (`PATCH`) y consultar (`GET`).
- Los productos se desactivan en lugar de borrarse. Así las ventas antiguas conservan su producto.
- Anota reglas de negocio útiles: revisar existencias antes de agregar, paginar el catálogo y vaciar el carrito al pagar.

### Errores y cómo corregirlos

> **Hay pares de rutas con la misma dirección y el mismo método.** [mapa-del-sitio.md](mapa-del-sitio.md#rutas), por ejemplo las filas 2 y 3.
> **Por qué está mal:** `GET /offers` aparece como página y también como lista de datos. Un servidor no puede distinguirlas: siempre responderá la primera que esté registrada.
> **Cómo mejorarlo:** poner los datos bajo un prefijo propio: `/offers` para la página y `/api/offers` para los datos.

> **El carrito se pide con el identificador del usuario en la dirección.** Filas 12 y 13.
> **Por qué está mal:** quien cambie `/cart/my-products-list/7` por `/cart/my-products-list/8` podría ver el carrito de otra persona. Esta falla se llama referencia directa insegura a objetos, o IDOR.
> **Cómo mejorarlo:** usar `/cart` y tomar el usuario de la sesión, nunca de la dirección.

> **Falta el inicio de sesión.**
> **Por qué está mal:** hay carrito por usuario y zona de administración, pero ninguna ruta para entrar, salir o registrarse. Tampoco se anota qué rutas exigen permiso.
> **Cómo mejorarlo:** agregar `/login`, `/logout` y `/register`, y una columna «Acceso» con los valores público, cliente o administrador.

> **El carrito no permite quitar productos ni cambiar cantidades.**
> **Por qué está mal:** solo existe la ruta para agregar.
> **Cómo mejorarlo:** `PATCH /api/cart/items/{id}` y `DELETE /api/cart/items/{id}`.

> **La hoja de estilos tiene dos nombres.**
> **Por qué está mal:** casi todas las rutas piden `styles.css`, pero la lista de recursos y el árbol la llaman `style.css`. El navegador recibiría un 404 y la página saldría sin estilos.
> **Cómo mejorarlo:** elegir uno solo y usarlo en los tres documentos.

> **Varias vistas no tienen archivo.** [estructura-de-directorios.drawio](estructura-de-directorios.drawio)
> **Por qué está mal:** el mapa usa `home.index`, `cart.mycart`, `checkout.pay` y `admin.products`, pero la carpeta `controllers/` no contiene `home.py`, `cart.py`, `checkout.py` ni `admin.py`.
> **Cómo mejorarlo:** agregar esos archivos, o indicar en el mapa el controlador que sí existe.

### Mejoras opcionales

- Quitar los verbos de las direcciones: `POST /cart/items` en vez de `/cart/product-add/{id}`. El método ya dice la acción.
- Incluir las páginas de error 404 y 500 en el mapa.
- Subir la imagen del producto como archivo. En base64 ocupa cerca de un tercio más.

## Conceptos para repasar

- [Mapa técnico del sitio](../../Guia%20de%20estudio%20-%20Teoria.md#4-mapa-técnico-del-sitio)
- [Direcciones claras](../../Guia%20de%20estudio%20-%20Teoria.md#3-direcciones-y-metadatos)

[Volver a los trabajos](../README.md)
