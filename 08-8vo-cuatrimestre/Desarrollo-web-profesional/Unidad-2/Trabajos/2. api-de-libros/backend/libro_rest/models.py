from django.db import models
import base64

# Create your models here.
class LibroRest(models.Model):
    titulo = models.CharField(max_length=100)
    autor = models.CharField(max_length=100)
    isbn = models.CharField(max_length=100)
    paginas = models.IntegerField()
    editorial = models.CharField(max_length=50)

    # CAMPO PARA GUARDAR LA IMAGEN EN EL BACK
    # upload_to='mascotas/' creará una carpeta llamada "mascotas" dentro de tu directorio "media"
    foto = models.ImageField(upload_to='librosrest/', blank=True, null=True)

    # CAMPO BINARIO PARA LA IMAGEN EN LA BD
    foto_binaria = models.BinaryField(blank=True, null=True)

    def __str__(self):
        return f"{self.titulo} ({self.autor})"
    
    @property
    def foto_base64(self):
        if self.foto_binaria:
            # Convierte los bytes a un string codificado en base64
            codificado = base64.b64encode(self.foto_binaria).decode('utf-8')
            return f"data:image/jpeg;base64,{codificado}"
        return None

    def prestar(self):
        print(f"El libro '{self.titulo}' ha sido prestado.")
    
    def devolver(self):
        print(f"El libro '{self.titulo}' ha sido devuelto.")
