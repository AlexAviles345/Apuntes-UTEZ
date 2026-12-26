from django.urls import path, re_path
from django.conf import settings
from django.views.static import serve
from core import views as core
from registro import views as registro

urlpatterns = [
    #Path para la pagina raiz  == index  == home  ==   inicio
    path('', core.index, name='index'),
    path('contacto/', core.contacto, name="contacto"), # name para referenciar la url en templates
    path('onepage/', core.onepage, name="onepage"),
    # Servir archivos estáticos en desarrollo (incluso con DEBUG=False)  (CHAT GPT)
    re_path(r'^static/(?P<path>.*)$', serve, {'document_root': settings.STATICFILES_DIRS[0]}),

    path('formulario/', core.contacto_view, name='formulario'),
    path('registro/', registro.registro_view, name='registro')
]
