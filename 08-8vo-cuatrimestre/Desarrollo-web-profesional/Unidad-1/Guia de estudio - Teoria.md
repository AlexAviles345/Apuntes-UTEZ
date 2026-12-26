# Usabilidad y estructura de sitios web

Cómo planear un sitio antes de programarlo, qué lo hace fácil de usar y cómo construir las primeras páginas con Django. Incluye buscadores, formularios y expresiones regulares.

## Tabla de Contenidos

1. [Página, sitio y sistema web](#1-página-sitio-y-sistema-web)
2. [Organizar el contenido](#2-organizar-el-contenido)
3. [Direcciones y metadatos](#3-direcciones-y-metadatos)
4. [Mapa técnico del sitio](#4-mapa-técnico-del-sitio)
5. [sitemap.xml y robots.txt](#5-sitemapxml-y-robotstxt)
6. [Páginas de error](#6-páginas-de-error)
7. [Cómo se lee una página](#7-cómo-se-lee-una-página)
8. [Django paso a paso](#8-django-paso-a-paso)
9. [Tipos de página y carga continua](#9-tipos-de-página-y-carga-continua)
10. [Probar con personas](#10-probar-con-personas)
11. [Buscar dentro del sitio](#11-buscar-dentro-del-sitio)
12. [Validación y expresiones regulares](#12-validación-y-expresiones-regulares)
13. [Mensajes de commit claros](#13-mensajes-de-commit-claros)
14. [Glosario](#14-glosario)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Página, sitio y sistema web

| | Página web | Sitio web | Sistema web |
|---|---|---|---|
| Qué es | Un documento | Varias páginas enlazadas | Un programa que se usa desde el navegador |
| Para qué | Mostrar algo | Informar | Hacer tareas |
| Datos | Fijos | Casi siempre fijos | Cambian y se guardan en una base |
| Usuarios | Visitantes | Visitantes | Cuentas con permisos distintos |
| Ejemplo | Una invitación | El sitio de una escuela | El sistema de calificaciones |

Un sistema web profesional necesita estructura, validación, seguridad y manejo de errores. No basta con que se vea bien.

---

## 2. Organizar el contenido

La **taxonomía** es la forma de agrupar el contenido: qué categorías hay y qué va dentro de cada una.

```mermaid
flowchart TB
    I["Inicio"] --> P["Productos"] & A["Ayuda"] & C["Contacto"]
    P --> R["Ropa"] & Z["Zapatos"]
    R --> D["Playera azul"]
```

- **Pocos niveles.** Tres o cuatro como máximo. Si alguien necesita seis clics, probablemente se rinda.
- **Nombres que la gente usa.** «Playeras» en vez de «Prendas superiores».
- **Cada cosa en un solo lugar.** Si un producto cabe en dos categorías, tal vez las categorías se mezclan.

Las **migas de pan** muestran dónde está el visitante y le permiten regresar:

```html
<nav aria-label="Ruta de navegación">
  <ol>
    <li><a href="/">Inicio</a></li>
    <li><a href="/ropa/">Ropa</a></li>
    <li aria-current="page">Playera azul</li>
  </ol>
</nav>
```

---

## 3. Direcciones y metadatos

Una dirección clara se entiende antes de abrirla:

| Confusa | Clara |
|---|---|
| `/p?id=482&c=7` | `/ropa/playera-azul` |
| `/Pagina_Nueva2` | `/contacto` |
| `/verProducto/15` | `/productos/15` |

Usa minúsculas, guiones entre palabras y sustantivos. La acción la indica el método HTTP.

Los **metadatos** describen la página a buscadores, navegadores y redes sociales:

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Playera azul | Mi Tiendita</title>
  <meta name="description" content="Playera de algodón en cinco tallas, con envío a todo el país.">
</head>
```

| Elemento | Para qué sirve |
|---|---|
| `title` | Nombre de la pestaña y del resultado de búsqueda. Distinto en cada página |
| `description` | Resumen que puede aparecer bajo el resultado |
| `viewport` | Hace que la página se adapte al celular |
| `lang` | Indica el idioma a lectores de pantalla y traductores |
| `h1` a `h3` | Orden del contenido. Un `h1` por página y sin saltar niveles |

---

## 4. Mapa técnico del sitio

Hay tres «mapas» que se confunden:

| | Mapa técnico | Mapa HTML | `sitemap.xml` |
|---|---|---|---|
| Lo lee | El equipo de desarrollo | El visitante | El buscador |
| Contiene | Rutas, métodos, vistas y archivos | Enlaces a las secciones | Lista de direcciones |
| Se publica | No | Sí | Sí |

El técnico se escribe antes de programar:

| URL | Método | Vista | Descripción | Recursos | Consideraciones |
|---|---|---|---|---|---|
| `/tareas` | GET | `tareas.lista` | Muestra las tareas | `tareas.css` | Paginar de 20 en 20 |
| `/tareas/nueva` | GET | `tareas.formulario` | Formulario vacío | `validar.js` | Requiere sesión |
| `/tareas` | POST | `tareas.crear` | Guarda la tarea | | Validar en el servidor |
| `/tareas/{id}` | PUT | `tareas.editar` | Cambia la tarea | | Solo su dueño |
| `/tareas/{id}` | DELETE | `tareas.borrar` | La desactiva | | Borrado lógico |

Se completa con la lista de archivos estáticos y el árbol de carpetas.

**Dos reglas para revisarlo:** no puede haber dos filas con la misma URL y el mismo método, y cada archivo debe llamarse igual en todas las tablas.

Practícalo en [Estructura de un sitio web](Trabajos/1.%20estructura-de-un-sitio-web/README.md).

---

## 5. sitemap.xml y robots.txt

`sitemap.xml` le dice a un buscador qué páginas existen. Ayuda sobre todo en sitios grandes, nuevos o con páginas poco enlazadas. No garantiza aparecer en los resultados.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">
  <url>
    <loc>https://www.example.com/</loc>
    <lastmod>2026-01-15</lastmod>
  </url>
</urlset>
```

| Etiqueta | Contenido | ¿Obligatoria? |
|---|---|---|
| `urlset` | Envuelve todo y declara el formato | Sí |
| `url` | Una por página | Sí |
| `loc` | Dirección completa, con `https://` | Sí |
| `lastmod` | Fecha del último cambio importante | No, pero es útil |
| `changefreq` | Cada cuánto cambia | No. Google la ignora |
| `priority` | Importancia de 0.0 a 1.0 | No. Google la ignora |

`robots.txt` va en la raíz del sitio, en minúsculas, y dice qué pueden visitar los buscadores:

```text
User-agent: *
Disallow: /admin/

Sitemap: https://www.example.com/sitemap.xml
```

> `robots.txt` **no protege nada**. Es una petición que un atacante puede leer e ignorar. Las zonas privadas se protegen con inicio de sesión.

**En Django:**

1. Agrega `'django.contrib.sitemaps'` a `INSTALLED_APPS`. No viene incluida.
2. Crea `core/sitemaps.py`:

```python
from django.contrib.sitemaps import Sitemap
from django.urls import reverse


class PaginasSitemap(Sitemap):
    def items(self):
        return ['index', 'contacto']

    def location(self, item):
        return reverse(item)
```

3. Agrega la ruta en `urls.py`:

```python
from django.contrib.sitemaps.views import sitemap
from core.sitemaps import PaginasSitemap

path('sitemap.xml', sitemap, {'sitemaps': {'paginas': PaginasSitemap}}),
```

Para revisarlo se envía en **Google Search Console**, en la sección «Sitemaps».

---

## 6. Páginas de error

El código de estado dice qué pasó. Los que empiezan con 4 son problemas de la petición; con 5, del servidor.

| Código | Significa | Ejemplo |
|---|---|---|
| 400 | Petición mal formada | Falta un dato |
| 401 | No has iniciado sesión | Token vencido |
| 403 | Tienes sesión, pero no permiso | Un cliente entra a `/admin` |
| 404 | No existe | Enlace viejo |
| 408 | Tardaste demasiado en enviar | Conexión lenta |
| 429 | Demasiadas peticiones | Intentos repetidos de entrar |
| 500 | Falló el programa | Un error sin controlar |
| 502 | Un servidor intermedio recibió una respuesta inválida | La aplicación se cayó detrás de Nginx |
| 503 | No disponible por ahora | Mantenimiento |
| 504 | Un servidor intermedio se cansó de esperar | Consulta muy lenta |

Una buena página de error dice **qué pasó** en palabras sencillas, **no culpa** al visitante, **ofrece una salida** y conserva el diseño del sitio. Nunca muestra rutas de archivos, consultas SQL ni el nombre de la clase que falló.

En Django basta con crear `templates/404.html` y `templates/500.html`. Solo se usan con `DEBUG = False`, que además exige llenar `ALLOWED_HOSTS`.

> La página 500 debe ser muy simple. Si consulta la base y la base es la que falló, tampoco se podrá mostrar.

---

## 7. Cómo se lee una página

La gente casi no lee: **recorre con la vista**, hace clic en lo primero que parece razonable y, si se equivoca, regresa. Rara vez busca la mejor opción o entiende por completo cómo funciona el sitio.

Por eso conviene diseñar para un vistazo:

| Recurso | Cómo aplicarlo |
|---|---|
| Convenciones | Logo arriba a la izquierda, carrito a la derecha, enlaces que parecen enlaces |
| Jerarquía | Lo más importante, más grande y más arriba. Lo relacionado, junto |
| Zonas definidas | Menú, contenido y pie se distinguen sin leer |
| Lo que se puede pulsar | Color o forma que no se usa en nada más |
| Menos ruido | Quitar lo que compite por atención sin ayudar |
| Texto fácil de recorrer | Títulos frecuentes, párrafos cortos, listas y palabras clave en negritas |

**Prueba rápida:** mira una página cinco segundos. Deberías poder decir de quién es, de qué trata y qué se puede hacer ahí.

---

## 8. Django paso a paso

Django es un marco de Python que ya incluye rutas, plantillas, formularios, base de datos y protección contra ataques comunes.

```mermaid
flowchart LR
    N["Navegador"] --> U["urls.py: rutas"] --> V["views.py: lógica"]
    V <--> M["models.py: datos"]
    V --> T["templates/: HTML"] --> N
```

Django llama a esto **MTV**: modelo, plantilla y vista. La «vista» de Django equivale al controlador de otros marcos.

**1. Crear el proyecto** en una carpeta vacía:

```bash
python -m venv venv
venv\Scripts\activate
pip install Django
django-admin startproject sitio .
python manage.py startapp core
```

`venv` guarda los paquetes de este proyecto aparte de los demás. Si PowerShell no deja activarlo, usa el símbolo del sistema.

**2. Registrar la aplicación** en `sitio/settings.py`. Es el paso que más se olvida:

```python
INSTALLED_APPS = [
    # ...las que ya estaban
    'core',
]
```

**3. Escribir la vista** en `core/views.py`:

```python
from django.shortcuts import render


def index(request):
    return render(request, 'core/index.html', {'nombre': 'Ana'})
```

**4. Crear la plantilla** en `core/templates/core/index.html`. La carpeta `core` se repite para que dos aplicaciones puedan tener un `index.html` sin confundirse:

```html
{% load static %}
<h1>Hola, {{ nombre }}</h1>
<img src="{% static 'img/logo.svg' %}" alt="Logo de la tienda">
```

**5. Conectar la ruta** en `sitio/urls.py`:

```python
from django.urls import path
from core import views as core

urlpatterns = [
    path('', core.index, name='index'),
]
```

**6. Iniciar:** `python manage.py runserver` y abrir <http://localhost:8000/>.

### Plantilla base

`templates/base.html` contiene lo que se repite. Las demás páginas solo llenan los huecos:

```html
<!-- templates/base.html -->
<title>{% block titulo %}Mi sitio{% endblock %}</title>
<main>{% block contenido %}{% endblock %}</main>
```

```html
{% extends "base.html" %}
{% block titulo %}Contacto{% endblock %}
{% block contenido %}<h1>Contacto</h1>{% endblock %}
```

Como esa carpeta está fuera de una aplicación, hay que declararla en `TEMPLATES`: `'DIRS': [BASE_DIR / 'templates']`.

### Archivos estáticos

CSS, JavaScript e imágenes van en `static/`. En `settings.py`:

```python
STATIC_URL = '/static/'
STATICFILES_DIRS = [BASE_DIR / 'static']
```

En la plantilla se usan con `{% load static %}` y `{% static 'ruta' %}`.

### Si algo falla

| Mensaje | Causa habitual |
|---|---|
| `TemplateDoesNotExist` | La aplicación no está en `INSTALLED_APPS`, o falta `DIRS` |
| `NoReverseMatch` | El nombre de `{% url %}` no coincide con el de `path` |
| `CommandError: You must set settings.ALLOWED_HOSTS` | `DEBUG` es `False` y la lista está vacía |
| Error 403 al enviar un formulario | Falta `{% csrf_token %}` dentro de `<form>` |
| Imagen o CSS con 404 | Ruta mal escrita, o `DEBUG = False` sin un servidor de archivos |

Practícalo en [Sitio en Django](Trabajos/3.%20sitio-en-django/README.md).

---

## 9. Tipos de página y carga continua

| Tipo | Objetivo | Debe tener |
|---|---|---|
| Inicio | Decir qué es el sitio y a dónde ir | Mensaje claro y accesos principales |
| De aterrizaje | Una sola acción | Un botón principal, sin distracciones |
| Catálogo | Comparar | Filtros, precios y paginación |
| Artículo o blog | Leer | Título, fecha, autor y buen contraste |
| Panel | Ver el estado de un vistazo | Pocos indicadores y su periodo |
| Preguntas frecuentes | Resolver dudas | Preguntas reales, con buscador |
| Contacto | Comunicarse | Formulario corto y otras vías |
| Registro | Crear una cuenta | Solo los datos necesarios |
| De una sola página | Contar algo de principio a fin | Menú que lleva a cada sección |

La **carga continua** agrega contenido al llegar al final:

```js
window.addEventListener('scroll', () => {
  const llego = window.innerHeight + window.scrollY >= document.body.offsetHeight - 100;
  if (llego && !cargando && hayMas) cargarMas();
});
```

| Suma | Significa |
|---|---|
| `innerHeight` | Alto de la parte visible |
| `scrollY` | Cuánto se ha bajado |
| `offsetHeight` | Alto de toda la página |

`cargando` evita pedir lo mismo varias veces, y `hayMas` detiene la carga al terminar. Ten cuidado: con carga continua el pie de página es difícil de alcanzar, y al regresar se pierde el lugar. Para buscar algo concreto suele ser mejor la **paginación**.

---

## 10. Probar con personas

Una prueba de usabilidad consiste en pedir a alguien que haga una tarea y **observar sin ayudar**.

1. Elige de tres a cinco personas parecidas a tus usuarios.
2. Escribe tareas, no instrucciones. «Compra una playera talla M», no «pulsa el botón azul».
3. Pide que piensen en voz alta.
4. Anota dónde dudan, dónde se equivocan y qué esperaban encontrar.
5. Pide permiso antes de grabar.
6. Al final, aplica un cuestionario corto.

Una **escala de Likert** mide acuerdo con una frase: «Encontré rápido lo que buscaba», de 1 (nada de acuerdo) a 5 (totalmente de acuerdo). La **escala SAM** usa dibujos para indicar qué tan agradable, intensa o controlable fue la experiencia. Sirve cuando cuesta explicar una emoción con palabras.

Lo que la gente **hace** pesa más que lo que **dice**. Alguien puede calificar con 5 una tarea que no terminó.

Hay más sobre esto en [Experiencia de usuario](../../../07-7mo-cuatrimestre/Experiencia-de-usuario/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md).

---

## 11. Buscar dentro del sitio

| Opción | Cómo funciona | Cuándo usarla |
|---|---|---|
| Consulta propia | Un `LIKE` o un índice de texto en la base | Casi siempre |
| Filtrar en el navegador | Ya se descargó toda la lista | Menos de unos cientos de filas |
| Tabla con Ajax | El servidor envía solo una página de resultados | Tablas grandes |
| Buscador externo | Un servicio recorre tu sitio y busca en él | Sitios de muchos documentos |

**Consulta propia en Django:**

```python
from django.db.models import Q

def buscar(request):
    texto = request.GET.get('q', '').strip()
    libros = Libro.objects.filter(Q(titulo__icontains=texto) | Q(autor__icontains=texto))[:20]
    return render(request, 'core/buscar.html', {'libros': libros, 'texto': texto})
```

El texto viaja como parámetro, así que no hay riesgo de inyección SQL. Un buscador usa `GET`: la dirección se puede guardar y compartir.

**DataTables** convierte una tabla en una con búsqueda, orden y páginas:

```js
$('#tabla').DataTable({
  ajax: '/api/libros/',
  columns: [{ data: 'titulo' }, { data: 'autor' }],
});
```

Por defecto descarga todo. Con `serverSide: true`, el servidor filtra y pagina.

**Buscador de Google.** Con *Programmable Search Engine* se inserta un cuadro que busca en tus páginas públicas. En cambio, la *Custom Search JSON API* ya no admite clientes nuevos y Google anunció su cierre para el **1 de enero de 2027**. No la elijas para un proyecto nuevo.

Un buen buscador muestra lo que se escribió, tolera acentos y mayúsculas, y sugiere algo cuando no hay resultados.

---

## 12. Validación y expresiones regulares

Se valida dos veces, por razones distintas:

| | En el navegador | En el servidor |
|---|---|---|
| Para qué | Avisar rápido | Proteger los datos |
| ¿Se puede saltar? | Sí, con las herramientas del navegador o Postman | No |
| ¿Es obligatoria? | No | **Sí** |

En el navegador basta HTML:

```html
<input name="telefono" required pattern="\d{10}" title="Escribe 10 dígitos">
```

En Django, cada formulario puede revisar sus campos:

```python
import re
from django import forms
from django.core.exceptions import ValidationError


class RegistroForm(forms.Form):
    telefono = forms.CharField()

    def clean_telefono(self):
        dato = self.cleaned_data['telefono']
        if not re.fullmatch(r'\d{10}', dato):
            raise ValidationError('El teléfono debe tener 10 dígitos.')
        return dato
```

### Piezas de una expresión regular

| Pieza | Significa | Ejemplo |
|---|---|---|
| `\d` | Un dígito | `\d{10}`: diez dígitos |
| `[A-Z]` | Una letra de ese rango | `[A-Z]{2}`: dos mayúsculas |
| `+`, `*`, `?` | Una o más, cero o más, cero o una | `\d+` |
| `{3,8}` | De tres a ocho veces | `[a-z]{3,8}` |
| `^` y `$` | Principio y fin | `^\d{5}$` |
| `\.` | Un punto real. Solo `.` es cualquier carácter | `utez\.edu\.mx` |
| `(?=...)` | Exige que algo aparezca más adelante | `(?=.*\d)`: al menos un dígito |

### Expresiones útiles

| Dato | Expresión |
|---|---|
| Teléfono de 10 dígitos | `^\d{10}$` |
| Solo letras y espacios, en español | `^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]+$` |
| Código como `12345ab678` | `^\d{5}[A-Za-z]{2}\d{3}$` |
| Correo de un dominio | `^[\w.+\-]+@example\.com$` |
| Contraseña con mayúscula, minúscula, número y símbolo | `^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^\w\s]).{8,}$` |

**Errores comunes**

- Olvidar `^` y `$`: `\d{10}` acepta `abc1234567890xyz` si se busca dentro del texto. En Python, `re.fullmatch` lo evita.
- Olvidar `ñ` y acentos. `[a-zA-Z]` no los incluye.
- Dejar un guion suelto dentro de los corchetes. Escríbelo `\-`. En `pattern`, un guion suelto invalida la expresión y el navegador la ignora sin avisar.
- Escribir la expresión sin `r''` en Python.
- Querer validar un correo por completo. Revisa lo básico y confirma con un mensaje.

> Para una contraseña, la **longitud** protege más que exigir símbolos. Permite frases largas y rechaza las más comunes.

---

## 13. Mensajes de commit claros

Un prefijo dice qué tipo de cambio fue:

| Prefijo | Cambio | Ejemplo |
|---|---|---|
| `feat` | Función nueva | `feat: agrega buscador de productos` |
| `fix` | Corrección | `fix: acepta ñ en el nombre` |
| `docs` | Documentación | `docs: explica la instalación` |
| `style` | Formato, sin cambiar qué hace | `style: ordena los imports` |
| `refactor` | Reorganiza sin cambiar el resultado | `refactor: separa la validación` |
| `test` | Pruebas | `test: cubre el formulario vacío` |
| `chore` | Mantenimiento | `chore: actualiza Django` |

Un commit por cambio. Si el mensaje necesita una «y», quizá son dos.

---

## 14. Glosario

| Término | Significado |
|---|---|
| **Archivo estático** | CSS, JavaScript o imagen que se entrega igual a todos |
| **CSRF** | Ataque que envía un formulario a nombre de alguien con sesión abierta |
| **Entorno virtual** | Carpeta con los paquetes de un solo proyecto |
| **Migas de pan** | Enlaces que muestran la ubicación dentro del sitio |
| **MTV** | Modelo, plantilla y vista: la organización de Django |
| **SEO** | Prácticas para que un buscador entienda y muestre el sitio |
| **Taxonomía** | Forma de agrupar el contenido |
| **Vista** | En Django, la función que recibe la petición y responde |

---

## 15. Preguntas de repaso

<details>
<summary>¿Por qué no basta con validar en el navegador?</summary>

Porque se puede saltar. Cualquiera puede enviar datos directamente al servidor con otra herramienta.
</details>

<details>
<summary>¿Qué diferencia hay entre 401 y 403?</summary>

En 401 el servidor no sabe quién eres. En 403 lo sabe, pero no tienes permiso.
</details>

<details>
<summary>¿Por qué no aparece mi página 404 en Django?</summary>

Porque `DEBUG` está en `True`. En ese modo se muestra una página para quien programa.
</details>

<details>
<summary>¿Para qué sirven los tres mapas de un sitio?</summary>

El técnico guía al equipo de desarrollo, el HTML guía al visitante y `sitemap.xml` guía al buscador.
</details>

<details>
<summary>¿<code>robots.txt</code> oculta la zona de administración?</summary>

No. Pide a los buscadores que no la visiten y, de paso, revela que existe. Se protege con inicio de sesión.
</details>

<details>
<summary>¿Qué está mal en <code>^[a-z-A-Z ]+$</code> para un nombre?</summary>

El guion de en medio permite guiones, y faltan la ñ y los acentos.
</details>

---

## 16. Para profundizar

- [Tutorial oficial de Django](https://docs.djangoproject.com/es/6.0/intro/tutorial01/)
- [Sitemaps en Django](https://docs.djangoproject.com/en/6.0/ref/contrib/sitemaps/)
- [Crear y enviar un sitemap (Google)](https://developers.google.com/search/docs/crawling-indexing/sitemaps/build-sitemap?hl=es)
- [Custom Search JSON API (Google)](https://developers.google.com/custom-search/v1/overview)
- [Expresiones regulares en MDN](https://developer.mozilla.org/es/docs/Web/JavaScript/Guide/Regular_expressions)
- [Códigos de estado HTTP en MDN](https://developer.mozilla.org/es/docs/Web/HTTP/Reference/Status)
- [Conventional Commits](https://www.conventionalcommits.org/es/v1.0.0/)

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
