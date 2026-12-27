# Sitios web dinámicos

Cómo cambiar una página sin recargarla, pedir datos a un servidor, crear una API con Django REST Framework y protegerla con cuentas, tokens y permisos.

## Tabla de Contenidos

1. [Qué hace dinámico a un sitio](#1-qué-hace-dinámico-a-un-sitio)
2. [Modificar la página: el DOM](#2-modificar-la-página-el-dom)
3. [Pedir datos sin recargar](#3-pedir-datos-sin-recargar)
4. [Conectar Django con MySQL](#4-conectar-django-con-mysql)
5. [Django REST Framework](#5-django-rest-framework)
6. [CORS](#6-cors)
7. [Usar la API desde React](#7-usar-la-api-desde-react)
8. [Iniciar sesión con JWT](#8-iniciar-sesión-con-jwt)
9. [Claves fuera del código](#9-claves-fuera-del-código)
10. [Roles y rutas protegidas](#10-roles-y-rutas-protegidas)
11. [Recuperar la contraseña](#11-recuperar-la-contraseña)
12. [Glosario](#12-glosario)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Qué hace dinámico a un sitio

| | HTML hecho en el servidor | API y JavaScript |
|---|---|---|
| Quién arma la página | Django, con una plantilla | El navegador |
| Qué viaja | La página completa | Solo datos, en JSON |
| Al cambiar algo | Se recarga | Cambia una parte |
| Ventaja | Simple y buena para buscadores | Fluida, y la misma API sirve a una app móvil |
| Costo | Más tráfico por cada clic | Dos proyectos que mantener |

Las dos formas conviven bien. Un blog puede ser HTML del servidor con un comentario que se envía sin recargar.

---

## 2. Modificar la página: el DOM

El **DOM** es la página convertida en un árbol de objetos que JavaScript puede leer y cambiar.

```mermaid
flowchart TB
    D["document"] --> B["body"] --> F["form"] & L["ul"]
    L --> A["li: Leer"] & C["li: Practicar"]
```

| Tarea | Código |
|---|---|
| Buscar | `document.querySelector('#lista')` |
| Cambiar texto | `elemento.textContent = 'Hola'` |
| Crear y agregar | `lista.append(document.createElement('li'))` |
| Cambiar estilo | `elemento.classList.toggle('activo')` |
| Quitar | `elemento.remove()` |
| Reaccionar | `boton.addEventListener('click', funcion)` |

```js
const lista = document.querySelector('#lista');

function agregar(titulo) {
  const li = document.createElement('li');
  li.textContent = titulo;
  lista.append(li);
}

// Un solo evento para todos los elementos, incluso los que se agreguen después
lista.addEventListener('click', (evento) => {
  if (evento.target.matches('li')) evento.target.remove();
});
```

> **No uses `innerHTML` con datos de personas.** Si alguien se registra como `<img src=x onerror=alert(1)>`, el navegador ejecuta ese código. Se llama **XSS**. Con `textContent` se muestra como texto.

---

## 3. Pedir datos sin recargar

La respuesta tarda, así que el programa sigue y la atiende cuando llega. JavaScript representa esa espera con una **promesa**: pendiente, resuelta o rechazada.

```js
async function cargar() {
  try {
    const respuesta = await fetch('/api/tareas/');
    if (!respuesta.ok) throw new Error(`Error ${respuesta.status}`);
    const tareas = await respuesta.json();
    tareas.forEach((t) => agregar(t.titulo));
  } catch (error) {
    mostrarAviso('No se pudieron cargar las tareas.');
  }
}
```

| Pieza | Qué hace |
|---|---|
| `async` | La función devuelve una promesa |
| `await` | Espera el resultado sin congelar la página |
| `respuesta.ok` | `true` si el estado va de 200 a 299 |
| `try` / `catch` | Atiende la falta de conexión y el error lanzado |

**La trampa de `fetch`:** solo se rechaza cuando no hay conexión. Un 404 o un 500 cuenta como éxito, por eso se revisa `ok`.

Para enviar datos hay dos formas:

| | JSON | `FormData` |
|---|---|---|
| Código | `body: JSON.stringify(datos)` | `body: new FormData(formulario)` |
| `Content-Type` | Hay que escribir `application/json` | **No se escribe**: lo pone el navegador |
| Archivos | No | Sí |
| Lo lee Django | `json.loads(request.body)` | `request.POST` y `request.FILES` |

En un formulario, `evento.preventDefault()` evita que el navegador recargue la página al enviarlo.

La comparación de `fetch`, `XMLHttpRequest`, jQuery y Axios, con código para ejecutar, está en [Comunicación asíncrona](Trabajos/1.%20comunicacion-asincrona/README.md).

---

## 4. Conectar Django con MySQL

1. Crea la base: `CREATE DATABASE tareas CHARACTER SET utf8mb4;`
2. Instala el conector: `pip install mysqlclient`
3. Cambia `DATABASES` en `settings.py`:

```python
DATABASES = {
    'default': {
        'ENGINE': 'django.db.backends.mysql',
        'NAME': config('DB_NAME'),
        'USER': config('DB_USER'),
        'PASSWORD': config('DB_PASSWORD'),
        'HOST': config('DB_HOST', default='localhost'),
        'PORT': config('DB_PORT', default='3306'),
    }
}
```

`config` lee un archivo `.env`, como se explica en la [sección 9](#9-claves-fuera-del-código).

Un **modelo** es una clase que representa una tabla:

```python
from django.conf import settings
from django.db import models


class Tarea(models.Model):
    titulo = models.CharField(max_length=100)
    terminada = models.BooleanField(default=False)
    dueno = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.CASCADE)

    class Meta:
        ordering = ['id']      # Sin un orden fijo, la paginación puede repetir filas

    def __str__(self):
        return self.titulo
```

| Comando | Qué hace |
|---|---|
| `python manage.py makemigrations` | Escribe un archivo con los cambios del modelo |
| `python manage.py migrate` | Aplica esos cambios en la base |
| `python manage.py inspectdb > modelos.py` | Al revés: crea modelos a partir de una base que ya existe |
| `python manage.py createsuperuser` | Crea una cuenta de administración |

Las migraciones **sí** se suben al repositorio. Son la historia de la base.

---

## 5. Django REST Framework

Convierte modelos en una API con muy poco código. Se instala con `pip install djangorestframework` y se agrega `'rest_framework'` a `INSTALLED_APPS`.

```mermaid
flowchart LR
    U["urls.py: enrutador"] --> V["views.py: ViewSet"] <--> S["serializers.py"] <--> M["models.py"]
```

**Serializador:** decide qué campos salen, cuáles entran y si son válidos.

```python
from rest_framework import serializers
from .models import Tarea


class TareaSerializer(serializers.ModelSerializer):
    class Meta:
        model = Tarea
        fields = ['id', 'titulo', 'terminada']

    def validate_titulo(self, valor):
        if len(valor.strip()) < 3:
            raise serializers.ValidationError('Escribe al menos 3 letras.')
        return valor.strip()
```

**Vista:** `ModelViewSet` ya incluye listar, ver, crear, editar y borrar.

```python
from rest_framework import viewsets
from .models import Tarea
from .serializers import TareaSerializer


class TareaViewSet(viewsets.ModelViewSet):
    serializer_class = TareaSerializer

    def get_queryset(self):
        return Tarea.objects.filter(dueno=self.request.user)

    def perform_create(self, serializer):
        serializer.save(dueno=self.request.user)
```

Con `get_queryset` cada persona ve solo sus tareas. Si pide la de alguien más, recibe un 404.

**Rutas:** el enrutador crea todas a partir de una línea.

```python
from django.urls import include, path
from rest_framework.routers import DefaultRouter
from .views import TareaViewSet

router = DefaultRouter()
router.register('tareas', TareaViewSet, basename='tarea')

urlpatterns = [path('api/', include(router.urls))]
```

| Petición | Acción | Estado |
|---|---|---|
| `GET /api/tareas/` | Listar | 200 |
| `POST /api/tareas/` | Crear | 201 |
| `GET /api/tareas/1/` | Ver una | 200 |
| `PUT` o `PATCH /api/tareas/1/` | Editar todo o una parte | 200 |
| `DELETE /api/tareas/1/` | Borrar | 204, sin contenido |

La diagonal del final es obligatoria.

### ¿Qué ventaja tiene sobre escribirla a mano?

| | Con `JsonResponse` | Con Django REST Framework |
|---|---|---|
| Líneas para un CRUD | Más de 40 | Cerca de 10 |
| Datos inválidos | Hay que revisarlos uno por uno | Responde 400 con el motivo |
| Método no permitido | Hay que escribirlo | Responde 405 |
| Permisos | Hay que revisarlos en cada función | Una regla general |

### Listas largas

Con paginación, el servidor entrega una parte cada vez:

```python
REST_FRAMEWORK = {
    'DEFAULT_PAGINATION_CLASS': 'rest_framework.pagination.PageNumberPagination',
    'PAGE_SIZE': 20,
}
```

La respuesta cambia: los datos quedan dentro de `results`, junto a `count`, `next` y `previous`.

### Imágenes

`ImageField` guarda el archivo en `media/` y solo la ruta en la base. Necesita `pip install pillow` y estos ajustes:

```python
MEDIA_URL = '/media/'
MEDIA_ROOT = BASE_DIR / 'media'
```

También se pueden guardar los bytes con `BinaryField`, pero la base crece mucho y cada consulta tarda más. Prefiere la carpeta, o un servicio de archivos en la nube.

---

## 6. CORS

El navegador impide que una página de un **origen** lea respuestas de otro. El origen es la suma de protocolo, dominio y puerto: `http://localhost:5173` y `http://localhost:8000` son distintos.

CORS es el permiso que da el servidor. En Django:

```python
INSTALLED_APPS = [
    # ...
    'corsheaders',
]
MIDDLEWARE = [
    'django.middleware.security.SecurityMiddleware',
    'corsheaders.middleware.CorsMiddleware',  # antes de CommonMiddleware
    # ...
]
CORS_ALLOWED_ORIGINS = ['http://localhost:5173']
```

Se instala con `pip install django-cors-headers`. Tres tropiezos comunes:

- Escribir `CORS_ALLOW_ORIGINS`. Django no avisa y todo sigue bloqueado. Es `CORS_ALLOWED_ORIGINS`.
- Poner una diagonal al final del origen. La configuración se rechaza.
- Creer que protege la API. **Solo actúa en navegadores.** Postman o un programa la usan igual, así que hacen falta permisos.

---

## 7. Usar la API desde React

| Pieza | Papel |
|---|---|
| `main.jsx` | Monta la aplicación en la página |
| `App.jsx` | Decide qué pantalla mostrar |
| Componente | Función que devuelve una parte de la pantalla |
| `useState` | Dato que, al cambiar, vuelve a dibujar el componente |
| `useEffect` | Acción que ocurre después de dibujar |

```jsx
import { useEffect, useState } from 'react';
import { api } from './services/api';

export default function Tareas() {
  const [tareas, setTareas] = useState([]);
  const [error, setError] = useState('');

  useEffect(() => {
    api.get('/api/tareas/')
      .then((r) => setTareas(r.data))
      .catch(() => setError('No se pudieron cargar las tareas.'));
  }, []);

  if (error) return <p role="alert">{error}</p>;
  return <ul>{tareas.map((t) => <li key={t.id}>{t.titulo}</li>)}</ul>;
}
```

El arreglo vacío `[]` hace que se pida una sola vez, al aparecer el componente. Sin él, cada cambio de `tareas` provocaría otra petición, sin fin.

Los avisos breves o *toast* informan sin interrumpir. `alert()` bloquea toda la página hasta que se cierra.

Los fundamentos de React están en [Aplicaciones web para I4.0](../../../05-5to-cuatrimestre/Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md).

---

## 8. Iniciar sesión con JWT

Un **JWT** es un texto firmado que dice quién eres. El servidor lo revisa sin consultar una sesión guardada. Qué contiene y cómo se firma se explica en [Aplicaciones web orientadas a servicios](../../../04-4to-cuatrimestre/Aplicaciones-web-orientadas-a-servicios/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

Se usan dos:

| | Token de acceso | Token de renovación |
|---|---|---|
| Dura | Minutos | Horas o días |
| Viaja en | Cada petición | Solo al renovar |
| Si lo roban | Sirve poco tiempo | Permite pedir más |

```mermaid
sequenceDiagram
    participant N as Navegador
    participant S as Servidor
    N->>S: correo y contraseña
    S-->>N: acceso + renovación
    N->>S: petición con el de acceso
    S-->>N: datos
    Note over N,S: vence el de acceso
    N->>S: petición → 401
    N->>S: token de renovación
    S-->>N: acceso nuevo
```

### En Django

```bash
pip install djangorestframework_simplejwt
```

```python
from datetime import timedelta

INSTALLED_APPS += ['rest_framework_simplejwt.token_blacklist']

REST_FRAMEWORK = {
    'DEFAULT_AUTHENTICATION_CLASSES': ('rest_framework_simplejwt.authentication.JWTAuthentication',),
    'DEFAULT_PERMISSION_CLASSES': ('rest_framework.permissions.IsAuthenticated',),
}

SIMPLE_JWT = {
    'ACCESS_TOKEN_LIFETIME': timedelta(minutes=15),
    'REFRESH_TOKEN_LIFETIME': timedelta(days=1),
    'ROTATE_REFRESH_TOKENS': True,
    'BLACKLIST_AFTER_ROTATION': True,
}
```

```python
from rest_framework_simplejwt.views import TokenObtainPairView, TokenRefreshView, TokenBlacklistView

urlpatterns += [
    path('api/login/', TokenObtainPairView.as_view()),
    path('api/token/refresh/', TokenRefreshView.as_view()),
    path('api/logout/', TokenBlacklistView.as_view()),
]
```

Con `IsAuthenticated` como regla general, todo queda cerrado y se abre solo lo necesario con `permission_classes = [AllowAny]`. Es más seguro que recordar cerrar cada vista.

> Esa regla **solo protege vistas de Django REST Framework**. Una función normal con `JsonResponse` sigue abierta.

`BLACKLIST_AFTER_ROTATION` invalida el token de renovación después de usarlo. Necesita la aplicación `token_blacklist` y ejecutar `migrate`; sin ella no hace nada ni avisa.

### Un usuario que entra con su correo

```python
from django.contrib.auth.models import AbstractUser, BaseUserManager
from django.db import models


class UsuarioManager(BaseUserManager):
    def create_user(self, email, password=None, **extra):
        if not email:
            raise ValueError('El correo es obligatorio')
        usuario = self.model(email=self.normalize_email(email), **extra)
        usuario.set_password(password)
        usuario.save(using=self._db)
        return usuario

    def create_superuser(self, email, password=None, **extra):
        return self.create_user(email, password, **{**extra, 'is_staff': True, 'is_superuser': True})


class Usuario(AbstractUser):
    username = None
    email = models.EmailField(unique=True)

    USERNAME_FIELD = 'email'
    REQUIRED_FIELDS = []
    objects = UsuarioManager()
```

Y en `settings.py`: `AUTH_USER_MODEL = 'usuarios.Usuario'`. Hazlo **antes de la primera migración**.

`set_password` guarda un **hash**, no una contraseña cifrada. Lo cifrado se puede recuperar con una clave; de un hash no se regresa al texto original.

### El registro

```python
from django.contrib.auth import get_user_model
from django.contrib.auth.password_validation import validate_password
from rest_framework import generics, permissions, serializers


class RegistroSerializer(serializers.ModelSerializer):
    class Meta:
        model = get_user_model()
        fields = ['email', 'password']
        extra_kwargs = {'password': {'write_only': True, 'validators': [validate_password]}}

    def create(self, datos):
        return get_user_model().objects.create_user(**datos)


class RegistroView(generics.CreateAPIView):
    serializer_class = RegistroSerializer
    permission_classes = [permissions.AllowAny]
```

`write_only` impide que la contraseña regrese en la respuesta. `validate_password` rechaza las cortas y las comunes: en una API no se aplica solo.

### En el navegador

Un **interceptor** de Axios agrega el token y lo renueva en un solo lugar:

```js
import axios from 'axios';

const URL = import.meta.env.VITE_API_URL;
export const api = axios.create({ baseURL: URL });

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('access_token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

api.interceptors.response.use(undefined, async (error) => {
  const peticion = error.config;
  if (error.response?.status !== 401 || peticion._reintento) throw error;
  peticion._reintento = true;

  const { data } = await axios.post(`${URL}/api/token/refresh/`, {
    refresh: localStorage.getItem('refresh_token'),
  });
  localStorage.setItem('access_token', data.access);
  if (data.refresh) localStorage.setItem('refresh_token', data.refresh); // el anterior ya no sirve
  return api(peticion);
});
```

`_reintento` evita repetir sin fin. La renovación usa `axios` y no `api`, para no pasar por el mismo interceptor.

> Un XSS puede leer `localStorage`. En un sistema con datos delicados, guarda el token de renovación en una cookie `HttpOnly`, `Secure` y `SameSite`.

---

## 9. Claves fuera del código

Todo lo que llega a un repositorio se puede leer, también en su historial. Las claves van en un archivo `.env` que no se sube:

```bash
pip install python-decouple
```

```text
SECRET_KEY=una-clave-larga-y-aleatoria
DEBUG=True
DB_PASSWORD=tu_contrasena
```

```python
from decouple import config

SECRET_KEY = config('SECRET_KEY')
DEBUG = config('DEBUG', default=False, cast=bool)
```

1. Agrega `.env` a `.gitignore` **antes** del primer commit.
2. Sube un `.env.example` con los nombres, sin valores reales.
3. Usa `cast=bool`. Sin él, `DEBUG` sería el texto `"False"`, que en Python cuenta como verdadero.
4. No pongas valor por omisión a una clave. Así el programa se detiene si falta.

> **¿Ya la subiste?** Borrar el archivo no basta: sigue en el historial. Cámbiala de inmediato.

Las variables de Vite que empiezan con `VITE_` terminan en el JavaScript que descarga cualquiera. Ahí solo van datos públicos.

---

## 10. Roles y rutas protegidas

**Autenticar** es saber quién eres. **Autorizar** es decidir qué puedes hacer.

Django trae **grupos**. Creas «Editor», le das permisos y agregas personas. En la API, un permiso propio decide:

```python
from rest_framework.permissions import SAFE_METHODS, BasePermission


class EditorOSoloLectura(BasePermission):
    def has_permission(self, request, view):
        if request.method in SAFE_METHODS:
            return True
        return request.user.groups.filter(name='Editor').exists()
```

```python
permission_classes = [IsAuthenticated, EditorOSoloLectura]
```

`SAFE_METHODS` son `GET`, `HEAD` y `OPTIONS`: los que no cambian nada.

En React se puede ocultar una pantalla, pero **eso es comodidad, no seguridad**. Quien conozca la dirección de la API puede llamarla directamente. La decisión real es del servidor.

```jsx
function RutaPrivada({ usuario, rol, children }) {
  if (!usuario) return <Navigate to="/login" replace />;
  if (rol && usuario.rol !== rol) return <p>No tienes permiso para ver esta página.</p>;
  return children;
}
```

### Varias sesiones a la vez

Una persona puede entrar desde la computadora y el celular. Cada inicio de sesión crea su propio token de renovación, así que:

- **Cerrar sesión** invalida solo el de ese dispositivo.
- **Cerrar todas** invalida todos. Conviene hacerlo al cambiar la contraseña.
- Una lista de dispositivos con fecha ayuda a detectar un acceso ajeno.

---

## 11. Recuperar la contraseña

Nunca se envía la contraseña anterior, porque el servidor no la conoce. Se envía un enlace de un solo uso:

```mermaid
flowchart LR
    A["Escribe su correo"] --> B["El servidor crea un token"] --> C["Llega un enlace"] --> D["Escribe una nueva"] --> E["El token deja de servir"]
```

Django ya incluye el proceso completo:

```python
from django.urls import include, path

urlpatterns = [
    path('cuentas/', include('django.contrib.auth.urls')),
]
```

Para probar sin un servicio de correo, el mensaje se puede imprimir en la consola:

```python
EMAIL_BACKEND = 'django.core.mail.backends.console.EmailBackend'
```

| Regla | Motivo |
|---|---|
| Responder igual exista o no la cuenta | Si no, se puede averiguar quién está registrado |
| El enlace vence pronto | Reduce el tiempo de riesgo. `PASSWORD_RESET_TIMEOUT` lo define en segundos |
| Sirve una sola vez | Un enlace guardado no debe abrir la cuenta después |
| Limitar los intentos | Evita llenar de correos a una persona |
| Avisar del cambio | Permite reaccionar si no fue ella |

---

## 12. Glosario

| Término | Significado |
|---|---|
| **API REST** | Servicio que ofrece datos por medio de direcciones y métodos HTTP |
| **CORS** | Permiso para que otra página lea las respuestas del servidor |
| **DOM** | La página como un árbol de objetos |
| **Hash** | Resultado de un cálculo que no se puede revertir |
| **Interceptor** | Función que atiende todas las peticiones o respuestas |
| **Migración** | Archivo con un cambio en la estructura de la base |
| **ORM** | Herramienta para usar tablas como si fueran clases |
| **Promesa** | Resultado que llegará después |
| **Serializador** | Convierte entre objetos y JSON, y valida |
| **XSS** | Código ajeno que se ejecuta en la página de otra persona |

---

## 13. Preguntas de repaso

<details>
<summary>¿Para qué sirve un serializador?</summary>

Convierte un modelo a JSON y al revés. También decide qué campos se muestran y revisa los datos que llegan.
</details>

<details>
<summary>¿Qué significa el arreglo vacío en <code>useEffect</code>?</summary>

Que la acción ocurre una sola vez, cuando el componente aparece.
</details>

<details>
<summary>¿Qué diferencia hay entre enviar JSON y <code>FormData</code>?</summary>

JSON es texto y no lleva archivos. <code>FormData</code> sí los lleva y el navegador escribe el tipo de contenido.
</details>

<details>
<summary>¿Qué ventaja da <code>ModelViewSet</code>?</summary>

Trae hechas las cinco operaciones: listar, ver, crear, editar y borrar.
</details>

<details>
<summary>Un <code>fetch</code> recibe un 500, ¿entra al <code>catch</code>?</summary>

No. Hay que revisar <code>respuesta.ok</code> y lanzar el error.
</details>

<details>
<summary>¿CORS impide que un atacante use mi API?</summary>

No. Solo lo aplican los navegadores. La protegen la autenticación y los permisos.
</details>

<details>
<summary>¿Por qué se usan dos tokens?</summary>

El que viaja siempre dura poco, así que robarlo sirve de poco. El de larga duración viaja solo al renovar.
</details>

<details>
<summary>¿Basta con ocultar el botón «Borrar» a quien no es administrador?</summary>

No. La petición se puede enviar sin el botón. El servidor debe revisar el permiso.
</details>

---

## 14. Para profundizar

- [Tutorial de Django REST Framework](https://www.django-rest-framework.org/tutorial/quickstart/)
- [Simple JWT](https://django-rest-framework-simplejwt.readthedocs.io/en/latest/)
- [django-cors-headers](https://github.com/adamchainz/django-cors-headers)
- [Usar Fetch (MDN)](https://developer.mozilla.org/es/docs/Web/API/Fetch_API/Using_Fetch)
- [Aprende React](https://es.react.dev/learn)
- [Lista de comprobación antes de publicar con Django](https://docs.djangoproject.com/en/6.0/howto/deployment/checklist/)
- [Recuperación de contraseñas (OWASP)](https://cheatsheetseries.owasp.org/cheatsheets/Forgot_Password_Cheat_Sheet.html)

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
