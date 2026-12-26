from django.shortcuts import render
from django.shortcuts import render
from error_reports.models import ErrorReport
from .forms import ErrorReportForm
from django.http import JsonResponse

# Create your views here.
def error_report_view(request):
    if request.method == 'POST':
        form = ErrorReportForm(request.POST) #Llenar el formulario con los datos enviados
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
        form = ErrorReportForm()

    return render(request, 'error_reports/reporte_error.html', {'form': form})

def obtener_reportes(request):
    # Retornar todos los reportes de error en formato JSON
    todos = ErrorReport.objects.all()
    return JsonResponse({'reportes': list(todos.values())})