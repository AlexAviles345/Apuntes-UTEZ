from django.db import models

# Create your models here.
class Platillo(models.Model):
    nombre = models.CharField(max_length=400)
    tipo = models.CharField(max_length=400)
    ingredientes = models.CharField(max_length=400)
    tiempo_preparacion = models.IntegerField()
    calorias = models.IntegerField()
    origen = models.CharField(max_length=400)
    image = models.ImageField(upload_to='platillos/', blank=True, null=True)