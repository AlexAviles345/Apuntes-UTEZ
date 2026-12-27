from django.shortcuts import render

# Create your views here.
from django.shortcuts import render
from .forms import RegistroForm

def registro_view(request):
    if request.method == 'POST':
        form = RegistroForm(request.POST)
        if form.is_valid():
            # Los datos ya pasaron las validaciones de front y back
            nombre = form.cleaned_data['nombre']
            matricula = form.cleaned_data['matricula'] 
            correo = form.cleaned_data['correo']
            telefono = form.cleaned_data['telefono']
            rfc = form.cleaned_data['rfc']
            contraseña = form.cleaned_data['contraseña']
           
            print(f"--- NUEVO MENSAJE ---")
            print(f"Nombre: {nombre}\nMatricula: {matricula}\nCorreo: {correo}\nTelefono: {telefono}\nRFC: {rfc}\nContraseña: {contraseña}")
           
            return render(request, 'registro/registro.html', {'form': form, 'success': True})
    else:
        form = RegistroForm()
   
    return render(request, 'registro/registro.html', {'form': form})