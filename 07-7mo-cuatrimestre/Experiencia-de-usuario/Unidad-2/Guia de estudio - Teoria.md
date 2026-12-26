# Diseño de interfaces

Cómo se dibuja una interfaz clara: guías de estilo, botones, iconos, formularios, letra, bocetos, cuadrícula, componentes y color.

## Tabla de Contenidos

1. [Guías de estilo](#1-guías-de-estilo)
2. [Material Design y las guías de Apple](#2-material-design-y-las-guías-de-apple)
3. [Botones](#3-botones)
4. [Iconos](#4-iconos)
5. [Formularios](#5-formularios)
6. [Tipografía](#6-tipografía)
7. [Del boceto al diseño](#7-del-boceto-al-diseño)
8. [Auto Layout](#8-auto-layout)
9. [Cuadrícula](#9-cuadrícula)
10. [Componentes y variantes](#10-componentes-y-variantes)
11. [Color](#11-color)
12. [Práctica](#12-práctica)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Guías de estilo

Una guía de estilo reúne las reglas visuales de un producto: cómo se ven y cómo se comportan sus partes.

| Contiene | Ejemplo |
|---|---|
| Tipografía | Tamaños, grosores y para qué se usa cada uno |
| Color | Primario, grises, éxito, advertencia, error |
| Botones | Estilos y estados |
| Iconos | De qué paquete salen y qué grosor tienen |
| Espacios | Márgenes, bordes, sombras |
| Comportamiento | Qué pasa al pasar el cursor, al tocar y al fallar |

Con ella, cinco personas pueden trabajar en el mismo producto sin que parezcan cinco productos. También ahorra discusiones: el color del botón ya está decidido.

---

## 2. Material Design y las guías de Apple

Google y Apple publican las suyas. Seguirlas ayuda porque la gente ya conoce esos patrones.

| | Material Design | Guías de Apple |
|---|---|---|
| **De quién** | Google | Apple |
| **Dónde se usa** | Android y web | iPhone, iPad, Mac |
| **Idea central** | Superficies en capas, con sombra, color y movimiento | El contenido es lo principal y la interfaz no estorba |
| **Principios** | Consistencia, jerarquía clara, movimiento con sentido | Claridad, respeto por el contenido, profundidad |
| **Letra** | Roboto | San Francisco |
| **Navegación típica** | Barra inferior, menú lateral, botón flotante | Barra inferior, regresar deslizando desde el borde |

El nombre oficial de las de Apple es **Human Interface Guidelines**. **Cupertino** es como Flutter llama a los componentes que imitan ese estilo. Por eso verás los dos nombres.

Las dos cambian cada cierto tiempo. Revisa siempre la versión actual.

### ¿Cuál uso?

- **Solo Android o web:** Material.
- **Solo iPhone:** las guías de Apple.
- **Las dos plataformas:** un estilo propio, respetando lo que cada una espera. Por ejemplo, cómo se regresa a la pantalla anterior.

---

## 3. Botones

Un botón hace algo cuando se toca. Su texto debe decir **qué** va a pasar: «Guardar cambios» es mejor que «Aceptar».

### Por importancia

![Tres botones: primario relleno, secundario con contorno y terciario como enlace](imagenes/botones-jerarquia.webp)

Un **CTA** (*call to action*, llamada a la acción) es el botón que invita a dar un paso importante: «Crear cuenta», «Comprar ahora». Se ve como un primario. La diferencia es su objetivo: convencer, no solo avanzar.

### Por aspecto

| Tipo | Cuándo |
|---|---|
| **Relleno** | Acción principal |
| **Contorno** | Acción secundaria |
| **Solo texto** | Acción poco frecuente |
| **Texto con icono** | Para reconocerlo más rápido |
| **Solo icono** | Únicamente si todos lo conocen. Necesita un nombre para los lectores de pantalla |

Las esquinas rectas se perciben más serias. Las redondeadas, más amigables. Elige una y úsala en todo el producto.

### Estados

![Seis estados de un botón: normal, con el cursor encima, con foco de teclado, presionado, desactivado y cargando](imagenes/botones-estados.webp)

- El **foco** indica dónde está quien navega con teclado. No lo quites.
- El estado **cargando** evita que alguien toque dos veces y pague doble.

### Tamaño

El área que responde al dedo puede ser mayor que lo que se ve:

![El icono mide 24 por 24, pero la zona que responde mide 48 por 48; dos botones muy juntos enciman sus zonas](imagenes/area-tactil.webp)

| Referencia | Área mínima |
|---|---|
| Apple | 44 × 44 puntos |
| Material Design | 48 × 48 dp |
| WCAG, nivel AA | 24 × 24 píxeles CSS, o suficiente separación |

Para el teléfono, usa 44 o 48. El de WCAG es el mínimo aceptable, no la meta.

### Orden

Es común poner el primario a la derecha y el secundario a la izquierda. En el teléfono, el botón importante también se puede poner a todo lo ancho, para alcanzarlo con cualquier mano. Lo que más importa es **no cambiar el orden entre pantallas**.

Separa las acciones que no se pueden deshacer: «Eliminar cuenta» no va pegado a «Guardar».

---

## 4. Iconos

Un icono comunica una idea con un dibujo sencillo. Ayuda porque casi nadie lee la pantalla completa: la recorre buscando algo.

| Tipo | Qué hace | Ejemplo |
|---|---|---|
| **Aclarativo** | Acompaña a un texto | Un avión junto a «Vuelos» |
| **Interactivo** | Es un botón | El corazón que guarda en favoritos |

![Iconos de línea, iconos rellenos, iconos con estilos mezclados y una barra con relleno solo en la sección activa](imagenes/iconos.webp)

### Consejos

1. **Usa un paquete completo**, no iconos sueltos. Así coinciden en grosor y estilo. Algunos gratuitos son [Lucide](https://lucide.dev/), [Material Symbols](https://fonts.google.com/icons) y [Tabler](https://tabler.io/icons).
2. **No mezcles estilos.** La excepción común es la barra de navegación.
3. **Que sean simples.** Si hay que explicarlo, no funciona.
4. **Ponles texto** siempre que se pueda. Muy pocos se entienden solos: buscar, cerrar, inicio, menú.
5. Un tamaño habitual es 24 × 24, con línea de 2 píxeles.

---

## 5. Formularios

Su meta es que la persona **termine**. Cada campo extra es un motivo para irse.

### Elegir el control

![Campo de texto, lista desplegable, botones de opción, casillas e interruptor](imagenes/formulario-controles.webp)

| Necesitas | Usa |
|---|---|
| Texto libre | Campo de texto |
| Una de pocas opciones (2 a 5) | Botones de opción: se ven todas |
| Una de muchas opciones | Lista desplegable, con buscador si es larga |
| Varias opciones | Casillas |
| Encender o apagar algo al momento | Interruptor |

La diferencia entre casilla e interruptor: la casilla se aplica al enviar el formulario. El interruptor, de inmediato.

### Estados de un campo

![Un campo de correo vacío, con foco, con error y válido](imagenes/formulario-estados.webp)

### Buenas prácticas

- **La etiqueta va fuera del campo y siempre visible.** El texto gris de ejemplo desaparece al escribir, así que no la reemplaza.
- **Explica por qué pides un dato delicado:** «Tu teléfono solo se usa para avisarte de la entrega».
- **Marca lo opcional.** Si algo no es necesario, mejor no lo pidas.
- **Avisa del error al salir del campo**, no mientras la persona apenas escribe.
- **Di cómo corregirlo:** «Falta el final del correo», no «Dato inválido».
- **No borres lo escrito** si algo falla.
- **Muestra el teclado correcto** en el teléfono: numérico para el código postal.
- **Que el texto de la casilla también se pueda tocar.**

---

## 6. Tipografía

- **Tipo de letra** (*typeface*): la familia completa. Roboto.
- **Fuente** (*font*): un estilo de esa familia. Roboto en negrita.

![A la izquierda, una escala de tamaños de 32 a 12; a la derecha, letras sin serifa, con serifa y manuscrita](imagenes/tipografia.webp)

### Elegir una

- Que se lea bien en tamaño pequeño y en grande.
- Que tenga varios grosores: normal, medio y negrita al menos.
- Que incluya acentos y ñ.
- Que `I`, `l` y `1` se distingan.
- Una o dos familias por producto. [Google Fonts](https://fonts.google.com/) tiene muchas gratuitas.

### Tamaños

| Plataforma | Texto normal recomendado |
|---|---|
| Apple | 17 puntos |
| Material Design | 16 sp |
| Web | 16 píxeles |

**No reduzcas la letra para que quepa más.** Quita contenido o repártelo mejor.

### Escala

Es una lista corta de tamaños permitidos, por ejemplo **12, 14, 16, 20, 24 y 32**. Si hace falta algo mayor, se avanza de 8 en 8: 40, 48. Así no terminas con textos de 17, 18 y 19 que se ven casi iguales.

Dos ajustes que ayudan a leer: un interlineado cercano a 1.5 y líneas de unos 45 a 75 caracteres.

---

## 7. Del boceto al diseño

![La misma pantalla como boceto a mano, como wireframe con cajas y textos, y como diseño con color](imagenes/boceto-wireframe-diseno.webp)

| | Boceto | *Wireframe* | Diseño |
|---|---|---|---|
| Tiempo | Minutos | Horas | Días |
| Muestra | Una idea | Estructura y contenido | Aspecto final |
| Color e imágenes | No | No | Sí |
| Sirve para | Explorar muchas opciones | Acordar qué va en cada lugar | Construirlo |

### Bocetos

Dibuja **varias** ideas para la misma pantalla antes de elegir. No importa que sea feo: importa que se entienda.

| Forma | Representa |
|---|---|
| Caja | Sección o tarjeta |
| Caja con una X | Imagen |
| Línea | Texto |
| Círculo | Foto de perfil o icono |
| Flecha | A dónde lleva |

Si el equipo discute el color en esta etapa, se está adelantando.

### *Wireframes*

Definen qué elementos hay, en qué orden y qué hace cada uno. Usa textos parecidos a los reales: un título de tres palabras y uno de quince no ocupan lo mismo.

---

## 8. Auto Layout

En Figma, Auto Layout hace que un marco acomode su contenido solo. Funciona como [Flexbox en CSS](../../../05-5to-cuatrimestre/Desarrollo-m%C3%B3vil-multiplataforma/Unidad-1/Guia%20de%20estudio%20-%20CSS%20y%20Bootstrap.md#5-flexbox).

![El relleno separa el contenido del borde y el espaciado separa los elementos; un botón crece con su texto](imagenes/auto-layout.webp)

| En Figma | En CSS | Qué controla |
|---|---|---|
| Dirección horizontal o vertical | `flex-direction` | Uno al lado del otro o uno debajo del otro |
| Relleno (*padding*) | `padding` | Espacio entre el contenido y el borde |
| Espaciado (*gap*) | `gap` | Espacio entre los elementos |
| Ajustar al contenido (*hug*) | `width: fit-content` | El marco mide lo que mide su contenido |
| Llenar (*fill*) | `flex: 1` | El elemento ocupa el espacio libre |

Se agrega con `Shift + A`. Si cambias el texto de un botón, crece solo. Si quitas un elemento de una lista, los demás se acomodan.

---

## 9. Cuadrícula

Divide la pantalla en columnas para alinear los elementos.

![Cuadrícula de 12 columnas en computadora y de 4 en teléfono, con margen, separación y columna señalados](imagenes/cuadricula.webp)

| Parte | Qué es |
|---|---|
| **Columna** | Donde va el contenido |
| **Separación** (*gutter*) | El espacio entre columnas |
| **Margen** | El espacio a los lados |

| | Columnas | Separación | Margen |
|---|---|---|---|
| Computadora | 12 | 16 a 24 px | Amplio. 160 px en un diseño de 1440 |
| Tableta | 8 | 16 a 24 px | 24 a 32 px |
| Teléfono | 4 | 16 a 20 px | 16 a 24 px |

Son valores comunes, no obligatorios. Se usan 12 columnas porque se dividen fácil: en 2, 3, 4 o 6 partes.

El contenido ocupa columnas completas. Nunca termina dentro de una separación.

---

## 10. Componentes y variantes

Un **componente** es una pieza que se diseña una vez y se reutiliza.

```mermaid
flowchart TD
    M["Componente principal<br/>Botón"] --> A["Copia en Inicio"]
    M --> B["Copia en Pago"]
    M --> C["Copia en Perfil"]
```

- El **componente principal** guarda el diseño.
- Cada **copia** (*instancia*) lo hereda. Si cambias el color del principal, cambian todas.
- En una copia puedes cambiar lo propio de ese lugar, como el texto.

Las **variantes** agrupan versiones del mismo componente:

| Propiedad | Valores |
|---|---|
| Tipo | primario, secundario, terciario |
| Estado | normal, encima, foco, presionado, desactivado |
| Tamaño | mediano, grande |

Así hay un solo «Botón» con opciones, no treinta botones sueltos. Es la misma idea que un [componente de React](../../../05-5to-cuatrimestre/Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#5-componentes-y-props) con sus propiedades.

---

## 11. Color

### Tono, saturación y luminosidad

![Tres franjas: el tono cambia de color, la saturación va de gris a intenso y la luminosidad va de negro a blanco](imagenes/color-hsl.webp)

- **Tono:** qué color es.
- **Saturación:** qué tan intenso es. Al 0 % queda gris.
- **Luminosidad:** qué tan claro es. Al 0 % es negro y al 100 % es blanco.

Un **tinte** es un color aclarado. Una **sombra** es un color oscurecido.

### Armar una paleta

![Escala del color primario, escala de grises y colores de éxito, advertencia y error](imagenes/color-paleta.webp)

1. **Primario:** el de la marca. Para botones, enlaces y lo seleccionado.
2. **Sus tintes y sombras:** los claros para fondos, los oscuros para textos.
3. **Grises:** para textos, bordes y fondos. Se crean cambiando la **luminosidad**, con la saturación baja o en cero.
4. **Avisos:** verde para éxito, amarillo o naranja para advertencia y rojo para error.
5. **Secundario,** solo si hace falta.

Una guía para repartirlo: cerca de 60 % neutro, 30 % de un color de apoyo y 10 % del color que llama la atención.

### Contraste

![Cuatro textos con su contraste: gris claro y celeste sobre blanco no se leen bien; gris oscuro sobre blanco y blanco sobre azul sí](imagenes/color-contraste.webp)

| Elemento | Contraste mínimo (nivel AA) |
|---|---|
| Texto normal | 4.5 a 1 |
| Texto grande: 24 px, o 18.7 px en negrita | 3 a 1 |
| Bordes de campos e iconos con significado | 3 a 1 |

Mídelo con una herramienta, no a ojo. La [de WebAIM](https://webaim.org/resources/contrastchecker/) es gratuita.

**El color no debe ser la única señal.** Cerca de uno de cada doce hombres no distingue bien algunos colores. Agrega un icono o un texto, como en los avisos de la figura.

### Emociones

El color influye en cómo se percibe algo, pero depende de la cultura y del contexto. El rojo puede ser peligro, una oferta o una fiesta. No elijas solo por una tabla de significados: pruébalo con personas.

---

## 12. Práctica

**Botones.** Diseña cuatro: primario, secundario, terciario y de solo icono. Dibuja sus estados y conviértelos en un componente con variantes.

**Formulario.** Diseña el registro de una biblioteca con nombre, correo, estado, intereses y tipo de credencial. Elige el control adecuado para cada dato.

<details>
<summary>Una solución para el formulario</summary>

| Dato | Control | Por qué |
|---|---|---|
| Nombre | Campo de texto | Es libre |
| Correo | Campo de texto con validación | Tiene un formato |
| Estado | Lista desplegable con buscador | Son 32 opciones |
| Intereses | Casillas | Se eligen varios |
| Tipo de credencial (estudiante, docente, externo) | Botones de opción | Son tres y se elige uno |

Botón primario: «Crear credencial». Secundario: «Cancelar».
</details>

---

## 13. Preguntas de repaso

<details>
<summary>¿Qué es Cupertino?</summary>

El nombre que usa Flutter para los componentes con el estilo de Apple. La guía oficial se llama Human Interface Guidelines.
</details>

<details>
<summary>Un icono mide 24 × 24. ¿Está mal en un teléfono?</summary>

No, si la zona que responde al dedo es mayor: 44 × 44 o 48 × 48.
</details>

<details>
<summary>¿Casilla o interruptor para «Acepto los términos»?</summary>

Casilla: se confirma al enviar el formulario. El interruptor es para algo que cambia en ese momento.
</details>

<details>
<summary>¿Por qué el texto gris dentro del campo no reemplaza a la etiqueta?</summary>

Porque desaparece al escribir. La persona ya no puede comprobar qué se le pedía, y suele tener poco contraste.
</details>

<details>
<summary>¿Qué diferencia hay entre relleno y espaciado?</summary>

El relleno está entre el contenido y el borde del marco. El espaciado, entre un elemento y otro.
</details>

<details>
<summary>Quieres grises que combinen entre sí. ¿Qué valor cambias?</summary>

La luminosidad. Si subes la saturación deja de ser gris y aparece un color.
</details>

<details>
<summary>¿Cuándo pasas del boceto al wireframe?</summary>

Cuando ya comparaste varias ideas y elegiste una. El wireframe define su estructura con más detalle.
</details>

<details>
<summary>Cambias el color del componente principal. ¿Qué pasa con las copias?</summary>

Cambian todas, excepto donde alguien haya modificado ese color a mano en la copia.
</details>

---

## 14. Para profundizar

- [Material Design 3](https://m3.material.io/), en inglés.
- [Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines/), de Apple, en inglés.
- [Ayuda de Figma](https://help.figma.com/hc/es-419), en español.
- [Comprobar el contraste](https://webaim.org/resources/contrastchecker/), herramienta gratuita, en inglés.
- [Leyes de UX](https://lawsofux.com/es/), con ejemplos visuales.

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
