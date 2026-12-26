# App de los apuntes

Sitio para leer, buscar y descargar los apuntes de este repositorio sin saber usar GitHub. Está hecho con HTML, CSS y JavaScript, sin frameworks ni instalación de paquetes.

## Probarla en tu computadora

Necesitas [Node.js](https://nodejs.org) 21 o posterior y Git. Desde la carpeta del repositorio:

```bash
node app/herramientas/servir.mjs
```

Después abre <http://localhost:4173>. Al iniciar se vuelve a leer el repositorio, así que los documentos nuevos aparecen al reiniciar el comando. Solo se muestran los archivos que ya están agregados a Git.

## Cómo funciona

1. `herramientas/indice.mjs` recorre las carpetas de los cuatrimestres y genera `datos/`: el menú, el buscador y la lista de archivos de cada materia.
2. El navegador descarga cada documento `.md` cuando alguien lo abre y lo convierte en una página.
3. Cada página dice cuándo se vio el tema por última vez, según `vistoEn` en `temas.json`, y cuándo cambió el documento, según Git.
4. Los enlaces entre documentos se traducen a páginas del sitio. Si un enlace apunta a algo que no existe, queda solo el texto.

| Carpeta o archivo | Contenido |
|---|---|
| `temas.json` | Temas, ideas de búsqueda de cada tema, descripción de cada materia y puntos de partida del inicio |
| `js/` | Páginas, buscador y descargas |
| `css/` | Colores, páginas, documentos e impresión |
| `lib/` | Librerías de terceros, con sus [versiones y licencias](lib/README.md) |
| `herramientas/` | Programas de Node para probar, revisar y publicar |

`datos/` y `_sitio/` se generan solas y no se guardan en Git.

## Agregar una materia

1. Agrega la carpeta con la organización de siempre: `Unidad-N/Guia de estudio - Teoria.md` y `Unidad-N/Trabajos/1. nombre/README.md`.
2. En `temas.json`, escribe su tema y una descripción con palabras sencillas. Si falta, la materia aparece en "Otras materias". Si el cuatrimestre es nuevo, agrega en `vistoEn` el último mes en que se cursó.
3. Revisa los enlaces, las imágenes y las fórmulas:

```bash
node app/herramientas/revisar.mjs
```

## Publicarla

El flujo [publicar-app.yml](../.github/workflows/publicar-app.yml) arma el sitio y lo publica en GitHub Pages cada vez que cambia la rama `main`. Solo hay que activarlo una vez: en GitHub, **Settings → Pages → Source → GitHub Actions**.

Para ver el resultado antes de publicar, `node app/herramientas/construir.mjs` lo deja en `app/_sitio`.
