from django.contrib.sitemaps import Sitemap # Importamos la clase Sitemap
from restaurante.models import Restaurante # Importamos el modelo Restaurante
class RestauranteSitemap(Sitemap):
    changefreq = 'weekly' # Frecuencia de cambio
    priority = 0.5 # Prioridad de las URLs

    def items(self):
        return Restaurante.objects.all() # Devuelve todos los objetos Restaurante

    def location(self, obj):
        return obj.get_absolute_url() # Devuelve la URL de cada objeto Restaurante
