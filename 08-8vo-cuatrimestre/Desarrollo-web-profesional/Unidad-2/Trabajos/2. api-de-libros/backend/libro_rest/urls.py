from django.urls import path, include
from rest_framework.routers import DefaultRouter
from .views import LibroRestViewSet

# Creamos el router y registramos nuestro ViewSet
router = DefaultRouter()
router.register(r'libro-rest', LibroRestViewSet, basename='libros_rest')

urlpatterns = [
    # Incluimos todas las rutas generadas por el router bajo el prefijo 'api/'
    path('api/', include(router.urls)), 
]
