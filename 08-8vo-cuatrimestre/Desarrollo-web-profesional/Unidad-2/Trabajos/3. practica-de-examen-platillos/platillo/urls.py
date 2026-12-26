from django.urls import path, include
from rest_framework.routers import DefaultRouter
from .views import PlatilloViewSet

router=DefaultRouter()
router.register(r'platillo', PlatilloViewSet, basename='platillos')

urlpatterns = [
    path('api/', include(router.urls)),
]