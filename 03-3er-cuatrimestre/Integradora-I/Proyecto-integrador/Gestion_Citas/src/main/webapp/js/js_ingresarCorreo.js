document.addEventListener('DOMContentLoaded', function()
{
    const form = document.querySelector('form');
    const submitButton = document.querySelector('input[type="submit"]');

    if (form && submitButton) {
        form.addEventListener('submit', function(e) {
            // Desactivar el botón de envío
            submitButton.disabled = true;
            submitButton.value = 'Enviando...';

            // Opcional: Reactivar el botón después de un tiempo (por si hay un error en el envío)
            setTimeout(function() {
                submitButton.disabled = false;
                submitButton.value = 'Continuar';
            }, 10000); // 10 segundos
        });
    }
});