# Mapa técnico del sitio «Mi Tiendita Online»

Es la planeación tal como se entregó. La revisión está en el [README](README.md).

## Rutas

| # | URL | Método | Vista o controlador | Descripción | Recursos | Capa | Consideraciones |
|---|---|---|---|---|---|---|---|
| 1 | `/` | GET | `home.index` | Página principal del sistema con bienvenida a los usuarios, ofertas destacadas y resumen de categorías de productos. | `styles.css` | Frontend | Muestra cierta cantidad de ofertas y categorias (las 5 más recientes), si se quieren ver todas las ofertas o todas las categorias, se redirge al usuario a /offers o /categories según el caso |
| 2 | `/offers` | GET | `offers.alloffers` | Ver lista de ofertas destacadas. | `styles.css` | Frontend | Se visualizan todas las ofertas destacadas. |
| 3 | `/offers` | GET | `offers` | Obtener lista de ofertas destacadas. | `offers.py` | Backend |  |
| 4 | `/categories` | GET | `categories.allcategories` | Ver lista de categorías de productos. | `styles.css` | Frontend | Se visualizan todas las categorias. |
| 5 | `/categories` | GET | `categories` | Obtener Lista de categorías de productos. | `categories.py` | Backend |  |
| 6 | `/products` | GET | `products.listproducts` | Ver los productos disponibles listados con imágenes, precios y descripciones además de un botón para agregarlos al carrito. También se incluye un buscador para encontrar productos de manera rápida. | `styles.css`, `products.css`, `search.js`, `/productsimages` | Frontend | Colocar paginación para que la carga sea por página y no todos los productos. En los productos que el usuario indique que quiere agregarlos al carrito, se hará la petición al backend |
| 7 | `/products` | GET | `products` | Obtener los productos disponibles listados para la sección de productos para los clientes | `products.py` | Backend | Devolver solo productos con estatus activo (lo cual lo gestiona el administrador) |
| 8 | `/products/search` | GET | `products` | Buscar un producto según el nombre, precio o descripción del producto | `products.py` | Backend | Devolver todas las coincidencias |
| 9 | `/products/{id}` | GET | `products.detail` | Ver detalles de un producto incluyendo un botón con el que puede agregarlo a su carrito | `styles.css`, `products.css` | Frontend | Si el usuario indica que quiere agregarlo al carrito, se hará la petición al backend |
| 10 | `/products/{id}` | GET | `products` | Obtener detalles de un producto | `products.py` | Backend |  |
| 11 | `/cart/product-add/{id}` | POST | `clientproducts` | Añadir producto al carrito | `clientproducts.py` | Backend | Solo agregar si hay al menos una unidad del producto, o la cantidad necesaria que se recibe |
| 12 | `/cart/my-products-list/{id}` | GET | `cart.mycart` | Mostrar al usuario sus productos agregados en el carrito y los precios totales, además de un botón para proceder a pagar | `styles.css`, `products.css`, `cart.js` | Frontend |  |
| 13 | `/cart/my-products-list/{id}` | GET | `clientproducts` | Obtener la lista de productos en el carrito por usuario | `clientproducts.py` | Backend | Solo se mostrarán los productos que el usuario tenga en su carrito. Si el usuario indica que quiere pagar, dirgirlo a la página de pago |
| 14 | `/checkout/pay` | GET | `checkout.pay` | Página de pago con formulario de datos del cliente y resumen del pedido | `styles.css`, `validation.js` | Frontend | Verificar que el carrito tenga productos. Los datos del formulario serán (nombre, dirección, correo electrónico). Para proceder, debe pulsar el botón de confirmación de compra una vez llenados sus datos. |
| 15 | `/checkout/pay` | POST | `checkoutpay` | Procesar el pago y crear la orden | `checkoutpay.py` | Backend | Validar datos, crear orden en BD, vaciar carrito |
| 16 | `/checkout/success` | GET | `checkout.success` | Página de confirmación de compra exitosa | `style.css` | Frontend | Mostrar número de orden generado |
| 17 | `/admin/products` | GET | `adminproducts` | Obtener lista de productos como administrador | `adminproducts.py` | Backend | Devolver tanto productos con estatus activos como inactivos |
| 18 | `/admin/products` | GET | `admin.products` | Ver lista de productos como administrador, en cada uno mostrando las opciones para ver detalles, editarlo o cambiarle su estatus | `styles.css`, `admin.css` | Frontend | Cada producto mostrado tendrá la opción para cambiar el estatus del producto. Vera productos incluso inactivos en caso de querer activarlos |
| 19 | `/admin/products` | POST | `adminproducts` | Crear un nuevo producto | `adminproducts.py` | Backend | Procesar la imagen en base64 |
| 20 | `/admin/products/create` | GET | `admin.createproduct` | Formulario para crear nuevo producto | `styles.css`, `admin.css`, `validation.js` | Frontend |  |
| 21 | `/admin/products/{id}` | GET | `adminproducts` | Obtener detalles de un producto | `adminproducts.py` | Backend |  |
| 22 | `/admin/products/{id}` | GET | `admin.detailproduct` | Ver detalles de un producto | `styles.css`, `admin.css` | Frontend |  |
| 23 | `/admin/products/{id}` | PUT | `adminproducts` | Actualizar un producto existente | `adminproducts.py` | Backend |  |
| 24 | `/admin/products/{id}/edit` | GET | `admin.editproduct` | Formulario para editar producto | `styles.css`, `admin.css`, `validation.js` | Frontend |  |
| 25 | `/admin/products/{id}` | PATCH | `adminproducts` | Actualizar el estatus de un producto | `adminproducts.py` | Backend | Realiza eliminación/activación lógica. |
| 26 | `/admin/dashboard` | GET | `admin.dashboard` | Visualización de un resumen de las ventas realizadas. | `styles.css`, `admin.css` | Frontend | Utilizar gràficas para mayor facilidad de lectura |
| 27 | `/admin/dashboard` | GET | `adminproducts` | Obtención del resumen de las ventas realizadas. | `adminproducts.py` | Backend | Permitir filtros para buscar en rangos de fecha |
| 28 | `/contact` | GET | `contact.contactform` | Mostrar al usuario el formulario de contacto con información básica como dirección y teléfono | `style.css`, `validation.js` | Frontend | Validar datos |
| 29 | `/contact` | POST | `contact` | Mandar el formulario con los datos proporcionados | `contact.py` | Backend | Validar correo y mostrar notificacion de enviado |

