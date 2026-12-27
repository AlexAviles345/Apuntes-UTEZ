from django.db import models

# Create your models here.
class Libro(models.Model):
    titulo = models.CharField(max_length=100)
    autor = models.CharField(max_length=100)
    isbn = models.CharField(max_length=100)
    paginas = models.IntegerField()
    editorial = models.CharField(max_length=50)

    def prestar(self):
        print(f"El libro '{self.titulo}' ha sido prestado.")
    
    def devolver(self):
        print(f"El libro '{self.titulo}' ha sido devuelto.")
