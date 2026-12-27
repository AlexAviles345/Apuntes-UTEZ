from django import forms
from django.core.exceptions import ValidationError
from error_reports.models import ErrorReport

class ErrorReportForm(forms.ModelForm): # hereda de forms.Form, antes
   
    class Meta:
        model = ErrorReport
        fields = ['titulo', 'descripcion', 'tipo_error', 'url', 'metodo_http', 'ip_cliente']