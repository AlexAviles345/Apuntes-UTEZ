from django.shortcuts import render
from core.models import Contacto

# Create your views here.
def index(request):
    return render(request, "core/index.html")

def contacto(request):
    print('El usuario entró al contacto')
    return render(request, "core/contacto.html")



from django.shortcuts import render
from .forms import ContactoForm
from django.http import JsonResponse

def contacto_view(request):
    # Aqui no importa si es o si no es POST
    todos = Contacto.objects.all()
    if request.method == 'POST':
        form = ContactoForm(request.POST) #Llenar el formulario con los datos enviados
        if form.is_valid():
            # Los datos ya pasaron las validaciones de front y back
            form.save()
            """nombre = form.cleaned_data['nombre']
            email = form.cleaned_data['email']
            mensaje = form.cleaned_data['mensaje']
           
            print(f"--- NUEVO MENSAJE ---")
            print(f"Nombre: {nombre}\nEmail: {email}\nMensaje: {mensaje}")
           
            # Mostrar mensaje de éxito o redirigir
            
            return render(request, 'core/formulario.html', {'form': form, 'success': True, 'contactos': todos})
            """

            return JsonResponse({
                'status': 'ok',
                'mensaje': 'Registro exitoso!'
            })
        
        else: 
            return JsonResponse({
                'status': 'error',
                'mensaje': 'algo salio mal',
                'errors': form.errors
            }, status = 400)
    else:
        form = ContactoForm()

    return render(request, 'core/formulario.html', {'form': form, 'contactos': todos})

# GET, datos
def get_contactos(request):
    if(request.method == "GET"):  
        todos = list(Contacto.objects.values())
        return JsonResponse(todos, safe=False)
    else:
        return JsonResponse({'mensaje': 'Oye, esto solo acepta GET'})
    
def register_contacto(request):
    if(request.method == "POST"): 
        # Esperamos un formulario o informacion
        form = ContactoForm(request.POST) #Llenar el formulario con los datos enviados
        if form.is_valid():
            # Los datos ya pasaron las validaciones de front y back
            form.save()

            return JsonResponse({
                'status': 'ok',
                'mensaje': 'Registro exitoso!'
            })
        
        else: 
            return JsonResponse({
                'status': 'error',
                'mensaje': 'algo salio mal',
                'errors': form.errors
            }, status = 400)
    else:
        return JsonResponse({'mensaje': 'Oye, esto solo acepta POST'})