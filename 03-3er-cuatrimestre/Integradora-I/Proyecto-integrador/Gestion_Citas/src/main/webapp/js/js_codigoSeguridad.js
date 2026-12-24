document.addEventListener('DOMContentLoaded', function() {
    var codeInput = document.getElementById('code');
// parametros a respetar en el codigo de seguridad
    codeInput.addEventListener('input', function(e) {
        // Remover cualquier carácter que no sea un número
        this.value = this.value.replace(/[^0-9]/g, '');

        // Limitar a 6 caracteres
        if (this.value.length > 6) {
            this.value = this.value.slice(0, 6);
        }
    });

    // captura la señal de error cuando se ingresa incorrectamente el código de seguridad y genere una alerta.
    var errorCodigo = document.getElementById('error_codigo').value;

    if (errorCodigo === 'true') {
        alert('El código de seguridad ingresado es incorrecto.');
    }

});

// Funcionalidad de cambiar las acciones del form dependiendo del boton que se presione
function submitForm(action, method, id) {
    var form = document.getElementById(id);
    form.action = action;
    form.method = method;
    form.submit();
}