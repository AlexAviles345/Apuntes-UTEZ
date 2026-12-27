from django import forms
from django.core.exceptions import ValidationError
from core.models import Contacto

class ContactoForm(forms.ModelForm): # hereda de forms.Form, antes

    class Meta:
        model = Contacto
        fields = ['nombre', 'apellidos', 'edad', 'email', 'mensaje']

    """
    nombre = forms.CharField(
        min_length=3,
        widget=forms.TextInput(attrs={'class': 'form-control', 'placeholder': 'Tu nombre'})
    )
    email = forms.EmailField(
        widget=forms.EmailInput(attrs={'class': 'form-control', 'placeholder': 'correo@example.com'})
    )
    mensaje = forms.CharField(
        widget=forms.Textarea(attrs={'class': 'form-control', 'rows': 3})
    )
    """

    # Validación de Backend
    def clean_mensaje(self):
        data = self.cleaned_data['mensaje']
        if "spam" in data.lower():
            raise ValidationError("No se permite contenido publicitario.")
        return data