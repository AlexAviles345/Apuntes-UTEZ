from django.shortcuts import render
from rest_framework import viewsets
from .serializers import PlatilloSerializer
from .models import Platillo

class PlatilloViewSet(viewsets.ModelViewSet):
    queryset = Platillo.objects.all()
    serializer_class = PlatilloSerializer

