from django.urls import path, re_path, include
from django.conf import settings
from django.views.static import serve
from core import views as core
from error_reports import views as error_reports
from mascota_api import views as mascotas
from libro import views as libros
from django.conf import settings
from django.conf.urls.static import static
from rest_framework_simplejwt.views import (
    TokenObtainPairView,
    TokenRefreshView,
)
from usuarios.views import RegistroView

urlpatterns = [
    #Path para la pagina raiz  == index  == home  ==   inicio
    path('', core.index, name='index'),
    path('contacto/', core.contacto, name="contacto"), # name para referenciar la url en templates
    # Servir archivos estáticos en desarrollo (incluso con DEBUG=False)  (CHAT GPT)
    re_path(r'^static/(?P<path>.*)$', serve, {'document_root': settings.STATICFILES_DIRS[0]}),

    path('formulario/', core.contacto_view, name='formulario'),
    path('core/get/contactos/', core.get_contactos, name='get_contactos'),
    path('core/register/contacto/', core.register_contacto, name='register_contacto'),
    path('reportes-error/', error_reports.error_report_view, name='reportes_error'),
    path('obtener_reportes/', error_reports.obtener_reportes, name='obtener_reportes'),

    path('mascotas/', mascotas.api_lista_mascotas, name='lista_mascotas'),
    path('mascotas/nueva/', mascotas.api_crear_mascota, name='crear_mascota'),
    path('mascotas/editar/<int:pk>/', mascotas.api_editar_mascota, name='editar_mascota'),
    path('mascotas/eliminar/<int:pk>/', mascotas.api_eliminar_mascota, name='eliminar_mascota'),

    path('libros/', libros.api_lista_Libros, name='lista_libros'),
    path('libros/nuevo/', libros.api_crear_libro, name='crear_libro'),
    path('libros/editar/<int:pk>/', libros.api_editar_libro, name='editar_libro'),
    path('libros/eliminar/<int:pk>/', libros.api_eliminar_libro, name='eliminar_libro'),

    path('', include('libro_rest.urls')),

    # Endpoint para iniciar sesión (recibe email y password, devuelve access y refresh tokens)
    path('api/login/', TokenObtainPairView.as_view(), name='token_obtain_pair'),
    # Endpoint para refrescar el token (recibe el refresh token, devuelve un nuevo access token)
    path('api/token/refresh/', TokenRefreshView.as_view(), name='token_refresh'),

    path('api/registro/', RegistroView.as_view(), name='registro'),
]

    # Esto permite visualizar las imágenes en modo DEBUG (desarrollo)
if settings.DEBUG:
    urlpatterns += static(settings.MEDIA_URL, document_root=settings.MEDIA_ROOT)
