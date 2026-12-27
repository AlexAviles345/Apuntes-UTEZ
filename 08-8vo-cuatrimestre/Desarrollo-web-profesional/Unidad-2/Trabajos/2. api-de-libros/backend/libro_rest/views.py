from django.shortcuts import render

from rest_framework import viewsets
from .models import LibroRest  # <--- El modelo 
from .serializers import LibroRestSerializer # <-- El serializador del modelo

class LibroRestViewSet(viewsets.ModelViewSet):
    queryset = LibroRest.objects.all()
    serializer_class = LibroRestSerializer
