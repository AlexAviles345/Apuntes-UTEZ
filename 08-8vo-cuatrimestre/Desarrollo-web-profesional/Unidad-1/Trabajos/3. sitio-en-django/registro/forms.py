from django import forms
from django.core.exceptions import ValidationError
import re

class RegistroForm(forms.Form):
    nombre = forms.CharField(
        min_length=10,
        widget=forms.TextInput(attrs={'class': 'form-control', 'placeholder': 'Tu nombre', 
                                      'pattern': '^[a-z-A-ZÁÉÍÓÚáéíóú ]{3,}$',
                                      'title':'El nombre solo puede tener letras y espacios'})
    )
    matricula = forms.CharField(
        min_length=10,
        widget=forms.TextInput(attrs={'class': 'form-control', 'placeholder': 'Tu nombre', 
                                      'pattern': '^[\d]{5}[A-Za-z]{2}[\d]{3}$',
                                      'title':'La matrícula debe tener el formato: 5 dígitos, 2 letras, 3 dígitos (Ejemplo: 12345ab678)'})
    )
    correo = forms.EmailField(
        widget=forms.EmailInput(attrs={'class': 'form-control', 'placeholder': 'nombre@utez.edu.mx', 
                                       'pattern': '^[a-zA-Z0-9]+@utez\.edu\.mx$',
                                       'title':'El correo debe ser válido y forzosamente terminar en @utez.edu.mx'})
    )
    telefono = forms.CharField(
        min_length=10,
        max_length=10,
        widget=forms.TextInput(attrs={'class': 'form-control', 'placeholder': '7771234567', 
                                      'pattern': '^\d{10}$',
                                      'title':'El telefono solo debe contener 10 dígitos numéricos'} )
    )
    rfc = forms.CharField(
        min_length=13,
        max_length=13,
        widget=forms.TextInput(attrs={'class': 'form-control', 'placeholder': '35352443435', 
                                      'pattern': '^[A-Z]{4}[\d]{6}[\dA-Z]{3}$',
                                      'title':'El formato del rfc debe ser: 4 letras mayúsculas, 6 dígitos, 3 caracteres alfanuméricos, todo en mayusculas'})
    )
    contraseña = forms.CharField(
        min_length=8,
        widget=forms.PasswordInput(attrs={'class': 'form-control', 'placeholder': '***************', 
                                      'pattern': '(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?& ]).{8,}',
                                      'title':'La contraseña debe tener al menos una mayúscula, una minúscula, un número, un carácter especial y mínimo 8 caracteres'})
    )

    # Validación de Backend
    def clean_nombre(self):
        regex = '^[a-z-A-ZÁÉÍÓÚáéíóú ]{3,}$'
        data = self.cleaned_data['nombre']
        if not re.match(regex, data):
            raise ValidationError("El nombre solo puede tener letras y espacios.")
        return data
    
    def clean_matricula(self):
        regex = '^[\d]{5}[A-Za-z]{2}[\d]{3}$'
        data = self.cleaned_data['matricula']
        if not re.match(regex, data):
            raise ValidationError("La matrícula debe tener el formato: 5 dígitos, 2 letras, 3 dígitos (Ejemplo: 12345ab678)")
        return data
    
    def clean_correo(self):
        regex = '^[a-zA-Z0-9]+@utez\.edu\.mx$'
        data = self.cleaned_data['correo']
        if not re.match(regex, data):
            raise ValidationError("El correo debe ser válido y forzosamente terminar en @utez.edu.mx")
        return data
    
    def clean_telefono(self):
        regex = '^\d{10}$'
        data = self.cleaned_data['telefono']
        if not re.match(regex, data):
            raise ValidationError("El telefono solo debe contener 10 dígitos numéricos")
        return data
    
    def clean_rfc(self):
        regex = '^[A-Z]{4}[\d]{6}[\dA-Z]{3}$'
        data = self.cleaned_data['rfc']
        if not re.match(regex, data):
            raise ValidationError("El formato del rfc debe ser: 4 letras mayúsculas, 6 dígitos, 3 caracteres alfanuméricos, todo en mayusculas")
        return data
    
    def clean_contraseña(self):
        regex = '(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?& ]).{8,}'
        data = self.cleaned_data['contraseña']
        if not re.match(regex, data):
            raise ValidationError("La contraseña debe tener al menos una mayúscula, una minúscula, un número, un carácter especial y mínimo 8 caracteres")
        return data