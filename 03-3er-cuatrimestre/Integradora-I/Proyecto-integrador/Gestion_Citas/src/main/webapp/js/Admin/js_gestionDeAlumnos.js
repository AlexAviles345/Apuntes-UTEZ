// Funcionalidad de cambiar las acciones de los form de cada boton
function submitForm(action, id) {
    var form = document.getElementById('opciones-alumno-' + id);
    form.action = action;
    form.submit();
}

document.addEventListener("DOMContentLoaded", function() {

    document.querySelectorAll('select[data-default]').forEach(function(selectElement) {
        let defaultValue = selectElement.getAttribute('data-default');
        if (defaultValue) {
            selectElement.value = defaultValue;
        }
    });

});