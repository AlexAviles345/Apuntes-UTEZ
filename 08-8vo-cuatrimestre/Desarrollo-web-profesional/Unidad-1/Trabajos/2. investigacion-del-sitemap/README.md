# Investigación del archivo sitemap.xml

Explica qué es un `sitemap.xml`, cómo se escribe a mano, cómo lo genera Django y cómo se revisa. Fue un trabajo en equipo.

## Objetivo

Entender cómo un sitio informa a los buscadores qué páginas tiene.

| Requisito | Dónde | Estado |
|---|---|---|
| Qué es y para qué sirve | [Teoría, sección 5](../../Guia%20de%20estudio%20-%20Teoria.md#5-sitemapxml-y-robotstxt) | Cumple |
| Diferencia con el mapa técnico | [Teoría, sección 4](../../Guia%20de%20estudio%20-%20Teoria.md#4-mapa-técnico-del-sitio) | No cumple: se confundió con el mapa HTML |
| Crearlo a mano, con un ejemplo | [ejemplo-original.xml](ejemplo-original.xml) | Cumple parcialmente: el archivo no es válido |
| Generarlo con Django | [django/](django/sitemaps.py) | Cumple parcialmente: falta un paso |
| Validarlo | Search Console y un validador en línea | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    R["robots.txt"] -->|"dice dónde está"| S["sitemap.xml"] -->|"lista de páginas"| B["Buscador"] -->|"visita"| P["Páginas del sitio"]
```

En Django, una clase recorre los registros y crea una entrada por cada uno. El resultado, con un restaurante de prueba:

```xml
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9" xmlns:xhtml="http://www.w3.org/1999/xhtml">
<url><loc>http://localhost/restaurante/1/</loc><changefreq>weekly</changefreq><priority>0.5</priority></url>
</urlset>
```

## Archivos

| Archivo | Qué es |
|---|---|
| [ejemplo-original.xml](ejemplo-original.xml) | El ejemplo que se entregó, con sus errores |
| [sitemap.xml](sitemap.xml) y [robots.txt](robots.txt) | Versión corregida, lista para adaptar |
| [django/sitemaps.py](django/sitemaps.py) y [django/urls.py](django/urls.py) | El código de Django que se entregó |

## Ejecución

Para usar `sitemap.xml` y `robots.txt`, cambia `www.example.com` por tu dominio y colócalos en la raíz del sitio.

El código de Django necesita un modelo `Restaurante` con el método `get_absolute_url()`. Es un fragmento, no un proyecto completo.

### Configuración modificada

La investigación era un documento con capturas de pantalla. El código se transcribió a archivos y la explicación pasó a la guía de la unidad.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Django 6.0.1; se ejecutó el código con y sin la aplicación `sitemaps`, y se revisó el XML.

### Lo que está bien

- Explica con sus palabras que el archivo es para máquinas y no para visitantes.
- El código de Django funciona: genera una entrada por cada restaurante.
- Muestra dos formas de comprobar el archivo.

### Errores y cómo corregirlos

> **El ejemplo no es un sitemap válido.** [ejemplo-original.xml](ejemplo-original.xml#L2-L4), líneas 2 a 4.
> **Por qué está mal:** el espacio de nombres debe ser exactamente `http://www.sitemaps.org/schemas/sitemap/0.9`, y cada `<loc>` necesita la dirección completa, con `https://`. Con `www.sitemaps.org` un buscador no reconoce el formato.
> **Cómo mejorarlo:** usar [sitemap.xml](sitemap.xml) como base.

> **Se dijo que Django ya trae activada la aplicación `sitemaps`.**
> **Por qué está mal:** un proyecto nuevo no la incluye. Al probar el código sin ella, `/sitemap.xml` responde con un error 500 porque no encuentra su plantilla.
> **Cómo mejorarlo:** agregar `'django.contrib.sitemaps'` a `INSTALLED_APPS`.

> **El archivo de reglas se nombró `robot.txt` y `Robots.txt`.**
> **Por qué está mal:** los buscadores piden `/robots.txt`, en plural y en minúsculas. En un servidor Linux las mayúsculas importan y el archivo no se encontraría.
> **Cómo mejorarlo:** llamarlo siempre [robots.txt](robots.txt).

> **Se comparó el sitemap con un mapa HTML.**
> **Por qué está mal:** se pedía la diferencia con el **mapa técnico**, que es la tabla de rutas que usa el equipo de desarrollo. El mapa HTML es otra cosa: una página con enlaces para los visitantes.
> **Cómo mejorarlo:** comparar los tres, como en la [teoría](../../Guia%20de%20estudio%20-%20Teoria.md#4-mapa-técnico-del-sitio).

> **Se recomendó enviar el sitemap a Yahoo.**
> **Por qué está mal:** ese servicio ya no existe.
> **Cómo mejorarlo:** usar Google Search Console y Bing Webmaster Tools.

### Mejoras opcionales

- Quitar `<changefreq>` y `<priority>`. Google los ignora; lo útil es un `<lastmod>` verdadero.
- Incluir también las páginas fijas, como inicio y contacto. El código solo agrega los restaurantes.

## Conceptos para repasar

- [sitemap.xml y robots.txt](../../Guia%20de%20estudio%20-%20Teoria.md#5-sitemapxml-y-robotstxt)

[Volver a los trabajos](../README.md)