## Recursos estáticos

| Tipo | Ubicación | Uso |
|---|---|---|
| CSS | `static/css/style.css` | Estilo global del sitio web |
| CSS | `static/css/admin.css` | Estilos para el dashboard del administrador |
| CSS | `static/css/products.css` | Estilos para la sección de productos del sistema |
| JavaScript | `static/js/main.js` | Funciones globales para manejar la lógica de operación del lado del cliente. |
| JavaScript | `static/js/cart.js` | Funciones para gestionar el carrito de compras del cliente. |
| JavaScript | `static/js/validation.js` | Funciones de gestión de validaciones de campos de los fórmularios. |
| JavaScript | `static/js/search.js` | Funciones especializadas en la búsqueda y filtros de los productos. |
| Imágenes | `static/images/productsimages/*` | Imagenes representativas de los productos a mostrar. |
| Imágenes | `static/images/icons/*` | Imagenes correspondientes a la iconografía utilizada en el sistema. Este recurso se utiliza en todos los templates. |
| Imágenes | `static/images/banners/*` | Imagenes implemnetadas en los banners del sistema web. Este recurso se utiliza en todos los templates. |
| Imágenes | `static/images/logo/*` | Imagenes correspondientes a las variantes del logo del sistema. Este recurso se utiliza en todos los templates. |
| Plantillas HTML | `src/templates/home/*.html` | Vistas de la sección principal del sistema. |
| Plantillas HTML | `src/templates/categories/*.html` | Vistas correspondientes a la sección de categorias. |
| Plantillas HTML | `src/templates/offers/*.html` | Vistas correspondientes a la sección de ofertas. |
| Plantillas HTML | `src/templates/products/*.html` | Vistas correspondientes a la sección de productos. |
| Plantillas HTML | `src/templates/admin/*.html` | Vistas correspondientes a la sección de funciones de administrador. |
| Plantillas HTML | `src/templates/contact/*.html` | Vistas de la sección de contactos. |
| Plantillas HTML | `src/templates/checkout/*.html` | Vistas correspondientes a la sección de pagos. |
| Plantillas HTML | `src/templates/cart/*.html` | Vista del carrito del cliente. |
| Plantillas HTML | `src/templates/layouts/*.html` | Vistas dinámicas de estructuras de distintas páginas. |

## Estructura de carpetas

![Árbol de carpetas del proyecto](imagenes/estructura-de-directorios.webp)

El diagrama editable está en [estructura-de-directorios.drawio](estructura-de-directorios.drawio).

[Volver al trabajo](README.md)
