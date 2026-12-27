# Agregar y actualizar contenido

La app lee las carpetas del repositorio y arma sola el menú, el buscador y las descargas. Para que algo aparezca, casi siempre basta con ponerlo en el lugar correcto. Esta guía dice cuál es ese lugar y qué se escribe a mano.

| Quiero… | Qué hago |
|---|---|
| [Agregar un trabajo](#agregar-un-trabajo) | Crear su carpeta con un `README.md` |
| [Agregar una unidad o una guía](#agregar-una-unidad-o-una-guía) | Crear `Unidad-N` con su guía de teoría |
| [Agregar una materia](#agregar-una-materia) | Crear su carpeta y describirla en `temas.json` |
| [Agregar un cuatrimestre](#agregar-un-cuatrimestre) | Crear su carpeta y poner su fecha en `temas.json` |
| [Agregar un tema](#agregar-un-tema) | Escribirlo en `temas.json`, con su color y su dibujo |
| [Actualizar algo que ya está](#actualizar-lo-que-ya-está) | Editar el documento y hacer commit |

Al terminar, siempre [revisa y publica](#revisar-y-publicar).

## Qué conviene publicar

Publica un trabajo si cumple todo esto:

- **Enseña algo.** Otra persona puede aprender un concepto o ver cómo se resuelve un problema.
- **Se entiende solo.** Explica qué se pedía y cómo se resolvió, sin tener que haber ido a la clase.
- **Es honesto.** Si tiene errores, el README dice cuáles son, por qué están mal y cómo se corrigen.
- **No repite otro.** Si dos trabajos practican lo mismo, deja el mejor.

Antes de agregarlo a Git, comprueba que no tenga:

- Correos, matrículas, CURP, teléfonos, direcciones ni nombres de otras personas.
- Contraseñas, claves de API o tokens. Un `.env` se cambia por un `.env.example` que explique cada variable.
- Rutas de tu computadora, como `C:\Users\...`, ni capturas con el escritorio, las pestañas o tu foto de perfil.
- Carpetas que se generan solas: `node_modules`, `build`, `target` o `.idea`.

> [!IMPORTANT]
> Todo lo que está en Git dentro de las carpetas de los cuatrimestres se publica, aunque no salga en el menú. También se incluye en las descargas. Borrarlo después no lo quita del historial.

## Cómo se organizan las carpetas

```text
05-5to-cuatrimestre/                      dos dígitos y un guion al inicio
└── Nombre-de-la-materia/
    ├── README.md                         nombre y resumen de la materia
    ├── Formulario - Tema.md              opcional: sale en "Para consultar"
    ├── Unidad-1/
    │   ├── Guia de estudio - Teoria.md   da nombre a la unidad
    │   ├── Guia de estudio - Practica.md
    │   ├── imagenes/                     imágenes de las guías
    │   └── Trabajos/
    │       ├── README.md                 índice para GitHub; no sale en la app
    │       └── 1. nombre-del-trabajo/
    │           ├── README.md             la página del trabajo
    │           └── ...                   código, capturas y otros archivos
    └── Proyecto-integrador/
        └── README.md
```

### Nombres que la app reconoce

| Nombre | Cómo aparece |
|---|---|
| `Unidad-1`, `Unidad-1-y-2` | "Unidad 1", "Unidades 1 y 2" |
| `Trabajos`, `Practicas`, `Examenes`, `Apuntes` | Cada carpeta de adentro es un ejemplo |
| Una carpeta que empieza con `Proyecto` | Un solo ejemplo, al final de la materia |
| `Guia de estudio - Teoria.md` | "Teoría". Su título también es el de la unidad |
| `Guia de estudio - Practica.md` | "Práctica" |
| `Guia complementaria - Tema.md` | "Guía complementaria" |

- Escribe `Guia` **sin acento** en el nombre del archivo. Con acento, la unidad se queda sin título.
- El número del inicio (`1. `, `2. `) decide el orden y no se muestra.
- Dentro de una unidad, otra carpeta, como `Tareas`, no sale en el menú.

## Cómo escribir cada documento

La app toma estos datos del texto:

| Parte del documento | Dónde se usa |
|---|---|
| La primera línea, `# Título` | Título de la página y del menú |
| El primer párrafo | Resumen del ejemplo, hasta 260 caracteres |
| Los títulos `##` y `###` | "En esta página" y los resultados del buscador |

El primer párrafo debe ser texto normal. Si empieza con negritas, una lista, una imagen, una tabla o una cita, la app lo salta.

**Guía de teoría.** Explica con palabras sencillas, con un ejemplo por concepto, y termina con preguntas de repaso.

**README de un trabajo.** Usa estas secciones:

```markdown
# Nombre claro del trabajo

Qué hace, en una o dos oraciones.

## Objetivo
Qué se pedía y qué se practica.

## Cómo funciona
La solución paso a paso, con las partes importantes del código.

## Cómo ejecutarlo
Qué se necesita instalar y los comandos.

## Revisión del trabajo
Qué está bien, qué está mal, por qué y cómo se corrige.

## Conceptos para repasar
```

**Imágenes.** Guárdalas en `.webp`, con un nombre que diga qué muestran, y escribe su descripción: `![Tabla de particiones de Debian](capturas/tabla-de-particiones.webp)`. Las `.webp` usan Git LFS; en una computadora nueva ejecuta antes `git lfs install`.

**Enlaces.** Usa rutas relativas y cambia los espacios por `%20`: `[Teoría](../../Guia%20de%20estudio%20-%20Teoria.md)`. Respeta las mayúsculas: `Apuntes/` y `apuntes/` son carpetas distintas en GitHub, aunque Windows las abra igual.

## Agregar un trabajo

1. Crea `Unidad-N/Trabajos/3. nombre-del-trabajo/` con sus archivos.
2. Escribe su `README.md`. Sin él, el ejemplo sale con el nombre de la carpeta y sin explicación.
3. Agrégalo a la tabla de `Trabajos/README.md`, para quien lo lea desde GitHub.

No hace falta tocar `temas.json`.

## Agregar una unidad o una guía

1. Crea `Unidad-N/Guia de estudio - Teoria.md`. Con el título `# Unidad 3 — Pilas y colas`, la app muestra "Pilas y colas".
2. Agrega sus trabajos.
3. Agrega la unidad a la tabla del `README.md` de la materia.

## Agregar una materia

1. Crea la carpeta dentro de su cuatrimestre, con su `README.md` y al menos una guía o un trabajo. Con solo el README, su página no abre.
2. En [temas.json](temas.json), agrégala en `materias`:

```json
"nombre-de-la-materia": {
  "tema": "programacion",
  "resumen": "Qué se aprende, en una oración sin palabras técnicas."
}
```

La clave es el nombre de la carpeta en minúsculas, sin acentos y con guiones: `Diseño-de-apps` es `diseno-de-apps`.

| Campo | Para qué sirve | Si falta |
|---|---|---|
| `tema` | El `id` del tema donde aparece | Sale en "Otras materias" |
| `resumen` | Descripción para quien no conoce la materia | Se usa el primer párrafo de su README |
| `nombre` | Un nombre distinto al del README | Se usa el título del README |

3. Agrégala a la tabla del [README principal](../README.md).

## Agregar un cuatrimestre

1. Crea la carpeta con dos dígitos: `05-5to-cuatrimestre`. El número da el nombre y el orden.
2. En `temas.json`, agrega en `vistoEn` el último mes en que se cursó, como año y mes:

```json
"vistoEn": { "4": "2024-12", "5": "2025-04" }
```

Las páginas dirán "Visto por última vez: abril de 2025". Si falta, solo se muestra la fecha de actualización.

3. Agrega sus materias, como se explica arriba, y su sección en el README principal.

## Agregar un tema

Los temas son los grupos del inicio, como "Bases de datos". Crea uno solo si varias materias no caben en los que ya hay.

1. En `temas.json`, agrégalo en `temas`, antes de `otras`. Por ejemplo, el de Seguridad:

```json
{
  "id": "seguridad",
  "nombre": "Seguridad",
  "resumen": "Cómo proteger tus cuentas, tus datos y tus programas.",
  "ideas": ["cifrado y hash", "contraseñas seguras"]
}
```

2. En [css/base.css](css/base.css), dale color con `[data-tema="seguridad"]`: uno para el modo claro y otro, más luminoso, para el oscuro. Copia las líneas de otro tema.
3. En [js/dibujos.js](js/dibujos.js), agrega su dibujo. Si falta, usa el de "Otras materias".
4. Asígnalo a sus materias. Un tema sin materias no se muestra.

`ideas` son las búsquedas que aparecen al azar en el inicio. Pruébalas antes en el buscador: todas deben dar resultados.

## Actualizar lo que ya está

| Cambio | Qué más hay que hacer |
|---|---|
| Corregir o ampliar un documento | Nada. "Actualizado" toma el mes del último commit de ese archivo |
| Volver a ver un cuatrimestre | Cambiar su mes en `vistoEn` |
| Cambiar el título de una página | Cambiar su línea `# Título`. Si está en `titulos` de `temas.json`, cambiarlo ahí |
| Cambiar el nombre de una carpeta | Corregir los enlaces que la mencionan y su nombre en `materias`, `titulos` e `inicios` |
| Mover o borrar algo | Quitarlo de las tablas de los README y de `temas.json` |

- **`titulos`** cambia el título en el menú sin editar el documento. Su clave es la dirección de la página, lo que va después de `#/`.
- **`inicios`** son los accesos de "¿No sabes por dónde empezar?". Si uno apunta a una página que ya no existe, la app no se arma y el error dice cuál es.
- Al cambiar el nombre de una carpeta cambia la dirección de sus páginas. Los enlaces que alguien haya guardado dejan de funcionar.

Cuando un dato quedó viejo, corrígelo en el texto. Si el trabajo se hizo con una versión anterior, conserva el código y explica en la revisión qué cambió. Así "Actualizado" indica una revisión de verdad.

## Revisar y publicar

Desde la carpeta del repositorio:

1. Agrega los archivos a Git. La app solo ve lo que ya está agregado:

```bash
git add -- "05-5to-cuatrimestre/Nombre-de-la-materia" app/temas.json
```

2. Busca enlaces, imágenes y fórmulas con errores. No debe salir ninguno de los archivos que tocaste:

```bash
node app/herramientas/revisar.mjs
```

3. Abre la app en <http://localhost:4173>. Si ya estaba abierta, cierra el comando y ejecútalo otra vez:

```bash
node app/herramientas/servir.mjs
```

4. Comprueba lo nuevo:
   - [ ] Aparece en su materia, con el título y el resumen correctos.
   - [ ] El buscador lo encuentra.
   - [ ] Se ven las imágenes, las tablas y las fórmulas.
   - [ ] Se lee bien en el celular y en modo oscuro.
   - [ ] La descarga trae lo que debe y nada privado.
5. Haz el commit. Cuando los cambios llegan a `main`, el sitio se publica solo.

## Si algo no aparece

| Problema | Causa probable |
|---|---|
| No sale nada de lo nuevo | Falta `git add` o reiniciar `servir.mjs` |
| Una carpeta no sale en el menú | No se llama `Trabajos`, `Practicas`, `Examenes` ni `Apuntes` |
| Un `.md` suelto en `Trabajos/` no sale | Necesita su propia carpeta |
| Un archivo suelto en `Unidad-N/` no sale | Ahí solo se muestran los `.md`. Ponlo dentro de un trabajo |
| La unidad no tiene título | Falta la guía de teoría o su nombre dice `Guía` con acento |
| La materia sale en "Otras materias" | La clave en `materias` no coincide con la carpeta, o el `tema` no existe |
| Falta "Actualizado" | El archivo todavía no tiene commit |
| Error `ENOENT` al abrir la app | Borraste o moviste un archivo y falta `git add` de ese cambio |
| Error `no existe la página` | Un acceso de `inicios` apunta a una página que cambió |
