from rest_framework import serializers
from .models import LibroRest  # <--- Aquí va el o los modelos a serializar

class LibroRestSerializer(serializers.ModelSerializer):
    # Campos virtuales, de apoyo
    foto_para_binario = serializers.ImageField(write_only=True, required=False)
    foto_base64_display = serializers.ReadOnlyField(source='foto_base64')

    class Meta:
        model = LibroRest
        fields = [
            'id', 'titulo', 'autor', 'isbn', 'paginas', 
            'editorial', 'foto', 'foto_para_binario', 'foto_base64_display'
        ]

    def create(self, validated_data):
        # Extraemos el segundo archivo (el que va a la base de datos), es nulo si no lo mandaron
        archivo_binario = validated_data.pop('foto_para_binario', None)

        # DRF guarda 'foto' automáticamente en la carpeta /media/
        librorest = LibroRest.objects.create(**validated_data)

        # Si nos mandaron el segundo archivo, leemos sus bytes crudos y los guardamos
        if archivo_binario:
            # .read() extrae los bytes del archivo, ¡no se necesita base64 aquí!
            librorest.foto_binaria = archivo_binario.read()
            librorest.save()

        return librorest