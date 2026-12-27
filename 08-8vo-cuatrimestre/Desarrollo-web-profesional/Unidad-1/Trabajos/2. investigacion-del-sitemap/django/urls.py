from django.urls import path
from core import views as core
from django.contrib.sitemaps.views import sitemap

from restaurante.sitemaps import RestauranteSitemap

sitemaps = {
    'restaurantes': RestauranteSitemap,
}

urlpatterns = [
    #Path para la página index
    path('', core.index, name='index'),
    path('contacto', core.contactos, name='contacto'),
    path('onepage', core.onepage, name='onepage'),

    path('sitemap.xml', sitemap, {'sitemaps': sitemaps}, name='django.contrib.sitemaps.views.sitemap')
]
